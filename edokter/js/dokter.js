/* E-Dokter : sesi otomatis berakhir bila halaman ditutup + pembantu form */
(function(){
    var URL_SESI = "pages/dk_sesi.php";

    function kirim(aksi, tutup){
        var data = "aksi=" + aksi;
        try{
            if(tutup && navigator.sendBeacon){
                navigator.sendBeacon(URL_SESI, new Blob([data], {type: "application/x-www-form-urlencoded"}));
                return;
            }
        }catch(e){}
        try{
            fetch(URL_SESI, {
                method: "POST",
                credentials: "same-origin",
                keepalive: !!tutup,
                headers: {"Content-Type": "application/x-www-form-urlencoded"},
                body: data
            }).then(function(r){
                if(r.status === 401){
                    window.location.replace("index.php");
                }
            }).catch(function(){});
        }catch(e){}
    }

    function ping(){ kirim("ping", false); }

    window.addEventListener("pagehide", function(){ kirim("tutup", true); });
    window.addEventListener("pageshow", ping);
    document.addEventListener("visibilitychange", function(){
        if(document.visibilityState === "visible"){ ping(); }
    });
    setInterval(function(){
        if(document.visibilityState === "visible"){ ping(); }
    }, 15000);
    ping();
})();

/* ---- pembantu pencarian (daftar pilih) dan dikte suara ---- */
window.dkAjax = function(q, params, cb){
    var u = "pages/dk_ajax.php?q=" + encodeURIComponent(q);
    for(var k in params){
        if(Object.prototype.hasOwnProperty.call(params, k)){
            u += "&" + encodeURIComponent(k) + "=" + encodeURIComponent(params[k]);
        }
    }
    fetch(u, {credentials: "same-origin"}).then(function(r){
        if(r.status === 401){ window.location.replace("index.php"); return null; }
        return r.json();
    }).then(function(j){ if(j){ cb(j); } }).catch(function(){ cb([]); });
};

// Pasang pencarian pada kolom teks: ketik >=2 huruf, hasil tampil di daftar, klik untuk memilih.
window.dkPasang = function(idInput, q, idDaftar, pilih, ekstra){
    var input  = document.getElementById(idInput);
    var daftar = document.getElementById(idDaftar);
    if(!input || !daftar){ return; }
    var timer = null;
    function cari(){
        var term = input.value.trim();
        if(term.length < 2){ daftar.innerHTML = ""; daftar.style.display = "none"; return; }
        var p = {term: term};
        if(ekstra){ var e = ekstra(); for(var k in e){ p[k] = e[k]; } }
        window.dkAjax(q, p, function(items){
            daftar.innerHTML = "";
            if(!items.length){
                daftar.innerHTML = "<div class='dk-pilih-item' style='cursor:default;color:#999'>Tidak ditemukan</div>";
            }
            items.forEach(function(it){
                var d = document.createElement("div");
                d.className = "dk-pilih-item";
                d.textContent = it.text;
                d.addEventListener("click", function(){
                    pilih(it);
                    daftar.innerHTML = "";
                    daftar.style.display = "none";
                    input.value = "";
                });
                daftar.appendChild(d);
            });
            daftar.style.display = "block";
        });
    }
    input.addEventListener("input", function(){
        if(timer){ clearTimeout(timer); }
        timer = setTimeout(cari, 300);
    });
    input.addEventListener("keydown", function(e){
        if(e.key === "Enter"){ e.preventDefault(); cari(); }
    });
    daftar.style.display = "none";
};

window.dkEsc = function(s){
    var d = document.createElement("div");
    d.textContent = s === null || s === undefined ? "" : String(s);
    return d.innerHTML.replace(/"/g, "&quot;").replace(/'/g, "&#39;");
};

/* ---- dikte suara (Whisper lokal) : tombol mikrofon pada kolom ber-atribut data-stt ---- */
(function(){
    var cfg = null, aktif = null;

    function tersedia(){
        return !!(navigator.mediaDevices && navigator.mediaDevices.getUserMedia && window.MediaRecorder);
    }

    function pilihFormat(){
        var daftar = ["audio/webm;codecs=opus", "audio/webm", "audio/ogg;codecs=opus", "audio/mp4"];
        for(var i = 0; i < daftar.length; i++){
            try{ if(MediaRecorder.isTypeSupported(daftar[i])){ return daftar[i]; } }catch(e){}
        }
        return "";
    }

    function ekstensi(mime){
        if(mime.indexOf("ogg") >= 0){ return "ogg"; }
        if(mime.indexOf("mp4") >= 0){ return "m4a"; }
        return "webm";
    }

    function sisipkan(el, teks){
        var nilai = el.value, awal = nilai.length, akhir = nilai.length;
        try{
            if(typeof el.selectionStart === "number"){ awal = el.selectionStart; akhir = el.selectionEnd; }
        }catch(e){}
        var depan = nilai.slice(0, awal), belakang = nilai.slice(akhir);
        var sisip = teks;
        if(depan.length && !/\s$/.test(depan)){ sisip = " " + sisip; }
        if(belakang.length && !/^\s/.test(belakang)){ sisip = sisip + " "; }
        var baru = depan + sisip + belakang, dipotong = false;
        var maks = parseInt(el.getAttribute("maxlength"), 10);
        if(maks > 0 && baru.length > maks){
            baru = baru.slice(0, maks);
            dipotong = true;
        }
        el.value = baru;
        var pos = Math.min((depan + sisip).length, baru.length);
        try{ el.setSelectionRange(pos, pos); }catch(e){}
        el.dispatchEvent(new Event("input", {bubbles: true}));
        return dipotong;
    }

    function tokenUntuk(el){
        var form = el.form || el.closest("form");
        var t = form ? form.querySelector("input[name=dk_token]") : null;
        return t ? t.value : (cfg ? cfg.token : "");
    }

    function pasang(el){
        var grup = el.closest(".form-group");
        if(!grup || grup.querySelector(".dk-mic")){ return; }
        grup.classList.add("dk-ada-mic");
        var tombol = document.createElement("button");
        tombol.type = "button";
        tombol.className = "dk-mic";
        tombol.title = "Dikte suara";
        tombol.setAttribute("aria-label", "Dikte suara");
        tombol.innerHTML = "<i class='material-icons'>mic</i>";
        var status = document.createElement("small");
        status.className = "dk-mic-status";
        grup.appendChild(tombol);
        grup.appendChild(status);

        var rec = null, potong = null, aliran = null, potongan = [], mime = "";

        function pesan(t, galat){
            status.textContent = t || "";
            status.className = "dk-mic-status" + (galat ? " dk-mic-galat" : "");
        }
        function selesaiTrack(){
            if(aliran){ aliran.getTracks().forEach(function(x){ x.stop(); }); aliran = null; }
            if(potong){ clearTimeout(potong); potong = null; }
        }
        function berhenti(){
            if(rec && rec.state !== "inactive"){ rec.stop(); }
        }
        function kirim(blob){
            tombol.disabled = true;
            tombol.classList.remove("dk-mic-rekam");
            tombol.classList.add("dk-mic-proses");
            pesan("Memproses suara...");
            var fd = new FormData();
            fd.append("audio", blob, "rekam." + ekstensi(mime));
            fd.append("dk_token", tokenUntuk(el));
            fetch("pages/dk_stt.php", {method: "POST", credentials: "same-origin", body: fd}).then(function(r){
                if(r.status === 401){ window.location.replace("index.php"); return null; }
                return r.json().catch(function(){ return {ok: false, pesan: "Balasan server tidak dikenal."}; });
            }).then(function(j){
                if(!j){ return; }
                if(j.ok){
                    if(!j.teks){ pesan("Suara tidak terdeteksi.", true); }
                    else{
                        var dp = sisipkan(el, j.teks);
                        pesan(dp ? "Teks dipotong sesuai batas kolom." : "", dp);
                    }
                }else{
                    pesan(j.pesan || "Gagal.", true);
                }
            }).catch(function(){
                pesan("Server tidak dapat dihubungi.", true);
            }).then(function(){
                tombol.disabled = false;
                tombol.classList.remove("dk-mic-proses");
            });
        }
        function mulai(){
            if(!window.isSecureContext){
                pesan("Mikrofon hanya bisa dipakai lewat HTTPS (atau localhost).", true);
                return;
            }
            if(!tersedia()){
                pesan("Browser ini belum mendukung perekaman suara.", true);
                return;
            }
            navigator.mediaDevices.getUserMedia({audio: true}).then(function(s){
                aliran = s;
                mime = pilihFormat();
                potongan = [];
                try{ rec = mime ? new MediaRecorder(s, {mimeType: mime}) : new MediaRecorder(s); }
                catch(e){ selesaiTrack(); pesan("Perekaman tidak dapat dimulai.", true); return; }
                if(!mime){ mime = rec.mimeType || "audio/webm"; }
                rec.ondataavailable = function(e){ if(e.data && e.data.size){ potongan.push(e.data); } };
                rec.onstop = function(){
                    selesaiTrack();
                    var blob = new Blob(potongan, {type: mime || "audio/webm"});
                    potongan = [];
                    if(blob.size < 1500){ tombol.classList.remove("dk-mic-rekam"); pesan("Rekaman terlalu singkat.", true); return; }
                    kirim(blob);
                };
                rec.start();
                tombol.classList.add("dk-mic-rekam");
                pesan("Merekam... klik mikrofon lagi untuk selesai.");
                potong = setTimeout(berhenti, ((cfg && cfg.maks_detik) || 90) * 1000);
            }).catch(function(){
                pesan("Izin mikrofon ditolak atau mikrofon tidak ada.", true);
            });
        }
        tombol.addEventListener("click", function(){
            if(rec && rec.state === "recording"){ berhenti(); }
            else{ pesan(""); mulai(); }
        });
    }

    function init(){
        var daftar = document.querySelectorAll("[data-stt]");
        if(!daftar.length){ return; }
        fetch("pages/dk_stt.php?cek=1", {credentials: "same-origin"}).then(function(r){
            return r.ok ? r.json() : null;
        }).then(function(j){
            if(!j || !j.aktif){ return; }
            cfg = j;
            Array.prototype.forEach.call(daftar, pasang);
        }).catch(function(){});
    }

    if(document.readyState === "loading"){ document.addEventListener("DOMContentLoaded", init); }
    else{ init(); }
})();

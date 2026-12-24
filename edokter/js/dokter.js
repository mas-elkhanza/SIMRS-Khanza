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

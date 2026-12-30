<?php
    header("X-Robots-Tag: noindex", true);
    ini_set("session.cookie_httponly","1");
    ini_set("session.cookie_samesite","Lax");
    ini_set("session.use_strict_mode","1");
    if((!empty($_SERVER["HTTPS"])&&($_SERVER["HTTPS"]!=="off"))||(isset($_SERVER["HTTP_X_FORWARDED_PROTO"])&&($_SERVER["HTTP_X_FORWARDED_PROTO"]==="https"))){
        ini_set("session.cookie_secure","1");
    }
    session_start();
    require_once('conf/conf.php');
    header("Expires: Mon, 26 Jul 1997 05:00:00 GMT"); 
    header("Last-Modified: ".gmdate("D, d M Y H:i:s")." GMT"); 
    header("Cache-Control: no-store, no-cache, must-revalidate"); 
    header("Cache-Control: post-check=0, pre-check=0", false);
    header("Pragma: no-cache"); // HTTP/1.0
    $action      = isset($_GET['aksi'])?$_GET['aksi']:NULL;
    if($action=="Keluar"){
        ini_set("session.cookie_httponly","1");
        ini_set("session.cookie_samesite","Lax");
        ini_set("session.use_strict_mode","1");
        if((!empty($_SERVER["HTTPS"])&&($_SERVER["HTTPS"]!=="off"))||(isset($_SERVER["HTTP_X_FORWARDED_PROTO"])&&($_SERVER["HTTP_X_FORWARDED_PROTO"]==="https"))){
            ini_set("session.cookie_secure","1");
        }
        session_start();
        $_SESSION["ses_admin_login"]=null;
        unset($_SESSION["ses_admin_login"]); 
        session_destroy();
        exit(header("Location:index.php"));
    }
?>

<html xmlns="http://www.w3.org/1999/xhtml">
<head>
    <meta name="robots" content="noindex,nofollow">
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
    <title>Edukasi, Konfirmasi & Persetujuan</title>
    <link href="css/login.css?v=<?=filemtime(__DIR__."/css/login.css");?>" rel="stylesheet" type="text/css" />
    <script type="text/javascript" src="conf/validator.js"></script>
    <script>
        function PopupCenter(pageURL, title,w,h) {
            var left = (screen.width/2)-(w/2);
            var top = (screen.height/2)-(h/2);
            var targetWin = window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=no, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);        
        }
    </script>
</head>
<body>
    <div class="bg"></div>
    <div class="bg bg2"></div>
    <div class="bg bg3"></div>
    <div id="content">
        <?php 
           $sesilogin=isset($_SESSION['ses_admin_login'])?$_SESSION['ses_admin_login']:NULL;
           if ($sesilogin===USERHYBRIDWEB.PASHYBRIDWEB){
                $iyemhybrid = buatIyemHybrid("{\"usere\":\"".USERHYBRIDWEB."\",\"passwordte\":\"".buatPassHybrid()."\"}");
                echo "
                    <div id=\"navcontainer\">
                        <div style='width: 100%; height: 120%; overflow: auto;'> 
                            <table width='100%' align='center' height='100%'>
                                <tr width='100%' align='center'>
                                    <td width='25%' align='center'>
                                      <a target=_blank href=persetujuanumum/login.php?iyemhybrid=".$iyemhybrid.">                                                 
                                         <img src='images/5868931_architecture_building_coronavirus_hospital_corona_icon.png'/><br>
                                         Persetujuan Umum                                                  
                                      </a>
                                    </td>
                                    <td width='25%' align='center'>
                                      <a target=_blank href=persetujuantindakan/login.php?iyemhybrid=".$iyemhybrid.">                                                 
                                         <img src='images/6771569_education_learning_pencil_school_signature_icon.png'/><br>
                                         Persetujuan/Penolakan Tindakan                                                  
                                      </a>
                                    </td>
                                    <td width='25%' align='center'>
                                      <a target=_blank href=perencanaanpemulangan/login.php?iyemhybrid=".$iyemhybrid.">                                                 
                                         <img src='images/6141469_coronavirus_covid_covid19_hospital_infected_icon.png'/><br>
                                         Perencanaan Pemulangan Pasien                                                  
                                      </a>
                                    </td>
                                    <td width='25%' align='center'>
                                      <a target=_blank href=penyerahanresep/login.php?iyemhybrid=".$iyemhybrid.">                                                 
                                         <img src='images/1360485894_add-notes.png'/><br>
                                         Penyerahan Resep Rawat Jalan                                                 
                                      </a>
                                    </td>
                                </tr>
                                <tr width='100%' align='center'>
                                    <td width='25%' align='center'>
                                      <a target=_blank href=pernyataanumum/login.php?iyemhybrid=".$iyemhybrid.">                                                 
                                         <img src='images/Edit-Male-User.png'/><br>
                                         Pernyataan Pasien Umum                                                  
                                      </a>
                                    </td>
                                    <td width='25%' align='center'>
                                      <a target=_blank href=pulangaps/login.php?iyemhybrid=".$iyemhybrid.">                                                 
                                         <img src='images/5947112_clinic_doctor_healthcare_hospital_medical_icon.png'/><br>
                                         Pernyataan Pulang Atas Permintaan Sendiri                                                 
                                      </a>
                                    </td>
                                    <td width='25%' align='center'>
                                      <a target=_blank href=persetujuantransferruang/login.php?iyemhybrid=".$iyemhybrid.">                                                 
                                         <img src='images/6009596_case_coronavirus_covid19_hospital_patient_icon.png'/><br>
                                         Persetujuan Transfer Antar Ruang                                                
                                      </a>
                                    </td>
                                    <td width='25%' align='center'>
                                      <a target=_blank href=persetujuanrawatinap/login.php?iyemhybrid=".$iyemhybrid.">                                                 
                                         <img src='images/5983455_bed_hospital_medical_patient_icon.png'/><br>
                                         Persetujuan Rawat Inap                                                
                                      </a>
                                    </td>
                                </tr>
                                <tr width='100%' align='center'>
                                    <td width='25%' align='center'>
                                      <a target=_blank href=penundaanpelayanan/login.php?iyemhybrid=".$iyemhybrid.">                                                 
                                         <img src='images/9160890_clock_commerce_shopping_online_store_icon.png'/><br>
                                         Persetujuan Penundaan Pelayanan                                                
                                      </a>
                                    </td>
                                    <td width='25%' align='center'>
                                      <a target=_blank href=penolakananjuranmedis/login.php?iyemhybrid=".$iyemhybrid.">                                                 
                                         <img src='images/8960611_hospitals_hospital_building_medic_health_icon.png'/><br>
                                         Penolakan Anjuran Medis                                               
                                      </a>
                                    </td>
                                    <td width='25%' align='center'>
                                      <a target=_blank href=pengkajianrestrain/login.php?iyemhybrid=".$iyemhybrid.">                                                 
                                         <img src='images/3841816_chain_hyperlink_interface_link_multimedia_icon.png'/><br>
                                         Persetujuan Restrain                                               
                                      </a>
                                    </td>
                                    <td width='25%' align='center'>
                                      <a target=_blank href=pelaksanaanedukasi/login.php?iyemhybrid=".$iyemhybrid.">                                                 
                                         <img src='images/11211449_book_library_learning_knowledge_education_icon.png'/><br>
                                         Bukti Pelaksanaan Informasi & Edukasi                                               
                                      </a>
                                    </td>
                                </tr>
                                <tr width='100%' align='center'>
                                    <td width='25%' align='center'>
                                      <a target=_blank href=layanankedokteranfisikrehabilitasi/login.php?iyemhybrid=".$iyemhybrid.">                                                 
                                         <img src='images/4082071_healthcare_hospital_medical_icon.png'/><br>
                                         Bukti Pelayanan Kedokteran Fisik & Rehabilitasi                                               
                                      </a>
                                    </td>
                                    <td width='25%' align='center'>
                                      <a target=_blank href=layananprogramkfr/login.php?iyemhybrid=".$iyemhybrid.">                                                 
                                         <img src='images/8960631_crutches_crutch_orthopedic_physiotherapy_rehabilitation_icon.png'/><br>
                                         Bukti Pelayanan Program KFR                                            
                                      </a>
                                    </td>
                                    <td width='25%' align='center'>
                                      <a target=_blank href=persetujuanpemeriksaanhiv/login.php?iyemhybrid=".$iyemhybrid.">                                                 
                                         <img src='images/6217201_corona_coronavirus_test_tube_virus_icon.png'/><br>
                                         Bukti Persetujuan Pemeriksaan HIV                                           
                                      </a>
                                    </td>
                                    <td width='25%' align='center'>
                                      <a target=_blank href=pernyataanmemilihdpjp/login.php?iyemhybrid=".$iyemhybrid.">                                                 
                                         <img src='images/5898997_avatar_doctor_man_mask_user_icon.png'/><br>
                                         Pernyataan Memilih DPJP                                          
                                      </a>
                                    </td>
                                </tr>
                                <tr width='100%' align='center'>
                                    <td width='25%' align='center'>
                                      <a target=_blank href=pernyataanmenerimabarang/login.php?iyemhybrid=".$iyemhybrid.">                                                 
                                         <img src='images/file-manager.png'/><br>
                                         Serah Terima Anggota Tubuh/Barang                                          
                                      </a>
                                    </td>
                                    <td width='25%' align='center'>
                                      <a target=_blank href=permintaanbinrohtal/login.php?iyemhybrid=".$iyemhybrid.">                                                 
                                         <img src='images/mental-health_18376031-2.png'/><br>
                                         Persetujuan Bimbingan Rohani & Mental                                         
                                      </a>
                                    </td>
                                    <td width='25%' align='center'>
                                      <a target=_blank href=perlindungankekerasan/login.php?iyemhybrid=".$iyemhybrid.">                                                 
                                         <img src='images/boxing_2043124.png'/><br>
                                         Permintaan Perlindungan Dari Kekerasan                                        
                                      </a>
                                    </td>
                                    <td width='25%' align='center'>
                                      <a target=_blank href=permohonanprivasi/login.php?iyemhybrid=".$iyemhybrid.">                                                 
                                         <img src='images/compliant_4252354.png'/><br>
                                         Permohonan Privasi Pasien                                        
                                      </a>
                                    </td>
                                </tr>
                                <tr width='100%' align='center'>
                                    <td width='25%' align='center'>
                                      <a target=_blank href=secondopinion/login.php?iyemhybrid=".$iyemhybrid.">                                                 
                                         <img src='images/conversation_3601377.png'/><br>
                                         Permintaan Second Opinion                                       
                                      </a>
                                    </td>
                                    <td width='25%' align='center'>
                                      <a target=_blank href=penolakanresusitasi/login.php?iyemhybrid=".$iyemhybrid.">                                                 
                                         <img src='images/services_6007742.png'/><br>
                                         Penolakan Resusitasi                                      
                                      </a>
                                    </td>
                                    <td width='25%' align='center'>
                                      <a target=_blank href=pengajuancutiperawatan/login.php?iyemhybrid=".$iyemhybrid.">                                                 
                                         <img src='images/writing_2593639.png'/><br>
                                         Pengajuan Cuti Perawatan                                     
                                      </a>
                                    </td>
                                    <td width='25%' align='center'>
                                      <a target=_blank href=pernyataanbersediadirujuk/login.php?iyemhybrid=".$iyemhybrid.">                                                 
                                         <img src='images/document_6777296.png'/><br>
                                         Pernyataan Bersedia Dirujuk                                    
                                      </a>
                                    </td>
                                </tr>
                                <tr width='100%' align='center'>
                                    <td width='25%' align='center'>
                                      <a target=_blank href=pernyataanbersediamenungguigd/login.php?iyemhybrid=".$iyemhybrid.">                                                 
                                         <img src='images/flashcard_5386247.png'/><br>
                                         Pernyataan Bersedia Menunggu Di IGD/UGD                                   
                                      </a>
                                    </td>
                                    <td width='25%' align='center'>
                                      <a href='?aksi=Keluar'>                                                 
                                         <img src='images/1360484978_application-pgp-signature.png'/><br>
                                         Keluar                                               
                                      </a>
                                    </td>
                                </tr>
                            </table> 
                        </div>
                    </div>";		
           }else{
               $pesanlogin = "";
               $BtnLogin   = isset($_POST['BtnLogin'])?$_POST['BtnLogin']:NULL;
               if (isset($BtnLogin)) {
                    $usere      = validTeks4((isset($_POST['usere'])?$_POST['usere']:""),30);
                    $passworde  = validTeks4((isset($_POST['passworde'])?$_POST['passworde']:""),30);
                    $capcay     = isset($_SESSION["Capcay"])?$_SESSION["Capcay"]:NULL;
                    unset($_SESSION["Capcay"]);
                    $capcayok   = (!empty($capcay))&&($capcay===preg_replace('/[^0-9]/','',(string)(isset($_POST["inputcaptcha"])?$_POST["inputcaptcha"]:"")));
                    if($capcayok&&(getOne("select count(admin.passworde) from admin where admin.usere=aes_encrypt('$usere','nur') and admin.passworde=aes_encrypt('$passworde','windi')")>0)){
                        if(isset($_COOKIE[session_name()])&&($_COOKIE[session_name()]===session_id())){ session_regenerate_id(true); }
                        $_SESSION["ses_admin_login"]= USERHYBRIDWEB.PASHYBRIDWEB;
                        exit(header("Location:index.php"));
                    }else if($capcayok&&(getOne("select count(user.password) from user where user.id_user=aes_encrypt('$usere','nur') and user.password=aes_encrypt('$passworde','windi')")>0)){
                        if(isset($_COOKIE[session_name()])&&($_COOKIE[session_name()]===session_id())){ session_regenerate_id(true); }
                        $_SESSION["ses_admin_login"]= USERHYBRIDWEB.PASHYBRIDWEB;
                        exit(header("Location:index.php"));
                    }else if(!$capcayok){
                        $pesanlogin = "<span class='gagal'>Captcha tidak sesuai, silahkan ulangi ...!</span>";
                    }else{
                        $pesanlogin = "<span class='gagal'>User atau password salah, silahkan ulangi ...!</span>";
                    }
               }
               echo "<div class='kotak-login'>
                        <form id='pengenmasuk-form' role='form' onsubmit='return validasiIsi();' method='post' action='' enctype='multipart/form-data'>
                            ".(empty($pesanlogin)?"":"<div class='pesan'>".$pesanlogin."</div>")."
                            <div class='baris'>
                                <div class='ikon'><svg width='18' height='18' viewBox='0 0 24 24'><path d='M12 12c2.21 0 4-1.79 4-4s-1.79-4-4-4-4 1.79-4 4 1.79 4 4 4zm0 2c-2.67 0-8 1.34-8 4v2h16v-2c0-2.66-5.33-4-8-4z'/></svg></div>
                                <div class='kolom'>
                                    <div class='isi'><input type='password' name='usere' class='isian' pattern='[a-zA-Z0-9, ./_]{1,30}' title=' a-zA-Z0-9, ./_ (Maksimal 30 karakter)' required placeholder='User Login' onkeydown=\"setDefault(this, document.getElementById('MsgIsi1'));\" id='TxtIsi1' autocomplete='off' maxlength='30' autofocus/></div>
                                    <span id='MsgIsi1' class='pesanisian'></span>
                                </div>
                            </div>
                            <div class='baris'>
                                <div class='ikon'><svg width='18' height='18' viewBox='0 0 24 24'><path d='M18 8h-1V6c0-2.76-2.24-5-5-5S7 3.24 7 6v2H6c-1.1 0-2 .9-2 2v10c0 1.1.9 2 2 2h12c1.1 0 2-.9 2-2V10c0-1.1-.9-2-2-2zm-6 9c-1.1 0-2-.9-2-2s.9-2 2-2 2 .9 2 2-.9 2-2 2zm3.1-9H8.9V6c0-1.71 1.39-3.1 3.1-3.1 1.71 0 3.1 1.39 3.1 3.1v2z'/></svg></div>
                                <div class='kolom'>
                                    <div class='isi'><input type='password' name='passworde' class='isian' pattern='[a-zA-Z0-9, ./_]{1,30}' title=' a-zA-Z0-9, ./_ (Maksimal 30 karakter)' required placeholder='Password' onkeydown=\"setDefault(this, document.getElementById('MsgIsi2'));\" id='TxtIsi2' autocomplete='off' maxlength='30'/></div>
                                    <span id='MsgIsi2' class='pesanisian'></span>
                                </div>
                            </div>
                            <div class='baris'>
                                <div class='ikon'><svg width='18' height='18' viewBox='0 0 24 24'><path d='M19 3h-4.18C14.4 1.84 13.3 1 12 1c-1.3 0-2.4.84-2.82 2H5c-1.1 0-2 .9-2 2v14c0 1.1.9 2 2 2h14c1.1 0 2-.9 2-2V5c0-1.1-.9-2-2-2zm-7 0c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1zm2 14H7v-2h7v2zm3-4H7v-2h10v2zm0-4H7V7h10v2z'/></svg></div>
                                <div class='kolom'>
                                    <div class='isi'><img src='captcha.php' alt='Captcha' width='126' height='36'/><input type='text' name='inputcaptcha' class='isian' pattern='[0-9]{6}' title='6 digit angka sesuai gambar' required placeholder='Masukkan Captcha' onkeydown=\"setDefault(this, document.getElementById('MsgIsi3'));\" id='TxtIsi3' autocomplete='off' maxlength='6'/></div>
                                    <span id='MsgIsi3' class='pesanisian'></span>
                                </div>
                            </div>
                            <div class='tombol-login'>
                                <input name='BtnLogin' type='submit' class='tombol' value='LOG IN'/><input name='BtnKosong' type='reset' class='tombol' value='Reset'/>
                            </div>
                        </form>
                     </div>";
           }
        ?>
    </div>    
</body>
</html>

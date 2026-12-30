<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"conf")){
        exit(header("Location:../index.php"));
    }
    
function title(){
        $judul ="Presensi Pegawai  --)(*!!@#$%";
        $judul = preg_replace("/[^A-Za-z0-9_\-\.\/,| ]/","",$judul);
        $judul = str_replace(array('.','-','/',',')," ",$judul);
        $judul = trim(preg_replace("/\s+/"," ",$judul));
        echo "$judul";	
}      


function bawah() 
{
  echo	"<p id=\"legal\">Copyright &copy; KhanzaSoft Media. All Rights Reserved. Design by Khanza.Soft Media</p>
        ";
}

function cekSessiPresensi() {
        return (isset($_SESSION["ses_admin_presensi"])&&($_SESSION["ses_admin_presensi"]!==""));
}

function tampilMenu() {
        $menu = array(
                'Input Data'            => 'index.php?page=Input',
                'Presensi Datang'	=> 'index.php?page=TampilDatang',
                'Presensi Pulang'       => 'index.php?page=TampilPulang',
                'Cari Presensi'       => 'index.php?page=Cari');
        if(cekSessiPresensi()){
                $menu['Keluar']       = 'index.php?page=Keluar';
        }else{
                $menu['Login Petugas']= 'index.php?page=Login';
        }
        echo "<ul id=\"navlist\">";
        foreach ($menu as $key => $val) {
                echo "<li title='$key'><a href='$val' >$key</a></li>";
        }
        echo "</ul>";
}
?>
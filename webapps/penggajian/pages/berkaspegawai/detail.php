<?php
    if(strpos($_SERVER['REQUEST_URI'],"pages")){
        if(!strpos($_SERVER['REQUEST_URI'],"pages/berkaspegawai/berkas/")){
            exit(header("Location:../index.php"));
        }
    }
?>
<div class="entry">        
    <form name="frm_aturadmin" onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
        <?php
            echo "";
            $action       = isset($_GET['action'])?validTeks($_GET['action']):NULL;
            $nik          = validTeks(str_replace("_"," ",isset($_GET['nik']))?str_replace("_"," ",$_GET['nik']):NULL);
            $keyword      = validTeks(str_replace("_"," ",isset($_GET['keyword']))?str_replace("_"," ",$_GET['keyword']):NULL);
            $kategori     = validTeks(str_replace("_"," ",isset($_GET['kategori']))?str_replace("_"," ",$_GET['kategori']):NULL);
            echo "<input type=hidden name=nik value='$nik'>
                  <input type=hidden name=kategori value='$kategori'>
                  <input type=hidden name=action value=$action>";
        ?>
        <table width="100%" align="center" border="0">
            <tr class="isi2">
                <td width="100%">&nbsp;&nbsp;Berkas :
                    <select name="kode" class="text4">
                        <?php
                            $_sql  = "SELECT master_berkas_pegawai.kode,master_berkas_pegawai.nama_berkas FROM master_berkas_pegawai where master_berkas_pegawai.kategori='$kategori' ORDER BY master_berkas_pegawai.no_urut";
                            $hasil = bukaquery($_sql);
                            while($baris = mysqli_fetch_array($hasil)) {
                                echo "<option value='$baris[0]'>$baris[1]</option>";
                            }
                        ?>
                    </select>
                    <input name="dokumen" class="text3" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" type=file id="TxtIsi1" value="" size="30" maxlength="255" accept="application/pdf,image/jpeg,image/jpg"/>
                    <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Tgl.Uploud :
                    <select name="TglUploud" class="text">
                         <?php
                           loadTglnow();
                         ?>
                    </select>
                    <select name="BlnUploud" class="text">
                         <?php
                            loadBlnnow();
                         ?>
                    </select>
                    <select name="ThnUploud" class="text">
                         <?php
                            loadThnnow();
                         ?>
                    </select>
                    <input name=BtnSimpan type=submit class="button" value="&nbsp;&nbsp;Simpan&nbsp;&nbsp;">&nbsp<input name=BtnKosong type=reset class="button" value="&nbsp;&nbsp;Kosong&nbsp;&nbsp;">
                </td>
            </tr>   
        </table>
        <br>
        <?php
            $BtnSimpan=isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
            if (isset($BtnSimpan)) {
                $nik           = validTeks(trim($_POST['nik']));
                $kategori      = validTeks(($_POST['kategori']));
                $kode          = validTeks(trim($_POST['kode']));
                $tgl_uploud    = validTeks(trim($_POST['ThnUploud'])."-".trim($_POST['BlnUploud'])."-".trim($_POST['TglUploud']));
                $dokumen       = validTeks(str_replace(" ","_","pages/berkaspegawai/berkas/".(isset($_FILES['dokumen']['name'])?$_FILES['dokumen']['name']:"")));
                if(is_file($dokumen)){
                    $dokumen = dirname($dokumen)."/".date("YmdHis")."_".basename($dokumen);
                }
                if ((!empty($nik))&&(!empty($kode))&&(!empty($dokumen))) {
                    switch($action) {
                        case "TAMBAH":
                            if((strtolower(substr($dokumen,-4))==".jpg")||(strtolower(substr($dokumen,-4))==".pdf")||(strtolower(substr($dokumen,-5))==".jpeg")){
                                if(($_FILES['dokumen']['type'] == 'application/pdf')||($_FILES['dokumen']['type'] == 'image/jpeg')||($_FILES['dokumen']['type'] == 'image/jpg')){
                                    if((@mime_content_type($_FILES['dokumen']['tmp_name'])== 'application/pdf')||(@mime_content_type($_FILES['dokumen']['tmp_name'])== 'image/jpeg')||(@mime_content_type($_FILES['dokumen']['tmp_name'])== 'image/jpg')){
                                        try {
                                            if(Tambah(" berkas_pegawai "," '$nik','$tgl_uploud','$kode','$dokumen' "," Berkas Pegawai ")){
                                                move_uploaded_file($_FILES['dokumen']['tmp_name'],$dokumen);
                                            }
                                            echo"<meta http-equiv='refresh' content='1;URL=?act=DetailBerkasPegawai&action=TAMBAH&nik=".str_replace(" ","_",$nik)."&kategori=".str_replace(" ","_",$kategori)."'>";
                                        } catch(mysqli_sql_exception $e) {
                                            if($e->getCode()==1062){
                                                echo "<b style='color:red'>Data berkas sudah ada..!!!</b>";
                                            }else{
                                                echo "<b style='color:red'>Gagal menyimpan</b>";
                                            }
                                        }
                                    }else{
                                        echo "Berkas harus JPEG/JPG/PDF";
                                    }
                                }else{
                                    echo "Berkas harus JPEG/JPG/PDF";
                                } 
                            }else{
                                echo "Berkas harus JPEG/JPG/PDF";
                            } 
                            break;
                    }
                }else if ((empty($nik))||(empty($kode))||(empty($dokumen))){
                    echo 'Semua field harus isi..!!!';
                }
            }
        ?>
        <div style="width: 100%; height: 85%; overflow: auto;">
        <?php
            $keyword = validTeks($keyword);
            $_sql = "SELECT berkas_pegawai.nik, berkas_pegawai.tgl_uploud,berkas_pegawai.kode_berkas,
                    master_berkas_pegawai.nama_berkas,berkas_pegawai.berkas from berkas_pegawai inner join 
                    master_berkas_pegawai on berkas_pegawai.kode_berkas=master_berkas_pegawai.kode 
                    where berkas_pegawai.nik='$nik' and master_berkas_pegawai.kategori='$kategori' 
                    and master_berkas_pegawai.nama_berkas like '%$keyword%' order by master_berkas_pegawai.no_urut";
            $hasil=bukaquery($_sql);
            $jumlah=mysqli_num_rows($hasil);

            if(mysqli_num_rows($hasil)!=0) {
                echo "<table width='99.8%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                        <tr class='head3'>
                            <td width='4%'><div align='center'>Proses</div></td>
                            <td width='2%'><div align='center'>No.</div></td>
                            <td width='6%'><div align='center'>Tgl.Uploud</div></td>
                            <td width='88%'><div align='center'>Nama Berkas</div></td>
                        </tr>";
                $i=1;
                while($baris = mysqli_fetch_array($hasil)) { 
                    $gb="-";
                    if($baris["berkas"]=="pages/berkaspegawai/berkas"){
                        $gb="-";                            
                    }else{
                        if((strtolower(substr($baris["berkas"],-3))=="jpg")||(strtolower(substr($baris["berkas"],-4))=="jpeg")){
                            $gb="<img src='".$baris["berkas"]."' width='850px' height='950px'>";
                        }else{
                            $gb= str_replace("pages/berkaspegawai/berkas","",$baris["berkas"]);
                        }
                            
                    }
                    echo "<tr class='isi'>
                            <td valign='top'>
                                <center>
                                <a href='?act=DetailBerkasPegawai&action=HAPUS&nik=".str_replace(" ","_",$baris["nik"])."&kode=".str_replace(" ","_",$baris["kode_berkas"])."&kategori=".str_replace(" ","_",$kategori)."'>[hapus]</a>
                               </center>
                            </td>
                            <td valign='top'>".$i."</td>
                            <td valign='top'>".$baris["tgl_uploud"]."</td>
                            <td valign='top'>".$baris["nama_berkas"]."</td>
                       </tr>
                       <tr class='isi'>
                            <td valign='top'></td>
                            <td valign='top'></td>
                            <td valign='top' align='center' colspan='2'><a target=_blank href=../penggajian/".$baris["berkas"].">".$gb."</a></td>
                       </tr>";
                    $i++;
                }
            echo "</table>";

        } else {
            echo "<table width='99.8%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                        <tr class='head3'>
                            <td width='4%'><div align='center'>Proses</div></td>
                            <td width='2%'><div align='center'>No.</div></td>
                            <td width='6%'><div align='center'>Tgl.Uploud</div></td>
                            <td width='88%'><div align='center'>Nama Berkas</div></td>
                        </tr>
                      </table>";
        }
        if ($action=="HAPUS") {
            try {
                $filehapus = getOne("select berkas_pegawai.berkas from berkas_pegawai where nik ='$nik' and kode_berkas ='".validTeks(str_replace("_"," ",$_GET['kode']))."' ");
                Hapus(" berkas_pegawai "," nik ='$nik' and kode_berkas ='".validTeks(str_replace("_"," ",$_GET['kode']))."' ","?act=DetailBerkasPegawai&action=TAMBAH&nik=".str_replace(" ","_",$nik)."&kategori=".str_replace(" ","_",$kategori));
                if((!empty($filehapus))&&is_file($filehapus)){
                    unlink($filehapus);
                }
            } catch(mysqli_sql_exception $e) {
                echo "<b style='color:red'>Gagal menghapus</b>";
            }
        }
    ?>
    </div>   
    </form>
</div>
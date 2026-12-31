<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        if(!strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages/upload/")){
            exit(header("Location:../index.php"));
        }
    }
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();
    //dibuka langsung dari Khanza dengan keyword polos
    if(!isset($iyem["keyword"])&&isset($_GET["keyword"])){ $iyem["keyword"]=$_GET["keyword"]; }
?>
<div id="post">        
    <form name="frm_aturadmin" onsubmit="return validasiIsi();" method="post" action="" enctype="multipart/form-data">
        <?php
            $action             = isset($_GET['action'])?validTeks($_GET['action']):NULL;
            $keyword            = validTeks(isset($_GET['keyword'])?str_replace("_"," ",$_GET['keyword']):NULL);
            $kode_ebook         = validTeks4((isset($iyem['kode_ebook'])?str_replace("_"," ",$iyem['kode_ebook']):NULL),10);
            $kode_ebook2        = "";
            $judul_ebook        = "";
            $jml_halaman        = "";
            $kode_penerbit      = "";
            $kode_pengarang     = "";
            $id_jenis           = "";
            $id_kategori        = "";
            $berkas             = "";
            $thn_terbit         = "";
            if($action == "TAMBAH"){
                $max                = getOne("select ifnull(MAX(CONVERT(RIGHT(perpustakaan_ebook.kode_ebook,7),signed)),0)+1 from perpustakaan_ebook");
                $kode_ebook         = "E".sprintf("%07s", $max);
                $kode_ebook2        = "";
                $judul_ebook        = "";
                $jml_halaman        = "";
                $kode_penerbit      = "";
                $kode_pengarang     = "";
                $id_jenis           = "";
                $id_kategori        = "";
                $berkas             = "";
                $thn_terbit         = "";
            }else if($action == "UBAH"){
                $_sql               = "SELECT * FROM perpustakaan_ebook WHERE perpustakaan_ebook.kode_ebook='$kode_ebook'";
                $hasil              = bukaquery($_sql);
                while($baris = mysqli_fetch_array($hasil)) {
                    $kode_ebook         = $baris["kode_ebook"];
                    $kode_ebook2        = $baris["kode_ebook"];
                    $judul_ebook        = $baris["judul_ebook"];
                    $jml_halaman        = $baris["jml_halaman"];
                    $kode_penerbit      = $baris["kode_penerbit"];
                    $kode_pengarang     = $baris["kode_pengarang"];
                    $id_jenis           = $baris["id_jenis"];
                    $id_kategori        = $baris["id_kategori"];
                    $berkas             = $baris["berkas"];
                    $thn_terbit         = $baris["thn_terbit"];
                }
                    
            }
            echo "<input type=hidden name=action value=$action><input type=hidden name=kode_ebook2 value=$kode_ebook2>";
        ?>
        
        <table width="100%" align="center" border="0" cellpadding="0" cellspacing="0" class="tbl_form">
            <tr class="isi2">
                <td width="15%" >Kode Ebook</td>
                <td width="35%">
                    :&nbsp;<input name="kode_ebook" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" type=text id="TxtIsi1" class="inputbox" value="<?php echo $kode_ebook;?>" size="20" maxlength="10" pattern="[a-zA-Z 0-9-]{1,10}" title=" a-zA-Z 0-9- (Maksimal 10 karakter)" autocomplete="off" required autofocus>
                    <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                </td>
                <td width="15%" >Pengarang</td>
                <td width="35%">
                    :&nbsp;<select name="kode_pengarang" class="text2" onkeydown="setDefault(this, document.getElementById('MsgIsi5'));" id="TxtIsi5">
                        <?php
                            $_sql = "SELECT perpustakaan_pengarang.kode_pengarang,perpustakaan_pengarang.nama_pengarang FROM perpustakaan_pengarang ORDER BY perpustakaan_pengarang.nama_pengarang";
                            $hasil=bukaquery($_sql);
                            if($action == "UBAH"){
                                echo "<option id='TxtIsi5' value='$kode_pengarang'>$kode_pengarang ".getOne("select perpustakaan_pengarang.nama_pengarang FROM perpustakaan_pengarang where perpustakaan_pengarang.kode_pengarang='$kode_pengarang'")."</option>";
                            }
                            while($baris = mysqli_fetch_array($hasil)) {
                                echo "<option id='TxtIsi5' value='$baris[0]'>$baris[0] $baris[1]</option>";
                            }
                        ?>
                    </select>
                    <span id="MsgIsi5" style="color:#CC0000; font-size:10px;"></span>
                </td>
            </tr>  
            <tr class="isi2">
                <td width="15%" >Judul Ebook</td>
                <td width="35%">
                    :&nbsp;<input name="judul_ebook" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi2'));" type=text id="TxtIsi2" class="inputbox" value="<?php echo $judul_ebook;?>" size="50" maxlength="200" pattern="[a-zA-Z 0-9-]{1,200}" title=" a-zA-Z 0-9- (Maksimal 200 karakter)" autocomplete="off" required>
                    <span id="MsgIsi2" style="color:#CC0000; font-size:10px;"></span>
                </td>
                <td width="15%" >Tahun Terbit</td>
                <td width="35%">
                    :&nbsp;<select name="thn_terbit" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi6'));" id="TxtIsi6">
                        <?php                               
                            if($action == "UBAH"){
                                echo "<option id='TxtIsi6' value=$thn_terbit>$thn_terbit</option>";
                            }

                            loadThnnow();
                         ?>
                    </select>
                    <span id="MsgIsi6" style="color:#CC0000; font-size:10px;"></span>
                    &nbsp;&nbsp;
                    Jml.Halaman :&nbsp;<input name="jml_halaman" class="text5" onkeydown="setDefault(this, document.getElementById('MsgIsi7'));" type="number" id="TxtIsi7" class="inputbox" value="<?php echo $jml_halaman;?>" size="5" maxlength="7" pattern="[0-9]{1,7}" title=" 0-9 (Maksimal 7 karakter)" autocomplete="off" required>
                    <span id="MsgIsi7" style="color:#CC0000; font-size:10px;"></span>
                </td>
            </tr>
            <tr class="isi2">
                <td width="15%" >Penerbit</td>
                <td width="35%">
                    :&nbsp;<select name="kode_penerbit" class="text2" onkeydown="setDefault(this, document.getElementById('MsgIsi3'));" id="TxtIsi3">
                        <?php
                            $_sql = "SELECT perpustakaan_penerbit.kode_penerbit,perpustakaan_penerbit.nama_penerbit FROM perpustakaan_penerbit ORDER BY perpustakaan_penerbit.nama_penerbit";
                            $hasil=bukaquery($_sql);
                            if($action == "UBAH"){
                                echo "<option id='TxtIsi3' value='$kode_penerbit'>$kode_penerbit ".getOne("select perpustakaan_penerbit.nama_penerbit FROM perpustakaan_penerbit where perpustakaan_penerbit.kode_penerbit='$kode_penerbit'")."</option>";
                            }
                            while($baris = mysqli_fetch_array($hasil)) {
                                echo "<option id='TxtIsi3' value='$baris[0]'>$baris[0] $baris[1]</option>";
                            }
                        ?>
                    </select>
                    <span id="MsgIsi3" style="color:#CC0000; font-size:10px;"></span>
                </td>
                <td width="15%" >Kategori Koleksi</td>
                <td width="35%">
                    :&nbsp;<select name="id_kategori" class="text2" onkeydown="setDefault(this, document.getElementById('MsgIsi8'));" id="TxtIsi8">
                        <?php
                            $_sql = "SELECT perpustakaan_kategori.id_kategori,perpustakaan_kategori.nama_kategori FROM perpustakaan_kategori ORDER BY perpustakaan_kategori.nama_kategori";
                            $hasil=bukaquery($_sql);
                            if($action == "UBAH"){
                                echo "<option id='TxtIsi8' value='$id_kategori'>$id_kategori ".getOne("select perpustakaan_kategori.nama_kategori FROM perpustakaan_kategori where perpustakaan_kategori.id_kategori='$id_kategori'")."</option>";
                            }
                            while($baris = mysqli_fetch_array($hasil)) {
                                echo "<option id='TxtIsi8' value='$baris[0]'>$baris[0] $baris[1]</option>";
                            }
                        ?>
                    </select>
                    <span id="MsgIsi8" style="color:#CC0000; font-size:10px;"></span>
                </td>
            </tr> 
            <tr class="isi2">
                <td width="15%" >Jenis Koleksi</td>
                <td width="35%">
                    :&nbsp;<select name="id_jenis" class="text2" onkeydown="setDefault(this, document.getElementById('MsgIsi4'));" id="TxtIsi4">
                        <?php
                            $_sql = "SELECT perpustakaan_jenis_buku.id_jenis,perpustakaan_jenis_buku.nama_jenis FROM perpustakaan_jenis_buku ORDER BY perpustakaan_jenis_buku.nama_jenis";
                            $hasil=bukaquery($_sql);
                            if($action == "UBAH"){
                                echo "<option id='TxtIsi4' value='$id_jenis'>$id_jenis ".getOne("select perpustakaan_jenis_buku.nama_jenis FROM perpustakaan_jenis_buku where perpustakaan_jenis_buku.id_jenis='$id_jenis'")."</option>";
                            }
                            while($baris = mysqli_fetch_array($hasil)) {
                                echo "<option id='TxtIsi4' value='$baris[0]'>$baris[0] $baris[1]</option>";
                            }
                        ?>
                    </select>
                    <span id="MsgIsi4" style="color:#CC0000; font-size:10px;"></span>
                </td>
                <td width="15%" >File Ebook(PDF)</td>
                <td width="35%">
                <?php if($action == "UBAH"){ ?>
                        :&nbsp;<input name="berkas" class="text" type="file" class="inputbox" value="<?php echo isset($berkas)?$berkas:NULL;?>" size="40" maxlength="200" accept="application/pdf"/>
                <?php }else{ ?>
                        :&nbsp;<input name="berkas" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi9'));" type=file id="TxtIsi9" class="inputbox" value="<?php echo isset($berkas)?$berkas:NULL;?>" size="40" maxlength="200" accept="application/pdf"/>
                        <span id="MsgIsi9" style="color:#CC0000; font-size:10px;"></span>
                <?php } ?>
                </td>
            </tr> 
        </table>
        <div align="center"><input name=BtnSimpan type=submit class="button" value="&nbsp;&nbsp;Simpan&nbsp;&nbsp;">&nbsp<input name=BtnKosong type=reset class="button" value="&nbsp;&nbsp;Kosong&nbsp;&nbsp;"></div>
        <?php
            $BtnSimpan=isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
            if (isset($BtnSimpan)) {
                $kode_ebook         = validTeks4(trim(isset($_POST['kode_ebook'])?$_POST['kode_ebook']:""),10);
                $kode_ebook2        = validTeks4(trim(isset($_POST['kode_ebook2'])?$_POST['kode_ebook2']:""),10);
                $judul_ebook        = validTeks4(trim(isset($_POST['judul_ebook'])?$_POST['judul_ebook']:""),200);
                $jml_halaman        = validTeks4(trim(isset($_POST['jml_halaman'])?$_POST['jml_halaman']:""),5);
                $kode_penerbit      = validTeks4(trim(isset($_POST['kode_penerbit'])?$_POST['kode_penerbit']:""),10);
                $kode_pengarang     = validTeks4(trim(isset($_POST['kode_pengarang'])?$_POST['kode_pengarang']:""),7);
                $id_jenis           = validTeks4(trim(isset($_POST['id_jenis'])?$_POST['id_jenis']:""),5);
                $id_kategori        = validTeks4(trim(isset($_POST['id_kategori'])?$_POST['id_kategori']:""),5);
                $thn_terbit         = validTeks4(trim(isset($_POST['thn_terbit'])?$_POST['thn_terbit']:""),4);
                $berkas             = "pages/upload/".(isset($_FILES['berkas']['name'])?namaUploadAcak($_FILES['berkas']['name']):"");
                if ((!empty($kode_ebook))&&(!empty($judul_ebook))&&(!empty($jml_halaman))&&(!empty($kode_penerbit))&&(!empty($kode_pengarang))&&(!empty($id_jenis))&&(!empty($id_kategori))&&(!empty($berkas))) {
                    switch($action) {
                        case "TAMBAH":
                            if(strtolower(substr($berkas,-4))==".pdf"){
                                if($_FILES['berkas']['type'] == 'application/pdf'){
                                    if((@mime_content_type($_FILES['berkas']['tmp_name'])== 'application/pdf')&&validIsiUpload($_FILES['berkas']['tmp_name'])){
                                        try {
                                            if(Tambah(" perpustakaan_ebook "," '$kode_ebook', '$judul_ebook', '$jml_halaman', '$kode_penerbit', '$kode_pengarang', '$thn_terbit', '$id_kategori', '$id_jenis', '$berkas' "," Koleksi Ebook ")){
                                                if(!@move_uploaded_file($_FILES['berkas']['tmp_name'],$berkas)){
                                                    Hapus2(" perpustakaan_ebook ","berkas='$berkas'");
                                                    echo "<b style='color:red'>Gagal menyimpan berkas, silahkan ulangi</b>";
                                                }
                                            }
                                            echo"<meta http-equiv='refresh' content='1;URL=?act=List&action=TAMBAH'>";
                                        } catch(mysqli_sql_exception $e) {
                                            if($e->getCode()==1062){
                                                echo "<b style='color:red'>Kode ebook sudah ada..!!!</b>";
                                            }else{
                                                echo "<b style='color:red'>Gagal menyimpan</b>";
                                            }
                                        }
                                    }else{
                                        echo "Berkas harus pdf";
                                    }
                                }else{
                                    echo "Berkas harus pdf";
                                }
                            }else{
                                echo "Berkas harus pdf";
                            }   
                            break;
                        case "UBAH":
                            $berkaslama = "";
                            if($berkas=="pages/upload/"){
                                $ph="";
                            }else if($berkas<>"pages/upload/"){
                                $ph=",berkas='$berkas'";
                                $berkaslama = getOne("select perpustakaan_ebook.berkas from perpustakaan_ebook where perpustakaan_ebook.kode_ebook='$kode_ebook2'");
                            }
                            if(($ph=="")||(strtolower(substr($berkas,-4))==".pdf")){
                                if(($ph=="")||($_FILES['berkas']['type'] == 'application/pdf')){
                                    if(($ph=="")||((@mime_content_type($_FILES['berkas']['tmp_name'])== 'application/pdf')&&validIsiUpload($_FILES['berkas']['tmp_name']))){
                                        try {
                                            if(Ubah(" perpustakaan_ebook ","kode_ebook='$kode_ebook',judul_ebook='$judul_ebook',jml_halaman='$jml_halaman',kode_penerbit='$kode_penerbit',kode_pengarang='$kode_pengarang',thn_terbit='$thn_terbit',id_kategori='$id_kategori',id_jenis='$id_jenis' $ph where kode_ebook='$kode_ebook2'"," Koleksi Ebook ")){
                                                if($ph!=""){
                                                    if(@move_uploaded_file($_FILES['berkas']['tmp_name'],$berkas)){
                                                        hapusBerkasLama("pages/upload/",$berkaslama,"perpustakaan_ebook","berkas");
                                                    }else{
                                                        EditData(" perpustakaan_ebook "," berkas='$berkaslama' where kode_ebook='$kode_ebook' ");
                                                        $gagalberkas = true;
                                                        echo "<br/><b style='color:red'>Berkas gagal diupload, berkas lama tetap dipakai</b>";
                                                    }
                                                }
                                            }
                                            if(empty($gagalberkas)){
                                                echo"<meta http-equiv='refresh' content='1;URL=?act=List&action=TAMBAH'>";
                                            }
                                        } catch(mysqli_sql_exception $e) {
                                            echo "<b style='color:red'>Gagal mengubah</b>";
                                        }
                                    }else{
                                        echo "Berkas harus pdf";
                                    }
                                }else{
                                    echo "Berkas harus pdf";
                                }
                            }else{
                                echo "Berkas harus pdf";
                            } 
                            break;
                    }                        
                }else if ((empty($kode_ebook))||(empty($judul_ebook))||(empty($jml_halaman))||(empty($kode_penerbit))||(empty($kode_pengarang))||(empty($id_jenis))||(empty($id_kategori))||(empty($berkas))){
                    echo 'Semua field harus isi..!!!';
                }
            }
        ?>
    </form>
    <div style="width: 100%; height: 72%; overflow: auto;">
    <?php
        $_sql = "select perpustakaan_ebook.kode_ebook, perpustakaan_ebook.judul_ebook, perpustakaan_ebook.jml_halaman, 
               perpustakaan_penerbit.nama_penerbit, perpustakaan_pengarang.nama_pengarang, perpustakaan_ebook.thn_terbit,
               perpustakaan_kategori.nama_kategori, perpustakaan_jenis_buku.nama_jenis,perpustakaan_ebook.berkas from perpustakaan_ebook inner join perpustakaan_penerbit 
               inner join perpustakaan_jenis_buku inner join perpustakaan_kategori inner join perpustakaan_pengarang 
               on perpustakaan_ebook.kode_penerbit=perpustakaan_penerbit.kode_penerbit and perpustakaan_ebook.kode_pengarang=perpustakaan_pengarang.kode_pengarang 
               and perpustakaan_ebook.id_kategori=perpustakaan_kategori.id_kategori and perpustakaan_ebook.id_jenis=perpustakaan_jenis_buku.id_jenis 
               where perpustakaan_ebook.kode_ebook like '%$keyword%' 
                or perpustakaan_ebook.judul_ebook like '%$keyword%' 
                or perpustakaan_ebook.jml_halaman like '%$keyword%' 
                or perpustakaan_penerbit.nama_penerbit like '%$keyword%' 
                or perpustakaan_pengarang.nama_pengarang like '%$keyword%' 
                or perpustakaan_ebook.thn_terbit like '%$keyword%' 
                or perpustakaan_kategori.nama_kategori like '%$keyword%' 
                or perpustakaan_jenis_buku.nama_jenis like '%$keyword%' order by perpustakaan_ebook.kode_ebook ";
        $hasil=bukaquery($_sql);
        $jumlah=mysqli_num_rows($hasil);

        if($jumlah!=0) {
            echo "<table width='100%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <tr class='head2'>
                        <td width='9%'><div align='center'>Proses</div></td>
                        <td width='8%'><div align='center'>Kode Ebook</div></td>
                        <td width='31%'><div align='center'>Judul Ebook</div></td>
                        <td width='4%'><div align='center'>Halaman</div></td>
                        <td width='11%'><div align='center'>Penerbit</div></td>
                        <td width='11%'><div align='center'>Pengarang</div></td>
                        <td width='4%'><div align='center'>Terbit</div></td>
                        <td width='11%'><div align='center'>Kategori</div></td>
                        <td width='11%'><div align='center'>Jenis</div></td>
                    </tr>";
            while($baris = mysqli_fetch_array($hasil)) {                        
              echo "<tr class='isi'>
                        <td valign='top'>
                            <center>
                            <a href='?act=List&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("kode_ebook"=>str_replace(" ","_",$baris[0]))),"e")."'>[edit]</a>
                            <a href='?act=List&action=HAPUS&iyem=".encrypt_decrypt(json_encode(array("kode_ebook"=>str_replace(" ","_",$baris[0]))),"e")."'>[hapus]</a>
                            <a target=_blank href=../ebook/pages/upload/".$baris["berkas"].">[File]</a>
                            </center>
                        </td>
                        <td align='left'>".$baris["kode_ebook"]."</td>
                        <td align='left'>".$baris["judul_ebook"]."</td>
                        <td align='center'>".$baris["jml_halaman"]."</td>
                        <td align='left'>".$baris["nama_penerbit"]."</td>
                        <td align='left'>".$baris["nama_pengarang"]."</td>
                        <td align='center'>".$baris["thn_terbit"]."</td>
                        <td align='left'>".$baris["nama_kategori"]."</td>
                        <td align='left'>".$baris["nama_jenis"]."</td>
                   </tr>";
            }
            echo "</table>";
        } else {
            echo "<table width='100%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <tr class='head2'>
                        <td width='9%'><div align='center'>Proses</div></td>
                        <td width='8%'><div align='center'>Kode Ebook</div></td>
                        <td width='31%'><div align='center'>Judul Ebook</div></td>
                        <td width='4%'><div align='center'>Halaman</div></td>
                        <td width='11%'><div align='center'>Penerbit</div></td>
                        <td width='11%'><div align='center'>Pengarang</div></td>
                        <td width='4%'><div align='center'>Terbit</div></td>
                        <td width='11%'><div align='center'>Kategori</div></td>
                        <td width='11%'><div align='center'>Jenis</div></td>
                    </tr>
                 </table>";
        }
    ?>
    </div>
    <?php
        if ($action=="HAPUS") {
            try {
                $kondisihapus = "kode_ebook='".validTeks4((isset($iyem['kode_ebook'])?$iyem['kode_ebook']:""),10)."'";
                $filehapus    = getOne("select perpustakaan_ebook.berkas from perpustakaan_ebook where $kondisihapus");
                Hapus(" perpustakaan_ebook ",$kondisihapus,"?act=List&action=TAMBAH");
                if((!empty($filehapus))&&is_file($filehapus)){
                    unlink($filehapus);
                }
            } catch(mysqli_sql_exception $e) {
                echo "<b style='color:red'>Gagal menghapus</b>";
            }
        }
        
        echo("<table width='100%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                <tr class='head'>
                    <td><div align='left'>Data : $jumlah</div></td>                        
                </tr>     
             </table>");
    ?>
</div>
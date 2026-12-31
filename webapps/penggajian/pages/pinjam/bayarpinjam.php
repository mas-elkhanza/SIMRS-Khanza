<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();
?>
<div id="post">
    <div class="entry">
        <?php
            $action         = validTeks(isset($_GET['action'])?$_GET['action']:NULL);
            $tanggal        = validTeks(isset($iyem['tanggal'])?$iyem['tanggal']:NULL);
            $id             = validTeks(isset($iyem['id'])?$iyem['id']:NULL);
            $_sql2          = "SELECT peminjaman_koperasi.id,peminjaman_koperasi.banyak_angsur,peminjaman_koperasi.pinjaman,peminjaman_koperasi.pokok,peminjaman_koperasi.jasa,
                               peminjaman_koperasi.tanggal,peminjaman_koperasi.status FROM peminjaman_koperasi where peminjaman_koperasi.id='$id' and peminjaman_koperasi.tanggal='$tanggal'";
            $hasil2         = bukaquery($_sql2);
            $baris2         = mysqli_fetch_row($hasil2);
            @$id            = $baris2[0];
            @$banyak_angsur = $baris2[1];
            @$pinjaman      = $baris2[2];
            @$pokok         = $baris2[3];
            @$jasa          = $baris2[4];
            @$setoran       = $baris2[4]+$baris2[3];
            @$status        = $baris2[6];          
            $_sql           = "SELECT pegawai.nik,pegawai.nama FROM pegawai where pegawai.id='$id'";
            $hasil          = bukaquery($_sql);
            $baris          = mysqli_fetch_row($hasil);
            $_sqlj          = "select count(angsuran_koperasi.id),sum(angsuran_koperasi.pokok) from angsuran_koperasi where angsuran_koperasi.id='$id' and angsuran_koperasi.tanggal_pinjam='$tanggal' group by angsuran_koperasi.id";
            $hasilj         = bukaquery($_sqlj);
            $barisj         = mysqli_fetch_array($hasilj);
            @$jml_sdh_angsur= $barisj[0];
            @$sdh_setor     = $barisj[1];
            @$sisa_pinjam   = $pinjaman-($jml_sdh_angsur*$pokok);
        ?>
        <div align='center' class='link'>                          
            <a href=?act=DetailPinjam&action=TAMBAH&iyem=<?php echo encrypt_decrypt(json_encode(array("id"=>$id)),"e"); ?>>| List History Pinjam |</a>
            <a href=?act=HomeAdmin>| Menu Utama |</a>
        </div>
        <table width="100%" align="center">
            <tr class="head">
                <td width="31%" >NIP</td><td width="">:</td>
                <td width="67%"><?php echo @$baris[0];?></td>
            </tr>
            <tr class="head">
                <td width="31%">Nama</td><td width="">:</td>
                <td width="67%"><?php echo @$baris[1];?></td>
            </tr>
            <tr class="head">
                <td width="31%" >Tanggal Pinjam</td><td width="">:</td>
                <td width="67%"><?php echo $tanggal;?></td>
            </tr>
            <tr class="head">
                <td width="31%" >Jml.Angsuran</td><td width="">:</td>
                <td width="67%"><?php echo $banyak_angsur;?></td>
            </tr>
            <tr class="head">
                <td width="31%" >Jml.Pinjaman</td><td width="">:</td>
                <td width="67%"><?php echo formatDuit($pinjaman);?></td>
            </tr>
            <tr class="head">
                <td width="31%" >Pokok</td><td width="">:</td>
                <td width="67%"><?php echo formatDuit($pokok);?></td>
            </tr>
            <tr class="head">
                <td width="31%" >Jasa</td><td width="">:</td>
                <td width="67%"><?php echo formatDuit($jasa);?></td>
            </tr>
            <tr class="head">
                <td width="31%" >Setoran</td><td width="">:</td>
                <td width="67%"><?php echo formatDuit($setoran);?></td>
            </tr>
            <tr class="head">
                <td width="31%" >Status Pinjaman</td><td width="">:</td>
                <td width="67%"><?php echo $status;?></td>
            </tr>
            <tr class="head">
                <td width="31%" >Jml.Sdh Diangsur</td><td width="">:</td>
                <td width="67%"><?php echo formatDec($jml_sdh_angsur);?></td>
            </tr>
            <tr class="head">
                <td width="31%" >Ttl.Sdh Diangsur</td><td width="">:</td>
                <td width="67%"><?php echo formatDuit($sdh_setor);?></td>
            </tr>
            <tr class="head">
                <td width="31%" >Sisa Pinjaman</td><td width="">:</td>
                <td width="67%"><?php echo formatDuit($sisa_pinjam);?></td>
            </tr>
        </table>     
    </div>      
    <form onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
        <?php 
            echo "<input type=hidden name=id value=$id>
                  <input type=hidden name=setoran value=$setoran>
                  <input type=hidden name=pinjaman value=$pinjaman>
                  <input type=hidden name=action value=$action>
                  <input type=hidden name=tanggal value=$tanggal>
                  <input type=hidden name=pokok value=$pokok>
                  <input type=hidden name=jasa value=$jasa>";
        ?>
        <table width="100%" align="center">		
            <tr class="head">
                <td width="31%" >No.Angsuran Terakhir</td><td width="">:</td>
                <td width="67%"><input name="banyak_angsur" class="text" type=text  size="10" maxlength="4" autofocus/>
                <input name=BtnGenerate type=submit class="button" value="Generate">
                </td>
            </tr>
        </table> 
    </form>
    <?php
         $BtnGenerate=isset($_POST['BtnGenerate'])?$_POST['BtnGenerate']:NULL;
         if (isset($BtnGenerate)) {
            $id            = validTeks(trim(isset($_POST['id'])?$_POST['id']:""));
            $tanggal       = validTeks(trim(isset($_POST['tanggal'])?$_POST['tanggal']:""));
            $pokok         = validangka(trim(isset($_POST['pokok'])?$_POST['pokok']:""));
            $jasa          = validangka(trim(isset($_POST['jasa'])?$_POST['jasa']:""));
            $banyak_angsur = validangka(trim(isset($_POST['banyak_angsur'])?$_POST['banyak_angsur']:""));
            $maksangsur    = isset($baris2[1])?intval($baris2[1]):0;
            if(intval($banyak_angsur)>$maksangsur){
                $banyak_angsur = $maksangsur;
            }
            $_sql          = "SELECT * FROM set_tahun";
            $hasil         = bukaquery($_sql);
            $baris         = mysqli_fetch_row($hasil);
            $tahun         = empty($baris[0])?date("Y"):$baris[0];
            $bulan         = empty($baris[1])?date("m"):$baris[1];
            $periodeangsur = date("Y-m",mktime(0,0,0,intval($bulan)+1,1,intval($tahun)));
            for($interval=1; $interval<=$banyak_angsur; $interval++){
                try{
                    InsertData(" angsuran_koperasi ","'$id','$tanggal',DATE_SUB('$periodeangsur-05',INTERVAL $interval MONTH),'$pokok','$jasa'");
                }catch(mysqli_sql_exception $e){
                    if($e->getCode()!=1062){
                        echo "<b style='color:red'>Gagal menyimpan angsuran</b>";
                        break;
                    }
                }
            }
            EditData(" peminjaman_koperasi "," status=if(pinjaman<=(select ifnull(sum(angsuran_koperasi.pokok),0) from angsuran_koperasi where angsuran_koperasi.id='$id' and angsuran_koperasi.tanggal_pinjam='$tanggal'),'Lunas','Belum Lunas') WHERE id='$id' and tanggal='$tanggal' ");
            echo "<html><head><title></title><meta http-equiv='refresh' content='2;URL=?act=BayarPinjam&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$id,"tanggal"=>$tanggal)),"e")."'></head><body></body></html>";
         }
    ?>
    <div style="width: 100%; height: 29%; overflow: auto;">  
    <?php
        $_sql   = "select angsuran_koperasi.id,angsuran_koperasi.tanggal_pinjam,angsuran_koperasi.tanggal_angsur,angsuran_koperasi.pokok,angsuran_koperasi.jasa from angsuran_koperasi where angsuran_koperasi.id='$id' and angsuran_koperasi.tanggal_pinjam='$tanggal'";
        $hasil  = bukaquery($_sql);
        $jumlah = mysqli_num_rows($hasil);
        if($jumlah!=0) {
            echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <tr class='head'>
                        <td width='10%'><div align='center'>Proses</div></td>
                        <td width='5%'><div align='center'>No.</div></td>
                        <td width='15%'><div align='center'>Tgl.Angsur</div></td>
                        <td width='23%'><div align='center'>Pokok</div></td>
                        <td width='23%'><div align='center'>Jasa</div></td>
                        <td width='24%'><div align='center'>Angsuran</div></td>
                    </tr>";
            $i=1;
            while($baris = mysqli_fetch_array($hasil)) {
              echo "<tr class='isi' title='$baris[2], $baris[3], $baris[4]'>
                        <td>
                            <center>";?>
                            <a href="?act=BayarPinjam&action=HAPUS&iyem=<?php echo encrypt_decrypt(json_encode(array("pinjaman"=>$pinjaman,"id"=>$baris[0],"tanggal_pinjam"=>$baris[1],"tanggal_angsur"=>$baris[2])),"e"); ?>" >[hapus]</a>
                    <?php
                    echo "</center>
                        </td>
                        <td>$i</td>
                        <td>$baris[2]</td>
                        <td>".formatDuit($baris[3])."</td>
                        <td>".formatDuit($baris[4])."</td>
                        <td>".formatDuit($baris[3]+$baris[4])."</td>
                   </tr>";$i++;
            }
            echo "</table>";
        } else {
            echo "<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <tr class='head'>
                        <td width='10%'><div align='center'>Proses</div></td>
                        <td width='5%'><div align='center'>No.</div></td>
                        <td width='15%'><div align='center'>Tgl.Angsur</div></td>
                        <td width='23%'><div align='center'>Pokok</div></td>
                        <td width='23%'><div align='center'>Jasa</div></td>
                        <td width='24%'><div align='center'>Angsuran</div></td>
                    </tr>
                  </table>";
        }
    ?>
    </div>
    <?php
        if ($action=="HAPUS") {
            try {
                $idhapus       = validTeks(isset($iyem["id"])?$iyem["id"]:"");
                $tanggalangsur = validTeks(isset($iyem["tanggal_angsur"])?$iyem["tanggal_angsur"]:"");
                $tanggalpinjam = validTeks(isset($iyem["tanggal_pinjam"])?$iyem["tanggal_pinjam"]:"");
                HapusAll(" angsuran_koperasi where id ='$idhapus' and tanggal_angsur='$tanggalangsur' ");	
                EditData(" potongan "," angkop='0' WHERE id='$idhapus' and tahun=year(DATE_SUB('$tanggalangsur',INTERVAL 1 MONTH)) and bulan=MONTH(DATE_SUB('$tanggalangsur',INTERVAL 1 MONTH)) ");	
                if(validangka(isset($iyem["pinjaman"])?$iyem["pinjaman"]:"")<=getOne("select sum(pokok) from angsuran_koperasi where id ='$idhapus' and tanggal_pinjam='$tanggalpinjam'  group by id")){
                    Ubah(" peminjaman_koperasi "," status='Lunas' WHERE id ='$idhapus' and tanggal='$tanggalpinjam' "," Potongan ");
                }else{
                    Ubah(" peminjaman_koperasi "," status='Belum Lunas' WHERE id ='$idhapus' and tanggal='$tanggalpinjam' "," Potongan ");
                }
                echo "<html><head><title></title><meta http-equiv='refresh' content='2;URL=?act=BayarPinjam&action=TAMBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>$idhapus,"tanggal"=>$tanggalpinjam)),"e")."'></head><body></body></html>";
            } catch(mysqli_sql_exception $e) {
                echo "<b style='color:red'>Gagal menghapus</b>";
            }
        }

        echo("<table width='99.6%' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                <tr class='head'>
                    <td><div align='left'>Data : $jumlah <a target=_blank href=../penggajian/pages/pinjam/LaporanBayarPinjam.php?iyem=".encrypt_decrypt(json_encode(array("id"=>$id,"tanggal"=>$tanggal)),"e").">| Laporan |</a> </div></td>                        
                </tr>     
             </table>");
    ?>
</div>
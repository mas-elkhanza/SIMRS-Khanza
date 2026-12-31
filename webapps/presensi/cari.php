<?php
    $iyem = json_decode((string)encrypt_decrypt(isset($_GET['iyem'])?$_GET['iyem']:"","d"),true);
    $iyem = is_array($iyem)?$iyem:array();
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"cari.php")){
        exit(header("Location:index.php"));
    }
?>
<div class="t">
<div class="b">
<div class="l">
<div class="r">
<div class="bl">
<div class="br">
<div class="tl">
<div class="tr">
<div class="y">

<div id="post">
    <h1 class="title">:: Data Presensi ::</h1>
    <div class="entry">     
        <form name="frm_aturadmin" onsubmit="return validasiIsi();" method="post" action="" enctype=multipart/form-data>
        <?php
                antisqlinjection("?page=ListPesan");
                echo "";                
                $action       = isset($_GET['action'])?validTeks($_GET['action']):NULL;
                $keyword      = validTeks(isset($iyem['keyword'])?$iyem['keyword']:NULL);
                $Thnawal      = validTeks(isset($iyem['Thnawal'])?$iyem['Thnawal']:NULL);                
                if($Thnawal==""){
                    $Thnawal=date('Y');
                }                
                $Blnawal      = validTeks(isset($iyem['Blnawal'])?$iyem['Blnawal']:NULL);
                if($Blnawal==""){
                    $Blnawal=date('m');
                } 

                echo "<input type=hidden name=action value=$action>";
        ?>
            <table width="100%" align="center">
                <tr class="head">
                    <td width="20%" >Bulan Presensi</td><td width="">:</td>
                    <td width="80%">
                        <select name="Thnawal" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" id="TxtIsi1">
                             <?php
                                echo "<option id='TxtIsi1' value=$Thnawal>$Thnawal</option>";
                                loadThn2();
                             ?>
                        </select>
                        <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
			<select name="Blnawal" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" id="TxtIsi1">
                             <?php
                                echo "<option id='TxtIsi1' value=$Blnawal>$Blnawal</option>";
                                loadBln2();
                             ?>
                        </select>
                        <span id="MsgIsi2" style="color:#CC0000; font-size:10px;"></span>
                    </td>
                </tr>
                <tr class="head">
                    <td width="20%" >Keyword</td><td width="">:</td>
                    <td width="80%"><input name="keyword" class="text" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" type=text id="TxtIsi1" value="<?php echo $keyword;?>" size="50" maxlength="250" pattern="[a-zA-Z0-9, ./@_]{1,200}" title=" a-zA-Z0-9, ./@_ (Maksimal 200 karakter)" autocomplete="off"/></td>
                </tr> 
            </table>
              <div align="center"><input name=BtnCari type=submit class="button" value="Cari"/></div>
            <br/>
            
            
    <div style="width: 100%; height: 350px; overflow: auto; ">

    <?php     
        $order= isset($iyem['order'])?cleankar($iyem['order']):NULL;
        if (empty($order)) $order=1;
        
        $urut="pegawai.nik asc";
        if($order==1){
            $urut="pegawai.nik asc";
        }elseif($order==2){
            $urut="pegawai.nik desc";
        }elseif($order==3){
            $urut="pegawai.nama asc";
        }elseif($order==4){
            $urut="pegawai.nama desc";
        }elseif($order==5){
            $urut="rekap_presensi.shift asc";
        }elseif($order==6){
            $urut="rekap_presensi.shift desc";
        }elseif($order==7){
            $urut="rekap_presensi.jam_datang asc";
        }elseif($order==8){
            $urut="rekap_presensi.jam_datang desc";
        }elseif($order==9){
            $urut="rekap_presensi.jam_pulang asc";
        }elseif($order==10){
            $urut="rekap_presensi.jam_pulang desc";
        }elseif($order==11){
            $urut="rekap_presensi.status asc";
        }elseif($order==12){
            $urut="rekap_presensi.status desc";
        }elseif($order==13){
            $urut="rekap_presensi.keterlambatan asc";
        }elseif($order==14){
            $urut="rekap_presensi.keterlambatan desc";
        }elseif($order==15){
            $urut="rekap_presensi.durasi asc";
        }elseif($order==16){
            $urut="rekap_presensi.durasi desc";
        }
        
        $BtnCari=isset($_POST['BtnCari'])?$_POST['BtnCari']:NULL;
        if (isset($BtnCari)) {      
              $keyword= validTeks(trim(isset($_POST['keyword'])?$_POST['keyword']:""));
              $Thnawal= validTeks(trim(isset($_POST['Thnawal'])?$_POST['Thnawal']:""));
              $Blnawal= validTeks(trim(isset($_POST['Blnawal'])?$_POST['Blnawal']:""));           
              
              echo "<meta http-equiv='refresh' content='1;URL=?page=Cari&iyem=".encrypt_decrypt(json_encode(array("Thnawal"=>$Thnawal,"Blnawal"=>$Blnawal,"keyword"=>$keyword)),"e")."'>";
        }
        $tglawal    = sprintf("%04d-%02d-01",intval($Thnawal),intval($Blnawal));
        $say        = " rekap_presensi.jam_datang between '$tglawal 00:00:00' and '".date("Y-m-t",strtotime($tglawal))." 23:59:59'";
        $isicari    = array("Thnawal"=>substr($tglawal,0,4),"Blnawal"=>substr($tglawal,5,2),"keyword"=>$keyword);
        $_sql       = "SELECT pegawai.id, pegawai.nik, pegawai.nama, rekap_presensi.shift,
                        rekap_presensi.jam_datang, rekap_presensi.jam_pulang, rekap_presensi.status, 
                        rekap_presensi.keterlambatan, rekap_presensi.durasi,rekap_presensi.keterangan,
                        rekap_presensi.photo  from pegawai 
                        inner join rekap_presensi on pegawai.id=rekap_presensi.id                 
                        where $say and (pegawai.nik like '%".$keyword."%' or
                        pegawai.nama like '%".$keyword."%' or
                        rekap_presensi.shift like '%".$keyword."%' or
                        rekap_presensi.jam_datang like '%".$keyword."%' or
                        rekap_presensi.status like '%".$keyword."%' or
                        rekap_presensi.keterlambatan like '%".$keyword."%') order by $urut,rekap_presensi.jam_datang   ";                 

       
        $hasil=bukaquery($_sql);
        $jumlah=mysqli_num_rows($hasil);
        
        if($jumlah!=0) { 
            $i=1;
            $total=0;
            echo "<table width='1600px' border='0' align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <tr class='head'>
                        <td width='20px'><div align='center'><font size='2' face='Comic Sans Ms'><strong>No</strong></font></div></td>
                        <td width='100px'><div align='center'><font size='2' face='Comic Sans Ms'><strong> <a href='?page=Cari&iyem=".encrypt_decrypt(json_encode($isicari+array("order"=>"1")),"e")."'> < </a> NIK<a href='?page=Cari&iyem=".encrypt_decrypt(json_encode($isicari+array("order"=>"2")),"e")."'> > </a> </strong></font></div></td>
                        <td width='200px'><div align='center'><font size='2' face='Comic Sans Ms'><strong> <a href='?page=Cari&iyem=".encrypt_decrypt(json_encode($isicari+array("order"=>"3")),"e")."'> < </a> Nama <a href='?page=Cari&iyem=".encrypt_decrypt(json_encode($isicari+array("order"=>"4")),"e")."'> > </a> </strong></font></div></td>
                        <td width='70px'><div align='center'><font size='2' face='Comic Sans Ms'><strong> <a href='?page=Cari&iyem=".encrypt_decrypt(json_encode($isicari+array("order"=>"5")),"e")."'> < </a> Shift <a href='?page=Cari&iyem=".encrypt_decrypt(json_encode($isicari+array("order"=>"6")),"e")."'> > </a> </strong></font></div></td>
                        <td width='100px'><div align='center'><font size='2' face='Comic Sans Ms'><strong> <a href='?page=Cari&iyem=".encrypt_decrypt(json_encode($isicari+array("order"=>"7")),"e")."'> < </a> Jam Datang <a href='?page=Cari&iyem=".encrypt_decrypt(json_encode($isicari+array("order"=>"8")),"e")."'> > </a> </strong></font></div></td>
                        <td width='100px'><div align='center'><font size='2' face='Comic Sans Ms'><strong> <a href='?page=Cari&iyem=".encrypt_decrypt(json_encode($isicari+array("order"=>"9")),"e")."'> < </a> Jam Pulang <a href='?page=Cari&iyem=".encrypt_decrypt(json_encode($isicari+array("order"=>"10")),"e")."'> > </a> </strong></font></div></td>
                        <td width='100px'><div align='center'><font size='2' face='Comic Sans Ms'><strong> <a href='?page=Cari&iyem=".encrypt_decrypt(json_encode($isicari+array("order"=>"11")),"e")."'> < </a> Status <a href='?page=Cari&iyem=".encrypt_decrypt(json_encode($isicari+array("order"=>"12")),"e")."'> > </a> </strong></font></div></td>
                        <td width='100px'><div align='center'><font size='2' face='Comic Sans Ms'><strong> <a href='?page=Cari&iyem=".encrypt_decrypt(json_encode($isicari+array("order"=>"13")),"e")."'> < </a> Keterlambatan<a href='?page=Cari&iyem=".encrypt_decrypt(json_encode($isicari+array("order"=>"14")),"e")."'> > </a> </strong></font></div></td>
                        <td width='100px'><div align='center'><font size='2' face='Comic Sans Ms'><strong> <a href='?page=Cari&iyem=".encrypt_decrypt(json_encode($isicari+array("order"=>"15")),"e")."'> < </a> Durasi <a href='?page=Cari&iyem=".encrypt_decrypt(json_encode($isicari+array("order"=>"16")),"e")."'> > </a> </strong></font></div></td>
                        <td width='100px'><div align='center'><font size='2' face='Comic Sans Ms'><strong> Keterangan </strong></font></div></td>
                        <td width='100px'><div align='center'><font size='2' face='Comic Sans Ms'><strong> Photo </strong></font></div></td>
                    </tr>";
                    while($baris = mysqli_fetch_array($hasil)) {
                        $gb="-";
                        if($baris[10]=="pages/pegawai/"){
                            $gb="-";                            
                        }else{
                            $gb="<img src='$baris[10]' width='120px' height='120px'>";
                        }
                        echo "<tr class='isi' title='$baris[0], $baris[1], $baris[2], $baris[3], $baris[4], $baris[5], $baris[6], $baris[7]'>
                                <td valign='Top'>$i</td>
                                <td valign='Top'>$baris[1]</td>
                                <td valign='Top'>$baris[2]</td>   
                                <td valign='Top'>$baris[3]</td>         
                                <td valign='Top'>$baris[4]</td>         
                                <td valign='Top'>$baris[5]</td>         
                                <td valign='Top'>$baris[6]</td>         
                                <td valign='Top'>$baris[7]</td>         
                                <td valign='Top'>$baris[8]</td>        
                                <td valign='Top'>$baris[9]<br/>
                                    <a href=?page=GantiKeterangan&action=UBAH&iyem=".encrypt_decrypt(json_encode(array("id"=>str_replace(" ","_",$baris[0]),"jam_datang"=>str_replace(" ","_",$baris[4]))),"e").">[Ubah]</a>
                                </td>       
                                <td valign='Top' align='center'>$gb</td>                          
                             </tr>";$i++;
                    }
            echo "</table>";
            
        } else {echo "<b>Data presensi masih kosong !</b>";}

    ?>  
    
    </div>
              
 </form>
    <?php
        if(mysqli_num_rows($hasil)!=0) {
            echo"<table width='100%'  align='center' cellpadding='0' cellspacing='0' class='tbl_form'>
                    <tr class='isi13'>
                      <td width='40px' align='right'>Data : </td>
                      <td width='50px' align='left'>$jumlah</td>
                    </tr>
                </table>";
        }
    ?>
    </div>
</div>

</div>
</div>
</div>
</div>
</div>
</div>
</div>
</div>
</div>
<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"pages")){
        exit(header("Location:../index.php"));
    }
?>
<div class="block-header">
    <h2><center>UBAH PASSWORD</center></h2>
</div>
<div class="row clearfix">
    <div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
        <div class="card">
            <div class="body">
                <form action="" method="POST" onsubmit="return validasiIsi();">
                    <label for="TxtIsi1">Password Lama</label>
                    <div class="form-group">
                        <div class="form-line">
                            <input name="passwordlama" type="password" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" id="TxtIsi1" class="form-control" placeholder="Masukkan password lama..." pattern="[a-zA-Z0-9, ./@_]{1,65}" title=" a-zA-Z0-9, ./@_ (Maksimal 65 karakter)" maxlength="65" autocomplete="current-password" required/>
                            <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                        </div>
                    </div>
                    <label for="TxtIsi2">Password Baru</label>
                    <div class="form-group">
                        <div class="form-line">
                            <input name="passwordbaru" type="password" onkeydown="setDefault(this, document.getElementById('MsgIsi2'));" id="TxtIsi2" class="form-control" placeholder="Masukkan password baru..." pattern="[a-zA-Z0-9 ./_]{6,25}" title=" a-zA-Z0-9 ./_ (6 sampai 25 karakter)" maxlength="25" autocomplete="new-password" required/>
                            <span id="MsgIsi2" style="color:#CC0000; font-size:10px;"></span>
                        </div>
                    </div>
                    <label for="TxtIsi3">Ulangi Password Baru</label>
                    <div class="form-group">
                        <div class="form-line">
                            <input name="passwordbaruulangi" type="password" onkeydown="setDefault(this, document.getElementById('MsgIsi3'));" id="TxtIsi3" class="form-control" placeholder="Masukkan password baru sekali lagi..." pattern="[a-zA-Z0-9 ./_]{6,25}" title=" a-zA-Z0-9 ./_ (6 sampai 25 karakter)" maxlength="25" autocomplete="new-password" required/>
                            <span id="MsgIsi3" style="color:#CC0000; font-size:10px;"></span>
                        </div>
                    </div>
                    <center><button class="btn btn-success waves-effect" type="submit" name="BtnSimpan">Simpan</button></center>
                </form>
                <br>
                <center>Password ini sama dengan password login SIMRS Khanza di komputer rumah sakit</center>
            </div>
        </div>
    </div>
</div>
<?php
    $BtnSimpan = isset($_POST['BtnSimpan'])?$_POST['BtnSimpan']:NULL;
    if(isset($BtnSimpan)){
        $kodedokter         = validTeks4(encrypt_decrypt($_SESSION["ses_dokter"],"d"),20);
        $passwordlama       = isset($_POST['passwordlama'])?$_POST['passwordlama']:"";
        $passwordbaru       = isset($_POST['passwordbaru'])?$_POST['passwordbaru']:"";
        try {
            if(($passwordlama=="")||((string)getOne2("select AES_DECRYPT(user.password,'windi') from user where user.id_user=AES_ENCRYPT('$kodedokter','nur')")!==$passwordlama)){
                echo "<div class='row clearfix'>
                        <div class='col-lg-12 col-md-12 col-sm-12 col-xs-12'>
                            <div class='card'>
                                <div class='body bg-success'>
                                    <center><h4>Gagal mengubah password.<br>Password lama salah. Silahkan ulangi...!</h4></center>
                                </div>
                            </div>
                        </div>
                      </div>";
            }else if($passwordbaru!==(isset($_POST['passwordbaruulangi'])?$_POST['passwordbaruulangi']:"")){
                echo "<div class='row clearfix'>
                        <div class='col-lg-12 col-md-12 col-sm-12 col-xs-12'>
                            <div class='card'>
                                <div class='body bg-success'>
                                    <center><h4>Gagal mengubah password.<br>Password baru harus cocok. Silahkan ulangi...!</h4></center>
                                </div>
                            </div>
                        </div>
                      </div>";
            }else if((!preg_match("/^[a-zA-Z0-9 .\/_]{6,25}$/D",$passwordbaru))||(trim(validTeks4($passwordbaru,25))!==$passwordbaru)){
                echo "<div class='row clearfix'>
                        <div class='col-lg-12 col-md-12 col-sm-12 col-xs-12'>
                            <div class='card'>
                                <div class='body bg-success'>
                                    <center><h4>Gagal mengubah password.<br>Password baru 6 sampai 25 karakter, hanya huruf, angka, spasi, titik, garis miring dan garis bawah,<br>serta tidak memakai kata pass, value, input, meta, submit, union, concat atau md5. Silahkan ulangi...!</h4></center>
                                </div>
                            </div>
                        </div>
                      </div>";
            }else if($passwordbaru===$passwordlama){
                echo "<div class='row clearfix'>
                        <div class='col-lg-12 col-md-12 col-sm-12 col-xs-12'>
                            <div class='card'>
                                <div class='body bg-success'>
                                    <center><h4>Gagal mengubah password.<br>Password baru harus berbeda dengan password lama. Silahkan ulangi...!</h4></center>
                                </div>
                            </div>
                        </div>
                      </div>";
            }else{
                bukaquery2("update user set user.password=AES_ENCRYPT('$passwordbaru','windi') where user.id_user=AES_ENCRYPT('$kodedokter','nur')");
                echo "<div class='row clearfix'>
                        <div class='col-lg-12 col-md-12 col-sm-12 col-xs-12'>
                            <div class='card'>
                                <div class='body bg-success'>
                                    <center><h4>Password berhasil diubah...</h4></center>
                                </div>
                            </div>
                        </div>
                      </div>";
            }
        } catch(mysqli_sql_exception $e){
            echo "<div class='row clearfix'>
                    <div class='col-lg-12 col-md-12 col-sm-12 col-xs-12'>
                        <div class='card'>
                            <div class='body bg-success'>
                                <center><h4>Gagal mengubah password. Silahkan ulangi...!</h4></center>
                            </div>
                        </div>
                    </div>
                  </div>";
        }
    }
?>

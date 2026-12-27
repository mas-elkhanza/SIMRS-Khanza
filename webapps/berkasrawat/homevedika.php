<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"homevedika")){
        exit(header("Location:index.php"));
    }
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>Login V15</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
<!--===============================================================================================-->	
    <link rel="icon" type="image/png" href="images/icons/favicon.ico"/>
<!--===============================================================================================-->
    <link rel="stylesheet" type="text/css" href="fonts/font-awesome-4.7.0/css/font-awesome.min.css">
<!--===============================================================================================-->
    <link rel="stylesheet" type="text/css" href="fonts/Linearicons-Free-v1.0.0/icon-font.min.css">
<!--===============================================================================================-->
    <link rel="stylesheet" type="text/css" href="css/util.css">
    <link rel="stylesheet" type="text/css" href="css/main.css">
<!--===============================================================================================-->
</head>
<body>
    <div class="limiter">
        <div class="container-login100">
            <div class="wrap-login100">
                <div class="login100-form-title" style="background-image: url(images/bg-01.jpg);">
                    <span class="login100-form-title-1">
                            VEDIKA <?php echo getOne("select nama_instansi from setting")?>
                    </span>
                </div>

                <form class="login100-form validate-form" action="loginvedika.php?act=login"  method='post'  onSubmit="return validasiLogin();">
                    <div class="wrap-input100 validate-input m-b-26" data-validate="Username is required">
                        <span class="label-input100">ID User</span>
                        <input class="input100" type="password" name="usere" pattern="[a-zA-Z0-9, ./@_]{1,65}" title=" a-zA-Z0-9, ./@_ (Maksimal 65 karakter)" autocomplete="off" required placeholder="Enter username">
                        <span class="focus-input100"></span>
                    </div>

                    <div class="wrap-input100 validate-input m-b-18" data-validate = "Password is required">
                        <span class="label-input100">Password</span>
                        <input class="input100" type="password" name="passwordte" pattern="[a-zA-Z0-9, ./@_]{1,65}" title=" a-zA-Z0-9, ./@_ (Maksimal 65 karakter)" autocomplete="off" required placeholder="Enter password">
                        <span class="focus-input100"></span>
                    </div>

                    <div class="wrap-input100 validate-input m-b-18" data-validate = "Captcha is required">
                        <span class="label-input100">Captcha</span>
                        <img src="captcha.php" alt="Captcha" width="200" height="50"/>
                    </div>

                    <div class="wrap-input100 validate-input m-b-18" data-validate = "Captcha is required">
                        <span class="label-input100">Kode</span>
                        <input class="input100" type="text" name="inputcaptcha" pattern="[0-9]{6}" title="6 digit angka sesuai gambar" maxlength="6" autocomplete="off" required placeholder="Masukkan angka pada gambar">
                        <span class="focus-input100"></span>
                    </div>

                    <div class="container-login100-form-btn">
                        <input class="login100-form-btn" name="BtnOk" value="Log-in" type="submit"/>
                        &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                        <input class="login100-form-btn" name="BtnReset" value="Reset" type='reset'/>
                    </div>
                </form>
        </div>
        </div>
    </div>
	
<!--===============================================================================================-->
	<script src="../assets/vendor/jquery/jquery.min.js"></script>
<!--===============================================================================================-->
	<script src="js/main.js"></script>

</body>
</html>
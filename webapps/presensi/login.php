<?php
    if(strpos(strtolower(rawurldecode($_SERVER['REQUEST_URI'])),"login.php")){
        exit(header("Location:index.php"));
    }
?>
<div id="post">
    <h1 class="title">::[ Login Petugas Presensi ]::</h1>
    <div class="entry">
        <form name="frm_login" method="post" action="<?php echo iyemUrl("index.php?page=Login"); ?>" autocomplete="off">
            <table width="100%" align="center">
                <tr class="head">
                    <td width="31%">User</td><td>:</td>
                    <td width="67%"><input name="usere" class="text" type="text" maxlength="30" size="30" required/></td>
                </tr>
                <tr class="head">
                    <td width="31%">Password</td><td>:</td>
                    <td width="67%"><input name="passwordte" class="text" type="password" maxlength="30" size="30" required/></td>
                </tr>
                <tr class="head">
                    <td width="31%">Captcha</td><td>:</td>
                    <td width="67%"><img src="captcha.php" alt="Captcha" width="200" height="50"/><br/>
                        <input name="inputcaptcha" class="text" type="text" pattern="[0-9]{6}" title="6 digit angka sesuai gambar" maxlength="6" size="10" required/>
                    </td>
                </tr>
            </table>
            <div align="center"><input name="BtnLogin" type="submit" class="button" value="Login"/></div><br/>
            <?php
                if($pesanlogin!=""){
                    echo "<center><b>".htmlspecialchars($pesanlogin)."</b></center>";
                }
            ?>
        </form>
    </div>
</div>

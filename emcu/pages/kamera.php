<!DOCTYPE html>
<html>
<head>
    <title>Ambil Photo</title>
    <script src="../js/jquery.min.js"></script>
    <script src="../js/webcam.min.js"></script>
    <link rel="stylesheet" href="../css/bootstrap.min.css" />
    <style type="text/css">
        #results { padding: 0px; background:#EEFFEE; width: 490; height: 390 }
    </style>
</head>
<body>
    <div class="container">
        <h5 class="text-danger"><center>Pengambilan photo teman NIK : <?=htmlspecialchars(isset($_GET['nik'])?$_GET['nik']:'',ENT_QUOTES);?></center></h5>
        <form method="POST" action="storeImage.php" onsubmit="return validasiIsi();" enctype=multipart/form-data>
            <div class="row">
                <div class="col-md-6">
                    <div id="my_camera"></div>
                    <input type="hidden" name="nik" value="<?=htmlspecialchars(isset($_GET['nik'])?$_GET['nik']:'',ENT_QUOTES);?>">
                    <input type="hidden" name="image" class="image-tag" onkeydown="setDefault(this, document.getElementById('MsgIsi1'));" id="TxtIsi1">
                </div>
                <div class="col-md-6">
                    <div id="results"><h7 class="text-success"><center>Gambar yang diambil akan tampil disini</center></h7></div>
                    <span id="MsgIsi1" style="color:#CC0000; font-size:10px;"></span>
                </div>
                <div class="col-md-12 text-center">
                    <br>
                    <input type="button" class="btn btn-warning" value="Ambil" onClick="take_snapshot()">
                    <button class="btn btn-danger">Simpan</button>
                </div>
            </div>
        </form>
    </div>
    <script language="JavaScript">
        Webcam.set({
            width: 490,
            height: 390,
            image_format: 'jpeg',
            jpeg_quality: 90
        });

        Webcam.attach( '#my_camera' );

        function take_snapshot() {
            Webcam.snap( function(data_uri) {
                $(".image-tag").val(data_uri);
                document.getElementById('results').innerHTML = '<img src="'+data_uri+'"/>';
            } );
        }
    </script>
</body>
</html>


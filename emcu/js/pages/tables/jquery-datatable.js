$(function () {
    $('.js-basic-example').filter(function () { return this.tHead; }).DataTable({
        responsive: true
    });

    //Exportable table
    $('.js-exportable').filter(function () { return this.tHead; }).DataTable({
        dom: 'Bfrtip',
        responsive: true,
        buttons: [
            'copy', 'csv', 'excel', 'pdf', 'print'
        ]
    });
});
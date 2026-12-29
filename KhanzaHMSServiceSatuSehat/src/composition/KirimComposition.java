package composition;

import java.util.function.Supplier;

/**
 * Mengirim semua RME yang belum mempunyai ID Composition, berjalan di thread sendiri
 *
 * @author khanzasoft
 */
public class KirimComposition implements Runnable {
    private static volatile boolean berjalan=false;
    private static String tanggalcache="";
    private static KirimComposition antrean=null;
    private final String tanggal1,tanggal2;
    private final boolean update;

    private KirimComposition(String tanggal1,String tanggal2,boolean update) {
        this.tanggal1=tanggal1;
        this.tanggal2=tanggal2;
        this.update=update;
    }

    //bila pengiriman sebelumnya belum selesai, kirim data baru dilewati ke putaran berikutnya sedangkan update diantrekan
    public static synchronized void mulai(String tanggal1,String tanggal2,boolean update) {
        KirimComposition kiriman=new KirimComposition(tanggal1,tanggal2,update);
        if(berjalan){
            System.out.println("Pengiriman Composition sebelumnya belum selesai");
            if(update){
                antrean=kiriman;
            }
            return;
        }
        berjalan=true;
        Thread proses=new Thread(kiriman,"KirimComposition");
        proses.setDaemon(true);
        proses.start();
    }

    @Override
    public void run() {
        try {
            if(!tanggalcache.equals(tanggal2)){
                Composition.cekViaSatuSehat.kosongkanCache();
                tanggalcache=tanggal2;
            }
            Composition.cekViaSatuSehat.ulangiYangKosong();
            for(Supplier<Composition> rme:DAFTAR){
                try {
                    Composition composition=rme.get();
                    int jumlah=composition.jalankan(tanggal1,tanggal2);
                    if(jumlah>0){
                        System.out.println("Selesai kirim "+composition.getClass().getSimpleName()+" : "+jumlah+" data");
                    }
                    if(update){
                        jumlah=composition.jalankanUpdate(tanggal1,tanggal2);
                        if(jumlah>0){
                            System.out.println("Selesai update "+composition.getClass().getSimpleName()+" : "+jumlah+" data");
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Notifikasi Composition : "+e);
                }
            }
        } finally {
            selesai();
        }
    }

    private static synchronized void selesai() {
        berjalan=false;
        if(antrean!=null){
            KirimComposition berikutnya=antrean;
            antrean=null;
            mulai(berikutnya.tanggal1,berikutnya.tanggal2,berikutnya.update);
        }
    }

    private static final Supplier<Composition>[] DAFTAR=new Supplier[]{
        CompositionIGDPrimer::new,
        CompositionIGDSekunder::new,
        CompositionAwalKeperawatanIGD::new,
        CompositionAwalKeperawatanRalan::new,
        CompositionAwalKeperawatanGigi::new,
        CompositionAwalKeperawatanBayi::new,
        CompositionAwalKeperawatanKandungan::new,
        CompositionAwalKeperawatanPsikiatri::new,
        CompositionAwalKeperawatanGeriatri::new,
        CompositionAwalFisioterapi::new,
        CompositionTerapiWicara::new,
        CompositionTerapiOkupasi::new,
        CompositionPsikologi::new,
        CompositionPsikologiKlinis::new,
        CompositionBayiBaruLahir::new,
        CompositionAwalMedisIGD::new,
        CompositionMedisIGDPsikiatri::new,
        CompositionMCU::new,
        CompositionMedisRalanUmum::new,
        CompositionMedisRalanKandungan::new,
        CompositionMedisRalanAnak::new,
        CompositionMedisRalanTHT::new,
        CompositionMedisRalanPsikiatrik::new,
        CompositionMedisRalanPenyakitDalam::new,
        CompositionMedisRalanMata::new,
        CompositionMedisRalanNeurologi::new,
        CompositionMedisRalanOrthopedi::new,
        CompositionMedisRalanBedah::new,
        CompositionMedisRalanBedahMulut::new,
        CompositionMedisRalanGeriatri::new,
        CompositionMedisRalanKulitKelamin::new,
        CompositionMedisRalanParu::new,
        CompositionMedisRalanJantung::new,
        CompositionMedisRalanUrologi::new,
        CompositionMedisRalanGigi::new,
        CompositionMedisRalanRehabMedik::new,
        CompositionLayananKFR::new,
        CompositionLayananProgramKFR::new,
        CompositionUjiFungsiKFR::new,
        CompositionHemodialisa::new,
        CompositionPemeriksaanRalan::new,
        CompositionAwalKeperawatanRanap::new,
        CompositionAwalKeperawatanKandunganRanap::new,
        CompositionMedisRanapUmum::new,
        CompositionMedisRanapKandungan::new,
        CompositionMedisRanapNeonatus::new,
        CompositionAwalKeperawatanRanapBayi::new,
        CompositionMedisRanapPsikiatrik::new,
        CompositionMedisHemodialisa::new,
        CompositionMedisRanapJantung::new,
        CompositionAdmisiTOLAC::new,
        CompositionPenilaianBishop::new,
        CompositionEdukasiPasienKeluargaRJ::new,
        CompositionPerencanaanPemulangan::new,
        CompositionMonitoringTOLAC::new,
        CompositionCatatanObservasiIGD::new,
        CompositionCatatanObservasiCHBP::new,
        CompositionCatatanObservasiInduksiPersalinan::new,
        CompositionCatatanCekGDS::new,
        CompositionCatatanKeseimbanganCairan::new,
        CompositionCatatanCairanHemodialisa::new,
        CompositionPenilaianUlangNyeri::new,
        CompositionIntervensiNyeriFarmakologi::new,
        CompositionIntervensiNyeriNonFarmakologi::new,
        CompositionPemeriksaanObstetriRalan::new,
        CompositionPemeriksaanGinekologiRalan::new,
        CompositionCatatanKeperawatanRalan::new,
        CompositionPemeriksaanRanap::new,
        CompositionPemeriksaanObstetriRanap::new,
        CompositionPemeriksaanGinekologiRanap::new,
        CompositionCatatanObservasiRanap::new,
        CompositionCatatanObservasiRanapKebidanan::new,
        CompositionCatatanObservasiRanapPostPartum::new,
        CompositionCatatanObservasiBayi::new,
        CompositionCatatanObservasiHemodialisa::new,
        CompositionCatatanObservasiRestrainNonFarma::new,
        CompositionCatatanObservasiVentilator::new,
        CompositionCatatanKeperawatanRanap::new,
        CompositionKonsultasiMedik::new,
        CompositionKonsultasiPerawat::new,
        CompositionFollowUpDBD::new,
        CompositionMonitoringReaksiTranfusi::new,
        CompositionLaporanReaksiTransfusi::new,
        CompositionPenilaianLanjutanResikoJatuhDewasa::new,
        CompositionPenilaianLanjutanResikoJatuhAnak::new,
        CompositionPenilaianLanjutanResikoJatuhLansia::new,
        CompositionPenilaianLanjutanResikoJatuhGeriatri::new,
        CompositionPenilaianLanjutanResikoJatuhPsikiatri::new,
        CompositionPenilaianRisikoJatuhNeonatus::new,
        CompositionPenilaianLanjutanSkriningFungsional::new,
        CompositionPenilaianRisikoDekubitus::new,
        CompositionPenilaianTambahanGeriatri::new,
        CompositionPenilaianTambahanBunuhDiri::new,
        CompositionPenilaianTambahanPerilakuKekerasan::new,
        CompositionPenilaianTambahanMelarikanDiri::new,
        CompositionPemantauanPEWSAnak::new,
        CompositionPemantauanEWSDewasa::new,
        CompositionPemantauanMEOWSObstetri::new,
        CompositionPemantauanEWSNeonatus::new,
        CompositionPenilaianGRACE::new,
        CompositionPenilaianPreInduksi::new,
        CompositionChecklistPreOperasi::new,
        CompositionSignInSebelumAnestesi::new,
        CompositionTimeOutSebelumInsisi::new,
        CompositionSignOutSebelumMenutupLuka::new,
        CompositionChecklistPostOperasi::new,
        CompositionPenilaianPreOperasi::new,
        CompositionCatatanAnestesiSedasi::new,
        CompositionPenilaianPreAnestesi::new,
        CompositionChecklistKesiapanAnestesi::new,
        CompositionSkorAldrettePascaAnestesi::new,
        CompositionSkorStewardPascaAnestesi::new,
        CompositionSkorBromagePascaAnestesi::new,
        CompositionCatatanPengkajianPaskaOperasi::new,
        CompositionCatatanObservasiRuangOperasi::new,
        CompositionChecklistKriteriaMasukHCU::new,
        CompositionChecklistKriteriaKeluarHCU::new,
        CompositionChecklistKriteriaMasukICU::new,
        CompositionChecklistKriteriaKeluarICU::new,
        CompositionChecklistKriteriaMasukNICU::new,
        CompositionChecklistKriteriaKeluarNICU::new,
        CompositionChecklistKriteriaMasukPICU::new,
        CompositionChecklistKriteriaKeluarPICU::new,
        CompositionChecklistKriteriaMasukIsolasi::new,
        CompositionChecklistKriteriaKeluarIsolasi::new,
        CompositionHasilUSGKandungan::new,
        CompositionHasilUSGUrologi::new,
        CompositionHasilUSGKepala::new,
        CompositionHasilUSGNeonatus::new,
        CompositionHasilUSGGynecologi::new,
        CompositionHasilUSGAbdomen::new,
        CompositionHasilUSGTestis::new,
        CompositionHasilUSGMammae::new,
        CompositionHasilPemeriksaanEKG::new,
        CompositionHasilPemeriksaanSlitLamp::new,
        CompositionHasilPemeriksaanOCT::new,
        CompositionHasilPemeriksaanEcho::new,
        CompositionHasilPemeriksaanEchoPediatrik::new,
        CompositionHasilPemeriksaanTreadmill::new,
        CompositionHasilPemeriksaanSpirometri::new,
        CompositionHasilEndoskopiFaringLaring::new,
        CompositionHasilEndoskopiHidung::new,
        CompositionHasilEndoskopiTelinga::new,
        CompositionCatatanPersalinan::new,
        CompositionHasilPersalinanTolac::new,
        CompositionLaporanTindakan::new,
        CompositionHasilTindakanESWL::new,
        CompositionPenilaianPasienTerminal::new,
        CompositionPenilaianKorbanKekerasan::new,
        CompositionLevelKecemasanRanapAnak::new,
        CompositionPasienPenyakitMenular::new,
        CompositionPasienImunitasRendah::new,
        CompositionPenilaianDehidrasi::new,
        CompositionPasienKeracunan::new,
        CompositionSkriningNutrisiDewasa::new,
        CompositionSkriningNutrisiLansia::new,
        CompositionSkriningNutrisiAnak::new,
        CompositionSkriningGiziKehamilan::new,
        CompositionSkriningGiziLanjut::new,
        CompositionAsuhanGizi::new,
        CompositionMonitoringAsuhanGizi::new,
        CompositionCatatanADIMEGizi::new,
        CompositionSkriningMerokokRemaja::new,
        CompositionSkriningKekerasanPerempuan::new,
        CompositionSkriningObesitas::new,
        CompositionSkriningDiabetesMelitus::new,
        CompositionSkriningAnemia::new,
        CompositionSkriningHipertensi::new,
        CompositionSkriningPenglihatan::new,
        CompositionSkriningPendengaran::new,
        CompositionSkriningRisikoKankerPayudara::new,
        CompositionSkriningRisikoKankerParu::new,
        CompositionSkriningRisikoKankerServiks::new,
        CompositionSkriningGigiMulutRemaja::new,
        CompositionSkriningGigiMulutBalita::new,
        CompositionSkriningGigiMulutDewasa::new,
        CompositionSkriningGigiMulutLansia::new,
        CompositionSkriningTBC::new,
        CompositionSkriningPSI::new,
        CompositionSkriningCURB65::new,
        CompositionSkriningPUMA::new,
        CompositionSkriningAdiksiNikotin::new,
        CompositionSkriningThalassemia::new,
        CompositionSkriningInstrumenSDQ::new,
        CompositionSkriningInstrumenSRQ::new,
        CompositionSkriningInstrumenACRS::new,
        CompositionSkriningInstrumenAMT::new,
        CompositionSkriningInstrumenESAT::new,
        CompositionSkriningMentalEmosional::new,
        CompositionSkriningKankerKolorektal::new,
        CompositionSkriningFrailtySyndrome::new,
        CompositionSkriningTOLAC::new,
        CompositionChecklistPemberianFibrinolitik::new,
        CompositionRekonsiliasiObat::new,
        CompositionKonselingFarmasi::new,
        CompositionPelayananInformasiObat::new,
        CompositionLaporanMESO::new,
        CompositionTransferAntarRuang::new,
        CompositionPengkajianRestrain::new,
        CompositionCatatanDokter::new,
        CompositionLaporanOperasi::new,
        CompositionResumePasienRalan::new,
        CompositionResumePasienRanap::new,
        CompositionAwalKeperawatanInvasifNonBedah::new,
        CompositionPenilaianAwalFungsiKognitifMoCAINA::new,
        CompositionAwalKeperawatanIntensifDewasa::new,
        CompositionAwalKeperawatanIntensifAnak::new,
        CompositionAwalKeperawatanIntensifNeonatus::new,
        CompositionAwalKeperawatanRanapNeonatus::new,
        CompositionPermintaanDiet::new
    };
}

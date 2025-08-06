package id.co.prg7_sertifikasi_003.constant;

import id.co.prg7_sertifikasi_003.model.Sertifikasi;

import java.util.ArrayList;
import java.util.List;

public class SertifikasiConstant {
    public static List<Sertifikasi> sertifikasis;
    static{
        sertifikasis = new ArrayList<>();
        sertifikasis.add(new Sertifikasi(1,"Manajemen Informatika","MI","ngoding",1));
        sertifikasis.add(new Sertifikasi(2,"Teknik Konstruksi dan Bangunan","TKBG","nguli",1));
        sertifikasis.add(new Sertifikasi(3,"Teknik Produksi Manufaktur","TPM","ngelas",1));
        sertifikasis.add(new Sertifikasi(4,"Mekatronika","MK","ngerobot",1));

    }
    public static final  String mNotFound = "Sertifikasi not found";
    public static final  String mCreateSuccess = "Sertifikasi created successfully";
    public static final  String mCreateFailure = "Prodi has been registered";
    public static final  String mUpdateSuccess = "Sertifikasi updated successfully";
    public static final  String mDeleteSuccess = "Sertifikasi deleted successfully";
}

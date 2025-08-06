package id.co.prg7_sertifikasi_003.service;

import id.co.prg7_sertifikasi_003.model.Sertifikasi;
import id.co.prg7_sertifikasi_003.vo.SertifikasiVo;
import id.co.prg7_sertifikasi_003.vo.UserVo;

import java.util.List;

public interface SertifikasiService {
    SertifikasiVo getSertifikasiById(int id);
    SertifikasiVo getSertifikasiByProdi(String Prodi);
    void saveSertifikasi(Sertifikasi sertifikasi);
    void updateSertifikasi(Sertifikasi sertifikasi);
    void deleteSertifikasi(int id);
    List<SertifikasiVo> getSertifikasis();
}

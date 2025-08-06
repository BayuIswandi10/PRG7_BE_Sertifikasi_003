package id.co.prg7_sertifikasi_003.dao;

import id.co.prg7_sertifikasi_003.model.Sertifikasi;
import id.co.prg7_sertifikasi_003.vo.SertifikasiVo;

import java.util.List;

public interface SertifikasiDao {
    SertifikasiVo getSertifikasiById(int id);
    SertifikasiVo getSertifikasiByProdi(String prodi);
    List<SertifikasiVo> getAllSertifikasi();
    void saveSertifikasi(Sertifikasi sertifikasi);
    void updateSertifikasi(Sertifikasi sertifikasi);
    void deleteSertifikasi(int id);
}

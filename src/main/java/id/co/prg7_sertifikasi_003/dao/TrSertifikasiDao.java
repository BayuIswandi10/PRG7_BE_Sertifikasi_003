package id.co.prg7_sertifikasi_003.dao;

import id.co.prg7_sertifikasi_003.vo.TrSertifikasiVo;

import java.util.List;

public interface TrSertifikasiDao {
    List<TrSertifikasiVo>getAllTrSertifikasis();
    List<TrSertifikasiVo>getDetailTrSertifikasiActive();

}

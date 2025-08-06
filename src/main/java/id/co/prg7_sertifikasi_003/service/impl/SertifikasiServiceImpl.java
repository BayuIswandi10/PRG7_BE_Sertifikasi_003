package id.co.prg7_sertifikasi_003.service.impl;

import id.co.prg7_sertifikasi_003.dao.SertifikasiDao;
import id.co.prg7_sertifikasi_003.model.Sertifikasi;
import id.co.prg7_sertifikasi_003.service.SertifikasiService;
import id.co.prg7_sertifikasi_003.vo.SertifikasiVo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SertifikasiServiceImpl implements SertifikasiService {
    private final SertifikasiDao sertifikasiDao;

    public SertifikasiServiceImpl(SertifikasiDao sertifikasiDao) {
        this.sertifikasiDao = sertifikasiDao;
    }

    @Override
    public SertifikasiVo getSertifikasiById(int id) {
        return sertifikasiDao.getSertifikasiById(id);
    }

    @Override
    public SertifikasiVo getSertifikasiByProdi(String Prodi) {
        return sertifikasiDao.getSertifikasiByProdi(Prodi);
    }

    @Override
    public void saveSertifikasi(Sertifikasi sertifikasi) {
        sertifikasiDao.saveSertifikasi(sertifikasi);

    }

    @Override
    public void updateSertifikasi(Sertifikasi sertifikasi) {
        sertifikasiDao.updateSertifikasi(sertifikasi);

    }

    @Override
    public void deleteSertifikasi(int id) {
        sertifikasiDao.deleteSertifikasi(id);

    }

    @Override
    public List<SertifikasiVo> getSertifikasis() {
        return sertifikasiDao.getAllSertifikasi();
    }
}

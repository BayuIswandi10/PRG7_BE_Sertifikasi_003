package id.co.prg7_sertifikasi_003.dao.impl;

import id.co.prg7_sertifikasi_003.constant.SertifikasiConstant;
import id.co.prg7_sertifikasi_003.constant.UserConstant;
import id.co.prg7_sertifikasi_003.dao.SertifikasiDao;
import id.co.prg7_sertifikasi_003.model.Sertifikasi;
import id.co.prg7_sertifikasi_003.model.User;
import id.co.prg7_sertifikasi_003.vo.SertifikasiVo;
import id.co.prg7_sertifikasi_003.vo.UserVo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class SertifikasiDaoImpl implements SertifikasiDao {
    @Override
    public SertifikasiVo getSertifikasiById(int id) {
        for (Sertifikasi sertifikasi : SertifikasiConstant.sertifikasis){
            if (sertifikasi.getId() == id){
                SertifikasiVo sertifikasiVo = new SertifikasiVo(sertifikasi);
                return sertifikasiVo;
            }
        }
        return null;
    }

    @Override
    public SertifikasiVo getSertifikasiByProdi(String prodi) {
        for (Sertifikasi sertifikasi : SertifikasiConstant.sertifikasis){
            if (sertifikasi.getProdi().equals(prodi)){
                SertifikasiVo sertifikasiVo = new SertifikasiVo(sertifikasi);
                return sertifikasiVo;
            }
        }
        return null;
    }

    @Override
    public List<SertifikasiVo> getAllSertifikasi() {
        List<SertifikasiVo> sertifikasiVos =new ArrayList<>();
        for (Sertifikasi sertifikasi : SertifikasiConstant.sertifikasis){
            SertifikasiVo sertifikasiVo = new SertifikasiVo(sertifikasi);
            sertifikasiVos.add(sertifikasiVo);
        }
        return sertifikasiVos;
    }

    @Override
    public void saveSertifikasi(Sertifikasi sertifikasi) {
        for (Sertifikasi exitingSertifikasi : SertifikasiConstant.sertifikasis ){
            if (sertifikasi.getProdi().equals(exitingSertifikasi.getProdi())){
                return;
            }
        }
        SertifikasiConstant.sertifikasis.add(sertifikasi);
    }

    @Override
    public void updateSertifikasi(Sertifikasi sertifikasi) {
        for(Sertifikasi existingSertifikasi : SertifikasiConstant.sertifikasis){
            if (existingSertifikasi.getId() == sertifikasi.getId()){
                existingSertifikasi.setProdi(sertifikasi.getProdi());
                existingSertifikasi.setSingkatan(sertifikasi.getSingkatan());
                existingSertifikasi.setJurusan(sertifikasi.getJurusan());
                existingSertifikasi.setStatus(sertifikasi.getStatus());
                return;
            }
        }
    }

    @Override
    public void deleteSertifikasi(int id) {
        for (Sertifikasi existingSertifikasi : SertifikasiConstant.sertifikasis){
            if (existingSertifikasi.getId() == id){
                existingSertifikasi.setStatus(0);
            }
        }
        //SertifikasiConstant.sertifikasis.removeIf(sertifikasi -> sertifikasi.getId()==id);

    }
}

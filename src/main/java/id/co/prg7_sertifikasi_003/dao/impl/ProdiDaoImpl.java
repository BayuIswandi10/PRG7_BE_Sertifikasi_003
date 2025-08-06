package id.co.prg7_sertifikasi_003.dao.impl;

import id.co.prg7_sertifikasi_003.dao.ProdiDao;
import id.co.prg7_sertifikasi_003.model.Prodi;
import id.co.prg7_sertifikasi_003.repository.ProdiRepository;
import id.co.prg7_sertifikasi_003.vo.ProdiVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ProdiDaoImpl implements ProdiDao {
    @Autowired
    private ProdiRepository prodiRepository;

    @Override
    public List<ProdiVo> getAllProdis(){
        Iterable<Prodi> prodis = prodiRepository.findAll();
        List<ProdiVo> prodiVos = new ArrayList<>();
        for (Prodi item : prodis){
            ProdiVo prodiVo = new ProdiVo(item);
            prodiVos.add(prodiVo);
        }
        return prodiVos;
    }
    @Override
    public List<ProdiVo> getProdiActive(){
        Iterable<Prodi> prodis = prodiRepository.findByStatus(1);
        List<ProdiVo> prodiVos = new ArrayList<>();
        for (Prodi item : prodis){
            ProdiVo prodiVo = new ProdiVo(item);
            prodiVos.add(prodiVo);
        }
        return prodiVos;
    }
}

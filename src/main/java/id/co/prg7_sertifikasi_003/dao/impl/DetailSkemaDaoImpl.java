package id.co.prg7_sertifikasi_003.dao.impl;

import id.co.prg7_sertifikasi_003.dao.DetailSkemaDao;
import id.co.prg7_sertifikasi_003.model.DetailSkema;
import id.co.prg7_sertifikasi_003.model.Prodi;
import id.co.prg7_sertifikasi_003.model.Skema;
import id.co.prg7_sertifikasi_003.repository.DetailSkemaRepository;
import id.co.prg7_sertifikasi_003.repository.ProdiRepository;
import id.co.prg7_sertifikasi_003.repository.SkemaRepository;
import id.co.prg7_sertifikasi_003.vo.DetailSkemaVo;
import id.co.prg7_sertifikasi_003.vo.SkemaVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class DetailSkemaDaoImpl implements DetailSkemaDao {
    @Autowired
    private DetailSkemaRepository detailSkemaRepository;
    @Autowired
    private SkemaRepository skemaRepository;
    @Autowired
    private ProdiRepository prodiRepository;

    @Override
    public List<DetailSkemaVo> getAllDetailSkemas(){
        Iterable<DetailSkema> detailSkemas = detailSkemaRepository.findAll();
        List<DetailSkemaVo> detailSkemaVos = new ArrayList<>();

        for (DetailSkema item : detailSkemas){
            DetailSkemaVo detailSkemaVo = new DetailSkemaVo(item);

            Skema skema = skemaRepository.findById(detailSkemaVo.getSkmId()).orElseThrow();
            detailSkemaVo.setSkmDesc(skema.getSkm_nama());
            Prodi prodi = prodiRepository.findById(detailSkemaVo.getProId()).orElseThrow();
            detailSkemaVo.setProDesc(prodi.getPro_nama());

            detailSkemaVos.add(detailSkemaVo);
        }
        return detailSkemaVos;
    }

    @Override
    public List<DetailSkemaVo> getDetailSkemaActive(){
        Iterable<DetailSkema> detailSkemas = detailSkemaRepository.findByStatus(1);
        List<DetailSkemaVo> detailSkemaVos = new ArrayList<>();
        for (DetailSkema item : detailSkemas){
            DetailSkemaVo detailSkemaVo = new DetailSkemaVo(item);

            Skema skema = skemaRepository.findById(detailSkemaVo.getSkmId()).orElseThrow();
            detailSkemaVo.setSkmDesc(skema.getSkm_nama());
            Prodi prodi = prodiRepository.findById(detailSkemaVo.getProId()).orElseThrow();
            detailSkemaVo.setProDesc(prodi.getPro_nama());

            detailSkemaVos.add(detailSkemaVo);
        }
        return detailSkemaVos;

    }
}

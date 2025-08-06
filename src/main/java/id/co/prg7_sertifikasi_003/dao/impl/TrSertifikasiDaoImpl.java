package id.co.prg7_sertifikasi_003.dao.impl;

import id.co.prg7_sertifikasi_003.dao.TrSertifikasiDao;
import id.co.prg7_sertifikasi_003.model.TrSertifikasi;
import id.co.prg7_sertifikasi_003.repository.DetailSkemaRepository;
import id.co.prg7_sertifikasi_003.repository.TrSertifikasiRepository;
import id.co.prg7_sertifikasi_003.repository.UserRepository;
import id.co.prg7_sertifikasi_003.vo.TrSertifikasiVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TrSertifikasiDaoImpl implements TrSertifikasiDao {
    @Autowired
    private TrSertifikasiRepository trSertifikasiRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private DetailSkemaRepository detailSkemaRepository;

    @Override
    public List<TrSertifikasiVo>getAllTrSertifikasis(){
        Iterable<TrSertifikasi> trSertifikasis = trSertifikasiRepository.findAll();
        List<TrSertifikasiVo> trSertifikasiVos = new ArrayList<>();

        for (TrSertifikasi item : trSertifikasis){
            TrSertifikasiVo trSertifikasiVo = new TrSertifikasiVo(item);

            trSertifikasiVos.add(trSertifikasiVo);
        }
        return trSertifikasiVos;
    }
    @Override
    public List<TrSertifikasiVo>getDetailTrSertifikasiActive(){
        Iterable<TrSertifikasi> trSertifikasis = trSertifikasiRepository.findByStatus(1);
        List<TrSertifikasiVo> trSertifikasiVos = new ArrayList<>();

        for (TrSertifikasi item : trSertifikasis){
            TrSertifikasiVo trSertifikasiVo = new TrSertifikasiVo(item);

            trSertifikasiVos.add(trSertifikasiVo);
        }
        return trSertifikasiVos;
    }
}

package id.co.prg7_sertifikasi_003.service.impl;

import id.co.prg7_sertifikasi_003.dao.TrSertifikasiDao;
import id.co.prg7_sertifikasi_003.model.TrSertifikasi;
import id.co.prg7_sertifikasi_003.model.TrSertifikasiPK;
import id.co.prg7_sertifikasi_003.repository.DetailSkemaRepository;
import id.co.prg7_sertifikasi_003.repository.TrSertifikasiRepository;
import id.co.prg7_sertifikasi_003.repository.UserRepository;
import id.co.prg7_sertifikasi_003.response.DtoResponse;
import id.co.prg7_sertifikasi_003.service.TrSertifikasiService;
import id.co.prg7_sertifikasi_003.vo.TrSertifikasiVoForm;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static id.co.prg7_sertifikasi_003.constant.TrSertifikasiConstant.*;

@Service
@Transactional
public class TrSertifikasiServiceImpl implements TrSertifikasiService {
    @Autowired
    private TrSertifikasiDao trSertifikasiDao;
    @Autowired
    private TrSertifikasiRepository trSertifikasiRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private DetailSkemaRepository detailSkemaRepository;

    @Override
    public DtoResponse getAllTrSertifikasis() {
        if (trSertifikasiDao.getAllTrSertifikasis() != null){
            return new DtoResponse(200,trSertifikasiDao.getAllTrSertifikasis());
        }
        return new DtoResponse(200,null,mTrStfEmptyData);
    }
    @Override
    public DtoResponse getDetailTrSertifikasiActive(){
        if (trSertifikasiDao.getDetailTrSertifikasiActive() != null){
            return new DtoResponse(200,trSertifikasiDao.getDetailTrSertifikasiActive());
        }
        return new DtoResponse(200,null,mTrStfEmptyData);
    }
    @Override
    public DtoResponse saveTrSertifikasi(TrSertifikasiVoForm trSertifikasiVoForm){
        try {

            boolean userExists = userRepository.existsById(trSertifikasiVoForm.getUsrId());
            if (!userExists) {
                return new DtoResponse(400, trSertifikasiVoForm, "User or Detail Skema is invalid.");
            }

            TrSertifikasiPK trSertifikasiPK = new TrSertifikasiPK();
            trSertifikasiPK.setUsr_id(trSertifikasiVoForm.getUsrId());
            trSertifikasiPK.setDsk_id(trSertifikasiVoForm.getDskId());

            TrSertifikasi trSertifikasi = new TrSertifikasi();
            trSertifikasi.setTrSertifikasiPK(trSertifikasiPK);
            trSertifikasiPK.setTsk_id(trSertifikasiVoForm.getTskId());
            trSertifikasi.setTsk_status(trSertifikasiVoForm.getStatus());
            trSertifikasi.setTsk_creaby(trSertifikasiVoForm.getCreaby());
            trSertifikasi.setTsk_creadate(trSertifikasiVoForm.getCreadate());
            trSertifikasi.setTsk_modiby(trSertifikasiVoForm.getModiby());
            trSertifikasi.setTsk_modidate(trSertifikasiVoForm.getModidate());

            trSertifikasiRepository.save(trSertifikasi);
            return new DtoResponse(200,trSertifikasiVoForm,mTrStfCreateSuccess);
        }catch (Exception e){
            return new DtoResponse(500,trSertifikasiVoForm,mTrStfCrateFailed);
        }
    }
}

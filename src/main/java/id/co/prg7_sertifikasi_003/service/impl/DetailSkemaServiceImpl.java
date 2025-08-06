package id.co.prg7_sertifikasi_003.service.impl;

import id.co.prg7_sertifikasi_003.dao.DetailSkemaDao;
import id.co.prg7_sertifikasi_003.model.DetailSkema;
import id.co.prg7_sertifikasi_003.model.DetailSkemaPK;
import id.co.prg7_sertifikasi_003.repository.DetailSkemaRepository;
import id.co.prg7_sertifikasi_003.repository.ProdiRepository;
import id.co.prg7_sertifikasi_003.repository.SkemaRepository;
import id.co.prg7_sertifikasi_003.response.DtoResponse;
import id.co.prg7_sertifikasi_003.service.DetailSkemaService;
import id.co.prg7_sertifikasi_003.vo.DetailSkemaVoForm;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static id.co.prg7_sertifikasi_003.constant.DetailSkemaConstant.*;

@Service
@Transactional
public class DetailSkemaServiceImpl implements DetailSkemaService {
    @Autowired
    private DetailSkemaDao detailSkemaDao;
    @Autowired
    private DetailSkemaRepository detailSkemaRepository;
    @Autowired
    private SkemaRepository skemaRepository;
    @Autowired
    private ProdiRepository prodiRepository;

    @Override
    public boolean existsById(Integer skmId, Integer proId) {
        DetailSkemaPK id = new DetailSkemaPK(skmId, proId, null);
        return detailSkemaRepository.existsById(id);
    }
    @Override
    public DtoResponse getAllDetailSkemas(){
        if (detailSkemaDao.getAllDetailSkemas() != null){
            return new DtoResponse(200,detailSkemaDao.getAllDetailSkemas());
        }
        return new DtoResponse(200,null,mDskEmptyData);
    }
    @Override
    public DtoResponse getDetailSkemaActive(){
        if (detailSkemaDao.getDetailSkemaActive() != null){
            return new DtoResponse(200,detailSkemaDao.getDetailSkemaActive());
        }
        return new DtoResponse(200,null,mDskEmptyData);
    }

    @Override
    public DtoResponse saveDetailSkema(DetailSkemaVoForm detailSkemaVoForm) {
        try {
            // Validate skema
            if (detailSkemaVoForm.getSkmId() == null || !skemaRepository.existsById(detailSkemaVoForm.getSkmId())) {
                return new DtoResponse(400, null, "Scheme or Study Program is invalid");
            }

            // Validate prodi
            if (detailSkemaVoForm.getProId() == null || !prodiRepository.existsById(detailSkemaVoForm.getProId())) {
                return new DtoResponse(400, null, "Scheme or Study Program is invalid");
            }

            // Continue with saving the detail skema
            DetailSkemaPK detailSkemaPK = new DetailSkemaPK();
            detailSkemaPK.setPro_id(detailSkemaVoForm.getProId());
            detailSkemaPK.setSkm_id(detailSkemaVoForm.getSkmId());

            DetailSkema detailSkema = new DetailSkema();
            detailSkema.setDetailSkemaPK(detailSkemaPK);
            detailSkemaPK.setDsk_id(detailSkemaVoForm.getDskId());
            detailSkema.setDsk_tanggal_mulai(detailSkemaVoForm.getTanggalMulai());
            detailSkema.setDsk_tanggal_berakhir(detailSkemaVoForm.getTanggalBerakhir());
            detailSkema.setDsk_total_peserta(detailSkemaVoForm.getTotalPeserta());
            detailSkema.setDsk_kompeten(detailSkemaVoForm.getKompeten());
            detailSkema.setDsk_belum_kompeten(detailSkemaVoForm.getBelumKompeten());
            detailSkema.setDsk_tidak_hadir(detailSkemaVoForm.getTidakHadir());
            detailSkema.setDsk_status(detailSkemaVoForm.getStatus());
            detailSkema.setDsk_creaby(detailSkemaVoForm.getCreaby());
            detailSkema.setDsk_creadate(detailSkemaVoForm.getCreadate());
            detailSkema.setDsk_modiby(detailSkemaVoForm.getModiby());
            detailSkema.setDsk_modidate(detailSkemaVoForm.getModidate());

            detailSkemaRepository.save(detailSkema);
            return new DtoResponse(200,detailSkemaVoForm,mDskCreateSuccess);
        } catch (Exception e) {
            return new DtoResponse(500,detailSkemaVoForm,mDskCrateFailed);
        }
    }

    @Override
    public DtoResponse updateDetailSkema(DetailSkemaVoForm detailSkemaVoForm){
        try {
            DetailSkemaPK detailSkemaPK = new DetailSkemaPK();
            detailSkemaPK.setPro_id(detailSkemaVoForm.getProId());
            detailSkemaPK.setSkm_id(detailSkemaVoForm.getSkmId());
            detailSkemaPK.setDsk_id(detailSkemaVoForm.getDskId());

            DetailSkema detailSkema = new DetailSkema();
            detailSkema.setDetailSkemaPK(detailSkemaPK);
            detailSkema.setDsk_tanggal_mulai(detailSkemaVoForm.getTanggalMulai());
            detailSkema.setDsk_tanggal_berakhir(detailSkemaVoForm.getTanggalBerakhir());
            detailSkema.setDsk_total_peserta(detailSkemaVoForm.getTotalPeserta());
            detailSkema.setDsk_kompeten(detailSkemaVoForm.getKompeten());
            detailSkema.setDsk_belum_kompeten(detailSkemaVoForm.getBelumKompeten());
            detailSkema.setDsk_tidak_hadir(detailSkemaVoForm.getTidakHadir());
            detailSkema.setDsk_status(detailSkemaVoForm.getStatus());
            detailSkema.setDsk_creaby(detailSkemaVoForm.getCreaby());
            detailSkema.setDsk_creadate(detailSkemaVoForm.getCreadate());
            detailSkema.setDsk_modiby(detailSkemaVoForm.getModiby());
            detailSkema.setDsk_modidate(detailSkemaVoForm.getModidate());

            DetailSkema updateDetailSkema = detailSkemaRepository.save(detailSkema);
            if (updateDetailSkema != null){
                return new DtoResponse(200,updateDetailSkema,mDskUpdateSuccess);
            }else {
                return new DtoResponse(404,null,mDskNotFound);
            }
        }catch (Exception e){
            return new DtoResponse(500,null,mDskUpdateFailed);
        }
    }
    @Override
    public DtoResponse deleteDetailSkema(DetailSkemaVoForm detailSkemaVoForm){
        DetailSkemaPK detailSkemaPK = new DetailSkemaPK();
        detailSkemaPK.setPro_id(detailSkemaVoForm.getProId());
        detailSkemaPK.setSkm_id(detailSkemaVoForm.getSkmId());
        detailSkemaPK.setDsk_id(detailSkemaVoForm.getDskId());

        DetailSkema detailSkemaData = detailSkemaRepository.findById(detailSkemaPK).orElseThrow();
        if (detailSkemaData != null){
            try {
                detailSkemaRepository.delete(detailSkemaData);
                return new DtoResponse(200,detailSkemaVoForm,mDskDeleteSuccess);
            }catch (Exception e){
                return new DtoResponse(500,detailSkemaVoForm,mDskDeleteFailed);
            }
        }
        return new DtoResponse(404,null,mDskNotFound);
    }

}

package id.co.prg7_sertifikasi_003.service.impl;

import id.co.prg7_sertifikasi_003.dao.SkemaDao;
import id.co.prg7_sertifikasi_003.model.Skema;
import id.co.prg7_sertifikasi_003.repository.SkemaRepository;
import id.co.prg7_sertifikasi_003.response.DtoResponse;
import id.co.prg7_sertifikasi_003.service.SkemaService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static id.co.prg7_sertifikasi_003.constant.SkemaConstant.*;

@Service
@Transactional
public class SkemaServiceImpl implements SkemaService {
    @Autowired
    private SkemaDao skemaDao;
    @Autowired
    private SkemaRepository skemaRepository;

    @Override
    public DtoResponse getAllSkemas(){
        if (skemaDao.getAllSkemas() != null){
            return new DtoResponse(200, skemaDao.getAllSkemas());
        }
        return new DtoResponse(200, null, mEmptyData);
    }
    @Override
    public DtoResponse getSkemaActive(){
        if (skemaDao.getSkemaActive() != null){
            return new DtoResponse(200,skemaDao.getSkemaActive());
        }
        return new DtoResponse(200,null,mEmptyData);
    }
    @Override
    public DtoResponse saveSkema(Skema skema){
        try {
            skemaRepository.save(skema);
            return new DtoResponse(200,skema,mCreateSuccess);
        }catch (Exception e){
            return new DtoResponse(500,skema,mCrateFailed);
        }
    }
    @Override
    public DtoResponse updateSkema(Skema skema) {
        try {
            Skema existingSkema = skemaRepository.findById(skema.getSkm_id()).orElse(null);
            if (existingSkema == null) {
                return new DtoResponse(404, null, mNotFound);
            }

            // Update only the fields that are provided in the skema object
            if (skema.getSkm_nama() != null) {
                existingSkema.setSkm_nama(skema.getSkm_nama());
            }
            if (skema.getSkm_deskripsi() != null) {
                existingSkema.setSkm_deskripsi(skema.getSkm_deskripsi());
            }
            if (skema.getSkm_prasyarat() != null) {
                existingSkema.setSkm_prasyarat(skema.getSkm_prasyarat());
            }
            if (skema.getSkm_kontak() != null) {
                existingSkema.setSkm_kontak(skema.getSkm_kontak());
            }
            if (skema.getSkm_biaya() != null) {
                existingSkema.setSkm_biaya(skema.getSkm_biaya());
            }
            if (skema.getSkm_status() != null) {
                existingSkema.setSkm_status(skema.getSkm_status());
            }
            if (skema.getSkm_creaby() != null) {
                existingSkema.setSkm_creaby(skema.getSkm_creaby());
            }
            if (skema.getSkm_creadate() != null) {
                existingSkema.setSkm_creadate(skema.getSkm_creadate());
            }
            if (skema.getSkm_modiby() != null) {
                existingSkema.setSkm_modiby(skema.getSkm_modiby());
            }
            if (skema.getSkm_modidate() != null) {
                existingSkema.setSkm_modidate(skema.getSkm_modidate());
            }

            Skema updatedSkema = skemaRepository.save(existingSkema);
            if (updatedSkema != null) {
                return new DtoResponse(200, updatedSkema, mUpdateSuccess);
            } else {
                return new DtoResponse(500, null, mUpdateFailed);
            }
        } catch (Exception e) {
            return new DtoResponse(500, null, mUpdateFailed);
        }
    }
    @Override
    public DtoResponse deleteSkema(Skema skema){
        Skema skemaData = skemaRepository.findById(skema.getSkm_id()).orElseThrow();
        if (skemaData != null){
            try {
                skemaRepository.delete(skema);
                return new DtoResponse(200,skemaData,mDelteSuccess);
            }catch (Exception e){
                return new DtoResponse(500,skema,mDeleteFailed);
            }
        }
        return new DtoResponse(404,null,mNotFound);
    }
}

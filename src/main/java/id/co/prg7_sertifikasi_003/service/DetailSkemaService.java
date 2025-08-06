package id.co.prg7_sertifikasi_003.service;

import id.co.prg7_sertifikasi_003.response.DtoResponse;
import id.co.prg7_sertifikasi_003.vo.DetailSkemaVoForm;

public interface DetailSkemaService {
    DtoResponse getAllDetailSkemas();
    DtoResponse getDetailSkemaActive();
    DtoResponse saveDetailSkema(DetailSkemaVoForm detailSkemaVoForm);
    DtoResponse updateDetailSkema(DetailSkemaVoForm detailSkemaVoForm);
    DtoResponse deleteDetailSkema(DetailSkemaVoForm detailSkemaVoForm);
    boolean existsById(Integer proId, Integer skmId);}

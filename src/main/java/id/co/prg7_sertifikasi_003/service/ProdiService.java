package id.co.prg7_sertifikasi_003.service;

import id.co.prg7_sertifikasi_003.model.Prodi;
import id.co.prg7_sertifikasi_003.response.DtoResponse;
import id.co.prg7_sertifikasi_003.vo.ProdiVo;

import java.util.List;


public interface ProdiService {
    DtoResponse getAllProdis();
    DtoResponse getProdiActive();
    DtoResponse saveProdi(Prodi prodi);
    DtoResponse updateProdi(Prodi prodi);
    DtoResponse deleteProdi(Prodi prodi);


}

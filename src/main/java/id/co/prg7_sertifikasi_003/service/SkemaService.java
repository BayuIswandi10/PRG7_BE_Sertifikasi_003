package id.co.prg7_sertifikasi_003.service;

import id.co.prg7_sertifikasi_003.model.Skema;
import id.co.prg7_sertifikasi_003.response.DtoResponse;

public interface SkemaService {
    DtoResponse getAllSkemas();
    DtoResponse getSkemaActive();
    DtoResponse saveSkema(Skema skema);
    DtoResponse updateSkema(Skema  skema);
    DtoResponse deleteSkema(Skema skema);
}

package id.co.prg7_sertifikasi_003.service;

import id.co.prg7_sertifikasi_003.response.DtoResponse;
import id.co.prg7_sertifikasi_003.vo.TrSertifikasiVoForm;


public interface TrSertifikasiService {
    DtoResponse getAllTrSertifikasis();
    DtoResponse getDetailTrSertifikasiActive();
    DtoResponse saveTrSertifikasi(TrSertifikasiVoForm trSertifikasiVoForm);

}

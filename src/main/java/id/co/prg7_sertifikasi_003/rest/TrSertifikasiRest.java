package id.co.prg7_sertifikasi_003.rest;

import id.co.prg7_sertifikasi_003.response.DtoResponse;
import id.co.prg7_sertifikasi_003.service.TrSertifikasiService;
import id.co.prg7_sertifikasi_003.vo.TrSertifikasiVoForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("/trsertitikasis")
public class TrSertifikasiRest {
    @Autowired
    private TrSertifikasiService trSertifikasiService;

    public TrSertifikasiRest(TrSertifikasiService trSertifikasiService){
        this.trSertifikasiService = trSertifikasiService;
    }

    @GetMapping("/getAllTrSertifikasis")
    public DtoResponse getAllTrSertifikasis(){
        return trSertifikasiService.getAllTrSertifikasis();
    }
    @GetMapping("/getDetailTrSertifikasiActive")
    public DtoResponse getDetailTrSertifikasiActive(){
        return trSertifikasiService.getDetailTrSertifikasiActive();
    }
    @PostMapping("/saveTrSertifikasi")
    public DtoResponse createTrSertifikasi(@RequestBody TrSertifikasiVoForm trSertifikasiVoForm){
        return trSertifikasiService.saveTrSertifikasi(trSertifikasiVoForm);
    }
}

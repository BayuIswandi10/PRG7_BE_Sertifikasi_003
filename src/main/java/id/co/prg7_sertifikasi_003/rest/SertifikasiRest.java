package id.co.prg7_sertifikasi_003.rest;

import id.co.prg7_sertifikasi_003.model.Sertifikasi;
import id.co.prg7_sertifikasi_003.service.SertifikasiService;
import id.co.prg7_sertifikasi_003.vo.SertifikasiVo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static id.co.prg7_sertifikasi_003.constant.SertifikasiConstant.*;
@CrossOrigin
@RestController
@RequestMapping("/sertification")
public class SertifikasiRest {
    private final SertifikasiService sertifikasiService;

    public SertifikasiRest(SertifikasiService sertifikasiService) {
        this.sertifikasiService = sertifikasiService;
    }


    @GetMapping("/getSertifikasis")
    public ResponseEntity<List<SertifikasiVo>> getSertifikasis() {
        List<SertifikasiVo> sertifikasis = sertifikasiService.getSertifikasis();
        return new ResponseEntity<>(sertifikasis, HttpStatus.OK);
    }

    @PostMapping("/saveSertifikasi")
    public ResponseEntity<String> createSertifikasi(@RequestBody Sertifikasi sertifikasi) {
        if (sertifikasi != null) {
            try {
                sertifikasiService.saveSertifikasi(sertifikasi);
                return new ResponseEntity<>(mCreateSuccess, HttpStatus.CREATED);
            } catch (Exception e) {
                return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
            }
        }
        return new ResponseEntity<>(mCreateFailure, HttpStatus.BAD_REQUEST);
    }

    @GetMapping("/getSertifikasi/{id}")
    public ResponseEntity<SertifikasiVo> getSertifikasiById(@PathVariable int id) {
        SertifikasiVo sertifikasi = sertifikasiService.getSertifikasiById(id);
        if (sertifikasi != null) {
            return new ResponseEntity<>(sertifikasi, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/getByProdi/{prodi}")
    public ResponseEntity<SertifikasiVo> getSertifikasiByProdi(@PathVariable String prodi) {
        SertifikasiVo sertifikasi = sertifikasiService.getSertifikasiByProdi(prodi);
        if (sertifikasi != null) {
            return new ResponseEntity<>(sertifikasi, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/updateSertifikasi/{id}")
    public ResponseEntity<String> updateSertifikasi(@PathVariable int id, @RequestBody Sertifikasi updatedSertifikasi) {
        SertifikasiVo existingSertifikasi = sertifikasiService.getSertifikasiById(id);
        if (existingSertifikasi != null) {
            updatedSertifikasi.setId(id);
            sertifikasiService.updateSertifikasi(updatedSertifikasi);
            return new ResponseEntity<>(mUpdateSuccess, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(mNotFound, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/deleteSertifikasi/{id}")
    public ResponseEntity<String> deleteSertifikasi(@PathVariable int id) {
        SertifikasiVo existingSertifikasi = sertifikasiService.getSertifikasiById(id);
        if (existingSertifikasi != null) {
            sertifikasiService.deleteSertifikasi(id);
            return new ResponseEntity<>(mDeleteSuccess, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(mNotFound, HttpStatus.NOT_FOUND);
        }

    }
}

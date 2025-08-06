package id.co.prg7_sertifikasi_003.rest;

import id.co.prg7_sertifikasi_003.response.DtoResponse;
import id.co.prg7_sertifikasi_003.service.DetailSkemaService;
import id.co.prg7_sertifikasi_003.vo.DetailSkemaVoForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
@CrossOrigin
@RestController
@RequestMapping("/detailskemas")
public class DetailSkemaRest {
    @Autowired
    private DetailSkemaService detailSkemaService;


    public DetailSkemaRest(DetailSkemaService detailSkemaService){
        this.detailSkemaService = detailSkemaService;
    }

    @GetMapping("/getDetailSkemas")
    public DtoResponse getDetailSkemas(){
        return detailSkemaService.getAllDetailSkemas();
    }
    @GetMapping("/getDetailSkemaActive")
    public DtoResponse getDetailSkemaActive(){
        return detailSkemaService.getDetailSkemaActive();
    }
    @PostMapping("/saveDetailSkema")
    public DtoResponse createDetailSkema(@RequestBody DetailSkemaVoForm detailSkemaVoForm){
        return detailSkemaService.saveDetailSkema(detailSkemaVoForm);
    }
    @PostMapping("/updateDetailSkema")
    public DtoResponse updateDetailSkema(@RequestBody DetailSkemaVoForm detailSkemaVoForm){
        return detailSkemaService.updateDetailSkema(detailSkemaVoForm);
    }
    @PostMapping("/deleteDetailSkema")
    public DtoResponse deleteDetailSkema(@RequestBody DetailSkemaVoForm detailSkemaVoForm){
        return detailSkemaService.deleteDetailSkema(detailSkemaVoForm);
    }
}

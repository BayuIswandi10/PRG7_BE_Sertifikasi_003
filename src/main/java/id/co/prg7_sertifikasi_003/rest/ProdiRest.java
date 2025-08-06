package id.co.prg7_sertifikasi_003.rest;

import id.co.prg7_sertifikasi_003.model.Prodi;
import id.co.prg7_sertifikasi_003.repository.ProdiRepository;
import id.co.prg7_sertifikasi_003.response.DtoResponse;
import id.co.prg7_sertifikasi_003.service.ProdiService;
import id.co.prg7_sertifikasi_003.service.impl.ProdiServiceImpl;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@CrossOrigin
@RestController
@RequestMapping("/prodis")
public class ProdiRest {
    @Autowired
    private ProdiService prodiService;
    @Autowired
    private ProdiRepository prodiRepository;
    public ProdiRest(ProdiService prodiService){
        this.prodiService = prodiService;
    }

    @GetMapping("/getProdis")
    public DtoResponse getProdis(){
        return prodiService.getAllProdis();
    }
    @GetMapping("/getProdiActive")
    public DtoResponse getProdiActive(){
        return prodiService.getProdiActive();
    }
    @PostMapping("/saveProdi")
    public DtoResponse crateProdi(@RequestBody Prodi prodi){
        return prodiService.saveProdi(prodi);
    }
    @PostMapping("/updateProdi")
    public DtoResponse updateProdi(@RequestBody Prodi prodi){
        return prodiService.updateProdi(prodi);
    }
    @PostMapping("/deleteProdi")
    public DtoResponse deleteProdi(@RequestBody Prodi prodi){
        return prodiService.deleteProdi(prodi);
    }
    @GetMapping("/export/{format}")
    public ResponseEntity<String> exportReport(@PathVariable String format) {
        try {
            String path = "C:\\SEMESTER 4\\PEMROGRAMAN 7";

            List<Prodi> prodis = prodiRepository.findAll();

            //load file and compile it
            File file = ResourceUtils.getFile("classpath:prodi.jrxml");
            JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(prodis);
            Map<String, Object> parameters = new HashMap<>();
            parameters.put("createdBy", "Java Techie");
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);

            String fileName = "prodi." + format;
            if (format.equalsIgnoreCase("html")) {  
                JasperExportManager.exportReportToHtmlFile(jasperPrint, path + "\\" + fileName);
            } else if (format.equalsIgnoreCase("pdf")) {
                JasperExportManager.exportReportToPdfFile(jasperPrint, path + "\\" + fileName);
            } else {
                return ResponseEntity.badRequest().body("Unsupported format: " + format);
            }

            return ResponseEntity.ok("Report generated in path: " + path);
        } catch (FileNotFoundException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("File not found: " + e.getMessage());
        } catch (JRException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Jasper report error: " + e.getMessage());
        }
    }
}

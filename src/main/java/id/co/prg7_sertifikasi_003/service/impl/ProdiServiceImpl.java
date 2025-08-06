package id.co.prg7_sertifikasi_003.service.impl;

import id.co.prg7_sertifikasi_003.dao.ProdiDao;
import id.co.prg7_sertifikasi_003.model.Prodi;
import id.co.prg7_sertifikasi_003.repository.ProdiRepository;
import id.co.prg7_sertifikasi_003.response.DtoResponse;
import id.co.prg7_sertifikasi_003.service.ProdiService;
import jakarta.transaction.Transactional;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static id.co.prg7_sertifikasi_003.constant.ProdiConstant.*;

@Service
@Transactional
public class ProdiServiceImpl implements ProdiService {
    @Autowired
    private ProdiDao prodiDao;
    @Autowired
    private ProdiRepository prodiRepository;

    @Override
    public DtoResponse getAllProdis(){
        if (prodiDao.getAllProdis() != null){
            return new DtoResponse(200, prodiDao.getAllProdis());
        }
        return new DtoResponse(200, null, mProEmptyData);
    }
    @Override
    public DtoResponse getProdiActive(){
        if (prodiDao.getProdiActive() != null){
            return new DtoResponse(200,prodiDao.getProdiActive());
        }
        return new DtoResponse(200,null,mProEmptyData);
    }
    @Override
    public DtoResponse saveProdi(Prodi prodi){
        try {
            prodiRepository.save(prodi);
            return new DtoResponse(200,prodi,mProCreateSuccess);
        }catch (Exception e){
            return new DtoResponse(500,prodi,mProCrateFailed);
        }
    }

    @Override
    public DtoResponse updateProdi(Prodi prodi) {
        try {
            Prodi existingProdi = prodiRepository.findById(prodi.getPro_id()).orElse(null);
            if (existingProdi == null) {
                return new DtoResponse(404, null, mProNotFound);
            }

            // Update only the fields that are provided in the prodi object
            if (prodi.getPro_nama() != null) {
                existingProdi.setPro_nama(prodi.getPro_nama());
            }
            if (prodi.getPro_status() != null) {
                existingProdi.setPro_status(prodi.getPro_status());
            }
            if (prodi.getPro_creaby() != null) {
                existingProdi.setPro_creaby(prodi.getPro_creaby());
            }
            if (prodi.getPro_creadate() != null) {
                existingProdi.setPro_creadate(prodi.getPro_creadate());
            }
            if (prodi.getPro_modiby() != null) {
                existingProdi.setPro_modiby(prodi.getPro_modiby());
            }
            if (prodi.getPro_modidate() != null) {
                existingProdi.setPro_modidate(prodi.getPro_modidate());
            }

            Prodi updatedProdi = prodiRepository.save(existingProdi);
            if (updatedProdi != null) {
                return new DtoResponse(200, updatedProdi, mProUpdateSuccess);
            } else {
                return new DtoResponse(500, null, mProUpdateFailed);
            }
        } catch (Exception e) {
            return new DtoResponse(500, null, mProUpdateFailed);
        }
    }
    @Override
    public DtoResponse deleteProdi(Prodi prodi){
        Prodi prodiData = prodiRepository.findById(prodi.getPro_id()).orElseThrow();
        if (prodiData != null){
            try {
                prodiRepository.delete(prodi);
                return new DtoResponse(200,prodiData,mProDeleteSuccess);
            }catch (Exception e){
                return new DtoResponse(500,prodi,mProDeleteFailed);
            }
        }
        return new DtoResponse(404,null,mProNotFound);
    }

//    public String exportReport(String reportFormat) throws FileNotFoundException, JRException {
//        String path = "C:\\SEMESTER 4\\PEMROGRAMAN 7";
//        List<Prodi> prodis = prodiRepository.findAll();
//        //load file and compile it
//        File file = ResourceUtils.getFile("classpath:prodi.jrxml");
//        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
//        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(prodis);
//        Map<String, Object> parameters = new HashMap<>();
//        parameters.put("createdBy", "Java Techie");
//        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);
//        if (reportFormat.equalsIgnoreCase("html")) {
//            JasperExportManager.exportReportToHtmlFile(jasperPrint, path + "\\prodi.html");
//        }
//        if (reportFormat.equalsIgnoreCase("pdf")) {
//            JasperExportManager.exportReportToPdfFile(jasperPrint, path + "\\prodi.pdf");
//        }
//
//        return "report generated in path : " + path;
//    }
}

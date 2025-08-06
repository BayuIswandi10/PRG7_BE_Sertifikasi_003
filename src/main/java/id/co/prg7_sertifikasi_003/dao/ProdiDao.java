package id.co.prg7_sertifikasi_003.dao;

import id.co.prg7_sertifikasi_003.vo.ProdiVo;

import java.util.List;

public interface ProdiDao {
    List<ProdiVo> getAllProdis();
    List<ProdiVo> getProdiActive();
}

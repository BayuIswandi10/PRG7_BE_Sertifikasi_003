package id.co.prg7_sertifikasi_003.dao;

import id.co.prg7_sertifikasi_003.vo.DetailSkemaVo;

import java.util.List;

public interface DetailSkemaDao {
    List<DetailSkemaVo>getAllDetailSkemas();
    List<DetailSkemaVo>getDetailSkemaActive();

}

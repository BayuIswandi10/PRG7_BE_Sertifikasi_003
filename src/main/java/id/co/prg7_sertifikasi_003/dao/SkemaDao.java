package id.co.prg7_sertifikasi_003.dao;

import id.co.prg7_sertifikasi_003.vo.SkemaVo;

import java.util.List;

public interface SkemaDao {
    List<SkemaVo> getAllSkemas();
    List<SkemaVo> getSkemaActive();
}

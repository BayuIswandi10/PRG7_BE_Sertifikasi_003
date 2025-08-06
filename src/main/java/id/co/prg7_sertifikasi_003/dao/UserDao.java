package id.co.prg7_sertifikasi_003.dao;

import id.co.prg7_sertifikasi_003.vo.UserVo;

import java.util.List;

public interface UserDao {
    List<UserVo> getAllUsers();
    List<UserVo> getUserActive();
}

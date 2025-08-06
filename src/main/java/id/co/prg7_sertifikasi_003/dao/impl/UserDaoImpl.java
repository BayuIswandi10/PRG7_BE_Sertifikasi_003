package id.co.prg7_sertifikasi_003.dao.impl;

import id.co.prg7_sertifikasi_003.dao.UserDao;
import id.co.prg7_sertifikasi_003.model.User;
import id.co.prg7_sertifikasi_003.repository.UserRepository;
import id.co.prg7_sertifikasi_003.vo.UserVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserDaoImpl implements UserDao {
    @Autowired
    public UserRepository userRepository;
    @Override
    public List<UserVo> getAllUsers() {
        Iterable<User>users =userRepository.findAll();
        List<UserVo> userVos = new ArrayList<>();
        for (User item :users) {
            UserVo userVo = new UserVo(item);
            userVos.add(userVo);
        }
        return userVos;
    }

    @Override
    public List<UserVo> getUserActive() {
        Iterable<User>users =userRepository.findByUsr_status(1);
        List<UserVo>userVos = new ArrayList<>();
        for (User item :users) {
            UserVo userVo = new UserVo(item);
            userVos.add(userVo);
        }
        return userVos;
    }
}

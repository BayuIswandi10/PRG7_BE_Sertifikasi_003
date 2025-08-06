package id.co.prg7_sertifikasi_003.service.impl;

import id.co.prg7_sertifikasi_003.dao.UserDao;
import id.co.prg7_sertifikasi_003.model.User;
import id.co.prg7_sertifikasi_003.repository.UserRepository;
import id.co.prg7_sertifikasi_003.response.DtoResponse;
import id.co.prg7_sertifikasi_003.service.UserService;
import jakarta.transaction.Transactional;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

import static id.co.prg7_sertifikasi_003.constant.UserConstant.*;


@Service
@Transactional
public class UserServiceImpl implements UserService{

    @Autowired
    private UserDao userDao;
    @Autowired
    private UserRepository userRepository;
    @Override
    public DtoResponse getAllUsers() {
        if (userDao.getAllUsers() != null) return new DtoResponse(200, userDao.getAllUsers());
        return new DtoResponse(200, null, mUsrEmptyData);
    }

    @Override
    public DtoResponse getUserActive() {
        if (userDao.getUserActive() != null) {
            return new DtoResponse(200, userDao.getUserActive());
        }
        return new DtoResponse(200, null, mUsrEmptyData);
    }
    @Override
    public DtoResponse saveUser(User user) {
        if (userRepository.countByEmail(user.getUsr_email()) > 0) {
            return new DtoResponse(400, null, "Email already exists.");
        }

        if (userRepository.countByUsername(user.getUsr_username()) > 0) {
            return new DtoResponse(400, null, "Username already exists.");
        }
        try {
            // Encrypt the password before saving
            String hashedPassword = BCrypt.hashpw(user.getUsr_password(),BCrypt.gensalt());
            user.setUsr_password(hashedPassword);

            user.setUsr_status(1);
            user.setUsr_creaby(0);
            user.setUsr_creadate(new Date());

            userRepository.save(user);
            return new DtoResponse(200, user, mUsrCreateSuccess);
        } catch (Exception e) {
            return new DtoResponse(500, user, mUsrCrateFailed);
        }
    }
    @Override
    public DtoResponse updateUser(User user){
        try {
            User existingUser = userRepository.findById(user.getUsr_id()).orElse(null);
            if (existingUser == null) {
                return new DtoResponse(404, null, mUsrNotFound);
            }

            // Update only the fields that are provided in the user object
            if (user.getUsr_nama() != null) {
                existingUser.setUsr_nama(user.getUsr_nama());
            }
            if (user.getUsr_username() != null) {
                existingUser.setUsr_username(user.getUsr_username());
            }
            // Encrypt the password before updating
            if (user.getUsr_password() != null) {
                String hashedPassword = BCrypt.hashpw(user.getUsr_password(), BCrypt.gensalt());
                existingUser.setUsr_password(hashedPassword);
            }
            if (user.getUsr_email() != null) {
                existingUser.setUsr_email(user.getUsr_email());
            }
            if (user.getUsr_role() != null) {
                existingUser.setUsr_role(user.getUsr_role());
            }
            if (user.getUsr_status() != null) {
                existingUser.setUsr_status(user.getUsr_status());
            }
            if (user.getPro_id() != null) {
                existingUser.setPro_id(user.getPro_id());
            }
            if (user.getUsr_creaby() != null) {
                existingUser.setUsr_creaby(user.getUsr_creaby());
            }
            if (user.getUsr_creadate() != null) {
                existingUser.setUsr_creadate(user.getUsr_creadate());
            }
            if (user.getUsr_modiby() != null) {
                existingUser.setUsr_modiby(user.getUsr_modiby());
            }
            if (user.getUsr_modidate() != null) {
                existingUser.setUsr_modidate(user.getUsr_modidate());
            }

            User updatedUser = userRepository.save(existingUser);
            if (updatedUser != null) {
                return new DtoResponse(200, updatedUser, mUsrUpdateSuccess);
            } else {
                return new DtoResponse(500, null, mUsrUpdateFailed);
            }
        } catch (Exception e) {
            return new DtoResponse(500, null, mUsrUpdateFailed);
        }
    }

    @Override
    public DtoResponse deleteUser(User user){
        User userData = userRepository.findById(user.getUsr_id()).orElseThrow();
        if (userData != null){
            try {
                userRepository.delete(userData);
                return new DtoResponse(200,userData,mUsrDeleteSuccess);
            }catch (Exception e){
                return new DtoResponse(500,userData,mUsrDeleteFailed);
            }
        }
        return new DtoResponse(404,null,mUsrNotFound);
    }

    @Override
    public DtoResponse getUserByUsername(String username) {
        User user = userRepository.findByUsrUsername(username);
        if (user != null) {
            return new DtoResponse(200, user, "User found.");
        } else {
            return new DtoResponse(404, null, "User not found.");
        }
    }

}

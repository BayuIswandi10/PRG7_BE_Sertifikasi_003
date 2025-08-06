package id.co.prg7_sertifikasi_003.service;


import id.co.prg7_sertifikasi_003.model.User;
import id.co.prg7_sertifikasi_003.response.DtoResponse;

public interface UserService {
    DtoResponse getAllUsers();
    DtoResponse getUserActive();
    DtoResponse saveUser(User user);
    DtoResponse updateUser(User user);
    DtoResponse deleteUser(User user);
    DtoResponse getUserByUsername(String username);

}

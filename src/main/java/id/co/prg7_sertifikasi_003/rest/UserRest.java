package id.co.prg7_sertifikasi_003.rest;

import id.co.prg7_sertifikasi_003.model.User;
import id.co.prg7_sertifikasi_003.response.DtoResponse;
import id.co.prg7_sertifikasi_003.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("/users")
public class UserRest {
    @Autowired
    private UserService userService;

    public UserRest(UserService userService) { this.userService = userService; }

    @GetMapping("/getUsers")
    public DtoResponse getUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/getUserActive")
    public DtoResponse getUserActive() {
        return userService.getUserActive();
    }

    @PostMapping("/saveUser")
    public DtoResponse createUser(@RequestBody User user) {
        return userService.saveUser(user);
    }

    @PostMapping("/updateUser")
    public DtoResponse updateUser(@RequestBody User user){
        return userService.updateUser(user);
    }

    @PostMapping("/deleteUser")
    public DtoResponse deleteUser(@RequestBody User user){
        return userService.deleteUser(user);
    }

    @GetMapping("/getUserByUsername/{username}")
    public DtoResponse getUserByUsername(@PathVariable String username) {
        return userService.getUserByUsername(username);
    }
}

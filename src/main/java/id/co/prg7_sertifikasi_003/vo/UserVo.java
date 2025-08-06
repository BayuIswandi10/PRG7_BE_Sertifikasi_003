package id.co.prg7_sertifikasi_003.vo;

import id.co.prg7_sertifikasi_003.model.User;

public class UserVo {
    private Integer id;
    private String nama;
    private String email;
    private String username;
    private String password ;
    private String role;
    private Integer status;
    private Integer prodi;

    public UserVo() {
    }

    public UserVo(User user) {
        this.id = user.getUsr_id();
        this.nama = user.getUsr_nama();
        this.email = user.getUsr_email();
        this.username = user.getUsr_username();
        this.password = user.getUsr_password();
        this.role = user.getUsr_role();
        this.status = user.getUsr_status();
        this.prodi = user.getPro_id();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getProdi() {
        return prodi;
    }

    public void setProdi(Integer prodi) {
        this.prodi = prodi;
    }
}


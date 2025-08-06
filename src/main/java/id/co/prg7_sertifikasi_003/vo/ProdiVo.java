package id.co.prg7_sertifikasi_003.vo;

import id.co.prg7_sertifikasi_003.model.Prodi;

public class ProdiVo {
    private Integer id;
    private String nama;
    private Integer status;

    public ProdiVo(Prodi prodi){
        this.id=prodi.getPro_id();
        this.nama=prodi.getPro_nama();
        this.status=prodi.getPro_status();
    }

    public ProdiVo(){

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

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}

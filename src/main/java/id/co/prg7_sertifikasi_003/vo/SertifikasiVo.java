package id.co.prg7_sertifikasi_003.vo;

import id.co.prg7_sertifikasi_003.model.Sertifikasi;

public class SertifikasiVo {
    private int id;
    private String prodi;
    private String singkatan;
    private String jurusan;
    private int status;

    public  SertifikasiVo(){

    }

    public SertifikasiVo(Sertifikasi sertifikasi) {
        this.id = sertifikasi.getId();
        this.prodi = sertifikasi.getProdi();
        this.singkatan = sertifikasi.getSingkatan();
        this.jurusan = sertifikasi.getJurusan();
        this.status = sertifikasi.getStatus();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProdi() {
        return prodi;
    }

    public void setProdi(String prodi) {
        this.prodi = prodi;
    }

    public String getSingkatan() {
        return singkatan;
    }

    public void setSingkatan(String singkatan) {
        this.singkatan = singkatan;
    }

    public String getJurusan() {
        return jurusan;
    }

    public void setJurusan(String jurusan) {
        this.jurusan = jurusan;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
}

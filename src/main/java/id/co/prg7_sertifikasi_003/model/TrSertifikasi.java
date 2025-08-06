package id.co.prg7_sertifikasi_003.model;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "stf_trsertifikasi")
public class TrSertifikasi implements Serializable {
    @EmbeddedId
    private TrSertifikasiPK trSertifikasiPK;
    @Column(name = "tsk_status")
    private Integer tsk_status;
    @Column(name = "tsk_creaby")
    private Integer tsk_creaby;
    @Column(name = "tsk_creadate")
    private Date tsk_creadate;
    @Column(name = "tsk_modiby")
    private Integer tsk_modiby;
    @Column(name = "tsk_modidate")
    private Date tsk_modidate;

    public TrSertifikasi(){

    }

    public TrSertifikasi(TrSertifikasiPK trSertifikasiPK, Integer tsk_status, Integer tsk_creaby, Date tsk_creadate, Integer tsk_modiby, Date tsk_modidate) {
        this.trSertifikasiPK = trSertifikasiPK;
        this.tsk_status = tsk_status;
        this.tsk_creaby = tsk_creaby;
        this.tsk_creadate = tsk_creadate;
        this.tsk_modiby = tsk_modiby;
        this.tsk_modidate = tsk_modidate;
    }

    public TrSertifikasiPK getTrSertifikasiPK() {
        return trSertifikasiPK;
    }

    public void setTrSertifikasiPK(TrSertifikasiPK trSertifikasiPK) {
        this.trSertifikasiPK = trSertifikasiPK;
    }

    public Integer getTsk_status() {
        return tsk_status;
    }

    public void setTsk_status(Integer tsk_status) {
        this.tsk_status = tsk_status;
    }

    public Integer getTsk_creaby() {
        return tsk_creaby;
    }

    public void setTsk_creaby(Integer tsk_creaby) {
        this.tsk_creaby = tsk_creaby;
    }

    public Date getTsk_creadate() {
        return tsk_creadate;
    }

    public void setTsk_creadate(Date tsk_creadate) {
        this.tsk_creadate = tsk_creadate;
    }

    public Integer getTsk_modiby() {
        return tsk_modiby;
    }

    public void setTsk_modiby(Integer tsk_modiby) {
        this.tsk_modiby = tsk_modiby;
    }

    public Date getTsk_modidate() {
        return tsk_modidate;
    }

    public void setTsk_modidate(Date tsk_modidate) {
        this.tsk_modidate = tsk_modidate;
    }
}

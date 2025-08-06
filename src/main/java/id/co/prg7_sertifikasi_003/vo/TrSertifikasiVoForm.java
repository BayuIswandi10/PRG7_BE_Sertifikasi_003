package id.co.prg7_sertifikasi_003.vo;

import id.co.prg7_sertifikasi_003.model.TrSertifikasi;

import java.util.Date;

public class TrSertifikasiVoForm {
    private Integer tskId;
    private Integer usrId;
    private Integer dskId;
    private Integer status;
    private Integer creaby;
    private Date creadate;
    private Integer modiby;
    private Date modidate;

    public TrSertifikasiVoForm(){

    }

    public TrSertifikasiVoForm(TrSertifikasi trSertifikasi){
        this.tskId = trSertifikasi.getTrSertifikasiPK().getTsk_id();
        this.usrId = trSertifikasi.getTrSertifikasiPK().getUsr_id();
        this.dskId = trSertifikasi.getTrSertifikasiPK().getDsk_id();
        this.status = trSertifikasi.getTsk_status();
        this.creaby = trSertifikasi.getTsk_creaby();
        this.creadate = trSertifikasi.getTsk_creadate();
        this.modiby = trSertifikasi.getTsk_modiby();
        this.modidate = trSertifikasi.getTsk_modidate();
    }

    public Integer getTskId() {
        return tskId;
    }

    public void setTskId(Integer tskId) {
        this.tskId = tskId;
    }

    public Integer getUsrId() {
        return usrId;
    }

    public void setUsrId(Integer usrId) {
        this.usrId = usrId;
    }

    public Integer getDskId() {
        return dskId;
    }

    public void setDskId(Integer dskId) {
        this.dskId = dskId;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getCreaby() {
        return creaby;
    }

    public void setCreaby(Integer creaby) {
        this.creaby = creaby;
    }

    public Date getCreadate() {
        return creadate;
    }

    public void setCreadate(Date creadate) {
        this.creadate = creadate;
    }

    public Integer getModiby() {
        return modiby;
    }

    public void setModiby(Integer modiby) {
        this.modiby = modiby;
    }

    public Date getModidate() {
        return modidate;
    }

    public void setModidate(Date modidate) {
        this.modidate = modidate;
    }
}

package id.co.prg7_sertifikasi_003.vo;

import id.co.prg7_sertifikasi_003.model.TrSertifikasi;

import java.io.Serializable;

public class TrSertifikasiVo implements Serializable {
    private Integer tskId;
    private Integer usrId;
    private Integer dskId;
    private Integer status;

    public TrSertifikasiVo(){

    }

    public TrSertifikasiVo(TrSertifikasi trSertifikasi) {
        this.tskId = trSertifikasi.getTrSertifikasiPK().getTsk_id();
        this.usrId = trSertifikasi.getTrSertifikasiPK().getUsr_id();
        this.dskId = trSertifikasi.getTrSertifikasiPK().getDsk_id();
        this.status = trSertifikasi.getTsk_status();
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
}

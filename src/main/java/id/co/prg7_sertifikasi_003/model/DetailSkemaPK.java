package id.co.prg7_sertifikasi_003.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Column;

import java.io.Serializable;

@Embeddable
public class DetailSkemaPK implements Serializable {
    @Column(name = "skm_id")
    private Integer skm_id;
    @Column(name = "pro_id")
    private Integer pro_id;
    @Column(name = "dsk_id")
    private Integer dsk_id;
    public DetailSkemaPK(){

    }

    public DetailSkemaPK(Integer skm_id, Integer pro_id, Integer dsk_id) {
        this.skm_id = skm_id;
        this.pro_id = pro_id;
        this.dsk_id = dsk_id;
    }

    public Integer getSkm_id() {
        return skm_id;
    }

    public void setSkm_id(Integer skm_id) {
        this.skm_id = skm_id;
    }

    public Integer getPro_id() {
        return pro_id;
    }

    public void setPro_id(Integer pro_id) {
        this.pro_id = pro_id;
    }

    public Integer getDsk_id() {
        return dsk_id;
    }

    public void setDsk_id(Integer dsk_id) {
        this.dsk_id = dsk_id;
    }
}

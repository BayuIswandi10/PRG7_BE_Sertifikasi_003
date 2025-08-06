package id.co.prg7_sertifikasi_003.repository;

import id.co.prg7_sertifikasi_003.model.TrSertifikasi;
import id.co.prg7_sertifikasi_003.model.TrSertifikasiPK;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;

import java.util.List;

public interface TrSertifikasiRepository extends JpaRepository<TrSertifikasi, TrSertifikasiPK> {
    @Procedure(procedureName = "get_active_transaksi_Sertifikasi")
    List<TrSertifikasi>findByStatus(int status);
}

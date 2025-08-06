package id.co.prg7_sertifikasi_003.repository;

import id.co.prg7_sertifikasi_003.model.Prodi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

import static id.co.prg7_sertifikasi_003.constant.ProdiConstant.qProAllDataActive;

@Repository
public interface ProdiRepository extends JpaRepository<Prodi, Integer> {
    @Query(value = qProAllDataActive, nativeQuery = true)
    List<Prodi>findByStatus(int status);
}

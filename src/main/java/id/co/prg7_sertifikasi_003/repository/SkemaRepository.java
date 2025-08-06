package id.co.prg7_sertifikasi_003.repository;

import id.co.prg7_sertifikasi_003.model.Skema;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

import static id.co.prg7_sertifikasi_003.constant.SkemaConstant.qAllDataActive;

@Repository
public interface SkemaRepository extends JpaRepository<Skema, Integer> {
    @Query(value = qAllDataActive, nativeQuery = true)
    List<Skema> findByStatus(int status);
}

package id.co.prg7_sertifikasi_003.repository;

import id.co.prg7_sertifikasi_003.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

import static id.co.prg7_sertifikasi_003.constant.UserConstant.qUsrAllDataActive;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {
    @Query(value = qUsrAllDataActive,nativeQuery = true)
    List<User> findByUsr_status(int status);

    @Query(value = "SELECT * FROM stf_msuser WHERE usr_username = :username", nativeQuery = true)
    User findByUsrUsername(@Param("username") String username);

    @Query("SELECT COUNT(u) FROM User u WHERE u.usr_email = :email")
    int countByEmail(@Param("email") String email);

    @Query("SELECT COUNT(u) FROM User u WHERE u.usr_username = :username")
    int countByUsername(@Param("username") String username);
}

package cl.duoc.barriodigital.requests.repo;

import cl.duoc.barriodigital.requests.domain.CandadoCupo;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface CandadoCupoRepository extends JpaRepository<CandadoCupo, Long> {

    /** SELECT ... FOR UPDATE: se suelta al terminar la transaccion. Sin fila (tests sin Flyway) no bloquea. */
    // ponytail: un solo candado para todos los tipos; si las admisiones se encolan, una fila por tipoId.
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select c from CandadoCupo c where c.id = 1")
    Optional<CandadoCupo> tomar();
}

package cl.duoc.barriodigital.requests.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** La fila unica que se bloquea al admitir (V8). No guarda datos. */
@Entity
@Table(name = "candado_cupo")
public class CandadoCupo {

    @Id
    private Long id;
}

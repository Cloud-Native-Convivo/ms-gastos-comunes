package com.convivo.gastoscomunes.domain;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitudJobRepository extends JpaRepository<SolicitudJob, String> {

    Optional<SolicitudJob> findByTicketIdAndUsuarioId(String ticketId, String usuarioId);
}

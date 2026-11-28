package com.convivo.gastoscomunes.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.Instant;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.ActiveProfiles;

/** Inserción real contra H2 (perfil local): el claim del consumer depende de que un job nuevo sea INSERT y no merge. */
@SpringBootTest
@ActiveProfiles("local")
class SolicitudJobRepositoryTest {

    private static final String TICKET = "ticket-repo-test";

    @Autowired
    private SolicitudJobRepository repository;

    @AfterEach
    void limpiar() {
        repository.deleteById(TICKET);
    }

    private static SolicitudJob nuevoJob(String estado) {
        return new SolicitudJob(TICKET, "GASTOS", "REGISTRAR_GASTO", "admin-1", estado, null, null, Instant.now(), Instant.now());
    }

    @Test
    void segundoJobNuevoConMismoTicketChocaConLaPk() {
        repository.saveAndFlush(nuevoJob("PROCESANDO"));

        assertThatThrownBy(() -> repository.saveAndFlush(nuevoJob("PROCESANDO")))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    void jobCargadoSeActualizaEnVezDeInsertarse() {
        SolicitudJob insertado = repository.saveAndFlush(nuevoJob("PROCESANDO"));
        assertThat(insertado.isNew()).isFalse();

        SolicitudJob cargado = repository.findById(TICKET).orElseThrow();
        assertThat(cargado.isNew()).isFalse();
        cargado.setEstado("COMPLETADO");
        repository.save(cargado);

        assertThat(repository.findById(TICKET).orElseThrow().getEstado()).isEqualTo("COMPLETADO");
    }
}

package com.convivo.gastoscomunes.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.PostLoad;
import jakarta.persistence.PostPersist;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import java.time.Instant;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;
import org.springframework.data.domain.Persistable;

@Entity
@Table(name = "solicitudes_jobs")
public class SolicitudJob implements Persistable<String> {

    @Id
    @Column(name = "ticket_id", length = 64)
    private String ticketId;

    @Column(nullable = false, length = 30)
    private String modulo;

    @Column(nullable = false, length = 50)
    private String accion;

    @Column(name = "usuario_id", nullable = false, length = 100)
    private String usuarioId;

    @Column(nullable = false, length = 20)
    private String estado;

    @Lob
    @Column
    private String resultado;

    @Lob
    @Column
    private String error;

    @CreationTimestamp
    @JdbcTypeCode(SqlTypes.TIMESTAMP)
    @Column(name = "creado_en", nullable = false, updatable = false)
    private Instant creadoEn;

    @UpdateTimestamp
    @JdbcTypeCode(SqlTypes.TIMESTAMP)
    @Column(name = "actualizado_en", nullable = false)
    private Instant actualizadoEn;

    // El id es asignado: sin esto save() hace merge (SELECT + UPDATE) y un ticket duplicado no choca en la PK.
    @Transient
    private boolean nuevo = true;

    public SolicitudJob() {
    }

    public SolicitudJob(
            String ticketId,
            String modulo,
            String accion,
            String usuarioId,
            String estado,
            String resultado,
            String error,
            Instant creadoEn,
            Instant actualizadoEn) {
        this.ticketId = ticketId;
        this.modulo = modulo;
        this.accion = accion;
        this.usuarioId = usuarioId;
        this.estado = estado;
        this.resultado = resultado;
        this.error = error;
        this.creadoEn = creadoEn;
        this.actualizadoEn = actualizadoEn;
    }

    @Override
    public String getId() {
        return ticketId;
    }

    @Override
    public boolean isNew() {
        return nuevo;
    }

    @PostLoad
    @PostPersist
    void marcarNoNuevo() {
        nuevo = false;
    }

    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public String getModulo() {
        return modulo;
    }

    public void setModulo(String modulo) {
        this.modulo = modulo;
    }

    public String getAccion() {
        return accion;
    }

    public void setAccion(String accion) {
        this.accion = accion;
    }

    public String getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(String usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public Instant getCreadoEn() {
        return creadoEn;
    }

    public void setCreadoEn(Instant creadoEn) {
        this.creadoEn = creadoEn;
    }

    public Instant getActualizadoEn() {
        return actualizadoEn;
    }

    public void setActualizadoEn(Instant actualizadoEn) {
        this.actualizadoEn = actualizadoEn;
    }
}

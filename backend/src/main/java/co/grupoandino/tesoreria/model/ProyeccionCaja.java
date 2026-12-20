package co.grupoandino.tesoreria.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class ProyeccionCaja extends BaseEntity {
    private LocalDate semanaInicio;
    private Boolean alerta;
    private String observacion;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "filial_id")
    private Filial filial;

    public LocalDate getSemanaInicio() { return semanaInicio; }
    public void setSemanaInicio(LocalDate v) { this.semanaInicio = v; }
    public Boolean getAlerta() { return alerta; }
    public void setAlerta(Boolean v) { this.alerta = v; }
    public String getObservacion() { return observacion; }
    public void setObservacion(String v) { this.observacion = v; }
    public Filial getFilial() { return filial; }
    public void setFilial(Filial v) { this.filial = v; }
}

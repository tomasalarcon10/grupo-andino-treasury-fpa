package co.grupoandino.tesoreria.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ProyeccionCajaDTO {
    private Long id;
    private Long version;
    private LocalDate semanaInicio;
    private Boolean alerta;
    private String observacion;
    private Long filialId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public LocalDate getSemanaInicio() { return semanaInicio; }
    public void setSemanaInicio(LocalDate v) { this.semanaInicio = v; }
    public Boolean getAlerta() { return alerta; }
    public void setAlerta(Boolean v) { this.alerta = v; }
    public String getObservacion() { return observacion; }
    public void setObservacion(String v) { this.observacion = v; }
    public Long getFilialId() { return filialId; }
    public void setFilialId(Long v) { this.filialId = v; }
}

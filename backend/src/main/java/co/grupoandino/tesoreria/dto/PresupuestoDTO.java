package co.grupoandino.tesoreria.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class PresupuestoDTO {
    private Long id;
    private Long version;
    private Integer anio;
    private Integer numeroVersion;
    private String estado;
    private String notas;
    private Long filialId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public Integer getAnio() { return anio; }
    public void setAnio(Integer v) { this.anio = v; }
    public Integer getNumeroVersion() { return numeroVersion; }
    public void setNumeroVersion(Integer v) { this.numeroVersion = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public String getNotas() { return notas; }
    public void setNotas(String v) { this.notas = v; }
    public Long getFilialId() { return filialId; }
    public void setFilialId(Long v) { this.filialId = v; }
}

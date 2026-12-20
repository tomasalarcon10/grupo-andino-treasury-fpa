package co.grupoandino.tesoreria.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class FlujoCajaDTO {
    private Long id;
    private Long version;
    private String tipo;
    private Integer semana;
    private BigDecimal valor;
    private BigDecimal probabilidad;
    private Long proyeccionCajaId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }
    public Integer getSemana() { return semana; }
    public void setSemana(Integer v) { this.semana = v; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal v) { this.valor = v; }
    public BigDecimal getProbabilidad() { return probabilidad; }
    public void setProbabilidad(BigDecimal v) { this.probabilidad = v; }
    public Long getProyeccionCajaId() { return proyeccionCajaId; }
    public void setProyeccionCajaId(Long v) { this.proyeccionCajaId = v; }
}

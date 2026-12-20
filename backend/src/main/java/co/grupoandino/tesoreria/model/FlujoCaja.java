package co.grupoandino.tesoreria.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class FlujoCaja extends BaseEntity {
    private String tipo;
    private Integer semana;
    @Column(precision = 19, scale = 4)
    private BigDecimal valor;
    @Column(precision = 19, scale = 4)
    private BigDecimal probabilidad;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proyeccion_caja_id")
    private ProyeccionCaja proyeccionCaja;

    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }
    public Integer getSemana() { return semana; }
    public void setSemana(Integer v) { this.semana = v; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal v) { this.valor = v; }
    public BigDecimal getProbabilidad() { return probabilidad; }
    public void setProbabilidad(BigDecimal v) { this.probabilidad = v; }
    public ProyeccionCaja getProyeccionCaja() { return proyeccionCaja; }
    public void setProyeccionCaja(ProyeccionCaja v) { this.proyeccionCaja = v; }
}

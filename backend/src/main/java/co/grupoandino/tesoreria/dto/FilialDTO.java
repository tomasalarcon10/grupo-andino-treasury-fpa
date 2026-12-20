package co.grupoandino.tesoreria.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class FilialDTO {
    private Long id;
    private Long version;
    private String nombre;
    private String nit;
    private String logo;
    private String sector;
    private String monedaFuncional;
    private String gerenteFinanciero;
    private BigDecimal cajaMinima;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getNombre() { return nombre; }
    public void setNombre(String v) { this.nombre = v; }
    public String getNit() { return nit; }
    public void setNit(String v) { this.nit = v; }
    public String getLogo() { return logo; }
    public void setLogo(String v) { this.logo = v; }
    public String getSector() { return sector; }
    public void setSector(String v) { this.sector = v; }
    public String getMonedaFuncional() { return monedaFuncional; }
    public void setMonedaFuncional(String v) { this.monedaFuncional = v; }
    public String getGerenteFinanciero() { return gerenteFinanciero; }
    public void setGerenteFinanciero(String v) { this.gerenteFinanciero = v; }
    public BigDecimal getCajaMinima() { return cajaMinima; }
    public void setCajaMinima(BigDecimal v) { this.cajaMinima = v; }
}

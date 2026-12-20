package co.grupoandino.tesoreria.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ProveedorDTO {
    private Long id;
    private Long version;
    private String razonSocial;
    private String nit;
    private String logo;
    private String banco;
    private String cuentaBancaria;
    private LocalDate fechaCambioCuenta;
    private Integer condicionPagoDias;
    private String calificacion;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String v) { this.razonSocial = v; }
    public String getNit() { return nit; }
    public void setNit(String v) { this.nit = v; }
    public String getLogo() { return logo; }
    public void setLogo(String v) { this.logo = v; }
    public String getBanco() { return banco; }
    public void setBanco(String v) { this.banco = v; }
    public String getCuentaBancaria() { return cuentaBancaria; }
    public void setCuentaBancaria(String v) { this.cuentaBancaria = v; }
    public LocalDate getFechaCambioCuenta() { return fechaCambioCuenta; }
    public void setFechaCambioCuenta(LocalDate v) { this.fechaCambioCuenta = v; }
    public Integer getCondicionPagoDias() { return condicionPagoDias; }
    public void setCondicionPagoDias(Integer v) { this.condicionPagoDias = v; }
    public String getCalificacion() { return calificacion; }
    public void setCalificacion(String v) { this.calificacion = v; }
}

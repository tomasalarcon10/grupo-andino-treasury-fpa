package co.grupoandino.tesoreria.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Proveedor extends BaseEntity {
    private String razonSocial;
    private String nit;
    private String logo;
    private String banco;
    private String cuentaBancaria;
    private LocalDate fechaCambioCuenta;
    private Integer condicionPagoDias;
    private String calificacion;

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

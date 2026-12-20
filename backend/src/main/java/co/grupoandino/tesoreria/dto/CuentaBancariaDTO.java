package co.grupoandino.tesoreria.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class CuentaBancariaDTO {
    private Long id;
    private Long version;
    private String banco;
    private String numero;
    private String moneda;
    private BigDecimal saldo;
    private String logoBanco;
    private Long filialId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getBanco() { return banco; }
    public void setBanco(String v) { this.banco = v; }
    public String getNumero() { return numero; }
    public void setNumero(String v) { this.numero = v; }
    public String getMoneda() { return moneda; }
    public void setMoneda(String v) { this.moneda = v; }
    public BigDecimal getSaldo() { return saldo; }
    public void setSaldo(BigDecimal v) { this.saldo = v; }
    public String getLogoBanco() { return logoBanco; }
    public void setLogoBanco(String v) { this.logoBanco = v; }
    public Long getFilialId() { return filialId; }
    public void setFilialId(Long v) { this.filialId = v; }
}

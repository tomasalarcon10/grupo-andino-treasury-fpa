package co.grupoandino.tesoreria.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class CuentaBancaria extends BaseEntity {
    private String banco;
    private String numero;
    private String moneda;
    @Column(precision = 19, scale = 4)
    private BigDecimal saldo;
    private String logoBanco;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "filial_id")
    private Filial filial;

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
    public Filial getFilial() { return filial; }
    public void setFilial(Filial v) { this.filial = v; }
}

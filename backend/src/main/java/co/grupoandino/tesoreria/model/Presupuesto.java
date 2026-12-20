package co.grupoandino.tesoreria.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Presupuesto extends BaseEntity {
    private Integer anio;
    private Integer numeroVersion;
    private String estado;
    @Column(length = 2000)
    private String notas;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "filial_id")
    private Filial filial;

    public Integer getAnio() { return anio; }
    public void setAnio(Integer v) { this.anio = v; }
    public Integer getNumeroVersion() { return numeroVersion; }
    public void setNumeroVersion(Integer v) { this.numeroVersion = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public String getNotas() { return notas; }
    public void setNotas(String v) { this.notas = v; }
    public Filial getFilial() { return filial; }
    public void setFilial(Filial v) { this.filial = v; }
}

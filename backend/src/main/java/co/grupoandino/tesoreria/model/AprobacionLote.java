package co.grupoandino.tesoreria.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class AprobacionLote extends BaseEntity {
    private String aprobador;
    private LocalDateTime fecha;
    private String decision;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lote_pago_id")
    private LotePago lotePago;

    public String getAprobador() { return aprobador; }
    public void setAprobador(String v) { this.aprobador = v; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime v) { this.fecha = v; }
    public String getDecision() { return decision; }
    public void setDecision(String v) { this.decision = v; }
    public LotePago getLotePago() { return lotePago; }
    public void setLotePago(LotePago v) { this.lotePago = v; }
}

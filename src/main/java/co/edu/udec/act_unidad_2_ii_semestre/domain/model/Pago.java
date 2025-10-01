/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.act_unidad_2_ii_semestre.domain.model;

import co.edu.udec.act_unidad_2_ii_semestre.domain.enums.EstadoPago;
import co.edu.udec.act_unidad_2_ii_semestre.domain.exceptions.PagoException;
import co.edu.udec.act_unidad_2_ii_semestre.domain.valueobjects.Monto;
import co.edu.udec.act_unidad_2_ii_semestre.domain.valueobjects.PagoId;
import java.time.LocalDateTime;

/**
 *
 * @author navid
 */
public class Pago {
      private final PagoId id;
    private final Pagador pagador;
    private Monto monto;
    private EstadoPago estado;
    private final LocalDateTime fecha;

    public Pago(PagoId id, Pagador pagador, Monto monto) {
        if (pagador == null) throw new PagoException("Debe existir un pagador");
        if (monto == null) throw new PagoException("Monto no puede ser nulo");
        this.id = id;
        this.pagador = pagador;
        this.monto = monto;
        this.estado = EstadoPago.PENDIENTE;
        this.fecha = LocalDateTime.now();
    }

    public void confirmarPago() {
        if (estado == EstadoPago.CONFIRMADO)
            throw new PagoException("El pago ya está confirmado");
        this.estado = EstadoPago.CONFIRMADO;
    }

    public PagoId getId() { return id; }
    public Pagador getPagador() { return pagador; }
    public Monto getMonto() { return monto; }
    public EstadoPago getEstado() { return estado; }
    public LocalDateTime getFecha() { return fecha; }
}

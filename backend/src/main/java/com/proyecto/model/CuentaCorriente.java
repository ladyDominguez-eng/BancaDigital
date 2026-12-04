/*
 * QUÉ HACE: Cuenta corriente (hereda de Cuenta); permite sobregiro.
 * PATRÓN: Polimorfismo (GRASP)
 * PARA QUÉ SIRVE: definir sus propias reglas de saldo.
 */
package com.proyecto.model;

import java.math.BigDecimal; // números decimales exactos para dinero

public class CuentaCorriente extends Cuenta  {
    private static final BigDecimal SOBREGIRO = new BigDecimal("500.00");

    @Override
    public BigDecimal getSaldoDisponible() { return saldo.add(SOBREGIRO); }

    @Override
    public String getTipo() { return "CORRIENTE"; }

    // Puede quedar en negativo hasta el monto del sobregiro
    @Override
    public BigDecimal getSaldoMinimo() { return SOBREGIRO.negate(); }
}
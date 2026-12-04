/*
 * QUÉ HACE: Cuenta de ahorro (hereda de Cuenta).
 * PATRÓN: Polimorfismo (GRASP)
 * PARA QUÉ SIRVE: definir sus propias reglas de saldo.
 */
package com.proyecto.model;

import java.math.BigDecimal; // números decimales exactos para dinero

public class CuentaAhorro extends Cuenta  {
    @Override
    public BigDecimal getSaldoDisponible() { return saldo; }

    @Override
    public String getTipo() { return "AHORRO"; }
}
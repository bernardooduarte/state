package com.bernardoduarte.state;

public class Euro extends TaxaCambio {

    public Euro(double valorEmReais, EstadoTaxaCambio estadoInicial) {
        super("EUR", valorEmReais, estadoInicial);
    }
}


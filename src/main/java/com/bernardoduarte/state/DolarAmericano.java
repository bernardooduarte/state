package com.bernardoduarte.state;

public class DolarAmericano extends TaxaCambio {

    public DolarAmericano(double valorEmReais, EstadoTaxaCambio estadoInicial) {
        super("USD", valorEmReais, estadoInicial);
    }
}


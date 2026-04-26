package com.bernardoduarte.state;

public class LibraEsterlina extends TaxaCambio {

    public LibraEsterlina(double valorEmReais, EstadoTaxaCambio estadoInicial) {
        super("GBP", valorEmReais, estadoInicial);
    }
}


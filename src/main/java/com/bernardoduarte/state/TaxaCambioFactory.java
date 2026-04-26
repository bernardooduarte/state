package com.bernardoduarte.state;

public abstract class TaxaCambioFactory {
    public abstract TaxaCambio criarTaxa(double valorEmReais);

    public abstract EstadoTaxaCambio criarEstadoInicial();
}


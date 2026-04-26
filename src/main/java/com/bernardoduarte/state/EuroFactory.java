package com.bernardoduarte.state;

public class EuroFactory extends TaxaCambioFactory {
    @Override
    public TaxaCambio criarTaxa(double valorEmReais) {
        return new Euro(valorEmReais, criarEstadoInicial());
    }

    @Override
    public EstadoTaxaCambio criarEstadoInicial() {
        return new EstadoMoedaOrigem();
    }
}


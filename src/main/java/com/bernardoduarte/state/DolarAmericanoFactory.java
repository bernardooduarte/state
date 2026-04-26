package com.bernardoduarte.state;

public class DolarAmericanoFactory extends TaxaCambioFactory {
    @Override
    public TaxaCambio criarTaxa(double valorEmReais) {
        return new DolarAmericano(valorEmReais, criarEstadoInicial());
    }

    @Override
    public EstadoTaxaCambio criarEstadoInicial() {
        return new EstadoMoedaOrigem();
    }
}


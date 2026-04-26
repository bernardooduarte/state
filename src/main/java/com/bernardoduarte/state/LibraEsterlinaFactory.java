package com.bernardoduarte.state;

public class LibraEsterlinaFactory extends TaxaCambioFactory {
    @Override
    public TaxaCambio criarTaxa(double valorEmReais) {
        return new LibraEsterlina(valorEmReais, criarEstadoInicial());
    }

    @Override
    public EstadoTaxaCambio criarEstadoInicial() {
        return new EstadoMoedaOrigem();
    }
}


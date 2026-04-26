package com.bernardoduarte.state;

public class EstadoComparativo implements EstadoTaxaCambio {

    @Override
    public String getNome() {
        return "Comparativo";
    }

    @Override
    public String formatar(TaxaCambio taxaCambio) {
        return taxaCambio.formatarMoedaOrigem() + " | " + taxaCambio.formatarEmReais();
    }

    @Override
    public EstadoTaxaCambio proximoEstado() {
        return new EstadoMoedaOrigem();
    }
}
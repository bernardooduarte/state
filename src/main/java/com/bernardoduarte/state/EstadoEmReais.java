package com.bernardoduarte.state;

public class EstadoEmReais implements EstadoTaxaCambio {

    @Override
    public String getNome() {
        return "Em Reais";
    }

    @Override
    public String formatar(TaxaCambio taxaCambio) {
        return taxaCambio.formatarEmReais();
    }

    @Override
    public EstadoTaxaCambio proximoEstado() {
        return new EstadoComparativo();
    }
}
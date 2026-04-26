package com.bernardoduarte.state;

public class EstadoMoedaOrigem implements EstadoTaxaCambio {

    @Override
    public String getNome() {
        return "Moeda de Origem";
    }

    @Override
    public String formatar(TaxaCambio taxaCambio) {
        return taxaCambio.formatarMoedaOrigem();
    }

    @Override
    public EstadoTaxaCambio proximoEstado() {
        return new EstadoEmReais();
    }
}
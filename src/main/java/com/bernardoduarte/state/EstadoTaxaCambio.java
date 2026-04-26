package com.bernardoduarte.state;

public interface EstadoTaxaCambio {

    String getNome();

    String formatar(TaxaCambio taxaCambio);

    EstadoTaxaCambio proximoEstado();
}
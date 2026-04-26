package com.bernardoduarte.state;

public abstract class TaxaCambio {

    protected String moeda;
    protected double valorEmReais;
    protected EstadoTaxaCambio estadoAtual;

    public TaxaCambio(String moeda, double valorEmReais, EstadoTaxaCambio estadoInicial) {
        this.moeda = moeda;
        this.valorEmReais = valorEmReais;
        this.estadoAtual = estadoInicial;
    }

    public String getMoeda() {
        return moeda;
    }

    public double getValorEmReais() {
        return valorEmReais;
    }

    public void alterarEstado(EstadoTaxaCambio novoEstado) {
        this.estadoAtual = novoEstado;
    }

    public void avancarEstado() {
        this.estadoAtual = estadoAtual.proximoEstado();
    }

    public void exibirInfo() {
        System.out.println("Moeda: " + moeda + " | Estado: " + estadoAtual.getNome() + " | Taxa: " + estadoAtual.formatar(this));
    }

    public String formatarMoedaOrigem() {
        return simboloDaMoeda() + " " + String.format("%.2f", valorEmReais);
    }

    public String formatarEmReais() {
        return "R$ " + String.format("%.2f", valorEmReais);
    }

    public String simboloDaMoeda() {
        return switch (moeda) {
            case "USD" -> "US$";
            case "EUR" -> "EUR";
            case "GBP" -> "GBP";
            default -> moeda;
        };
    }
}


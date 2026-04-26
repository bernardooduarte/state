package com.bernardoduarte.state;

public class TesteApp {

    public static void main(String[] args) {
        GerenciadorTaxaCambio gerenciador = new GerenciadorTaxaCambio();

        TaxaCambioFactory dolarFactory = new DolarAmericanoFactory();
        TaxaCambioFactory euroFactory = new EuroFactory();
        TaxaCambioFactory libraFactory = new LibraEsterlinaFactory();

        TaxaCambio dolar = dolarFactory.criarTaxa(5.17);
        TaxaCambio euro = euroFactory.criarTaxa(5.62);
        TaxaCambio libra = libraFactory.criarTaxa(6.55);

        gerenciador.adicionarTaxa(dolar);
        gerenciador.adicionarTaxa(euro);
        gerenciador.adicionarTaxa(libra);

        System.out.println("\nPainel inicial (Estado: moeda de origem):");
        gerenciador.exibirPainel();

        System.out.println("\nAvancando para o proximo estado (visualizacao em reais)...");
        gerenciador.avancarEstadoDeTodasAsTaxas();
        gerenciador.exibirPainel();

        System.out.println("\nAvancando para o proximo estado (visualizacao comparativa)...");
        gerenciador.avancarEstadoDeTodasAsTaxas();
        gerenciador.exibirPainel();
    }

}


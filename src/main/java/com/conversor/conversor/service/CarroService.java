package com.conversor.conversor.service;

import org.springframework.stereotype.Service;

@Service
public class CarroService {

    public double gastoMensal(double kmMes, double consumo, double preco){
        return (kmMes / consumo) * preco;
    }

    public double gastoDiario(double gastoMensal){
        return (gastoMensal / 30);
    }

    public double custoPorKm(double preco, double consumo){
        return preco / consumo;
    }

    public int tanquesPorMes(double gastoMensal, double preco){
        double capacidade = 50;
        double custoTanque = capacidade * preco;
        return (int) Math.ceil(gastoMensal/custoTanque);
    }

    public String compararCombustiveis(double kmMes, double consumoGasolina, double precoGasolina,
                                       double consumoEtanol, double precoEtanol) {
        double gastoGasolina = gastoMensal(kmMes, consumoGasolina, precoGasolina);
        double gastoEtanol = gastoMensal(kmMes, consumoEtanol, precoEtanol);

        if(gastoGasolina < gastoEtanol){
            return String.format("Gasolina é mais vantajosa! Gasto: R$ %.2f vs R$ %.2f", gastoGasolina, gastoEtanol);
        } else if(gastoEtanol < gastoGasolina){
            return String.format("Etanol é mais vantajoso! Gasto: R$ %.2f vs R$ %.2f", gastoEtanol, gastoGasolina);
        } else{
            return "Gasolina e Etanol custam praticamente o mesmo!";
        }
    }

}

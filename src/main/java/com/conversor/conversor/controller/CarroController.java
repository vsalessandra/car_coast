package com.conversor.conversor.controller;

import org.springframework.ui.Model;
import com.conversor.conversor.service.CarroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CarroController {

    @Autowired
    private CarroService carroService;

    @GetMapping("/")
        public String index() {
            return "index";
    }

    @PostMapping("/calcular")
    public String calcular(
            @RequestParam double kmPorMes,
            @RequestParam double consumo,
            @RequestParam double preco,
            Model model
    ) {
        double mensal = carroService.gastoMensal(kmPorMes, consumo, preco);
        double diario = carroService.gastoDiario(mensal);
        double porKm = carroService.custoPorKm(preco, consumo);
        int tanques = carroService.tanquesPorMes(mensal, preco);

        model.addAttribute("mensal", mensal);
        model.addAttribute("diario", diario);
        model.addAttribute("porKm", porKm);
        model.addAttribute("tanques", tanques);

        return "result";
    }

    @GetMapping("/comparativo")
    public String comparativoForm() {
        return "comparativo_form";
    }


    @PostMapping("/comparar")
    public String comparar(
            @RequestParam double kmPorMes,
            @RequestParam double consumoGasolina,
            @RequestParam double precoGasolina,
            @RequestParam double consumoEtanol,
            @RequestParam double precoEtanol,
            Model model) {

        String resultado = carroService.compararCombustiveis(kmPorMes, consumoGasolina, precoGasolina,
                consumoEtanol, precoEtanol);

        model.addAttribute("resultado", resultado);
        return "comparativo";
    }


}
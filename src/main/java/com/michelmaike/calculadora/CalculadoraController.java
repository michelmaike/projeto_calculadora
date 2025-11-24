package com.michelmaike.calculadora;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalculadoraController {

    @GetMapping("/somar")
    public double somar(@RequestParam double a, @RequestParam double b){
        return a+b;
    }

    @GetMapping("/subtrair")
    public double subtrair(@RequestParam double a, @RequestParam double b){
        return a-b;
    }

    @GetMapping("/multiplicar")
    public double multiplicar(@RequestParam double a, @RequestParam double b){
        return a*b;
    }

    @GetMapping("/dividir")
    public double dividir(@RequestParam double a, @RequestParam double b){
        return a/b;
    }

    @GetMapping("/raizQuadrada")
    public double raizQuadrada(@RequestParam double a){
        return Math.sqrt(a);
    }

    @GetMapping("/raizCubica")
    public double raizCubica(@RequestParam double a){
        return Math.cbrt(a);
    }

    @GetMapping("/potencia")
    public double potencia(@RequestParam double base, @RequestParam double expoente){
        return Math.pow(base, expoente);
    }

    @GetMapping("/converterBinario")
    public String converterBinario(@RequestParam int numero){
        return Integer.toBinaryString(numero);
    }

    @GetMapping("/elevar10")
    public double elevar10(@RequestParam double expoente){
        return Math.pow(10, expoente);
    }

    @GetMapping("/fatorial")
    public long fatorial(@RequestParam int numero){
        if (numero < 0) return 0;
        long resultado = 1;
        for (int i = 2; i <= numero; i++) {
            resultado *= i;
        }
        return resultado;
    }

    @GetMapping("/pi")
    public double pi(){
        return Math.PI;
    }
}

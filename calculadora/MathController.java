package com.annaclara.calculadora;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;


@RestController

public class MathController {
	
	// 1) SOMA
    @RequestMapping(value = "/soma/{n1}/{n2}", method = RequestMethod.GET)
    public double soma(@PathVariable(value = "n1") String n1, @PathVariable(value = "n2") String n2) throws Exception {
        if (!isNumeric(n1) || !isNumeric(n2)) {
            throw new Exception("Parâmetros inválidos para soma");
        }
        return convertToDouble(n1) + convertToDouble(n2);
    }

    // 2) SUBTRAÇÃO
    @RequestMapping(value = "/subtracao/{n1}/{n2}", method = RequestMethod.GET)
    public double subtracao(@PathVariable(value = "n1") String n1, @PathVariable(value = "n2") String n2) throws Exception {
        if (!isNumeric(n1) || !isNumeric(n2)) {
            throw new Exception("Parâmetros inválidos para subtração");
        }
        return convertToDouble(n1) - convertToDouble(n2);
    }

    // 3) MULTIPLICAÇÃO
    @RequestMapping(value = "/multiplicacao/{n1}/{n2}", method = RequestMethod.GET)
    public double multiplicacao(@PathVariable(value = "n1") String n1, @PathVariable(value = "n2") String n2) throws Exception {
        if (!isNumeric(n1) || !isNumeric(n2)) {
            throw new Exception("Parâmetros inválidos para multiplicação");
        }
        return convertToDouble(n1) * convertToDouble(n2);
    }

    // 4) DIVISÃO
    @RequestMapping(value = "/divisao/{n1}/{n2}", method = RequestMethod.GET)
    public double divisao(@PathVariable(value = "n1") String n1, @PathVariable(value = "n2") String n2) throws Exception {
        if (!isNumeric(n1) || !isNumeric(n2)) {
            throw new Exception("Parâmetros inválidos para divisão");
        }
        double divisor = convertToDouble(n2);
        if (divisor == 0) {
            throw new Exception("Divisão por zero não permitida");
        }
        return convertToDouble(n1) / divisor;
    }

    // 5) RAIZ QUADRADA
    @RequestMapping(value = "/raizQuadrada/{n1}", method = RequestMethod.GET)
    public double raizQuadrada(@PathVariable(value = "n1") String n1) throws Exception {
        if (!isNumeric(n1)) {
            throw new Exception("Parâmetro inválido para raiz quadrada");
        }
        double numero = convertToDouble(n1);
        if (numero < 0) {
            throw new Exception("Não é possível calcular raiz quadrada de número negativo");
        }
        return Math.sqrt(numero);
    }

    // 6) RAIZ CÚBICA
    @RequestMapping(value = "/raizCubica/{n1}", method = RequestMethod.GET)
    public double raizCubica(@PathVariable(value = "n1") String n1) throws Exception {
        if (!isNumeric(n1)) {
            throw new Exception("Parâmetro inválido para raiz cúbica");
        }
        double numero = convertToDouble(n1);
        return Math.cbrt(numero);
    }

    // 7) POTÊNCIA (base elevado ao expoente)
    @RequestMapping(value = "/potencia/{base}/{expoente}", method = RequestMethod.GET)
    public double potencia(@PathVariable(value = "base") String base, @PathVariable(value = "expoente") String expoente) throws Exception {
        if (!isNumeric(base) || !isNumeric(expoente)) {
            throw new Exception("Parâmetros inválidos para potência");
        }
        return Math.pow(convertToDouble(base), convertToDouble(expoente));
    }

    // 8) CONVERTER PARA BINÁRIO
    @RequestMapping(value = "/paraBinario/{numero}", method = RequestMethod.GET)
    public String paraBinario(@PathVariable(value = "numero") String numero) throws Exception {
        if (!isNumeric(numero)) {
            throw new Exception("Parâmetro inválido para conversão binária");
        }
        long numeroLong = (long) convertToDouble(numero);
        return Long.toBinaryString(numeroLong);
    }

    // 9) ELEVAR 10 A UMA POTÊNCIA
    @RequestMapping(value = "/elevar10/{expoente}", method = RequestMethod.GET)
    public double elevar10(@PathVariable(value = "expoente") String expoente) throws Exception {
        if (!isNumeric(expoente)) {
            throw new Exception("Parâmetro inválido para potência de 10");
        }
        return Math.pow(10, convertToDouble(expoente));
    }

    // 10) FATORIAL
    @RequestMapping(value = "/fatorial/{n1}", method = RequestMethod.GET)
    public long fatorial(@PathVariable(value = "n1") String n1) throws Exception {
        if (!isNumeric(n1)) {
            throw new Exception("Parâmetro inválido para fatorial");
        }
        int numero = (int) convertToDouble(n1);
        if (numero < 0) {
            throw new Exception("Não é possível calcular fatorial de número negativo");
        }
        long resultado = 1;
        for (int i = 2; i <= numero; i++) {
            resultado *= i;
        }
        return resultado;
    }

    // 11) VALOR DE PI
    @RequestMapping(value = "/pi", method = RequestMethod.GET)
    public double pi() {
        return Math.PI;
    }

    // Métodos auxiliares
    private double convertToDouble(String strNumber) throws Exception {
        if (strNumber == null) {
            throw new Exception("Valor nulo");
        }
        String number = strNumber.replaceAll(",", ".");
        if (isNumeric(number)) {
            return Double.parseDouble(number);
        } else {
            throw new Exception("Valor não é numérico");
        }
    }

    private boolean isNumeric(String strNumber) {
        if (strNumber == null) {
            return false;
        }
        String number = strNumber.replaceAll(",", ".");
        return number.matches("[-+]?[0-9]*\\.?[0-9]+");
    }
}
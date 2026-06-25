package org.fiap;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraTest {

    public Calculadora calculadora;
    private int valorA;
    private int valorB;

    @BeforeEach
    void setup(){
        calculadora = new Calculadora();
        valorA = 2;
        valorB = 1;
    }

    @Test
    void devePermitirSomar(){
        int resultado = calculadora.somar(valorA, valorB);
        assertEquals(3, resultado);
    }

    @Test
    void devePermitirSubtrair(){
        int resultado = calculadora.subtrair(valorA, valorB);
        assertEquals(1, resultado);
    }

    @Test
    void devePermitirDividir(){
        int resultado = calculadora.multiplicar(valorA, valorB);
        assertEquals(2, resultado);
    }

    @Test
    void devePermitirMultiplicar(){
        int resultado = calculadora.dividir(valorA, valorB);
        assertEquals(2, resultado);
    }

    @Test
    void deveGerarErroAoDividirPorZero(){
        valorB = 0;
        String msgErroEsperada = "Não é permitido dividir por zero";

        ArithmeticException exception = assertThrows(ArithmeticException.class, () -> calculadora.dividir(valorA, valorB));
        assertEquals(msgErroEsperada, exception.getMessage());
    }
}

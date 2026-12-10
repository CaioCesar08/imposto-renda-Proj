package model;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class pessoaModelTest {

    @Test
    public void calcImpostoRendaShouldReturnZeroForLowTaxableIncome() {
        pessoaModel pessoa = new pessoaModel(2.275, 4.5, 1, 30, 0, "123", "Ana");

        double imposto = pessoa.calcImpostoRenda();

        assertEquals(0.0, imposto, 0.0001);
    }

    @Test
    public void calcImpostoRendaShouldApplyTheCorrectTaxBracket() {
        pessoaModel pessoa = new pessoaModel(2.275, 5000, 1, 30, 100, "123", "Ana");

        double imposto = pessoa.calcImpostoRenda();

        assertEquals(478.3743750000001, imposto, 0.0001);
    }

    @Test
    public void calcRestituicaoShouldReturnAbsoluteValueWhenPreviousTaxIsHigher() {
        pessoaModel pessoa = new pessoaModel(2.275, 5000, 1, 30, 1000, "123", "Ana");

        double restituicao = pessoa.calcRestituicao();

        assertEquals(521.6256249999999, restituicao, 0.0001);
    }

    @Test
    public void calcIsencaoShouldReportExemptionForLowIncome() {
        pessoaModel pessoa = new pessoaModel(2.275, 2.0, 1, 30, 0, "123", "Ana");

        String resultado = pessoa.calcIsencao();

        assertEquals("Voce está isento de pagar o imposto de renda", resultado);
    }

    @Test
    public void calcIsencaoShouldReportNonExemptionForHigherIncome() {
        pessoaModel pessoa = new pessoaModel(2.275, 5000, 1, 30, 100, "123", "Ana");

        String resultado = pessoa.calcIsencao();

        assertEquals("Voce não está isento de pagar o imposto de renda", resultado);
    }
}

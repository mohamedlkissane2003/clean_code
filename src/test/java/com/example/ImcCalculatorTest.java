package com.example;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class ImcCalculatorTest{
    private final ImcCalculator imcCalculator = new ImcCalculator();

    // cas valides

    @Test 
    void shouldReturnInsuffisancePonderale(){
        String result = imcCalculator.computeCategory(50,1.75);
        assertThat(result).isEqualTo("Insuffisance pondérale");
    }

    @Test
    void shouldReturnNormal(){
        String result = imcCalculator.computeCategory(70, 1.75);
        assertThat(result).isEqualTo("Normal");
    }

    @Test 
    void shouldReturnSurpoids(){
        String result = imcCalculator.computeCategory(80, 1.70);
        assertThat(result).isEqualTo("Surpoids");
    }
    
    @Test
    void shouldReturnObesite(){
        String result = imcCalculator.computeCategory(110,1.70);
        assertThat(result).isEqualTo("Obésité");
    }

    // cas invalides

    @Test
    void shouldReturnErrorifPoidsIsNigative(){
        String result = imcCalculator.computeCategory(-10, 1.70);
        assertThat(result).isEqualTo("Erreur");
    }

    @Test
    void shouldReturnErrorifTaillIsZero(){
        String result = imcCalculator.computeCategory(75, 0);
        assertThat(result).isEqualTo("Erreur");
    }
}
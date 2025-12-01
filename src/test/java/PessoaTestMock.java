import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PessoaTestMock {

    @Test
    void femininoAbaixoDoPeso() {
        String resultado = CalculoImc.classificarIMC(18.0, true);
        assertEquals("Abaixo do peso!", resultado);
    }

    @Test
    void femininoPesoNormal() {
        String resultado = CalculoImc.classificarIMC(22.0, true);
        assertEquals("No peso normal!", resultado);
    }

    @Test
    void femininoMarginalmenteAcimaDoPeso() {
        String resultado = CalculoImc.classificarIMC(26.5, true);
        assertEquals("Marginalmente acima do peso!", resultado);
    }

    @Test
    void femininoAcimaDoPesoIdeal() {
        String resultado = CalculoImc.classificarIMC(30.0, true);
        assertEquals("Acima do peso ideal!", resultado);
    }

    @Test
    void femininoObeso() {
        String resultado = CalculoImc.classificarIMC(35.0, true);
        assertEquals("Obeso!", resultado);
    }


    @Test
    void masculinoAbaixoDoPeso() {
        String resultado = CalculoImc.classificarIMC(20.0, false);
        assertEquals("Abaixo do peso!", resultado);
    }

    @Test
    void masculinoPesoNormal() {
        String resultado = CalculoImc.classificarIMC(24.0, false);
        assertEquals("No peso normal!", resultado);
    }

    @Test
    void masculinoMarginalmenteAcimaDoPeso() {
        String resultado = CalculoImc.classificarIMC(27.0, false);
        assertEquals("Marginalmente acima do peso!", resultado);
    }

    @Test
    void masculinoAcimaDoPesoIdeal() {
        String resultado = CalculoImc.classificarIMC(30.0, false);
        assertEquals("Acima do peso ideal!", resultado);
    }

    @Test
    void masculinoObeso() {
        String resultado = CalculoImc.classificarIMC(35.0, false);
        assertEquals("Obeso!", resultado);
    }
}

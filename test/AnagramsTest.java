import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


import java.io.*;
class AnagramsTest {

    @Test
    void test() throws IOException{
        String[] m = Anagrams.anagrams(5).split(System.lineSeparator());
        String linea = m[169]; // Línea 169;
        assertEquals("6: [alaterno, altanero, latonera, loretana, talonear, talonera]", linea);
    }

    @Test
    void test2() throws IOException{
        String[] m = Anagrams.anagrams(8).split(System.lineSeparator());
        String linea = m[8]; // Línea 8
        assertEquals("9: [aporte, patero, perota, poetar, potear, potera, ropeta, topear, topera]", linea);
    }

    @Test
    void test3() throws IOException{
        String[] m = Anagrams.anagrams(5).split(System.lineSeparator());
        String linea = m[48]; // Línea 48
        assertEquals("7: [acorde, arcedo, codear, codera, decora, dorace, recado]", linea);
    }
}
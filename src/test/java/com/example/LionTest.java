package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static org.junit.Assert.*;

@RunWith(MockitoJUnitRunner.class)
public class LionTest {
    @Mock
    private Feline feline;


    @Test
    public void testGetSex() throws Exception {
        String validSex = "Самец";
        Lion lion = new Lion(validSex, feline);
        assertEquals(validSex, lion.getSex());
    }

    @Test
    public void testInvalidInputThrowsException() {
        Exception exception = assertThrows(Exception.class, () -> new Lion(null, feline));
        assertEquals("Используйте допустимые значения пола животного - самец или самка", exception.getMessage());
    }

    @Test
    public void testGetKittens() throws Exception {
        Mockito.when(feline.getKittens()).thenReturn(1);
        Lion lion = new Lion("Самец", feline);
        assertEquals(1, lion.getKittens());
    }

    @Test
    public void testHasMane() throws Exception {
        Lion lionMale = new Lion("Самец", feline);
        assertTrue(lionMale.hasMane());

        Lion lionFemale = new Lion("Самка", feline);
        assertFalse(lionFemale.hasMane());
    }

    @Test
    public void testGetFood() throws Exception {
        Mockito.when(feline.getFood("Хищник")).thenReturn(List.of("Животные", "Птицы", "Рыба"));
        Lion lion = new Lion("Самец", feline);
        assertEquals(List.of("Животные", "Птицы", "Рыба"), lion.getFood());
    }

    @Test
    public void testCreateLionWithValidSex() throws Exception {
        String validSex = "Самец";
        Lion lion = new Lion(validSex, feline);
        assertEquals(validSex, lion.getSex());
    }

    @Test
    public void testInvalidSexThrowsException() {
        String invalidSex  = "Неопределенный пол";
        Exception exception = assertThrows(Exception.class, () -> new Lion(invalidSex, feline));
        assertEquals("Используйте допустимые значения пола животного - самец или самка", exception.getMessage());
    }




}

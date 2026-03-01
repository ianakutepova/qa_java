package com.example;

import org.junit.Test;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class AnimalTest {
    public static final String UNKNOWN_ANIMAL_KIND = "Неизвестный вид животного";
    public static final String EXCEPTION_TEXT = "Неизвестный вид животного, используйте значение Травоядное или Хищник";

    @Test
    public void testGetFood() throws Exception {
        Animal animal = new Animal();
        List<String> food = animal.getFood("Травоядное");
        assertEquals(List.of("Трава", "Различные растения"), food);
    }

    @Test
    public void testGetFamily() {
        Animal animal = new Animal();
        String expectedFamily = "Существует несколько семейств: заячьи, беличьи, мышиные, кошачьи, псовые, медвежьи, куньи";
        assertEquals(expectedFamily, animal.getFamily());
    }

    @Test
    public void testFoodException() {
        Animal animal = new Animal();
        Exception exception = assertThrows(Exception.class, () -> animal.getFood(UNKNOWN_ANIMAL_KIND));
        assertEquals(EXCEPTION_TEXT, exception.getMessage());
    }

    @Test
    public void testExceptionWhenUnknownAnimalKind() {
        Exception exception = assertThrows(Exception.class, () -> new Animal().getFood("Неизвестный вид"));
        assertEquals("Неизвестный вид животного, используйте значение Травоядное или Хищник", exception.getMessage());
    }
}

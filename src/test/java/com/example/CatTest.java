package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import java.util.List;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import static org.junit.Assert.assertEquals;

@RunWith(MockitoJUnitRunner.class)
public class CatTest {
    @Mock
    private Feline feline;

    @Test
    public void testGetSound() {
        Cat cat = new Cat(new Feline());
        assertEquals("Мяу", cat.getSound());
    }

    @Test
    public void testGetFood() throws Exception {
        Mockito.when(feline.eatMeat()).thenReturn(List.of("Мясо"));
        Cat cat = new Cat(feline);
        List<String> food = cat.getFood();
        assertEquals(List.of("Мясо"), food);
        Mockito.verify(feline).eatMeat();
    }
}

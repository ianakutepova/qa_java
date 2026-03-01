package com.example;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

@RunWith(MockitoJUnitRunner.class)
public class AlexTest {
    @Mock
    private Feline feline;
    private Alex alex;
    private final List<String> expectedFriends = List.of(
            "Зебра Марти",
            "Бегемотиха Глория",
            "Жираф Мелман"
    );

    @Before
    public void setUp() throws Exception {
        alex = new Alex(feline);
    }

    @Test
    public void testGetKittens() throws Exception {
        assertEquals("Алекс самец, у него нет львят", 0, alex.getKittens());
    }

    @Test
    public void testGetFriends() throws Exception {
        assertEquals(expectedFriends, alex.getFriends());
    }

    @Test
    public void testGetPlaceOfLiving() {
        String placeOfLiving = alex.getPlaceOfLiving();
        assertEquals("Нью-Йоркский зоопарк", placeOfLiving);
    }

    @Test
    public void testHasMane() {
        assertTrue(alex.hasMane());
    }
}

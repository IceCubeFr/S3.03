package fr.univlille.iut.s302.I2.labyrinthstory;

import fr.univlille.iut.s302.I2.labyrinthstory.modele.labyrintheGeneration.UnePile;
import org.junit.jupiter.api.*;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class UnePileTest {

    @Test
    void testInitialState() {
        UnePile<Integer> pile = new UnePile<>(5);
        assertTrue(pile.isEmpty());
        assertFalse(pile.isFull());
        assertEquals(-1, pile.getSommet());
        assertEquals(5, pile.getMAX());
    }

    @Test
    void testPush() {
        UnePile<String> pile = new UnePile<>(3);
        pile.push("A");
        pile.push("B");

        assertFalse(pile.isEmpty());
        assertFalse(pile.isFull());
        assertEquals("B", pile.peek());
        assertEquals(1, pile.getSommet());
    }

    @Test
    void testPushUntilFull() {
        UnePile<Integer> pile = new UnePile<>(2);
        pile.push(10);
        pile.push(20);

        assertTrue(pile.isFull());
        assertEquals(20, pile.peek());
    }

    @Test
    void testPushOnFullThrows() {
        UnePile<Integer> pile = new UnePile<>(1);
        pile.push(5);

        assertThrows(IllegalStateException.class, () -> pile.push(10));
    }

    @Test
    void testRemove() {
        UnePile<Integer> pile = new UnePile<>(3);
        pile.push(1);
        pile.push(2);
        pile.push(3);

        assertEquals(3, pile.remove());
        assertEquals(2, pile.remove());
        assertEquals(1, pile.remove());
        assertTrue(pile.isEmpty());
    }

    @Test
    void testRemoveOnEmptyThrows() {
        UnePile<Integer> pile = new UnePile<>(3);

        assertTrue(pile.isEmpty());
        assertThrows(NoSuchElementException.class, pile::remove);
    }

    @Test
    void testPeek() {
        UnePile<String> pile = new UnePile<>(3);
        pile.push("A");
        pile.push("B");

        assertEquals("B", pile.peek());
        assertFalse(pile.isEmpty());
        assertEquals(1, pile.getSommet());
    }

    @Test
    void testPeekOnEmptyThrows() {
        UnePile<String> pile = new UnePile<>(3);

        assertThrows(NoSuchElementException.class, pile::peek);
    }
}

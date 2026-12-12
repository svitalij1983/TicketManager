package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.*;

class AviaSoulsTest {

    @Test
    public void testSortFewTickets(){
        AviaSouls aviaSouls = new AviaSouls();

        Ticket ticket1 = new Ticket("Москва", "Санкт-Петербург", 200, 10, 12);
        Ticket ticket2 = new Ticket("Москва", "Санкт-Петербург", 100, 11, 14);
        Ticket ticket3 = new Ticket("Москва", "Уфа", 250, 10, 16);
        Ticket ticket4 = new Ticket("Москва", "Санкт-Петербург", 400, 7, 7);
        Ticket ticket5 = new Ticket("Уфа", "Санкт-Петербург", 800, 4, 9);
        Ticket ticket6 = new Ticket("Москва", "Санкт-Петербург", 200, 6, 10);
        Ticket ticket7 = new Ticket("NEW", "LA", 300, 15, 18);
        Ticket ticket8 = new Ticket("Москва", "Санкт-Петербург", 500, 7, 8);

        aviaSouls.add(ticket1);
        aviaSouls.add(ticket2);
        aviaSouls.add(ticket3);
        aviaSouls.add(ticket4);
        aviaSouls.add(ticket5);
        aviaSouls.add(ticket6);
        aviaSouls.add(ticket7);
        aviaSouls.add(ticket8);

        Ticket[] actual = aviaSouls.search("Москва", "Санкт-Петербург");
        Ticket[] expected = {ticket2, ticket1, ticket6, ticket4, ticket8};

        Assertions.assertArrayEquals(actual, expected);
    }

    @Test
    public void testSortZeroTickets() {
        AviaSouls aviaSouls = new AviaSouls();

        Ticket ticket1 = new Ticket("Москва", "Санкт-Петербург", 200, 10, 12);
        Ticket ticket2 = new Ticket("Москва", "Санкт-Петербург", 100, 11, 14);
        Ticket ticket3 = new Ticket("Москва", "Уфа", 250, 10, 16);
        Ticket ticket4 = new Ticket("Москва", "Санкт-Петербург", 400, 7, 7);
        Ticket ticket5 = new Ticket("Уфа", "Санкт-Петербург", 800, 4, 9);
        Ticket ticket6 = new Ticket("Москва", "Санкт-Петербург", 200, 6, 10);
        Ticket ticket7 = new Ticket("NEW", "LA", 300, 15, 18);
        Ticket ticket8 = new Ticket("Москва", "Санкт-Петербург", 500, 7, 8);

        aviaSouls.add(ticket1);
        aviaSouls.add(ticket2);
        aviaSouls.add(ticket3);
        aviaSouls.add(ticket4);
        aviaSouls.add(ticket5);
        aviaSouls.add(ticket6);
        aviaSouls.add(ticket7);
        aviaSouls.add(ticket8);

        Ticket[] actual = aviaSouls.search("Москва", "LA");
        Ticket[] expected = {};

        Assertions.assertArrayEquals(actual, expected);
    }

    @Test
    public void testSortOneTickets() {
        AviaSouls aviaSouls = new AviaSouls();

        Ticket ticket1 = new Ticket("Москва", "Санкт-Петербург", 200, 10, 12);
        Ticket ticket2 = new Ticket("Москва", "Санкт-Петербург", 100, 11, 14);
        Ticket ticket3 = new Ticket("Москва", "Уфа", 250, 10, 16);
        Ticket ticket4 = new Ticket("Москва", "Санкт-Петербург", 400, 7, 7);
        Ticket ticket5 = new Ticket("Уфа", "Санкт-Петербург", 800, 4, 9);
        Ticket ticket6 = new Ticket("Москва", "Санкт-Петербург", 200, 6, 10);
        Ticket ticket7 = new Ticket("NEW", "LA", 300, 15, 18);
        Ticket ticket8 = new Ticket("Москва", "Санкт-Петербург", 500, 7, 8);

        aviaSouls.add(ticket1);
        aviaSouls.add(ticket2);
        aviaSouls.add(ticket3);
        aviaSouls.add(ticket4);
        aviaSouls.add(ticket5);
        aviaSouls.add(ticket6);
        aviaSouls.add(ticket7);
        aviaSouls.add(ticket8);

        Ticket[] actual = aviaSouls.search("NEW", "LA");
        Ticket[] expected = {ticket7};

        Assertions.assertArrayEquals(actual, expected);
    }

    @Test
    public void testSortFewTicketsWithComparator(){
        AviaSouls aviaSouls = new AviaSouls();

        Ticket ticket1 = new Ticket("Москва", "Санкт-Петербург", 200, 10, 12);
        Ticket ticket2 = new Ticket("Москва", "Санкт-Петербург", 100, 11, 14);
        Ticket ticket3 = new Ticket("Москва", "Уфа", 200, 10, 16);
        Ticket ticket4 = new Ticket("Москва", "Санкт-Петербург", 400, 7, 7);
        Ticket ticket5 = new Ticket("Уфа", "Санкт-Петербург", 800, 4, 9);
        Ticket ticket6 = new Ticket("Москва", "Санкт-Петербург", 200, 6, 10);
        Ticket ticket7 = new Ticket("NEW", "LA", 300, 15, 18);
        Ticket ticket8 = new Ticket("Москва", "Санкт-Петербург", 500, 7, 8);

        aviaSouls.add(ticket1);
        aviaSouls.add(ticket2);
        aviaSouls.add(ticket3);
        aviaSouls.add(ticket4);
        aviaSouls.add(ticket5);
        aviaSouls.add(ticket6);
        aviaSouls.add(ticket7);
        aviaSouls.add(ticket8);

        Comparator<Ticket> comparator = new TicketTimeComparator();

        Ticket[] actual = aviaSouls.searchAndSortBy("Москва", "Санкт-Петербург", comparator);
        Ticket[] expected = {ticket4, ticket8, ticket1, ticket2, ticket6};

        Assertions.assertArrayEquals(actual, expected);
    }

    @Test
    public void testSortZeroTicketsWithComparator() {
        AviaSouls aviaSouls = new AviaSouls();

        Ticket ticket1 = new Ticket("Москва", "Санкт-Петербург", 200, 10, 12);
        Ticket ticket2 = new Ticket("Москва", "Санкт-Петербург", 100, 11, 14);
        Ticket ticket3 = new Ticket("Москва", "Уфа", 250, 10, 16);
        Ticket ticket4 = new Ticket("Москва", "Санкт-Петербург", 400, 7, 7);
        Ticket ticket5 = new Ticket("Уфа", "Санкт-Петербург", 800, 4, 9);
        Ticket ticket6 = new Ticket("Москва", "Санкт-Петербург", 200, 6, 10);
        Ticket ticket7 = new Ticket("NEW", "LA", 300, 15, 18);
        Ticket ticket8 = new Ticket("Москва", "Санкт-Петербург", 500, 7, 8);

        aviaSouls.add(ticket1);
        aviaSouls.add(ticket2);
        aviaSouls.add(ticket3);
        aviaSouls.add(ticket4);
        aviaSouls.add(ticket5);
        aviaSouls.add(ticket6);
        aviaSouls.add(ticket7);
        aviaSouls.add(ticket8);

        Comparator<Ticket> comparator = new TicketTimeComparator();

        Ticket[] actual = aviaSouls.searchAndSortBy("Москва", "LA", comparator);
        Ticket[] expected = {};

        Assertions.assertArrayEquals(actual, expected);
    }

    @Test
    public void testSortOneTicketsWithComparator() {
        AviaSouls aviaSouls = new AviaSouls();

        Ticket ticket1 = new Ticket("Москва", "Санкт-Петербург", 200, 10, 12);
        Ticket ticket2 = new Ticket("Москва", "Санкт-Петербург", 100, 11, 14);
        Ticket ticket3 = new Ticket("Москва", "Уфа", 250, 10, 16);
        Ticket ticket4 = new Ticket("Москва", "Санкт-Петербург", 400, 7, 7);
        Ticket ticket5 = new Ticket("Уфа", "Санкт-Петербург", 800, 4, 9);
        Ticket ticket6 = new Ticket("Москва", "Санкт-Петербург", 200, 6, 10);
        Ticket ticket7 = new Ticket("NEW", "LA", 300, 15, 18);
        Ticket ticket8 = new Ticket("Москва", "Санкт-Петербург", 500, 7, 8);

        aviaSouls.add(ticket1);
        aviaSouls.add(ticket2);
        aviaSouls.add(ticket3);
        aviaSouls.add(ticket4);
        aviaSouls.add(ticket5);
        aviaSouls.add(ticket6);
        aviaSouls.add(ticket7);
        aviaSouls.add(ticket8);

        Comparator<Ticket> comparator = new TicketTimeComparator();

        Ticket[] actual = aviaSouls.searchAndSortBy("NEW", "LA", comparator);
        Ticket[] expected = {ticket7};

        Assertions.assertArrayEquals(actual, expected);
    }
}
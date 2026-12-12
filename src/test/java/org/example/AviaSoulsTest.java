package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.*;

class AviaSoulsTest {

    AviaSouls aviaSouls = new AviaSouls();
    TicketTimeComparator ticketComparator = new TicketTimeComparator();

    Ticket ticket1 = new Ticket("Москва", "Санкт-Петербург", 200, 10, 12);
    Ticket ticket2 = new Ticket("Москва", "Санкт-Петербург", 100, 11, 14);
    Ticket ticket3 = new Ticket("Москва", "Уфа", 250, 10, 16);
    Ticket ticket4 = new Ticket("Москва", "Санкт-Петербург", 400, 7, 7);
    Ticket ticket5 = new Ticket("Уфа", "Санкт-Петербург", 800, 4, 9);
    Ticket ticket6 = new Ticket("Москва", "Санкт-Петербург", 200, 6, 10);
    Ticket ticket7 = new Ticket("NEW", "LA", 300, 15, 18);
    Ticket ticket8 = new Ticket("Москва", "Санкт-Петербург", 500, 7, 8);
    Ticket ticket9 = new Ticket("Самара", "Санкт-Петербург", 300, 7, 9);




    @BeforeEach
    public void setup() {
        aviaSouls.add(ticket1);
        aviaSouls.add(ticket2);
        aviaSouls.add(ticket3);
        aviaSouls.add(ticket4);
        aviaSouls.add(ticket5);
        aviaSouls.add(ticket6);
        aviaSouls.add(ticket7);
        aviaSouls.add(ticket8);
        aviaSouls.add(ticket9);
    }

    @Test
    public void testSortFewTickets() {

        Ticket[] actual = aviaSouls.search("Москва", "Санкт-Петербург");
        Ticket[] expected = {ticket2, ticket1, ticket6, ticket4, ticket8};

        Assertions.assertArrayEquals(actual, expected);
    }

    @Test
    public void testSortZeroTickets() {

        Ticket[] actual = aviaSouls.search("Москва", "LA");
        Ticket[] expected = {};

        Assertions.assertArrayEquals(actual, expected);
    }

    @Test
    public void testSortOneTickets() {

        Ticket[] actual = aviaSouls.search("NEW", "LA");
        Ticket[] expected = {ticket7};

        Assertions.assertArrayEquals(actual, expected);
    }

    @Test
    public void testSortFewTicketsWithComparator() {

        Comparator<Ticket> comparator = new TicketTimeComparator();

        Ticket[] actual = aviaSouls.searchAndSortBy("Москва", "Санкт-Петербург", comparator);
        Ticket[] expected = {ticket4, ticket8, ticket1, ticket2, ticket6};

        Assertions.assertArrayEquals(actual, expected);
    }

    @Test
    public void testSortZeroTicketsWithComparator() {

        Comparator<Ticket> comparator = new TicketTimeComparator();

        Ticket[] actual = aviaSouls.searchAndSortBy("Москва", "LA", comparator);
        Ticket[] expected = {};

        Assertions.assertArrayEquals(actual, expected);
    }

    @Test
    public void testSortOneTicketsWithComparator() {

        Comparator<Ticket> comparator = new TicketTimeComparator();

        Ticket[] actual = aviaSouls.searchAndSortBy("NEW", "LA", comparator);
        Ticket[] expected = {ticket7};

        Assertions.assertArrayEquals(actual, expected);
    }

    @Test
    public void shouldFindAllTickets() {

        Ticket[] expected = {ticket1, ticket2, ticket3, ticket4, ticket5, ticket6, ticket7, ticket8, ticket9};
        Ticket[] actual = aviaSouls.findAll();
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldCompareWithMin() {

        int expected = -1;
        int actual = ticket4.compareTo(ticket5);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldCompareTwoIdentical() {

        int expected = 0;
        int actual = ticket6.compareTo(ticket1);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldCompareWithMax() {
        int expected = 1;
        int actual = ticket3.compareTo(ticket1);
        Assertions.assertEquals(expected, actual);
    }
    @Test
    public void shouldComparatorWithMin() {
        int expected = -1;
        int actual = ticketComparator.compare(ticket4, ticket1);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldTheComparatorTwoIdentical() {
        int expected = 0;
        int actual = ticketComparator.compare(ticket9, ticket1);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldComparatorWithMax() {
        int expected = 1;
        int actual = ticketComparator.compare(ticket6, ticket1);
        Assertions.assertEquals(expected, actual);
    }

}
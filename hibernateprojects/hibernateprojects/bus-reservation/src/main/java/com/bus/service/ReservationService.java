package com.bus.service;

import com.bus.dao.BusDAO;
import com.bus.dao.TicketDAO;
import com.bus.model.Bus;
import com.bus.model.Ticket;

import java.util.List;

public class ReservationService {

    private final BusDAO busDAO = new BusDAO();
    private final TicketDAO ticketDAO = new TicketDAO();

    public void addBus(String name, int totalSeats) {
        Bus bus = new Bus();
        bus.setBusName(name);
        bus.setTotalSeats(totalSeats);
        busDAO.addBus(bus);
        System.out.println("Bus added successfully.");
    }

    public void listBuses() {
        List<Bus> buses = busDAO.getAllBuses();
        if (buses.isEmpty()) {
            System.out.println("No buses available.");
            return;
        }
        System.out.println("Available Buses:");
        for (Bus bus : buses) {
            System.out.println(bus.getId() + ". " + bus.getBusName() + " | Seats: " + bus.getTotalSeats());
        }
    }

    public void bookTicket(int busId, String passengerName) {
        Bus bus = busDAO.getBusById(busId);
        if (bus == null) {
            System.out.println("Bus not found!");
            return;
        }

        List<Ticket> tickets = ticketDAO.getTicketsByBusId(busId);
        if (tickets.size() >= bus.getTotalSeats()) {
            System.out.println("No seats available!");
            return;
        }

        Ticket ticket = new Ticket();
        ticket.setBus(bus);
        ticket.setPassengerName(passengerName);
        ticket.setSeatNumber(tickets.size() + 1);
        ticketDAO.bookTicket(ticket);

        System.out.println("Ticket booked successfully. Seat No: " + ticket.getSeatNumber());
    }

    public void viewTickets(int busId) {
        List<Ticket> tickets = ticketDAO.getTicketsByBusId(busId);
        if (tickets.isEmpty()) {
            System.out.println("No tickets booked for this bus.");
            return;
        }

        System.out.println("Tickets for Bus ID " + busId + ":");
        for (Ticket t : tickets) {
            System.out.println("Seat " + t.getSeatNumber() + " - " + t.getPassengerName());
        }
    }
}

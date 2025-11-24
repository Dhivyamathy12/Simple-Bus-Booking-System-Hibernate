package com.bus.dao;

import com.bus.model.Ticket;
import com.bus.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class TicketDAO {

    public void bookTicket(Ticket ticket) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(ticket);
            tx.commit();
        }
    }

    public List<Ticket> getTicketsByBusId(int busId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Ticket t WHERE t.bus.id = :busId", Ticket.class)
                    .setParameter("busId", busId)
                    .list();
        }
    }
}

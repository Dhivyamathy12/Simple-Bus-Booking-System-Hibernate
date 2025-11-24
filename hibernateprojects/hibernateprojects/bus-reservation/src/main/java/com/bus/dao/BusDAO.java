package com.bus.dao;

import com.bus.model.Bus;
import com.bus.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class BusDAO {

    public void addBus(Bus bus) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(bus);
            tx.commit();
        }
    }

    public List<Bus> getAllBuses() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Bus", Bus.class).list();
        }
    }

    public Bus getBusById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Bus.class, id);
        }
    }
}

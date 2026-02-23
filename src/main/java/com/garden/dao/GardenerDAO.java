package com.garden.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.garden.bean.Gardener;
import com.garden.util.HibernateUtil;

public class GardenerDAO {

    public Gardener findGardener(String id) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Gardener gardener = session.get(Gardener.class, id);
        session.close();

        return gardener;
    }

    
    public boolean insertGardener(Gardener g) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();
            session.save(g);
            tx.commit();
            return true;

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

   
    public boolean deleteGardener(String id) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            Gardener gardener = session.get(Gardener.class, id);
            if (gardener != null) {
                session.delete(gardener);
                tx.commit();
                return true;
            }

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }

        return false;
    }
}
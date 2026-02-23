package com.garden.dao;

import java.time.LocalDate;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.garden.bean.PlotTaskRow;
import com.garden.util.HibernateUtil;

public class PlotTaskDAO {

    
    public boolean insertPlotTask(PlotTaskRow task) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();
            session.persist(task);
            tx.commit();
            return true;

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    
    public PlotTaskRow findById(int rowId) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(PlotTaskRow.class, rowId);
        }
    }

    
    public boolean deleteById(int rowId) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            PlotTaskRow task = session.get(PlotTaskRow.class, rowId);

            if (task != null) {
                session.remove(task);
                tx.commit();
                return true;
            }

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }

        return false;
    }

   
    public boolean hasOverlappingAllocation(
            String plotNo,
            LocalDate start,
            LocalDate end) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            String sql = """
                SELECT 1
                FROM PLOT_TASK_TBL
                WHERE PLOT_NO = :plotNo
                AND SERVICE_TYPE = 'PLOT_ALLOCATION'
                AND NOT (
                    ALLOCATION_END_DATE < :start
                    OR ALLOCATION_START_DATE > :end
                )
            """;

            List<?> result = session.createNativeQuery(sql)
                    .setParameter("plotNo", plotNo)
                    .setParameter("start", start)
                    .setParameter("end", end)
                    .getResultList();

            return !result.isEmpty();
        }
    }

  
    public boolean hasActiveAllocations(
            String gardenerId,
            LocalDate refDate) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            String sql = """
                SELECT 1
                FROM PLOT_TASK_TBL
                WHERE GARDENER_ID = :gid
                AND SERVICE_TYPE = 'PLOT_ALLOCATION'
                AND ALLOCATION_END_DATE >= :refDate
            """;

            List<?> result = session.createNativeQuery(sql)
                    .setParameter("gid", gardenerId)
                    .setParameter("refDate", refDate)
                    .getResultList();

            return !result.isEmpty();
        }
    }

    
    public boolean hasPendingTasks(String gardenerId) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            String sql = """
                SELECT 1
                FROM PLOT_TASK_TBL
                WHERE GARDENER_ID = :gid
                AND SERVICE_TYPE = 'MAINTENANCE_TASK'
                AND TASK_STATUS = 'PENDING'
            """;

            List<?> result = session.createNativeQuery(sql)
                    .setParameter("gid", gardenerId)
                    .getResultList();

            return !result.isEmpty();
        }
    }
}
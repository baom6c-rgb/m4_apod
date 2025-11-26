package com.codegym.apod.service;

import com.codegym.apod.model.Comment;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class HibernateCommentService implements ICommentService {

    private static SessionFactory sessionFactory;
    private static EntityManager entityManager;

    static {
        try {
            sessionFactory = new Configuration()
                    .configure("hibernate.conf.xml")
                    .buildSessionFactory();
            entityManager = sessionFactory.createEntityManager();
        } catch (Throwable ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void save(Comment comment) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            if (comment.getDate() == null) comment.setDate(LocalDate.now());
            session.saveOrUpdate(comment);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    @Override
    public List<Comment> findToday() {
        try (Session session = sessionFactory.openSession()) {

            String q = "FROM Comment c WHERE c.date = :today ORDER BY c.id DESC";
            return session.createQuery(q, Comment.class)
                    .setParameter("today", LocalDate.now())
                    .list();
        }
    }

    @Override
    public void like(int id) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            Comment c = session.get(Comment.class, id);
            if (c != null) {
                c.setLikes(c.getLikes() + 1);
                session.update(c);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}

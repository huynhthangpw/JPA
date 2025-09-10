package io.store.dao.impl;

import io.store.config.JPAConfig;
import io.store.dao.UserDAO;
import io.store.model.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.transaction.Transactional;

@Transactional
public class UserDAOImpl implements UserDAO {

	@Override
    public User login(String username, String password) {
        EntityManager em = JPAConfig.getEntityManager(); // ✅ lấy từ JPAConfig
        try {
            return em.createQuery(
                "SELECT u FROM User u WHERE u.username = :username AND u.password = :password", User.class)
                .setParameter("username", username)
                .setParameter("password", password)
                .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close(); // ✅ đóng lại để tránh leak connection
        }
    }
}

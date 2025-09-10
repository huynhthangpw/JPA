package io.store.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAConfig {

//	public static void main(String[] args) {
//		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa-example");
//		EntityManager em = emf.createEntityManager();
//
//		em.getTransaction().begin();
//
//		User user = new User();
//		user.setUsername("user2");
//		user.setPassword("123456");
//		user.setRoleId(1);
//
//		em.persist(user);
//
//		em.getTransaction().commit();
//
//		em.close();
//		emf.close();
//	}
	private static EntityManagerFactory emf;

	// Khởi tạo EntityManagerFactory từ persistence.xml
	static {
		try {
			emf = Persistence.createEntityManagerFactory("jpa-example");
		} catch (Exception e) {
			e.printStackTrace();
			throw new ExceptionInInitializerError("EntityManagerFactory init failed: " + e);
		}
	}

	// Lấy EntityManager
	public static EntityManager getEntityManager() {
		return emf.createEntityManager();
	}

	// Đóng factory khi tắt ứng dụng
	public static void close() {
		if (emf != null && emf.isOpen()) {
			emf.close();
		}
	}
}

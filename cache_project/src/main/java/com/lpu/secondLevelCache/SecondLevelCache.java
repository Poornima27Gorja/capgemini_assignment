package com.lpu.secondLevelCache;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class SecondLevelCache {
	public static void main(String[] args) {

	    EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");

	    // First EntityManager
	    EntityManager em1 = emf.createEntityManager();
	    em1.getTransaction().begin();

	    Student s1 = em1.find(a.class, 10); // DB HIT

	    em1.getTransaction().commit();
	    em1.close();

	    System.out.println("------------");

	    // Second EntityManager
	    EntityManager em2 = emf.createEntityManager();
	    em2.getTransaction().begin();

	    Student s2 = em2.find(Student.class, 10); // Should come from CACHE

	    em2.getTransaction().commit();
	    em2.close();
	}

}
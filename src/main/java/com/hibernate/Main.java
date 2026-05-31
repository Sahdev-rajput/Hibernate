package com.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration; 

public class Main {
    public static void main(String[] args) {

        // Student s1 = new Student();
        // s1.setRollNo(5);
        // s1.setName("Umesh");
        // s1.setAge(28);

        // Session session = new Configuration().configure()
        // .addAnnotatedClass(Student.class)
        // .buildSessionFactory().openSession();
        // Transaction transaction = (Transaction) session.beginTransaction();
        // session.persist(s1);

        // transaction.commit();
        // session.close();
        // System.out.println(s1);

        // Student s2 = null;

        SessionFactory factory = new Configuration().configure()
                .addAnnotatedClass(Alien.class)
                .addAnnotatedClass(Laptop.class)
                .buildSessionFactory();

        
        // Laptop lap = new Laptop();
        // lap.setBrand("Asus");
        // lap.setModel("Caompos");
        // lap.setRam(16);
        // lap.setLid(4);

        // Laptop lap2 = new Laptop();
        // lap2.setBrand("Lenovo");
        // lap2.setModel("Ideapad");
        // lap2.setRam(32);
        // lap2.setLid(2);

        // Laptop lap3 = new Laptop();
        // lap3.setBrand("MacBook");
        // lap3.setModel("Air");
        // lap3.setRam(32);
        // lap3.setLid(3);


        // Alien a1 = new Alien();
        // a1.setAid(1);
        // a1.setAname("Rahul");
        // a1.setTech("Java");

        // Alien a2 = new Alien();
        // a2.setAid(2);
        // a2.setAname("HArsh");
        // a2.setTech("c++");

        // Alien a3 = new Alien();
        // a3.setAid(3);
        // a3.setAname("Sahdev");
        // a3.setTech("C#");

        // a1.setLaptop(Arrays.asList(lap,lap2));
        // a2.setLaptop(Arrays.asList(lap3));
        // a3.setLaptop(Arrays.asList(lap));

        // lap.setAlien(Arrays.asList(a1,a3));
        // lap2.setAlien(Arrays.asList(a1,a2));
        // lap3.setAlien(Arrays.asList(a2));
        
        Session session = factory.openSession();
        // Transaction transaction = (Transaction) session.beginTransaction();

        // s2 = session.get(Student.class, 1);
        // System.out.println(s2);
        // Student s3 = session.get(Student.class,5);
        // session.remove(s3);
        // session.persist(lap);
        // session.persist(lap2);
        // session.persist(lap3);
        // session.persist(a1);
        // session.persist(a2);
        // session.persist(a3);

        // transaction.commit();

        // select * from student where ram = 32 --> sql
        // from student where ram = 32 -> hql

        // String brand = "Lenovo";
        // Use SelectionQuery with the explicit class type parameter
        // org.hibernate.query.SelectionQuery<Object[]> query = session.createQuery("select model, brand from Laptop where brand = ?1", Object[].class);
        // query.setParameter(1,brand);
        // List<Object[]> laptops = query.getResultList(); 

        // for(Object[] data: laptops){
        //     System.out.println(data[0] + " " + data[1]);
        // }

        // Laptop l1 = session.get(Laptop.class, 3);
        // System.out.println(laptops);

        // Laptop l1 = session.byId(Laptop.class).getReference(3);
        // System.out.println(l1);

        Laptop l1 = session.get(Laptop.class,3);
        System.out.println(l1);
        session.close();

        Session s2 = factory.openSession();
        Laptop l2 = s2.get(Laptop.class,3);
        System.out.println(l2);
        s2.close();

        // Session session2 = factory.openSession();
        // Alien a5 = session2.get(Alien.class,1);
        // System.out.println(a5);
        // session2.close();
        factory.close();
        // System.out.println(a5);
    }
}
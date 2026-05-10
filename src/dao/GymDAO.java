package dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;
import models.Gym;
import models.Member;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GymDAO {
    private EntityManagerFactory emf;

    public GymDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public void insertGym(Gym gym) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(gym);
        em.getTransaction().commit();
        em.close();
    }

    public void updateGym(int id, Gym gym)  {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Gym gym1 = em.find(Gym.class, id);
        if  (gym1 != null) {
            gym1.setName(gym.getName());
            gym1.setCity(gym.getCity());
            gym1.setMonthlyFee(gym.getMonthlyFee());
            gym1.setMembers(gym.getMembers());
        }
        em.getTransaction().commit();
        em.close();
    }

    public void deleteGym(int id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Gym gym = em.find(Gym.class, id);
        if (gym != null) {
            for (Member m : gym.getMembers()) {
                m.getGyms().remove(gym);
            }
            gym.getMembers().clear();
            em.remove(gym);
        }
        em.getTransaction().commit();
        em.close();
    }

    public List<Member> getMembersByGym(int gymId) {
        EntityManager em = emf.createEntityManager();
        Gym gym = em.find(Gym.class, gymId);
        List<Member> members = new ArrayList<>();
        if (gym != null) {
            members.addAll(gym.getMembers());
        }
        em.close();
        return members;
    }

    public Map<String, Long> getMembersCount() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Object[]> query = em.createQuery("SELECT g.name, COUNT(m) FROM Gym g LEFT JOIN g.members m GROUP BY g.name", Object[].class);
        List<Object[]> results = query.getResultList();
        Map<String, Long> map = new HashMap<>();
        for (Object[] row : results) {
            String gymName = (String) row[0];
            Long count = (Long) row[1];
            map.put(gymName, count);
        }
        em.close();
        return map;
    }

    public List<Gym> getGymsWithLessTenMembers() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Gym> query = em.createQuery("SELECT g FROM Gym g WHERE SIZE(g.members) < 10", Gym.class);
        List<Gym> results = query.getResultList();
        em.close();
        return results;
    }

    public List<Gym> getTop5HighestFeeGyms() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Gym> query = em.createQuery("SELECT g FROM Gym g ORDER BY g.monthlyFee DESC", Gym.class);
        query.setMaxResults(5);
        List<Gym> results = query.getResultList();
        em.close();
        return results;
    }

    public Gym getCheapestGymByCity(String city) {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Gym> query = em.createQuery("SELECT g FROM Gym g WHERE g.city = :city ORDER BY g.monthlyFee ASC", Gym.class);
        query.setParameter("city", city);
        query.setMaxResults(1);

        List<Gym> results = query.getResultList();
        em.close();

        return results.isEmpty() ? null : results.get(0);
    }


}

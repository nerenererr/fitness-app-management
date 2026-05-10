package dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;
import models.Gym;
import models.Member;

import java.util.List;

public class MemberDAO {
    private EntityManagerFactory emf;

    public MemberDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public void insertMember(Member member) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(member);
        em.getTransaction().commit();
        em.close();
    }

    public void updateMember(int id, Member member)  {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Member member1 = em.find(Member.class, id);
        if (member1 != null) {
            member1.setFullName(member.getFullName());
            member1.setAge(member.getAge());
            member1.setVip(member.isVip());
            member1.setGyms(member.getGyms());
        }
        em.getTransaction().commit();
        em.close();
    }

    public void deleteMember(int id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Member member = em.find(Member.class, id);
        if (member != null) {
            for (Gym g : member.getGyms()) {
                g.getMembers().remove(member);
            }
            member.getGyms().clear();
            em.remove(member);
        }
        em.getTransaction().commit();
        em.close();
    }

    public void assignMember(int memberId, int gymId) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Member m = em.find(Member.class, memberId);
        Gym g = em.find(Gym.class, gymId);
        if (m != null && g != null) {
            m.getGyms().add(g);
            g.getMembers().add(m);
        }
        em.getTransaction().commit();
        em.close();
    }

    public void removeMemberFromGym(int gymId, int memberId) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        Gym gym = em.find(Gym.class, gymId);
        Member member = em.find(Member.class, memberId);

        if (gym != null && member != null) {
            gym.getMembers().remove(member);
            member.getGyms().remove(gym);
        }
        em.getTransaction().commit();
        em.close();
    }

    public List<Gym> getGymsByMemberId(int memberId) {
        EntityManager em = emf.createEntityManager();

        TypedQuery<Gym> query = em.createQuery("SELECT g FROM Gym g JOIN g.members m WHERE m.id = :memberId", Gym.class);
        query.setParameter("memberId", memberId);

        List<Gym> results = query.getResultList();
        em.close();
        return results;
    }

    public Double getAverageMemberAge() {
        EntityManager em = emf.createEntityManager();

        TypedQuery<Double> query = em.createQuery("SELECT AVG(m.age) FROM Member m", Double.class);

        Double average = query.getSingleResult();
        em.close();
        return average != null ? average : 0.0;
    }

    public List<Member> getMembersWithoutGym() {
        EntityManager em = emf.createEntityManager();

        String jpql = "SELECT m FROM Member m WHERE m.gyms IS EMPTY";
        TypedQuery<Member> query = em.createQuery(jpql, Member.class);

        List<Member> results = query.getResultList();
        em.close();
        return results;
    }



}

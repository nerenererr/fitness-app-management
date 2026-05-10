package dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import models.Gym;
import models.Member;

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





}

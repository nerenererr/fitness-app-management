import dao.GymDAO;
import dao.MemberDAO;
import models.Gym;
import models.Member;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("fitnessApp.odb");

        GymDAO gymDAO = new GymDAO(emf);
        MemberDAO memberDAO = new MemberDAO(emf);

        Gym gym = new Gym("Dusty Dune", "Cartagena", 22.00);
        //gymDAO.insertGym(gym);
        //System.out.println("Gym inserted");

        //gym.setMonthlyFee(44.00);
        //gymDAO.updateGym(21, gym);
        //gymDAO.deleteGym(21);

        Member member = new Member("Peach", 24, true);
        //memberDAO.insertMember(member);

        //member.setAge(25);
        //memberDAO.updateMember(22, member);
        //memberDAO.assignMember(22, 21);
        //memberDAO.deleteMember(22);



    }
}
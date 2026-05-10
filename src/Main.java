import dao.GymDAO;
import dao.MemberDAO;
import models.Gym;
import models.Member;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;
import java.util.Map;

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
        //memberDAO.removeMemberFromGym(21, 22);
        //memberDAO.deleteMember(22);

        System.out.println("--- 1. Members of Gym ID 13 (๑˃ᴗ˂)ﻭ ---");
        List<Member> gymMembers = gymDAO.getMembersByGym(7);
        if (gymMembers.isEmpty()) {
            System.out.println("No members found in this gym (´･_･`)");
        } else {
            gymMembers.forEach(m -> System.out.println("-> " + m.getFullName()));
        }

        System.out.println("\n--- 2. Member count per gym (☆ω☆) ---");
        Map<String, Long> countMap = gymDAO.getMembersCount();
        countMap.forEach((name, count) ->
                System.out.println("Gym: " + name + " | Members: " + count));

        System.out.println("\n--- 3. Gyms with less than 10 members (◡‿◡✿) ---");
        List<Gym> smallGyms = gymDAO.getGymsWithLessTenMembers();
        smallGyms.forEach(g -> System.out.println("-> " + g.getName()));

        System.out.println("\n--- 4. Top 5 most expensive gyms (¬‿¬) ---");
        List<Gym> expensiveGyms = gymDAO.getTop5HighestFeeGyms();
        expensiveGyms.forEach(g -> System.out.println("-> " + g.getName() + " - " + g.getMonthlyFee() + " €"));

        System.out.println("\n--- 5. Cheapest gym in Sevilla (☆▽☆) ---");
        Gym cheapest = gymDAO.getCheapestGymByCity("Sevilla");
        if (cheapest != null) {
            System.out.println("Result: " + cheapest.getName() + " (" + cheapest.getMonthlyFee() + ")");
        } else {
            System.out.println("No gyms found in that city (╥﹏╥)");
        }


        System.out.println("\n--- 7. Enrolled gyms for member ID 17 (⊙_⊙) ---");
        List<Gym> memberGyms = memberDAO.getGymsByMemberId(17);
        memberGyms.forEach(g -> System.out.println("Enrolled in: " + g.getName()));

        System.out.println("\n--- 8. Average member age (´･ᴗ･ ` ) ---");
        Double avgAge = memberDAO.getAverageMemberAge();
        System.out.println("Average: " + String.format("%.2f", avgAge) + " years old (ﾉ◕ヮ◕)ﾉ*:･ﾟ✧");

        System.out.println("\n--- 9. Members currently not enrolled (｡•́︿•̀｡) ---");
        List<Member> loneMembers = memberDAO.getMembersWithoutGym();
        if (loneMembers.isEmpty()) {
            System.out.println("Everyone is enrolled! (ﾉ´ヮ`)ﾉ*: ･ﾟ");
        } else {
            loneMembers.forEach(m -> System.out.println("Lone member: " + m.getFullName() + " (╯︵╰,)"));
        }

        System.out.println("\n(￣▽￣)ノ All operations executed successfully! (￣▽￣)ノ\n");
    }
}
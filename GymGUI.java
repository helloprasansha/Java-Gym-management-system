GymGui.java


import java.util.ArrayList;

public class GymGUI {
    private static ArrayList<GymMember> members = new ArrayList<>();
    
    public static void main(String[] args) {

        RegularMember regularMember = new RegularMember(
            1, "Prasansha Bhattarai", "Biratnagar", "9844654019", "bhattaraiprasansha@gmail.com", "F", "2005-05-18", "2021-05-16", "teacher"       );
        members.add(regularMember);
    }

}
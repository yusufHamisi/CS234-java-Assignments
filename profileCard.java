public class profileCard {
    public static void main(String[] args) {

        // Variable declarations with descriptive comments
        String firstName = "YUSUFU"; // Stores the user's first name
        String lastName = "HAMISI"; // Stores the user's last name
        String studentId = "2024-04-02074"; // Stores the unique university student identifier
        String yearOfStudy = "2nd Year"; // Stores the current level of academic progress
        String programmingBackground = "I am a beginner in programming with basic knowledge of computers and a strong interest in learning software development."; // Stores details about prior coding experience
        String courseGoal = "I want to learn Java programming and build useful real-world applications."; // Stores the primary objective for this semester
        String funFact = "I enjoy exploring new ideas and can spend hours learning tech stuff "; // Stores an interesting personal detail

        // Printing the profile card with a clear border
        System.out.println("================================================================");
        System.out.println("                  CS 234 — JAVA PROFILE CARD                  ");
        System.out.println("================================================================");
        System.out.println(" Name        : " + firstName + " " + lastName);
        System.out.println(" Student ID  : " + studentId);
        System.out.println(" Year        : " + yearOfStudy);
        System.out.println("----------------------------------------------------------------");
        System.out.println(" Background  : ");
        System.out.println(" " + programmingBackground);
        System.out.println("----------------------------------------------------------------");
        System.out.println(" Goal        : " + courseGoal);
        System.out.println("----------------------------------------------------------------");
        System.out.println(" Fun Fact    : " + funFact);
        System.out.println("================================================================");
    }
}
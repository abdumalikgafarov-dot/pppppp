public class CampusLifeApp {

    public static void main(String[] args) {
        Course oop = new Course("OOP", "Dr. lee", 6);
        Course math = new Course("Discrete Math","Dr. Smith", 5);
        Course english = new Course("English", "Ms. Brown", 3);

        System.out.println("Course:");
        System.out.println(oop);
        System.out.println(math);
        System.out.println(english);

        AssignmentTask task1 = new AssignmentTask("Lab 1", oop, 3, 1);
        AssignmentTask task2 = new AssignmentTask("Homework 2", math, 5, 4);
        AssignmentTask task3 = new AssignmentTask("Essay", english, 2, 0);
        AssignmentTask task4 = new AssignmentTask("Project", oop, 10, 7);

        System.out.println("\nAssignments:");
        System.out.println(task1);
        System.out.println(task2);
        System.out.println(task3);
        System.out.println(task4);

        System.out.println("\nUrgent Assignments:");

        if(task1.isUrgent()){
            System.out.println(task1);
        }

        if(task2.isUrgent()){
            System.out.println(task2);
        }

        if(task3.isUrgent()){
            System.out.println(task3);
        }

        if(task4.isUrgent()){
            System.out.println(task4);
        }
        StudySession session1 = new StudySession(oop, 90);
        StudySession session2 = new StudySession(math, 60);
        StudySession session3 = new StudySession(english, 45);
        StudySession session4 = new StudySession(oop, 120);
        System.out.println("\nStudy Sessions:");

        System.out.println(session1);
        System.out.println(session2);
        System.out.println(session3);
        System.out.println(session4);

        double oopHours = session1.hours() + session4.hours();
        double mathHours = session2.hours();
        double englishHours = session3.hours();

        System.out.println("\nTotal study hours per course:");
        System.out.println("OOP: " + oopHours);
        System.out.println("Discrete Math: " + mathHours);
        System.out.println("English: " + englishHours);

        int totalRemainingHours = 0;
        if(!task1.isCompleted()) totalRemainingHours += task1.getEstimatedHours();
        if(!task2.isCompleted()) totalRemainingHours += task2.getEstimatedHours();
        if(!task3.isCompleted()) totalRemainingHours += task3.getEstimatedHours();
        if(!task4.isCompleted()) totalRemainingHours += task4.getEstimatedHours();

        System.out.println("\nTotal estimated hours remaining for all incomplete assignments: " + totalRemainingHours);

        task1.markCompleted();
        System.out.println("\nMarked as completed:");
        System.out.println(task1);

        int newRemainingHours = 0;

        if(!task1.isCompleted()) newRemainingHours += task1.getEstimatedHours();
        if(!task2.isCompleted()) newRemainingHours += task2.getEstimatedHours();
        if(!task3.isCompleted()) newRemainingHours += task3.getEstimatedHours();
        if(!task4.isCompleted()) newRemainingHours += task4.getEstimatedHours();

        System.out.println("New remaining estimated hours: " + newRemainingHours);

    }

}

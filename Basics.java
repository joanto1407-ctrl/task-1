public class Basics {
    public static void main(String[] args) {
        int[] marks = {72, 45, 88, 30, 95};
        int total = 0, highest = marks[0];
        for (int m : marks) {
            total += m;
            if (m > highest) highest = m;
        }
        int i = 0;
        while (i < marks.length) {
            String result = marks[i] >= 50 ? "Pass" : "Fail";
            System.out.println("Student " + (i + 1) + ": " + marks[i] + " - " + result);
            i++;
        }
        System.out.println("Average: " + (double) total / marks.length);
        System.out.println("Highest: " + highest);
    }
}

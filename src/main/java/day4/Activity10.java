package day4;

// Student mark analyzer
public class Activity10 {
    public static void main(String[] args) {
        int[] marks = {45, 67, 29, 90, 33};
        int highest = marks[0], lowest = marks[0], passed = 0;
        int sum = 0;

        for (int mark : marks) {
            sum += mark;
            if (mark > highest) highest = mark;
            if (mark < lowest) lowest = mark;
            if (mark >= 35) passed++;
        }

        double average = (double) sum / marks.length;

        System.out.println("Average marks: " + average);
        System.out.println("Highest mark: " + highest);
        System.out.println("Lowest mark: " + lowest);
        System.out.println("Number of students passed: " + passed);
    }
}

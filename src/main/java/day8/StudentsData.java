package day8;

import java.util.*;

public class StudentsData {

    public static void main(String[] args) {
        Students stdOne = new Students(10, "jin wo sung", "Dev");
        Students stdTwo = new Students(5, "naruto uzumaki", "");
        Students stdThree = new Students(0, "light yagame", "Dev");

        List<Students> stdList = Arrays.asList(stdOne, stdTwo, stdThree);
        Collections.sort(stdList);

        for (Students std : stdList) {
            System.out.println(std);
        }
    }
}

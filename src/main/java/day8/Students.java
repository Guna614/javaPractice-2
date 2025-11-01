package day8;

public class Students implements Comparable<Students> {
    int stdId;
    String stdName;
    String stdBranch;

    public Students(int stdId, String stdName, String stdBranch) {
        this.stdId = stdId;
        this.stdName = stdName;
        this.stdBranch = stdBranch;
    }

    @Override
    public int compareTo(Students std) {
        return this.stdName.compareTo(std.stdName); // Correct comparison
    }

    @Override
    public String toString() {
        return "Students[StudentId=" + stdId + ", StudentName=" + stdName + ", stdBranch=" + stdBranch + "]";
    }
}

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode(of = "courseId")
public class Course {
    private String courseId;
    private String courseName;
    private String studentName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Integer> finalScores;
    private static int nextId = 1;


    public Course(String courseName,double credits,Department department) {
        this.courseId = "C-" + department.getDepartmentId() + "-" + String.format("%02d", nextId);
        nextId++;

        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

    public boolean isAssignmentWeightValid() {
        double totalWeight = 0;

        for(int i = 0; i < assignments.size(); i++) {
            totalWeight += assignments.get(i).getWeight();
        }
        return totalWeight == 100.0;
    }

    public boolean registerStudent(Student student) {
        if(registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);

        for (int i = 0; i < assignments.size(); i++) {
            assignments.get(i).getScores().add(null);
        }

        finalScores.add(null);
        return true;
    }

    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);

        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }

        assignments.add(assignment);
        return true;
    }

    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {
            double weightedTotal = 0;
            double weightTotal = 0;

            for (int j = 0; j < assignments.size(); j++) {
                Integer score = assignments.get(j).getScores().get(i);

                if (score != null) {
                    double weight = assignments.get(j).getWeight();
                    weightedTotal += score * weight;
                    weightTotal += weight;
                }
            }

            if (weightTotal > 0) {
                averages[i] = (int) Math.round(weightedTotal / weightTotal);
            }
        }

        return averages;
    }

    public void generateScores() {
        for (int i = 0; i < assignments.size(); i++) {
            assignments.get(i).generateRandomScore();
        }

        int[] averages = calcStudentsAverage();

        for (int i = 0; i < averages.length; i++) {
            finalScores.set(i, averages[i]);
        }
    }
    public void displayScores() {
        System.out.println("Course: " + courseName + " (" + courseId + ")");

        System.out.printf("%-22s", "");

        for (int j = 0; j < assignments.size(); j++) {
            System.out.printf("%15s", assignments.get(j).getAssignmentName());
        }

        System.out.printf("%15s%n", "Final Score");

        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%-22s", registeredStudents.get(i).getStudentName());

            for (int j = 0; j < assignments.size(); j++) {
                Integer score = assignments.get(j).getScores().get(i);
                System.out.printf("%15s", score == null ? "-" : score.toString());
            }

            Integer finalScore = finalScores.get(i);
            System.out.printf("%15s%n", finalScore == null ? "-" : finalScore.toString());
        }

        System.out.printf("%-22s", "Average");

        for (int j = 0; j < assignments.size(); j++) {
            System.out.printf("%15.0f", assignments.get(j).calcAssignmentAvg());
        }

        System.out.println();
    }

    public String toSimplifiedString() {
        return courseId + " " + courseName + " " + credits
                + " " + department.getDepartmentName();
    }

    @Override
    public String toString() {
        String result = courseId + " " + courseName
                + " (" + credits + " credits)"
                + "\nDepartment: " + department.getDepartmentName()
                + "\nAssignments:";

        for (int i = 0; i < assignments.size(); i++) {
            result += "\n" + assignments.get(i).toString();
        }

        result += "\nRegistered Students:";

        for (int i = 0; i < registeredStudents.size(); i++) {
            result += "\n" + registeredStudents.get(i).toSimplifiedString();
        }

        result += "\nAssignment weights valid: " + isAssignmentWeightValid();
        return result;
    }

    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }

    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }


}

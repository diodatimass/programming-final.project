import lombok.Getter;
import util.Util;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Course {
    private String courseId;
    private String courseName;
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


}

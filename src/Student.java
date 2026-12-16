import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode(of = "studentId")
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;
    private static int nextId = 1;

    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%06d", nextId);
        nextId++;

        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    public boolean registerCourse(Course course) {
        if (course == null || registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.add(course);

        if (!course.registerStudent(this)) {
            registeredCourses.remove(course);
            return false;
        }

        return true;
    }

    public boolean dropCourse(Course course) {
        if (course == null || !registeredCourses.contains(course)) {
            return false;
        }

        int studentIndex = course.getRegisteredStudents().indexOf(this);

        if (studentIndex == -1) {
            return false;
        }

        registeredCourses.remove(course);
        course.getRegisteredStudents().remove(studentIndex);

        for (int i = 0; i < course.getAssignments().size(); i++) {
            course.getAssignments().get(i).getScores().remove(studentIndex);
        }

        course.getFinalScores().remove(studentIndex);
        return true;
    }
    public String toSimplifiedString() {
        return studentId + " " + studentName + " "
                + department.getDepartmentName();
    }

    @Override
    public String toString() {
        String result = studentId + " " + studentName + " " + gender
                + " " + address + " " + department;

        for (int i = 0; i < registeredCourses.size(); i++) {
            Course course = registeredCourses.get(i);
            result += "\n" + course.getCourseId()
                    + " " + course.getCourseName()
                    + " " + course.getDepartment().getDepartmentName();
        }

        return result;
    }
    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }

}

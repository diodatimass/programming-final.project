import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Getter
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;
    private static int nextId = 1;

    public Assignment(String assignmentName,double weight) {
        this.assignmentId = String.format("A%02d", nextId);
        nextId++;
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
    }
    public double calcAssignmentAvg() {
        double total = 0;
        int count = 0;

        for (int i = 0; i < scores.size(); i++) {
            if (scores.get(i) != null) {
                total += scores.get(i);
                count++;
            }
        }
        if (count == 0) {
            return 0;
        }
        return total/count;
    }

    public void generateRandomScore() {
        Random random = new Random();

        for (int i = 0; i < scores.size(); i++) {
            int number = random.nextInt(11);
            int score;

            if (number == 0) {
                score = random.nextInt(60);
            } else if (number<= 2) {
                score = 60 + random.nextInt(10);
            } else if (number <= 4) {
                score = 70 + random.nextInt(10);
            } else if (number <= 8) {
                score = 80 + random.nextInt(10);
            } else {
                score = 90 + random.nextInt(11);
            }

            scores.set(i,score);
        }
    }

    @Override
    public String toString() {
        return assignmentId + " " + assignmentName + "(Weight:  " + weight + "%)";
    }



}

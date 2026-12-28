// Calculate average PCM marks
class AverageMarks {
    public static void main(String[] args) {
        String studentName = "Sam";
        double mathsMarks = 94;
        double physicsMarks = 95;
        double chemistryMarks = 96;
        double totalMarks = mathsMarks + physicsMarks + chemistryMarks;
        double averagePercent = totalMarks / 3;
        System.out.println(studentName + "'s average mark in PCM is " + averagePercent + "%");
    }
}

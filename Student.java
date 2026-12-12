public class Student {
    public static final int SUBJECT_COUNT = 5;

    private final String name;
    private final int rollNumber;
    private final int[] marks;

    public Student(String name, int rollNumber, int[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks.clone();
    }

    public String getName() { return name; }

    public int getRollNumber() { return rollNumber; }

    public int[] getMarks() { return marks.clone(); }

    /** Returns the sum of marks in all subjects. */
    public int calculateTotal() {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return total;
    }

    
    public double calculatePercentage() {
        return calculateTotal() * 100.0 / (SUBJECT_COUNT * 100);
    }

    /** Returns the grade letter based on the percentage. */
    public String calculateGrade() {
        double percentage = calculatePercentage();
        if (percentage >= 90) return "A";
        if (percentage >= 75) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= 50) return "D";
        return "F";
    }
}
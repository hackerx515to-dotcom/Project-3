public class Student {
    private String kkuId;
    private String name;
    private int numCourses;
    private int[] marks;

    public Student(String kkuId, String name, int numCourses) {
        this.kkuId = kkuId;
        this.name = name;
        this.numCourses = numCourses;
        this.marks = new int[numCourses];
    }

    public void setMarks(int[] marks) {
        this.marks = marks;
    }

    public double calculatePercentage() {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return (double) total / numCourses;
    }

    public boolean checkPassStatus() {
        return calculatePercentage() >= 60.0;
    }

    public String getName() {
        return name;
    }

    public String getKkuId() {
        return kkuId;
    }

    public int[] getMarks() {
        return marks;
    }

    public int getNumCourses() {
        return numCourses;
    }
}

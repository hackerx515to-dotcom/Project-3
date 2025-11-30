public interface IStudent {
    void setMarks(int[] marks);
    double calculatePercentage();
    boolean checkPassStatus();
    String getName();
    String getKkuId();
    int[] getMarks();
    int getNumCourses();
}

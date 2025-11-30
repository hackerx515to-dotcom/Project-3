public class UndergraduateStudent extends Student {
    public UndergraduateStudent(String kkuId, String name, int numCourses) {
        super(kkuId, name, numCourses);
    }

    @Override
    public boolean checkPassStatus() {
        return calculatePercentage() >= 60.0;
    }
}

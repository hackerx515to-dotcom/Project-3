public class GraduateStudent extends Student {
    public GraduateStudent(String kkuId, String name, int numCourses) {
        super(kkuId, name, numCourses);
    }

    @Override
    public boolean checkPassStatus() {
        return calculatePercentage() >= 80.0;
    }
}

package task5;

public class StudentLogger implements StudentObserver {

    @Override
    public void onStudentAdded(Student student) {
        System.out.println(
            "Added: " + student.getFullName());
    }

    @Override
    public void onStudentRemoved(Student student) {
        System.out.println(
            "Removed: " + student.getFullName());
    }

    @Override
    public void onStudentModified(Student student) {
        System.out.println(
            "Modified: " + student.getFullName());
    }
}

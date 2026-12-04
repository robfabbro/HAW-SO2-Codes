package task5;

public interface StudentObserver {
  void onStudentAdded(Student student);
  void onStudentRemoved(Student student);
  void onStudentModified(Student student);
}

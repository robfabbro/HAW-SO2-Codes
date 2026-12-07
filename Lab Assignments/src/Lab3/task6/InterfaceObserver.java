package task6;

public interface InterfaceObserver {
  void onPersonAdded(Person person);
  void onPersonRemoved(Person person);
  void onPersonModified(Person person);
}

package task6;

public class PersonLogger implements InterfaceObserver {

    @Override
    public void onPersonAdded(Person person) {
        System.out.println(
            "Added: " + person.getFullName());
    }

    @Override
    public void onPersonRemoved(Person person) {
        System.out.println(
            "Removed: " + person.getFullName());
    }

    @Override
    public void onPersonModified(Person person) {
        System.out.println(
            "Modified: " + person.getFullName());
    }
}

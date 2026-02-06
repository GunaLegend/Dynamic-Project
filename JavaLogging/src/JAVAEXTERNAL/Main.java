package JAVAEXTERNAL;

public class Main {

    public static void main(String[] args) {

        ParentService parent = new ParentService();
        parent.parentMethod();

        ChildService child = new ChildService();
        child.childMethod();
    }
}

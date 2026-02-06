package Log;

public class Main {

    public static void main(String[] args) {

        
        ChildService child = new ChildService();
        child.childMethod();
        ParentService parent = new ParentService();
        parent.parentMethod();

    }
}

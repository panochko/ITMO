package commands;
import SEclasses.*;

public final class Clear extends AbstractCommand{
    @Override
    public void execute(String arguments){
        if (arguments.equals("ArrayList") || arguments.equals("TreeSet") || arguments.equals("PriorityQueue")) {
            collection.clear();
            System.out.println("The collection is empty");
        }
        else {
            mapCollection.clear();
            System.out.println("The collection is empty");
        }
    }
}

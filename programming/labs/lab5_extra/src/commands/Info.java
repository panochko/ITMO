package commands;
import SEclasses.*;
import java.time.LocalDate;

public final class Info extends AbstractCommand{

    @Override
    public void execute(String arguments){
        if (arguments.equals("ArrayList") || arguments.equals("TreeSet") || arguments.equals("PriorityQueue")) {
            LocalDate localDate = LocalDate.now();
            System.out.println("Collection type: "+collection.getClass()+"\nInitialization date: "+localDate+"\nNumber of elements in the collection: "+collection.size());
        }
        else {
            LocalDate localDate = LocalDate.now();
            System.out.println("Collection type: "+mapCollection.getClass()+"\nInitialization date: "+localDate+"\nNumber of elements in the collection: "+mapCollection.size());
        }
    }
}

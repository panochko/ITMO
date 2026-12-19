package commands;
import SEclasses.*;
import java.time.LocalDate;

public final class Info extends AbstractCommand{

    @Override
    public void execute(String arguments){
        LocalDate localDate = LocalDate.now();
        System.out.println("Collection type: "+set.getClass()+"\nInitialization date: "+localDate+"\nNumber of elements in the collection: "+set.size());
    }
}

package commands;

import java.util.Scanner;
import SEclasses.*;
import design.Color;

public final class FilterStartsWithName extends AbstractCommand{

    @Override
    public void execute(String arguments){
        if (arguments.equals("ArrayList") || arguments.equals("TreeSet") || arguments.equals("PriorityQueue")) {
            if (collection.isEmpty()){
                System.out.println(Color.RED + "the collection has no elements");
                return;
            }
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter the substring the name should start with: ");
            String startsPattern = scanner.nextLine();
            System.out.println("Workers whose name starts with "+"\""+startsPattern+"\""+": ");
            for (Worker worker : collection){
                if (worker.getName().startsWith(startsPattern))
                    System.out.println(worker);
            }
        }
        else {
            if (mapCollection.isEmpty()){
                System.out.println(Color.RED + "the collection has no elements");
                return;
            }
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter the substring the name should start with: ");
            String startsPattern = scanner.nextLine();
            System.out.println("Workers whose name starts with "+"\""+startsPattern+"\""+": ");
            for (Worker worker : mapCollection.values()){
                if (worker.getName().startsWith(startsPattern))
                    System.out.println(worker);
            }
        }
    }
}

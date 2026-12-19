package commands;

import java.util.Scanner;
import SEclasses.*;
import design.Color;

public final class FilterContainsName extends AbstractCommand{

    @Override
    public void execute(String arguments){
        if (set.isEmpty()){
            System.out.println(Color.RED + "the collection has no elements");
            return;
        }
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the substring to look for in the name: ");
        String pattern = scanner.nextLine();
        System.out.println(Color.RESET + "Workers whose name contains "+"\""+pattern+"\""+": ");
        for (Worker worker : set){
            if (worker.getName().contains(pattern))
                System.out.println(worker);
        }
    }
}

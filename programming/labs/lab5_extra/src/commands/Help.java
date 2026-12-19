package commands;
import java.io.IOException;
import java.util.Objects;
import java.util.Scanner;

import design.Color;

public final class Help extends AbstractCommand{
    @Override
    public void execute(String arguments) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(Color.RESET + "help : show help for the available commands");
        while (true) {
            System.out.print(Color.RESET + "=> ");
            try {
                if (Objects.equals(scanner.nextLine(), "help"))
                    break;
                else
                    throw new IOException();
            } catch (IOException e) {
                System.out.println(Color.RED + "invalid input, type help");
            }
        }
        System.out.println("\tinfo : print information about the collection to standard output");
        System.out.println("\tshow : print all elements of the collection as strings to standard output");
        System.out.println("\tadd worker : add a new worker to the collection");
        System.out.println("\tupdate id worker : update the collection element whose id equals the given one");
        System.out.println("\tremove_by_id id : remove an element from the collection by its id");
        System.out.println("\tclear : clear the collection");
        System.out.println("\tsave : save the collection to a file");
        System.out.println("\texecute_script file_name : read and execute a script from the given file");
        System.out.println("\texit : exit the program (without saving to a file)");
        System.out.println("\tadd_if_max worker : add a new element to the collection if its salary exceeds the salary of the largest element in the collection");
        System.out.println("\tadd_if_min worker : add a new element to the collection if its salary is less than that of the smallest element in the collection");
        System.out.println("\tremove_greater worker(s) : remove from the collection the workers whose salary exceeds the given amount");
        System.out.println("\tmin_by_coordinates : print any object from the collection whose coordinates field is minimal");
        System.out.println("\tfilter_contains_name name : print the elements whose name field contains the given substring");
        System.out.println("\tfilter_starts_with_name name : print the elements whose name field starts with the given substring");
    }
}

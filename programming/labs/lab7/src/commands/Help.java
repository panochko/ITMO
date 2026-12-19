package commands;

import java.io.Serial;
import java.util.List;

public final class Help extends AbstractCommand{
    @Serial
    private static final long serialVersionUID = -824058256698177048L;
    public Help(String commandName) {
        super(commandName);
    }
    @Override
    public List<String> executeWithoutArgs() {
        stringList.clear();
        stringList.add("\thelp : available commands");
        stringList.add("\tinfo : print information about the collection to standard output");
        stringList.add("\tshow : print all elements of the collection as strings to standard output");
        stringList.add("\tadd : add a new worker to the collection");
        stringList.add("\tupdate id : update the collection element whose id equals the given one");
        stringList.add("\tremove_by_id id : remove an element from the collection by its id");
        stringList.add("\tclear : clear the collection");
        stringList.add("\texecute_script : read and execute a script from the given file");
        stringList.add("\texit : exit the program");
        stringList.add("\tadd_if_max : add a new element to the collection if its salary exceeds the salary of the largest element in the collection");
        stringList.add("\tadd_if_min : add a new element to the collection if its salary is less than that of the smallest element in the collection");
        stringList.add("\tremove_greater salary : remove from the collection the workers whose salary exceeds the given amount");
        stringList.add("\tmin_by_coordinates : print any object from the collection whose coordinates field is minimal");
        stringList.add("\tfilter_contains_name name : print the elements whose name field contains the given substring");
        stringList.add("\tfilter_starts_with_name name : print the elements whose name field starts with the given substring");
        return stringList;
    }
}
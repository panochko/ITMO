package commands;
import SEclasses.*;
import java.io.IOException;
import java.util.Set;
import java.util.TreeSet;

public abstract class AbstractCommand{

    protected static Set<Worker> set = new TreeSet<>();

    //TreeMap and TreeSet collections require their elements to implement the Comparable interface
    public abstract void execute(String arguments) throws IOException;
}
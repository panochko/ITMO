package commands;
import SEclasses.*;
import java.io.IOException;
import java.util.*;

public abstract class AbstractCommand{
    public static Collection<Worker> collection;
    public static Map<Integer, Worker> mapCollection;
    //TreeMap and TreeSet collections require their elements to implement the Comparable interface
    public abstract void execute(String arguments) throws IOException;
}
package commands;
import SEclasses.*;

import java.io.Serial;
import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public final class Info extends AbstractCommand{
    @Serial
    private static final long serialVersionUID = -4798440035591391262L;

    public Info(String commandName) {
        super(commandName);
    }
    @Override
    public List<String> executeWithCollection(Collection<Worker> collection, Map<Integer, Worker> mapCollection){
        stringList.clear();
        LocalDate localDate = LocalDate.now();
        if (mapCollection == null)
            stringList.add("Collection type: "+collection.getClass()+"\nInitialization date: "+localDate+"\nNumber of elements in the collection: "+collection.size());
        if (collection == null)
            stringList.add("Collection type: " + mapCollection.getClass() + "\nInitialization date: " + localDate + "\nNumber of elements in the collection: " + mapCollection.size());
        return stringList;
    }
}

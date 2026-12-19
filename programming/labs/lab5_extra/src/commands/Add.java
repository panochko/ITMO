package commands;

import SEclasses.*;
import check.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;
import java.util.Set;

public final class Add extends AbstractCommand{
    @Override
    public void execute(String arguments){
        if (arguments.equals("ArrayList") || arguments.equals("TreeSet") || arguments.equals("PriorityQueue")) {
            Scanner scanner = new Scanner(System.in);
            String name = ValidatorSE.checkName(scanner);
            Integer x = ValidatorSE.checkFirstCoordinate(scanner);
            float y = ValidatorSE.checkSecondCoordinate(scanner);
            Coordinates coordinates = new Coordinates(x, y);
            LocalDateTime localDateTime = LocalDateTime.now();
            int salary = ValidatorSE.checkSalary(scanner);
            LocalDate localDate = LocalDate.now();
            System.out.print("Available positions: ");
            for (byte i = 0; i < Position.values().length; i++) {
                System.out.print(Position.values()[i]+" ");
            }
            System.out.println();
            Position position = ValidatorSE.checkPosition(scanner);
            System.out.print("Available statuses: ");
            for (byte i = 0; i < Status.values().length; i++) {
                System.out.print(Status.values()[i]+" ");
            }
            System.out.println();
            Status status = ValidatorSE.checkStatus(scanner);
            double weight = ValidatorSE.checkWeight(scanner);
            System.out.println("Worker's address...");
            Integer xLocation = ValidatorSE.checkFirstCoordinateOfLocation(scanner);
            long yLocation = ValidatorSE.checkSecondCoordinateOfLocation(scanner);
            long zLocation = ValidatorSE.checkThirdCoordinateOfLocation(scanner);
            String nameLocation = ValidatorSE.checkNameOfLocation(scanner);
            Location location = new Location(xLocation, yLocation, zLocation, nameLocation);
            Person person = new Person(weight, location);
            Worker.resetGenerator(collection);
            Worker worker = new Worker(name, coordinates, localDateTime, salary, localDate, position, status, person);
            // print json-information of worker at console
            collection.add(worker);
            System.out.println("New worker added to the collection");
        }
        else {
            Scanner scanner = new Scanner(System.in);
            String name = ValidatorSE.checkName(scanner);
            Integer x = ValidatorSE.checkFirstCoordinate(scanner);
            float y = ValidatorSE.checkSecondCoordinate(scanner);
            Coordinates coordinates = new Coordinates(x, y);
            LocalDateTime localDateTime = LocalDateTime.now();
            int salary = ValidatorSE.checkSalary(scanner);
            LocalDate localDate = LocalDate.now();
            System.out.print("Available positions: ");
            for (byte i = 0; i < Position.values().length; i++) {
                System.out.print(Position.values()[i]+" ");
            }
            System.out.println();
            Position position = ValidatorSE.checkPosition(scanner);
            System.out.print("Available statuses: ");
            for (byte i = 0; i < Status.values().length; i++) {
                System.out.print(Status.values()[i]+" ");
            }
            System.out.println();
            Status status = ValidatorSE.checkStatus(scanner);
            double weight = ValidatorSE.checkWeight(scanner);
            System.out.println("Worker's address...");
            Integer xLocation = ValidatorSE.checkFirstCoordinateOfLocation(scanner);
            long yLocation = ValidatorSE.checkSecondCoordinateOfLocation(scanner);
            long zLocation = ValidatorSE.checkThirdCoordinateOfLocation(scanner);
            String nameLocation = ValidatorSE.checkNameOfLocation(scanner);
            Location location = new Location(xLocation, yLocation, zLocation, nameLocation);
            Person person = new Person(weight, location);
            Worker.resetGenerator(mapCollection);
            Worker worker = new Worker(name, coordinates, localDateTime, salary, localDate, position, status, person);
            // print json-information of worker at console
            mapCollection.put(worker.getId(), worker);
            System.out.println("New worker added to the collection");
        }
    }
}

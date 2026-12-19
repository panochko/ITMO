package check;
import SEclasses.*;
import design.Color;

import java.util.List;
import java.util.Scanner;

public class ValidatorSE {

    public static int checkID(Scanner scanner, List<Integer> list) {
        while (true) {
            System.out.print(Color.RESET + "enter the id of the element to remove: ");
            String input = scanner.nextLine();
            if (input.trim().isEmpty()) {
                System.out.println(Color.RESET + "the string cannot be empty");
                continue;
            }
            try {
                int id = Integer.parseInt(input);
                if (!list.contains(id)){
                    System.out.println(Color.RESET + "no such id");
                    continue;
                }
                if (id <= 0) {
                    System.out.println(Color.RESET + "id must be greater than 0");
                    continue;
                }
                return id;
            } catch (NumberFormatException e) {
                System.out.println(Color.RESET + "this is not an integer");
            }
        }
    }

    public static String checkName(Scanner scanner) {
        while (true) {
            System.out.print(Color.RESET + "enter the worker's name: ");
            String input = scanner.nextLine();
            if (input.trim().isEmpty()) {
                System.out.println(Color.RESET + "name cannot be empty");
                continue;
            }
            String name = input.trim();
            if (!name.matches("[A-Za-zА-Яа-я- ]+")) {
                System.out.println(Color.RESET + "name can only contain letters");
                continue;
            }
            return name;
        }
    }

    public static int checkFirstCoordinate(Scanner scanner) {
        while (true) {
            System.out.print(Color.RESET + "enter the worker's first coordinate (integer): ");
            String input = scanner.nextLine();
            if (input.trim().isEmpty()) {
                System.out.println(Color.RESET + "coordinate cannot be empty");
                continue;
            }
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(Color.RESET + "the number must be an integer");
            }
        }
    }

    public static float checkSecondCoordinate(Scanner scanner) {
        while (true) {
            System.out.print(Color.RESET + "enter the worker's second coordinate (decimal, at most 274): ");
            String input = scanner.nextLine();
            if (input.trim().isEmpty()) {
                System.out.println(Color.RESET + "coordinate cannot be empty");
                continue;
            }
            try {
                float value = Float.parseFloat(input);
                if (value > 274) {
                    System.out.println(Color.RESET + "the number must be at most 274");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println(Color.RESET + "the number must be a decimal");
            }
        }
    }

    public static int checkSalary(Scanner scanner) {
        while (true) {
            System.out.print(Color.RESET + "enter the worker's salary: ");
            String input = scanner.nextLine();
            if (input.trim().isEmpty()) {
                System.out.println(Color.RESET + "salary cannot be empty");
                continue;
            }
            try {
                int salary = Integer.parseInt(input.trim());
                if (salary <= 0) {
                    System.out.println(Color.RESET + "salary must be greater than 0");
                    continue;
                }
                return salary;
            } catch (NumberFormatException e) {
                System.out.println(Color.RESET + "this is not an integer");
            }
        }
    }

    public static Position checkPosition(Scanner scanner) {
        while (true) {
            System.out.print(Color.RESET + "enter the worker's position: ");
            String input = scanner.nextLine();
            if (input.trim().isEmpty()) {
                System.out.println(Color.RESET + "position cannot be empty");
                continue;
            }
            try {
                return Position.valueOf(input.toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println(Color.RESET + "available positions: DEVELOPER LEAD_DEVELOPER BAKER MANAGER_OF_CLEANING");
            }
        }
    }

    public static Status checkStatus(Scanner scanner) {
        while (true) {
            System.out.print(Color.RESET + "enter the worker's status: ");
            String input = scanner.nextLine();
            if (input.trim().isEmpty()) {
                System.out.println(Color.RESET + "status cannot be empty");
                continue;
            }
            try {
                return Status.valueOf(input.toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println(Color.RESET + "available statuses: FIRED HIRED RECOMMENDED_FOR_PROMOTION REGULAR PROBATION");
            }
        }
    }

    public static double checkWeight(Scanner scanner) {
        while (true) {
            System.out.print(Color.RESET + "enter the worker's weight (decimal greater than 0): ");
            String input = scanner.nextLine();
            if (input.trim().isEmpty()) {
                System.out.println(Color.RESET + "weight cannot be empty");
                continue;
            }
            try {
                double weight = Double.parseDouble(input);
                if (weight <= 0) {
                    System.out.println(Color.RESET + "the number must be greater than 0");
                    continue;
                }
                return weight;
            } catch (NumberFormatException e) {
                System.out.println(Color.RESET + "the number must be a decimal");
            }
        }
    }

    public static int checkFirstCoordinateOfLocation(Scanner scanner) {
        while (true) {
            System.out.print(Color.RESET + "enter the city's first coordinate (integer): ");
            String input = scanner.nextLine();
            if (input.trim().isEmpty()) {
                System.out.println(Color.RESET + "coordinate cannot be empty");
                continue;
            }
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(Color.RESET + "the number must be an integer");
            }
        }
    }

    public static long checkSecondCoordinateOfLocation(Scanner scanner) {
        while (true) {
            System.out.print(Color.RESET + "enter the city's second coordinate (integer): ");
            String input = scanner.nextLine();
            if (input.trim().isEmpty()) {
                System.out.println(Color.RESET + "coordinate cannot be empty");
                continue;
            }
            try {
                return Long.parseLong(input);
            } catch (NumberFormatException e) {
                System.out.println(Color.RESET + "the number must be an integer");
            }
        }
    }

    public static long checkThirdCoordinateOfLocation(Scanner scanner) {
        while (true) {
            System.out.print(Color.RESET + "enter the city's third coordinate (integer): ");
            String input = scanner.nextLine();
            if (input.trim().isEmpty()) {
                System.out.println(Color.RESET + "coordinate cannot be empty");
                continue;
            }
            try {
                return Long.parseLong(input);
            } catch (NumberFormatException e) {
                System.out.println(Color.RESET + "the number must be an integer");
            }
        }
    }

    public static String checkNameOfLocation(Scanner scanner) {
        while (true) {
            System.out.print(Color.RESET + "enter the city name: ");
            String input = scanner.nextLine();
            if (input.trim().isEmpty()) {
                System.out.println(Color.RESET + "city name cannot be empty");
                continue;
            }
            String name = input.trim();
            if (!name.matches("[A-Za-zА-Яа-я- ]+")) {
                System.out.println(Color.RESET + "city name can only contain letters");
                continue;
            }
            return name;
        }
    }
}

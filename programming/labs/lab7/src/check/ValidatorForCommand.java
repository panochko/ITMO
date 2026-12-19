package check;

import java.io.IOException;
import java.util.*;

import SEclasses.*;

import SEclasses.Worker;
import design.Color;

public class ValidatorForCommand {
    public static int checkUpdate(Scanner scanner, Map<Integer, Worker> map){
        while (true) {
            System.out.print(Color.RESET + "enter the id of the worker whose fields you want to change: ");
            String input = scanner.nextLine();
            if (input.trim().isEmpty()) {
                System.out.println(Color.RESET + "id cannot be empty");
                continue;
            }
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(Color.RESET + "available ids: "+map.keySet());
            }
        }
    }
    public static String checkExecuteScript(Scanner scanner, Set<String> set) {
        while (true) {
            System.out.print(Color.RESET + "enter the script name: ");
            String fileName = scanner.nextLine().trim();
            if (fileName.trim().isEmpty()){
                System.out.println(Color.RESET + "script name cannot be empty");
                continue;
            }
            try {
                if (set.contains(fileName))
                    return fileName;
                else
                    throw new IOException();
            } catch (IOException e) {
                System.out.println(Color.RESET + "no such script");
            }
        }
    }
    public static String checkSave(Scanner scanner){
        while (true) {
            System.out.print(Color.RESET + "enter the file name: ");
            String fileName = scanner.nextLine();
            if (fileName.trim().isEmpty()){
                System.out.println(Color.RESET + "file name cannot be empty");
                continue;
            }
            try {
                if (fileName.equals("FileWorker.json"))
                    return fileName;
                else
                    throw new IOException();
            } catch (IOException e) {
                System.out.println(Color.RESET + "the file for saving the collection is FileWorker.json");
            }
        }
    }
    /**
     * validator for commands "add", "add_if_max", "add_if_min" for checking valid fields in executed scripts
     **/
    public static String checkNameAdd(String string) {
        try {
            if (string.matches("[A-Za-zА-Яа-я- ]+"))
                return string;
            else
                throw new IOException();
        } catch (IOException e) {
            System.out.println(Color.RESET + "name can only contain letters. change the first field");
        }
        return null;
    }
    public static Integer checkFirstCoordinateAdd(String string) {
        try {
            if (string.matches("\\d+"))
                return Integer.parseInt(string);
            else
                throw new NumberFormatException();
        } catch (NumberFormatException e) {
            System.out.println(Color.RESET + "the first coordinate can only contain digits. the number must be an integer. change the second field");
        }
        return null;
    }
    public static Float checkSecondCoordinateAdd(String string) {
        try {
            if (string.matches("\\d+") && Float.parseFloat(string) <= 274)
                return Float.parseFloat(string);
            else
                throw new NumberFormatException();
        } catch (NumberFormatException e) {
            System.out.println(Color.RESET + "the second coordinate can only contain digits and must be at most 274. the number must be a decimal. change the third field");
        }
        return null;
    }
    public static Integer checkSalaryAdd(String string) {
        try {
            if (string.matches("\\d+") && Integer.parseInt(string) > 0)
                return Integer.parseInt(string);
            else
                throw new NumberFormatException();
        } catch (NumberFormatException e) {
            System.out.println(Color.RESET + "salary cannot be empty or less than 0. the number must be an integer. change the fourth field");
        }
        return null;
    }
    public static Position checkPositionAdd(String string) {
        try {
            return Position.valueOf(string.toUpperCase());
        } catch (IllegalArgumentException e) {
            System.out.println(Color.RESET + "available positions: DEVELOPER LEAD_DEVELOPER BAKER MANAGER_OF_CLEANING\nchange the fifth field");
        }
        return null;
    }
    public static Status checkStatusAdd(String string) {
        try {
            return Status.valueOf(string.toUpperCase());
        } catch (IllegalArgumentException e) {
            System.out.println(Color.RESET + "available statuses: FIRED HIRED RECOMMENDED_FOR_PROMOTION REGULAR PROBATION\nchange the sixth field");
        }
        return null;
    }
    public static Double checkWeightAdd(String string) {
        try {
            if (Double.parseDouble(string) > 0)
                return Double.parseDouble(string);
            else
                throw new NumberFormatException();
        } catch (NumberFormatException e) {
            System.out.println(Color.RESET + "weight is a decimal number. change the seventh field");
        }
        return null;
    }
    public static Integer checkFirstCoordinateOfLocationAdd(String string) {
        try {
            return Integer.parseInt(string);
        } catch (NumberFormatException e) {
            System.out.println(Color.RESET + "the first location coordinate must be an integer. change the eighth field");
        }
        return null;
    }
    public static Long checkSecondCoordinateOfLocationAdd(String string) {
        try {
            return Long.parseLong(string);
        } catch (NumberFormatException e) {
            System.out.println(Color.RESET + "the second location coordinate must be an integer. change the ninth field");
        }
        return null;
    }
    public static Long checkThirdCoordinateOfLocationAdd(String string) {
        try {
            return Long.parseLong(string);
        } catch (NumberFormatException e) {
            System.out.println(Color.RESET + "the third location coordinate must be an integer. change the tenth field");
        }
        return null;
    }
    public static String checkNameOfLocationAdd(String string) {
        try {
            if (string.matches("[A-Za-zА-ЯА-я- ]+"))
                return string;
            else
                throw new IOException();
        } catch (IOException e) {
            System.out.println(Color.RESET + "location name can only contain letters. change the eleventh field");
        }
        return null;
    }
}

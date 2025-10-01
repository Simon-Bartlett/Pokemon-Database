import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class PokeAdd {

    // initializes the variables for the PokAdd class
    public static String name = "";
    public static int generation = 0;
    public static String type1 = "";
    public static String type2 = "";
    public static double height = 0.0;
    public static double weight = 0.0;
    public static int catch_rate = 0;
    public static int base_exp = 0;
    public static String growth_rate = "";
    public static int hp = 0;
    public static int attack = 0;
    public static int defense = 0;
    public static int spattack = 0;
    public static int spdefense = 0;
    public static int speed = 0;
    public static String weaknesses = "";

    // initilizes the scanner
    public static Scanner scnr = new Scanner(System.in);
    // initilizes the error boolean which checks if improper information was inputted
    public static boolean error = true;

    // capitalizes an inputted tring
    private static String toCapital(String input){
        String returnString = "";
        returnString += input.substring(0,1).toUpperCase() + input.substring(1);

        return returnString;
    }

    // menu for inputting information
    public static String[] menu(){
        String[] info = {"Name", "Generation", "Type 1", "Type 2", "Height", "Weight", "Catch Rate", "Base Exp", "Growth Rate", "Hp", " Attack", "Defense", "Sp. Attack", "Sp. Defense", "Speed", "Weaknesses", "Strengths", "Immunities"};

        // gets the input for the name
        scnr = new Scanner(System.in);
        System.out.print("Name: ");
        name = scnr.next();

        // splits the name into a list for pokemons with multiple words in their names
        String[] nameList = name.split(",");
        String tempName= "";

        // capitalizes each word in the name and sets it to the variable tempName
        for (int i = 0; i < nameList.length - 1; i++) {
            tempName += toCapital(nameList[i]) + " ";
        }
        tempName += toCapital(nameList[nameList.length - 1]);

        // puts the name into the name slot in the info array
        info[0] = tempName;

        // gets what generation a pokemon is in and puts it into the generations slot in the info array
        System.out.print("Generation: ");
        generation = scnr.nextInt();
        info[1] = toCapital("" + generation);

        // gets the first type input
        System.out.print("Type 1: ");
        type1 = scnr.next();

        // checks if the type1 is a valid type
        if (checkType(toCapital(type1))) {
            // adds the type1 to the info array
            info[2] = toCapital(type1);
        } else {
            // prints "error" if the inputted type is not correct
            String[] list = {"-1"};
            System.out.print("\nERROR");
            return list;
        }
        

        // gets the second type input
        System.out.print("Type 2: ");
        type2 = scnr.next();

        // checks if the type2 is a valid type
        if (checkType(toCapital(type2))) {
            // adds the type2 to the info array
            info[3] = toCapital(type2);
        } else {
            // prints "error" if the inputted type is not correct
            String[] list = {"-1"};
            System.out.print("\nERROR");
            return list;
        }

        // gets the input for the height and puts it into the height slot of the info array
        System.out.print("Height: ");
        height = scnr.nextDouble();
        info[4] = toCapital("" + height);

        // gets the input for the weight and puts it into the weight slot of the info array
        System.out.print("Weight: ");
        weight = scnr.nextDouble();
        info[5] = toCapital("" + weight);

        // gets the input for the catch rate and puts it into the catch rate slot of the info array
        System.out.print("Catch Rate: ");
        catch_rate = scnr.nextInt();
        info[6] = toCapital("" + catch_rate);

        // gets the input for the base experience points and puts it into the base experience points slot of the info array
        System.out.print("Base Exp: ");
        base_exp = scnr.nextInt();
        info[7] = toCapital("" + base_exp);

        // gets the input for the growth rate
        System.out.print("Growth Rate: ");
        growth_rate = scnr.next();

        // checks if the growth rate is a valid input
        if (checkGrowth(toCapital(growth_rate))) {
            // puts the growth rate into the templist
            String[] tempList = growth_rate.split(",");
            String tempString1;
            
            // checks length of the tempList to put the values into the tempString
            if (tempList.length > 1) {
                tempString1 = toCapital(tempList[0]) + " " + toCapital(tempList[1]);
            } else {
                tempString1 = toCapital(tempList[0]);
            }

            // puts the growth rate into the info array
            info[8] = tempString1;
        } else {
            // prints "error" if the inputted type is not correct
            String[] list = {"-1"};
            System.out.print("\nERROR");
            return list;
        }

        // gets the health point and puts it into the info array
        System.out.print("HP: ");
        hp = scnr.nextInt();
        info[9] = toCapital("" + hp);

        // gets the attack points and puts it into the info array
        System.out.print("Attack: ");
        attack = scnr.nextInt();
        info[10] = toCapital("" + attack);

        // gets the defense points and puts it into the info array
        System.out.print("Defense: ");
        defense = scnr.nextInt();
        info[11] = toCapital("" + defense);

        // gets the special attack points and puts it into the info array
        System.out.print("Special Attack: ");
        spattack = scnr.nextInt();
        info[12] = toCapital("" + spattack);

        // gets the special defense points and puts it into the info array
        System.out.print("Special Defense: ");
        spdefense = scnr.nextInt();
        info[13] = toCapital("" + spdefense);

        // gets the speed points and puts it into the info array
        System.out.print("Speed: ");
        speed = scnr.nextInt();
        info[14] = toCapital("" + speed);

        // gets the weaknesses input as a comma seperated string
        System.out.print("Weaknesses: ");
        weaknesses = scnr.next();
        
        // splits the weaknesses into a list based on the commas
        String[] weaknessList = weaknesses.split(",");
        String tempString2 = "Weaknesses:, ";

        // loops through the list of weaknesses except the last value
        for (int i = 0; i < weaknessList.length - 1; i++) {
            // checks if the weakness is a valid type
            if (checkType(toCapital(weaknessList[i]))) {
                // if the weakness is a valid type, add it to the tempString2 with a comma seperation
                tempString2 += toCapital(weaknessList[i]) + ", ";
            } else {
                // prints an error message if the weakness is not a valid type
                String[] list = {"-1"};
                System.out.print("\nERROR");
                return list;
            }
        }
        
        // checks the type of the last weakness
        if (checkType(toCapital(weaknessList[weaknessList.length - 1]))) {
            // adds the last weakness to the string of weaknesses and puts it into the info array
            tempString2 += toCapital(weaknessList[weaknessList.length - 1]);
            info[16] = tempString2;
        } else {
            // prints out "error" if the weakness is an invalid type
            String[] list = {"-1"};
            System.out.print("\nERROR");
            return list;
        }

        // gets the strengths input as a comma seperated string
        System.out.print("Strengths: ");
        weaknesses = scnr.next();
        
        // splits the strengths into a list based on the commas
        String[] strengthList = weaknesses.split(",");
        String tempString3 = "Strengths:, ";

        // loops through the list of strengths except the last value
        for (int i = 0; i < strengthList.length - 1; i++) {
            // checks if the strength is a valid type
            if (checkType(toCapital(strengthList[i]))) {
                // if the strength is a valid type, add it to the tempString3 with a comma seperation
                tempString3 += toCapital(strengthList[i]) + ", ";
            } else {
                // prints an error message if the strength is not a valid type
                String[] list = {"-1"};
                System.out.print("\nERROR");
                return list;
            }
        }

        // checks the type of the last strength
        if (checkType(toCapital(strengthList[strengthList.length - 1]))) {
            // adds the last weakness to the string of strengths and puts it into the info array
            tempString3 += toCapital(strengthList[strengthList.length - 1]);
            info[16] = tempString3;
        } else {
            // prints out "error" if the strength is an invalid type
            String[] list = {"-1"};
            System.out.print("\nERROR");
            return list;
        }
 
        // gets the immunities input as a comma seperated string
        System.out.print("Immunities: ");
        weaknesses = scnr.next();
        
        // splits the immunities into a list based on the commas
        String[] immunitiesList = weaknesses.split(",");
        String tempString4 = "Immunities:, ";

        // loops through the list of immunities except the last value
        for (int i = 0; i < immunitiesList.length - 1; i++) {
            // checks if the immunity is a valid type
            if (checkType(toCapital(immunitiesList[i]))) {
                // if the immunity is a valid type, add it to the tempString4 with a comma seperation
                tempString4 += toCapital(immunitiesList[i]) + ", ";
            } else {
                // prints an error message if the immunity is not a valid type
                String[] list = {"-1"};
                System.out.print("\nERROR");
                return list;
            }
        }

        // checks the type of the last immunity
        if (checkType(toCapital(immunitiesList[immunitiesList.length - 1]))) {
            // adds the last weakness to the string of immunities and puts it into the info array
            tempString4 += toCapital(immunitiesList[immunitiesList.length - 1]);
            info[17] = tempString4;
        } else {
            // prints out "error" if the immunity is an invalid type
            String[] list = {"-1"};
            System.out.print("\nERROR");
            return list;
        }
        
        // returns the list of inputted information about the pokemon
        return info;
    }

    // puts the information from the info array into a file
    public static void loadInfo(String[] info, String filename){
        // initilizes the info string
        String infoLoad = "";

        // comma seperates all but the last item from the info array
        for (int i = 0; i < info.length - 1; i++) {
            infoLoad += info[i] + ", ";
        }

        // adds the last item into the infoLoad string
        infoLoad += info[info.length - 1];

        // prints out the infoLoad string to check and debug
        System.out.print("\n" + infoLoad);
        
        // checks if an error occured when inputting the information
        if (error) {
            // checks for IO Exceptions and creates a Buffered Writer called file
            try (BufferedWriter file = new BufferedWriter(new FileWriter(new File(filename), true))) {
                // writes the infoLoad string into the file and creates a new line
                file.write(infoLoad);
                file.newLine();
            } catch (IOException e) {
            }
        }
        
        // uses the clear method on the info array
        clear(info);
    }

    // checks if the inputted type is a valid type
    private static boolean checkType(String type){

        // switch case to check if the type is one of the valid types
        return switch (type) {
            case ("Normal") -> true;
            case ("Fire") -> true;
            case ("Water") -> true;
            case ("Electric") -> true;
            case ("Grass") -> true;
            case ("Ice") -> true;
            case ("Fighting") -> true;
            case ("Poison") -> true;
            case ("Ground") -> true;
            case ("Flying") -> true;
            case ("Psychic") -> true;
            case ("Bug") -> true;
            case ("Rock") -> true;
            case ("Ghost") -> true;
            case ("Dragon") -> true;
            case ("Dark") -> true;
            case ("Steel") -> true;
            case ("Fairy") -> true;
            case ("None") -> true;
            default -> false;
        };
    }

    // checks if the inputted growth rate is a valid growth rate
    private static boolean checkGrowth(String growth){
        
        // switch case to check if the growth rate is one of the valid growth rates
        return switch (growth) {
            case ("Slow") -> true;
            case ("Medium,slow") -> true;
            case ("Medium") -> true;
            case ("Medium,fast") -> true;
            case ("Fast") -> true;
            case ("Fluctuating") -> true;
            case ("Erratic") -> true;
            default -> false;
        };
    }

    // clears an array of its data
    private static boolean clear(String[] info){
        // loops through a string array
        for (int i = 0; i < info.length; i++) {
            // sets the value as an empty string
            info[i] = "";
        }

        // sets the error boolean as true for debugging
        error = true;

        // returns true for debugging
        return true;
    }

    // The Main
    public static void main(String[] args){

        // string to check if the user wants to exit the menu
        String quit = "";

        // loops unitl the user enters a quit option
        while (!quit.toLowerCase().equals("q") && !quit.toLowerCase().equals("quit") && !quit.toLowerCase().equals("yes") && !quit.toLowerCase().equals("y")) {
            // gets the returned list from the menu method
            String[] list = menu();

            // checks that the list has the proper data
            if (!list[0].equals("-1")) {
                // loads the information into the Pokemon_Datat.txt file
                loadInfo(list, "Pokemon_Data.txt");
            }
            
            System.out.println("\n");

            // prompts the user if they want to quit
            System.out.print("Quit: ");
            quit = scnr.next();
            System.out.println("\n");
        }
    }
}

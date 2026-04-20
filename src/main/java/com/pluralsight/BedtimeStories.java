package com.pluralsight;

import java.io.FileReader;
import java.util.Scanner;
import java.io.*;
public class BedtimeStories {
    static void main() throws IOException {
        Scanner scanner = new Scanner(System.in);




        boolean continueing = true;
        while (continueing){
            try{

                System.out.println("Please pick which story you want to be displayed by choosing the corresponding number: \n" +
                        "1: hansel_and_gretel\n" +
                        "2: Goldilocks\n" +
                        "3: mary_had_a_little_lamb");

                int input = scanner.nextInt();
                scanner.nextLine();




                //This switch case will determine which file that user will be choosing to be read to them.
                String inputFile = "";
                switch (input){
                    case 1:
                        inputFile = "src/main/java/stories/hansel_and_gretel.txt";
                        break;
                    case 2:
                        inputFile = "src/main/java/stories/goldilocks.txt";
                        break;
                    case 3:
                        inputFile = "src/main/java/stories/mary_had_a_little_lamb.txt";
                        break;
                    default:
                        System.out.println("That file does not exist");
                }

                FileReader fileReader = new FileReader(inputFile);

                BufferedReader bufferedReader = new BufferedReader(fileReader);


                //here we will be printing the story that the user will choose and then we will be printing it line by line

                String singleLine;
                int index = 0;

                while((singleLine = bufferedReader.readLine()) != null){
//            System.out.println("The name of the story is);
                    System.out.println(index + " " + singleLine);
                    index++;

                }
                System.out.println("Would you like to continue? ");
                String input1 = scanner.nextLine();

                if (input1.equalsIgnoreCase("yes")){
                    continueing = true;
                }
                else if(input1.equalsIgnoreCase("no")){
                    continueing = false;
                }
                else{
                    continueing = false;
                }

            }
            catch (Exception e){
                System.out.println("Something went wrong try again.");

                //asking the user if they want to continue

                System.out.println("Would you like to continue? ");
                String input = scanner.nextLine();

                if (input.equalsIgnoreCase("yes")){
                    continueing = true;
                }
                else if(input.equalsIgnoreCase("no")){
                    continueing = false;
                }
                else{
                    continueing = false;
                }

            }

        }





    }
}

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.CREATE;

public class DataSaver {

    public static void main(String[] args){
        String firstName = " ";
        String lastName = " ";
        String ID = " ";
        String email = " ";
        int YOB = 0;
        String csvRec = " ";
        boolean done = false;

        Scanner pipe = new Scanner(System.in);

        ArrayList<String> recs = new ArrayList<>();

        do{
            firstName = SafeInput.getNonZeroLenString(pipe, "Enter the first name");
            lastName = SafeInput.getNonZeroLenString(pipe, "Enter the last name");
            ID = SafeInput.getNonZeroLenString(pipe, "Enter the ID");
            email = SafeInput.getNonZeroLenString(pipe, "Enter the email");
            YOB = SafeInput.getRangedInt(pipe, "\nEnter the year of birth", 1000, 9999);
            pipe.nextLine();


            csvRec = firstName + " " + lastName + " " + ID + " " + YOB + " " + email;

            recs.add(csvRec);


            done = SafeInput.getYNConfirm(pipe, "Are you finished?");


        }while(!done);

        File workingDir = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDir.getPath() + "\\src\\data.csv");

        try{

            OutputStream out = new BufferedOutputStream(Files.newOutputStream(file, CREATE));

            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(out));

            for(String rec : recs){
                writer.write(rec, 0, rec.length());
                writer.newLine();
            }

            writer.close();
            System.out.println("Data saved successfully!");

        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
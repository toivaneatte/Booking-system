package com.example.ohtuprojektiuus;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class TiedostoonKirjoitus {


    public static void tiedostoonKirjoitus(String ID) {
        try {
            FileWriter myWriter = new FileWriter("KirjautunutToken.txt");
            myWriter.write(ID);
            myWriter.close();
            System.out.println("Tiedostoon kirjoitus onnistui.");
        } catch (IOException e) {
            System.out.println("Tiedostoon kirjoitus ei onnistunut.");
            e.printStackTrace();
        }
    }





    public static String tiedostostaLukeminen() {
        String fileData = "";
        try {
            File myObj = new File("KirjautunutToken.txt");
            Scanner myReader = new Scanner(myObj);
            if (myReader.hasNextLine()) {
                fileData = myReader.nextLine();
            }
            myReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        return fileData;
    }
}
package com.example.ohtuprojektiuus;

import java.io.FileWriter;
import java.io.IOException;

public class TiedostoonKirjoitus {

//    public static void kirjoitaTiedostoon(int kirjautunutID){
//
//
//try {
//        FileWriter myWriter = new FileWriter("KirjautunutToken.txt");
//        myWriter.write(String.valueOf(KirjautunutID));
//        myWriter.close();
//        System.out.println("Tiedostoon kirjoitus onnistui.");
//    } catch (IOException e) {
//        System.out.println("Tiedostoon kirjoitus ei onnistunut.");
//        e.printStackTrace();
//    }
//}
    public static void writeToTextFile(String ID) {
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

}

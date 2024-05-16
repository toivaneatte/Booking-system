package com.example.ohtuprojektiuus;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TiedostoonKirjoitus {

    /**
     * Kirjoittaa tiedostoonn ID:N
     *
     * @param ID kirjatunut ID
     */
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

    /**
     * Lukee tiedostosta kirjautuneen ID
     *
     * @return palauttaa kirjautuneen ID
     */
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

    /**
     * Kirjoitetaan palvelut tiedostoon
     *
     * @param lista lista palveluista
     */
    public static void PalvelutTiedostoon(ArrayList<String> lista) {
        try {
            FileWriter myWriter = new FileWriter("ValitutPalvelut.txt");
            for (String line : lista) {
                myWriter.write(line + "\n");
            }
            myWriter.close();
            System.out.println("Lista tallennettu onnistuneesti.");
        } catch (IOException e) {
            System.out.println("Virhe listaa tallentaessa.");
            e.printStackTrace();
        }
    }

    /**
     * Lukee tiedostosta palvelut
     *
     * @return palauttaa palvelut
     */
    public static ArrayList<String> tuoListaTiedostosta() {
        ArrayList<String> palveluListaLaskuun = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("ValitutPalvelut.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                palveluListaLaskuun.add(line);
            }
            System.out.println("Lista tuotu onnistuneesti.");
        } catch (IOException e) {
            System.out.println("Virhe listaa tuotaessa.");
            e.printStackTrace();
        }
        return palveluListaLaskuun;
    }

    /**
     * Hakee palvelut tiedostosta.
     *
     * @return palveluiden tiedot
     */
    public static List<String> PalvelutTiedostosta() {
        List<String> fileData = new ArrayList<>();
        try {
            File myObj = new File("ValitutPalvelut.txt");
            Scanner myReader = new Scanner(myObj);
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                fileData.add(data);
            }
            myReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("Tiedostosta lukeminen ei onnistunut.");
            e.printStackTrace();
        }
        return fileData;
    }

    /**
     * Kirjoittaa palveluiden hinnat tiedostoon.
     * @param ID palvelu iD
     */
    public static void PalveluidenHinnatTiedostoon(String ID) {
        try {
            FileWriter myWriter = new FileWriter("PalveluidenHinta.txt");
            myWriter.write(ID);
            myWriter.close();
            System.out.println("Tiedostoon kirjoitus onnistui.");
        } catch (IOException e) {
            System.out.println("Tiedostoon kirjoitus ei onnistunut.");
            e.printStackTrace();
        }
    }

    /**
     * Hakee hinnat tiedostosta.
     * @return hintojen tiedot
     */
    public static String palveluidenHinnatTiedostosta() {
        String fileData = "";
        try {
            File myObj = new File("PalveluidenHinta.txt");
            Scanner myReader = new Scanner(myObj);
            if (myReader.hasNextLine()) {
                fileData = myReader.nextLine();
            }
            myReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("Tiedostosta lukeminen ei onnistunut.");
            e.printStackTrace();
        }
        return fileData;
    }
}
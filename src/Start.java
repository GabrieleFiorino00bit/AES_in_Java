



import java.util.Arrays;
import java.util.Scanner;
import java.lang.*;
import java.lang.String.*;
import java.io.BufferedReader;
import java.io.FileReader;
public class Start {
    public int scelta = 0;

    public String messaggio_iniziale;
    public String messaggio_iniziale_esadecimale;
    public String chiave_iniziale;

    public int[] bit_messaggio;
    public int[] bit_chiave;
    public String[] chiave_esadecimale;
    public String[] messaggio_esadecimale;




    Scanner scanner = new Scanner(System.in);

    //file in cui viene salvato il testo cifrato e da cui viene letto in decifratura
    public static final String FILE_TESTO_CIFRATO = "testo_cifrato.txt";


    public String[] sel = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "A", "B", "C", "D", "E", "F"};


    public String[][] matrice_mix_collums = {
            {"02", "03", "01", "01"},
            {"01", "02", "03", "01"},
            {"01", "01", "02", "03"},
            {"03", "01", "01", "02"},
    };

    public int[] Rcon_1= { 0,0,0,0, 0,0,0,1, 0,0,0,0, 0,0,0,0, 0,0,0,0, 0,0,0,0, 0,0,0,0, 0,0,0,0}; //01 00 00 00 //32bit
    public int[] Rcon_2= { 0,0,0,0,0,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0}; //02 00 00 00
    public int[] Rcon_3= { 0,0,0,0,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0}; //04 00 00 00
    public int[] Rcon_4= { 0,0,0,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0}; //08 00 00 00
    public int[] Rcon_5= { 0,0,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0}; //10 00 00 00
    public int[] Rcon_6= { 0,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0}; //20 00 00 00
    public int[] Rcon_7= { 0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0}; //40 00 00 00
    public int[] Rcon_8= { 1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0}; //80 00 00 00
    public int[] Rcon_9= { 0,0,0,1,1,0,1,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0}; //1B 00 00 00
    public int[] Rcon_10={ 0,0,1,1,0,1,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0};//36 00 00 00

    public String[] rcon1= { "01", "00", "00", "00", "00" };
    public String[] rcon2= { "02", "00", "00", "00", "00" };
    public String[] rcon3= { "04", "00", "00", "00", "00" };
    public String[] rcon4= { "08", "00", "00", "00", "00" };
    public String[] rcon5= { "10", "00", "00", "00", "00" };
    public String[] rcon6= { "20", "00", "00", "00", "00" };
    public String[] rcon7= { "40", "00", "00", "00", "00" };
    public String[] rcon8= { "80", "00", "00", "00", "00" };
    public String[] rcon9= { "1B", "00", "00", "00", "00" };
    public String[] rcon10={ "36", "00", "00", "00", "00" };


    public String[][] s_box = {
            {"63", "7C", "77", "7B", "F2", "6B", "6F", "C5", "30", "01", "67", "2B", "FE", "D7", "AB", "76"},
            {"CA", "82", "C9", "7D", "FA", "59", "47", "F0", "AD", "D4", "A2", "AF", "9C", "A4", "72", "C0"},
            {"B7", "FD", "93", "26", "36", "3F", "F7", "CC", "34", "A5", "E5", "F1", "71", "D8", "31", "15"},
            {"04", "C7", "23", "C3", "18", "96", "05", "9A", "07", "12", "80", "E2", "EB", "27", "B2", "75"},
            {"09", "83", "2C", "1A", "1B", "6E", "5A", "A0", "52", "3B", "D6", "B3", "29", "E3", "2F", "84"},
            {"53", "D1", "00", "ED", "20", "FC", "B1", "5B", "6A", "CB", "BE", "39", "4A", "4C", "58", "CF"},
            {"D0", "EF", "AA", "FB", "43", "4D", "33", "85", "45", "F9", "02", "7F", "50", "3C", "9F", "A8"},
            {"51", "A3", "40", "8F", "92", "9D", "38", "F5", "BC", "B6", "DA", "21", "10", "FF", "F3", "D2"},
            {"CD", "0C", "13", "EC", "5F", "97", "44", "17", "C4", "A7", "7E", "3D", "64", "5D", "19", "73"},
            {"60", "81", "4F", "DC", "22", "2A", "90", "88", "46", "EE", "B8", "14", "DE", "5E", "0B", "DB"},
            {"E0", "32", "3A", "0A", "49", "06", "24", "5C", "C2", "D3", "AC", "62", "91", "95", "E4", "79"},
            {"E7", "C8", "37", "6D", "8D", "D5", "4E", "A9", "6C", "56", "F4", "EA", "65", "7A", "AE", "08"},
            {"BA", "78", "25", "2E", "1C", "A6", "B4", "C6", "E8", "DD", "74", "1F", "4B", "BD", "8B", "8A"},
            {"70", "3E", "B5", "66", "48", "03", "F6", "0E", "61", "35", "57", "B9", "86", "C1", "1D", "9E"},
            {"E1", "F8", "98", "11", "69", "D9", "8E", "94", "9B", "1E", "87", "E9", "CE", "55", "28", "DF"},
            {"8C", "A1", "89", "0D", "BF", "E6", "42", "68", "41", "99", "2D", "0F", "B0", "54", "BB", "16"},


    };
    public String[][] s_box_inversa = {
            {"52", "09", "6A", "D5", "30", "36", "A5", "38", "BF", "40", "A3", "9E", "81", "F3", "D7", "FB"},
            {"7C", "E3", "39", "82", "9B", "2F", "FF", "87", "34", "8E", "43", "44", "C4", "DE", "E9", "CB"},
            {"54", "7B", "94", "32", "A6", "C2", "23", "3D", "EE", "4C", "95", "0B", "42", "FA", "C3", "4E"},
            {"08", "2E", "A1", "66", "28", "D9", "24", "B2", "76", "5B", "A2", "49", "6D", "8B", "D1", "25"},
            {"72", "F8", "F6", "64", "86", "68", "98", "16", "D4", "A4", "5C", "CC", "5D", "65", "B6", "92"},
            {"6C", "70", "48", "50", "FD", "ED", "B9", "DA", "5E", "15", "46", "57", "A7", "8D", "9D", "84"},
            {"90", "D8", "AB", "00", "8C", "BC", "D3", "0A", "F7", "E4", "58", "05", "B8", "B3", "45", "06"},
            {"D0", "2C", "1E", "8F", "CA", "3F", "0F", "02", "C1", "AF", "BD", "03", "01", "13", "8A", "6B"},
            {"3A", "91", "11", "41", "4F", "67", "DC", "EA", "97", "F2", "CF", "CE", "F0", "B4", "E6", "73"},
            {"96", "AC", "74", "22", "E7", "AD", "35", "85", "E2", "F9", "37", "E8", "1C", "75", "DF", "6E"},
            {"47", "F1", "1A", "71", "1D", "29", "C5", "89", "6F", "B7", "62", "0E", "AA", "18", "BE", "1B"},
            {"FC", "56", "3E", "4B", "C6", "D2", "79", "20", "9A", "DB", "C0", "FE", "78", "CD", "5A", "F4"},
            {"1F", "DD", "A8", "33", "88", "07", "C7", "31", "B1", "12", "10", "59", "27", "80", "EC", "5F"},
            {"60", "51", "7F", "A9", "19", "B5", "4A", "0D", "2D", "E5", "7A", "9F", "93", "C9", "9C", "EF"},
            {"A0", "E0", "3B", "4D", "AE", "2A", "F5", "B0", "C8", "EB", "BB", "3C", "83", "53", "99", "61"},
            {"17", "2B", "04", "7E", "BA", "77", "D6", "26", "E1", "69", "14", "63", "55", "21", "0C", "7D"},


    };


// byte b = 0x63;

    public Start() {
        messaggio_iniziale = "Unassigned";
        chiave_iniziale = "Unassigned";
    }


    public String[] prepara_espansione(String[] str1, String[] str2){

        String[] stringa= new  String[36];


        for(int i=0; i<24; i++) {
            stringa[i] = str2[i];
        }
        int c=24;
        for(int j=12; j<16; j++) {
            stringa[c] = str1[j].substring(0, 1);
            c++;
            stringa[c] = str1[j].substring(1, 2);
            c++;
        }

      return stringa;
    }

    public String[] RotWord( String[] str){
        int[] intero = new int[126];
        int[] numero = new int[126];
        String[] stringa = new String[32];


        System.out.print("\n\t\t-Rot Word:");
        for(int i=0; i<30; i++) {
            if(i>23){
                stringa[i]= str[i+2]; //shift
            }else{
                stringa[i] = str[i]; // riotorna uguale
            }
        }
        stringa[30]= str[24];  //sistema i bytes
        stringa[31]= str[25];

        for(int i=0; i<32; i++) {
            System.out.print(stringa[i]);
        }




        return stringa;
    }



    public int xor(int num, int num2) {

        int result = num ^ num2;
        System.out.print(result);

        return result;
    }




    public String[] inv_RotWord( String[] str){
        int[] intero = new int[126];
        int[] numero = new int[126];
        String[] stringa = new String[32];


        int c =30;

        System.out.print("\n\t\t-Rot Word:");
        for(int i=0; i<30; i++) {

            if(i>25){
                stringa[i] = str[i];
            }else if(i>23 && i<26){
                stringa[i]= str[c]; //ritorna con schift
                c++;
            }else{
                stringa[i] = str[i]; // riotorna uguale
            }
        }
        stringa[30]= str[24];  //sistema i bytes
        stringa[31]= str[25];

        for(int i=0; i<32; i++) {
            System.out.print(stringa[i]);
        }




        return stringa;
    }

    public int[] getBit_chiave() {
        return bit_chiave;
    }

    public int[] getBit_messaggio() {
        return bit_messaggio;
    }

    public String[] getChiave_esadecimale() {
        return chiave_esadecimale;
    }

    public String getMessaggio_iniziale() {
        return messaggio_iniziale;
    }

    public String getChiave_iniziale() {
        return chiave_iniziale;
    }


    public void inseriscichiave() {

        System.out.print("\n\tInserisci la chiave (16 lettere minuscole): ");

        chiave_iniziale = leggi_testo("chiave", "[a-z]{16}", "servono esattamente 16 lettere minuscole (a-z)");

        //System.out.print(chiave_iniziale);
    }

    public int[] esadecimale_to_binario(String[] str) {
        System.out.print("\n_______________________________________________________________\n\n\t-Esadecimale: ");
        int[] intero = new int[128];
        String[] stringa = new String[32];
       // System.out.println(str[0].substring(0,1)+str[0].substring(1,2)+" "+ str.length);
        int c = 0;

        for (int i = 0; i < (str.length*2); i += 2) {

            stringa[i] = str[c].substring(0, 1);   //da 16 a 32
            stringa[i+1] = str[c].substring(1, 2);
            c++;

            System.out.print("\t" + stringa[i] +""+ stringa[i + 1] + " ");

        }

        System.out.print("\n\n\t-Binario:  ");
        int cnt = 0;
        for (int j = 0; j < (str.length*2); j++) {

            if (stringa[j].equals("0")) {
                intero[cnt] = 0;
                intero[cnt + 1] = 0;
                intero[cnt + 2] = 0;
                intero[cnt + 3] = 0;
                cnt += 4;
            }

            if (stringa[j].equals("1")) {
                intero[cnt] = 0;
                intero[cnt + 1] = 0;
                intero[cnt + 2] = 0;
                intero[cnt + 3] = 1;
                cnt += 4;
            }

            if (stringa[j].equals("2")) {
                intero[cnt] = 0;
                intero[cnt + 1] = 0;
                intero[cnt + 2] = 1;
                intero[cnt + 3] = 0;
                cnt += 4;
            }

            if (stringa[j].equals("3")) {
                intero[cnt] = 0;
                intero[cnt + 1] = 0;
                intero[cnt + 2] = 1;
                intero[cnt + 3] = 1;
                cnt += 4;
            }

            if (stringa[j].equals("4")) {
                intero[cnt] = 0;
                intero[cnt + 1] = 1;
                intero[cnt + 2] = 0;
                intero[cnt + 3] = 0;
                cnt += 4;
            }
            if (stringa[j].equals("5")) {
                intero[cnt] = 0;
                intero[cnt + 1] = 1;
                intero[cnt + 2] = 0;
                intero[cnt + 3] = 1;
                cnt += 4;
            }
            if (stringa[j].equals("6")) {
                intero[cnt] = 0;
                intero[cnt + 1] = 1;
                intero[cnt + 2] = 1;
                intero[cnt + 3] = 0;
                cnt += 4;
            }
            if (stringa[j].equals("7")) {
                intero[cnt] = 0;
                intero[cnt + 1] = 1;
                intero[cnt + 2] = 1;
                intero[cnt + 3] = 1;
                cnt += 4;
            }
            if (stringa[j].equals("8")) {
                intero[cnt] = 1;
                intero[cnt + 1] = 0;
                intero[cnt + 2] = 0;
                intero[cnt + 3] = 0;
                cnt += 4;
            }
            if (stringa[j].equals("9")) {
                intero[cnt] = 1;
                intero[cnt + 1] = 0;
                intero[cnt + 2] = 0;
                intero[cnt + 3] = 1;
                cnt += 4;
            }
            if (stringa[j].equals("A")) {
                intero[cnt] = 1;
                intero[cnt + 1] = 0;
                intero[cnt + 2] = 1;
                intero[cnt + 3] = 0;
                cnt += 4;
            }

            if (stringa[j].equals("B")) {
                intero[cnt] = 1;
                intero[cnt + 1] = 0;
                intero[cnt + 2] = 1;
                intero[cnt + 3] = 1;
                cnt += 4;
            }
            if (stringa[j].equals("C")) {
                intero[cnt] = 1;
                intero[cnt + 1] = 1;
                intero[cnt + 2] = 0;
                intero[cnt + 3] = 0;
                cnt += 4;
            }
            if (stringa[j].equals("D")) {
                intero[cnt] = 1;
                intero[cnt + 1] = 1;
                intero[cnt + 2] = 0;
                intero[cnt + 3] = 1;
                cnt += 4;
            }
            if (stringa[j].equals("E")) {
                intero[cnt] = 1;
                intero[cnt + 1] = 1;
                intero[cnt + 2] = 1;
                intero[cnt + 3] = 0;
                cnt += 4;
            }
            if (stringa[j].equals("F")) {
                intero[cnt] = 1;
                intero[cnt + 1] = 1;
                intero[cnt + 2] = 1;
                intero[cnt + 3] = 1;
                cnt += 4;
            }


        }


        for (int x = 0; x < cnt; x += 4) {


           // System.out.print(intero[x] + " "+ intero[x + 1] + " "+ intero[x + 2] + " "+ intero[x + 3] + "     ");
            System.out.print(intero[x] + ""+ intero[x + 1] + ""+ intero[x + 2] + ""+ intero[x + 3]);

        }
        System.out.println("\n");
        return intero;
    }
    public int[] esadecimale_to_binario_32(String[] str) {
        System.out.print("\n_______________________________________________________________\n\n\t-Esadecimale: ");
        int[] intero = new int[128];
        String[] stringa = new String[33];
        //System.out.println(str[0].substring(0,1)+str[0].substring(1,2)+" "+ str.length);
        int c = 0;

        for (int i = 0; i < str.length; i += 2) {

            stringa[i] = str[c].substring(0, 1);   //da 16 a 32
            stringa[i+1] = str[c].substring(1, 2);
            c++;

            System.out.print("\t" + stringa[i] +""+ stringa[i + 1] + " ");

        }

        System.out.print("\n\n\t-Binario:  ");
        int cnt = 0;
        for (int j = 0; j < str.length; j++) {

            if (stringa[j].equals("0")) {
                intero[cnt] = 0;
                intero[cnt + 1] = 0;
                intero[cnt + 2] = 0;
                intero[cnt + 3] = 0;
                cnt += 4;
            }

            if (stringa[j].equals("1")) {
                intero[cnt] = 0;
                intero[cnt + 1] = 0;
                intero[cnt + 2] = 0;
                intero[cnt + 3] = 1;
                cnt += 4;
            }

            if (stringa[j].equals("2")) {
                intero[cnt] = 0;
                intero[cnt + 1] = 0;
                intero[cnt + 2] = 1;
                intero[cnt + 3] = 0;
                cnt += 4;
            }

            if (stringa[j].equals("3")) {
                intero[cnt] = 0;
                intero[cnt + 1] = 0;
                intero[cnt + 2] = 1;
                intero[cnt + 3] = 1;
                cnt += 4;
            }

            if (stringa[j].equals("4")) {
                intero[cnt] = 0;
                intero[cnt + 1] = 1;
                intero[cnt + 2] = 0;
                intero[cnt + 3] = 0;
                cnt += 4;
            }
            if (stringa[j].equals("5")) {
                intero[cnt] = 0;
                intero[cnt + 1] = 1;
                intero[cnt + 2] = 0;
                intero[cnt + 3] = 1;
                cnt += 4;
            }
            if (stringa[j].equals("6")) {
                intero[cnt] = 0;
                intero[cnt + 1] = 1;
                intero[cnt + 2] = 1;
                intero[cnt + 3] = 0;
                cnt += 4;
            }
            if (stringa[j].equals("7")) {
                intero[cnt] = 0;
                intero[cnt + 1] = 1;
                intero[cnt + 2] = 1;
                intero[cnt + 3] = 1;
                cnt += 4;
            }
            if (stringa[j].equals("8")) {
                intero[cnt] = 1;
                intero[cnt + 1] = 0;
                intero[cnt + 2] = 0;
                intero[cnt + 3] = 0;
                cnt += 4;
            }
            if (stringa[j].equals("9")) {
                intero[cnt] = 1;
                intero[cnt + 1] = 0;
                intero[cnt + 2] = 0;
                intero[cnt + 3] = 1;
                cnt += 4;
            }
            if (stringa[j].equals("A")) {
                intero[cnt] = 1;
                intero[cnt + 1] = 0;
                intero[cnt + 2] = 1;
                intero[cnt + 3] = 0;
                cnt += 4;
            }

            if (stringa[j].equals("B")) {
                intero[cnt] = 1;
                intero[cnt + 1] = 0;
                intero[cnt + 2] = 1;
                intero[cnt + 3] = 1;
                cnt += 4;
            }
            if (stringa[j].equals("C")) {
                intero[cnt] = 1;
                intero[cnt + 1] = 1;
                intero[cnt + 2] = 0;
                intero[cnt + 3] = 0;
                cnt += 4;
            }
            if (stringa[j].equals("D")) {
                intero[cnt] = 1;
                intero[cnt + 1] = 1;
                intero[cnt + 2] = 0;
                intero[cnt + 3] = 1;
                cnt += 4;
            }
            if (stringa[j].equals("E")) {
                intero[cnt] = 1;
                intero[cnt + 1] = 1;
                intero[cnt + 2] = 1;
                intero[cnt + 3] = 0;
                cnt += 4;
            }
            if (stringa[j].equals("F")) {
                intero[cnt] = 1;
                intero[cnt + 1] = 1;
                intero[cnt + 2] = 1;
                intero[cnt + 3] = 1;
                cnt += 4;
            }


        }





        for (int x = 0; x < cnt; x += 4) {


            // System.out.print(intero[x] + " "+ intero[x + 1] + " "+ intero[x + 2] + " "+ intero[x + 3] + "     ");
            System.out.print(intero[x] + ""+ intero[x + 1] + ""+ intero[x + 2] + ""+ intero[x + 3]);

        }
        System.out.println("\n");
        return intero;
    }






    public int[] esadecimale_to_binario_32_prova(String[] str) {
        System.out.print("\n_______________________________________________________________\n\n\t-Esadecimale: ");
        int[] intero = new int[128];
        String[] stringa = new String[33];
        //System.out.println(str[0].substring(0,1)+str[0].substring(1,2)+" "+ str.length);


        for (int i = 0; i < str.length; i++) {

            stringa[i] = str[i];   //da 16 a 32

            System.out.print( stringa[i] );

        }

        System.out.print("\n\n\t-Binario:  ");
        int cnt = 0;
        for (int j = 0; j < str.length; j++) {

            if (stringa[j].equals("0")) {
                intero[cnt] = 0;
                intero[cnt + 1] = 0;
                intero[cnt + 2] = 0;
                intero[cnt + 3] = 0;
                cnt += 4;
            }

            if (stringa[j].equals("1")) {
                intero[cnt] = 0;
                intero[cnt + 1] = 0;
                intero[cnt + 2] = 0;
                intero[cnt + 3] = 1;
                cnt += 4;
            }

            if (stringa[j].equals("2")) {
                intero[cnt] = 0;
                intero[cnt + 1] = 0;
                intero[cnt + 2] = 1;
                intero[cnt + 3] = 0;
                cnt += 4;
            }

            if (stringa[j].equals("3")) {
                intero[cnt] = 0;
                intero[cnt + 1] = 0;
                intero[cnt + 2] = 1;
                intero[cnt + 3] = 1;
                cnt += 4;
            }

            if (stringa[j].equals("4")) {
                intero[cnt] = 0;
                intero[cnt + 1] = 1;
                intero[cnt + 2] = 0;
                intero[cnt + 3] = 0;
                cnt += 4;
            }
            if (stringa[j].equals("5")) {
                intero[cnt] = 0;
                intero[cnt + 1] = 1;
                intero[cnt + 2] = 0;
                intero[cnt + 3] = 1;
                cnt += 4;
            }
            if (stringa[j].equals("6")) {
                intero[cnt] = 0;
                intero[cnt + 1] = 1;
                intero[cnt + 2] = 1;
                intero[cnt + 3] = 0;
                cnt += 4;
            }
            if (stringa[j].equals("7")) {
                intero[cnt] = 0;
                intero[cnt + 1] = 1;
                intero[cnt + 2] = 1;
                intero[cnt + 3] = 1;
                cnt += 4;
            }
            if (stringa[j].equals("8")) {
                intero[cnt] = 1;
                intero[cnt + 1] = 0;
                intero[cnt + 2] = 0;
                intero[cnt + 3] = 0;
                cnt += 4;
            }
            if (stringa[j].equals("9")) {
                intero[cnt] = 1;
                intero[cnt + 1] = 0;
                intero[cnt + 2] = 0;
                intero[cnt + 3] = 1;
                cnt += 4;
            }
            if (stringa[j].equals("A")) {
                intero[cnt] = 1;
                intero[cnt + 1] = 0;
                intero[cnt + 2] = 1;
                intero[cnt + 3] = 0;
                cnt += 4;
            }

            if (stringa[j].equals("B")) {
                intero[cnt] = 1;
                intero[cnt + 1] = 0;
                intero[cnt + 2] = 1;
                intero[cnt + 3] = 1;
                cnt += 4;
            }
            if (stringa[j].equals("C")) {
                intero[cnt] = 1;
                intero[cnt + 1] = 1;
                intero[cnt + 2] = 0;
                intero[cnt + 3] = 0;
                cnt += 4;
            }
            if (stringa[j].equals("D")) {
                intero[cnt] = 1;
                intero[cnt + 1] = 1;
                intero[cnt + 2] = 0;
                intero[cnt + 3] = 1;
                cnt += 4;
            }
            if (stringa[j].equals("E")) {
                intero[cnt] = 1;
                intero[cnt + 1] = 1;
                intero[cnt + 2] = 1;
                intero[cnt + 3] = 0;
                cnt += 4;
            }
            if (stringa[j].equals("F")) {
                intero[cnt] = 1;
                intero[cnt + 1] = 1;
                intero[cnt + 2] = 1;
                intero[cnt + 3] = 1;
                cnt += 4;
            }


        }









        for (int x = 0; x < cnt; x += 4) {


            // System.out.print(intero[x] + " "+ intero[x + 1] + " "+ intero[x + 2] + " "+ intero[x + 3] + "     ");
            System.out.print(intero[x] + ""+ intero[x + 1] + ""+ intero[x + 2] + ""+ intero[x + 3]);

        }
        System.out.println("\n");
        return intero;
    }











































    public String[] inv_Substitute_bytes(String[] str) {
        System.out.print("___________________________________________________\n\n\n\t-Substitute Bytes Inversa:  ");
        String[] stringa = new String[32];
        int[] rigabox = new int[16];
        int[] colonnabox = new int[16];
        int c = 0;
        int cnt = 0;
        int count = 0;

        for (int i = 0; i < str.length; i += 2) { //str[i]=righe, str[i+1]=colonne;
            if (str[i].equals("0")) {
                rigabox[c] = 0;
                c++;
            }
            if (str[i].equals("1")) {
                rigabox[c] = 1;
                c++;
            }
            if (str[i].equals("2")) {
                rigabox[c] = 2;
                c++;
            }
            if (str[i].equals("3")) {
                rigabox[c] = 3;
                c++;
            }
            if (str[i].equals("4")) {
                rigabox[c] = 4;
                c++;
            }
            if (str[i].equals("5")) {
                rigabox[c] = 5;
                c++;
            }
            if (str[i].equals("6")) {
                rigabox[c] = 6;
                c++;
            }
            if (str[i].equals("7")) {
                rigabox[c] = 7;
                c++;
            }
            if (str[i].equals("8")) {
                rigabox[c] = 8;
                c++;
            }
            if (str[i].equals("9")) {
                rigabox[c] = 9;
                c++;
            }
            if (str[i].equals("A")) {
                rigabox[c] = 10;
                c++;
            }
            if (str[i].equals("B")) {
                rigabox[c] = 11;
                c++;
            }
            if (str[i].equals("C")) {
                rigabox[c] = 12;
                c++;
            }
            if (str[i].equals("D")) {
                rigabox[c] = 13;
                c++;
            }
            if (str[i].equals("E")) {
                rigabox[c] = 14;
                c++;
            }
            if (str[i].equals("F")) {
                rigabox[c] = 15;
                c++;
            }



            //da 1 a 32, itera di due , coglie il secondo elemento di ogni coppia di esadecimali
            if (str[i+1].equals("0")) {
                colonnabox[cnt] = 0;
                cnt++;
            }
            if (str[i+1].equals("1")) {
                colonnabox[cnt] = 1;
                cnt++;
            }
            if (str[i+1].equals("2")) {
                colonnabox[cnt] = 2;
                cnt++;
            }
            if (str[i+1].equals("3")) {
                colonnabox[cnt] = 3;
                cnt++;
            }
            if (str[i+1].equals("4")) {
                colonnabox[cnt] = 4;
                cnt++;
            }
            if (str[i+1].equals("5")) {
                colonnabox[cnt] = 5;
                cnt++;
            }
            if (str[i+1].equals("6")) {
                colonnabox[cnt] = 6;
                cnt++;
            }
            if (str[i+1].equals("7")) {
                colonnabox[cnt] = 7;
                cnt++;
            }
            if (str[i+1].equals("8")) {
                colonnabox[cnt] = 8;
                cnt++;
            }
            if (str[i+1].equals("9")) {
                colonnabox[cnt] = 9;
                cnt++;
            }
            if (str[i+1].equals("A")) {
                colonnabox[cnt] = 10;
                cnt++;
            }
            if (str[i+1].equals("B")) {
                colonnabox[cnt] = 11;
                cnt++;
            }
            if (str[i+1].equals("C")) {
                colonnabox[cnt] = 12;
                cnt++;
            }
            if (str[i+1].equals("D")) {
                colonnabox[cnt] = 13;
                cnt++;
            }
            if (str[i+1].equals("E")) {
                colonnabox[cnt] = 14;
                cnt++;
            }
            if (str[i+1].equals("F")) {
                colonnabox[cnt] = 15;
                cnt++;
            }

            //System.out.print(  s_box[ (rigabox[c-1]) ][ (colonnabox[cnt - 1]) ]  );


            stringa[count] = (s_box_inversa[(rigabox[c-1])][(colonnabox[cnt-1])]);
            System.out.print(stringa[count]);
            count++;

        }
        return stringa;
    }
























    public String[] Substitute_bytes(String[] str) {
        System.out.print("___________________________________________________\n\n\n\t-Substitute Bytes:  ");
        String[] stringa = new String[32];
        int[] rigabox = new int[16];
        int[] colonnabox = new int[16];
        int c = 0;
        int cnt = 0;
        int count = 0;

        for (int i = 0; i < 32; i += 2) { //str[i]=righe, str[i+1]=colonne;
            if (str[i].equals("0")) {
                rigabox[c] = 0;
                c++;
            }
            if (str[i].equals("1")) {
                rigabox[c] = 1;
                c++;
            }
            if (str[i].equals("2")) {
                rigabox[c] = 2;
                c++;
            }
            if (str[i].equals("3")) {
                rigabox[c] = 3;
                c++;
            }
            if (str[i].equals("4")) {
                rigabox[c] = 4;
                c++;
            }
            if (str[i].equals("5")) {
                rigabox[c] = 5;
                c++;
            }
            if (str[i].equals("6")) {
                rigabox[c] = 6;
                c++;
            }
            if (str[i].equals("7")) {
                rigabox[c] = 7;
                c++;
            }
            if (str[i].equals("8")) {
                rigabox[c] = 8;
                c++;
            }
            if (str[i].equals("9")) {
                rigabox[c] = 9;
                c++;
            }
            if (str[i].equals("A")) {
                rigabox[c] = 10;
                c++;
            }
            if (str[i].equals("B")) {
                rigabox[c] = 11;
                c++;
            }
            if (str[i].equals("C")) {
                rigabox[c] = 12;
                c++;
            }
            if (str[i].equals("D")) {
                rigabox[c] = 13;
                c++;
            }
            if (str[i].equals("E")) {
                rigabox[c] = 14;
                c++;
            }
            if (str[i].equals("F")) {
                rigabox[c] = 15;
                c++;
            }



            //da 1 a 32, itera di due , coglie il secondo elemento di ogni coppia di esadecimali
            if (str[i+1].equals("0")) {
                colonnabox[cnt] = 0;
                cnt++;
            }
            if (str[i+1].equals("1")) {
                colonnabox[cnt] = 1;
                cnt++;
            }
            if (str[i+1].equals("2")) {
                colonnabox[cnt] = 2;
                cnt++;
            }
            if (str[i+1].equals("3")) {
                colonnabox[cnt] = 3;
                cnt++;
            }
            if (str[i+1].equals("4")) {
                colonnabox[cnt] = 4;
                cnt++;
            }
            if (str[i+1].equals("5")) {
                colonnabox[cnt] = 5;
                cnt++;
            }
            if (str[i+1].equals("6")) {
                colonnabox[cnt] = 6;
                cnt++;
            }
            if (str[i+1].equals("7")) {
                colonnabox[cnt] = 7;
                cnt++;
            }
            if (str[i+1].equals("8")) {
                colonnabox[cnt] = 8;
                cnt++;
            }
            if (str[i+1].equals("9")) {
                colonnabox[cnt] = 9;
                cnt++;
            }
            if (str[i+1].equals("A")) {
                colonnabox[cnt] = 10;
                cnt++;
            }
            if (str[i+1].equals("B")) {
                colonnabox[cnt] = 11;
                cnt++;
            }
            if (str[i+1].equals("C")) {
                colonnabox[cnt] = 12;
                cnt++;
            }
            if (str[i+1].equals("D")) {
                colonnabox[cnt] = 13;
                cnt++;
            }
            if (str[i+1].equals("E")) {
                colonnabox[cnt] = 14;
                cnt++;
            }
            if (str[i+1].equals("F")) {
                colonnabox[cnt] = 15;
                cnt++;
            }

            //System.out.print(  s_box[ (rigabox[c-1]) ][ (colonnabox[cnt - 1]) ]  );


             stringa[count] = (s_box[(rigabox[c-1])][(colonnabox[cnt-1])]);
            System.out.print(stringa[count]);
            count++;

        }
      return stringa;
    }




    public void stampa_tabella_esadecimali_16_Shift(String[] str){

        System.out.println("\n\n");

        System.out.println("\t\t"+str[0]+" "+str[4]+" "+str[8] +" "+str[12] );
        System.out.println("\t\t"+str[1]+" "+str[5]+" "+str[9] +" "+str[13] +"   <-shift di 1");
        System.out.println("\t\t"+str[2]+" "+str[6]+" "+str[10]+" "+str[14] +"   <-shift di 2");
        System.out.println("\t\t"+str[3]+" "+str[7]+" "+str[11]+" "+str[15] +"   <-shift di 3");

        System.out.println();
    }


    public void stampa_tabella_esadecimali_Shift(String[] str){

        System.out.println("\n\n");

        System.out.println("\t\t"+str[0]+str[1]+" "+str[8]+str[9]+" "+str[16]+str[17]+" "+str[24]+str[25] );
        System.out.println("\t\t"+str[2]+str[3]+" "+str[10]+str[11]+" "+str[18]+str[19] +" "+str[26]+str[27]+"   <-shift di 1");
        System.out.println("\t\t"+str[4]+str[5]+" "+str[12]+str[13]+" "+str[20]+str[21]+" "+str[28]+str[29] +"   <-shift di 2");
        System.out.println("\t\t"+str[6]+str[7]+" "+str[14]+str[15]+" "+str[22]+str[23]+" "+str[30] +str[31]+"   <-shift di 3");

        System.out.println();
    }



    public void stampa_tabella_esadecimali_16(String[] str){

        System.out.println("\n\n");

        System.out.println("\t\t"+str[0]+" "+str[4]+" "+str[8]+" "+str[12]);
        System.out.println("\t\t"+str[1]+" "+str[5]+" "+str[9]+" "+str[13]);
        System.out.println("\t\t"+str[2]+" "+str[6]+" "+str[10]+" "+str[14]);
        System.out.println("\t\t"+str[3]+" "+str[7]+" "+str[11]+" "+str[15]);

        System.out.println();
    }


    public int[] Mix_Columns(int[] numero){
        int[] intero = new int[128];
        int[] intero2 = new int[128];
        int[] intero3 = new int[128];
        int[] intero4 = new int[128];
        int[] num1 = new int[128];

        int[] result = new int[128];
        int[][] matrice  = new int[4][4];
        int c=1;
        int[] condizionale ={ 0, 0, 0, 1, 1, 0, 1, 1 }  ;  //1b

        // matrice_mix_collums
        int cnt1=0;
        int cnt2=8;
        for (int i=0; i<4; i++) {
           for (int j=0; j<4; j++) {

               System.out.print("riga "+ (j+1)+" , colonna "+ (i+1)+" ->  " );
              for (int k = cnt1; k < cnt2; k++) {
                 // matrice[j][i] = num[k];
                  System.out.print(numero[k]);
              }
              cnt1+=8;
              cnt2+=8;
               System.out.println();
          }
            System.out.println();
        }




         int conta=0;
        for (int s = 0; s < 128; s++) {
            if(s%8==0){
                      //  System.out.println(" ");
            }
            num1[s] = numero[conta];
            conta++;
            if(conta==32){
                conta=0;
            }
           // System.out.print(num1[s]);
        }
        System.out.println();


        int conta1=0;
        int conta2=8;
        System.out.println("\n________________________________________________________________\n\n\t\t-Colonna 1: "+"\n");
        for(int y=0; y<16; y++) {                //scorre la matrice mix collums per righe
            int[] inte = new int[128];



            if(y == 0 || y == 1 || y ==5 || y == 6|| y == 10 || y == 11|| y == 12|| y == 15) { //locazioni di 02 e 03 nella matrice
                System.out.print("\t-shift: ");

                   int cc=0;
                for (int a = conta1; a < conta2; a++) {

                    if (cc < 7) {
                        inte[a] = num1[a + 1];
                    } else {
                        inte[a] = 0;
                    }
                   cc++;
                    System.out.print(inte[a]);

                }





                // moltiplicazione per 02: shift a sinistra e, se il bit piu' significativo era 1, xor con 1B
                if (num1[conta1] == 1) {
                    int cnter=0;
                    System.out.print("\t-xor condizionale (1B->0001 1011):  ");
                    for (int b = conta1; b < conta2; b++) {
                        intero[b] = inte[b] ^ condizionale[cnter];
                        System.out.print(intero[b]);
                        cnter++;
                    }
                } else {
                    for (int b = conta1; b < conta2; b++) {
                        intero[b] = inte[b];
                    }
                }
                // moltiplicazione per 03: (02 * valore) xor valore
                if (y == 1 || y == 6 || y == 11 || y == 12) {
                    System.out.print("\t-per 03, xor con il valore:  ");
                    for (int f = conta1; f < conta2; f++) {
                        intero[f] = intero[f] ^ num1[f];
                        System.out.print(intero[f]);
                    }
                }
                System.out.println();
                conta1+=8;
                conta2+=8;

            }else{
                System.out.print("\t- per 01 ->                                             ");
                for (int g = conta1; g < conta2; g++) {

                    intero[g] = num1[g];
                    System.out.print(intero[g]);

                }
                System.out.println();
                conta1+=8;
                conta2+=8;
            }


            

            if ( y == 3){
                System.out.print("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t________\n\t-xor dei prodotti riga x colonna, valore 1:             ");
                for(int d=0; d< 8; d++) {
                    matrice[0][0] = intero[d] ^ intero[d+8] ^ intero[d+16] ^ intero[d+24];   //da 0 a 31 ,     1-32
                    result[d] = intero[d] ^ intero[d+8] ^ intero[d+16] ^ intero[d+24];
                    System.out.print(matrice[0][0] );
                }
                System.out.println("\n");
            }

            if ( y == 7){
                System.out.print("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t________\n\t-xor dei prodotti riga x colonna, valore 2:             ");
                for(int d=0; d< 8; d++) {
                    matrice[1][0] = intero[d+32]^ intero[d+40]^intero[d+48]^intero[d+56];   //da 32 a 63//    -64
                    result[d+8]= intero[d+32]^ intero[d+40]^intero[d+48]^intero[d+56];
                    System.out.print(matrice[1][0] );
                }
                System.out.println("\n");
            }






            if ( y == 11){
                System.out.print("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t________\n\t-xor dei prodotti riga x colonna, valore 3:             ");
                for(int d=0; d< 8; d++) {
                    matrice[2][0] = intero[d+64] ^ intero[d+72] ^ intero[d+80] ^ intero[d+88];   //da 32 a 63    -64
                    result[d+16] = intero[d+64] ^ intero[d+72] ^ intero[d+80] ^ intero[d+88];
                    System.out.print(matrice[2][0] );
                }
                System.out.println("\n");
            }


            if (y == 15){
                System.out.print("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t________\n\t-xor dei prodotti riga x colonna, valore 4:             ");
                for(int d=0; d< 8; d++) {
                    matrice[3][0] = intero[d+96] ^ intero[d+104] ^intero[d+112] ^intero[d+120];   //da 32 a 63    -64
                    result[d+24] =  intero[d+96] ^ intero[d+104] ^intero[d+112] ^intero[d+120];
                    System.out.print(matrice[3][0] );
                }
                System.out.println();
            }

        }











        int[] num2 = new int[128];
        int contatore=32;
        for (int s = 0; s < 128; s++) {  // seconda colonna
            if(s%8==0){
                //  System.out.println(" ");
            }
            num2[s] = numero[contatore];
            contatore++;
            if(contatore==64){
                contatore=32;
            }
            // System.out.print(num1[s]);
        }
        System.out.println();


        int con1=0;
        int con2=8;
        System.out.println("\n________________________________________________________________\n\n\t\t-Colonna 2: "+"\n");
        for(int y=0; y<16; y++) {                //scorre la matrice mix collums per righe
            int[] inte = new int[128];

            if(y == 0 || y == 1 || y ==5 || y == 6|| y==10 ||y == 11|| y == 12|| y == 15) { //locazioni di 02 e 03 nella matrice
                System.out.print("\t-shift: ");

                int cc=0;
                for (int a = con1; a < con2; a++) {

                    if (cc < 7) {
                        inte[a] = num2[a + 1];
                    } else {
                        inte[a] = 0;
                    }
                    cc++;
                    System.out.print(inte[a]);

                }





                // moltiplicazione per 02: shift a sinistra e, se il bit piu' significativo era 1, xor con 1B
                if (num2[con1] == 1) {
                    int cnter=0;
                    System.out.print("\t-xor condizionale (1B->0001 1011):  ");
                    for (int b = con1; b < con2; b++) {
                        intero2[b] = inte[b] ^ condizionale[cnter];
                        System.out.print(intero2[b]);
                        cnter++;
                    }
                } else {
                    for (int b = con1; b < con2; b++) {
                        intero2[b] = inte[b];
                    }
                }
                // moltiplicazione per 03: (02 * valore) xor valore
                if (y == 1 || y == 6 || y == 11 || y == 12) {
                    System.out.print("\t-per 03, xor con il valore:  ");
                    for (int f = con1; f < con2; f++) {
                        intero2[f] = intero2[f] ^ num2[f];
                        System.out.print(intero2[f]);
                    }
                }
                System.out.println();
                con1+=8;
                con2+=8;

            }else{
                System.out.print("\t- per 01 ->                                             ");
                for (int g = con1; g < con2; g++) {

                    intero2[g] = num2[g];
                    System.out.print(intero2[g]);

                }
                System.out.println();
                con1+=8;
                con2+=8;
            }




            if ( y == 3){
                System.out.print("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t________\n\t-xor dei prodotti riga x colonna, valore 1:             ");
                for(int d=0; d< 8; d++) {
                    matrice[0][1] = intero2[d] ^ intero2[d+8] ^ intero2[d+16] ^ intero2[d+24];   //da 0 a 31 ,     1-32
                    result[d+32] = intero2[d] ^ intero2[d+8] ^ intero2[d+16] ^ intero2[d+24];
                    System.out.print(result[d+32] );
                }
                System.out.println("\n");
            }



            if ( y == 7){
                System.out.print("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t________\n\t-xor dei prodotti  riga x  colonna, valore 2:           ");
                for(int d=0; d< 8; d++) {
                    matrice[1][1] = intero2[d+32] ^ intero2[d+40] ^ intero2[d+48] ^ intero2[d+56];   //da 32 a 63//    -64
                    result[d+40]= intero2[d+32] ^ intero2[d+40] ^ intero2[d+48] ^ intero2[d+56];
                    System.out.print(result[d+40]);
                }
                System.out.println("\n");
            }


            if ( y == 11){
                System.out.print("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t________\n\t-xor dei prodotti  riga x  colonna, valore 3:           ");
                for(int d=0; d< 8; d++) {
                    matrice[2][1] = intero2[d+64] ^ intero2[d+72] ^ intero2[d+80] ^ intero2[d+88];   //da 32 a 63    -64
                    result[d+48] = intero2[d+64] ^ intero2[d+72] ^ intero2[d+80] ^ intero2[d+88];
                    System.out.print(result[d+48] );
                }
                System.out.println("\n");
            }


            if (y == 15){
                System.out.print("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t________\n\t-xor dei prodotti  riga x  colonna, valore 4:           ");
                for(int d=0; d< 8; d++) {
                    matrice[3][1] = intero2[d+96] ^ intero2[d+104] ^intero2[d+112] ^ intero2[d+120];   //da 32 a 63    -64
                    result[d+56] =  intero2[d+96] ^ intero2[d+104] ^intero2[d+112] ^ intero2[d+120];
                    System.out.print(result[d+56] );
                }
                System.out.println();
            }
        }











        int[] num3 = new int[128];
        int contat=64;
        for (int s = 0; s < 128; s++) {  // terza colonna da 64 a 96
            if(s%8==0){
                //  System.out.println(" ");
            }
            num3[s] = numero[contat];
            contat++;
            if(contat==96){
                contat=64;
            }
            // System.out.print(num1[s]);
        }
        System.out.println();

        int cn1=0;
        int cn2=8;
        System.out.println("\n________________________________________________________________\n\n\t\t-Colonna 3: "+"\n");
        for(int y=0; y<16; y++) {                //scorre la matrice mix collums per righe
            int[] inte = new int[128];

            if(y == 0 || y == 1 || y ==5 || y == 6|| y==10 ||y == 11|| y == 12|| y == 15) { //locazioni di 02 e 03 nella matrice
                System.out.print("\t-shift: ");

                int cc=0;
                for (int a = cn1; a < cn2; a++) {

                    if (cc < 7) {
                        inte[a] = num3[a + 1];
                    } else {
                        inte[a] = 0;
                    }
                    cc++;
                    System.out.print(inte[a]);

                }





                // moltiplicazione per 02: shift a sinistra e, se il bit piu' significativo era 1, xor con 1B
                if (num3[cn1] == 1) {
                    int cnter=0;
                    System.out.print("\t-xor condizionale (1B->0001 1011):  ");
                    for (int b = cn1; b < cn2; b++) {
                        intero3[b] = inte[b] ^ condizionale[cnter];
                        System.out.print(intero3[b]);
                        cnter++;
                    }
                } else {
                    for (int b = cn1; b < cn2; b++) {
                        intero3[b] = inte[b];
                    }
                }
                // moltiplicazione per 03: (02 * valore) xor valore
                if (y == 1 || y == 6 || y == 11 || y == 12) {
                    System.out.print("\t-per 03, xor con il valore:  ");
                    for (int f = cn1; f < cn2; f++) {
                        intero3[f] = intero3[f] ^ num3[f];
                        System.out.print(intero3[f]);
                    }
                }
                System.out.println();
                cn1+=8;
                cn2+=8;

            }else{
                System.out.print("\t- per 01 ->                                             ");
                for (int g = cn1; g < cn2; g++) {

                    intero3[g] = num3[g];
                    System.out.print(intero3[g]);

                }
                System.out.println();
                cn1+=8;
                cn2+=8;
            }




            if ( y == 3){
                System.out.print("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t________\n\t-xor dei prodotti riga x colonna, valore 1:             ");
                for(int d=0; d< 8; d++) {
                    matrice[0][2] = intero3[d] ^ intero3[d+8] ^ intero3[d+16] ^ intero3[d+24];   //da 0 a 31 ,     1-32
                    result[d+64] = intero3[d] ^ intero3[d+8] ^ intero3[d+16] ^ intero3[d+24];
                    System.out.print( result[d+64] );
                }
                System.out.println("\n");
            }

            if ( y == 7){
                System.out.print("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t________\n\t-xor dei prodotti riga x colonna, valore 2:             ");
                for(int d=0; d< 8; d++) {
                    matrice[1][2] = intero3[d+32] ^ intero3[d+40] ^ intero3[d+48] ^ intero3[d+56];   //da 32 a 63//    -64
                    result[d+72]= intero3[d+32] ^ intero3[d+40] ^ intero3[d+48] ^ intero3[d+56];
                    System.out.print( result[d+72] );
                }
                System.out.println("\n");
            }


            if ( y == 11){
                System.out.print("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t________\n\t-xor dei prodotti riga x colonna, valore 3:             ");
                for(int d=0; d< 8; d++) {
                    matrice[2][2] = intero3[d+64] ^ intero3[d+72] ^ intero3[d+80] ^ intero3[d+88];   //da 32 a 63    -64
                    result[d+80] = intero3[d+64] ^ intero3[d+72] ^ intero3[d+80] ^ intero3[d+88];
                    System.out.print(result[d+80] );
                }
                System.out.println("\n");
            }


            if (y == 15){
                System.out.print("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t________\n\t-xor dei prodotti riga x colonna, valore 4:             ");
                for(int d=0; d< 8; d++) {
                    matrice[3][2] = intero3[d+96] ^ intero3[d+104] ^intero2[d+112] ^ intero2[d+120];   //da 32 a 63    -64
                    result[d+88] =  intero3[d+96] ^ intero3[d+104] ^intero3[d+112] ^ intero3[d+120];
                    System.out.print(result[d+88]  );
                }
                System.out.println();
            }
        }




























        int[] num4 = new int[128];
        int contatt=96;
        for (int s = 0; s < 128; s++) {  // terza colonna da 64 a 96
            if(s%8==0){
                //  System.out.println(" ");
            }
            num4[s] = numero[contatt];
            contatt++;
            if(contatt==128){
                contatt=96;
            }
            // System.out.print(num1[s]);
        }
        System.out.println();

        int cntr1=0;
        int cntr2=8;
        System.out.println("\n________________________________________________________________\n\n\t\t-Colonna 4: "+"\n");
        for(int y=0; y<16; y++) {                //scorre la matrice mix collums per righe
            int[] inte = new int[128];

            if(y == 0 || y == 1 || y ==5 || y == 6|| y==10 || y == 11|| y == 12|| y == 15) { //locazioni di 02 e 03 nella matrice
                System.out.print("\t-shift: ");

                int cc=0;
                for (int a = cntr1; a < cntr2; a++) {

                    if (cc < 7) {
                        inte[a] = num4[a + 1];
                    } else {
                        inte[a] = 0;
                    }
                    cc++;
                    System.out.print(inte[a]);

                }





                // moltiplicazione per 02: shift a sinistra e, se il bit piu' significativo era 1, xor con 1B
                if (num4[cntr1] == 1) {
                    int cnter=0;
                    System.out.print("\t-xor condizionale (1B->0001 1011):  ");
                    for (int b = cntr1; b < cntr2; b++) {
                        intero4[b] = inte[b] ^ condizionale[cnter];
                        System.out.print(intero4[b]);
                        cnter++;
                    }
                } else {
                    for (int b = cntr1; b < cntr2; b++) {
                        intero4[b] = inte[b];
                    }
                }
                // moltiplicazione per 03: (02 * valore) xor valore
                if (y == 1 || y == 6 || y == 11 || y == 12) {
                    System.out.print("\t-per 03, xor con il valore:  ");
                    for (int f = cntr1; f < cntr2; f++) {
                        intero4[f] = intero4[f] ^ num4[f];
                        System.out.print(intero4[f]);
                    }
                }
                System.out.println();
                cntr1+=8;
                cntr2+=8;

            }else{
                System.out.print("\t- per 01 ->                                             ");
                for (int g = cntr1; g < cntr2; g++) {

                    intero4[g] = num4[g];
                    System.out.print(intero4[g]);

                }
                System.out.println();
                cntr1+=8;
                cntr2+=8;
            }




            if ( y == 3){
                System.out.print("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t________\n\t-xor dei prodotti prima x colonna, valore 1:            ");
                for(int d=0; d< 8; d++) {
                    matrice[0][3] = intero4[d] ^ intero4[d+8] ^ intero4[d+16] ^ intero4[d+24];   //da 0 a 31 ,     1-32
                    result[d+96] = intero4[d] ^ intero4[d+8] ^ intero4[d+16] ^ intero4[d+24];
                    System.out.print( result[d+96] );
                }
                System.out.println("\n");
            }

            if ( y == 7){
                System.out.print("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t________\n\t-xor dei prodotti riga x colonna, valore 2:             ");
                for(int d=0; d< 8; d++) {
                    matrice[1][3] = intero4[d+32] ^ intero4[d+40] ^ intero4[d+48] ^ intero4[d+56];   //da 32 a 63//    -64
                    result[d+104]= intero4[d+32] ^ intero4[d+40] ^ intero4[d+48] ^ intero4[d+56];
                    System.out.print( result[d+104] );
                }
                System.out.println("\n");
            }


            if ( y == 11){
                System.out.print("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t________\n\t-xor dei prodotti riga x colonna, valore 3:             ");
                for(int d=0; d< 8; d++) {
                    matrice[2][3] = intero4[d+64] ^ intero4[d+72] ^ intero4[d+80] ^ intero4[d+88];   //da 32 a 63    -64
                    result[d+112] = intero4[d+64] ^ intero4[d+72] ^ intero4[d+80] ^ intero4[d+88];
                    System.out.print(result[d+112] );
                }
                System.out.println("\n");
            }


            if (y == 15){
                System.out.print("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t________\n\t-xor dei prodotti riga x colonna, valore 4:             ");
                for(int d=0; d< 8; d++) {
                    matrice[3][3] = intero4[d+96] ^ intero4[d+104] ^intero4[d+112] ^ intero4[d+120];   //da 32 a 63    -64
                    result[d+120] =  intero4[d+96] ^ intero4[d+104] ^intero4[d+112] ^ intero4[d+120];
                    System.out.print(result[d+120]);
                }
                System.out.println();
            }
        }

        System.out.println("\n");
        return result;
    }


      public String[] compatta_w(String[] str){
        String[] stringa = new String[16];
          String[][] s = new String[4][4];


        for(int i=0; i<16; i++){
            stringa[i] = str[i];
        }


      return stringa;
    }



    // moltiplicazione di due byte nel campo GF(2^8) dell'AES (polinomio x^8 + x^4 + x^3 + x + 1, cioe' 1B)
    private int gf_mul(int a, int b){
        int prodotto = 0;
        for (int i = 0; i < 8; i++) {
            if ((b & 1) == 1) prodotto ^= a;
            boolean riporto = (a & 0x80) != 0;
            a = (a << 1) & 0xFF;
            if (riporto) a ^= 0x1B;
            b >>= 1;
        }
        return prodotto;
    }

    // Mix Columns inversa: ogni colonna viene moltiplicata per la matrice inversa
    //   0E 0B 0D 09
    //   09 0E 0B 0D
    //   0D 09 0E 0B
    //   0B 0D 09 0E
    public int[] inv_Mix_Columns(int[] numero){
        int[][] matrice = { {14, 11, 13, 9}, {9, 14, 11, 13}, {13, 9, 14, 11}, {11, 13, 9, 14} };
        int[] byte_stato = new int[16];
        for (int i = 0; i < 16; i++) {
            int v = 0;
            for (int k = 0; k < 8; k++) v = v * 2 + numero[i * 8 + k];
            byte_stato[i] = v;
        }
        int[] result = new int[129];
        result[128] = 128;   //come negli altri array: nell'ultima locazione il numero di bit
        System.out.println("\n\t-matrice inversa:  0E 0B 0D 09 | 09 0E 0B 0D | 0D 09 0E 0B | 0B 0D 09 0E\n");
        for (int c = 0; c < 4; c++) {
            System.out.print("\t\t-Colonna " + (c + 1) + ":  ");
            for (int r = 0; r < 4; r++) {
                int v = 0;
                for (int k = 0; k < 4; k++) v ^= gf_mul(matrice[r][k], byte_stato[c * 4 + k]);
                System.out.printf("%02X ", v);
                for (int b = 0; b < 8; b++) result[(c * 4 + r) * 8 + b] = (v >> (7 - b)) & 1;
            }
            System.out.println();
        }
        return result;
    }


    public String[] inv_Shift_Rows(String[] str){
        System.out.print("\n___________________________________________________________________\n\n\t-Shift Rows Inversa:  ");
        String[] stringa = new String[32];

        stringa[0] = str[0]; // 0-1  8-9  16-17  24-25
        stringa[1] = str[1];

        stringa[8] = str[8]; //riga 1 = riga 1
        stringa[9] = str[9];

        stringa[16] = str[16];
        stringa[17] = str[17];

        stringa[24] = str[24];
        stringa[25] = str[25];


        stringa[2] = str[26];// riga 2: shift 1-byte
        stringa[3] = str[27]; // 2-3  10-11  18-19  26-27

        stringa[10] = str[2];
        stringa[11] = str[3];

        stringa[18] = str[10];
        stringa[19] = str[11];

        stringa[26] = str[18];
        stringa[27] = str[19];




        stringa[4] = str[20];    // 4-5  12-13  20-21  28-29   riga 3: shift 2-byte
        stringa[5] = str[21];

        stringa[12] = str[28];
        stringa[13] = str[29];

        stringa[20] = str[4];
        stringa[21] = str[5];

        stringa[28] = str[12];
        stringa[29] = str[13];



        stringa[6] = str[14];    // 6-7  14-15  22-23  30-31   riga 4: shift 3-byte
        stringa[7] = str[15];

        stringa[14] = str[22];
        stringa[15] = str[23];

        stringa[22] = str[30];
        stringa[23] = str[31];

        stringa[30] = str[6];
        stringa[31] = str[7];

        for(int i=0; i<32; i++){
            System.out.print(stringa[i]);
        }

        return stringa;
    }


    public String[] Shift_Rows(String[] str){
        System.out.print("\n___________________________________________________________________\n\n\t-Shift Rows:  ");
        String[] stringa = new String[16];

        stringa[0] = str[0];               // 0 4 8 12
        stringa[4] = str[4]; //riga 1
        stringa[8] = str[8];
        stringa[12] = str[12];

        stringa[1] = str[5];              // 1 5 9 13
        stringa[5] = str[9]; //riga 2: shift 1-byte
        stringa[9] = str[13];
        stringa[13] = str[1];

        stringa[2] = str[10];              //2 6 10 14
        stringa[6] = str[14];//riga 3: shift 2-byte
        stringa[10] = str[2];
        stringa[14] = str[6];

        stringa[3] = str[15];              //3 7 11 15
        stringa[7] = str[3];//riga 4: shift 3-byte
        stringa[11] = str[7];
        stringa[15] = str[11];

    for(int i=0; i<16; i++){
        System.out.print(stringa[i]);
    }

        return stringa;
    }


    public int[] xor_primaw_xor_4colonna_xor_rcon(int[] num_colonna4, int[] num_bit_chiave, int count){
        int[] intero = new int[32];

    if (count==0) {
        for (int i = 0; i < 32; i++) {
           intero[i] = num_colonna4[i] ^ num_bit_chiave[i] ^ Rcon_1[i];
           System.out.println(num_colonna4[i] + "^" + num_bit_chiave[i] + "^" + Rcon_1[i] + " = " + intero[i]);
        }
    }
        if (count==1) {
            for (int i = 0; i < 32; i++) {
                intero[i] = num_colonna4[i] ^ num_bit_chiave[i] ^ Rcon_2[i];
                System.out.println(num_colonna4[i] + "^" + num_bit_chiave[i] + "^" + Rcon_2[i] + " = " + intero[i]);
            }
        }
        if (count==2) {
            for (int i = 0; i < 32; i++) {
                intero[i] = num_colonna4[i] ^ num_bit_chiave[i] ^ Rcon_3[i];
                System.out.println(num_colonna4[i] + "^" + num_bit_chiave[i] + "^" + Rcon_3[i] + " = " + intero[i]);
            }
        }
        if (count==3) {
            for (int i = 0; i < 32; i++) {
                intero[i] = num_colonna4[i] ^ num_bit_chiave[i] ^ Rcon_4[i];
                System.out.println(num_colonna4[i] + "^" + num_bit_chiave[i] + "^" + Rcon_4[i] + " = " + intero[i]);
            }
        }
        if (count==4) {
            for (int i = 0; i < 32; i++) {
                intero[i] = num_colonna4[i] ^ num_bit_chiave[i] ^ Rcon_5[i];
                System.out.println(num_colonna4[i] + "^" + num_bit_chiave[i] + "^" + Rcon_5[i] + " = " + intero[i]);
            }
        }
        if (count==5) {
            for (int i = 0; i < 32; i++) {
                intero[i] = num_colonna4[i] ^ num_bit_chiave[i] ^ Rcon_6[i];
                System.out.println(num_colonna4[i] + "^" + num_bit_chiave[i] + "^" + Rcon_6[i] + " = " + intero[i]);
            }
        }
        if (count==6) {
            for (int i = 0; i < 32; i++) {
                intero[i] = num_colonna4[i] ^ num_bit_chiave[i] ^ Rcon_7[i];
                System.out.println(num_colonna4[i] + "^" + num_bit_chiave[i] + "^" + Rcon_7[i] + " = " + intero[i]);
            }
        }
        if (count==7) {
            for (int i = 0; i < 32; i++) {
                intero[i] = num_colonna4[i] ^ num_bit_chiave[i] ^ Rcon_8[i];
                System.out.println(num_colonna4[i] + "^" + num_bit_chiave[i] + "^" + Rcon_8[i] + " = " + intero[i]);
            }
        }
        if (count==8) {
            for (int i = 0; i < 32; i++) {
                intero[i] = num_colonna4[i] ^ num_bit_chiave[i] ^ Rcon_9[i];
                System.out.println(num_colonna4[i] + "^" + num_bit_chiave[i] + "^" + Rcon_9[i] + " = " + intero[i]);
            }
        }
        if (count==9) {
            for (int i = 0; i < 32; i++) {
                intero[i] = num_colonna4[i] ^ num_bit_chiave[i] ^ Rcon_10[i];
                System.out.println(num_colonna4[i] + "^" + num_bit_chiave[i] + "^" + Rcon_10[i] + " = " + intero[i]);
            }
        }


        return intero;
    }

    public String[] estrai_colonna_4_dopo_s_box(String[] str){
        String[] stringa = new String[4];
        System.out.println();


            stringa[0] = str[24] + str [25];
            stringa[1] = str[26] + str [27];
            stringa[2] = str[28] + str [29];
            stringa[3] = str[30] + str [31];

        for(int i=0; i<4; i++) {
            System.out.print(" "+stringa[i]);

        }

        System.out.println();

        return stringa;
    }






    public void stampa_tabella_esadecimali(String[] str){

        System.out.println("");

        System.out.println("\t\t"+str[0]+ str[1]+" "+str[8]+str[9]+" "+str[16]+str[17]+" "+str[24]+str[25]);
        System.out.println("\t\t"+str[2]+ str[3]+" "+str[10]+str[11]+" "+str[18]+str[19]+" "+str[26]+str[27]);
        System.out.println("\t\t"+str[4]+ str[5]+" "+str[12]+str[13]+" "+str[20]+str[21]+" "+str[28]+str[29]);
        System.out.println("\t\t"+str[6]+ str[7]+" "+str[14]+str[15]+" "+str[22]+str[23]+" "+str[30]+str[31]);

        System.out.println();
    }

    public void inseriscimessagio(){
        System.out.print("\n\tInserisci il messaggio (da 1 a 16 lettere minuscole): ");

        messaggio_iniziale = leggi_testo("messaggio", "[a-z]{1,16}", "servono da 1 a 16 lettere minuscole (a-z), senza spazi");
        //System.out.print(messaggio_iniziale);
    }

    public void inserisci_messaggio_esadecimale(){

        System.out.print("\n\tInserisci il testo cifrato (32 cifre esadecimali): ");

        messaggio_iniziale_esadecimale = leggi_testo("testo cifrato", "[0-9A-Fa-f]{32}", "servono esattamente 32 cifre esadecimali (0-9, A-F)").toUpperCase();



    }

    public String[] convert_str_in_str_array(String str){
        String[] s = new String[str.length()];


        for(int i=0; i<str.length(); i++){
            s[i] = str.substring(i,i+1);
        }

        return s;
    }

    public String[] converti_in_esadecimale(int[] number) {
       // System.out.println(number[number.length - 1]); numero di bit
        String[] stringa = new String[number.length ];
        int c = 0;
        for (int i = 0; i < number.length - 1; i += 4) {
            if ( number[i] == 0 &&
                    number[i + 1] == 0 &&
                    number[i + 2] == 0 &&
                    number[i + 3] == 0) {
                stringa[c] = String.valueOf(0);
                c++;
            }

            if (number[i] == 0 &&
                    number[i + 1] == 0 &&
                    number[i + 2] == 0 &&
                    number[i + 3] == 1) {
                stringa[c] = String.valueOf(1);
                c++;
            }
            if (number[i] == 0 &&
                    number[i + 1] == 0 &&
                    number[i + 2] == 1 &&
                    number[i + 3] == 0) {
                stringa[c] = String.valueOf(2);
                c++;
            }
            if (number[i] == 0 &&
                    number[i + 1] == 0 &&
                    number[i + 2] == 1 &&
                    number[i + 3] == 1) {
                stringa[c] = String.valueOf(3);
                c++;
            }

            if (number[i] == 0 &&
                    number[i + 1] == 1 &&
                    number[i + 2] == 0 &&
                    number[i + 3] == 0) {
                stringa[c] = String.valueOf(4);
                c++;
            }
            if (number[i] == 0 &&
                    number[i + 1] == 1 &&
                    number[i + 2] == 0 &&
                    number[i + 3] == 1) {
                stringa[c] = String.valueOf(5);
                c++;
            }
            if (number[i] == 0 &&
                    number[i + 1] == 1 &&
                    number[i + 2] == 1 &&
                    number[i + 3] == 0) {
                stringa[c] = String.valueOf(6);
                c++;
            }
            if (number[i] == 0 &&
                    number[i + 1] == 1 &&
                    number[i + 2] == 1 &&
                    number[i + 3] == 1) {
                stringa[c] = String.valueOf(7);
                c++;
            }
            if (number[i] == 1 &&
                    number[i + 1] == 0 &&
                    number[i + 2] == 0 &&
                    number[i + 3] == 0) {
                stringa[c] = String.valueOf(8);
                c++;
            }
            if (number[i] == 1 &&
                    number[i + 1] == 0 &&
                    number[i + 2] == 0 &&
                    number[i + 3] == 1) {
                stringa[c] = String.valueOf(9);
                c++;
            }
            if (number[i] == 1 &&
                    number[i + 1] == 0 &&
                    number[i + 2] == 1 &&
                    number[i + 3] == 0) {
                stringa[c] = "A";
                c++;
            }
            if (number[i] == 1 &&
                    number[i + 1] == 0 &&
                    number[i + 2] == 1 &&
                    number[i + 3] == 1) {
                stringa[c] = "B";
                c++;
            }
            if (number[i] == 1 &&
                    number[i + 1] == 1 &&
                    number[i + 2] == 0 &&
                    number[i + 3] == 0) {
                stringa[c] = "C";
                c++;
            }
            if (number[i] == 1 &&
                    number[i + 1] == 1 &&
                    number[i + 2] == 0 &&
                    number[i + 3] == 1) {
                stringa[c] = "D";
                c++;
            }
            if (number[i] == 1 &&
                    number[i + 1] == 1 &&
                    number[i + 2] == 1 &&
                    number[i + 3] == 0) {
                stringa[c] = "E";
                c++;
            }
            if (number[i] == 1 &&
                    number[i + 1] == 1 &&
                    number[i + 2] == 1 &&
                    number[i + 3] == 1) {
                stringa[c] = "F";
                c++;
            }







        }

    for(int a=0; a < 32; a++) {
        if(a % 2 == 0) { System.out.print(" "); }
       System.out.print(stringa[a]);
        }
        System.out.println("\n");


        return stringa;
    }



    public int[] converti_in_bit(String nome){

        int value = nome.length()*8+1;
        int [] messaggio_in_bit = new int[value];
        String[] alfabeto = new String[26];
        int[][] convertibinary = new int[26][8];


        alfabeto[0] = "a";
        alfabeto[1] = "b";
        alfabeto[2] = "c";
        alfabeto[3] = "d";
        alfabeto[4] = "e";
        alfabeto[5] = "f";
        alfabeto[6] = "g";
        alfabeto[7] = "h";
        alfabeto[8] = "i";
        alfabeto[9] = "j";
        alfabeto[10] = "k";
        alfabeto[11] = "l";
        alfabeto[12] = "m";
        alfabeto[13] = "n";
        alfabeto[14] = "o";
        alfabeto[15] = "p";
        alfabeto[16] = "q";
        alfabeto[17] = "r";
        alfabeto[18] = "s";
        alfabeto[19] = "t";
        alfabeto[20] = "u";
        alfabeto[21] = "v";
        alfabeto[22] = "w";
        alfabeto[23] = "x";
        alfabeto[24] = "y";
        alfabeto[25] = "z";


        int i, j, h;
        int c = 0;
        String[] Nome = new String[nome.length()];


        for (i=0 ; i< nome.length(); i++){
            Nome[i] = nome.substring( i ,i+1);
        }

        System.out.print("\t________\n\t");

        for (i=0 ; i< Nome.length; i++){

            if (Nome[i].equals(alfabeto[0])){    //lettera  a

convertibinary[0][0]  = 0;
convertibinary[0][1]  = 1;
convertibinary[0][2]  = 1;
convertibinary[0][3]  = 0;
convertibinary[0][4]  = 0;
convertibinary[0][5]  = 0;
convertibinary[0][6]  = 0;
convertibinary[0][7]  = 1;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[0][j]);
                    messaggio_in_bit[c] = convertibinary[0][j];
                    c++;
                }
                System.out.print("\n\t");
            }


            if (Nome[i].equals(alfabeto[1])){    //lettera  b

convertibinary[1][0]  = 0;
convertibinary[1][1]  = 1;
convertibinary[1][2]  = 1;
convertibinary[1][3]  = 0;
convertibinary[1][4]  = 0;
convertibinary[1][5]  = 0;
convertibinary[1][6]  = 1;
convertibinary[1][7]  = 0;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[1][j]);
                    messaggio_in_bit[c] = convertibinary[1][j];
                    c++;
                }
                System.out.print("\n\t");
            }




            if (Nome[i].equals(alfabeto[2])){    //lettera  c

convertibinary[2][0] = 0;
convertibinary[2][1] = 1;
convertibinary[2][2] = 1;
convertibinary[2][3] = 0;
convertibinary[2][5] = 0;
convertibinary[2][6] = 1;
convertibinary[2][7] = 1;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[2][j]);
                    messaggio_in_bit[c] = convertibinary[2][j];
                    c++;
                }
                System.out.print("\n\t");
            }


            if (Nome[i].equals(alfabeto[3])){    //lettera  d

convertibinary[3][0]  = 0;
convertibinary[3][1]  = 1;
convertibinary[3][2]  = 1;
convertibinary[3][3]  = 0;
convertibinary[3][4]  = 0;
convertibinary[3][5]  = 1;
convertibinary[3][6]  = 0;
convertibinary[3][7]  = 0;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[3][j]);
                    messaggio_in_bit[c] = convertibinary[3][j];
                    c++;
                }
                System.out.print("\n\t");
            }


            if (Nome[i].equals(alfabeto[4])){    //lettera  e

convertibinary[4][0]  = 0;
convertibinary[4][1]  = 1;
convertibinary[4][2]  = 1;
convertibinary[4][3]  = 0;
convertibinary[4][4]  = 0;
convertibinary[4][5]  = 1;
convertibinary[4][6]  = 0;
convertibinary[4][7]  = 1;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[4][j]);
                    messaggio_in_bit[c] = convertibinary[4][j];
                    c++;
                }
                System.out.print("\n\t");
            }


            if (Nome[i].equals(alfabeto[5])){    //lettera  f

convertibinary[5][0]  = 0;
convertibinary[5][1]  = 1;
convertibinary[5][2]  = 1;
convertibinary[5][3]  = 0;
convertibinary[5][4]  = 0;
convertibinary[5][5]  = 1;
convertibinary[5][6]  = 1;
convertibinary[5][7] = 0;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[5][j]);
                    messaggio_in_bit[c] = convertibinary[5][j];
                    c++;
                }
                System.out.print("\n\t");
            }

            if (Nome[i].equals(alfabeto[6])){    //lettera  g

convertibinary[6][0]  = 0;
convertibinary[6][1]  = 1;
convertibinary[6][2]  = 1;
convertibinary[6][3]  = 0;
convertibinary[6][4]  = 0;
convertibinary[6][5]  = 1;
convertibinary[6][6]  = 1;
convertibinary[6][7] = 1;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[6][j]);
                    messaggio_in_bit[c] = convertibinary[6][j];
                    c++;
                }
                System.out.print("\n\t");
            }

            if (Nome[i].equals(alfabeto[7])){    //lettera  h

convertibinary[7][0]  = 0;
convertibinary[7][1]  = 1;
convertibinary[7][2]  = 1;
convertibinary[7][3]  = 0;
convertibinary[7][4]  = 1;
convertibinary[7][5]  = 0;
convertibinary[7][6]  = 0;
convertibinary[7][7]  = 0;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[7][j]);
                    messaggio_in_bit[c] = convertibinary[7][j];
                    c++;
                }
                System.out.print("\n\t");
            }

            if (Nome[i].equals(alfabeto[8])){    //lettera  i

convertibinary[8][0]  = 0;
convertibinary[8][1]  = 1;
convertibinary[8][2]  = 1;
convertibinary[8][3]  = 0;
convertibinary[8][4]  = 1;
convertibinary[8][5]  = 0;
convertibinary[8][6]  = 0;
convertibinary[8][7]  = 1;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[8][j]);
                    messaggio_in_bit[c] = convertibinary[8][j];
                    c++;
                }
                System.out.print("\n\t");
            }





            if (Nome[i].equals(alfabeto[9])){    //lettera  j

convertibinary[9][0]  = 0;
convertibinary[9][1]  = 1;
convertibinary[9][2]  = 1;
convertibinary[9][3]  = 0;
convertibinary[9][4]  = 1;
convertibinary[9][5]  = 0;
convertibinary[9][6]  = 1;
convertibinary[9][7]  = 0;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[9][j]);
                    messaggio_in_bit[c] = convertibinary[9][j];
                    c++;
                }
                System.out.print("\n\t");
            }


            if (Nome[i].equals(alfabeto[10])){    //lettera  k

convertibinary[10][0]  = 0;
convertibinary[10][1]  = 1;
convertibinary[10][2]  = 1;
convertibinary[10][3]  = 0;
convertibinary[10][4]  = 1;
convertibinary[10][5]  = 0;
convertibinary[10][6]  = 1;
convertibinary[10][7]  = 1;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[10][j]);
                    messaggio_in_bit[c] = convertibinary[10][j];
                    c++;
                }
                System.out.print("\n\t");
            }



            if (Nome[i].equals(alfabeto[11])){    //lettera  l

convertibinary[11][0]  = 0;
convertibinary[11][1]  = 1;
convertibinary[11][2]  = 1;
convertibinary[11][3]  = 0;
convertibinary[11][4]  = 1;
convertibinary[11][5]  = 1;
convertibinary[11][6]  = 0;
convertibinary[11][7]  = 0;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[11][j]);
                    messaggio_in_bit[c] = convertibinary[11][j];
                    c++;
                }
                System.out.print("\n\t");
            }



            if (Nome[i].equals(alfabeto[12])){    //lettera  m

convertibinary[12][0]  = 0;
convertibinary[12][1]  = 1;
convertibinary[12][2]  = 1;
convertibinary[12][3]  = 0;
convertibinary[12][4]  = 1;
convertibinary[12][5]  = 1;
convertibinary[12][6]  = 0;
convertibinary[12][7]  = 1;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[12][j]);
                    messaggio_in_bit[c] = convertibinary[12][j];
                    c++;
                }
                System.out.print("\n\t");
            }


            if (Nome[i].equals(alfabeto[13])){    //lettera  n

convertibinary[13][0]  = 0;
convertibinary[13][1]  = 1;
convertibinary[13][2]  = 1;
convertibinary[13][3]  = 0;
convertibinary[13][4]  = 1;
convertibinary[13][5]  = 1;
convertibinary[13][6]  = 1;
convertibinary[13][7]  = 0;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[13][j]);

                    messaggio_in_bit[c] = convertibinary[13][j];

                    c++;
                }
                System.out.print("\n\t");
            }


            if (Nome[i].equals(alfabeto[14])){    //lettera  o

convertibinary[14][0]  = 0;
convertibinary[14][1]  = 1;
convertibinary[14][2]  = 1;
convertibinary[14][3]  = 0;
convertibinary[14][4]  = 1;
convertibinary[14][5]  = 1;
convertibinary[14][6]  = 1;
convertibinary[14][7]  = 1;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[14][j]);
                    messaggio_in_bit[c] = convertibinary[14][j];
                    c++;
                }
                System.out.print("\n\t");
            }









            if (Nome[i].equals(alfabeto[15])){    //lettera  p

convertibinary[15][0]  = 0;
convertibinary[15][1]  = 1;
convertibinary[15][2]  = 1;
convertibinary[15][3]  = 1;
convertibinary[15][4]  = 0;
convertibinary[15][5]  = 0;
convertibinary[15][6]  = 0;
convertibinary[15][7]  = 0;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[15][j]);
                    messaggio_in_bit[c] = convertibinary[15][j];
                    c++;
                }
                System.out.print("\n\t");
            }



            if (Nome[i].equals(alfabeto[16])){    //lettera  q

convertibinary[16][0]  = 0;
convertibinary[16][1]  = 1;
convertibinary[16][2]  = 1;
convertibinary[16][3]  = 1;
convertibinary[16][4]  = 0;
convertibinary[16][5]  = 0;
convertibinary[16][6]  = 0;
convertibinary[16][7]  = 1;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[16][j]);
                    messaggio_in_bit[c] = convertibinary[16][j];
                    c++;
                }
                System.out.print("\n\t");
            }

            if (Nome[i].equals(alfabeto[17])){    //lettera  r

convertibinary[17][0]  = 0;//,1,1,1,0,0,1,0;
convertibinary[17][1]  = 1;
convertibinary[17][2]  = 1;
convertibinary[17][3]  = 1;
convertibinary[17][4]  = 0;
convertibinary[17][5]  = 0;
convertibinary[17][6]  = 1;
convertibinary[17][7]  = 0;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[17][j]);
                    messaggio_in_bit[c] = convertibinary[17][j];
                    c++;
                }
                System.out.print("\n\t");
            }


            if (Nome[i].equals(alfabeto[18])){    //lettera  s

convertibinary[18][0] = 0;
convertibinary[18][1]  = 1;
convertibinary[18][2]  = 1;
convertibinary[18][3]  = 1;
convertibinary[18][4]  = 0;
convertibinary[18][5]  = 0;
convertibinary[18][6] = 1;
convertibinary[18][7]  = 1;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[18][j]);
                    messaggio_in_bit[c] = convertibinary[18][j];
                    c++;
                }
                System.out.print("\n\t");
            }





            if (Nome[i].equals(alfabeto[19])){    //lettera  t

convertibinary[19][0]  = 0;
convertibinary[19][1] = 1;
convertibinary[19][2] = 1;
convertibinary[19][3] = 1;
convertibinary[19][4] = 0;
convertibinary[19][5] = 1;
convertibinary[19][6] = 0;
convertibinary[19][7] = 0;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[19][j]);
                    messaggio_in_bit[c] = convertibinary[19][j];
                    c++;
                }
                System.out.print("\n\t");
            }


            if (Nome[i].equals(alfabeto[20])){    //lettera  u

convertibinary[20][0]  = 0;
convertibinary[20][1]  = 1;
convertibinary[20][2]  = 1;
convertibinary[20][3]  = 1;
convertibinary[20][4]  = 0;
convertibinary[20][5]  = 1;
convertibinary[20][6]  = 0;
convertibinary[20][7]  = 1;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[20][j]);
                    messaggio_in_bit[c] = convertibinary[20][j];
                    c++;
                }
                System.out.print("\n\t");
            }

            if (Nome[i].equals(alfabeto[21])){    //lettera  v

convertibinary[21][0]  = 0;
convertibinary[21][1]  = 1;
convertibinary[21][2]  = 1;
convertibinary[21][3]  = 1;
convertibinary[21][4]  = 0;
convertibinary[21][5]  = 1;
convertibinary[21][6]  = 1;
convertibinary[21][7]  = 0;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[21][j]);
                    messaggio_in_bit[c] = convertibinary[21][j];
                    c++;
                }
                System.out.print("\n\t");
            }

            if (Nome[i].equals(alfabeto[22])){    //lettera  w

convertibinary[22][0]  = 0;
convertibinary[22][1]  = 1;
convertibinary[22][2]  = 1;
convertibinary[22][3]  = 1;
convertibinary[22][4]  = 0;
convertibinary[22][5]  = 1;
convertibinary[22][6]  = 1;
convertibinary[22][7]  = 1;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[22][j]);
                    messaggio_in_bit[c] = convertibinary[22][j];
                    c++;
                }
                System.out.print("\n\t");
            }


            if (Nome[i].equals(alfabeto[23])){    //lettera  x

convertibinary[23][0]  = 0;
convertibinary[23][1]  = 1;
convertibinary[23][2]  = 1;
convertibinary[23][3]  = 1;
convertibinary[23][4]  = 1;
convertibinary[23][5]  = 0;
convertibinary[23][6]  = 0;
convertibinary[23][7]  = 0;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[23][j]);
                    messaggio_in_bit[c] = convertibinary[23][j];
                    c++;
                }
                System.out.print("\n\t");
            }


            if (Nome[i].equals(alfabeto[24])){    //lettera y

convertibinary[24][0]  = 0;
convertibinary[24][1]  = 1;
convertibinary[24][2]  = 1;
convertibinary[24][3]  = 1;
convertibinary[24][4]  = 1;
convertibinary[24][5]  = 0;
convertibinary[24][6] = 0;
convertibinary[24][7]  = 1;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[24][j]);
                    messaggio_in_bit[c] = convertibinary[24][j];
                    c++;
                }
                System.out.print("\n\t");
            }


            if (Nome[i].equals(alfabeto[25])){    //lettera z

convertibinary[25][0]  = 0;
convertibinary[25][1]  = 1;
convertibinary[25][2]  = 1;
convertibinary[25][3]  = 1;
convertibinary[25][4]  = 1;
convertibinary[25][5]  = 0;
convertibinary[25][6]  = 1;
convertibinary[25][7]  = 0;

                for(j = 0; j < 8; j++){
                    System.out.print(convertibinary[25][j]);
                    messaggio_in_bit[c] = convertibinary[25][j];
                    c++;
                }
                System.out.print("\n\t");
            }

        }

        System.out.print("________\n\t-"+ c + " bit\n");

       // messaggio_in_bit[c] = c;
        for(int d = 0; d < messaggio_in_bit.length ; d++){
           if (d < messaggio_in_bit.length-1){  System.out.print(messaggio_in_bit[d]);                 }
           //if(d == messaggio_in_bit.length-1){   System.out.println("\tn-bit = "+messaggio_in_bit[d]); }
        }

        return messaggio_in_bit ;
    }


   //legge il testo cifrato (32 cifre esadecimali) dal file testo_cifrato.txt
   //spazi e a capo vengono ignorati; restituisce false se il file manca o non e' valido
   public boolean leggi_da_file_messaggio(){
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_TESTO_CIFRATO))) {
            int c;
            while ((c = br.read()) != -1) {
                if (!Character.isWhitespace(c)) sb.append((char) c);
            }
        } catch (java.io.IOException e) {
            System.out.println("\n\t-ERRORE: file " + FILE_TESTO_CIFRATO + " non trovato.");
            System.out.println("\t-Cifra prima un messaggio (scelta 1): il testo cifrato viene salvato automaticamente.");
            return false;
        }
        String testo = sb.toString();
        if (!testo.matches("[0-9A-Fa-f]{32}")) {
            System.out.println("\n\t-ERRORE: " + FILE_TESTO_CIFRATO + " deve contenere esattamente 32 cifre esadecimali (ne contiene " + testo.length() + " caratteri).");
            System.out.println("\t-Cifra prima un messaggio (scelta 1): il testo cifrato viene salvato automaticamente.");
            return false;
        }
        messaggio_iniziale_esadecimale = testo.toUpperCase();
        System.out.println("\n\t-Testo cifrato letto da " + FILE_TESTO_CIFRATO + ": " + messaggio_iniziale_esadecimale);
        return true;
   }



    public String[] da_binario_a_lettera(int[] num){
        int count = 0;
        String[] str = new String[num.length/8];
        System.out.println("\t-il messaggio decifrato è: ");
        for(int i=0; i<128; i+=8) {
            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 0 &&
                    num[i+4] == 0 &&
                    num[i+5] == 0 &&
                    num[i+6] == 0 &&
                    num[i+7] == 1)        {  str[count] = "a";
                System.out.print( str[count]); }

            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 0 &&
                    num[i+4] == 0 &&
                    num[i+5] == 0 &&
                    num[i+6] == 1 &&
                    num[i+7] == 0)        {  str[count] = "b";
                System.out.print( str[count]); }

            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 0 &&
                    num[i+4] == 0 &&
                    num[i+5] == 0 &&
                    num[i+6] == 1 &&
                    num[i+7] == 1)        {  str[count] = "c";
                System.out.print(str[count]); }


            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 0 &&
                    num[i+4] == 0 &&
                    num[i+5] == 1 &&
                    num[i+6] == 0 &&
                    num[i+7] == 0)        {  str[count] = "d";
                System.out.print(str[count]); }


            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 0 &&
                    num[i+4] == 0 &&
                    num[i+5] == 1 &&
                    num[i+6] == 0 &&
                    num[i+7] == 1)        {  str[count] = "e";
                System.out.print(str[count]); }

            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 0 &&
                    num[i+4] == 0 &&
                    num[i+5] == 1 &&
                    num[i+6] == 1 &&
                    num[i+7] == 0)        {  str[count] = "f";
                System.out.print(str[count]); }

            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 0 &&
                    num[i+4] == 0 &&
                    num[i+5] == 1 &&
                    num[i+6] == 1 &&
                    num[i+7] == 1)        {  str[count] = "g";
                System.out.print(str[count]); }

            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 0 &&
                    num[i+4] == 1 &&
                    num[i+5] == 0 &&
                    num[i+6] == 0 &&
                    num[i+7] == 0)        {  str[count] = "h";
                System.out.print(str[count]); }

            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 0 &&
                    num[i+4] == 1 &&
                    num[i+5] == 0 &&
                    num[i+6] == 0 &&
                    num[i+7] == 1)        {  str[count] = "i";
                System.out.print(str[count]); }

            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 0 &&
                    num[i+4] == 1 &&
                    num[i+5] == 0 &&
                    num[i+6] == 1 &&
                    num[i+7] == 0)        {  str[count] = "j";
                System.out.print(str[count]); }

            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 0 &&
                    num[i+4] == 1 &&
                    num[i+5] == 0 &&
                    num[i+6] == 1 &&
                    num[i+7] == 1)        {  str[count] = "k";
                System.out.print(str[count]); }

            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 0 &&
                    num[i+4] == 1 &&
                    num[i+5] == 1 &&
                    num[i+6] == 0 &&
                    num[i+7] == 0)        {  str[count] = "l";
                System.out.print(str[count]); }

            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 0 &&
                    num[i+4] == 1 &&
                    num[i+5] == 1 &&
                    num[i+6] == 0 &&
                    num[i+7] == 1)        {  str[count] = "m";
                System.out.print(str[count]); }

            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 0 &&
                    num[i+4] == 1 &&
                    num[i+5] == 1 &&
                    num[i+6] == 1 &&
                    num[i+7] == 0)        {  str[count] = "n";
                System.out.print(str[count]);}

            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 0 &&
                    num[i+4] == 1 &&
                    num[i+5] == 1 &&
                    num[i+6] == 1 &&
                    num[i+7] == 1)        {  str[count] = "o";
                System.out.print(str[count]);}

            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 1 &&
                    num[i+4] == 0 &&
                    num[i+5] == 0 &&
                    num[i+6] == 0 &&
                    num[i+7] == 0)        {  str[count] = "p";
                System.out.print(str[count]); }

            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 1 &&
                    num[i+4] == 0 &&
                    num[i+5] == 0 &&
                    num[i+6] == 0 &&
                    num[i+7] == 1)        {  str[count] = "q";
                System.out.print(str[count]); }

            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 1 &&
                    num[i+4] == 0 &&
                    num[i+5] == 0 &&
                    num[i+6] == 1 &&
                    num[i+7] == 0)        {  str[count] = "r";
                System.out.print(str[count]); }

            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 1 &&
                    num[i+4] == 0 &&
                    num[i+5] == 0 &&
                    num[i+6] == 1 &&
                    num[i+7] == 1)        {  str[count] = "s";
                System.out.print(str[count]); }

            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 1 &&
                    num[i+4] == 0 &&
                    num[i+5] == 1 &&
                    num[i+6] == 0 &&
                    num[i+7] == 0)        {  str[count] = "t";
                System.out.print(str[count]); }

            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 1 &&
                    num[i+4] == 0 &&
                    num[i+5] == 1 &&
                    num[i+6] == 0 &&
                    num[i+7] == 1)        {  str[count] = "u";
                System.out.print(str[count]); }

            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 1 &&
                    num[i+4] == 0 &&
                    num[i+5] == 1 &&
                    num[i+6] == 1 &&
                    num[i+7] == 0)        {  str[count] = "v";
                System.out.print(str[count]); }

            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 1 &&
                    num[i+4] == 0 &&
                    num[i+5] == 1 &&
                    num[i+6] == 1 &&
                    num[i+7] == 1)        {  str[count] = "w";
                System.out.print(str[count]); }

            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 1 &&
                    num[i+4] == 1 &&
                    num[i+5] == 0 &&
                    num[i+6] == 0 &&
                    num[i+7] == 0)        {  str[count] = "x";
                System.out.print(str[count]); }

            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 1 &&
                    num[i+4] == 1 &&
                    num[i+5] == 0 &&
                    num[i+6] == 0 &&
                    num[i+7] == 1)        {  str[count] = "y";
                System.out.print(str[count]);}

            if(num[i]   == 0 &&
                    num[i+1] == 1 &&
                    num[i+2] == 1 &&
                    num[i+3] == 1 &&
                    num[i+4] == 1 &&
                    num[i+5] == 0 &&
                    num[i+6] == 1 &&
                    num[i+7] == 0){  str[count] = "z";
                System.out.print(str[count]); }


            count++;


        }
        System.out.println("\n\n\n________________________________\n\n\n");
        return str;
    }





    /* ---------------- funzioni di supporto per l'input e l'output ---------------- */

    //legge il prossimo input e lo richiede finche' non rispetta la regola (espressione regolare)
    public String leggi_testo(String nome, String regola, String messaggio_errore){
        while (true) {
            if (!scanner.hasNext()) { System.out.println("\n\t-Input terminato."); System.exit(0); }
            String testo = scanner.next();
            if (testo.matches(regola)) return testo;
            System.out.print("\n\t-ERRORE: " + messaggio_errore + ". Riprova.\n\t-" + nome + ": ");
        }
    }

    //legge la scelta del menu (1, 2 o 3)
    public int leggi_scelta(){
        String scelta = leggi_testo("scelta", "[123]", "digitare 1, 2 o 3");
        return Integer.parseInt(scelta);
    }

    //se il messaggio e' piu' corto di 16 lettere, il blocco da 128 bit viene completato con bit a 0
    public int[] completa_blocco(int[] bit){
        int[] blocco = new int[129];
        for (int i = 0; i < bit.length - 1 && i < 128; i++) blocco[i] = bit[i];
        blocco[128] = 128;   //nell'ultima locazione il numero di bit
        return blocco;
    }

    //stampa il risultato finale della cifratura, pronto da copiare per la decifratura
    public void stampa_testo_cifrato(String[] esadecimale){
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 32; i++) sb.append(esadecimale[i]);
        System.out.println("\n\n==================================================================");
        System.out.println("  TESTO CIFRATO (esadecimale): " + sb);
        try (java.io.PrintWriter pw = new java.io.PrintWriter(FILE_TESTO_CIFRATO)) {
            pw.println(sb);
            System.out.println("\n  Salvato in " + FILE_TESTO_CIFRATO + ": per decifrarlo scegli 2 e inserisci la stessa chiave.");
        } catch (java.io.IOException e) {
            System.out.println("\n  ATTENZIONE: impossibile scrivere " + FILE_TESTO_CIFRATO + ".");
        }
        System.out.println("==================================================================\n");
    }

    //stampa il messaggio decifrato completo (i byte a 0 di riempimento vengono ignorati)
    public void stampa_messaggio_decifrato(int[] bit){
        StringBuilder sb = new StringBuilder();
        boolean non_lettere = false;
        for (int i = 0; i < 128; i += 8) {
            int v = 0;
            for (int k = 0; k < 8; k++) v = v * 2 + bit[i + k];
            if (v >= 'a' && v <= 'z') sb.append((char) v);
            else if (v != 0) { sb.append('?'); non_lettere = true; }
        }
        System.out.println("\n\n==================================================================");
        System.out.println("  MESSAGGIO DECIFRATO: " + sb);
        if (non_lettere) System.out.println("\n  ATTENZIONE: il risultato non e' testo valido: chiave sbagliata\n  oppure testo cifrato non corretto.");
        System.out.println("==================================================================\n");
    }
}




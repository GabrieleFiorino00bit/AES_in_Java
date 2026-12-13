
import java.lang.*;
import java.util.Scanner;
import static java.lang.System.exit;


public class Aes {



    public static void main(String[] args) {

        int scelta = 4;

        Start start = new Start();

        System.out.println("\n\t\t\t\tAES\n");

            do {
                System.out.println("\n\n\t\t\tSi prega di fare la propria scelta:");
                System.out.print("\t\t\t_______________________________\n\t\t\t\tdigitare 1 per cifrare:"
                        + "\n\t\t\t\tdigitare 2 per decifrare " + "\n\t\t\t\tdigitare 3 per uscire\n\t\t\t_______________________________\n\n\t\t\t\t\t-");
                scelta = start.leggi_scelta();
                System.out.println();
                switch (scelta) {

                    case 1: {
                        int conta_w_1 =4;
                        int w_2 = 7;

                        start.inseriscimessagio();
                        start.inseriscichiave();


                        int value = start.messaggio_iniziale.length() * 8 + 1; //+1 perchè nll'ultima locazione verra conservato il numero di bit

                        int[] bit_messaggio = new int[value];
                        System.out.println("\n\tMessaggio: " + start.messaggio_iniziale);
                        bit_messaggio = start.completa_blocco(start.converti_in_bit(start.messaggio_iniziale));
                        System.out.println("\n");

                        int value_chiave = start.chiave_iniziale.length() * 8 + 1;
                        int[] bit_chiave = new int[value_chiave];
                        System.out.println("____________________________________________________________________________\n");
                        System.out.println("\n\tChiave: " + start.chiave_iniziale);
                        bit_chiave = start.converti_in_bit(start.chiave_iniziale);


                        start.messaggio_esadecimale = new String[(bit_messaggio[bit_messaggio.length - 1]) / 4];
                        System.out.println("\n____________________________________________________________________\n\n");
                        System.out.print("\tMessaggio: ");
                        start.messaggio_esadecimale = start.converti_in_esadecimale(bit_messaggio);
                        start.stampa_tabella_esadecimali(start.messaggio_esadecimale);


                        start.chiave_esadecimale = new String[bit_chiave.length / 4];
                        System.out.println("\n____________________________________________________________________\n\n");
                        System.out.print("\tChiave:    ");
                        start.chiave_esadecimale = start.converti_in_esadecimale(bit_chiave);
                        System.out.print("\n");
                        start.stampa_tabella_esadecimali(start.chiave_esadecimale);
                        System.out.println("\n__________________________________________________\n");
                        System.out.println("\tEspansione chiave: ");


                        int[] chiavi_delle_fasi = new int[1280];
                        chiavi_delle_fasi = espansione_chiave(bit_chiave, start);


                        System.out.println("\n____________________________________________________________________\n\n");
                        System.out.print("\n\t-FASE: 0\n\n\t-XOR Add Round Key:  w0-w3 ");
                        int[] bit_state = new int[128];
                        for (int i = 0; i < 128; i++) {
                            bit_state[i] = start.xor(bit_messaggio[i], bit_chiave[i]);
                        }
                        System.out.print("\n\n\n\t-");

                       String[] stato1 = new String[32];
                        stato1 = start.converti_in_esadecimale(bit_state);
                        start.stampa_tabella_esadecimali(stato1);

                        String[] temp = new String[stato1.length];
                        for (int y = 0; y < stato1.length; y++) {

                            temp[y] = stato1[y];
                        }


                        for (int fase = 0; fase < 10; fase++) {
                            System.out.println("\n_________________________________________________________\n\n\t\t-FASE: "+(fase+1));
                            int conta_w_fase = (128 * fase); // fino a 1280

                            String[] stato2 = new String[temp.length];
                            stato2 = start.Substitute_bytes(temp);
                            start.stampa_tabella_esadecimali_16(stato2);


                            String[] stato3 = new String[16];
                            stato3 = start.Shift_Rows(stato2);
                            start.stampa_tabella_esadecimali_16_Shift(stato3);


                            int[] stato3_binario = new int[128];
                            String[] stato4_esadecimale = new String[16];
                            int[] stato4_binario = new int[128];

                            if(fase != 9) {
                                stato3_binario = start.esadecimale_to_binario(stato3);
                                System.out.print("\n\t-Mix Collums: ");
                                stato4_binario = start.Mix_Columns(stato3_binario);
                                stato4_esadecimale = start.converti_in_esadecimale(stato4_binario);
                                start.stampa_tabella_esadecimali(stato4_esadecimale);
                            }else{
                                  stato3_binario = start.esadecimale_to_binario(stato3);
                                  for(int o=0; o<128; o++){
                                     stato4_binario[o] = stato3_binario[o];
                                  }
                                System.out.println("\n\t-Mix Collums: fase 10: NULL");
                            }


                            //  start.xor_chiave_di_fase();
                            int[] stato5 = new int[128];
                            String[] stato5_esadecimale = new String[32];
                            System.out.println("\n____________________________________________________________________\n\n");

                            System.out.print("\n\t-XOR Add Round Key:  w"+conta_w_1+"-w"+w_2+" ");
                            for (int i = 0; i < 128; i++) {
                                stato5[i] = start.xor(stato4_binario[i], chiavi_delle_fasi[i+conta_w_fase]);
                            }
                            conta_w_1 +=4;
                            w_2 += 4;
                            stato5_esadecimale = start.converti_in_esadecimale(stato5);
                            start.stampa_tabella_esadecimali(stato5_esadecimale);
                            for (int i = 0; i < 32; i++) {
                                temp[i] = stato5_esadecimale[i];
                            }
                        }


                        start.stampa_testo_cifrato(temp);
                        break;
                }


                    case 2: {
                        int conta_w_1 =4;
                        int w_2 = 7;

                        //start.inseriscimessagio();
                        if (!start.leggi_da_file_messaggio()) break;   //testo cifrato letto da testo_cifrato.txt
                        start.inseriscichiave();

                        String[] temp_m = new String[31];
                        int value = start.messaggio_iniziale_esadecimale.length() * 4 + 1; //+1 perchè nll'ultima locazione verra conservato il numero di bit
                        int[] bit_messaggio = new int[value];
                        System.out.println("\n\tMessaggio: " + start.messaggio_iniziale_esadecimale);
                        temp_m = start.convert_str_in_str_array(start.messaggio_iniziale_esadecimale);
                        bit_messaggio = start.esadecimale_to_binario_32_prova(temp_m);

                        int value_chiave = start.chiave_iniziale.length() * 8 + 1;
                        int[] bit_chiave = new int[value_chiave];
                        System.out.println("____________________________________________________________________________\n");
                        System.out.println("\n\tChiave: " + start.chiave_iniziale);

                        bit_chiave = start.converti_in_bit(start.chiave_iniziale);


                        start.messaggio_esadecimale = new String[(bit_messaggio[bit_messaggio.length - 1]) / 4];
                        System.out.println("\n____________________________________________________________________\n\n");
                        System.out.print("\tMessaggio: ");
                        start.messaggio_esadecimale = start.converti_in_esadecimale(bit_messaggio);
                        start.stampa_tabella_esadecimali(start.messaggio_esadecimale);


                        start.chiave_esadecimale = new String[bit_chiave.length / 4];
                        System.out.println("\n____________________________________________________________________\n\n");
                        System.out.print("\tChiave:    ");
                        start.chiave_esadecimale = start.converti_in_esadecimale(bit_chiave);
                        System.out.print("\n");
                        start.stampa_tabella_esadecimali(start.chiave_esadecimale);



                        System.out.println("\n__________________________________________________\n");
                        System.out.println("Espansione chiave: ");


                        int[] chiavi_delle_fasi = new int[1408];
                        int[] temp_chiavi_fasi = new int[1280];
                        temp_chiavi_fasi = espansione_chiave(bit_chiave, start);
                        chiavi_delle_fasi = posiziona(temp_chiavi_fasi, bit_chiave, start);



                        System.out.println("\n____________________________________________________________________\n\n");
                        System.out.print("\n\t-FASE: 0\n\n\t-XOR Add Round Key:  w0-w3 ");
                        int[] bit_state = new int[128];

                        for (int i = 0; i < 128; i++) {
                            bit_state[i] = start.xor(bit_messaggio[i], chiavi_delle_fasi[i]);
                        }

                        System.out.print("\n\n\n\t-");

                        String[] stato1 = new String[32];
                        stato1 = start.converti_in_esadecimale(bit_state);
                        start.stampa_tabella_esadecimali(stato1);




                        String[] temp = new String[32];
                        String[] result_esadecimale = new String[32];
                        for (int y = 0; y < 32; y++) {
                            temp[y] = stato1[y];
                        }








                        int conta_w = 128;
                        for (int fase = 0; fase < 10; fase++) {

                            System.out.println("\n\t\t-FASE: "+(fase+1));
                            int conta_w_fase = (128 * (fase + 1)); //la chiave della fase 0 (w40-w43) e' gia' stata usata nello XOR iniziale


                            String[] stato2 = new String[32];
                            stato2 = start.inv_Shift_Rows(temp);
                            start.stampa_tabella_esadecimali_Shift(stato2);


                            String[] stato3 = new String[16];
                            int[] stato3_binario = new int[128];

                            stato3 = start.inv_Substitute_bytes(stato2);
                            start.stampa_tabella_esadecimali_16(stato3);
                            /*for(int i=0; i<16; i++) {
                                System.out.println(stato3[i]);
                            }*/

                            stato3_binario = start.esadecimale_to_binario_32(stato3);

                            int[] stato4_binario = new int[128];
                            String[] stato4_esadecimale = new String[16];

                            System.out.println("\n\t-XOR Add Round Key:  w"+conta_w_1+"-w"+w_2+" ");
                            System.out.print("-State :              ");
                            for (int i = 0; i < 128; i++) {
                                System.out.print(stato3_binario[i]);
                            }
                            System.out.print("\n- chiave di fase["+(fase+1) +"]: ");
                            for (int i = 0; i < 128; i++) {
                                System.out.print(chiavi_delle_fasi[i+conta_w_fase]);
                            }
                            System.out.println("-xor               ");
                            for (int i = 0; i < 128; i++) {
                                stato4_binario[i] = start.xor(stato3_binario[i], chiavi_delle_fasi[i+conta_w_fase]);
                            }
                            System.out.println();
                            conta_w_1 +=4;
                            w_2 += 4;
                            stato4_esadecimale = start.converti_in_esadecimale(stato4_binario);
                            start.stampa_tabella_esadecimali(stato4_esadecimale);



                            int[] stato5_binario = new int[128];
                            String[] stato5_esadecimale = new String[32];
                            if(fase != 9) {

                                System.out.print("\n\t-Mix Collums inversa: ");
                                stato5_binario = start.inv_Mix_Columns(stato4_binario);
                                stato5_esadecimale = start.converti_in_esadecimale(stato5_binario);
                                start.stampa_tabella_esadecimali(stato5_esadecimale);

                                for (int i = 0; i < 32; i++) {
                                    temp[i] = stato5_esadecimale[i];
                                }
                            }else{

                                for (int i = 0; i < 32; i++) {
                                    result_esadecimale[i] = stato4_esadecimale[i];
                                }
                                System.out.println("\n\t-Mix Collums: fase 10: NULL");
                            }

                        }


                        int[] result = new int[128];

                        result = start.esadecimale_to_binario_32_prova(result_esadecimale);
                        start.da_binario_a_lettera(result);
                        start.stampa_messaggio_decifrato(result);


                        break;

                    }

                    case 3:{
                        System.out.println("\n\t\t-Grazie e arrivederci.\n\n");
                        exit(0);
                    }

                    default:
                        System.out.println("La scelta da lei inserita è errata");

                }
            } while (scelta >= 1 && scelta <= 4);



    }


    public static int[] posiziona( int[] num, int[] num_iniziale, Start start){
        int[] numero = new int[1408]; //1280 + 128
        int c = 1280;
        int[] w0 = new int[32];
        int[] w1 = new int[32];
        int[] w2 = new int[32];
        int[] w3 = new int[32];
        int[] w4 = new int[32];
        int[] w5 = new int[32];
        int[] w6 = new int[32];
        int[] w7 = new int[32];
        int[] w8 = new int[32];
        int[] w9 = new int[32];
        int[] w10 = new int[32];
        int[] w11 = new int[32];
        int[] w12 = new int[32];
        int[] w13 = new int[32];
        int[] w14 = new int[32];
        int[] w15 = new int[32];
        int[] w16 = new int[32];
        int[] w17 = new int[32];
        int[] w18 = new int[32];
        int[] w19 = new int[32];
        int[] w20 = new int[32];
        int[] w21 = new int[32];
        int[] w22 = new int[32];
        int[] w23 = new int[32];
        int[] w24 = new int[32];
        int[] w25 = new int[32];
        int[] w26 = new int[32];
        int[] w27 = new int[32];
        int[] w28 = new int[32];
        int[] w29 = new int[32];
        int[] w30= new int[32];
        int[] w31 = new int[32];
        int[] w32 = new int[32];
        int[] w33 = new int[32];
        int[] w34 = new int[32];
        int[] w35 = new int[32];
        int[] w36 = new int[32];
        int[] w37 = new int[32];
        int[] w38 = new int[32];
        int[] w39 = new int[32];
        int[] w40 = new int[32];
        int[] w41 = new int[32];
        int[] w42 = new int[32];
        int[] w43 = new int[32];



        int ctr = 32;
        int ct= 32;
        for(int i=0; i<32; i++){
            w0[i] = num_iniziale[i];
            w1[i] = num_iniziale[i+ct];
            w2[i] = num_iniziale[i+(ct*2)];
            w3[i] = num_iniziale[i+(ct*3)];
            w4[i] = num[i];
            w5[i] = num[i+ctr];
            w6[i] = num[i+(ctr*2)];
            w7[i] = num[i+(ctr*3)];
            w8[i] = num[i+(ctr*4)];
            w9[i] = num[i+(ctr*5)];
            w10[i] = num[i+(ctr*6)];
            w11[i] = num[i+(ctr*7)];
            w12[i] = num[i+(ctr*8)];
            w13[i] = num[i+(ctr*9)];
            w14[i] = num[i+(ctr*10)];
            w15[i] = num[i+(ctr*11)];
            w16[i] = num[i+(ctr*12)];
            w17[i] = num[i+(ctr*13)];
            w18[i] = num[i+(ctr*14)];
            w19[i] = num[i+(ctr*15)];
            w20[i] = num[i+(ctr*16)];
            w21[i] = num[i+(ctr*17)];
            w22[i] = num[i+(ctr*18)];
            w23[i] = num[i+(ctr*19)];
            w24[i] = num[i+(ctr*20)];
            w25[i] = num[i+(ctr*21)];
            w26[i] = num[i+(ctr*22)];
            w27[i] = num[i+(ctr*23)];
            w28[i] = num[i+(ctr*24)];
            w29[i] = num[i+(ctr*25)];
            w30[i] = num[i+(ctr*26)];
            w31[i] = num[i+(ctr*27)];
            w32[i] = num[i+(ctr*28)];
            w33[i] = num[i+(ctr*29)];
            w34[i] = num[i+(ctr*30)];
            w35[i] = num[i+(ctr*31)];
            w36[i] = num[i+(ctr*32)];
            w37[i] = num[i+(ctr*33)];
            w38[i] = num[i+(ctr*34)];
            w39[i] = num[i+(ctr*35)];
            w40[i] = num[i+(ctr*36)];
            w41[i] = num[i+(ctr*37)];
            w42[i] = num[i+(ctr*38)];
            w43[i] = num[i+(ctr*39)];
        }



        int[] temp = new int[128];
        String[] temp_s = new String[32];

        int r = 32;
        int t= 128;


        for(int e=0; e<32; e++){
            numero[e] = w40[e];
        }
        for(int e=0; e<32; e++) {
            numero[e+r] = w41[e];
        }
        r += 32;                       // 1
        for(int e=0; e<32; e++){
            numero[e+r] = w42[e];
        }
        r += 32;
        for(int e=0; e<32; e++) {
            numero[e+r] = w43[e];
        }
        for(int e=0; e<128; e++) {
           temp[e] = numero[e] ;
        }
        temp_s = start.converti_in_esadecimale(temp);
        System.out.print("\t\tw0 w1 w2 w3");
        start.stampa_tabella_esadecimali(temp_s);



        r+=32;
        for(int e=0; e<32; e++){
            numero[e+r] = w36[e];
        }
        r += 32;
        for(int e=0; e<32; e++) {
            numero[e+r] = w37[e];
        }
        r += 32;                       // 2
        for(int e=0; e<32; e++){
            numero[e+r] = w38[e];
        }
        r += 32;
        for(int e=0; e<32; e++) {
            numero[e+r] = w39[e];
        }
        for(int e=0; e<128; e++) {
            temp[e] = numero[e+t] ;
        }

        r+=32;
        temp_s = start.converti_in_esadecimale(temp);
        System.out.print("\t\tw4 w5 w6 w7");
        start.stampa_tabella_esadecimali(temp_s);



        for(int e=0; e<32; e++){
            numero[e+r] = w32[e];
        }
        r += 32;
        for(int e=0; e<32; e++) {
            numero[e+r] = w33[e];
        }
        r += 32;                       // 3
        for(int e=0; e<32; e++){
            numero[e+r] = w34[e];
        }
        r += 32;
        for(int e=0; e<32; e++) {
            numero[e+r] = w35[e];
        }
        r+=32;
        t+=128;
        for(int e=0; e<128; e++) {
            temp[e] = numero[e+t] ;
        }

        temp_s = start.converti_in_esadecimale(temp);
        System.out.print("\t\tw8 w9 w10 w11");
        start.stampa_tabella_esadecimali(temp_s);


        for(int e=0; e<32; e++){
            numero[e+r] = w28[e];
        }
        r += 32;
        for(int e=0; e<32; e++) {
            numero[e+r] = w29[e];
        }
        r += 32;                       // 4
        for(int e=0; e<32; e++){
            numero[e+r] = w30[e];
        }
        r += 32;
        for(int e=0; e<32; e++) {
            numero[e+r] = w31[e];
        }

        t+=128;
        for(int e=0; e<128; e++) {
            temp[e] = numero[e+t] ;
        }

        temp_s = start.converti_in_esadecimale(temp);
        System.out.print("\t\tw12 w13 w14 w15");
        start.stampa_tabella_esadecimali(temp_s);





         r+=32;
        for(int e=0; e<32; e++){
            numero[e+r] = w24[e];
        }

        r += 32;
        for(int e=0; e<32; e++) {
            numero[e+r] = w25[e];
        }
        r += 32;                       // 5
        for(int e=0; e<32; e++){
            numero[e+r] = w26[e];
        }
        r += 32;
        for(int e=0; e<32; e++) {
            numero[e+r] = w27[e];
        }
        t+=128;
        for(int e=0; e<128; e++) {
            temp[e] = numero[e+t] ;
        }
        temp_s = start.converti_in_esadecimale(temp);
        System.out.print("\t\tw16 w17 w18 w19");
        start.stampa_tabella_esadecimali(temp_s);


        r+=32;
        for(int e=0; e<32; e++){
            numero[e+r] = w20[e];
        }
        r += 32;
        for(int e=0; e<32; e++) {
            numero[e+r] = w21[e];
        }
        r += 32;                       // 6
        for(int e=0; e<32; e++){
            numero[e+r] = w22[e];
        }
        r += 32;
        for(int e=0; e<32; e++) {
            numero[e+r] = w23[e];
        }
        t+=128;
        r+=32;
        for(int e=0; e<128; e++) {
            temp[e] = numero[e+t] ;
        }
        temp_s = start.converti_in_esadecimale(temp);
        System.out.print("\t\tw20 w21 w22 w23");
        start.stampa_tabella_esadecimali(temp_s);




        for(int e=0; e<32; e++){
            numero[e+r] = w16[e];
        }
        r += 32;
        for(int e=0; e<32; e++) {
            numero[e+r] = w17[e];
        }
        r += 32;                       // 7
        for(int e=0; e<32; e++){
            numero[e+r] = w18[e];
        }
        r += 32;
        for(int e=0; e<32; e++) {
            numero[e+r] = w19[e];
        }
        t+=128;
        r+=32;
        for(int e=0; e<128; e++) {
            temp[e] = numero[e+t] ;
        }
        temp_s = start.converti_in_esadecimale(temp);
        System.out.print("\t\tw24 w25 w26 w27");
        start.stampa_tabella_esadecimali(temp_s);




        for(int e=0; e<32; e++){
            numero[e+r] = w12[e];
        }
        r += 32;
        for(int e=0; e<32; e++) {
            numero[e+r] = w13[e];
        }
        r += 32;                       // 8
        for(int e=0; e<32; e++){
            numero[e+r] = w14[e];
        }
        r += 32;
        for(int e=0; e<32; e++) {
            numero[e+r] = w15[e];
        }
        t+=128;
        r+=32;
        for(int e=0; e<128; e++) {
            temp[e] = numero[e+t] ;
        }
        temp_s = start.converti_in_esadecimale(temp);
        System.out.print("\t\tw28 w29 w30 w31");
        start.stampa_tabella_esadecimali(temp_s);



        for(int e=0; e<32; e++){
            numero[e+r] = w8[e];
        }
        r += 32;
        for(int e=0; e<32; e++) {
            numero[e+r] = w9[e];
        }
        r += 32;                       // 9
        for(int e=0; e<32; e++){
            numero[e+r] = w10[e];
        }
        r += 32;
        for(int e=0; e<32; e++) {
            numero[e+r] = w11[e];
        }
        t+=128;
        r+=32;
        for(int e=0; e<128; e++) {
            temp[e] = numero[e+t] ;
        }
        temp_s = start.converti_in_esadecimale(temp);
        System.out.print("\t\tw32 w33 w34 w35");
        start.stampa_tabella_esadecimali(temp_s);






        for(int e=0; e<32; e++){
            numero[e+r] = w4[e];
        }
        r += 32;
        for(int e=0; e<32; e++) {
            numero[e+r] = w5[e];
        }
        r += 32;                       // 9
        for(int e=0; e<32; e++){
            numero[e+r] = w6[e];
        }
        r += 32;
        for(int e=0; e<32; e++) {
            numero[e+r] = w7[e];
        }
        t+=128;
        r+=32;
        for(int e=0; e<128; e++) {
            temp[e] = numero[e+t] ;
        }
        temp_s = start.converti_in_esadecimale(temp);
        System.out.print("\t\tw36 w37 w38 w39");
        start.stampa_tabella_esadecimali(temp_s);


        for(int e=0; e<32; e++){
            numero[e+r] = w0[e];
        }
        r += 32;
        for(int e=0; e<32; e++) {
            numero[e+r] = w1[e];
        }
        r += 32;                       // 9
        for(int e=0; e<32; e++){
            numero[e+r] = w2[e];
        }
        r += 32;
        for(int e=0; e<32; e++) {
            numero[e+r] = w3[e];
        }
        t+=128;

        for(int e=0; e<128; e++) {
            temp[e] = numero[e+t];
        }

        temp_s = start.converti_in_esadecimale(temp);
        System.out.print("\t\tw40 w41 w42 w43");
        start.stampa_tabella_esadecimali(temp_s);



        System.out.println();



        return numero;
    }


   public static int[] inv_espansione_chiave(int[] bit_chiave, Start start){
       int[] funzione_g = new int[32];
       int[] w4 = new int[32];
       int[] w5 = new int[32];
       int[] w6 = new int[32];
       int[] w7 = new int[32];
       int[] ret_chiave = new int[1280];

       int ctr_key = 0;


       String[] temp_string = new String[32];
       int[] temp = new int[128];
       int[] temp_w0= new int[512];


       for (int i = 0; i < 32; i++) {
           temp_string[i] = start.chiave_esadecimale[i];
       }
       int conta_w = 0;
       int conta_nuova_w = 4;

       int conta_w0 = 4;
       int conta_w3 =7;

       for (int espansione = 0; espansione < 10; espansione++) {

           if(espansione==9){ //le ultime 4 w sono uguali alle precedenti
               String[] stringa = new String[32];
               for(int e=0; e<128; e++) {
                   ret_chiave[ctr_key] = temp[e];
                   ctr_key ++;
               }
               stringa = start.converti_in_esadecimale(temp);
               System.out.print("\n\t\tw40 w41 w42 w43");
               start.stampa_tabella_esadecimali(stringa);

               break;
           }



           System.out.println("\n\n\t\t-espansione n." + (espansione + 1) + "\n");
           String[] return_RotWord = new String[32];

           return_RotWord = start.RotWord(temp_string); //shift 4 colonna
           start.stampa_tabella_esadecimali(return_RotWord);


           String[] str = new String[32];
           String[] returnst = new String[32];

           str = start.inv_Substitute_bytes(return_RotWord);  //s_box per la colonna 4
           returnst = start.prepara_espansione(str, return_RotWord);  //chiave con l'ultima colonna dopo shift/s_box
           start.stampa_tabella_esadecimali(returnst);


           String[] string = new String[8];
           int[] string_bit = new int[100];
           string = start.estrai_colonna_4_dopo_s_box(returnst);  //string = 4 colonna dopo s_box
           string_bit = start.esadecimale_to_binario(string); //bit della colonna 4


           int ctr = 0;

           if(espansione==0) {
               System.out.println("w3(RotWord/SubWord) ^ w0 ^ Rcon[" + (espansione + 1) + "] = funzione g ");
               funzione_g = start.xor_primaw_xor_4colonna_xor_rcon(string_bit, bit_chiave, espansione);//funzione g
               System.out.print("\n-funzione g =      ");
           }else{
               System.out.println("w"+conta_w3+"(RotWord/SubWord) ^ w"+conta_w0+" ^ Rcon[" + (espansione + 1) + "] = ");
               funzione_g = start.xor_primaw_xor_4colonna_xor_rcon(string_bit, temp_w0, espansione);//funzione g
               System.out.print("\n-funzione g =      ");
               conta_w0 = conta_w0 + 4;
               conta_w3 = conta_w3 + 4;
           }
           for (int z = 0; z < 32; z++) {
               System.out.print(funzione_g[z]);
           }

           System.out.print("\n-        w" + conta_w + " =      ");
           for (int z = 0; z < 32; z++) {
               System.out.print(bit_chiave[z]);
           }

           System.out.print("\n- g xor w" + conta_w + "  = w" + conta_nuova_w + " = "); //w4
           for (int b = 0; b < 32; b++) {
               w4[b] = start.xor(funzione_g[b], bit_chiave[b]);
               temp_w0[b] = w4[b];
               temp[ctr] = w4[b];
               ret_chiave[ctr_key] = w4[b];
               ctr_key++;
               ctr++;
           }

           conta_w += 1;

           System.out.print("\n-        w" + conta_w + " =      ");
           for (int z = 0; z < 32; z++) {
               System.out.print(bit_chiave[z + 32]);
           }

           System.out.print("\n-w" + conta_nuova_w + "-xor w" + conta_w + "  = w" + (conta_nuova_w += 1) + " = "); //w5
           for (int b = 0; b < 32; b++) {
               w5[b] = start.xor(w4[b], bit_chiave[b + 32]);
               temp[ctr] = w5[b];
               ret_chiave[ctr_key] = w5[b];
               ctr_key++;
               ctr++;
           }
           conta_w += 1;
           System.out.print("\n-        w" + conta_w + " =      ");
           for (int z = 0; z < 32; z++) {
               System.out.print(bit_chiave[z + 64]);
           }

           System.out.print("\n-w" + conta_nuova_w + " xor w" + conta_w + "  = w" + (conta_nuova_w += 1) + " = "); //w6
           for (int b = 0; b < 32; b++) {
               w6[b] = start.xor(w5[b], bit_chiave[b + 64]);
               temp[ctr] = w6[b];
               ret_chiave[ctr_key] = w6[b];
               ctr_key++;
               ctr++;
           }

           conta_w += 1;

           System.out.print("\n-        w" + conta_w + " =      ");
           for (int z = 0; z < 32; z++) {
               System.out.print(bit_chiave[z + 96]);
           }
           System.out.print("\n-w" + conta_nuova_w + " xor w" + conta_w + "  = w" + (conta_nuova_w += 1) + " = "); //w7

           for (int b = 0; b < 32; b++) {
               w7[b] = start.xor(w6[b], bit_chiave[b + 96]);
               temp[ctr] = w7[b];
               ret_chiave[ctr_key] = w7[b];
               ctr_key++;
               ctr++;
           }



           System.out.println("\n");
           String[] chiave_1_esadecimale = new String[32];

           chiave_1_esadecimale = start.converti_in_esadecimale(temp);

           System.out.print("\n\t\tw" + (conta_nuova_w - 3) + " w" + (conta_nuova_w - 2) + " w" + (conta_nuova_w-1) + " w" + (conta_nuova_w));
           start.stampa_tabella_esadecimali(chiave_1_esadecimale);
           conta_nuova_w +=1;
           for (int t = 0; t < 32; t++) {
               temp_string[t] = chiave_1_esadecimale[t];
           }







       }

       return ret_chiave;
   }








    public static int[] espansione_chiave(int[] bit_chiave, Start start) {
        int[] funzione_g = new int[32];
        int[] w4 = new int[32];
        int[] w5 = new int[32];
        int[] w6 = new int[32];
        int[] w7 = new int[32];
        int[] ret_chiave = new int[1280];

        int ctr_key = 0;


        String[] temp_string = new String[32];
        int[] temp = new int[128];
        int[] temp_w0= new int[512];
        int[] temp_w1= new int[512];
        int[] temp_w2= new int[512];
        int[] temp_w3= new int[512];


        for (int i = 0; i < 32; i++) {
            temp_string[i] = start.chiave_esadecimale[i];
        }
        int conta_w = 0;
        int conta_nuova_w = 4;

        int conta_w0 = 4;
        int conta_w3 =7;

        for (int i = 0; i < 10; i++) {
            System.out.println("\n\n\t\t-espansione n." + (i + 1) + "\n");
            String[] str = new String[32];

            str = start.RotWord(temp_string); //shift 4 colonna
            start.stampa_tabella_esadecimali(str);


            String[] st = new String[32];
            String[] returnst = new String[32];

            st = start.Substitute_bytes(str);  //s_box per la colonna 4
            returnst = start.prepara_espansione(st, str);  //chiave con l'ultima colonna dopo shift/s_box
            start.stampa_tabella_esadecimali(returnst);


            String[] string = new String[8];
            int[] string_bit = new int[100];
            string = start.estrai_colonna_4_dopo_s_box(returnst);  //string = 4 colonna dopo s_box
            string_bit = start.esadecimale_to_binario(string); //bit della colonna 4


            int ctr = 0;

            if(i==0) {
                System.out.println("w3(RotWord/SubWord) ^ w0 ^ Rcon[" + (i + 1) + "] = ");
                funzione_g = start.xor_primaw_xor_4colonna_xor_rcon(string_bit, bit_chiave, i);//funzione g
                System.out.print("\n-funzione g =      ");
            }else{
                System.out.println("w"+conta_w3+"(RotWord/SubWord) ^ w"+conta_w0+" ^ Rcon[" + (i + 1) + "] = ");
                funzione_g = start.xor_primaw_xor_4colonna_xor_rcon(string_bit, temp_w0, i);//funzione g
                System.out.print("\n-funzione g =      ");
                conta_w0 = conta_w0 +4;
                conta_w3 = conta_w3+4;
            }

            for (int z = 0; z < 32; z++) {
                System.out.print(funzione_g[z]);
            }



            if(i==0) {
                System.out.print("\n-        w" + conta_w + " =      ");
                for (int z = 0; z < 32; z++) {
                    System.out.print(bit_chiave[z]);
                }
            }else{

                System.out.print("\n-        w" + conta_w + " =      ");
                for (int z = 0; z < 32; z++) {
                    System.out.print(temp_w0[z]);
                }

            }




            if(i==0){
            System.out.print("\n- g xor w" + conta_w + "  = w" + conta_nuova_w + " = "); //w4
                for (int b = 0; b < 32; b++) {
                w4[b] = funzione_g[b];   //funzione_g contiene gia' SubWord(RotWord(w3)) xor Rcon xor w0

                temp_w0[b] = w4[b];
                temp[ctr] = w4[b];

                ret_chiave[ctr_key] = w4[b];
                ctr_key++;
                ctr++;
                }
            }else{
                System.out.print("\n- g xor w" + conta_w + "  = w" + conta_nuova_w + " = "); //w4
                for (int b = 0; b < 32; b++) {
                    w4[b] = funzione_g[b];   //funzione_g contiene gia' lo xor con la w precedente

                    temp_w0[b] = w4[b];
                    temp[ctr] = w4[b];

                    ret_chiave[ctr_key] = w4[b];
                    ctr_key++;
                    ctr++;
                }

            }




            conta_w += 1;
            if(i==0) {
                System.out.print("\n-        w" + conta_w + " =      ");
                for (int z = 0; z < 32; z++) {
                    System.out.print(bit_chiave[z + 32]);
                }
            }else{
                System.out.print("\n-        w" + conta_w + " =      ");
                for (int z = 0; z < 32; z++) {
                    System.out.print(temp_w1[z]);
                }

            }




            if(i==0) {
                System.out.print("\n-w" + conta_nuova_w + "-xor w" + conta_w + "  = w" + (conta_nuova_w += 1) + " = "); //w5
                for (int b = 0; b < 32; b++) {
                    w5[b] = start.xor(w4[b], bit_chiave[b + 32]);
                    temp_w1[b] = w5[b];
                    temp[ctr] = w5[b];
                    ret_chiave[ctr_key] = w5[b];
                    ctr_key++;
                    ctr++;
                }
            }else{

                System.out.print("\n-w" + conta_nuova_w + "-xor w" + conta_w + "  = w" + (conta_nuova_w += 1) + " = "); //w5
                for (int b = 0; b < 32; b++) {
                    w5[b] = start.xor(w4[b], temp_w1[b]);
                    temp_w1[b] = w5[b];
                    temp[ctr] = w5[b];
                    ret_chiave[ctr_key] = w5[b];
                    ctr_key++;
                    ctr++;
                }

            }






            if(i==0) {
                conta_w += 1;
                System.out.print("\n-        w" + conta_w + " =      ");
                for (int z = 0; z < 32; z++) {
                    System.out.print(bit_chiave[z + 64]);
                }
            }else{
                conta_w += 1;
                System.out.print("\n-        w" + conta_w + " =      ");
                for (int z = 0; z < 32; z++) {
                    System.out.print(temp_w2[z]);
                }

            }





            if(i==0) {
                System.out.print("\n-w" + conta_nuova_w + " xor w" + conta_w + "  = w" + (conta_nuova_w += 1) + " = "); //w6
                for (int b = 0; b < 32; b++) {
                    w6[b] = start.xor(w5[b], bit_chiave[b + 64]);
                    temp_w2[b] = w6[b];
                    temp[ctr] = w6[b];
                    ret_chiave[ctr_key] = w6[b];
                    ctr_key++;
                    ctr++;

                }
            }else{

                System.out.print("\n-w" + conta_nuova_w + " xor w" + conta_w + "  = w" + (conta_nuova_w += 1) + " = "); //w6
                for (int b = 0; b < 32; b++) {
                    w6[b] = start.xor(w5[b], temp_w2[b]);
                    temp_w2[b] = w6[b];
                    temp[ctr] = w6[b];
                    ret_chiave[ctr_key] = w6[b];
                    ctr_key++;
                    ctr++;
                }

            }

            conta_w += 1;
            if(i==0) {
                System.out.print("\n-        w" + conta_w + " =      ");
                for (int z = 0; z < 32; z++) {
                    System.out.print(bit_chiave[z + 96]);
                }
            }else{

                System.out.print("\n-        w" + conta_w + " =      ");
                for (int z = 0; z < 32; z++) {
                    System.out.print(temp_w3[z]);
                }

            }



            if(i==0) {
                System.out.print("\n-w" + conta_nuova_w + " xor w" + conta_w + "  = w" + (conta_nuova_w += 1) + " = "); //w7

                for (int b = 0; b < 32; b++) {
                    w7[b] = start.xor(w6[b], bit_chiave[b + 96]);
                    temp_w3[b] = w7[b];
                    temp[ctr] = w7[b];
                    ret_chiave[ctr_key] = w7[b];
                    ctr_key++;
                    ctr++;
                }
            }else{
                System.out.print("\n-w" + conta_nuova_w + " xor w" + conta_w + "  = w" + (conta_nuova_w += 1) + " = "); //w7

                for (int b = 0; b < 32; b++) {
                    w7[b] = start.xor(w6[b], temp_w3[b]);
                    temp_w3[b] = w7[b];
                    temp[ctr] = w7[b];
                    ret_chiave[ctr_key] = w7[b];
                    ctr_key++;
                    ctr++;
                }



            }

            conta_w += 1;

            System.out.println("\n");
            String[] chiave_1_esadecimale = new String[32];

            chiave_1_esadecimale = start.converti_in_esadecimale(temp);

            System.out.print("\n\t\tw" + (conta_nuova_w - 3) + " w" + (conta_nuova_w - 2) + " w" + (conta_nuova_w-1) + " w" + (conta_nuova_w));
            start.stampa_tabella_esadecimali(chiave_1_esadecimale);
            conta_nuova_w +=1;
            for (int t = 0; t < 32; t++) {
                temp_string[t] = chiave_1_esadecimale[t];
            }

        }

        return ret_chiave;
    }

}



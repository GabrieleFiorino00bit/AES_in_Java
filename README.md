# AES in Java

Implementazione didattica dell'algoritmo di cifratura **AES-128 (Advanced Encryption Standard)** scritta in Java, senza librerie crittografiche: ogni operazione è implementata a mano, a livello di bit e di byte.

Il programma mostra a video **ogni passaggio intermedio** dell'algoritmo, così da poter seguire l'AES passo per passo:
- l'espansione della chiave, con RotWord, SubWord e Rcon;
- per ognuno dei 10 round, SubBytes, ShiftRows, MixColumns (con le moltiplicazioni nel campo GF(2⁸)) e AddRoundKey;
- la matrice di stato 4×4 dopo ogni operazione.

I risultati sono **identici a quelli dell'AES standard**: sono stati verificati con il vettore di test ufficiale FIPS-197 e confrontati con OpenSSL (`openssl enc -aes-128-ecb`) su decine di combinazioni casuali di messaggio e chiave.

---

## Indice

1. [Contenuto](#contenuto)
2. [Compilazione ed esecuzione](#compilazione-ed-esecuzione)
3. [Prova rapida: cifrare e decifrare](#prova-rapida-cifrare-e-decifrare)
4. [Come funziona l'AES](#come-funziona-laes)
5. [Perché l'AES è sicuro (e il DES no)](#perché-laes-è-sicuro-e-il-des-no)
6. [Limiti di questo programma](#limiti-di-questo-programma)
7. [Regole per l'input](#regole-per-linput)
8. [Verifica con OpenSSL](#verifica-con-openssl)

---

## Contenuto

| File | Descrizione |
|---|---|
| `src/Aes.java` | Menu principale, i 10 round di cifratura e decifratura, l'espansione della chiave |
| `src/Start.java` | Le operazioni dell'AES (SubBytes, ShiftRows, MixColumns e le loro inverse, costanti Rcon), conversioni tra testo, bit ed esadecimale, input e output |
| `testo_cifrato.txt` | File in cui viene salvato il testo cifrato e da cui viene letto in decifratura. Contiene già il testo cifrato dell'esempio di questa guida |
| `Makefile` | Compila ed esegue il programma con `make` |

## Compilazione ed esecuzione

Serve un **JDK** (Java 8 o superiore). Su Ubuntu/Debian si installa con:

```bash
sudo apt install default-jdk
```

Dalla cartella del progetto:

```bash
javac -encoding UTF-8 -d out src/*.java     # compila: i file .class finiscono nella cartella out
java -cp out Aes                             # avvia il programma
```

oppure, con `make`:

```bash
make          # compila
make run      # compila e avvia
make clean    # cancella i file compilati
```

- `javac` è il compilatore: trasforma i file `.java` in `.class`.
- `-encoding UTF-8` dice al compilatore che i sorgenti sono in UTF-8 (contengono lettere accentate). Serve su Windows con Java 8–17.
- `-d out` mette i file compilati nella cartella `out`.
- `java -cp out Aes` avvia la classe `Aes`, che contiene il `main`, cercandola nella cartella `out` (`-cp` = *classpath*).

Il programma va lanciato **dalla cartella del progetto**, perché legge e scrive `testo_cifrato.txt` nella cartella corrente. Dopo ogni operazione torna al menu: si può cifrare e decifrare più volte di seguito, e si esce con `3`.

---

## Prova rapida: cifrare e decifrare

### 1. Cifrare

Avvia il programma e scegli `1`, poi inserisci il messaggio (fino a 16 lettere) e la chiave (16 lettere):

```
				AES

			Si prega di fare la propria scelta:
			_______________________________
				digitare 1 per cifrare:
				digitare 2 per decifrare
				digitare 3 per uscire
			_______________________________

					-1

	Inserisci il messaggio (da 1 a 16 lettere minuscole): ciaocomestaioggi

	Inserisci la chiave (16 lettere minuscole): chiavesegretaxyz
```

Il programma mostra la conversione in bit ed esadecimale, l'espansione della chiave e i 10 round. Alla fine stampa il risultato e lo salva:

```
==================================================================
  TESTO CIFRATO (esadecimale): A40ED7B3A74B0E0D46BD92F64559859D

  Salvato in testo_cifrato.txt: per decifrarlo scegli 2 e inserisci la stessa chiave.
==================================================================
```

### 2. Decifrare

Dal menu scegli `2`. Il programma legge il testo cifrato da `testo_cifrato.txt`, poi chiede la chiave:

```
					-2

	-Testo cifrato letto da testo_cifrato.txt: A40ED7B3A74B0E0D46BD92F64559859D

	Inserisci la chiave (16 lettere minuscole): chiavesegretaxyz
...
==================================================================
  MESSAGGIO DECIFRATO: ciaocomestaioggi
==================================================================
```

Il file `testo_cifrato.txt` del repository contiene già questo testo cifrato: puoi provare la decifratura subito dopo aver compilato, con la chiave `chiavesegretaxyz`.

Per decifrare un testo cifrato ricevuto da qualcun altro, scrivilo in `testo_cifrato.txt`: 32 cifre esadecimali, maiuscole o minuscole, anche separate da spazi o a capo.

---

## Come funziona l'AES

L'AES (algoritmo **Rijndael**, standard **FIPS-197** dal 2001) cifra blocchi di **128 bit** (16 byte). In questo progetto si usa la versione **AES-128**: chiave di 128 bit (16 caratteri) e **10 round**.

### La matrice di stato

I 16 byte del blocco vengono disposti in una matrice 4×4, riempita **per colonne**. Con il messaggio `ciaocomestaioggi`, dopo il primo XOR con la chiave:

```
00 15 14 0E
01 0A 06 1F
08 1E 04 1E
0E 00 1D 13
```

Tutte le operazioni dell'AES lavorano su questa matrice.

### 1. Espansione della chiave

Dalla chiave di 16 byte si ricavano **11 chiavi di round** (una per lo XOR iniziale e una per ognuno dei 10 round), cioè 44 parole da 32 bit, da w0 a w43:

- w0–w3 sono la chiave stessa;
- ogni parola successiva è `w[i] = w[i-4] ⊕ w[i-1]`;
- ogni 4 parole, prima dello XOR, w[i-1] passa nella **funzione g**:
  - **RotWord**: rotazione dei 4 byte di una posizione;
  - **SubWord**: ogni byte passa nella S-box;
  - XOR con la costante di round **Rcon** (`01 02 04 08 10 20 40 80 1B 36`).

Esempio: con la chiave `chiavesegretaxyz` la prima chiave di round (w4–w7) è `DEDEB38E A8BBC0EB CFC9A59F AEB1DCE5`.

### 2. I round di cifratura

```
                 testo in chiaro (16 byte)
                            │
                 AddRoundKey (chiave w0–w3)
                            │
        ┌───────────────────▼───────────────────┐
        │   round 1 … 9:                        │
        │     SubBytes                          │
        │     ShiftRows                         │
        │     MixColumns                        │
        │     AddRoundKey (chiave del round)    │
        └───────────────────┬───────────────────┘
                            │
        round 10: SubBytes, ShiftRows, AddRoundKey  (senza MixColumns)
                            │
                  testo cifrato (16 byte)
```

| Operazione | Cosa fa | A cosa serve |
|---|---|---|
| **SubBytes** | Sostituisce ogni byte con quello della **S-box** (tabella 16×16 basata sull'inverso nel campo GF(2⁸)) | È l'unica parte **non lineare**: rende la relazione tra testo e chiave impossibile da descrivere con semplici equazioni (*confusione*) |
| **ShiftRows** | Ruota a sinistra la riga 2 di 1 posizione, la riga 3 di 2, la riga 4 di 3 | Sparpaglia i byte di una colonna su colonne diverse |
| **MixColumns** | Moltiplica ogni colonna per una matrice fissa nel campo GF(2⁸) | Ogni byte della colonna influenza tutti gli altri. Insieme a ShiftRows, dopo 2 round ogni bit del risultato dipende da tutti i bit di ingresso (*diffusione*) |
| **AddRoundKey** | XOR della matrice con la chiave del round | Inserisce la chiave nel calcolo |

**MixColumns nel dettaglio.** La matrice è:

```
02 03 01 01
01 02 03 01
01 01 02 03
03 01 01 02
```

Le moltiplicazioni sono nel campo GF(2⁸):
- **×01** lascia il byte invariato;
- **×02** fa uno shift a sinistra di un bit e, se il bit più significativo era 1, aggiunge uno XOR con `1B` (il polinomio dell'AES ridotto: x⁸ = x⁴ + x³ + x + 1);
- **×03** è (×02) XOR il byte originale.

Il programma stampa tutti questi passaggi, colonna per colonna.

Esempio del round 1 con `ciaocomestaioggi` / `chiavesegretaxyz` (stato scritto per colonne):

| Passaggio | Stato |
|---|---|
| dopo SubBytes | `637C30AB59677263FA6FF2A4ABC0727D` |
| dopo ShiftRows | `6367F27D596F72ABFAC03063AB7C72A4` |
| dopo MixColumns | `E0DD7CCADABA34BBE752FF231F61C4BB` |
| dopo AddRoundKey | `3E03CF447201F450289B5ABCB1D0185E` |

### 3. La decifratura

La decifratura applica le operazioni **inverse in ordine inverso**, con le chiavi di round dall'ultima (w40–w43) alla prima (w0–w3):

- **InvShiftRows**: ruota le righe verso destra;
- **InvSubBytes**: usa la S-box inversa;
- **AddRoundKey**: lo XOR è l'inverso di sé stesso;
- **InvMixColumns**: moltiplica per la matrice inversa

  ```
  0E 0B 0D 09
  09 0E 0B 0D
  0D 09 0E 0B
  0B 0D 09 0E
  ```

---

## Perché l'AES è sicuro (e il DES no)

L'AES è stato scelto nel 2001 per sostituire il **DES**. Questo è il confronto con il progetto [DES in C](https://github.com/GabrieleFiorino00bit/DES_in_C):

| | DES | AES-128 |
|---|---|---|
| Blocco | 64 bit | 128 bit |
| Chiave | 64 bit, di cui **56 effettivi** (8 bit di parità) | **128 bit, tutti effettivi** |
| Chiavi possibili | 2⁵⁶ ≈ 7 · 10¹⁶ | 2¹²⁸ ≈ 3 · 10³⁸ |
| Struttura | rete di Feistel, 16 round | rete a sostituzione-permutazione, 10 round |
| Stato attuale | violabile con ricerca esaustiva | nessun attacco pratico noto |

**Nessun bit della chiave viene ignorato.** Nel DES, due chiavi che differiscono solo nell'ultimo bit di un carattere (per esempio `x` e `y`) danno lo stesso testo cifrato, perché quel bit è di parità. Nell'AES no. Con il programma di questo progetto e il messaggio `ciaocomestaioggi`:

| Chiave | Testo cifrato |
|---|---|
| `chiavesegretaxyx` | `CFEC13043DBBC5AB105BD08A3170F6DF` |
| `chiavesegretaxyy` | `DB02BCDDBB641309758D06DB7944C85B` |

Le due chiavi differiscono di **1 solo bit**, ma i testi cifrati differiscono in **66 bit su 128**.

**Effetto valanga.** Grazie alla diffusione di ShiftRows e MixColumns, una minima modifica dell'ingresso cambia circa metà dei bit dell'uscita:

| Modifica | Testo cifrato | Bit cambiati |
|---|---|---|
| originale: `ciaocomestaioggi` / `chiavesegretaxyz` | `A40ED7B3A74B0E0D46BD92F64559859D` | — |
| messaggio `…oggj` (ultima lettera, 2 bit) | `68D48A262D74FD5A1DE8776CF9EE399D` | **72** su 128 |
| chiave `…axyy` (ultima lettera, 2 bit) | `DB02BCDDBB641309758D06DB7944C85B` | **61** su 128 |

Così dal testo cifrato non si riesce a capire quanto siano "vicini" due messaggi o due chiavi.

---

## Limiti di questo programma

- **Un solo blocco.** Il programma cifra un blocco da 16 caratteri. Per messaggi più lunghi serve una **modalità di funzionamento**: cifrare ogni blocco separatamente (ECB) farebbe produrre a blocchi uguali risultati uguali. La soluzione è la concatenazione **CBC**, spiegata e implementata per il DES nel progetto [DES in C](https://github.com/GabrieleFiorino00bit/DES_in_C). Oggi si usano anche modalità autenticate come GCM.
- **Solo lettere minuscole**, e una chiave scelta dall'utente. Nei sistemi reali la chiave è una sequenza casuale di 128 bit, non una parola.
- **Riempimento semplificato.** Un messaggio più corto di 16 lettere viene completato con byte a 0. Gli standard usano schemi come PKCS#7.
- **Nessun controllo di integrità.** Chi modifica il testo cifrato non viene scoperto. Per questo servono un MAC o una modalità autenticata.

Progetto a scopo **didattico**: per proteggere dati reali si usano librerie crittografiche verificate, come `javax.crypto` in Java.

---

## Regole per l'input

- **Messaggio:** da 1 a 16 **lettere minuscole** `a-z`, senza spazi, cifre o simboli.
- **Chiave:** **esattamente 16** lettere minuscole.
- **Testo cifrato** (in `testo_cifrato.txt`): **32 cifre esadecimali**.
- Se l'input non è valido, il programma lo segnala e chiede di inserirlo di nuovo.
- Se la chiave è sbagliata in decifratura, il risultato non è leggibile e il programma lo segnala.

## Verifica con OpenSSL

```bash
printf ciaocomestaioggi | openssl enc -aes-128-ecb -nopad \
  -K $(printf chiavesegretaxyz | xxd -p) | xxd -p
# a40ed7b3a74b0e0d46bd92f64559859d
```

Per un messaggio più corto di 16 lettere, il programma lo completa con byte a 0. Per esempio `ciao`:

```bash
(printf ciao; head -c 12 /dev/zero) | openssl enc -aes-128-ecb -nopad \
  -K $(printf chiavesegretaxyz | xxd -p) | xxd -p
```

## Autore

Gabriele Fiorino, 2022

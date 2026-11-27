# Prova pratica – Calcolo ordini pagati

Programma Java che, data una lista di ordini, calcola il numero e il totale
degli ordini pagati.

## Classi

- **Order**: rappresenta un ordine, con ID, importo e stato.
- **OrderStatusEnum**: gli stati possibili di un ordine (COMPLETED, PENDING, CANCELLED).
- **Bill**: contiene il risultato del calcolo, cioè il numero di ordini pagati
  e il loro totale, e si occupa di mostrarlo.
- **Main**: contiene il metodo `calcTotalOrderValue` e i due casi di test.

## Funzionamento

Il metodo `calcTotalOrderValue` conta solo gli ordini con stato COMPLETED.
Gli ordini null, quelli senza stato, senza importo o con importo minore o
uguale a zero vengono ignorati senza generare errori.
Se la lista è vuota o null restituisce 0 ordini e totale 0.

Ho usato la classe Bill perché era il modo più semplice per restituire due
valori di tipo diverso (un intero e un decimale).

## Test

**Test 1 – ordini misti con decimali**
Input: 6 ordini (4 COMPLETED, 1 CANCELLED, 1 PENDING)
Atteso: `Ordini pagati: 4, totale: 25.30`
Effettivo: `Ordini pagati: 4, totale: 25.30`

**Test 2 – dati mancanti o invalidi**
Input: 8 elementi, tra cui un ordine null, un importo null, un importo
negativo, un importo zero, uno stato null e un ordine CANCELLED
Atteso: `Ordini pagati: 2, totale: 19.99`
Effettivo: `Ordini pagati: 2, totale: 19.99`

## Come eseguirlo

Serve Java 21. Dalla cartella principale del repository:

```
javac -d out src/models/*.java src/main/Main.java
java -cp out main.Main
```

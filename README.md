# gestione-magazzino-java

Programma da console in **Java** per gestire i prodotti di un magazzino: inserimento, inventario, ricerca per codice, aggiornamento delle quantità e statistiche sul valore.

## Cos'è

È un progetto didattico in **Java puro**, senza librerie esterne e senza interfaccia grafica: si usa digitando numeri e testi nel terminale.

Il magazzino è un array di prodotti con una capienza massima fissa, decisa all'avvio: in `Start.java` viene creato con `new Magazzino(10)`, quindi al massimo 10 prodotti. All'avvio il programma carica tre prodotti di esempio (Caffè in grani, Penna blu, Monitor 24 pollici) e poi mostra il menù.

Ogni prodotto ha quattro informazioni: **codice**, **nome**, **prezzo** e **quantità**.

## Le classi

| Classe | Ruolo |
| --- | --- |
| `Prodotto` | Rappresenta un singolo articolo: codice, nome, prezzo, quantità. Ha un costruttore con tutti e quattro i valori, i metodi `get` per leggerli, `setPrezzo` e `setQuantita` per modificarli, e un `toString` che stampa nome, codice, prezzo in euro e quantità. |
| `Magazzino` | Contiene l'array dei prodotti e il contatore `nProdotti`. Offre i metodi per aggiungere un prodotto, stampare l'inventario, cercare per codice, calcolare il valore totale, aggiornare la quantità e trovare il prezzo più alto. |
| `Start` | Classe principale con il `main`: crea il magazzino, carica i prodotti di esempio, mostra il menù in un ciclo `do-while` e gestisce la scelta con uno `switch`. |

## Funzionalità

1. **Inserire un nuovo prodotto** — chiede codice, nome, prezzo e quantità. Se il magazzino è pieno, avvisa con "Magazzino pieno!".
2. **Visualizzare l'intero inventario** — elenca tutti i prodotti inseriti con i loro dati.
3. **Cercare un prodotto per codice** — la ricerca usa `equalsIgnoreCase`, quindi `ab123` trova `AB123`; se non c'è, restituisce `null`.
4. **Modificare la quantità** — aggiorna la quantità di un prodotto esistente; rifiuta codici inesistenti e quantità negative.
5. **Valore totale e prodotto più costoso** — somma prezzo × quantità di tutti i prodotti e mostra il prezzo più alto.
6. **Uscire dal programma** — esce dal ciclo e stampa "Arrivederci!".

## Requisiti

- **JDK 8 o superiore** (serve `javac`, quindi il JDK, non solo il JRE).
- Un terminale.
- Nessuna dipendenza esterna.

## Come avviarlo

### 1. Scarica il progetto

Se hai già i file sul computer, salta al punto 2. Altrimenti clona il repository:

```bash
git clone https://github.com/RickySapiens/gestione-magazzino-java.git
cd gestione-magazzino-java

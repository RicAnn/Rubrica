import java.util.List;
import java.util.Scanner;

/**
 * Applicazione per la gestione di una rubrica telefonica
 * Gestisce l'interfaccia utente e delega la logica di business 
 * (cioè la gestione) alla classe Rubrica
 */
public class App {
    
    private static Rubrica rubrica = new Rubrica();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) throws Exception {
        System.out.println("=== GESTIONE RUBRICA ===");
        
        boolean continua = true;
        while (continua) {
            mostraMenu();
            int scelta = leggiScelta();
            
            switch (scelta) {
                case 1:
                    aggiungiContatto();
                    break;
                case 2:
                    visualizzaContatti();
                    break;
                case 3:
                    cercaContatto();
                    break;
                case 4:
                    cercaPerTelefono();
                    break;
                case 5:
                    modificaContatto();
                    break;
                case 6:
                    eliminaContatto();
                    break;
                case 7:
                    continua = false;
                    System.out.println("Arrivederci!");
                    break;
                default:
                    System.out.println("Opzione non valida!");
            }
        }
        
        scanner.close();
    }
    
    /**
     * Mostra il menu principale
     */
    private static void mostraMenu() {
        System.out.println("\n--- MENU PRINCIPALE ---");
        System.out.println("1. Aggiungi contatto");
        System.out.println("2. Visualizza tutti i contatti");
        System.out.println("3. Cerca contatto per nome/cognome");
        System.out.println("4. Cerca contatto per telefono");
        System.out.println("5. Modifica contatto");
        System.out.println("6. Elimina contatto");
        System.out.println("7. Esci");
        System.out.print("Scegli un'opzione (1-7): ");
    }
    
    /**
     * Legge la scelta dell'utente
     */
    private static int leggiScelta() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    /**
     * Aggiunge un nuovo contatto alla rubrica
     */
    private static void aggiungiContatto() {
        System.out.println("\n--- AGGIUNGI CONTATTO ---");
        
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        
        System.out.print("Cognome: ");
        String cognome = scanner.nextLine();
        
        System.out.print("Telefono: ");
        String telefono = scanner.nextLine();
        
        System.out.print("Via: ");
        String via = scanner.nextLine();
        
        Contatto nuovoContatto = new Contatto(nome, cognome, telefono, via);
        
        if (rubrica.aggiungiContatto(nuovoContatto)) {
            System.out.println("Contatto aggiunto con successo!");
        } else {
            System.out.println("Errore nell'aggiunta del contatto.");
        }
    }
    
    /**
     * Visualizza tutti i contatti della rubrica
     */
    private static void visualizzaContatti() {
        System.out.println("\n--- TUTTI I CONTATTI ---");
        
        if (rubrica.isEmpty()) {
            System.out.println("Nessun contatto presente nella rubrica.");
            return;
        }
        
        List<Contatto> contatti = rubrica.getTuttiContatti();
        for (int i = 0; i < contatti.size(); i++) {
            System.out.println((i + 1) + ". " + contatti.get(i));
        }
    }
    
    /**
     * Cerca un contatto per nome o cognome
     */
    private static void cercaContatto() {
        System.out.println("\n--- CERCA CONTATTO ---");
        
        if (rubrica.isEmpty()) {
            System.out.println("Nessun contatto presente nella rubrica.");
            return;
        }
        
        System.out.print("Inserisci nome o cognome da cercare: ");
        String termineRicerca = scanner.nextLine();
        
        List<Contatto> risultati = rubrica.cercaContatti(termineRicerca);
        
        if (risultati.isEmpty()) {
            System.out.println("Nessun contatto trovato con il termine: " + termineRicerca);
        } else {
            System.out.println("Contatti trovati:");
            for (int i = 0; i < risultati.size(); i++) {
                // Trova l'indice originale nella rubrica per la numerazione
                Contatto contatto = risultati.get(i);
                int indiceOriginale = rubrica.getIndiceContatto(contatto);
                System.out.println((indiceOriginale + 1) + ". " + contatto);
            }
        }
    }
    
    /**
     * Cerca un contatto per numero di telefono
     */
    private static void cercaPerTelefono() {
        System.out.println("\n--- CERCA PER TELEFONO ---");
        
        if (rubrica.isEmpty()) {
            System.out.println("Nessun contatto presente nella rubrica.");
            return;
        }
        
        System.out.print("Inserisci numero di telefono da cercare: ");
        String numeroTelefono = scanner.nextLine();
        
        List<Contatto> risultati = rubrica.cercaPerTelefono(numeroTelefono);
        
        if (risultati.isEmpty()) {
            System.out.println("Nessun contatto trovato con il numero: " + numeroTelefono);
        } else {
            System.out.println("Contatti trovati:");
            for (int i = 0; i < risultati.size(); i++) {
                // Trova l'indice originale nella rubrica per la numerazione
                Contatto contatto = risultati.get(i);
                int indiceOriginale = rubrica.getIndiceContatto(contatto);
                System.out.println((indiceOriginale + 1) + ". " + contatto);
            }
        }
    }
    
    /**
     * Modifica un contatto esistente
     */
    private static void modificaContatto() {
        System.out.println("\n--- MODIFICA CONTATTO ---");
        
        if (rubrica.isEmpty()) {
            System.out.println("Nessun contatto presente nella rubrica.");
            return;
        }
        
        visualizzaContatti();
        System.out.print("Inserisci il numero del contatto da modificare: ");
        
        try {
            int indice = Integer.parseInt(scanner.nextLine()) - 1;
            
            Contatto contatto = rubrica.getContatto(indice);
            if (contatto == null) {
                System.out.println("Numero contatto non valido!");
                return;
            }
            
            System.out.println("Contatto selezionato: " + contatto);
            System.out.println("Premi INVIO per mantenere il valore attuale");
            
            System.out.print("Nuovo nome [" + contatto.getNome() + "]: ");
            String nuovoNome = scanner.nextLine();
            if (nuovoNome.trim().isEmpty()) {
                nuovoNome = contatto.getNome();
            }
            
            System.out.print("Nuovo cognome [" + contatto.getCognome() + "]: ");
            String nuovoCognome = scanner.nextLine();
            if (nuovoCognome.trim().isEmpty()) {
                nuovoCognome = contatto.getCognome();
            }
            
            System.out.print("Nuovo telefono [" + contatto.getTelefono() + "]: ");
            String nuovoTelefono = scanner.nextLine();
            if (nuovoTelefono.trim().isEmpty()) {
                nuovoTelefono = contatto.getTelefono();
            }
            
            System.out.print("Nuova via [" + contatto.getVia() + "]: ");
            String nuovaVia = scanner.nextLine();
            if (nuovaVia.trim().isEmpty()) {
                nuovaVia = contatto.getVia();
            }
            
            Contatto contattoModificato = new Contatto(nuovoNome, nuovoCognome, nuovoTelefono, nuovaVia);
            
            if (rubrica.modificaContatto(indice, contattoModificato)) {
                System.out.println("Contatto modificato con successo!");
            } else {
                System.out.println("Errore nella modifica del contatto.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Numero non valido!");
        }
    }
    
    /**
     * Elimina un contatto dalla rubrica
     */
    private static void eliminaContatto() {
        System.out.println("\n--- ELIMINA CONTATTO ---");
        
        if (rubrica.isEmpty()) {
            System.out.println("Nessun contatto presente nella rubrica.");
            return;
        }
        
        visualizzaContatti();
        System.out.print("Inserisci il numero del contatto da eliminare: ");
        
        try {
            int indice = Integer.parseInt(scanner.nextLine()) - 1;
            
            Contatto contatto = rubrica.getContatto(indice);
            if (contatto == null) {
                System.out.println("Numero contatto non valido!");
                return;
            }
            
            System.out.println("Sei sicuro di voler eliminare: " + contatto + " ? (s/n)");
            
            String conferma = scanner.nextLine().toLowerCase();
            if (conferma.equals("s") || conferma.equals("si")) {
                if (rubrica.rimuoviContatto(indice)) {
                    System.out.println("Contatto eliminato con successo!");
                } else {
                    System.out.println("Errore nell'eliminazione del contatto.");
                }
            } else {
                System.out.println("Eliminazione annullata.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Numero non valido!");
        }
    }
}

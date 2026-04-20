import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Kundenverwaltung {

    // ── Klasse Kunde ─────────────────────────────────────────
    static class Kunde {
        String name;
        String adresse;
        String telefon;
        String email;

        public Kunde(String name, String adresse, String telefon, String email) {
            this.name = name;
            this.adresse = adresse;
            this.telefon = telefon;
            this.email = email;
        }

        public String alsText() {
            return "Name: " + name +
                   " | Adresse: " + adresse +
                   " | Telefon: " + telefon +
                   " | Email: " + email;
        }
    }

    // ── Hauptprogramm ────────────────────────────────────────
    static ArrayList<Kunde> kundenliste = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int auswahl = 0;

        System.out.println("==========================================");
        System.out.println("   KUNDENVERWALTUNG");
        System.out.println("==========================================");

        while (auswahl != 5) {
            System.out.println("\nWas möchten Sie tun?");
            System.out.println("1 - Kunde hinzufügen");
            System.out.println("2 - Alle Kunden anzeigen");
            System.out.println("3 - Kunde suchen");
            System.out.println("4 - Kundenliste speichern");
            System.out.println("5 - Beenden");
            System.out.print("Ihre Auswahl: ");

            auswahl = scanner.nextInt();
            scanner.nextLine();

            if (auswahl == 1) {
                kundeHinzufuegen(scanner);
            } else if (auswahl == 2) {
                alleKundenAnzeigen();
            } else if (auswahl == 3) {
                kundesSuchen(scanner);
            } else if (auswahl == 4) {
                listeGespeichern();
            } else if (auswahl == 5) {
                System.out.println("\nProgramm beendet. Auf Wiedersehen!");
            } else {
                System.out.println("Ungültige Auswahl. Bitte 1-5 eingeben.");
            }
        }
        scanner.close();
    }

    static void kundeHinzufuegen(Scanner scanner) {
        System.out.println("\n── Neuen Kunden hinzufügen ──");
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Adresse: ");
        String adresse = scanner.nextLine();
        System.out.print("Telefon: ");
        String telefon = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();

        Kunde neuerKunde = new Kunde(name, adresse, telefon, email);
        kundenliste.add(neuerKunde);
        System.out.println("Kunde '" + name + "' wurde hinzugefügt!");
    }

    static void alleKundenAnzeigen() {
        System.out.println("\n── Alle Kunden ──");
        if (kundenliste.size() == 0) {
            System.out.println("Keine Kunden vorhanden.");
            return;
        }
        for (int i = 0; i < kundenliste.size(); i++) {
            System.out.println((i + 1) + ". " + kundenliste.get(i).alsText());
        }
        System.out.println("Gesamt: " + kundenliste.size() + " Kunde(n)");
    }

    static void kundesSuchen(Scanner scanner) {
        System.out.println("\n── Kunde suchen ──");
        System.out.print("Suchbegriff (Name oder Email): ");
        String suchbegriff = scanner.nextLine().toLowerCase();

        boolean gefunden = false;
        for (int i = 0; i < kundenliste.size(); i++) {
            Kunde k = kundenliste.get(i);
            if (k.name.toLowerCase().contains(suchbegriff) ||
                k.email.toLowerCase().contains(suchbegriff)) {
                System.out.println("Gefunden: " + k.alsText());
                gefunden = true;
            }
        }
        if (!gefunden) {
            System.out.println("Kein Kunde gefunden für: " + suchbegriff);
        }
    }

    static void listeGespeichern() {
        try {
            FileWriter writer = new FileWriter("kunden.txt");
            writer.write("KUNDENLISTE\n");
            writer.write("====================\n");
            for (int i = 0; i < kundenliste.size(); i++) {
                writer.write((i + 1) + ". " + kundenliste.get(i).alsText() + "\n");
            }
            writer.write("====================\n");
            writer.write("Gesamt: " + kundenliste.size() + " Kunde(n)\n");
            writer.close();
            System.out.println("Liste gespeichert in: kunden.txt");
        } catch (IOException e) {
            System.out.println("Fehler beim Speichern.");
        }
    }
}
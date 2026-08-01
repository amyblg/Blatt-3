public class Uni {
    public static void main(String[] args) {
        // ===================== Räume =====================

        Buero b101 = new Buero("B-101", "Laser 1000", 3);
        Buero b102 = new Buero("B-102", "Color 500", 2);
        Buero b103   = new Buero("B-103", null, 2);

        Hoersaal h001 = new Hoersaal("H-001", 200, 2, 4);
        Hoersaal h002 = new Hoersaal("H-002", 120, 1, 2);

        Seminarraum s201 = new Seminarraum("S-201", 30, 2, 8);
        Seminarraum s202 = new Seminarraum("S-202", 25, 1, 6);

        Poolraum p301 = new Poolraum("P-301", 40, 40);

        // ===================== Mitarbeiter =====================

        Mitarbeiter bauer = new Mitarbeiter(
                "Bauer",
                new Datum(15, 6, 1985),
                "bauer@uni.de",
                0, 1001, 3200.0, b102, 12345
        );

        Dozent mueller = new Dozent(
                "Müller",
                new Datum(12, 3, 1970),
                "mueller@uni.de",
                2001, 6500.0, b101, 54321,
                Titel.PROF_DR, "Softwaretechnik"
        );

        Dozent schmidt = new Dozent(
                "Schmidt",
                new Datum(5, 9, 1980),
                "schmidt@uni.de",
                2002, 5200.0, b102, 54322,
                Titel.DR, "Algorithmen"
        );

        Dozent weber = new Dozent(
                "Weber",
                new Datum(20, 11, 1988),
                "weber@uni.de",
                2003, 4800.0, b103, 54323,
                Titel.JUNIOR_PROF_DR, "Datenbanken"
        );

        // Tutoren
        Mitarbeiter jonas = new Mitarbeiter(
                "Jonas ",
                new Datum(3, 5, 1998),
                "jonas@uni.de",
                2, 3001, 520.0, null, null
        );

        Mitarbeiter sarah = new Mitarbeiter(
                "Sarah ",
                new Datum(14, 8, 1996),
                "sarah@uni.de",
                2,
                3002, 480.0, null, null
        );

        Mitarbeiter tom = new Mitarbeiter(
                "Tom",
                new Datum(22, 1, 1994),
                "tom@uni.de",
                2,
                3003, 500.0, null, null
        );

        // Sekretär den Dozenten zuordnen
        mueller.setSekretaer(bauer);
        schmidt.setSekretaer(bauer);

        // Vorgesetzte setzen
        bauer.setVorgesetzter(mueller);
        schmidt.setVorgesetzter(mueller);
        weber.setVorgesetzter(mueller);

        jonas.setVorgesetzter(mueller);
        sarah.setVorgesetzter(mueller);
        tom.setVorgesetzter(schmidt);

        // ===================== Studenten =====================

        Student alice = new Student(
                "Alice",
                new Datum(1, 4, 2002),
                "alice@stud.uni.de",
                123456, Studiengang.CS_BA
        );
        alice.setSemester(3);

        Student bob = new Student(
                "Bob",
                new Datum(18, 7, 2001),
                "bob@stud.uni.de",
                234567, Studiengang.CE_BA
        );
        bob.setSemester(4);

        Student carla = new Student(
                "Carla",
                new Datum(9, 2, 2000),
                "carla@stud.uni.de",
                345678, Studiengang.WI_MA
        );
        carla.setSemester(2);

        Student david = new Student(
                "David",
                new Datum(25, 11, 2002),
                "david@stud.uni.de",
                456789, Studiengang.CS_BA
        );
        david.setSemester(3);

        // Vorlesungen
        Vorlesung vorlOop = new Vorlesung(
                "Objektorientierte Programmierung",
                new Datum(15, 4, 2025), new Zeit(10, 0), h001, 150, mueller
        );

        Vorlesung vorlAlgo = new Vorlesung(
                "Algorithmen und Datenstrukturen",
                new Datum(15, 4, 2025), new Zeit(12, 15), h002, 100, schmidt
        );

        Vorlesung vorlDb = new Vorlesung(
                "Datenbanken",
                new Datum(16, 4, 2025), new Zeit(14, 0), s201, 25, weber
        );

        // Übungen
        Uebung uebOop1 = new Uebung(
                "OOP Übung Gruppe A",
                new Datum(17, 4, 2025), new Zeit(10,15), s201, 20, jonas
        );

        Uebung uebOop2 = new Uebung(
                "OOP Übung Gruppe B",
                new Datum(17, 4, 2025), new Zeit(14, 30), s202, 20, sarah
        );

        Uebung uebAlgo = new Uebung(
                "Algo Übung",
                new Datum(18, 4, 2025), new Zeit(11, 0), p301, 30, tom
        );

        // Übungen der Vorlesung zuordnen
        vorlOop.uebungHinzufuegen(uebOop1);
        vorlOop.uebungHinzufuegen(uebOop2);
        vorlAlgo.uebungHinzufuegen(uebAlgo);

        // ===================== Anmeldungen =====================
        System.out.println("=== Anmeldungen ===");
        // Vorlesung OOP: Alice, Bob, David
        alice.veranstaltungHinzufuegen(vorlOop);
        bob.veranstaltungHinzufuegen(vorlOop);
        david.veranstaltungHinzufuegen(vorlOop);
        // Vorlesung Algo: Alice, Carla, David
        alice.veranstaltungHinzufuegen(vorlAlgo);
        carla.veranstaltungHinzufuegen(vorlAlgo);
        david.veranstaltungHinzufuegen(vorlAlgo);
        // Übung OOP Gruppe A: Alice, David
        alice.veranstaltungHinzufuegen(uebOop1);
        david.veranstaltungHinzufuegen(uebOop1);
        // Übung OOP Gruppe B: Bob
        bob.veranstaltungHinzufuegen(uebOop2);
        // Algo Übung: Alice, Carla
        alice.veranstaltungHinzufuegen(uebAlgo);
        carla.veranstaltungHinzufuegen(uebAlgo);
        // Beispiel: David meldet sich von der Algo-Vorlesung wieder ab
        david.veranstaltungEntfernen(vorlAlgo);
        System.out.println();

        // ===================== Noten vergeben =====================

        mueller.noteGeben(alice, new Datum(10, 7, 2025), 1.3f, vorlOop);
        mueller.noteGeben(bob, new Datum(10, 7, 2025), 2.7f, vorlOop);
        schmidt.noteGeben(alice, new Datum(11, 7, 2025), 1.7f, vorlAlgo);
        schmidt.noteGeben(carla, new Datum(11, 7, 2025), 2.0f, vorlAlgo);

        // Abschlussarbeit
        mueller.noteGeben(
                carla,
                new Datum(1, 9, 2025),
                1.0f,
                schmidt,
                "Einsatz von LLMs in der Softwareentwicklung"
        );

        // ===================== Ausgabe =====================

        System.out.println("=== Dozenten ===");
        System.out.println(mueller.info());
        System.out.println(schmidt.info());
        System.out.println(weber.info());
        System.out.println();

        System.out.println("=== Tutoren ===");
        System.out.println(jonas.info());
        System.out.println(sarah.info());
        System.out.println(tom.info());
        System.out.println();

        System.out.println("=== Sekretär ===");
        System.out.println(bauer.info());
        System.out.println();

        System.out.println("=== Räume ===");
        System.out.println(b101.info());
        System.out.println(b102.info());
        System.out.println(b103.info());
        System.out.println(h001.info());
        System.out.println(h002.info());
        System.out.println(s201.info());
        System.out.println(s202.info());
        System.out.println(p301.info());
        System.out.println();

        System.out.println("=== Vorlesungen ===");
        System.out.println(vorlOop.info());
        System.out.println(vorlAlgo.info());
        System.out.println(vorlDb.info());
        System.out.println();

        System.out.println("=== Übungen ===");
        System.out.println(uebOop1.info());
        System.out.println(uebOop2.info());
        System.out.println(uebAlgo.info());
        System.out.println();

        System.out.println("=== Studenten ===");
        System.out.println(alice.info());
        System.out.println(bob.info());
        System.out.println(carla.info());
        System.out.println(david.info());
        System.out.println();

        System.out.println("=== Leistungskonten ===");
        System.out.println(alice.getLeistungskonto().info());
        System.out.println();
        System.out.println(bob.getLeistungskonto().info());
        System.out.println();
        System.out.println(carla.getLeistungskonto().info());
        System.out.println();

        System.out.println("=== Leistungen von Alice sortiert nach Note aufsteigend ===");
        alice.getLeistungskonto().sortiertAusgeben(Leistung.nachNoteAufsteigend());
        System.out.println();
        System.out.println("=== Leistungen von Alice sortiert nach Name absteigend ===");
        alice.getLeistungskonto().sortiertAusgeben(Leistung.nachBezeichnungAbsteigend());
        System.out.println();

    }
}


/*   Beispielausgabe:
=== Anmeldungen ===
Alice zu Vorlesung Objektorientierte Programmierung angemeldet.
Bob zu Vorlesung Objektorientierte Programmierung angemeldet.
David zu Vorlesung Objektorientierte Programmierung angemeldet.
Alice zu Vorlesung Algorithmen und Datenstrukturen angemeldet.
Carla zu Vorlesung Algorithmen und Datenstrukturen angemeldet.
David zu Vorlesung Algorithmen und Datenstrukturen angemeldet.
Alice zu OOP Übung Gruppe A angemeldet.
David zu OOP Übung Gruppe A angemeldet.
Bob zu OOP Übung Gruppe B angemeldet.
Alice zu Algo Übung angemeldet.
Carla zu Algo Übung angemeldet.
David von Vorlesung Algorithmen und Datenstrukturen abgemeldet.

=== Dozenten ===
Prof. Dr. Müller(12.03.1970, mueller@uni.de, Personalnummer: 2001, 6500.0Eur, Büro B-101, Tel.: 54321, Sekretär: Bauer, Fachgebiet: Softwaretechnik, Veranstaltungen: Vorlesung Objektorientierte Programmierung)
Dr. Schmidt(05.09.1980, schmidt@uni.de, Personalnummer: 2002, 5200.0Eur, Büro B-102, Tel.: 54322, Vorgesetzter: Prof. Dr. Müller, Sekretär: Bauer, Fachgebiet: Algorithmen, Veranstaltungen: Vorlesung Algorithmen und Datenstrukturen)
Jun.-Prof. Dr. Weber(20.11.1988, weber@uni.de, Personalnummer: 2003, 4800.0Eur, Büro B-103, Tel.: 54323, Vorgesetzter: Prof. Dr. Müller, Fachgebiet: Datenbanken, Veranstaltungen: Vorlesung Datenbanken)

=== Tutoren ===
Jonas (03.05.1998, jonas@uni.de, Personalnummer: 3001, 520.0Eur, Vorgesetzter: Prof. Dr. Müller, Veranstaltungen: OOP Übung Gruppe A)
Sarah (14.08.1996, sarah@uni.de, Personalnummer: 3002, 480.0Eur, Vorgesetzter: Prof. Dr. Müller, Veranstaltungen: OOP Übung Gruppe B)
Tom(22.01.1994, tom@uni.de, Personalnummer: 3003, 500.0Eur, Vorgesetzter: Dr. Schmidt, Veranstaltungen: Algo Übung)

=== Sekretär ===
Bauer(15.06.1985, bauer@uni.de, Personalnummer: 1001, 3200.0Eur, Büro B-102, Tel.: 12345, Vorgesetzter: Prof. Dr. Müller)

=== Räume ===
Büro B-101(Drucker: Laser 1000, Mitarbeiter: Prof. Dr. Müller)
Büro B-102(Drucker: Color 500, Mitarbeiter: Bauer, Dr. Schmidt)
Büro B-103(Mitarbeiter: Jun.-Prof. Dr. Weber)
Hörsaal H-001(Kapazität: 200, 2 Beamer, 4 Tafeln, Veranstaltungen: Vorlesung Objektorientierte Programmierung)
Hörsaal H-002(Kapazität: 120, 1 Beamer, 2 Tafeln, Veranstaltungen: Vorlesung Algorithmen und Datenstrukturen)
Seminarraum S-201(Kapazität: 30, 2 Whiteboards, 8 Tische, Veranstaltungen: Vorlesung Datenbanken, OOP Übung Gruppe A)
Seminarraum S-202(Kapazität: 25, 1 Whiteboard, 6 Tische, Veranstaltungen: OOP Übung Gruppe B)
Poolraum P-301(Kapazität: 40, 40 Computer, Veranstaltungen: Algo Übung)

=== Vorlesungen ===
Vorlesung Objektorientierte Programmierung(15.04.2025, 10:00 Uhr, Hörsaal H-001, Dozent: Prof. Dr. Müller, Übungen: OOP Übung Gruppe A, OOP Übung Gruppe B, Teilnehmer: Alice, Bob, David)
Vorlesung Algorithmen und Datenstrukturen(15.04.2025, 12:15 Uhr, Hörsaal H-002, Dozent: Dr. Schmidt, Übungen: Algo Übung, Teilnehmer: Alice, Carla)
Vorlesung Datenbanken(16.04.2025, 14:00 Uhr, Seminarraum S-201, Dozent: Jun.-Prof. Dr. Weber, Übungen: , Teilnehmer: )

=== Übungen ===
OOP Übung Gruppe A (17.04.2025, 10:15 Uhr, Seminarraum S-201, Tutor: Jonas , Teilnehmer: Alice, David)
OOP Übung Gruppe B (17.04.2025, 14:30 Uhr, Seminarraum S-202, Tutor: Sarah , Teilnehmer: Bob)
Algo Übung (18.04.2025, 11:00 Uhr, Poolraum P-301, Tutor: Tom, Teilnehmer: Alice, Carla)

=== Studenten ===
Alice(01.04.2002, alice@stud.uni.de, 123456, Bachelor Informatik, 3. Semester, Veranstaltungen: Vorlesung Objektorientierte Programmierung, Vorlesung Algorithmen und Datenstrukturen, OOP Übung Gruppe A, Algo Übung)
Bob(18.07.2001, bob@stud.uni.de, 234567, Bachelor Computer Engineering, 4. Semester, Veranstaltungen: Vorlesung Objektorientierte Programmierung, OOP Übung Gruppe B)
Carla(09.02.2000, carla@stud.uni.de, 345678, Master Wirtschaftsinformatik, 2. Semester, Veranstaltungen: Vorlesung Algorithmen und Datenstrukturen, Algo Übung)
David(25.11.2002, david@stud.uni.de, 456789, Bachelor Informatik, 3. Semester, Veranstaltungen: Vorlesung Objektorientierte Programmierung, OOP Übung Gruppe A)

=== Leistungskonten ===
Leistungskonto Alice:
  Prüfung: Vorlesung Objektorientierte Programmierung: 1.3
  Prüfung: Vorlesung Algorithmen und Datenstrukturen: 1.7

Leistungskonto Bob:
  Prüfung: Vorlesung Objektorientierte Programmierung: 2.7

Leistungskonto Carla:
  Prüfung: Vorlesung Algorithmen und Datenstrukturen: 2.0
  Abschlussarbeit: Einsatz von LLMs in der Softwareentwicklung: 1.0

Process finished with exit code 0
 */
class LehrMixin:
    """Mixin für Personen, die eine Lehrveranstaltung betreuen."""
    def __init__(self, veranstaltung, **kwargs):
        super().__init__(**kwargs)
        self.veranstaltung = veranstaltung

    def material_vorbereiten(self):
        pass

    def veranstaltung_betreuen(self):
        pass

    def __str__(self):
        return f"{super().__str__()} Ich betreue die Veranstaltung '{self.veranstaltung}'."


class Person:
    """Basisklasse für alle Personen an der Uni."""
    def __init__(self, name, alter, **kwargs):
        super().__init__(**kwargs)
        self.name = name
        self.alter = alter

    def __str__(self):
        return f"Ich bin {self.name} ({self.alter})."


class Student(Person):
    """Ein eingeschriebener Student."""
    def __init__(self, matrikelnr, studiengang, **kwargs):
        super().__init__(**kwargs)
        self.matrikelnr = matrikelnr
        self.studiengang = studiengang

    def __str__(self):
        return (f"{super().__str__()} "
                f"Ich studiere {self.studiengang} (Matrikelnr.: {self.matrikelnr}).")


class Mitarbeiter(Person):
    """Ein Mitarbeiter der Universität."""
    def __init__(self, personalnr, **kwargs):
        super().__init__(**kwargs)
        self.personalnr = personalnr

    def __str__(self):
        return (f"{super().__str__()} "
                f"Ich bin an der Universität angestellt "
                f"(Personalnr.: {self.personalnr}).")


class WissMitarbeiter(LehrMixin, Mitarbeiter):
    """Wissenschaftlicher Mitarbeiter forscht und lehrt."""
    def __init__(self, forschungsgebiet, **kwargs):
        super().__init__(**kwargs)
        self.forschungsgebiet = forschungsgebiet

    def __str__(self):
        return (f"{super().__str__()} "
                f"Ich forsche an {self.forschungsgebiet}.")


class StudHilfskraft(LehrMixin, Mitarbeiter, Student):
    """SHK = Student + Mitarbeiter."""
    def __init__(self, **kwargs):
        super().__init__(**kwargs)

    def __str__(self):
        return (f"{super().__str__()} "
                f"Ich bin eine studentische Hilfskraft.")


class Doktorand(Student, WissMitarbeiter):
    """Doktorand = Student + WissMitarbeiter."""
    def __init__(self, betreuer, **kwargs):
        super().__init__(**kwargs)
        self.betreuer = betreuer

    def __str__(self):
        return (f"{super().__str__()} "
                f"Ich bin Doktorand bei {self.betreuer}.")


# ── Test ────────────────────────────────────────────────────

personen = [
    Student(name="Alice", alter=24, matrikelnr=123456, studiengang="Informatik"),
    Mitarbeiter(name="Frau Bauer", alter=56, personalnr=1001),
    WissMitarbeiter(name="Herr Schulz", alter=38, personalnr=5001,
                    forschungsgebiet="Machine Learning",
                    veranstaltung="Einführung in KI"),
    StudHilfskraft(name="Jonas", alter=27, matrikelnr=654321,
        studiengang="Wirtschaftsinformatik", personalnr=3001,
        veranstaltung="Objektorientierte Programmierung"),
    Doktorand(name="David", alter=33, matrikelnr=111111,
                studiengang="Informatik", personalnr=5002,
                forschungsgebiet="Computer Vision",
                veranstaltung="Seminar Deep Learning",
                betreuer="Prof. Müller"),
]

for p in personen:
    print(p)
    
print()

print("── MRO (Method Resolution Order) ──")
for cls in [StudHilfskraft, Doktorand]:
    print(f"{cls.__name__}: {' → '.join(c.__name__ for c in cls.__mro__)}")
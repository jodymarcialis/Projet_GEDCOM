# Projet GEDCOM


# Auteurs:

## [MARCIALIS Jody](https://github.com/jodymarcialis)

## [BONNEMAIN Nattan](https://github.com/Noctaly)



#  But du projet


## Ce projet consiste en la lecture d'un fichier au format .gedcom, de son analyse ligne par ligne, et de l'instanciation des individus et évènements analysés par un parser.

# Notions de POO en Java présentes dans le projet


- [X] Utilisation des packages pour une bonne organisation des classes et des éléments suivants

- [X] Interfaces

- [X] Héritage

- [X] Abstraction

- [X] Encapsulation

- [X] Exceptions propres au projet

- [X] Sérialisation

- [X] JavaDoc

# Arborescence du projet


```txt
Projet_Gedcom/
├── doc
├── src
│   ├─── Event
│   │     └── Birth.java
│   │     └── Death.java
│   │     └── event.java
│   │     └── Marriage.java
│   │     └── package-info.java
│   ├─── exceptions
│   │     └── GCIOException.java
│   │     └── GenderMismatchException.java
│   │     └── MissingLinkException.java
│   │     └── MissingReferenceException.java
│   │     └── package-info.java
│   │     └── SelfPointerException.java
│   │     └── UnknownReferenceException.java
│   ├─── gedcom
│   │     └── GedcomParser.java
│   │     └── GedcomQuery.java
│   │     └── GecdomReader.java
│   │     └── package-info.java
│   ├─── Individu
│   │     └── Child.java
│   │     └── Famille.java
│   │     └── Husband.java
│   │     └── Individu.java
│   │     └── package-info.java
│   │     └── Wife.java
│   ├─── Interface
│   │     └── EventInterface.java
│   │     └── IndividuInterface.java
│   │     └── packageinfo.java.java
│   ├─── main
│   │     └── Main.java
│   │     └── Objet.java
│   │     └── package-info.java
│   └── serializedPerson
│         └── I_@I01@.ser
│         └── I_@I02@.ser
│         └── I_@I03@.ser
└── module-info.java
```

# Todo List Console App

## English

This is a simple Java console application for managing todo tasks. The project was created as a beginner-friendly portfolio project to practice core Java concepts without Spring or a database.

The app lets the user add tasks, list all tasks, mark tasks as done, delete tasks, change task status, change priority, filter tasks, and search tasks by title.

## Features

- Add a new task with title and priority
- List all tasks
- Mark a task as done
- Delete a task by id
- Change task status
- Change task priority
- Filter tasks by status
- Filter tasks by priority
- Search tasks by title

## Project Structure

```text
todoListApp/src/main/java
├── TodoListApp.java
└── com/ramonafabri/todo
    ├── model
    │   ├── Task.java
    │   ├── TaskStatus.java
    │   └── Priority.java
    ├── service
    │   └── TodoService.java
    ├── ui
    │   ├── UI.java
    │   ├── ConsoleUI.java
    │   └── TodoAppEngine.java
    └── exception
        ├── InvalidTaskException.java
        └── TaskNotFoundException.java
```

## Main Concepts Practiced

- Java classes and objects
- Lists and loops
- Enums
- Service layer logic
- Console input handling
- Custom exceptions
- Basic command parsing

## Example Commands

```text
add | Buy milk | HIGH
add | Study Java | MEDIUM
list
done | 1
status | 2 | IN_PROGRESS
priority | 1 | LOW
filter-status | TODO
filter-priority | HIGH
search | milk
delete | 1
quit
```

## Hungarian / Magyar

Ez egy egyszeru Java konzolos todo lista alkalmazas. A projekt celja, hogy gyakorolja az alap Java ismereteket Spring es adatbazis nelkul.

Az alkalmazasban a felhasznalo feladatokat tud hozzaadni, listazni, keszre allitani, torolni, statuszt es prioritast modositani, szurni, valamint cim alapjan keresni.

## Funkciok

- Uj feladat hozzaadasa cimmel es prioritassal
- Osszes feladat listazasa
- Feladat keszre allitasa
- Feladat torlese id alapjan
- Feladat statuszanak modositasa
- Feladat prioritasanak modositasa
- Szures statusz alapjan
- Szures prioritas alapjan
- Kereses feladat cim alapjan

## Projekt felepitese

```text
model
```

A feladatokhoz tartozo osztalyok es enumok vannak itt, peldaul `Task`, `TaskStatus` es `Priority`.

```text
service
```

Itt talalhato a `TodoService`, ami az alkalmazas fo uzleti logikajat kezeli.

```text
ui
```

Itt van a konzolos felulet es az alkalmazas motorja. A `TodoAppEngine` olvassa be a parancsokat, majd meghivja a service metodusait.

```text
exception
```

Egyedi hibak helye, peldaul ha egy feladat nem talalhato.

## Pelda parancsok

```text
add | Buy milk | HIGH
list
done | 1
status | 1 | IN_PROGRESS
priority | 1 | MEDIUM
filter-status | DONE
filter-priority | HIGH
search | milk
delete | 1
quit
```

## Future Improvements

- Add unit tests with JUnit
- Save and load tasks from a file
- Add due date support in commands
- Improve validation and error messages

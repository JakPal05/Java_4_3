# Running the project

This is a Java console application, not a web server. Press **Run** and read its output in the Console. It finishes after printing the student list.

The `Start application` workflow compiles the three source files and runs `Main`:

```sh
javac -d . src/main/java/Main.java src/main/java/Service.java src/main/java/Student.java && java -cp . Main
```

Run from the project root so the program uses the existing `db.txt`.
Each run appends the two preset students from `Main` to `db.txt`, including duplicates, and then prints all stored students.

The Java module configured in `.replit` supplies the JDK and development tools; `replit.nix` needs no extra packages. No secrets or external services are required to run this program.

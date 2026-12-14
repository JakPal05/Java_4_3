import java.io.IOException;
import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    try {
      Service s = new Service();
      Scanner scanner = new Scanner(System.in);
      boolean running = true;

      while (running) {
        System.out.println("\nWybierz opcję:");
        System.out.println("1 - Dodaj nowego studenta");
        System.out.println("2 - Wypisz wszystkich studentów");
        System.out.println("3 - Wyszukaj studenta po imieniu");
        System.out.println("0 - Wyjdź");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
          case 1:
            System.out.println("Podaj imię studenta:");
            String name = scanner.nextLine();

            System.out.println("Podaj nazwisko studenta:");
            String lastName = scanner.nextLine();

            System.out.println("Podaj wiek studenta:");
            int age = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Podaj datę urodzenia (np. DD-MM-RRRR):");
            String dob = scanner.nextLine();

            s.addStudent(new Student(name, lastName, age, dob));
            System.out.println("Student został dodany.");
            break;

          case 2:
            var students = s.getStudents();
            System.out.println("\nLista studentów w bazie:");
            for (Student current : students) {
              System.out.println(current.ToString());
            }
            break;

          case 3:
            System.out.println("Podaj imię studenta do wyszukania:");
            String searchName = scanner.nextLine();
            Student found = s.findStudentByName(searchName);
            if (found != null) {
              System.out.println("Znaleziono: " + found.ToString());
            } else {
              System.out.println("Nie znaleziono studenta o podanym imieniu.");
            }
            break;

          case 0:
            running = false;
            System.out.println("Zamykanie programu...");
            break;

          default:
            System.out.println("Nieznana opcja. Spróbuj ponownie.");
        }
      }
      scanner.close();
    } catch (IOException e) {
      System.out.println("Błąd operacji na pliku: " + e.getMessage());
    }
  }
}
public class Student {

  private String Name;
  private String LastName;
  private int Age;
  private String DateOfBirth;

  public Student(String name, String lastName, int age, String dateOfBirth) {
    Name = name;
    LastName = lastName;
    Age = age;
    DateOfBirth = dateOfBirth;
  }

  public String GetName() { return Name; }
  public String GetLastName() { return LastName; }
  public int GetAge() { return Age; }
  public String GetDateOfBirth() { return DateOfBirth; }

  public String ToString() {
    return Name + " " + LastName + " " + Integer.toString(Age) + " " + DateOfBirth;
  }

  public static Student Parse(String str) {
    String[] data = str.split(" ");
    if (data.length != 4) {
      return new Student("Parse", "Error", -1, "00-00-0000");
    }
    return new Student(data[0], data[1], Integer.parseInt(data[2]), data[3]);
  }
}
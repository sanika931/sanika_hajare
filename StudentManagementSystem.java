import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.io.*;

class Student {


private int rollNo;
private String name;
private String course;
private double marks;

public Student(int rollNo, String name, String course, double marks) {
    this.rollNo = rollNo;
    this.name = name;
    this.course = course;
    this.marks = marks;
}

public int getRollNo() {
    return rollNo;
}

public void setRollNo(int rollNo) {
    this.rollNo = rollNo;
}

public String getName() {
    return name;
}

public void setName(String name) {
    this.name = name;
}

public String getCourse() {
    return course;
}

public void setCourse(String course) {
    this.course = course;
}

public double getMarks() {
    return marks;
}

public void setMarks(double marks) {
    this.marks = marks;
}

public void display() {
    System.out.println("Roll  : " + rollNo);
    System.out.println("Name  : " + name);
    System.out.println("Course: " + course);
    System.out.println("Marks : " + marks);
    System.out.println("-----------------------");
}


}

class StudentManagementSystem {


static final String FILE_NAME = "students.txt";


// ================= SAVE DATA =================

public static void saveToFile(ArrayList<Student> studentList) {

    try {

        FileWriter writer = new FileWriter(FILE_NAME);

        for (Student s : studentList) {

            writer.write(
                    s.getRollNo() + "," +
                    s.getName() + "," +
                    s.getCourse() + "," +
                    s.getMarks() + "\n"
            );
        }

        writer.close();

        System.out.println("Data saved successfully!");

    } catch (IOException e) {

        System.out.println("Error while saving data: " + e.getMessage());
    }
}


// ================= LOAD DATA =================

public static void loadFromFile(ArrayList<Student> studentList) {

    File file = new File(FILE_NAME);

    if (!file.exists()) {

        System.out.println("students.txt file not found.");
        return;
    }

    try {

        BufferedReader reader =
                new BufferedReader(new FileReader(file));

        String line;

        while ((line = reader.readLine()) != null) {

            line = line.trim();

            if (line.isEmpty()) {
                continue;
            }

            String[] data = line.split(",");

            if (data.length == 4) {

                int rollNo =
                        Integer.parseInt(data[0].trim());

                String name =
                        data[1].trim();

                String course =
                        data[2].trim();

                double marks =
                        Double.parseDouble(data[3].trim());


                studentList.add(
                        new Student(
                                rollNo,
                                name,
                                course,
                                marks
                        )
                );
            }
        }

        reader.close();

        System.out.println(
                studentList.size() +
                " students loaded successfully!"
        );

    } catch (IOException | NumberFormatException e) {

        System.out.println(
                "Error while loading data: " +
                e.getMessage()
        );
    }
}


// ================= MAIN =================

public static void main(String[] args) {

    ArrayList<Student> studentList =
            new ArrayList<>();

    Scanner scanner =
            new Scanner(System.in);


    // File मधून existing students load करा
    loadFromFile(studentList);


    int choice = 0;


    while (choice != 6) {

        System.out.println(
                "\n******** STUDENT MANAGEMENT SYSTEM ********"
        );

        System.out.println("1. Add Student");
        System.out.println("2. Display Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");

        System.out.print("Enter Choice: ");


        // ================= MENU EXCEPTION =================

        try {

            choice = scanner.nextInt();
            scanner.nextLine();

        } catch (InputMismatchException e) {

            System.out.println(
                    "Error: Please enter a number between 1 and 6."
            );

            scanner.nextLine();
            continue;
        }


        switch (choice) {


            // ================= ADD =================

            case 1:

                try {

                    System.out.print("Enter Roll No: ");
                    int rollNo = scanner.nextInt();
                    scanner.nextLine();


                    if (rollNo <= 0) {

                        System.out.println(
                                "Error: Roll No must be greater than 0."
                        );

                        break;
                    }


                    boolean isExist = false;

                    for (Student s : studentList) {

                        if (s.getRollNo() == rollNo) {

                            isExist = true;
                            break;
                        }
                    }


                    if (isExist) {

                        System.out.println(
                                "Error: Student with this Roll No already exists!"
                        );

                        break;
                    }


                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();


                    if (name.trim().isEmpty()) {

                        System.out.println(
                                "Error: Name cannot be empty."
                        );

                        break;
                    }


                    System.out.print("Enter Course: ");
                    String course = scanner.nextLine();


                    if (course.trim().isEmpty()) {

                        System.out.println(
                                "Error: Course cannot be empty."
                        );

                        break;
                    }


                    System.out.print("Enter Marks: ");
                    double marks = scanner.nextDouble();


                    if (marks < 0 || marks > 100) {

                        System.out.println(
                                "Error: Marks must be between 0 and 100."
                        );

                        break;
                    }


                    studentList.add(
                            new Student(
                                    rollNo,
                                    name,
                                    course,
                                    marks
                            )
                    );


                    saveToFile(studentList);


                    System.out.println(
                            "Student added successfully!"
                    );


                } catch (InputMismatchException e) {

                    System.out.println(
                            "Error: Invalid input!"
                    );

                    scanner.nextLine();
                }

                break;


            // ================= DISPLAY =================

            case 2:

                if (studentList.isEmpty()) {

                    System.out.println(
                            "No students found."
                    );

                } else {

                    System.out.println(
                            "\n--- Student Records ---"
                    );

                    for (Student s : studentList) {

                        s.display();
                    }
                }

                break;


            // ================= SEARCH =================

            case 3:

                try {

                    System.out.print(
                            "Enter Roll No to search: "
                    );

                    int searchRoll =
                            scanner.nextInt();


                    boolean found = false;


                    for (Student s : studentList) {

                        if (s.getRollNo() == searchRoll) {

                            System.out.println(
                                    "\n[ Student Found ]"
                            );

                            s.display();

                            found = true;
                            break;
                        }
                    }


                    if (!found) {

                        System.out.println(
                                "Student Not Found!"
                        );
                    }


                } catch (InputMismatchException e) {

                    System.out.println(
                            "Error: Roll No must be a number."
                    );

                    scanner.nextLine();
                }

                break;


            // ================= UPDATE =================

            case 4:

                try {

                    System.out.print(
                            "Enter Roll No to update: "
                    );

                    int updateRoll =
                            scanner.nextInt();

                    scanner.nextLine();


                    boolean updateFound = false;


                    for (Student s : studentList) {

                        if (s.getRollNo() == updateRoll) {

                            System.out.print(
                                    "Enter New Name: "
                            );

                            String newName =
                                    scanner.nextLine();


                            System.out.print(
                                    "Enter New Course: "
                            );

                            String newCourse =
                                    scanner.nextLine();


                            System.out.print(
                                    "Enter New Marks: "
                            );

                            double newMarks =
                                    scanner.nextDouble();


                            if (newMarks < 0 ||
                                    newMarks > 100) {

                                System.out.println(
                                        "Marks must be between 0 and 100."
                                );

                                break;
                            }


                            s.setName(newName);
                            s.setCourse(newCourse);
                            s.setMarks(newMarks);


                            saveToFile(studentList);


                            System.out.println(
                                    "Student updated successfully!"
                            );


                            updateFound = true;

                            break;
                        }
                    }


                    if (!updateFound) {

                        System.out.println(
                                "Student with this Roll No not found!"
                        );
                    }


                } catch (InputMismatchException e) {

                    System.out.println(
                            "Error: Invalid input!"
                    );

                    scanner.nextLine();
                }

                break;


            // ================= DELETE =================

            case 5:

                try {

                    System.out.print(
                            "Enter Roll No to delete: "
                    );

                    int deleteRoll =
                            scanner.nextInt();


                    boolean deleteFound = false;


                    for (int i = 0;
                         i < studentList.size();
                         i++) {

                        if (studentList.get(i)
                                .getRollNo() == deleteRoll) {

                            studentList.remove(i);

                            saveToFile(studentList);


                            System.out.println(
                                    "Student removed successfully!"
                            );


                            deleteFound = true;

                            break;
                        }
                    }


                    if (!deleteFound) {

                        System.out.println(
                                "Student with this Roll No not found!"
                        );
                    }


                } catch (InputMismatchException e) {

                    System.out.println(
                            "Error: Roll No must be a number."
                    );

                    scanner.nextLine();
                }

                break;


            // ================= EXIT =================

            case 6:

                System.out.println(
                        "Thank you for using Student Management System!"
                );

                break;


            // ================= DEFAULT =================

            default:

                System.out.println(
                        "Invalid option! Please choose between 1 and 6."
                );
        }
    }


    scanner.close();
}


}

import java.util.Scanner;

public class Main {

    StudentManager manager = new StudentManager();
    Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new Main().run();
    }

    public void run() {
        generalWhileLoop:
        while (true) {
            menu();
            int userInput = getUserInput();
            switch (userInput) {
                case 1: {
                    addWhileLoop:
                    while (true) {
                        addMenu();
                        try {
                            userInput = scanner.nextInt();
                            scanner.nextLine();
                        } catch (Exception e) {
                            System.out.println("Invalid input!\nPlease enter a number.");
                            scanner.nextLine();
                            continue;
                        }
                        switch (userInput) {
                            case 1: {
                                addStudent();
                                break;
                            }
                            case 2: {
                                showAllStudents();
                                addApGrade();
                                break;
                            }
                            case 3: {
                                showAllStudents();
                                addNumOfPresentSession();
                                break;
                            }
                            case 4: {
                                break addWhileLoop;
                            }
                            default: {
                                System.out.println("You entered a wrong number.");
                            }
                        }
                    }
                    break;
                }
                case 2: {
                    showWhileLoop:
                    while (true) {
                        showMenu();
                        userInput = getUserInput();
                        switch (userInput) {
                            case 1: {
                                showAllStudents();
                                break;
                            }
                            case 2: {
                                showAllApGrade();
                                break;
                            }
                            case 3: {
                                showNumOfAllPresentSession();
                                break;
                            }
                            case 4: {
                                showAllInfo();
                                break;
                            }
                            case 5: {
                                showAllStudents();
                                showAStudentInfo();
                                break;
                            }
                            case 6: {
                                break showWhileLoop;
                            }
                            default: {
                                System.out.println("You entered a wrong number.");
                            }
                        }
                    }
                    break;
                }
                case 3: {
                    editWhileLoop:
                    while (true) {
                        editMenu();
                        userInput = getUserInput();
                        switch (userInput) {
                            case 1: {
                                showAllStudents();
                                editStudentName();
                                break;
                            }
                            case 2: {
                                showAllStudents();
                                editStudentID();
                                break;
                            }
                            case 3: {
                                showAllApGrade();
                                editApGrade();
                                break;
                            }
                            case 4: {
                                showNumOfAllPresentSession();
                                editNumOfPresentSession();
                                break;
                            }
                            case 5: {
                                break editWhileLoop;
                            }
                            default: {
                                System.out.println("You entered a wrong number.");
                            }
                        }
                    }
                    break;
                }
                case 4: {
                    sortWhileLoop:
                    while (true) {
                        sortMenu();
                        userInput = getUserInput();
                        switch (userInput) {
                            case 1: {
                                ascendAndDescendSortMenu();
                                userInput = getUserInput();
                                switch (userInput) {
                                    case 1: {
                                        ascendSortByAlphabet();
                                        showAllStudents();
                                        break;
                                    }
                                    case 2: {
                                        descendSortByAlphabet();
                                        showAllStudents();
                                        break;
                                    }
                                    case 3: {
                                        break;
                                    }
                                    default: {
                                        System.out.println("You entered a wrong number.");
                                    }
                                }
                                break;
                            }
                            case 2: {
                                ascendAndDescendSortMenu();
                                userInput = getUserInput();
                                switch (userInput) {
                                    case 1: {
                                        ascendSortByStudentID();
                                        showAllStudents();
                                        break;
                                    }
                                    case 2: {
                                        descendSortByStudentID();
                                        showAllStudents();
                                        break;
                                    }
                                    case 3: {
                                        break;
                                    }
                                    default: {
                                        System.out.println("You entered a wrong number.");
                                    }
                                }
                                break;
                            }
                            case 3: {
                                ascendAndDescendSortMenu();
                                userInput = getUserInput();
                                switch (userInput) {
                                    case 1: {
                                        ascendSortByApGrade();
                                        showAllStudents();
                                        break;
                                    }
                                    case 2: {
                                        descendSortByApGrade();
                                        showAllStudents();
                                        break;
                                    }
                                    case 3: {
                                        break;
                                    }
                                    default: {
                                        System.out.println("You entered a wrong number.");
                                    }
                                }
                                break;
                            }
                            case 4: {
                                ascendAndDescendSortMenu();
                                userInput = getUserInput();
                                switch (userInput) {
                                    case 1: {
                                        ascendSortByNumOfPresentSession();
                                        showAllStudents();
                                        break;
                                    }
                                    case 2: {
                                        descendSortByNumOfPresentSession();
                                        showAllStudents();
                                        break;
                                    }
                                    case 3: {
                                        break;
                                    }
                                    default: {
                                        System.out.println("You entered a wrong number.");
                                    }
                                }
                                break;
                            }
                            case 5: {
                                break sortWhileLoop;
                            }
                            default: {
                                System.out.println("You entered a wrong number.");
                            }
                        }
                    }
                    break;
                }
                case 5: {
                    removeWhileLoop:
                    while (true) {
                        removeMenu();
                        userInput = getUserInput();
                        switch (userInput) {
                            case 1: {
                                showAllStudents();
                                removeAStudent();
                                break;
                            }
                            case 2: {
                                showAllStudents();
                                removeApGrade();
                                break;
                            }
                            case 3: {
                                showAllStudents();
                                removeNumOfPresentSession();
                                break;
                            }
                            case 4: {
                                removeAllStudents();
                                break;
                            }
                            case 5: {
                                removeAllApGrades();
                                break;
                            }
                            case 6: {
                                removeAllNumOfPresentSession();
                                break;
                            }
                            case 7: {
                                break removeWhileLoop;
                            }
                            default: {
                                System.out.println("You entered a wrong number.");
                            }
                        }
                    }
                    break;
                }
                case 6: {
                    break generalWhileLoop;
                }
                default: {
                    System.out.println("You entered a wrong number.");
                }
            }
        }
    }

    public void menu() {
        System.out.println("""
                ------------------
                1.Add
                2.Show
                3.Edit
                4.Sort
                5.Remove
                6.Exit
                ------------------
                """);
    }

    public void addMenu() {
        System.out.println("""
                ------------------
                1.Add a student
                2.Add a student's Ap grade
                3.Add the number of student's present sessions
                4.Exit
                ------------------
                """);
    }

    public void showMenu() {
        System.out.println("""
                ------------------
                1.Show all students
                2.Show all student's Ap grades
                3.Show the number of all student's present session
                4.Show all student's information
                5.Show a specific student's information
                6.Exit
                ------------------
                """);
    }

    public void editMenu() {
        System.out.println("""
                ------------------
                1.Edit a student's name
                2.Edit a student's ID
                3.Edit a student's Ap grade
                4.Edit the number of a student's present session
                5.Exit
                ------------------
                """);
    }

    public void sortMenu() {
        System.out.println("""
                ------------------
                1.Sort by alphabet
                2.Sort by student ID
                3.Sort by student's Ap grade
                4.Sort by the number of student's present session
                5.Exit
                ------------------
                """);
    }

    public void ascendAndDescendSortMenu() {
        System.out.println("""
                ------------------
                1.Ascending sort
                2.Descending sort
                3.Exit
                ------------------
                """);
    }

    public void removeMenu() {
        System.out.println("""
                ------------------
                1.Remove a student
                2.Remove a student's AP grade
                3.Remove the number of a student's present session
                4.Remove all students
                5.Remove all student's AP grade
                6.Remove the number of all student's present session
                7.Exit
                ------------------
                """);
    }

    public int getUserInput() {
        int userInput = 0;
        boolean valid = false;
        while (!valid) {
            try {
                userInput = scanner.nextInt();
                scanner.nextLine();
                valid = true;
            } catch (Exception e) {
                System.out.println("Invalid input!\nPlease enter a number.");
                scanner.nextLine();
            }
        }
        return userInput;
    }

    public String getStudentName() {
        System.out.print("Enter student's name: ");
        return scanner.nextLine();
    }

    public int getStudentID() {
        int id = 0;
        boolean valid = false;
        while (!valid) {
            try {
                System.out.print("Enter student's ID: ");
                id = scanner.nextInt();
                scanner.nextLine();
                valid = true;
            } catch (Exception e) {
                System.out.println("Invalid input!\nPlease enter a number");
                scanner.nextLine();
            }
        }
        return id;
    }

    public double getApGrade() {
        double grade = 0;
        boolean valid = false;
        while (!valid) {
            try {
                System.out.print("Enter student's AP grade: ");
                grade = scanner.nextDouble();
                scanner.nextLine();
                valid = true;
            } catch (Exception e) {
                System.out.println("Invalid input!\nPlease enter a number.");
                scanner.nextLine();
            }
        }
        return grade;
    }

    public int getNumOfPresentSession() {
        int session = 0;
        boolean valid = false;
        while (!valid) {
            try {
                System.out.print("Enter the number of student's present sessions: ");
                session = scanner.nextInt();
                scanner.nextLine();
                valid = true;
            } catch (Exception e) {
                System.out.println("Invalid input!\nPlease enter a number");
                scanner.nextLine();
            }
        }
        return session;
    }

    public int getIndex() {
        int index = 0;
        boolean valid = false;
        while (!valid) {
            try {
                System.out.print("Enter the number of student: ");
                index = scanner.nextInt();
                scanner.nextLine();
                if (index >= 1 && index <= manager.size()) {
                    valid = true;
                } else {
                    System.out.println("Invalid index! Please enter a number between 1 and " + manager.size());
                }
            } catch (Exception e) {
                System.out.println("Invalid input!\nPlease enter a number.");
                scanner.nextLine();
            }
        }
        return index - 1;
    }

    public void addStudent() {
        String name = getStudentName();
        int id = getStudentID();
        if (manager.isIdUnique(id)) {
            manager.add1(new Student(name, id));
            System.out.println("New student added.");
        } else {
            System.out.println("Invalid ID!\nThis ID already exist.");
        }

    }

    public void addApGrade() {
        if(!manager.isEmpty()) {
            int number = getIndex();
            double grade = getApGrade();
            manager.add2(number, grade);
        } else {
            System.out.println("List is empty.");
        }
    }

    public void addNumOfPresentSession() {
        if (!manager.isEmpty()) {
            int number = getIndex();
            int numOfPresentSession = getNumOfPresentSession();
            manager.add3(number, numOfPresentSession);
        } else {
            System.out.println("List is empty.");
        }
    }

    public void showAllStudents() {
        if (!manager.isEmpty()) {
            System.out.println("Student's List:");
            manager.show1();
        } else {
            System.out.println("List is empty.");
        }
    }

    public void showAllApGrade() {
        if (!manager.isEmpty()) {
            System.out.println("Student's List:");
            manager.show2();
        } else {
            System.out.println("List is empty.");
        }
    }

    public void showNumOfAllPresentSession() {
        if (!manager.isEmpty()) {
            System.out.println("Student's List:");
            manager.show3();
        } else {
            System.out.println("List is empty.");
        }
    }

    public void showAllInfo() {
        if (!manager.isEmpty()) {
            System.out.println("Student's List:");
            manager.show4();
        } else {
            System.out.println("List is empty.");
        }
    }

    public void showAStudentInfo() {
        if (!manager.isEmpty()) {
            int number = getIndex();
                try {
                    manager.show5(number);
                } catch (IndexOutOfBoundsException e) {
                    System.out.println("Invalid index!\nPlease enter a number between 1 and " + manager.size());
                }

        } else {
            System.out.println("List is empty.");
        }
    }

    public void editStudentName() {
        if (!manager.isEmpty()) {
            int number = getIndex();
                try {
                    String name = getStudentName();
                    manager.edit1(number, name);
                    System.out.println("Student's name edited.");
                } catch (IndexOutOfBoundsException e) {
                    System.out.println("Invalid index!\nPlease enter a number between 1 and " + manager.size());
                }

        }
    }

    public void editStudentID() {
        if (!manager.isEmpty()) {
            int number = getIndex();
                try {
                    int id = getStudentID();
                    if (manager.isIdUnique(id)) {
                        manager.edit2(number, id);
                        System.out.println("Student's ID edited.");
                    } else {
                        System.out.println("You can't edit!\nA student with same ID already exist.");
                    }
                } catch (IndexOutOfBoundsException e) {
                    System.out.println("Invalid index!\nPlease enter a number between 1 and " + manager.size());
                }
        }
    }

    public void editApGrade() {
        if (!manager.isEmpty()) {
            int number = getIndex();
                try {
                    double grade = getApGrade();
                    manager.edit3(number, grade);
                    System.out.println("Student's AP grade edited.");
                } catch (IndexOutOfBoundsException e) {
                    System.out.println("Invalid index!\nPlease enter a number between 1 and " + manager.size());
                }

        }
    }

    public void editNumOfPresentSession() {
        if (!manager.isEmpty()) {
            int number = getIndex();
                try {
                    int numOfPresentSession = getNumOfPresentSession();
                    manager.edit4(number, numOfPresentSession);
                    System.out.println("Student edited.");
                } catch (IndexOutOfBoundsException e) {
                    System.out.println("Invalid index!\nPlease enter a number between 1 and " + manager.size());
                }

        }
    }

    public void ascendSortByAlphabet() {
        if (!manager.isEmpty()) {
            manager.ascendSort1();
            System.out.println("List sorted.");
        } else {
            System.out.println("List is empty.");
        }
    }

    public void descendSortByAlphabet() {
        if (!manager.isEmpty()) {
            manager.descendSort1();
            System.out.println("List sorted.");
        } else {
            System.out.println("List is empty.");
        }
    }

    public void ascendSortByStudentID() {
        if (!manager.isEmpty()) {
            manager.ascendSort2();
            System.out.println("List sorted.");
        } else {
            System.out.println("List is empty.");
        }
    }

    public void descendSortByStudentID() {
        if (!manager.isEmpty()) {
            manager.descendSort2();
            System.out.println("List sorted.");
        } else {
            System.out.println("List is empty.");
        }
    }

    public void ascendSortByApGrade() {
        if (!manager.isEmpty()) {
            manager.ascendSort3();
            System.out.println("List sorted.");
        } else {
            System.out.println("List is empty.");
        }
    }

    public void descendSortByApGrade() {
        if (!manager.isEmpty()) {
            manager.descendSort3();
            System.out.println("List sorted.");
        } else {
            System.out.println("List is empty.");
        }
    }

    public void ascendSortByNumOfPresentSession() {
        if (!manager.isEmpty()) {
            manager.ascendSort4();
            System.out.println("List sorted.");
        } else {
            System.out.println("List is empty.");
        }
    }

    public void descendSortByNumOfPresentSession() {
        if (!manager.isEmpty()) {
            manager.descendSort4();
            System.out.println("List sorted.");
        } else {
            System.out.println("List is empty.");
        }
    }

    public void removeAStudent() {
        if (!manager.isEmpty()) {
            try {
                int studentID = getStudentID();
                int sizeBeforeRemove = manager.size();
                manager.remove1(studentID);
                if (manager.size() < sizeBeforeRemove) {
                    System.out.println("Student removed.");
                } else {
                    System.out.println("Student not found!");
                }
            } catch (Exception e) {
                System.out.println("An error occurred while removing student.");
                scanner.nextLine();
            }
        }
    }

    public void removeApGrade() {
        if (!manager.isEmpty()) {
            try {
                int number = getIndex();
                manager.remove2(number);
                System.out.println("Student's AP grade removed.");
            } catch (Exception e) {
                System.out.println("An error occurred while removing student's AP grade.");
                scanner.nextLine();
            }
        }
    }

    public void removeNumOfPresentSession() {
        if (!manager.isEmpty()) {
            try {
                int number = getIndex();
                manager.remove3(number);
                System.out.println("Number of student's present session removed.");
            } catch (Exception e) {
                System.out.println("An error occurred while removing number of student's present session.");
                scanner.nextLine();
            }
        }
    }

    public void removeAllStudents() {
        if (!manager.isEmpty()) {
            System.out.println("Are you sure? (Y/N)");
            String check = scanner.nextLine();
            if (check.equals("Y")) {
                manager.remove4();
                System.out.println("List removed.");
            } else {
                System.out.println("Removing operation canceled.");
            }
        } else {
            System.out.println("List is empty.");
        }
    }

    public void removeAllApGrades() {
        if (!manager.isEmpty()) {
            System.out.println("Are you sure? (Y/N)");
            String check = scanner.nextLine();
            if (check.equals("Y")) {
                manager.remove5();
                System.out.println("All student's AP grades removed.");
            } else {
                System.out.println("Removing operation canceled.");
            }
        } else {
            System.out.println("List is empty.");
        }
    }

    public void removeAllNumOfPresentSession() {
        if (!manager.isEmpty()) {
            System.out.println("Are you sure? (Y/N)");
            String check = scanner.nextLine();
            if (check.equals("Y")) {
                manager.remove6();
                System.out.println("All number of student's present sessions removed.");
            } else {
                System.out.println("Removing operation canceled.");
            }
        } else {
            System.out.println("List is empty.");
        }
    }
}

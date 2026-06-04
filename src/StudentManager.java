import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    public boolean isEmpty() {
        return students.isEmpty();
    }

    public int size() {
        return students.size();
    }

    public boolean isIdUnique(int id) {
        boolean check = true;
        for (Student s : students) {
            if (s.getStudentId() == id) {
                check = false;
                break;
            }
        }
        return check;
    }

    public void add1(Student student) {
        students.add(student);
    }

    public void add2(int index, double grade) {
        if (!students.get(index).hasApGrade()) {
            students.get(index).setApGrade(grade);
            System.out.println("AP grade added.");
        } else {
            System.out.println("AP grade already exists!\nUse edit option to change it.");
        }
    }

    public void add3(int index, int numOfPresentSession) {
        if (!students.get(index).hasNumOfPresentSessions()) {
            students.get(index).setNumOfPresentSessions(numOfPresentSession);
            System.out.println("Number of present sessions added.");
        } else {
            System.out.println("Number of present sessions already exists!\nUse edit option to change it.");
        }
    }

    public void show1() {
        int index = 1;
        for (Student s : students) {
            System.out.println(index +
                    ": [" + s.getFullName() +
                    ", " + s.getStudentId() + "]");
            index++;
        }
    }

    public void show2() {
        int index = 1;
        for (Student s : students) {
            System.out.print(index + ": [" + s.getFullName() + ", " + s.getStudentId() + ", ");
            if (s.hasApGrade()) {
                System.out.print(s.getApGrade());
            } else {
                System.out.print("_");
            }
            System.out.println("]");
            index++;
        }
    }

    public void show3() {
        int index = 1;
        for (Student s : students) {
            System.out.print(index + ": [" + s.getFullName() + ", " + s.getStudentId() + ", ");
            if (s.hasNumOfPresentSessions()) {
                System.out.print(s.getNumOfPresentSessions());
            } else {
                System.out.print("_");
            }
            System.out.println("]");
            index++;
        }
    }

    public void show4() {
        int index = 1;
        for (Student s : students) {
            System.out.print(index + ": [" + s.getFullName() + ", " + s.getStudentId() + ", ");
            if (s.hasApGrade()) {
                System.out.print(s.getApGrade());
            } else {
                System.out.print("_");
            }
            System.out.print(", ");
            if (s.hasNumOfPresentSessions()) {
                System.out.print(s.getNumOfPresentSessions());
            } else {
                System.out.print("_");
            }
            System.out.println("]");
            index++;
        }
    }

    public void show5(int index) {
        Student s = students.get(index);
        System.out.print("[" + s.getFullName() + ", " + s.getStudentId() + ", ");
        if (s.hasApGrade()) {
            System.out.print(s.getApGrade());
        } else {
            System.out.print("_");
        }
        System.out.print(", ");
        if (s.hasNumOfPresentSessions()) {
            System.out.print(s.getNumOfPresentSessions());
        } else {
            System.out.print("_");
        }
        System.out.println("]");
    }

    public void edit1(int index, String name) {
        students.get(index).setFullName(name);
    }

    public void edit2(int index, int id) {
        students.get(index).setStudentId(id);
    }

    public void edit3(int index, double apGrade) {
        students.get(index).setApGrade(apGrade);
    }

    public void edit4(int index, int numOfPresentSession) {
        students.get(index).setNumOfPresentSessions(numOfPresentSession);
    }

    public void ascendSort1() {
        students.sort((s1, s2) -> s1.getFullName().compareTo(s2.getFullName()));
    }

    public void descendSort1() {
        students.sort((s1, s2) -> s2.getFullName().compareTo(s1.getFullName()));
    }

    public void ascendSort2() {
        students.sort((s1, s2) -> s1.getStudentId() - s2.getStudentId());
    }

    public void descendSort2() {
        students.sort((s1, s2) -> s2.getStudentId() - s1.getStudentId());
    }

    public void ascendSort3() {
        students.sort((s1, s2) -> {
            if (s1.getApGrade() == null && s2.getApGrade() == null) return 0;
            if (s1.getApGrade() == null) return 1;
            if (s2.getApGrade() == null) return -1;
            return Double.compare(s1.getApGrade(), s2.getApGrade());
        });
    }

    public void descendSort3() {
        students.sort((s1, s2) -> {
            if (s1.getApGrade() == null && s2.getApGrade() == null) return 0;
            if (s1.getApGrade() == null) return 1;
            if (s2.getApGrade() == null) return -1;
            return Double.compare(s2.getApGrade(), s1.getApGrade());
        });
    }

    public void ascendSort4() {
        students.sort((s1, s2) -> {
            if (s1.getNumOfPresentSessions() == null && s2.getNumOfPresentSessions() == null) return 0;
            if (s1.getNumOfPresentSessions() == null) return 1;
            if (s2.getNumOfPresentSessions() == null) return -1;
            return s1.getNumOfPresentSessions() - s2.getNumOfPresentSessions();
        });
    }

    public void descendSort4() {
        students.sort((s1, s2) -> {
            if (s1.getNumOfPresentSessions() == null && s2.getNumOfPresentSessions() == null) return 0;
            if (s1.getNumOfPresentSessions() == null) return 1;
            if (s2.getNumOfPresentSessions() == null) return -1;
            return s2.getNumOfPresentSessions() - s1.getNumOfPresentSessions();
        });
    }

    public void remove1(int id) {
        students.removeIf(s -> s.getStudentId() == id);
    }

    public void remove2(int index) {
        students.get(index).setApGrade(null);
    }

    public void remove3(int index) {
        students.get(index).setNumOfPresentSessions(null);
    }

    public void remove4() {
        students.clear();
    }

    public void remove5() {
        for (Student s : students) {
            s.setApGrade(null);
        }
    }

    public void remove6() {
        for (Student s : students) {
            s.setNumOfPresentSessions(null);
        }
    }
}

package day3;

class Student {
    private String name;
    private double marks;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getMarks() { return marks; }
    public void setMarks(double marks) { this.marks = marks; }

    public String calculateGrade() {
        return (marks >= 50) ? "Pass" : "Fail";
    }
}

class GraduateStudent extends Student {
    @Override
    public String calculateGrade() {
        double total = getMarks() + 10; 
        return (total >= 60) ? "Graduate Distinction" : "Graduate Pass";
    }
}

public class sec1_5 {
    public static void main(String[] args) {
        GraduateStudent grad = new GraduateStudent();
        grad.setName("John Doe");
        grad.setMarks(55);
        System.out.println(grad.getName() + " Grade: " + grad.calculateGrade());
    }
}

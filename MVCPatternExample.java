class Student{
    private String name;
    private String rollNo;

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name=name;
    }

    public String getRollNo(){
        return rollNo;
    }

    public void setRollNo(String rollNo){
        this.rollNo=rollNo;
    }
}

class StudentView{
    public void printStudentDetails(String name,String rollNo){
        System.out.println("Student Details");
        System.out.println("Name: "+name);
        System.out.println("Roll No: "+rollNo);
    }
}

class StudentController{
    private Student model;
    private StudentView view;

    public StudentController(Student model,StudentView view){
        this.model=model;
        this.view=view;
    }

    public void setStudentName(String name){
        model.setName(name);
    }

    public void setStudentRollNo(String rollNo){
        model.setRollNo(rollNo);
    }

    public void updateView(){
        view.printStudentDetails(model.getName(),model.getRollNo());
    }
}

public class MVCPatternExample{
    public static void main(String[] args){
        Student student=new Student();
        student.setName("Harini");
        student.setRollNo("23EER024");

        StudentView view=new StudentView();

        StudentController controller=
                new StudentController(student,view);

        controller.updateView();
    }
}
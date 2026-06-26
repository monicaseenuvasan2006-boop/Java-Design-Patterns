package MVCDesignPattern;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StudentController stu=new StudentController(new Student(101,"Moni","A"), new StudentView());
		stu.updateView();
		stu.setStudentGrade("O");
		stu.updateView();
		stu.setStudentName("Monica");
		stu.updateView();
		

	}

}

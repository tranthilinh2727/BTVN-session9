package Exercise1.entity.presentasion;
import Exercise1.entity.presentasion.ra.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentManagement {
    static List<Student> studentList=new ArrayList<>();
    public  static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
    do {
    //In menu
        System.out.println("\n*********************QUẢN LÝ SINH VIÊN********************\n" +
                "\n" +
                "1. Hiển thị danh sách sinh viên\n" +
                "\n" +
                "2. Thêm sinh viên\n" +
                "\n" +
                "3. Cập nhật thông tin sinh viên theo mã sinh viên\n" +
                "\n" +
                "4. Xóa sinh viên theo mã sinh viên\n" +
                "\n" +
                "5. Tìm sinh viên theo tên sinh viên\n" +
                "\n" +
                "6. Thoát");
        System.out.println("moi ban chọn 1 - 6");
        int choice = Integer.parseInt(scanner.nextLine());
        //Xử lý các case
        switch(choice){
            case 1:displayListStudent();
            break;
            case 2:createStudent(scanner);
            break;
            case 3:updateStudent(scanner);
            break;
            case 4:deleteStudent(scanner);
            break;
            case 5:searchStudentByName(scanner);
            break;
            case 6:System.exit(0);

        }
    }

    while(true);
}
//Xử lý các case bằng phương thức
//1. Hiển thị thông tin
public static void displayListStudent(){
        for (Student student : studentList) {
            student.displayData();
        }
}
//2. Phương thức nhập thông tin sinh viên
    public static void createStudent(Scanner scanner){
        System.out.println("Bạn muốn nhập thông tin bao nhiêu sinh viên ");
        int studentNum=Integer.parseInt(scanner.nextLine());
        for (int i=0;i<studentNum;i++){
            Student student=new Student();
            System.out.println("Nhập thông tin sinh viên thứ"+(i+1));
            student.inputData(scanner);
            //THêm vào list
            studentList.add(student);
        }
    }
//3.Tìm đối tượng sinh viên theo mã sinh viên
   public static Student findStudenByStudentCode(String studentCode){
        for (Student student : studentList) {
            if(student.getStudentCode().equals(studentCode)){
                return student;
            }
        }
        return null;
   }
//4.Cập nhật thông tin sinh viên theo mã sinh viên
    public static void updateStudent(Scanner scanner){
        System.out.println("Nhập mã sinh viên cần cập nhật ");
        String studentCode2=scanner.nextLine();
        Student student=findStudenByStudentCode(studentCode2);
        if(student != null){
student.inputData(scanner);
        }
else {
            System.out.println("Không tìm thấy sinh viên nào có mã"+studentCode2);
        }
    }
//5.Xóa sinh viên
    public static void deleteStudent(Scanner scanner){
        System.out.println("Nhập vào mã sinh viên cần xóa");
        String StudentCode3=scanner.nextLine();
        Student student=findStudenByStudentCode(StudentCode3);
        if(student!=null){
            studentList.remove(student);
            System.out.println("Xóa thành công ");
        }
        else {
            System.out.println("Không tìm thấy mã sinh viên cần xóa");
        }
    }
//6 Tìm kiếm sinh viên theo tên
public static void searchStudentByName(Scanner scanner){
    System.out.println("Nhập tên sinh viên cần tìm kiếm ");
    String studentName=scanner.nextLine();
    for (Student student : studentList) {
        if(student.getStudentName().equals(studentName)){
            //nếu đúng thì hiển thị tất cả thông tin
            student.displayData();
        }
    }
}
}
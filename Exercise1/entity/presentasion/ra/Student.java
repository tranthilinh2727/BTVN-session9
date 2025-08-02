package Exercise1.entity.presentasion.ra;

import java.util.Scanner;

public class Student {
    //khai báo biến
    private String studentCode;
    private String studentName;
    private int age;
    private String major;
//contructor không tham số
    public Student() {
    }
//contructor có tham số
    public Student(String studentCode, String studentName, int age, String major) {
        this.studentCode = studentCode;
        this.studentName = studentName;
        this.age = age;
        this.major = major;
    }
    //Getter

    public String getStudentCode() {
        return studentCode;
    }

    public String getStudentName() {
        return studentName;
    }

    public int getAge() {
        return age;
    }

    public String getMajor() {
        return major;
    }

    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setMajor(String major) {
        this.major = major;
    }
    //Phương thức inputData cho nhập đầy đủ thông tin sinh viên
    public void inputData(Scanner scanner) {
        System.out.println("Nhập mã sinh viên ");
        this.studentCode = scanner.nextLine();
        System.out.println("Nhập tên sinh viên");
        this.studentName = scanner.nextLine();
        System.out.println("Nhập tuổi ");
        this.age = Integer.parseInt(scanner.nextLine());
        System.out.println("Nhập chuyên ngành");
        this.major = scanner.nextLine();
    }
    public void displayData() {
        System.out.printf("Mã sinh viên : %s\n Tên sinh viên : %s\n Tuổi : %d\n Chuyên ngành : %s\n",this.studentCode,this.studentName,this.age,this.major);
    }
}

package Exercise2;
import Exercise1.entity.presentasion.ra.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PetManagement {
    public static List<Pet> petList = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("*********************QUẢN LÝ THÚ CƯNG********************\n" +
                    "\n" +
                    "1.Hiển thị danh sách thú cưng\n" +
                    "\n" +
                    "2.Thêm thú cưng\n" +
                    "\n" +
                    "3.Gọi tiếng kêu\n" +
                    "\n" +
                    "4.Xóa thú cưng\n" +
                    "\n" +
                    "5.Tìm thú cưng theo tên\n" +
                    "\n" +
                    "6.Thoát");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice){
                case 1:
                    displayListPet();
                    break;
                case 2:
                    createPet(scanner);
                    break;
                case 3:
                    petSpeak();
                    break;
                case 4:deletePet(scanner);
                    break;
                case 5:searchPetByPetName(scanner);
                    break;
                case 6: System.exit(0);
                    break;
                default:
                    System.err.println("Vu long chon 1- 6");
            }
        }while (true);
    }

    public static void displayListPet(){
        for (Pet pet : petList) {
            pet.displayData();
        }
    }

    public static void createPet(Scanner scanner){
        System.out.println("Chon loai thu cung muon them  (1-Dog|2-Cat)");
        int choice = Integer.parseInt(scanner.nextLine());
        Pet pet;
        if(choice == 1){
            pet = new Dog();
            pet.inputData(scanner);
        } else {
            pet = new Cat();
            pet.inputData(scanner);
        }
        petList.add(pet);
    }

    public static void  petSpeak(){
        for (Pet pet : petList) {
            pet.speak();
        }
    }
    //5 Tìm thú cưng theo tên
    public static Pet findPetByPetCode(String petCode){
        for (Pet pet : petList) {
            if(pet.getPetId().equals(petCode)){
                return pet;
            }
        }
        return null;

    }
//4. Xoá thú cưng
    public static void deletePet(Scanner scanner){
        System.out.println("Nhập vào id cần xóa");
       String petId = scanner.nextLine();
        Pet pet=findPetByPetCode(petId);
        if(pet != null){
            petList.remove(pet);
            System.out.println("Đã xóa thành công");
        }
else {
            System.out.println("Không tìm thấy mã cần xóa");
        }

    }
    //5 . Tìm thú cưng theo tên
public static void searchPetByPetName(Scanner scanner){
    System.out.println("Nhập tên sinh viên cân tìm kiếm");
    String petName = scanner.nextLine();
for (Pet pet : petList) {
    if(pet.getPetName().equals(petName)){
        pet.displayData();
    }
}
}
}
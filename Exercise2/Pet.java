package Exercise2;

import java.util.Scanner;
import java.util.regex.Pattern;

public abstract class Pet {
    private String petId;
    private String petName;
    private int petAge;

    public Pet() {
    }

    public Pet(String petId, String petName, int petAge) {
        this.petId = petId;
        this.petName = petName;
        this.petAge = petAge;
    }

    public String getPetId() {
        return petId;
    }

    public void setPetId(String petId) {
        this.petId = petId;
    }

    public String getPetName() {
        return petName;
    }

    public void setPetName(String petName) {
        this.petName = petName;
    }

    public int getPetAge() {
        return petAge;
    }

    public void setPetAge(int petAge) {
        this.petAge = petAge;
    }

    public void inputData(Scanner scanner){
        System.out.println("NHap vao thong tin thu cung ");
        String petIdRegex = "[CD]\\d{3}";
        System.out.println("Nhap vao ma thu cung ");
        do {
            String petId = scanner.nextLine();

            if(Pattern.matches(petIdRegex,petId)){
                // kiem tra xem da ton tai hay chua
                boolean isExist = false;
                for (Pet pet : PetManagement.petList) {
                    if(pet.getPetId().equals(petId)){
                        isExist = true;
                        break;
                    }
                }
                if(isExist){
                    System.err.println("Ma thu cung da ton tai vui long nhap lai");
                } else {
                    this.petId = petId;
                    break;
                }
            } else {
                System.err.println("ma thu cung phai 4 ky tubat dau C | D , 3 ky tu sau le sô ");
            }
        }while (true);


        // Regex kiểm tra tên thú cưng
        String petNameRegex = "^.{25,50}$";
        while (true) {
            System.out.print("Nhập vào tên thú cưng (25–50 ký tự): ");
            String petName = scanner.nextLine();
            if (Pattern.matches(petNameRegex, petName)) {
                this.petName = petName;
                break;
            } else {
                System.out.println(" Tên thú cưng phải từ 25 đến 50 ký tự. Vui lòng nhập lại.");
            }
        }

        // Nhập tuổi thú cưng
        while (true) {
            System.out.print("Nhập tuổi thú cưng: ");
            try {
                int petAge = Integer.parseInt(scanner.nextLine());
                if (petAge > 0) {
                    this.petAge = petAge;
                    break;
                } else {
                    System.out.println("Tuổi thú cưng phải lớn hơn 0.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập tuổi dưới dạng số nguyên.");
            }
        }

    }
    public void displayData(){
        System.out.printf("Ma thu cung: %s \n Ten thu cung: %s\nTuoi thu cung :%d\n",this.petId,this.petName,this.petAge);
    }

    public abstract void speak();
}
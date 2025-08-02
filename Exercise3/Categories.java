package Exercise3;

import javax.xml.catalog.Catalog;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Categories implements Ishop {
private int catalogId;
private String catalogName;
private String description;
private Boolean catalogStatus;

    public static List<Categories> catagoryList = new ArrayList<>();
//Contructor

    public Categories(int catalogId, String catalogName, String description, Boolean catalogStatus) {
        this.catalogId = catalogId;
        this.catalogName = catalogName;
        this.description = description;
        this.catalogStatus = catalogStatus;
    }
//Setter /getter

    public int getCatalogId() {
        return catalogId;
    }

    public String getCatalogName() {
        return catalogName;
    }

    public String getDescription() {
        return description;
    }

    public Boolean getCatalogStatus() {
        return catalogStatus;
    }

    public void setCatalogId(int catalogId) {
        this.catalogId = catalogId;
    }

    public void setCatalogName(String catalogName) {
        this.catalogName = catalogName;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCatalogStatus(Boolean catalogStatus) {
        this.catalogStatus = catalogStatus;
    }

//Phương thức inputData
public void inputData(Scanner scanner, List<Categories> catagoryList, int index){
//1. Nhập mã tự tăng
this.catalogId = getNextCatalogId(catagoryList);  //Hàm nhập mã tự tăng
//2.Nhập tên không trùng và không quá 50 ký tự
    boolean isExit=false;
    do{
        System.out.println("Nhập tên danh mục <= 50 ký tự ");
        String name=scanner.nextLine();
        if(name.length()>50&&!isDuplicateName(name,catagoryList)){
            this.catalogName=name;
            isExit=true;
        }
    }
    while (!isExit);
    //3. Nhập mô tả danh mục
    System.out.println("Nhập mô tả danh mục");
    this.description=scanner.nextLine();
    //4.Nhập trạng thái
    while (true){
        System.out.println("Nhập trạng thái : True/False");
        String status=scanner.nextLine();
        if(status.equals("True")||status.equals("False")){
            this.catalogStatus=Boolean.parseBoolean(status);
            break;
        }
        System.out.println("Phải là true /false");
    }

}

//Phương thức hiển thị đầy đủ danh mục
    @Override
public void displayData(){
    System.out.printf("1. CatalogId: %d\n 2.CatalogName : %s\n 3. Description: %s\n " +
            "4. CatalogStatus: %s", this.catalogId, this.catalogName, this.description, this.catalogStatus);
}
//Mã tự tăng
    private int getNextCatalogId(List<Categories> catagoryList){
        int max=0;
        for(Categories c:catagoryList){
            if(c.getCatalogId()>max){
                max=c.getCatalogId();
            }
        }

        return max+1;
    }
    //Kiểm tra danh mục trùng
    private boolean isDuplicateName(String catalogName, List<Categories> catagoryList){
       for(Categories c:catagoryList)
        if (c.getCatalogName().equals(catalogName)) {
            return true;
        }
       return false;
}
    }
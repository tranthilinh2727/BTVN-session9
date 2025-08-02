package Exercise3;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Product implements Ishop {
    private String productId;
    private String productName;
    private float price;
    private String description;
    private int catalogId;
    private int productStatus;

    public static List<Product> productList = new ArrayList<>();

    //contructor

    public Product(String productId, String productName, float price, String description, int catalogId, int productStatus) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.description = description;
        this.catalogId = catalogId;
        this.productStatus = productStatus;
    }
    //Getter

    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public float getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public int getCatalogId() {
        return catalogId;
    }

    public int getProductStatus() {
        return productStatus;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCatalogId(int catalogId) {
        this.catalogId = catalogId;
    }

    public void setProductStatus(int productStatus) {
        this.productStatus = productStatus;
    }
    //inputData
    public void inputData(){Scanner scanner, productList,
        int indexProduct, List<Categories> catagoryList, int indexCatalog}
}

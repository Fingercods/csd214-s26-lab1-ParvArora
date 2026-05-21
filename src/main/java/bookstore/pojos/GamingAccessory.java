package bookstore.pojos;

import java.util.Objects;

public abstract class GamingAccessory extends Product {
    private String brand;

    public GamingAccessory(String brand) {
        this.brand = brand;
    }

    public GamingAccessory() {
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    @Override
    public String toString() {
        return "GamingAccessory{" +
                "brand='" + brand + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        GamingAccessory that = (GamingAccessory) o;
        return Objects.equals(brand, that.brand);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(brand);
    }

    public void initialize(java.util.Scanner input) {
        System.out.print("Enter brand: ");
        brand = input.nextLine();
    }

    public void edit(java.util.Scanner input) {
        System.out.print("Enter new brand: ");
        brand = input.nextLine();
    }
}

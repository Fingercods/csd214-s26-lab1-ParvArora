package bookstore.pojos;

import java.util.Objects;

public abstract class GamingAccessory extends Product {

    private String brand;

    public GamingAccessory() {
    }

    public GamingAccessory(String brand) {
        super();
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    @Override
    public void initialize(java.util.Scanner input) {

        System.out.print("Enter brand: ");
        brand = input.nextLine();
    }

    @Override
    public void edit(java.util.Scanner input) {

        System.out.print("Enter new brand: ");
        brand = input.nextLine();
    }

    @Override
    public String toString() {
        return "GamingAccessory{" +
                "brand='" + brand + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {

        if (this == o)
            return true;

        if (!(o instanceof GamingAccessory))
            return false;

        GamingAccessory that = (GamingAccessory) o;

        return Objects.equals(brand, that.brand);
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand);
    }
}

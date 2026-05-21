package bookstore.pojos;

import java.util.Objects;

public class GamingMouse extends GamingAccessory {

    private int dpi;

    public GamingMouse(String brand, int dpi) {
        super(brand);
        this.dpi = dpi;
    }

    public GamingMouse(int dpi) {
        this.dpi = dpi;
    }

    public void setDpi(int dpi) {
        this.dpi = dpi;
    }
    @Override
    public double getPrice() {
        return 0;
    }

    public int getDpi() {
        return dpi;
    }
    public GamingMouse() {
    }

    @Override
    public String toString() {
        return "GamingMouse{" +
                "dpi=" + dpi +
                ", " + super.toString() +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        GamingMouse that = (GamingMouse) o;
        return dpi == that.dpi;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), dpi);
    }

    public void initialize(java.util.Scanner input) {
        super.initialize(input);

        System.out.print("Enter DPI: ");
        dpi = Integer.parseInt(input.nextLine());
    }

    public void edit(java.util.Scanner input) {
        super.edit(input);

        System.out.print("Enter new DPI: ");
        dpi = Integer.parseInt(input.nextLine());
    }

    @Override
    public void sellItem() {
        System.out.println("Gaming Mouse sold!");
    }
}
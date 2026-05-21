package bookstore.pojos;

import java.util.Objects;

public class GamingKeyboard extends GamingAccessory {
    private String switchType;

    public GamingKeyboard(String switchType) {
        this.switchType = switchType;
    }
    @Override
    public double getPrice() {
        return 0;
    }
    public GamingKeyboard() {
    }

    public void initialize(java.util.Scanner input) {
        super.initialize(input);

        System.out.print("Enter switch type: ");
        switchType = input.nextLine();
    }

    public void edit(java.util.Scanner input) {
        super.edit(input);

        System.out.print("Enter new switch type: ");
        switchType = input.nextLine();
    }
    public GamingKeyboard(String brand, String switchType) {
        super(brand);
        this.switchType = switchType;
    }

    public String getSwitchType() {
        return switchType;
    }

    public void setSwitchType(String switchType) {
        this.switchType = switchType;
    }

    @Override
    public String toString() {
        return "GamingKeyboard{" +
                "switchType='" + switchType + '\'' +
                ", " + super.toString() +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        GamingKeyboard that = (GamingKeyboard) o;
        return Objects.equals(switchType, that.switchType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), switchType);
    }

    @Override
    public void sellItem() {
        System.out.println("Gaming Keyboard sold!");
    }
}

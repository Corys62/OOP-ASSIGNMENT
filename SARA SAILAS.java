abstract class Phone {
    private String brand;

    public Phone(String brand) {
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public abstract void displayPhone();
}

class AndroidPhone extends Phone {

    public AndroidPhone(String brand) {
        super(brand);
    }

    @Override
    public void displayPhone() {
        System.out.println("This is an Android phone.");
        System.out.println("Brand: " + getBrand());
    }
}

class IPhone extends Phone {

    public IPhone(String brand) {
        super(brand);
    }

    @Override
    public void displayPhone() {
        System.out.println("This is an iPhone.");
        System.out.println("Brand: " + getBrand());
    }
}

public class Main {

    public static void main(String[] args) {

        Phone phone1 = new AndroidPhone("Sony Xperia 17");
        Phone phone2 = new IPhone("Apple");

        phone1.displayPhone();
        System.out.println(); // Blank line between the outputs
        phone2.displayPhone();
    }
}
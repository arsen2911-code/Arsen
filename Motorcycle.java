public class Motorcycle extends Vehicle {

    private String bodyType;
    private boolean hasSideBox;

    public Motorcycle(String brand, String model, int year, String bodyType, boolean hasSideBox) {
        super(brand, model, year);
        this.bodyType = bodyType;
        this.hasSideBox = hasSideBox;
    }

    @Override
    public String toString() {
        return super.toString() + ", body type: " + bodyType + ", side box: " + hasSideBox;
    }
}
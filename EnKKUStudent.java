public class EnKKUStudent extends KKUStudent {
    private int gearNumber;

    public EnKKUStudent(String n) {
        name = n;
    }

    public void setGearNumber(int gNumber) {
        gearNumber = gNumber;
    }

    public int getGearNumber() {
        return gearNumber;
    }

    @Override
    public String toString() {
        return getName() + " is a KKU Engineering student with gear number as 34";
    }
}
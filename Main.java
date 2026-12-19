// 680610848 Apiwit Autchariinsee

public class Main {
    public static void main(String[] args) {
        HealthRecord student1 = new HealthRecord(120);
        HealthRecord student2 = new HealthRecord(55);
        HealthRecord student3 = new HealthRecord(280); // Invalid: uses 165 cm.

        System.out.println(student1.getDetails());
        System.out.println(student2.getDetails());
        System.out.println(student3.getDetails());
        HealthRecord.displayClassDetails(); // (120 + 55 + 165) / 3 = 113.333...

        student1.setHeight(150); // Replace 120; do not count another object.
        System.out.println("After changing the first height:");
        HealthRecord.displayClassDetails(); // (150 + 55 + 165) / 3 = 123.333...
    }
}

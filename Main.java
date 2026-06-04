public class Main {
    public static void main(String[] args) {
        // Create a sample consumer record for billing.
        Consumer consumer = new Consumer(101, "Rahul", 250);

        // Create the calculator that applies the slab-based tariff rules.
        TariffCalculator calculator = new TariffCalculator();

        // Generate the total electricity bill for the consumer.
        double totalBill = calculator.generateBill(consumer);

        // Display the bill in a clean, aligned summary format.
        System.out.println("===== Electricity Bill =====");
        System.out.printf("%-16s: %s%n", "Consumer ID", consumer.getId());
        System.out.printf("%-16s: %s%n", "Name", consumer.getName());
        System.out.printf("%-16s: %s%n", "Units Consumed", consumer.getUnitsConsumed());
        System.out.printf("%-16s: Rs.%s%n", "Total Bill", totalBill);
        System.out.println("============================");
    }
}

// Consumer class stores the consumer's basic billing details.
class Consumer {

    // Private fields keep the consumer data encapsulated.
    private int id;
    private String name;
    private int unitsConsumed;

    // Constructor validates the input before saving the consumer details.
    public Consumer(int id, String name, int unitsConsumed) {
        if (unitsConsumed < 0) {
            throw new IllegalArgumentException("Invalid Input: Units cannot be negative!");
        }
        this.id = id;
        this.name = name;
        this.unitsConsumed = unitsConsumed;
    }

    // Getter methods provide read-only access to the private fields.
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getUnitsConsumed() {
        return unitsConsumed;
    }
}

// TariffCalculator class applies the electricity tariff slabs.
class TariffCalculator {

    public double generateBill(Consumer consumer) {
        // Read the consumed units through the getter method.
        int units = consumer.getUnitsConsumed();
        double bill;

        // Apply the slab-based billing logic to calculate the final amount.
        // Slab 1: 0-100 units  @ Rs.1.5 per unit
        // Slab 2: 101-200 units @ Rs.2.5 per unit
        // Slab 3: 201-300 units @ Rs.6.5 per unit
        // Slab 4: Above 300     @ Rs.7.5 per unit
        if (units <= 100) {
            bill = units * 1.5;
        } else if (units <= 200) {
            bill = (100 * 1.5) + ((units - 100) * 2.5);
        } else if (units <= 300) {
            bill = (100 * 1.5) + (100 * 2.5) + ((units - 200) * 6.5);
        } else {
            bill = (100 * 1.5) + (100 * 2.5) + (100 * 6.5) + ((units - 300) * 7.5);
        }

        return bill;
    }
}
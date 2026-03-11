package OOPs.enums;

public enum PaymentMethod {
    CREDIT_CARD("Credit Card", 2.5),
    DEBIT_CARD("Debit Card", 1.0),
    UPI("UPI", 0.0),
    NET_BANKING("Net Banking", 1.5);

    private final String displayName;
    private final double feePercent;

    PaymentMethod(String displayName, double feePercent) {
        this.displayName = displayName;
        this.feePercent = feePercent;
    }

    public String getDisplayName() { return displayName; }
    public double getFeePercent() { return feePercent; }
}

/*
Enum is used when values are fixed and known at compile time, providing type safety and better performance.
Lookup tables are used when values may change dynamically and need to be managed in the database without code deployment.
how enums perfom better than table
When you use a Java enum, the values are loaded into memory once when the class is loaded.
What happens internally

Enum constants are static final objects

Stored in JVM memory

Access is O(1) (direct memory reference)

No database or network involved

So performance is extremely fast.

what if we use map , instead of db lookups

Map, Enum , DB look table

Enum>Map>Table

enums still provide better than Map type safety and slightly faster access since they avoid hashing and key lookup.
 */
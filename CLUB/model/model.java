package model;

abstract class Membership {
    static String id = "FC000";
    String name;
    int months;

    int counter;

    public Membership(String name, int months) {

        if (months < 1 || months > 24) {
            throw new InvalidDurationException("Invalid duration: " + months + " (allowed 1 to 24)");
        }

        this.name = name;
        this.months = months;

        counter++;

        this.id = String.format("FC%03d", counter);
    }

    abstract public String type();

    abstract protected int monthlyFee();

    public int totalFee(int monthlyFee) {
        return monthlyFee * months;
    }

    public String receipt() {
        int amount = totalFee(months);
        return String.format("%s %s %d month(s) Rs. %2d", id, name, months, amount);
    }

    public static String getCreated() {
        String[] totalMembership = id.split(id, 1);
        return totalMembership[1];
    }
}

class BasicMembership extends Membership {
    int monthlyFee = 1000;

    public BasicMembership(String name, int months) {
        this.name = name;
        this.months = months;
    }

    public String type() {
        return "BASIC";
    }

    protected int monthlyFee() {
        return this.monthlyFee;
    }
}

class PremiumMembership extends Membership {
    int monthlyFee = 2500;

    public String type() {
        return "PREMIUM";
    }

    protected int monthlyFee() {
        return this.monthlyFee;
    }
}

interface Freezable {
    final int MAX_FREEZE_DAYS = 30;

    default void freeze(int days) throws FreezeLimitException {
        throw new FreezeLimitException("only <days left> day(s) left");
    }
}

class FreezeLimitException extends Exception {
    public FreezeLimitException(String massage) {
        super.toString("Freeze limit exceeded: " + massage);
    }
}

class InvalidDurationException extends RuntimeException {
    public InvalidDurationException(String message) {

    }
}
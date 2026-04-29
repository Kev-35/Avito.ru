package ru.avito.enums;

public enum Phones {
    IPHONE_11 ("Iphone 11"),
    XIAOMI_13 ("Xiaomi 13");

    private final String phone;

    Phones(String phone) {
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}

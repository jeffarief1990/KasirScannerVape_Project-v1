package com.carlordum.kasirscannervape;

public class CartItem {
    private String code;
    private int price;
    private String distri;

    public CartItem(String code, int price, String distri) {
        this.code = code;
        this.price = price;
        this.distri = distri;
    }

    public String getCode() { return code; }
    public int getPrice() { return price; }
    public String getDistri() { return distri; }

    public void setCode(String code) { this.code = code; }
    public void setPrice(int price) { this.price = price; }
    public void setDistri(String distri) { this.distri = distri; }
}

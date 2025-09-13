package com.tka.entity;

public class products {
    private int pid;
    private String pname;
    private String category;
    private int qty;
    private int price;

    public products(int pid, String pname, String category, int qty, int price) {
        this.pid = pid;
        this.pname = pname;
        this.category = category;
        this.qty = qty;
        this.price = price;
    }

    public int getPid() {
        return pid;
    }
    public void setPid(int pid) {
        this.pid = pid;
    }

    public String getPname() {
        return pname;
    }
    public void setPname(String pname) {
        this.pname = pname;
    }

    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }

    public int getQty() {
        return qty;
    }
    public void setQty(int qty) {
        this.qty = qty;
    }

    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product [pid=" + pid + ", pname=" + pname + ", category=" + category +
               ", qty=" + qty + ", price=" + price + "]";
    }
}

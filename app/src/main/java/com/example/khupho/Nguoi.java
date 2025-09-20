package com.example.khupho;

public class Nguoi {
    private String hoTen;
    private String ngaySinh;   // dd/MM/yyyy
    private String ngheNghiep;

    public Nguoi(String hoTen, String ngaySinh, String ngheNghiep) {
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.ngheNghiep = ngheNghiep;
    }

    public String getNgaySinh() { return ngaySinh; }

    @Override
    public String toString() {
        return "Họ tên: " + hoTen + " | Ngày sinh: " + ngaySinh + " | Nghề: " + ngheNghiep;
    }
}

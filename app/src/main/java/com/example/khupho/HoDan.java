package com.example.khupho;

import java.util.ArrayList;
import java.util.List;

public class HoDan {
    private int soThanhVien;
    private String soNha;
    private List<Nguoi> dsNguoi = new ArrayList<>();

    public HoDan(int soThanhVien, String soNha, List<Nguoi> dsNguoi) {
        this.soThanhVien = soThanhVien;
        this.soNha = soNha;
        if (dsNguoi != null) this.dsNguoi.addAll(dsNguoi);
    }

    public String getSoNha() { return soNha; }
    public int getSoThanhVien() { return soThanhVien; }
    public List<Nguoi> getDsNguoi() { return dsNguoi; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Số nhà: ").append(soNha).append(" | Thành viên: ").append(soThanhVien);
        for (Nguoi n : dsNguoi) sb.append("\n  - ").append(n.toString());
        return sb.toString();
    }
}

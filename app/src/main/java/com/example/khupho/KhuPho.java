package com.example.khupho;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class KhuPho {
    private final List<HoDan> ds = new ArrayList<>();

    public void themHoDan(HoDan ho) { ds.add(ho); }

    public List<HoDan> tatCa() { return new ArrayList<>(ds); }

    public List<HoDan> hoCoNguoi80TuoiNamNay() {
        int namHienTai = Calendar.getInstance().get(Calendar.YEAR);
        List<HoDan> kq = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        for (HoDan ho : ds) {
            boolean coNguoi80 = false;
            for (Nguoi n : ho.getDsNguoi()) {
                try {
                    Date d = sdf.parse(n.getNgaySinh());
                    Calendar c = Calendar.getInstance();
                    c.setTime(d);
                    int namSinh = c.get(Calendar.YEAR);
                    if (namHienTai - namSinh == 80) { coNguoi80 = true; break; }
                } catch (ParseException ignored) {}
            }
            if (coNguoi80) kq.add(ho);
        }
        return kq;
    }

    public String hienThi(List<HoDan> dsIn) {
        if (dsIn.isEmpty()) return "Không có kết quả";
        StringBuilder sb = new StringBuilder();
        for (HoDan h : dsIn) sb.append(h.toString()).append("\n");
        return sb.toString();
    }
}

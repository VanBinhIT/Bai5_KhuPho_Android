package com.example.khupho;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private KhuPho kp103;

    private EditText edtHoTenNguoi103, edtNgaySinhNguoi103, edtNgheNguoi103;
    private Button btnThemNguoi103, btnXoaDSNguoi103;
    private TextView tvDanhSachNguoiTam103;

    private EditText edtSoNha103;
    private Button btnChotHo103;

    private Button btnAll103, btnTim80Tuoi103;
    private TextView tvKetQua103;

    private final List<Nguoi> dsNguoiTam103 = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        kp103 = new KhuPho();

        edtHoTenNguoi103 = findViewById(R.id.edtHoTenNguoi103);
        edtNgaySinhNguoi103 = findViewById(R.id.edtNgaySinhNguoi103);
        edtNgheNguoi103 = findViewById(R.id.edtNgheNguoi103);
        btnThemNguoi103 = findViewById(R.id.btnThemNguoi103);
        btnXoaDSNguoi103 = findViewById(R.id.btnXoaDSNguoi103);
        tvDanhSachNguoiTam103 = findViewById(R.id.tvDanhSachNguoiTam103);

        edtSoNha103 = findViewById(R.id.edtSoNha103);
        btnChotHo103 = findViewById(R.id.btnChotHo103);

        btnAll103 = findViewById(R.id.btnAll103);
        btnTim80Tuoi103 = findViewById(R.id.btnTim80Tuoi103);
        tvKetQua103 = findViewById(R.id.tvKetQua103);

        capNhatDanhSachNguoiTam103();

        btnThemNguoi103.setOnClickListener(v -> {
            String ten = edtHoTenNguoi103.getText().toString().trim();
            String sinh = edtNgaySinhNguoi103.getText().toString().trim(); // dd/MM/yyyy
            String nghe = edtNgheNguoi103.getText().toString().trim();
            if (ten.isEmpty() || sinh.isEmpty() || nghe.isEmpty()) {
                Toast.makeText(this, "Nhập đủ Họ tên, Ngày sinh, Nghề", Toast.LENGTH_SHORT).show();
                return;
            }
            dsNguoiTam103.add(new Nguoi(ten, sinh, nghe));
            edtHoTenNguoi103.setText("");
            edtNgaySinhNguoi103.setText("");
            edtNgheNguoi103.setText("");
            capNhatDanhSachNguoiTam103();
        });

        btnXoaDSNguoi103.setOnClickListener(v -> {
            dsNguoiTam103.clear();
            capNhatDanhSachNguoiTam103();
        });

        btnChotHo103.setOnClickListener(v -> {
            String soNha = edtSoNha103.getText().toString().trim();
            if (soNha.isEmpty()) {
                Toast.makeText(this, "Nhập Số nhà", Toast.LENGTH_SHORT).show();
                return;
            }
            if (dsNguoiTam103.isEmpty()) {
                Toast.makeText(this, "Danh sách người tạm đang rỗng", Toast.LENGTH_SHORT).show();
                return;
            }
            kp103.themHoDan(new HoDan(dsNguoiTam103.size(), soNha, new ArrayList<>(dsNguoiTam103)));
            dsNguoiTam103.clear();
            edtSoNha103.setText("");
            capNhatDanhSachNguoiTam103();
            tvKetQua103.setText(kp103.hienThi(kp103.tatCa()));
        });

        btnAll103.setOnClickListener(v ->
                tvKetQua103.setText(kp103.hienThi(kp103.tatCa()))
        );

        btnTim80Tuoi103.setOnClickListener(v ->
                tvKetQua103.setText(kp103.hienThi(kp103.hoCoNguoi80TuoiNamNay()))
        );
    }

    private void capNhatDanhSachNguoiTam103() {
        StringBuilder sb = new StringBuilder();
        sb.append("Danh sách người tạm: (").append(dsNguoiTam103.size()).append(")");
        for (Nguoi n : dsNguoiTam103) {
            sb.append("\n  - ").append(n.toString());
        }
        tvDanhSachNguoiTam103.setText(sb.toString());
    }
}

package com.example.quanlyhocsinhmamnon;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ChiTietTreActivity extends AppCompatActivity {

    EditText edtTen, edtNgaySinh, edtLop, edtSdt;
    TextView tvTieuDeForm;
    Button btnXoa, btnQuayLai, btnGoiDien, btnNhanTin;
    int viTri = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chi_tiet_tre);

        tvTieuDeForm = findViewById(R.id.tvTieuDeForm);
        edtTen = findViewById(R.id.edtTen);
        edtNgaySinh = findViewById(R.id.edtNgaySinh);
        edtLop = findViewById(R.id.edtLop);
        edtSdt = findViewById(R.id.edtSdt);
        btnXoa = findViewById(R.id.btnXoa);
        btnQuayLai = findViewById(R.id.btnQuayLai);
        btnGoiDien = findViewById(R.id.btnGoiDien);
        btnNhanTin = findViewById(R.id.btnNhanTin);

        viTri = getIntent().getIntExtra("vi_tri", -1);
        if (viTri != -1 && viTri < DataTre.danhSach.size()) {
            TreEm tre = DataTre.danhSach.get(viTri);
            tvTieuDeForm.setText("SỬA THÔNG TIN");
            edtTen.setText(tre.ten);
            edtNgaySinh.setText(tre.ngaySinh);
            edtLop.setText(tre.lop);
            edtSdt.setText(tre.sdt);
            btnXoa.setVisibility(View.VISIBLE);
        }

        btnQuayLai.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnXoa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (viTri != -1 && viTri < DataTre.danhSach.size()) {
                    DataTre.danhSach.remove(viTri);
                    DataTre.luuDuLieu(ChiTietTreActivity.this);
                    Toast.makeText(ChiTietTreActivity.this, "Đã xóa", Toast.LENGTH_SHORT).show();
                    finish();
                }
            }
        });

        btnGoiDien.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String sdt = edtSdt.getText().toString().trim();
                if (sdt.isEmpty()) {
                    Toast.makeText(ChiTietTreActivity.this, "Chưa nhập SĐT", Toast.LENGTH_SHORT).show();
                    return;
                }
                Intent i = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + sdt));
                startActivity(i);
            }
        });

        btnNhanTin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String sdt = edtSdt.getText().toString().trim();
                String ten = edtTen.getText().toString().trim();
                if (sdt.isEmpty()) {
                    Toast.makeText(ChiTietTreActivity.this, "Chưa nhập SĐT", Toast.LENGTH_SHORT).show();
                    return;
                }
                Intent i = new Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:" + sdt));
                i.putExtra("sms_body", "Chào phụ huynh bé " + ten);
                startActivity(i);
            }
        });
    }

    public void xuLyLuu(View view) {
        String ten = edtTen.getText().toString().trim();
        String ngaySinh = edtNgaySinh.getText().toString().trim();
        String lop = edtLop.getText().toString().trim();
        String sdt = edtSdt.getText().toString().trim();

        if (ten.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập tên bé", Toast.LENGTH_SHORT).show();
            return;
        }
        if (lop.isEmpty()) {
            lop = "Lớp Mầm";
        }

        if (viTri == -1) {
            DataTre.danhSach.add(new TreEm(ten, ngaySinh, lop, sdt, true, R.drawable.avatar_mac_dinh));
            Toast.makeText(this, "Đã thêm mới", Toast.LENGTH_SHORT).show();
        } else {
            TreEm tre = DataTre.danhSach.get(viTri);
            tre.ten = ten;
            tre.ngaySinh = ngaySinh;
            tre.lop = lop;
            tre.sdt = sdt;
            Toast.makeText(this, "Đã cập nhật", Toast.LENGTH_SHORT).show();
        }
        DataTre.luuDuLieu(this);
        finish();
    }
}
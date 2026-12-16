package com.example.quanlyhocsinhmamnon;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class DiemDanhActivity extends AppCompatActivity {

    TextView tvThongKe;
    ListView lvDiemDanh;
    Button btnQuayLaiDD;
    ArrayList<String> dsHienThi = new ArrayList<>();
    ArrayAdapter<String> adapter;
    int donGiaAn = 30000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_diem_danh);

        tvThongKe = findViewById(R.id.tvThongKe);
        lvDiemDanh = findViewById(R.id.lvDiemDanh);
        btnQuayLaiDD = findViewById(R.id.btnQuayLaiDD);

        btnQuayLaiDD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, dsHienThi) {
            @NonNull
            @Override
            public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                View view = super.getView(position, convertView, parent);
                TextView tv = view.findViewById(android.R.id.text1);
                TreEm tre = DataTre.danhSach.get(position);
                if (tre.diHoc) {
                    view.setBackgroundColor(Color.WHITE);
                    tv.setTextColor(Color.BLACK);
                } else {
                    view.setBackgroundColor(Color.parseColor("#FFEBEE"));
                    tv.setTextColor(Color.RED);
                }
                return view;
            }
        };
        lvDiemDanh.setAdapter(adapter);

        lvDiemDanh.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                TreEm tre = DataTre.danhSach.get(position);
                tre.diHoc = !tre.diHoc;
                DataTre.luuDuLieu(DiemDanhActivity.this);
                capNhatDanhSach();
            }
        });

        capNhatDanhSach();
    }

    void capNhatDanhSach() {
        dsHienThi.clear();
        int dem = 0;

        for (TreEm tre : DataTre.danhSach) {
            if (tre.diHoc) {
                dem++;
            }
            String tt = tre.diHoc ? "[Đi học] " : "[Nghỉ] ";
            dsHienThi.add(tt + tre.ten + " - " + tre.lop);
        }

        int tongTien = dem * donGiaAn;
        DecimalFormat df = new DecimalFormat("#,###");
        String tienStr = df.format(tongTien);

        tvThongKe.setText("Đi học: " + dem + "/" + DataTre.danhSach.size() + " bé\nTiền ăn: " + tienStr + " đ");

        Intent i = new Intent();
        i.putExtra("kq_diemdanh", dem + "/" + DataTre.danhSach.size() + " bé - Tiền ăn: " + tienStr + "đ");
        setResult(RESULT_OK, i);

        adapter.notifyDataSetChanged();
    }
}
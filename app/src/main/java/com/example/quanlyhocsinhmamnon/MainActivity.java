package com.example.quanlyhocsinhmamnon;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    TextView tvTongSo, tvKetQuaDiemDanh;
    Button btnThemTre, btnMoDiemDanh, btnMoWeb;
    RecyclerView rvDanhSachTre;
    TreAdapter adapter;

    ActivityResultLauncher<Intent> launcherDiemDanh = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        String kq = result.getData().getStringExtra("kq_diemdanh");
                        tvKetQuaDiemDanh.setText("Điểm danh: " + kq);
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvTongSo = findViewById(R.id.tvTongSo);
        tvKetQuaDiemDanh = findViewById(R.id.tvKetQuaDiemDanh);
        btnThemTre = findViewById(R.id.btnThemTre);
        btnMoDiemDanh = findViewById(R.id.btnMoDiemDanh);
        btnMoWeb = findViewById(R.id.btnMoWeb);
        rvDanhSachTre = findViewById(R.id.rvDanhSachTre);

        DataTre.docDuLieu(this);

        rvDanhSachTre.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TreAdapter(this, DataTre.danhSach);
        rvDanhSachTre.setAdapter(adapter);

        btnThemTre.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity.this, ChiTietTreActivity.class);
                startActivity(i);
            }
        });

        btnMoDiemDanh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity.this, DiemDanhActivity.class);
                launcherDiemDanh.launch(i);
            }
        });

        btnMoWeb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String url = "https://huyhq26th.github.io/thong-tin-do-an/";
                Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                startActivity(i);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        adapter.notifyDataSetChanged();
        tvTongSo.setText("Tổng số: " + DataTre.danhSach.size() + " bé");
    }
}
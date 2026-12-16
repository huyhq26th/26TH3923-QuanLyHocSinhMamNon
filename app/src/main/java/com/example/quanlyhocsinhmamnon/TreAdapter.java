package com.example.quanlyhocsinhmamnon;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class TreAdapter extends RecyclerView.Adapter<TreAdapter.TreViewHolder> {

    Context context;
    ArrayList<TreEm> list;

    public TreAdapter(Context context, ArrayList<TreEm> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public TreViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_tre, parent, false);
        return new TreViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull TreViewHolder holder, int position) {
        TreEm tre = list.get(position);
        holder.imgAnhTre.setImageResource(tre.anhResId);
        holder.tvTenTre.setText(tre.ten);
        holder.tvThongTin.setText("NS: " + tre.ngaySinh + " - SĐT: " + tre.sdt);

        if (tre.diHoc) {
            holder.imgAnhTre.clearColorFilter();
            holder.itemView.setBackgroundColor(Color.WHITE);
            holder.itemView.setAlpha(1f);
            holder.tvTenTre.setTextColor(Color.BLACK);
            holder.tvLop.setText(tre.lop);
            holder.tvLop.setBackgroundColor(Color.parseColor("#E3F2FD"));
            holder.tvLop.setTextColor(Color.parseColor("#1565C0"));
        } else {
            ColorMatrix cm = new ColorMatrix();
            cm.setSaturation(0);
            holder.imgAnhTre.setColorFilter(new ColorMatrixColorFilter(cm));

            holder.itemView.setBackgroundColor(Color.parseColor("#EEEEEE"));
            holder.itemView.setAlpha(0.75f);
            holder.tvTenTre.setTextColor(Color.GRAY);
            holder.tvLop.setText(tre.lop + " (Nghỉ)");
            holder.tvLop.setBackgroundColor(Color.parseColor("#DDDDDD"));
            holder.tvLop.setTextColor(Color.DKGRAY);
        }

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int pos = holder.getAdapterPosition();
                if (pos != RecyclerView.NO_POSITION) {
                    Intent i = new Intent(context, ChiTietTreActivity.class);
                    i.putExtra("vi_tri", pos);
                    context.startActivity(i);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class TreViewHolder extends RecyclerView.ViewHolder {
        ImageView imgAnhTre;
        TextView tvTenTre, tvLop, tvThongTin;

        public TreViewHolder(@NonNull View itemView) {
            super(itemView);
            imgAnhTre = itemView.findViewById(R.id.imgAnhTre);
            tvTenTre = itemView.findViewById(R.id.tvTenTre);
            tvLop = itemView.findViewById(R.id.tvLop);
            tvThongTin = itemView.findViewById(R.id.tvThongTin);
        }
    }
}
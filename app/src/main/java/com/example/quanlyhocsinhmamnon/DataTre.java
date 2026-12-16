package com.example.quanlyhocsinhmamnon;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class DataTre {
    public static ArrayList<TreEm> danhSach = new ArrayList<>();
    private static final String TEN_FILE = "DuLieuTreEm";
    private static final String KEY_DS = "ds_tre";

    public static void docDuLieu(Context context) {
        SharedPreferences sp = context.getSharedPreferences(TEN_FILE, Context.MODE_PRIVATE);
        danhSach.clear();

        if (!sp.contains(KEY_DS)) {
            taoDuLieuMau();
            luuDuLieu(context);
            return;
        }

        String jsonStr = sp.getString(KEY_DS, "[]");
        try {
            JSONArray arr = new JSONArray(jsonStr);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject obj = arr.getJSONObject(i);
                String ten = obj.optString("ten", "");
                String ngaySinh = obj.optString("ngaySinh", "");
                String lop = obj.optString("lop", "");
                String sdt = obj.optString("sdt", "");
                boolean diHoc = obj.optBoolean("diHoc", true);
                String tenAnh = obj.optString("anh", "avatar_mac_dinh");

                int anhId = context.getResources().getIdentifier(tenAnh, "drawable", context.getPackageName());
                if (anhId == 0) {
                    anhId = R.drawable.avatar_mac_dinh;
                }

                danhSach.add(new TreEm(ten, ngaySinh, lop, sdt, diHoc, anhId));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void luuDuLieu(Context context) {
        JSONArray arr = new JSONArray();
        try {
            for (TreEm tre : danhSach) {
                JSONObject obj = new JSONObject();
                obj.put("ten", tre.ten);
                obj.put("ngaySinh", tre.ngaySinh);
                obj.put("lop", tre.lop);
                obj.put("sdt", tre.sdt);
                obj.put("diHoc", tre.diHoc);

                String tenAnh = "avatar_mac_dinh";
                try {
                    tenAnh = context.getResources().getResourceEntryName(tre.anhResId);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                obj.put("anh", tenAnh);

                arr.put(obj);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        SharedPreferences sp = context.getSharedPreferences(TEN_FILE, Context.MODE_PRIVATE);
        sp.edit().putString(KEY_DS, arr.toString()).apply();
    }

    private static void taoDuLieuMau() {
        danhSach.add(new TreEm("Trần Minh Khôi", "15/05/2022", "Lớp Mầm", "0987654321", true, R.drawable.be_khoi));
        danhSach.add(new TreEm("Nguyễn Bảo Ngọc", "20/08/2022", "Lớp Mầm", "0912345678", true, R.drawable.be_ngoc));
        danhSach.add(new TreEm("Lê Gia Huy", "10/02/2021", "Lớp Chồi", "0909123456", false, R.drawable.be_huy));
        danhSach.add(new TreEm("Phạm Minh Anh", "05/11/2021", "Lớp Lá", "0934567890", true, R.drawable.anh_minh_anh));
    }
}
package com.example.bai6_checkbox

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {

    private lateinit var chkDocSach113: CheckBox
    private lateinit var chkNgheNhac113: CheckBox
    private lateinit var chkDuLich113: CheckBox
    private lateinit var chkChoiTheThao113: CheckBox
    private lateinit var btnXemKetQua113: Button
    private lateinit var tvKetQua113: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_bai6)

        // Ánh xạ các View
        chkDocSach113 = findViewById(R.id.chkDocSach113)
        chkNgheNhac113 = findViewById(R.id.chkNgheNhac113)
        chkDuLich113 = findViewById(R.id.chkDuLich113)
        chkChoiTheThao113 = findViewById(R.id.chkChoiTheThao113)
        btnXemKetQua113 = findViewById(R.id.btnXemKetQua113)
        tvKetQua113 = findViewById(R.id.tvKetQua113)

        // Xử lý sự kiện click
        btnXemKetQua113.setOnClickListener {
            hienThiKetQua113()
        }
    }

    private fun hienThiKetQua113() {
        val soThich113 = StringBuilder("Sở thích: ")
        
        if (chkDocSach113.isChecked) {
            soThich113.append("- Đọc sách ")
        }
        if (chkNgheNhac113.isChecked) {
            soThich113.append("- Nghe nhạc ")
        }
        if (chkDuLich113.isChecked) {
            soThich113.append("- Du lịch ")
        }
        if (chkChoiTheThao113.isChecked) {
            soThich113.append("- Chơi thể thao ")
        }

        tvKetQua113.text = soThich113.toString().trim()
    }
}
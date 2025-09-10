package com.example.project2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // Deklarasi input
    EditText text1, text2, text3, text4;
    RadioButton radioBT1, radioBT2, radioBT3, radioBT4, radioBT5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Hubungkan ke XML
        text1 = findViewById(R.id.text1);
        text2 = findViewById(R.id.text2);
        text3 = findViewById(R.id.text3);
        text4 = findViewById(R.id.text4);

        radioBT1 = findViewById(R.id.radioBT1);
        radioBT2 = findViewById(R.id.radioBT2);
        radioBT3 = findViewById(R.id.radioBT3);
        radioBT4 = findViewById(R.id.radioBT4);
        radioBT5 = findViewById(R.id.radioBT5);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // Fungsi tombol submit
    public void showText(View view) {
        // Ambil inputan user
        String nama = text1.getText().toString().trim();
        String alamat = text2.getText().toString().trim();
        String email = text3.getText().toString().trim();
        String nohp = text4.getText().toString().trim();

        // Tentukan pilihan jenis telepon
        String jenisTelp = "";
        if (radioBT1.isChecked()) {
            jenisTelp = "Mobile";
        } else if (radioBT2.isChecked()) {
            jenisTelp = "Telp Kantor";
        } else if (radioBT3.isChecked()) {
            jenisTelp = "Telp Rumah";
        }

        // Tentukan jenis kelamin
        String gender = "";
        if (radioBT4.isChecked()) {
            gender = "Laki-laki";
        } else if (radioBT5.isChecked()) {
            gender = "Perempuan";
        }

        // 🔔 Notifikasi kalau data berhasil tersimpan
        Toast.makeText(this, "DATA TERSIMPAN", Toast.LENGTH_LONG).show();


        // Kirim data ke ResultActivity
        Intent intent = new Intent(MainActivity.this, ResultActivity.class);
        intent.putExtra("nama", nama);
        intent.putExtra("alamat", alamat);
        intent.putExtra("email", email);
        intent.putExtra("nohp", nohp);
        intent.putExtra("jenisTelp", jenisTelp);
        intent.putExtra("gender", gender);
        startActivity(intent);
    }
}

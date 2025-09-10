package com.example.project2;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        // Ambil data dari Intent
        String nama = getIntent().getStringExtra("nama");
        String alamat = getIntent().getStringExtra("alamat");
        String email = getIntent().getStringExtra("email");
        String nohp = getIntent().getStringExtra("nohp");
        String jenisTelp = getIntent().getStringExtra("jenisTelp");
        String gender = getIntent().getStringExtra("gender");

        // Tampilkan ke TextView (activity_result.xml harus ada TextView ini)
        TextView textView = findViewById(R.id.textViewResult);
        textView.setText(
                "Nama: " + nama + "\n" +
                        "Alamat: " + alamat + "\n" +
                        "Email: " + email + "\n" +
                        "No HP: " + nohp + "\n" +
                        "Jenis Telp: " + jenisTelp + "\n" +
                        "Jenis Kelamin: " + gender
        );
    }
}

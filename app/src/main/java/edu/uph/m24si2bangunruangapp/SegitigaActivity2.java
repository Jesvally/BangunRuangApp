package edu.uph.m24si2bangunruangapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SegitigaActivity2 extends AppCompatActivity {
    private EditText edtAngka1, edtAngka2;
    private Button btnTambah, btnKali, btnBagi;
    private TextView txvHasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_segitiga2);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edtAngka1 = findViewById(R.id.edtAngka1);
        edtAngka2 = findViewById(R.id.edtAngka2);
        btnTambah = findViewById(R.id.btnTambah);
        btnKali = findViewById(R.id.btnKali);
        btnBagi = findViewById(R.id.btnBagi);
        txvHasil = findViewById(R.id.txvHasil);

        btnTambah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int angka1, angka2, hasil;
                angka1 = Integer.parseInt(edtAngka1.getText().toString());
                angka2 = Integer.parseInt(edtAngka2.getText().toString());
                hasil = angka1 + angka2;
                txvHasil.setText("" + hasil);
            }
        });

        btnKali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int angka1, angka2, hasil;
                angka1 = Integer.parseInt(edtAngka1.getText().toString());
                angka2 = Integer.parseInt(edtAngka2.getText().toString());
                hasil = angka1 * angka2;
                txvHasil.setText("" + hasil);
            }
        });

        btnBagi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int angka1, angka2;
                Double hasil;
                angka1 = Integer.parseInt(edtAngka1.getText().toString());
                angka2 = Integer.parseInt(edtAngka2.getText().toString());
                hasil = (double) angka1 / angka2;
                txvHasil.setText("" + hasil);
            }
        });
    }
}
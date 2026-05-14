package com.example.lab2b_aqil;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class NewActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new);

        TextView textView = findViewById(R.id.textView_id);
        ImageView imageView = findViewById(R.id.imag_id);

        String title = getIntent().getStringExtra("title");
        String subTitle = getIntent().getStringExtra("subTitle");
        Integer imag = getIntent().getIntExtra("image", 1);

        imageView.setImageResource(imag);
        textView.setText("Title: " + title + "\nSubTitle: " + subTitle);
    }
}
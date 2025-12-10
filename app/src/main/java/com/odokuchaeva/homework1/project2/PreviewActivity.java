package com.odokuchaeva.homework1.project2;

import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.TextView;

public class PreviewActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_preview);
        TextView txtPreview = findViewById(R.id.preview);
        String text = getIntent().getStringExtra("text");
        int size = getIntent().getIntExtra("size", 12);
        int color = getIntent().getIntExtra("color", 0xFF000000);
        int style = getIntent().getIntExtra("style", Typeface.NORMAL);
        txtPreview.setText(text);
        txtPreview.setTextSize(size);
        txtPreview.setTextColor(color);
        txtPreview.setTypeface(Typeface.defaultFromStyle(style));
    }
}

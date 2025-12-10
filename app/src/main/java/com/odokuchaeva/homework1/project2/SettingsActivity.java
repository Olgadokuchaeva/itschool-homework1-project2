package com.odokuchaeva.homework1.project2;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;

public class SettingsActivity extends AppCompatActivity {

    EditText text;
    SeekBar size;
    TextView sizevalue;
    RadioGroup colors;
    CheckBox bold;
    CheckBox italic;
    Button btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
        text = findViewById(R.id.text);
        size = findViewById(R.id.size);
        sizevalue = findViewById(R.id.sizevalue);
        colors = findViewById(R.id.colors);
        bold = findViewById(R.id.bold);
        italic = findViewById(R.id.italic);
        btn = findViewById(R.id.btn);
        size.setMax(36);
        size.setProgress(12);
        sizevalue.setText("12 sp");
        size.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int value, boolean b) {
                int size = value + 12;
                sizevalue.setText(size + " sp");
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });
        btn.setOnClickListener(v -> {
            String text = this.text.getText().toString();
            int size = this.size.getProgress() + 12;
            int color = 0;
            int selected = colors.getCheckedRadioButtonId();
            if (selected == R.id.red) {
                color = 0xFFFF0000;
            }
            if (selected == R.id.green) {
                color = 0xFF00FF00;
            }
            if (selected == R.id.blue) {
                color = 0xFF0000FF;
            }
            int style = Typeface.NORMAL;
            if (bold.isChecked() && italic.isChecked()) {
                style = Typeface.BOLD_ITALIC;
            } else if (bold.isChecked()) {
                style = Typeface.BOLD;
            } else if (italic.isChecked()) {
                style = Typeface.ITALIC;
            }
            Intent intent = new Intent(SettingsActivity.this, PreviewActivity.class);
            intent.putExtra("text", text);
            intent.putExtra("size", size);
            intent.putExtra("color", color);
            intent.putExtra("style", style);
            startActivity(intent);
        });
    }
}

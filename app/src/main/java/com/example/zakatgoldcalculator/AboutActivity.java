package com.example.zakatgoldcalculator;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.text.util.Linkify;
import android.widget.TextView;
import java.util.regex.Pattern;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        TextView tvLink = findViewById(R.id.tvLink);
        Linkify.addLinks(tvLink, Linkify.WEB_URLS);
    }
}
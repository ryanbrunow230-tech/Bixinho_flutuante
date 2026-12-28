package com.example.bixinhoflutuante;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.LinearLayout;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setGravity(Gravity.CENTER);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setBackgroundColor(Color.rgb(35, 35, 45));

        TextView bichinho = new TextView(this);
        bichinho.setText("🐱");
        bichinho.setTextSize(90);
        bichinho.setGravity(Gravity.CENTER);

        layout.addView(bichinho);
        setContentView(layout);
    }
}

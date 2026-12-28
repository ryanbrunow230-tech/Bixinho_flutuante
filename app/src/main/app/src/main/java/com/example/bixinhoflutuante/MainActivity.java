package com.example.bixinhoflutuante;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.view.Gravity;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);

        TextView texto = new TextView(this);
        texto.setText("Seu bichinho está esperando!");
        texto.setTextSize(22);

        Button botao = new Button(this);
        botao.setText("Ativar bichinho 🐱");

        layout.addView(texto);
        layout.addView(botao);

        setContentView(layout);

        botao.setOnClickListener(v -> {
            if (!Settings.canDrawOverlays(this)) {
                Intent permissao = new Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:" + getPackageName())
                );
                startActivity(permissao);
            } else {
                startService(new Intent(this, FloatingPetService.class));
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (Settings.canDrawOverlays(this)) {
            // Permissão concedida.
        }
    }
}

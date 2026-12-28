package com.example.bixinhoflutuante;

import android.app.Service;
import android.content.Intent;
import android.graphics.PixelFormat;
import android.os.IBinder;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.TextView;
import android.graphics.Color;

public class FloatingPetService extends Service {

    private WindowManager windowManager;
    private TextView pet;

    @Override
    public void onCreate() {
        super.onCreate();

        windowManager = (WindowManager)
            getSystemService(WINDOW_SERVICE);

        pet = new TextView(this);
        pet.setText("🐱");
        pet.setTextSize(55);
        pet.setTextColor(Color.WHITE);
        pet.setGravity(Gravity.CENTER);

        WindowManager.LayoutParams params =
            new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
                PixelFormat.TRANSLUCENT
            );

        params.gravity = Gravity.TOP | Gravity.START;
        params.x = 100;
        params.y = 200;

        windowManager.addView(pet, params);
    }

    @Override
    public void onDestroy() {
        if (pet != null && windowManager != null) {
            windowManager.removeView(pet);
            pet = null;
        }
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}

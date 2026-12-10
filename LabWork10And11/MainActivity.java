package com.example.labwork10and11;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

public class MainActivity extends AppCompatActivity {

    private ToggleButton tbSound;
    private ImageButton  ibSpeaker;
    private TextView     tvStatus, tvClicks;
    private int tapCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tbSound   = findViewById(R.id.tbSound);
        ibSpeaker = findViewById(R.id.ibSpeaker);
        tvStatus  = findViewById(R.id.tvStatus);
        tvClicks  = findViewById(R.id.tvClicks);

        // Set initial UI to match the XML state (checked = true)
        updateUi(tbSound.isChecked());

        // ---------------- ToggleButton ----------------
        tbSound.setOnCheckedChangeListener((buttonView, isChecked) -> {
            updateUi(isChecked);
            Toast.makeText(MainActivity.this,
                    isChecked ? "Sound turned ON" : "Sound turned OFF",
                    Toast.LENGTH_SHORT).show();
        });

        // ---------------- ImageButton ----------------
        ibSpeaker.setOnClickListener(v -> {
            tapCount++;
            tvClicks.setText("Speaker taps: " + tapCount);

            // small visual feedback on the ImageButton
            Animation anim = AnimationUtils.loadAnimation(this, android.R.anim.fade_in);
            v.startAnimation(anim);

            // Tapping the speaker flips the ToggleButton,
            // which (through the listener) also swaps the icon
            tbSound.toggle();
        });
    }

    /** Updates the ImageButton icon and status text based on the toggle state. */
    private void updateUi(boolean soundOn) {
        if (soundOn) {
            ibSpeaker.setImageResource(R.drawable.ic_sound_on);
            tvStatus.setText("Status: Sound is ON");
        } else {
            ibSpeaker.setImageResource(R.drawable.ic_sound_off);
            tvStatus.setText("Status: Sound is OFF");
        }
    }
}
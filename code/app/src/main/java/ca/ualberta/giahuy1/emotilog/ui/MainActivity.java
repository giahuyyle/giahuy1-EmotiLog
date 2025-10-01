package ca.ualberta.giahuy1.emotilog.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.EnumMap;
import java.util.Map;

import ca.ualberta.giahuy1.emotilog.R;
import ca.ualberta.giahuy1.emotilog.data.LogRepository;
import ca.ualberta.giahuy1.emotilog.model.Emotion;

public class MainActivity extends AppCompatActivity {
    private LogRepository repo;
    private final Map<Emotion, Integer> btnIds = new EnumMap<>(Emotion.class);

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        repo = LogRepository.getInstance();

        // map emotion → button IDs (ensure they exist in activity_main.xml)
        btnIds.put(Emotion.HAPPY, R.id.btn_happy);
        btnIds.put(Emotion.SAD, R.id.btn_sad);
        btnIds.put(Emotion.ANGRY, R.id.btn_angry);
        btnIds.put(Emotion.EXCITED, R.id.btn_excited);
        btnIds.put(Emotion.GRATEFUL, R.id.btn_grateful);
        btnIds.put(Emotion.RELAXED, R.id.btn_relaxed);

        for (Map.Entry<Emotion, Integer> e : btnIds.entrySet()) {
            Button b = findViewById(e.getValue());
            final Emotion emo = e.getKey();
            b.setOnClickListener(v -> repo.addEmotion(emo));
        }

        findViewById(R.id.btn_open_log).setOnClickListener(v ->
                startActivity(new Intent(this, LogListActivity.class)));

        findViewById(R.id.btn_open_summary).setOnClickListener(v ->
                startActivity(new Intent(this, SummaryActivity.class)));
    }
}
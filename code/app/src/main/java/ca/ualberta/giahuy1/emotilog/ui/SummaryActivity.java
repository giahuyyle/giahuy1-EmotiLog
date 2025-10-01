package ca.ualberta.giahuy1.emotilog.ui;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.time.LocalDate;

import ca.ualberta.giahuy1.emotilog.R;
import ca.ualberta.giahuy1.emotilog.data.LogRepository;

public class SummaryActivity extends AppCompatActivity {
    private RecyclerView recycler;
    private final SummaryAdapter adapter = new SummaryAdapter();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());

        RecyclerView recycler = findViewById(R.id.recycler);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);

        LocalDate today = LocalDate.now();
        adapter.setItems(LogRepository.getInstance().getDailySummary(today.minusDays(7), today));
    }

}

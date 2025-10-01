package ca.ualberta.giahuy1.emotilog.ui;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import ca.ualberta.giahuy1.emotilog.R;
import ca.ualberta.giahuy1.emotilog.data.LogRepository;

public class LogListActivity extends AppCompatActivity {
    private RecyclerView recycler;
    private final LogAdapter adapter = new LogAdapter();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log_list);

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());

        RecyclerView recycler = findViewById(R.id.recycler);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);
        adapter.setItems(LogRepository.getInstance().getLogs());
    }
}

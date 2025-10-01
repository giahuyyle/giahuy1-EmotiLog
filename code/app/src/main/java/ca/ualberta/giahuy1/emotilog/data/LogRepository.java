package ca.ualberta.giahuy1.emotilog.data;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

import ca.ualberta.giahuy1.emotilog.model.DailySummaryItem;
import ca.ualberta.giahuy1.emotilog.model.Emotion;
import ca.ualberta.giahuy1.emotilog.model.LogEntry;

public class LogRepository {
    // simple app-wide singleton
    private static LogRepository INSTANCE;
    public static synchronized LogRepository getInstance() {
        if (INSTANCE == null) INSTANCE = new LogRepository(new InMemoryLogDataSource());
        return INSTANCE;
    }

    private final LogDataSource source;
    private LogRepository(LogDataSource source) { this.source = source; }

    public LogEntry addEmotion(Emotion e) {
        LogEntry le = new LogEntry(e, Instant.now());
        source.add(le);
        return le;
    }

    public List<LogEntry> getLogs() { return source.getAll(); }

    public List<LogEntry> getLogsByDate(LocalDate date) {
        return source.getAll().stream()
                .filter(le -> toLocalDate(le.getTimestamp()).equals(date))
                .collect(Collectors.toList());
    }

    public List<DailySummaryItem> getDailySummary(LocalDate start, LocalDate end) {
        Map<LocalDate, DailySummaryItem> map = new TreeMap<>();
        for (LogEntry le : source.getAll()) {
            LocalDate d = toLocalDate(le.getTimestamp());
            if ((d.isEqual(start) || d.isAfter(start)) && (d.isEqual(end) || d.isBefore(end))) {
                map.computeIfAbsent(d, DailySummaryItem::new).increment(le.getEmotion());
            }
        }
        return new ArrayList<>(map.values());
    }

    private static LocalDate toLocalDate(Instant ts) {
        return ts.atZone(ZoneId.systemDefault()).toLocalDate();
    }
}

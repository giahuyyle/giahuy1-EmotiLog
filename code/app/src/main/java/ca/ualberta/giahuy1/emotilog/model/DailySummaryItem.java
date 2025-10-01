package ca.ualberta.giahuy1.emotilog.model;

import java.time.LocalDate;
import java.util.EnumMap;
import java.util.Map;

public class DailySummaryItem {
    private final LocalDate date;
    private final EnumMap<Emotion, Integer> counts = new EnumMap<>(Emotion.class);

    public DailySummaryItem(LocalDate date) {
        this.date = date;
        for (Emotion e : Emotion.values()) counts.put(e, 0);
    }

    public void increment(Emotion e) { counts.put(e, counts.get(e) + 1); }
    public LocalDate getDate() { return date; }
    public Map<Emotion, Integer> getCounts() { return counts; }
    public int getTotal() { return counts.values().stream().mapToInt(Integer::intValue).sum(); }
    public double getFrequency(Emotion e) {
        int total = getTotal();
        return total == 0 ? 0.0 : counts.get(e) / (double) total;
    }
}
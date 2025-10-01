package ca.ualberta.giahuy1.emotilog.model;

import java.time.Instant;
import java.util.UUID;

public class LogEntry {
    private final UUID id;
    private final Emotion emotion;
    private final Instant timestamp;

    public LogEntry(Emotion emotion, Instant timestamp) {
        this.id = UUID.randomUUID();
        this.emotion = emotion;
        this.timestamp = timestamp;
    }

    public UUID getId() { return id; }
    public Emotion getEmotion() { return emotion; }
    public Instant getTimestamp() { return timestamp; }
}

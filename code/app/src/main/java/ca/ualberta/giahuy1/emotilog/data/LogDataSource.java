package ca.ualberta.giahuy1.emotilog.data;

import java.util.List;

import ca.ualberta.giahuy1.emotilog.model.LogEntry;

public interface LogDataSource {
    void add(LogEntry entry);
    List<LogEntry> getAll();
    void clear();
}

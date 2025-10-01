package ca.ualberta.giahuy1.emotilog.data;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import ca.ualberta.giahuy1.emotilog.model.LogEntry;

class InMemoryLogDataSource implements LogDataSource {
    private final List<LogEntry> entries = new ArrayList<>();
    @Override public void add(LogEntry entry) { entries.add(entry); }
    @Override public List<LogEntry> getAll() { return Collections.unmodifiableList(entries); }
    @Override public void clear() { entries.clear(); }
}

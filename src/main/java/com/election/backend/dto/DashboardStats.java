package com.election.backend.dto;

public class DashboardStats {

    private long total;
    private long pending;
    private long resolved;
    private long rejected;

    public DashboardStats(long total, long pending, long resolved, long rejected) {
        this.total = total;
        this.pending = pending;
        this.resolved = resolved;
        this.rejected = rejected;
    }

    public long getTotal() {
        return total;
    }

    public long getPending() {
        return pending;
    }

    public long getResolved() {
        return resolved;
    }

    public long getRejected() {
        return rejected;
    }
}
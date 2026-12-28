package com.candy.assistant;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BrainRecorder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0015\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010+\u001a\u00020\u0017R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0019\"\u0004\b$\u0010\u001bR\u001a\u0010%\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001bR\u001a\u0010(\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0019\"\u0004\b*\u0010\u001b¨\u0006,"}, d2 = {"Lcom/candy/assistant/RecordState;", "", "<init>", "()V", "active", "", "getActive", "()Z", "setActive", "(Z)V", "paused", "getPaused", "setPaused", "failure", "", "getFailure", "()Ljava/lang/String;", "setFailure", "(Ljava/lang/String;)V", "lastPath", "getLastPath", "setLastPath", "lastDurationMs", "", "getLastDurationMs", "()J", "setLastDurationMs", "(J)V", "finishSeq", "getFinishSeq", "setFinishSeq", BrainRecordService.EXTRA_AUDIO, "getAudio", "setAudio", "startedAt", "getStartedAt", "setStartedAt", "pausedAt", "getPausedAt", "setPausedAt", "pausedTotalMs", "getPausedTotalMs", "setPausedTotalMs", "elapsedMs", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class RecordState {
    public static final RecordState INSTANCE = new RecordState();
    private static volatile boolean active;
    private static volatile boolean audio;
    private static volatile String failure;
    private static volatile long finishSeq;
    private static volatile long lastDurationMs;
    private static volatile String lastPath;
    private static volatile boolean paused;
    private static volatile long pausedAt;
    private static volatile long pausedTotalMs;
    private static volatile long startedAt;

    private RecordState() {
    }

    public final boolean getActive() {
        return active;
    }

    public final void setActive(boolean z) {
        active = z;
    }

    public final boolean getPaused() {
        return paused;
    }

    public final void setPaused(boolean z) {
        paused = z;
    }

    public final String getFailure() {
        return failure;
    }

    public final void setFailure(String str) {
        failure = str;
    }

    public final String getLastPath() {
        return lastPath;
    }

    public final void setLastPath(String str) {
        lastPath = str;
    }

    public final long getLastDurationMs() {
        return lastDurationMs;
    }

    public final void setLastDurationMs(long j) {
        lastDurationMs = j;
    }

    public final long getFinishSeq() {
        return finishSeq;
    }

    public final void setFinishSeq(long j) {
        finishSeq = j;
    }

    public final boolean getAudio() {
        return audio;
    }

    public final void setAudio(boolean z) {
        audio = z;
    }

    public final long getStartedAt() {
        return startedAt;
    }

    public final void setStartedAt(long j) {
        startedAt = j;
    }

    public final long getPausedAt() {
        return pausedAt;
    }

    public final void setPausedAt(long j) {
        pausedAt = j;
    }

    public final long getPausedTotalMs() {
        return pausedTotalMs;
    }

    public final void setPausedTotalMs(long j) {
        pausedTotalMs = j;
    }

    public final long elapsedMs() {
        if (!active || startedAt == 0) {
            return 0L;
        }
        long now = paused ? pausedAt : System.currentTimeMillis();
        return RangesKt.coerceAtLeast((now - startedAt) - pausedTotalMs, 0L);
    }
}

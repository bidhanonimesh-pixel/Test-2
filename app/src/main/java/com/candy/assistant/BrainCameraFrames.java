package com.candy.assistant;

import kotlin.Metadata;

/* JADX INFO: compiled from: BrainCamera.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/candy/assistant/BrainCameraFrames;", "", "<init>", "()V", "latest", "", "getLatest", "()[B", "setLatest", "([B)V", "latestAt", "", "getLatestAt", "()J", "setLatestAt", "(J)V", "latestIsFront", "", "getLatestIsFront", "()Z", "setLatestIsFront", "(Z)V", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class BrainCameraFrames {
    public static final BrainCameraFrames INSTANCE = new BrainCameraFrames();
    private static volatile byte[] latest;
    private static volatile long latestAt;
    private static volatile boolean latestIsFront;

    private BrainCameraFrames() {
    }

    public final byte[] getLatest() {
        return latest;
    }

    public final void setLatest(byte[] bArr) {
        latest = bArr;
    }

    public final long getLatestAt() {
        return latestAt;
    }

    public final void setLatestAt(long j) {
        latestAt = j;
    }

    public final boolean getLatestIsFront() {
        return latestIsFront;
    }

    public final void setLatestIsFront(boolean z) {
        latestIsFront = z;
    }
}

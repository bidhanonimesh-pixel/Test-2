package com.candy.assistant;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AudioAgc.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0013\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 (2\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\"\u001a\u00020#J \u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u000e2\b\b\u0002\u0010'\u001a\u00020\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\u0005R\u001a\u0010\u001c\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\u001a\u0010\u001f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\u0018¨\u0006)"}, d2 = {"Lcom/candy/assistant/VoiceFocus;", "", "useFocus", "", "<init>", "(Z)V", "getUseFocus", "()Z", "setUseFocus", "floor", "", "peak", "holdMs", "run", "", "hist", "", "histN", "histI", "steadyFloor", "holdCapMs", "getHoldCapMs", "()D", "setHoldCapMs", "(D)V", "stricter", "getStricter", "setStricter", "minOpenScale", "getMinOpenScale", "setMinOpenScale", "lastOpenAt", "getLastOpenAt", "setLastOpenAt", "reset", "", "pass", "rms", "chunkMs", "zcr", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class VoiceFocus {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final double FOCUS_RATIO = 0.12d;

    @Deprecated
    public static final double HOLD_MS = 450.0d;

    @Deprecated
    public static final double MAX_ZCR = 0.3d;

    @Deprecated
    public static final double MIN_OPEN_RMS = 100.0d;

    @Deprecated
    public static final int ONSET_CHUNKS = 4;

    @Deprecated
    public static final double OPEN_FACTOR = 2.6d;

    @Deprecated
    public static final int STEADY_CHUNKS = 40;

    @Deprecated
    public static final double STEADY_RATIO = 0.14d;
    private int histI;
    private int histN;
    private double holdMs;
    private volatile double lastOpenAt;
    private double peak;
    private int run;
    private double steadyFloor;
    private volatile boolean stricter;
    private volatile boolean useFocus;
    private double floor = -1.0d;
    private final double[] hist = new double[40];
    private volatile double holdCapMs = Double.MAX_VALUE;
    private volatile double minOpenScale = 1.0d;

    public VoiceFocus(boolean useFocus) {
        this.useFocus = useFocus;
    }

    public final boolean getUseFocus() {
        return this.useFocus;
    }

    public final void setUseFocus(boolean z) {
        this.useFocus = z;
    }

    public final double getHoldCapMs() {
        return this.holdCapMs;
    }

    public final void setHoldCapMs(double d) {
        this.holdCapMs = d;
    }

    public final boolean getStricter() {
        return this.stricter;
    }

    public final void setStricter(boolean z) {
        this.stricter = z;
    }

    public final double getMinOpenScale() {
        return this.minOpenScale;
    }

    public final void setMinOpenScale(double d) {
        this.minOpenScale = d;
    }

    public final double getLastOpenAt() {
        return this.lastOpenAt;
    }

    public final void setLastOpenAt(double d) {
        this.lastOpenAt = d;
    }

    public final void reset() {
        this.floor = -1.0d;
        this.peak = 0.0d;
        this.holdMs = 0.0d;
        this.run = 0;
        this.histN = 0;
        this.histI = 0;
        this.steadyFloor = 0.0d;
    }

    public static /* synthetic */ boolean pass$default(VoiceFocus voiceFocus, double d, int i, double d2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            d2 = 0.0d;
        }
        return voiceFocus.pass(d, i, d2);
    }

    public final boolean pass(double rms, int chunkMs, double zcr) {
        double dMin;
        double k = ((double) chunkMs) / 100.0d;
        if (this.floor < 0.0d) {
            dMin = Math.min(rms, 120.0d);
        } else {
            dMin = rms < this.floor ? this.floor + ((rms - this.floor) * 0.3d) : this.floor + ((rms - this.floor) * 0.006d * k);
        }
        this.floor = dMin;
        this.floor = Math.min(this.floor, 600.0d);
        this.hist[this.histI] = rms;
        this.histI = (this.histI + 1) % this.hist.length;
        if (this.histN < this.hist.length) {
            this.histN++;
        }
        if (this.histN == this.hist.length) {
            double m = 0.0d;
            for (double d : this.hist) {
                m += d;
            }
            double m2 = m / ((double) this.hist.length);
            double sd = 0.0d;
            for (double v : this.hist) {
                sd += (v - m2) * (v - m2);
            }
            double sd2 = Math.sqrt(sd / ((double) this.hist.length));
            if (m2 >= 40.0d && m2 <= 2500.0d && sd2 / m2 < 0.14d) {
                this.steadyFloor = m2;
            } else if (rms < this.steadyFloor * 0.5d) {
                this.steadyFloor *= 0.7d;
            } else {
                this.steadyFloor *= 0.99d;
            }
        }
        double sd3 = this.minOpenScale;
        double openAt = Math.max(sd3 * 100.0d, Math.max(this.floor, this.steadyFloor) * 2.6d);
        this.lastOpenAt = openAt;
        boolean voiced = zcr <= 0.0d || zcr < 0.3d || rms > 3.0d * openAt;
        this.run = (rms < openAt || !voiced) ? 0 : Math.min(this.run + 1, 4);
        boolean open = rms >= openAt && voiced && (this.holdMs > 0.0d || this.run >= 4);
        if (open && this.useFocus) {
            if (rms > this.peak) {
                this.peak = rms;
            } else {
                this.peak -= (this.peak * 0.0035d) * k;
            }
            if (this.peak > 0.0d && rms < this.peak * 0.12d && this.holdMs <= 0.0d) {
                open = false;
            }
        } else if (this.useFocus && this.peak > 0.0d) {
            this.peak -= (this.peak * 0.0035d) * k;
        }
        if (open) {
            this.holdMs = Math.min(450.0d, this.holdCapMs);
            return true;
        }
        if (this.holdMs > 0.0d) {
            this.holdMs -= (double) chunkMs;
            return true;
        }
        return false;
    }

    /* JADX INFO: compiled from: AudioAgc.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/candy/assistant/VoiceFocus$Companion;", "", "<init>", "()V", "MIN_OPEN_RMS", "", "OPEN_FACTOR", "FOCUS_RATIO", "HOLD_MS", "ONSET_CHUNKS", "", "MAX_ZCR", "STEADY_CHUNKS", "STEADY_RATIO", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

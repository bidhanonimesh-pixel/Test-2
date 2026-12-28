package com.candy.assistant;

import kotlin.Metadata;
import kotlin.UByte;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SpeechVad.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J(\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\fJ\u0006\u0010\u0018\u001a\u00020\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/candy/assistant/SpeechVad;", "", "minStartChunks", "", "hangoverMs", "<init>", "(II)V", "floor", "", "run", "hang", "value", "", "active", "getActive", "()Z", "noiseFloor", "getNoiseFloor", "()D", "update", "rms", "zcr", "chunkMs", "allowSpeech", "reset", "", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class SpeechVad {
    private static final double ABS_OFF = 120.0d;
    private static final double ABS_ON = 180.0d;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final double MAX_ZCR = 0.42d;
    private static final double RATIO_OFF = 1.7d;
    private static final double RATIO_ON = 2.6d;
    private boolean active;
    private double floor;
    private int hang;
    private final int hangoverMs;
    private final int minStartChunks;
    private int run;

    /* JADX WARN: Illegal instructions before constructor call */
    public SpeechVad() {
        int i = 0;
        this(i, i, 3, null);
    }

    public SpeechVad(int minStartChunks, int hangoverMs) {
        this.minStartChunks = minStartChunks;
        this.hangoverMs = hangoverMs;
        this.floor = -1.0d;
    }

    public /* synthetic */ SpeechVad(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 2 : i, (i3 & 2) != 0 ? 320 : i2);
    }

    public final boolean getActive() {
        return this.active;
    }

    public final double getNoiseFloor() {
        if (this.floor < 0.0d) {
            return 0.0d;
        }
        return this.floor;
    }

    public static /* synthetic */ boolean update$default(SpeechVad speechVad, double d, double d2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = true;
        }
        return speechVad.update(d, d2, i, z);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    public final boolean update(double rms, double zcr, int chunkMs, boolean allowSpeech) {
        boolean speechLike;
        double d;
        double d2;
        double d3;
        if (this.floor < 0.0d) {
            this.floor = RangesKt.coerceAtLeast(rms, 40.0d);
        }
        double on = Math.max(ABS_ON, this.floor * 2.6d);
        double off = Math.max(ABS_OFF, this.floor * RATIO_OFF);
        boolean voiced = zcr < MAX_ZCR || rms > 3.0d * on;
        if (allowSpeech && voiced) {
            if (rms >= (this.active ? off : on)) {
                speechLike = true;
            } else {
                speechLike = false;
            }
        } else {
            speechLike = false;
        }
        if (speechLike) {
            this.run++;
            this.hang = this.hangoverMs;
            if (!this.active && this.run >= this.minStartChunks) {
                this.active = true;
            }
        } else {
            this.run = 0;
            if (this.active) {
                this.hang -= chunkMs;
                if (this.hang <= 0) {
                    this.active = false;
                    this.hang = 0;
                }
            }
            if (rms < this.floor) {
                d = this.floor;
                d2 = rms - this.floor;
                d3 = 0.3d;
            } else {
                d = this.floor;
                d2 = rms - this.floor;
                d3 = 0.01d;
            }
            this.floor = d + (d2 * d3);
        }
        return this.active;
    }

    public final void reset() {
        this.run = 0;
        this.hang = 0;
        this.active = false;
    }

    /* JADX INFO: compiled from: SpeechVad.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/candy/assistant/SpeechVad$Companion;", "", "<init>", "()V", "ABS_ON", "", "ABS_OFF", "RATIO_ON", "RATIO_OFF", "MAX_ZCR", "zcr", "b", "", "len", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final double zcr(byte[] b, int len) {
            Intrinsics.checkNotNullParameter(b, "b");
            int cnt = 0;
            int n = 0;
            int prev = 0;
            int i = 0;
            while (true) {
                if (i + 1 >= len) {
                    break;
                }
                int s = (short) ((b[i + 1] << 8) | (b[i] & UByte.MAX_VALUE));
                if (n > 0) {
                    if ((s >= 0) != (prev >= 0)) {
                        cnt++;
                    }
                }
                prev = s;
                n++;
                i += 2;
            }
            if (n > 1) {
                return ((double) cnt) / ((double) (n - 1));
            }
            return 0.0d;
        }
    }
}

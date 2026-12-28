package com.candy.assistant;

import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AudioAgc.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/candy/assistant/AudioAgc;", "", "<init>", "()V", "gain", "", "floor", "reset", "", "process", "b", "", "len", "", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class AudioAgc {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final double LOUD_RMS = 2600.0d;

    @Deprecated
    public static final double MAX_GAIN = 12.0d;

    @Deprecated
    public static final double MIN_SPEECH_RMS = 45.0d;

    @Deprecated
    public static final double TARGET_RMS = 2200.0d;
    private double gain = 1.0d;
    private double floor = -1.0d;

    public final void reset() {
        this.gain = 1.0d;
        this.floor = -1.0d;
    }

    public final void process(byte[] b, int len) {
        double d;
        Intrinsics.checkNotNullParameter(b, "b");
        double sum = 0.0d;
        int cnt = 0;
        for (int i = 0; i + 1 < len; i += 2) {
            int s = (short) ((b[i + 1] << 8) | (b[i] & UByte.MAX_VALUE));
            sum += ((double) s) * ((double) s);
            cnt++;
        }
        if (cnt == 0) {
            return;
        }
        double rms = Math.sqrt(sum / ((double) cnt));
        this.floor = (this.floor < 0.0d || rms < this.floor) ? rms : this.floor + ((rms - this.floor) * 0.004d);
        double speechMin = Math.max(45.0d, this.floor * 2.0d);
        if (rms > 2600.0d) {
            double d2 = this.gain;
            double sum2 = this.gain;
            d = d2 + ((1.0d - sum2) * 0.6d);
        } else if (rms >= speechMin) {
            double target = RangesKt.coerceIn(2200.0d / rms, 1.0d, 12.0d);
            d = this.gain + ((target - this.gain) * (target < this.gain ? 0.6d : 0.35d));
        } else {
            d = ((this.gain - 1.0d) * 0.985d) + 1.0d;
        }
        double next = d;
        if (this.gain < 1.02d && next < 1.02d) {
            this.gain = next;
            return;
        }
        double g0 = this.gain;
        int i2 = 0;
        int k = 0;
        while (i2 + 1 < len) {
            double g = (((next - g0) * ((double) k)) / ((double) cnt)) + g0;
            int cnt2 = cnt;
            int v = RangesKt.coerceIn((int) (((double) ((short) ((b[i2 + 1] << 8) | (b[i2] & UByte.MAX_VALUE)))) * g), -32768, 32767);
            b[i2] = (byte) (v & KotlinVersion.MAX_COMPONENT_VALUE);
            b[i2 + 1] = (byte) ((v >> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
            i2 += 2;
            k++;
            cnt = cnt2;
            g0 = g0;
        }
        this.gain = next;
    }

    /* JADX INFO: compiled from: AudioAgc.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/candy/assistant/AudioAgc$Companion;", "", "<init>", "()V", "MIN_SPEECH_RMS", "", "LOUD_RMS", "TARGET_RMS", "MAX_GAIN", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

package com.candy.assistant;

import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ZephyrTune.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/candy/assistant/ZephyrTune;", "", "<init>", "()V", "ENABLED", "", "OLD_STYLE", "", "VOICE", "GAIN_MB", "", "PITCH", "", "RATE", "HPF_HZ", "SHELF_HZ", "SHELF_DB", "STYLE", "HighPass", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class ZephyrTune {
    public static final boolean ENABLED = true;
    public static final int GAIN_MB = 700;
    public static final float HPF_HZ = 250.0f;
    public static final ZephyrTune INSTANCE = new ZephyrTune();
    public static final String OLD_STYLE = "Cute, sweet, deeply expressive young female AI assistant speaking fluent natural Hindi at normal pace. Smiling cheerful warmth, lively emotions, and clear bright projection.";
    public static final float PITCH = 1.04f;
    public static final float RATE = 1.0f;
    public static final float SHELF_DB = 2.0f;
    public static final float SHELF_HZ = 3000.0f;
    public static final String STYLE = "19-year-old college girl, light slim feminine timbre, bright and soft, smiling delivery, upbeat and energetic, strong clear vocal volume that cuts through phone speakers, smooth transitions, articulate and mature enough to be taken seriously without sounding juvenile or old. Direction adjustments: young 19-year-old fresh college voice, lively yet clear, avoid babyish tone; natural medium vocal body with clean articulation; loud, upfront, high-projection delivery that cuts clearly through mobile phone speakers; clean, natural rhythmic pacing.";
    public static final String VOICE = "Zephyr";

    private ZephyrTune() {
    }

    /* JADX INFO: compiled from: ZephyrTune.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u001b\u001a\u00020\u001cJ\"\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\u0003R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/candy/assistant/ZephyrTune$HighPass;", "", "sampleRate", "", "hz", "", "<init>", "(IF)V", "s0", "", "s1", "s2", "t1", "t2", "sx1", "sx2", "sy1", "sy2", "b0", "b1", "b2", "a1", "a2", "x1", "x2", "y1", "y2", "reset", "", "process", "pcm", "", "from", "to", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class HighPass {
        private final double a1;
        private final double a2;
        private final double b0;
        private final double b1;
        private final double b2;
        private final double s0;
        private final double s1;
        private final double s2;
        private double sx1;
        private double sx2;
        private double sy1;
        private double sy2;
        private final double t1;
        private final double t2;
        private double x1;
        private double x2;
        private double y1;
        private double y2;

        public HighPass(int sampleRate, float hz) {
            double w0 = (((double) hz) * 6.283185307179586d) / ((double) sampleRate);
            double alpha = Math.sin(w0) / 1.41421356d;
            double c = Math.cos(w0);
            double a0 = alpha + 1.0d;
            this.b0 = ((c + 1.0d) / 2.0d) / a0;
            this.b1 = (-(c + 1.0d)) / a0;
            this.b2 = this.b0;
            this.a1 = (c * (-2.0d)) / a0;
            this.a2 = (1.0d - alpha) / a0;
            double A = Math.pow(10.0d, 0.05d);
            double w = 18849.55592153876d / ((double) sampleRate);
            double cw = Math.cos(w);
            double al = (Math.sin(w) / 2.0d) * Math.sqrt(2.0d);
            double sq = Math.sqrt(A) * 2.0d * al;
            double d = 1;
            double h0 = ((A + d) - ((A - d) * cw)) + sq;
            this.s0 = ((((A + d) + ((A - d) * cw)) + sq) * A) / h0;
            this.s1 = (((-2.0d) * A) * ((A - d) + ((A + d) * cw))) / h0;
            this.s2 = ((((A + d) + ((A - d) * cw)) - sq) * A) / h0;
            this.t1 = (((A - d) - ((A + d) * cw)) * 2.0d) / h0;
            this.t2 = (((A + d) - ((A - d) * cw)) - sq) / h0;
        }

        public /* synthetic */ HighPass(int i, float f, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i2 & 2) != 0 ? 250.0f : f);
        }

        public final void reset() {
            this.x1 = 0.0d;
            this.x2 = 0.0d;
            this.y1 = 0.0d;
            this.y2 = 0.0d;
            this.sx1 = 0.0d;
            this.sx2 = 0.0d;
            this.sy1 = 0.0d;
            this.sy2 = 0.0d;
        }

        public static /* synthetic */ void process$default(HighPass highPass, byte[] bArr, int i, int i2, int i3, Object obj) {
            if ((i3 & 2) != 0) {
                i = 0;
            }
            if ((i3 & 4) != 0) {
                i2 = bArr.length;
            }
            highPass.process(bArr, i, i2);
        }

        public final void process(byte[] pcm, int from, int to) {
            Intrinsics.checkNotNullParameter(pcm, "pcm");
            for (int i = from; i + 1 < to; i += 2) {
                double x = (short) ((pcm[i + 1] << 8) | (pcm[i] & UByte.MAX_VALUE));
                double y = ((((this.b0 * x) + (this.b1 * this.x1)) + (this.b2 * this.x2)) - (this.a1 * this.y1)) - (this.a2 * this.y2);
                this.x2 = this.x1;
                this.x1 = x;
                this.y2 = this.y1;
                this.y1 = y;
                double z = ((((this.s0 * y) + (this.s1 * this.sx1)) + (this.s2 * this.sx2)) - (this.t1 * this.sy1)) - (this.t2 * this.sy2);
                this.sx2 = this.sx1;
                this.sx1 = y;
                this.sy2 = this.sy1;
                this.sy1 = z;
                int v = RangesKt.coerceIn((int) z, -32768, 32767);
                pcm[i] = (byte) (v & KotlinVersion.MAX_COMPONENT_VALUE);
                pcm[i + 1] = (byte) ((v >> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
            }
        }
    }
}

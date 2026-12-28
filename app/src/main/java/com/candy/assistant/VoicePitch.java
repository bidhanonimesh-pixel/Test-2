package com.candy.assistant;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoicePitch.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0017\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001 B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0005J\b\u0010\u001a\u001a\u00020\u0015H\u0002J\r\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\u0002\u0010\u001dJ\u0006\u0010\u001e\u001a\u00020\u001fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/candy/assistant/VoicePitch;", "", "<init>", "()V", "RATE", "", "FRAME", "STEP", "MIN_LAG", "MAX_LAG", "MIN_RMS", "", "MIN_VOICED", "ring", "", "ringN", "ringPos", "acc", "", "accN", "reset", "", "feed", "pcm", "", "count", "analyze", "medianF0", "", "()Ljava/lang/Float;", "verdict", "Lcom/candy/assistant/VoicePitch$Verdict;", "Verdict", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class VoicePitch {
    private static final int FRAME = 640;
    private static final int MAX_LAG = 230;
    private static final int MIN_LAG = 40;
    private static final double MIN_RMS = 500.0d;
    private static final int MIN_VOICED = 45;
    private static final int RATE = 16000;
    private static final int STEP = 320;
    private static int accN;
    private static int ringN;
    private static int ringPos;
    public static final VoicePitch INSTANCE = new VoicePitch();
    private static final float[] ring = new float[160];
    private static final short[] acc = new short[640];

    /* JADX INFO: compiled from: VoicePitch.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/candy/assistant/VoicePitch$Verdict;", "", "<init>", "(Ljava/lang/String;I)V", "ADULT_MALE", "HIGH", "CHILD_LIKE", "UNKNOWN", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public enum Verdict {
        ADULT_MALE,
        HIGH,
        CHILD_LIKE,
        UNKNOWN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Verdict> getEntries() {
            return $ENTRIES;
        }
    }

    private VoicePitch() {
    }

    public final synchronized void reset() {
        ringN = 0;
        ringPos = 0;
        accN = 0;
    }

    public final synchronized void feed(byte[] pcm, int count) {
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        int i = 0;
        while (i + 1 < count) {
            short[] sArr = acc;
            int i2 = accN;
            accN = i2 + 1;
            sArr[i2] = (short) ((pcm[i + 1] << 8) | (pcm[i] & UByte.MAX_VALUE));
            i += 2;
            if (accN == 640) {
                analyze();
                System.arraycopy(acc, STEP, acc, 0, STEP);
                accN = STEP;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00db A[SYNTHETIC] */
    private final void analyze() {
        double[] nr;
        boolean z;
        double d;
        double d2;
        int i;
        double d3;
        double e0 = 0.0d;
        for (int k = 0; k < 640; k++) {
            e0 += ((double) acc[k]) * ((double) acc[k]);
        }
        if (Math.sqrt(e0 / ((double) 640)) < MIN_RMS) {
            return;
        }
        double[] nr2 = new double[231];
        double best = 0.0d;
        int lag = 40;
        for (int i2 = 231; lag < i2; i2 = 231) {
            double s = 0.0d;
            double el = 0.0d;
            int k2 = 0;
            int i3 = 640 - lag;
            while (k2 < i3) {
                s += ((double) acc[k2]) * ((double) acc[k2 + lag]);
                el += ((double) acc[k2 + lag]) * ((double) acc[k2 + lag]);
                k2++;
                nr2 = nr2;
            }
            double[] nr3 = nr2;
            double d4 = Math.sqrt(e0 * el);
            nr3[lag] = d4 > 0.0d ? s / d4 : 0.0d;
            if (nr3[lag] > best) {
                best = nr3[lag];
            }
            lag++;
            nr2 = nr3;
        }
        double[] nr4 = nr2;
        if (best < 0.55d) {
            return;
        }
        int pick = -1;
        int lag2 = 40;
        while (lag2 < 231) {
            if (nr4[lag2] >= 0.92d * best) {
                double d5 = nr4[lag2];
                int i4 = lag2 - 1;
                boolean z2 = false;
                if (i4 >= 0) {
                    nr = nr4;
                    z = i4 < nr.length;
                    if (z) {
                        d = nr[i4];
                    } else {
                        d = 0.0d;
                    }
                    if (d5 >= d) {
                        d2 = nr[lag2];
                        i = lag2 + 1;
                        if (i >= 0 && i < nr.length) {
                            z2 = true;
                        }
                        if (z2) {
                            d3 = nr[i];
                        } else {
                            d3 = 0.0d;
                        }
                        if (d2 >= d3) {
                            pick = lag2;
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    nr = nr4;
                }
                if (z) {
                    d = nr[i4];
                } else {
                    d = 0.0d;
                }
                if (d5 >= d) {
                    d2 = nr[lag2];
                    i = lag2 + 1;
                    if (i >= 0) {
                        z2 = true;
                    }
                    if (z2) {
                        d3 = nr[i];
                    } else {
                        d3 = 0.0d;
                    }
                    if (d2 >= d3) {
                        pick = lag2;
                        break;
                    }
                } else {
                    continue;
                }
            } else {
                nr = nr4;
            }
            lag2++;
            nr4 = nr;
        }
        if (pick < 0) {
            return;
        }
        float f0 = 16000.0f / pick;
        ring[ringPos] = f0;
        ringPos = (ringPos + 1) % ring.length;
        if (ringN < ring.length) {
            ringN++;
        }
    }

    public final synchronized Float medianF0() {
        if (ringN < MIN_VOICED) {
            return null;
        }
        float[] a = Arrays.copyOf(ring, ringN);
        Intrinsics.checkNotNullExpressionValue(a, "copyOf(...)");
        ArraysKt.sort(a);
        return Float.valueOf(a[a.length / 2]);
    }

    public final Verdict verdict() {
        Float fMedianF0 = medianF0();
        if (fMedianF0 == null) {
            return Verdict.UNKNOWN;
        }
        float m = fMedianF0.floatValue();
        if (m >= 270.0f) {
            return Verdict.CHILD_LIKE;
        }
        if (m >= 185.0f) {
            return Verdict.HIGH;
        }
        return m <= 165.0f ? Verdict.ADULT_MALE : Verdict.UNKNOWN;
    }
}

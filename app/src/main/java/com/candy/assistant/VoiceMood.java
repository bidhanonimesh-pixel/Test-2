package com.candy.assistant;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: CandyHeart.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000eJ\u000e\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eJ\b\u0010\u001f\u001a\u0004\u0018\u00010\u0010J\u0006\u0010 \u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/candy/assistant/VoiceMood;", "", "<init>", "()V", "CHUNK_MS", "", "voicedMs", "rmsSum", "", "pauseMs", "pauseCount", "", "curSilence", "wasVoiced", "", "lastLabel", "", "getLastLabel", "()Ljava/lang/String;", "setLastLabel", "(Ljava/lang/String;)V", "lastLabelAt", "lastDetail", "feed", "", "rms", "", "voiced", "commit", "c", "Landroid/content/Context;", "recent", "promptLine", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class VoiceMood {
    private static final long CHUNK_MS = 32;
    public static final VoiceMood INSTANCE = new VoiceMood();
    private static long curSilence;
    private static volatile String lastDetail;
    private static volatile String lastLabel;
    private static volatile long lastLabelAt;
    private static int pauseCount;
    private static long pauseMs;
    private static double rmsSum;
    private static long voicedMs;
    private static boolean wasVoiced;

    private VoiceMood() {
    }

    public final String getLastLabel() {
        return lastLabel;
    }

    public final void setLastLabel(String str) {
        lastLabel = str;
    }

    public final synchronized void feed(float rms, boolean voiced) {
        try {
            if (voiced) {
                voicedMs += CHUNK_MS;
                rmsSum += ((double) rms) * CHUNK_MS;
                if (!wasVoiced) {
                    long j = curSilence;
                    boolean z = false;
                    if (150 <= j && j < 2501) {
                        z = true;
                    }
                    if (z) {
                        pauseMs += curSilence;
                        pauseCount++;
                    }
                }
                curSilence = 0L;
            } else {
                curSilence += CHUNK_MS;
            }
            wasVoiced = voiced;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void commit(Context c) {
        double f0;
        double bF0;
        String label;
        Intrinsics.checkNotNullParameter(c, "c");
        if (voicedMs < AssistantStateMachine.STOP_TIMEOUT_MS) {
            return;
        }
        SharedPreferences p = CandyHeart.INSTANCE.prefs(c);
        double rms = rmsSum / voicedMs;
        double pause = pauseCount > 0 ? pauseMs / ((double) pauseCount) : 300.0d;
        Float fMedianF0 = VoicePitch.INSTANCE.medianF0();
        double f1 = fMedianF0 != null ? fMedianF0.floatValue() : 0.0f;
        int n = p.getInt("vm_n", 0);
        double bRms = p.getFloat("vm_rms", (float) rms);
        double bPause = p.getFloat("vm_pause", (float) pause);
        double bF1 = p.getFloat("vm_f0", (float) f1);
        if (n < 6) {
            f0 = f1;
            bF0 = bF1;
        } else {
            double rr = rms / bRms;
            double pr = pause / bPause;
            double fr = (f1 <= 0.0d || bF1 <= 0.0d) ? 1.0d : f1 / bF1;
            if (rr < 0.72d && (pr > 1.25d || fr < 0.95d)) {
                label = "dheemi aur thaki / udaas-si";
            } else if (rr < 0.72d) {
                label = "kam energy wali, dheemi";
            } else if (rr > 1.35d && fr > 1.06d) {
                label = "tez aur josh / tension wali";
            } else if (rr > 1.35d) {
                label = "zyada tez, josh me";
            } else if (fr >= 0.92d || pr <= 1.2d) {
                label = (fr <= 1.08d || pr >= 0.85d) ? null : "khushi / utsaah wali";
            } else {
                label = "dabi hui, soch me dooba";
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            bF0 = bF1;
            f0 = f1;
            String str = String.format(Locale.US, "loudness x%.2f, pitch x%.2f, pauses x%.2f of his usual", Arrays.copyOf(new Object[]{Double.valueOf(rr), Double.valueOf(fr), Double.valueOf(pr)}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            lastDetail = str;
            if (label != null) {
                lastLabel = label;
                lastLabelAt = System.currentTimeMillis();
            } else if (System.currentTimeMillis() - lastLabelAt > AssistantStateMachine.EVENT_AFTER_USER_OFF_MS) {
                lastLabel = null;
            }
        }
        double a = n < 6 ? 0.35d : 0.12d;
        SharedPreferences.Editor e = p.edit().putInt("vm_n", Math.min(n + 1, 1000)).putFloat("vm_rms", (float) (((rms - bRms) * a) + bRms)).putFloat("vm_pause", (float) (((pause - bPause) * a) + bPause));
        if (f0 > 0.0d) {
            e.putFloat("vm_f0", (float) (bF0 + ((f0 - bF0) * a)));
        }
        e.apply();
        voicedMs = 0L;
        rmsSum = 0.0d;
        pauseMs = 0L;
        pauseCount = 0;
    }

    public final String recent() {
        if (System.currentTimeMillis() - lastLabelAt < 10800000) {
            return lastLabel;
        }
        return null;
    }

    public final String promptLine() {
        String l = recent();
        if (l == null) {
            return "";
        }
        String str = lastDetail;
        return "\n\nVOICE SIGNAL (a soft guess from his voice vs his own usual voice, " + (str != null ? str : "") + "): his voice sounds " + l + " right now. Use it only as a gentle hint, never state it as a fact and never mention loudness / pitch / measuring; if it fits, check in softly (\"aaj thoda alag lag rahe ho, sab theek?\") and let him answer.";
    }
}

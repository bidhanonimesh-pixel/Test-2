package com.candy.assistant;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AudioAgc.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u00072\u0006\u0010\t\u001a\u00020\nH\u0002¢\u0006\u0002\u0010\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\rJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\rJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\rJ\u000e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\rJ\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/candy/assistant/MicReach;", "", "<init>", "()V", "KEY", "", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "c", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "level", "", "set", "", "l", "gateScale", "", "gainMax", "", "noiseFloor", "name", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class MicReach {
    public static final MicReach INSTANCE = new MicReach();
    private static final String KEY = "mic_reach";

    private MicReach() {
    }

    private final SharedPreferences prefs(Context c) {
        return c.getApplicationContext().getSharedPreferences("mira_settings", 0);
    }

    public final int level(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        try {
            return RangesKt.coerceIn(prefs(c).getInt(KEY, 0), 0, 2);
        } catch (Throwable th) {
            return 0;
        }
    }

    public final void set(Context c, int l) {
        Intrinsics.checkNotNullParameter(c, "c");
        try {
            prefs(c).edit().putInt(KEY, RangesKt.coerceIn(l, 0, 2)).commit();
        } catch (Throwable th) {
        }
    }

    public final double gateScale(int l) {
        switch (l) {
            case 1:
                return 0.75d;
            case 2:
                return 0.55d;
            default:
                return 1.0d;
        }
    }

    public final float gainMax(int l) {
        switch (l) {
            case 1:
                return 8.0f;
            case 2:
                return 10.0f;
            default:
                return 5.0f;
        }
    }

    public final float noiseFloor(int l) {
        switch (l) {
            case 1:
                return 50.0f;
            case 2:
                return 40.0f;
            default:
                return 70.0f;
        }
    }

    public final String name(int l) {
        switch (l) {
            case 1:
                return "Door tak (3-4 m)";
            case 2:
                return "Bahut door (shor bhi zyada pakdegi)";
            default:
                return "Normal (paas se, shor kam)";
        }
    }
}

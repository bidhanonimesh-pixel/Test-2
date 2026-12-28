package com.candy.assistant;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AudioAgc.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/candy/assistant/MicNoise;", "", "<init>", "()V", "NOISE_FIXED", "", "level", "getLevel", "()I", "setLevel", "(I)V", "load", "", "c", "Landroid/content/Context;", "label", "", "l", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class MicNoise {
    public static final int NOISE_FIXED = 1;
    public static final MicNoise INSTANCE = new MicNoise();
    private static volatile int level = 1;

    private MicNoise() {
    }

    public final int getLevel() {
        return level;
    }

    public final void setLevel(int i) {
        level = i;
    }

    public final void load(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        level = 1;
    }

    public static /* synthetic */ String label$default(MicNoise micNoise, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = level;
        }
        return micNoise.label(i);
    }

    public final String label(int l) {
        switch (l) {
            case 0:
                return "Normal";
            case 1:
            default:
                return "Strong";
            case 2:
                return "Max";
        }
    }
}

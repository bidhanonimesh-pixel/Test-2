package com.candy.assistant;

import android.content.Context;
import android.graphics.Color;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: LiveCodeOverlay.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/candy/assistant/LiveCodeColors;", "", "<init>", "()V", "PREF", "", "names", "", "getNames", "()Ljava/util/List;", "values", "", "getValues", "()[I", "index", "", "ctx", "Landroid/content/Context;", "color", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class LiveCodeColors {
    public static final String PREF = "live_code_color";
    public static final LiveCodeColors INSTANCE = new LiveCodeColors();
    private static final List<String> names = CollectionsKt.listOf((Object[]) new String[]{"Green", "Cyan", "Blue", "Purple", "Pink", "Orange", "Yellow", "White"});
    private static final int[] values = {Color.parseColor("#3DFF7A"), Color.parseColor("#4CE0F5"), Color.parseColor("#5B8CFF"), Color.parseColor("#B58CFF"), Color.parseColor("#FF6FB5"), Color.parseColor("#FFA24C"), Color.parseColor("#FFE066"), Color.parseColor("#FFFFFF")};

    private LiveCodeColors() {
    }

    public final List<String> getNames() {
        return names;
    }

    public final int[] getValues() {
        return values;
    }

    public final int index(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return RangesKt.coerceIn(ctx.getSharedPreferences("mira_settings", 0).getInt(PREF, 0), 0, ArraysKt.getLastIndex(values));
    }

    public final int color(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return values[index(ctx)];
    }
}

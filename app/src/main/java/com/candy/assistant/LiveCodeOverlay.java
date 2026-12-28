package com.candy.assistant;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.provider.Settings;
import android.view.WindowManager;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LiveCodeOverlay.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\tR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/candy/assistant/LiveCodeOverlay;", "", "<init>", "()V", "view", "Landroid/widget/TextView;", "update", "", "ctx", "Landroid/content/Context;", "code", "", "hide", "canDraw", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class LiveCodeOverlay {
    public static final LiveCodeOverlay INSTANCE = new LiveCodeOverlay();
    private static TextView view;

    private LiveCodeOverlay() {
    }

    public final void update(Context ctx, String code) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(code, "code");
        Context app = ctx.getApplicationContext();
        if (!StringsKt.isBlank(code)) {
            Intrinsics.checkNotNull(app);
            if (canDraw(app)) {
                Object systemService = app.getSystemService("window");
                WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
                if (windowManager == null) {
                    return;
                }
                WindowManager wm = windowManager;
                TextView v = view;
                if (v == null) {
                    TextView v2 = new TextView(app);
                    v2.setTypeface(Typeface.MONOSPACE);
                    v2.setTextSize(10.5f);
                    v2.setLineSpacing(0.0f, 1.12f);
                    v2.setGravity(8388691);
                    v2.setMaxLines(45);
                    v2.setHorizontallyScrolling(true);
                    float d = app.getResources().getDisplayMetrics().density;
                    float f = 14;
                    v2.setPadding((int) (f * d), (int) (60 * d), (int) (f * d), (int) (120 * d));
                    v2.setBackgroundColor(Color.argb(70, 0, 0, 0));
                    WindowManager.LayoutParams lp = new WindowManager.LayoutParams(-1, -1, 2038, 792, -3);
                    try {
                        wm.addView(v2, lp);
                        view = v2;
                        v = v2;
                    } catch (Exception e) {
                        return;
                    }
                }
                int c = LiveCodeColors.INSTANCE.color(app);
                v.setTextColor((16777215 & c) | (-939524096));
                v.setText(CollectionsKt.joinToString$default(CollectionsKt.takeLast(StringsKt.lines(code), 45), "\n", null, null, 0, null, new Function1() { // from class: com.candy.assistant.LiveCodeOverlay$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LiveCodeOverlay.update$lambda$1((String) obj);
                    }
                }, 30, null));
                return;
            }
        }
        Intrinsics.checkNotNull(app);
        hide(app);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence update$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.take(it, 70);
    }

    public final void hide(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        TextView v = view;
        if (v == null) {
            return;
        }
        view = null;
        try {
            Object systemService = ctx.getApplicationContext().getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            ((WindowManager) systemService).removeViewImmediate(v);
        } catch (Exception e) {
        }
    }

    public final boolean canDraw(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return Settings.canDrawOverlays(ctx);
    }
}

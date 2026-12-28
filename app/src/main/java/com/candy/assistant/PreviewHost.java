package com.candy.assistant;

import android.app.Dialog;
import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: CodingKit.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u001b\u001a\u00020\u0013R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/candy/assistant/PreviewHost;", "", "<init>", "()V", "dialog", "Ljava/lang/ref/WeakReference;", "Landroid/app/Dialog;", "getDialog", "()Ljava/lang/ref/WeakReference;", "setDialog", "(Ljava/lang/ref/WeakReference;)V", "showPreview", "Lkotlin/Function0;", "", "getShowPreview", "()Lkotlin/jvm/functions/Function0;", "setShowPreview", "(Lkotlin/jvm/functions/Function0;)V", "pending", "", "getPending", "()Z", "setPending", "(Z)V", "foreground", "getForeground", "setForeground", "dismiss", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class PreviewHost {
    public static final PreviewHost INSTANCE = new PreviewHost();
    private static volatile WeakReference<Dialog> dialog;
    private static volatile boolean foreground;
    private static volatile boolean pending;
    private static volatile Function0<Unit> showPreview;

    private PreviewHost() {
    }

    public final WeakReference<Dialog> getDialog() {
        return dialog;
    }

    public final void setDialog(WeakReference<Dialog> weakReference) {
        dialog = weakReference;
    }

    public final Function0<Unit> getShowPreview() {
        return showPreview;
    }

    public final void setShowPreview(Function0<Unit> function0) {
        showPreview = function0;
    }

    public final boolean getPending() {
        return pending;
    }

    public final void setPending(boolean z) {
        pending = z;
    }

    public final boolean getForeground() {
        return foreground;
    }

    public final void setForeground(boolean z) {
        foreground = z;
    }

    public final boolean dismiss() {
        final Dialog d;
        WeakReference<Dialog> weakReference = dialog;
        if (weakReference == null || (d = weakReference.get()) == null || !d.isShowing()) {
            return false;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.candy.assistant.PreviewHost$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                PreviewHost.dismiss$lambda$0(d);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dismiss$lambda$0(Dialog $d) {
        try {
            $d.dismiss();
        } catch (Exception e) {
        }
    }
}

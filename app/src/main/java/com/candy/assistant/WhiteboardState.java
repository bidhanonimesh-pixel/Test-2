package com.candy.assistant;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BrainWhiteboard.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u001b\u001a\u00020\u00182\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017J\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u001eJ\u000e\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\fJ\u000e\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\tJ\u0006\u0010#\u001a\u00020\u0018J\b\u0010$\u001a\u00020\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/candy/assistant/WhiteboardState;", "", "<init>", "()V", "MAX_OPS", "", "lock", "ops", "Ljava/util/ArrayList;", "Lcom/candy/assistant/WbOp;", "Lkotlin/collections/ArrayList;", "value", "", "title", "getTitle", "()Ljava/lang/String;", "attached", "Lcom/candy/assistant/WhiteboardActivity;", "getAttached", "()Lcom/candy/assistant/WhiteboardActivity;", "setAttached", "(Lcom/candy/assistant/WhiteboardActivity;)V", "listener", "Lkotlin/Function0;", "", "ui", "Landroid/os/Handler;", "setListener", "l", "snapshot", "", "setTitle", "t", "add", "op", "clear", "notifyChanged", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class WhiteboardState {
    public static final int MAX_OPS = 400;
    private static volatile WhiteboardActivity attached;
    private static Function0<Unit> listener;
    public static final WhiteboardState INSTANCE = new WhiteboardState();
    private static final Object lock = new Object();
    private static final ArrayList<WbOp> ops = new ArrayList<>();
    private static volatile String title = "Whiteboard";
    private static final Handler ui = new Handler(Looper.getMainLooper());

    private WhiteboardState() {
    }

    public final String getTitle() {
        return title;
    }

    public final WhiteboardActivity getAttached() {
        return attached;
    }

    public final void setAttached(WhiteboardActivity whiteboardActivity) {
        attached = whiteboardActivity;
    }

    public final void setListener(Function0<Unit> l) {
        listener = l;
    }

    public final List<WbOp> snapshot() {
        ArrayList arrayList;
        synchronized (lock) {
            arrayList = new ArrayList(ops);
        }
        return arrayList;
    }

    public final void setTitle(String t) {
        Intrinsics.checkNotNullParameter(t, "t");
        String strClean = BrainCore.INSTANCE.clean(t, 60);
        if (StringsKt.isBlank(strClean)) {
            strClean = "Whiteboard";
        }
        title = strClean;
    }

    public final void add(WbOp op) {
        Intrinsics.checkNotNullParameter(op, "op");
        synchronized (lock) {
            ops.add(op);
            while (ops.size() > 400) {
                ops.remove(0);
            }
            Unit unit = Unit.INSTANCE;
        }
        notifyChanged();
    }

    public final void clear() {
        synchronized (lock) {
            ops.clear();
            Unit unit = Unit.INSTANCE;
        }
        notifyChanged();
    }

    private final void notifyChanged() {
        final Function0<Unit> function0 = listener;
        if (function0 == null) {
            return;
        }
        ui.post(new Runnable() { // from class: com.candy.assistant.WhiteboardState$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                WhiteboardState.notifyChanged$lambda$4(function0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyChanged$lambda$4(Function0 $l) {
        try {
            $l.invoke();
        } catch (Throwable th) {
        }
    }
}

package com.candy.assistant;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Bundle;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrainLife.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0007H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/candy/assistant/BrainClipActivity;", "Landroid/app/Activity;", "<init>", "()V", "done", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onWindowFocusChanged", "hasFocus", "onDestroy", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class BrainClipActivity extends Activity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile BrainClipActivity current;
    private static volatile String result;
    private static volatile CountDownLatch waiter;
    private boolean done;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        current = this;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (!hasFocus || this.done) {
            return;
        }
        this.done = true;
        String text = null;
        try {
            Object systemService = getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ClipboardManager cm = (ClipboardManager) systemService;
            ClipData clip = cm.getPrimaryClip();
            if (clip != null && clip.getItemCount() > 0) {
                CharSequence charSequenceCoerceToText = clip.getItemAt(0).coerceToText(this);
                text = charSequenceCoerceToText != null ? charSequenceCoerceToText.toString() : null;
            }
        } catch (Throwable th) {
        }
        result = text;
        CountDownLatch countDownLatch = waiter;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
        finish();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        if (current == this) {
            current = null;
        }
        super.onDestroy();
    }

    /* JADX INFO: compiled from: BrainLife.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0016\u001a\u00020\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/candy/assistant/BrainClipActivity$Companion;", "", "<init>", "()V", "waiter", "Ljava/util/concurrent/CountDownLatch;", "getWaiter", "()Ljava/util/concurrent/CountDownLatch;", "setWaiter", "(Ljava/util/concurrent/CountDownLatch;)V", "result", "", "getResult", "()Ljava/lang/String;", "setResult", "(Ljava/lang/String;)V", "current", "Lcom/candy/assistant/BrainClipActivity;", "getCurrent", "()Lcom/candy/assistant/BrainClipActivity;", "setCurrent", "(Lcom/candy/assistant/BrainClipActivity;)V", "closeIfOpen", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CountDownLatch getWaiter() {
            return BrainClipActivity.waiter;
        }

        public final void setWaiter(CountDownLatch countDownLatch) {
            BrainClipActivity.waiter = countDownLatch;
        }

        public final String getResult() {
            return BrainClipActivity.result;
        }

        public final void setResult(String str) {
            BrainClipActivity.result = str;
        }

        public final BrainClipActivity getCurrent() {
            return BrainClipActivity.current;
        }

        public final void setCurrent(BrainClipActivity brainClipActivity) {
            BrainClipActivity.current = brainClipActivity;
        }

        public final void closeIfOpen() {
            final BrainClipActivity a = getCurrent();
            if (a == null) {
                return;
            }
            try {
                a.runOnUiThread(new Runnable() { // from class: com.candy.assistant.BrainClipActivity$Companion$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.finish();
                    }
                });
            } catch (Throwable th) {
            }
        }
    }
}

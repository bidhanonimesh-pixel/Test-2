package com.candy.assistant;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CandyBootReceiver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/candy/assistant/CandyBootReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyBootReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action;
        Intrinsics.checkNotNullParameter(context, "context");
        if (intent == null || (action = intent.getAction()) == null) {
            return;
        }
        boolean ok = Intrinsics.areEqual(action, "android.intent.action.BOOT_COMPLETED") || Intrinsics.areEqual(action, "android.intent.action.MY_PACKAGE_REPLACED") || Intrinsics.areEqual(action, "android.intent.action.QUICKBOOT_POWERON") || Intrinsics.areEqual(action, "com.htc.intent.action.QUICKBOOT_POWERON");
        if (ok) {
            final Context app = context.getApplicationContext();
            final BroadcastReceiver.PendingResult pending = goAsync();
            new Thread(new Runnable() { // from class: com.candy.assistant.CandyBootReceiver$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CandyBootReceiver.onReceive$lambda$0(app, pending);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReceive$lambda$0(Context $app, BroadcastReceiver.PendingResult $pending) {
        try {
            CandyAutoStart candyAutoStart = CandyAutoStart.INSTANCE;
            Intrinsics.checkNotNull($app);
            candyAutoStart.restore($app, true);
        } catch (Throwable th) {
        }
        try {
            try {
                BrainScheduler brainScheduler = BrainScheduler.INSTANCE;
                Intrinsics.checkNotNull($app);
                brainScheduler.restoreAll($app);
                $pending.finish();
            } catch (Throwable th2) {
                $pending.finish();
            }
        } catch (Throwable th3) {
        }
    }
}

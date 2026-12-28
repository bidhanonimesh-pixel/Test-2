package com.candy.assistant;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.service.notification.NotificationListenerService;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CandyBootReceiver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u000e\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/candy/assistant/CandyAutoStart;", "", "<init>", "()V", "ALERT_ID", "", "AUDIT_PREFS", "", "noteListenerConnected", "", "ctx", "Landroid/content/Context;", "listenerLine", "restore", "fromBoot", "", "onAppOpened", "rebindListenerIfNeeded", "restoreWakeWord", "postTapNotification", "clearTapNotification", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyAutoStart {
    private static final int ALERT_ID = 4715;
    private static final String AUDIT_PREFS = "mira_autoreply_audit";
    public static final CandyAutoStart INSTANCE = new CandyAutoStart();

    private CandyAutoStart() {
    }

    public final void noteListenerConnected(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ctx.getApplicationContext().getSharedPreferences(AUDIT_PREFS, 0).edit().putLong("listener_at", System.currentTimeMillis()).apply();
    }

    public final String listenerLine(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (!CandyNotificationListener.INSTANCE.isEnabled(ctx)) {
            return "⚠ Notification access OFF hai";
        }
        long at = ctx.getSharedPreferences(AUDIT_PREFS, 0).getLong("listener_at", 0L);
        SimpleDateFormat fmt = new SimpleDateFormat("dd MMM HH:mm", Locale.getDefault());
        String str = "";
        if (CandyNotificationListener.INSTANCE.getConnected()) {
            if (at > 0) {
                str = " (connect: " + fmt.format(new Date(at)) + ")";
            }
            return "Auto-start: listener chal raha hai ✓" + str;
        }
        if (at > 0) {
            str = " (aakhri baar: " + fmt.format(new Date(at)) + ")";
        }
        return "⚠ Listener abhi connect nahi hai" + str + " — Candy kholne par dobara jud jata hai";
    }

    public final void restore(Context ctx, boolean fromBoot) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        rebindListenerIfNeeded(ctx);
        restoreWakeWord(ctx, fromBoot);
    }

    public final void onAppOpened(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        rebindListenerIfNeeded(ctx);
        clearTapNotification(ctx);
    }

    public final void rebindListenerIfNeeded(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            CandyAutoReplyModule.Settings s = CandyAutoReplyModule.INSTANCE.settings(ctx);
            if (s.getEnabled() && CandyNotificationListener.INSTANCE.isEnabled(ctx) && !CandyNotificationListener.INSTANCE.getConnected()) {
                NotificationListenerService.requestRebind(new ComponentName(ctx, (Class<?>) CandyNotificationListener.class));
            }
        } catch (Throwable th) {
        }
    }

    private final void restoreWakeWord(Context ctx, boolean fromBoot) {
        try {
            if (CandyWakeWordService.INSTANCE.isEnabled(ctx) && ctx.checkSelfPermission("android.permission.RECORD_AUDIO") == 0 && !CandyWakeWordService.INSTANCE.getRunning()) {
                CandyWakeWordService.INSTANCE.start(ctx);
                if (fromBoot) {
                    try {
                        Thread.sleep(AssistantStateMachine.STOP_TIMEOUT_MS);
                    } catch (InterruptedException e) {
                    }
                    if (!CandyWakeWordService.INSTANCE.getRunning()) {
                        postTapNotification(ctx);
                    }
                }
            }
        } catch (Throwable th) {
        }
    }

    private final void postTapNotification(Context ctx) {
        try {
            Object systemService = ctx.getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager nm = (NotificationManager) systemService;
            nm.createNotificationChannel(new NotificationChannel("mira_wake_alert", "Hey Candy alert", 3));
            PendingIntent open = PendingIntent.getActivity(ctx, 3, new Intent(ctx, (Class<?>) MainActivity.class).addFlags(268435456), 201326592);
            Notification n = new Notification.Builder(ctx, "mira_wake_alert").setContentTitle("Candy ON karne ke liye tap karo").setContentText("Phone restart hua - ek tap par \"Hey Candy\" dobara chalu ho jayega (Auto-Reply apne aap chal raha hai)").setSmallIcon(android.R.drawable.ic_btn_speak_now).setContentIntent(open).setAutoCancel(true).build();
            Intrinsics.checkNotNullExpressionValue(n, "build(...)");
            nm.notify(ALERT_ID, n);
        } catch (Throwable th) {
        }
    }

    public final void clearTapNotification(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            Object systemService = ctx.getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager) systemService).cancel(ALERT_ID);
        } catch (Throwable th) {
        }
    }
}

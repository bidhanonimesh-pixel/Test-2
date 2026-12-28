package com.candy.assistant;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CandyKeepAliveService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\"\u0010\b\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000f"}, d2 = {"Lcom/candy/assistant/CandyKeepAliveService;", "Landroid/app/Service;", "<init>", "()V", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onStartCommand", "", "flags", "startId", "onDestroy", "", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyKeepAliveService extends Service {
    private static final String CHANNEL_ID = "candy_live_quiet";
    private static final int NOTIFICATION_ID = 4711;
    private static volatile long pendingAt;
    private static volatile boolean stopWanted;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AtomicInteger pendingStarts = new AtomicInteger(0);

    /* JADX INFO: compiled from: CandyKeepAliveService.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/candy/assistant/CandyKeepAliveService$Companion;", "", "<init>", "()V", "CHANNEL_ID", "", "NOTIFICATION_ID", "", "pendingStarts", "Ljava/util/concurrent/atomic/AtomicInteger;", "pendingAt", "", "stopWanted", "", "start", "", "context", "Landroid/content/Context;", "stop", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void start(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                Context app = context.getApplicationContext();
                if (app.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    return;
                }
                CandyKeepAliveService.stopWanted = false;
                CandyKeepAliveService.pendingStarts.incrementAndGet();
                CandyKeepAliveService.pendingAt = SystemClock.elapsedRealtime();
                app.startForegroundService(new Intent(app, (Class<?>) CandyKeepAliveService.class));
            } catch (Exception e) {
                if (CandyKeepAliveService.pendingStarts.get() > 0) {
                    CandyKeepAliveService.pendingStarts.decrementAndGet();
                }
            }
        }

        public final void stop(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                if (CandyKeepAliveService.pendingStarts.get() > 0 && SystemClock.elapsedRealtime() - CandyKeepAliveService.pendingAt > 10000) {
                    CandyKeepAliveService.pendingStarts.set(0);
                }
                if (CandyKeepAliveService.pendingStarts.get() > 0) {
                    CandyKeepAliveService.stopWanted = true;
                } else {
                    Context app = context.getApplicationContext();
                    app.stopService(new Intent(app, (Class<?>) CandyKeepAliveService.class));
                }
            } catch (Exception e) {
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        boolean sessionLive;
        boolean ok = false;
        try {
            Object systemService = getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager manager = (NotificationManager) systemService;
            NotificationChannel $this$onStartCommand_u24lambda_u240 = new NotificationChannel(CHANNEL_ID, "Candy voice session", 1);
            $this$onStartCommand_u24lambda_u240.setLockscreenVisibility(-1);
            $this$onStartCommand_u24lambda_u240.setShowBadge(false);
            manager.createNotificationChannel($this$onStartCommand_u24lambda_u240);
            try {
                manager.deleteNotificationChannel("mira_live");
            } catch (Exception e) {
            }
            Notification notification = new Notification.Builder(this, CHANNEL_ID).setContentTitle("Candy is listening").setContentText("Voice assistant session is active").setSmallIcon(android.R.drawable.ic_btn_speak_now).setVisibility(-1).setOngoing(true).build();
            Intrinsics.checkNotNullExpressionValue(notification, "build(...)");
            try {
                if (Build.VERSION.SDK_INT >= 30) {
                    startForeground(NOTIFICATION_ID, notification, 128);
                } else {
                    startForeground(NOTIFICATION_ID, notification);
                }
                ok = true;
            } catch (Exception e2) {
                try {
                    startForeground(NOTIFICATION_ID, notification);
                    ok = true;
                } catch (Exception e3) {
                }
            }
        } catch (Exception e4) {
        }
        int stillPending = pendingStarts.get() > 0 ? pendingStarts.decrementAndGet() : 0;
        try {
            sessionLive = AssistantState.INSTANCE.sessionActive(this);
        } catch (Throwable th) {
            sessionLive = true;
        }
        if (stillPending != 0) {
            return 2;
        }
        if (stopWanted || !ok || !sessionLive) {
            stopWanted = false;
            try {
                stopForeground(true);
            } catch (Exception e5) {
            }
            stopSelf();
            return 2;
        }
        return 2;
    }

    @Override // android.app.Service
    public void onDestroy() {
        stopWanted = false;
        super.onDestroy();
    }
}

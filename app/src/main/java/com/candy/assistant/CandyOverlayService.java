package com.candy.assistant;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CandyOverlayService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 )2\u00020\u0001:\u0002)*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\"\u0010\u0014\u001a\u00020\u00152\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0016J\u0012\u0010\u0018\u001a\u00020\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u001e\u001a\u00020\u0013H\u0002J\b\u0010\u001f\u001a\u00020\u0013H\u0002J\b\u0010 \u001a\u00020\u0013H\u0002J\b\u0010!\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\u0013H\u0002J\b\u0010'\u001a\u00020\u0013H\u0002J\b\u0010(\u001a\u00020\u0013H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/candy/assistant/CandyOverlayService;", "Landroid/app/Service;", "<init>", "()V", "handler", "Landroid/os/Handler;", "wm", "Landroid/view/WindowManager;", "view", "Lcom/candy/assistant/CandyOverlayService$OverlayView;", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "sessionOn", "", "sessionListener", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "onCreate", "", "onStartCommand", "", "flags", "startId", "onTaskRemoved", "rootIntent", "cycleActive", "consumed", "endRunnable", "Ljava/lang/Runnable;", "showCycle", "hideNow", "finishCycle", "screenSize", "", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "ensure", "remove", "onDestroy", "Companion", "OverlayView", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyOverlayService extends Service {
    public static final String ACTION_HIDE_ORB = "com.candy.assistant.OVERLAY_HIDE_ORB";
    public static final String ACTION_SHOW_ORB = "com.candy.assistant.OVERLAY_SHOW_ORB";
    public static final String ACTION_START = "com.candy.assistant.OVERLAY_START";
    public static final String ACTION_STOP = "com.candy.assistant.OVERLAY_STOP";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long OVERLAY_MS = 3000;
    private static volatile CandyOverlayService instance;
    private static volatile boolean orbSuppressed;
    private boolean consumed;
    private boolean cycleActive;
    private OverlayView view;
    private WindowManager wm;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final SharedPreferences.OnSharedPreferenceChangeListener sessionListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.candy.assistant.CandyOverlayService$$ExternalSyntheticLambda0
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            CandyOverlayService.sessionListener$lambda$1(CandyOverlayService.this, sharedPreferences, str);
        }
    };
    private final Runnable endRunnable = new Runnable() { // from class: com.candy.assistant.CandyOverlayService$$ExternalSyntheticLambda1
        @Override // java.lang.Runnable
        public final void run() {
            CandyOverlayService.endRunnable$lambda$2(CandyOverlayService.this);
        }
    };

    /* JADX INFO: compiled from: CandyOverlayService.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u0018\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/candy/assistant/CandyOverlayService$Companion;", "", "<init>", "()V", "ACTION_START", "", "ACTION_STOP", "ACTION_SHOW_ORB", "ACTION_HIDE_ORB", "OVERLAY_MS", "", "orbSuppressed", "", "getOrbSuppressed", "()Z", "setOrbSuppressed", "(Z)V", "instance", "Lcom/candy/assistant/CandyOverlayService;", "start", "", "context", "Landroid/content/Context;", "stop", "showOrb", "hideOrb", "command", "action", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean getOrbSuppressed() {
            return CandyOverlayService.orbSuppressed;
        }

        public final void setOrbSuppressed(boolean z) {
            CandyOverlayService.orbSuppressed = z;
        }

        public final void start(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (Settings.canDrawOverlays(context)) {
                try {
                    context.startService(new Intent(context, (Class<?>) CandyOverlayService.class).setAction(CandyOverlayService.ACTION_START));
                } catch (Exception e) {
                }
            }
        }

        public final void stop(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                context.stopService(new Intent(context, (Class<?>) CandyOverlayService.class).setAction(CandyOverlayService.ACTION_STOP));
            } catch (Exception e) {
            }
        }

        public final void showOrb(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            command(context, CandyOverlayService.ACTION_SHOW_ORB);
        }

        public final void hideOrb(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            command(context, CandyOverlayService.ACTION_HIDE_ORB);
        }

        private final void command(Context context, final String action) {
            final CandyOverlayService svc = CandyOverlayService.instance;
            if (svc != null) {
                svc.handler.post(new Runnable() { // from class: com.candy.assistant.CandyOverlayService$Companion$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        CandyOverlayService.Companion.command$lambda$0(action, svc);
                    }
                });
            } else {
                try {
                    context.startService(new Intent(context, (Class<?>) CandyOverlayService.class).setAction(action));
                } catch (Exception e) {
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void command$lambda$0(String $action, CandyOverlayService $svc) {
            if (Intrinsics.areEqual($action, CandyOverlayService.ACTION_SHOW_ORB)) {
                $svc.showCycle();
            } else {
                $svc.hideNow();
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    private final boolean sessionOn() {
        return getSharedPreferences("mira_session", 0).getBoolean("active", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sessionListener$lambda$1(final CandyOverlayService this$0, SharedPreferences sharedPreferences, String key) {
        if (Intrinsics.areEqual(key, "active") && !this$0.sessionOn()) {
            this$0.handler.post(new Runnable() { // from class: com.candy.assistant.CandyOverlayService$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    CandyOverlayService.sessionListener$lambda$1$lambda$0(this$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sessionListener$lambda$1$lambda$0(CandyOverlayService this$0) {
        this$0.handler.removeCallbacks(this$0.endRunnable);
        this$0.cycleActive = false;
        this$0.consumed = false;
        this$0.remove();
        this$0.stopSelf();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        instance = this;
        Object systemService = getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.wm = (WindowManager) systemService;
        getSharedPreferences("mira_session", 0).registerOnSharedPreferenceChangeListener(this.sessionListener);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x004c A[ADDED_TO_REGION] */
    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            switch (action) {
                case "com.candy.assistant.OVERLAY_HIDE_ORB":
                    hideNow();
                    break;
                case "com.candy.assistant.OVERLAY_STOP":
                    remove();
                    stopSelf();
                    break;
                case "com.candy.assistant.OVERLAY_SHOW_ORB":
                    showCycle();
                    break;
                default:
                    boolean on = getSharedPreferences("mira_session", 0).getBoolean("active", false);
                    if (intent == null || on) {
                        ensure();
                    } else {
                        stopSelf();
                    }
                    break;
            }
            return 2;
        }
        boolean on2 = getSharedPreferences("mira_session", 0).getBoolean("active", false);
        if (intent == null) {
        }
        ensure();
        return 2;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent rootIntent) {
        try {
            AssistantState.INSTANCE.forceReset(this, StopReason.USER);
        } catch (Exception e) {
        }
        this.handler.removeCallbacks(this.endRunnable);
        this.cycleActive = false;
        this.consumed = false;
        remove();
        stopSelf();
        super.onTaskRemoved(rootIntent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void endRunnable$lambda$2(CandyOverlayService this$0) {
        this$0.consumed = true;
        this$0.finishCycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCycle() {
        if (orbSuppressed || this.cycleActive || this.consumed) {
            return;
        }
        ensure();
        OverlayView v = this.view;
        if (v == null) {
            return;
        }
        this.cycleActive = true;
        v.begin();
        this.handler.postDelayed(this.endRunnable, 3000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideNow() {
        this.consumed = false;
        finishCycle();
    }

    private final void finishCycle() {
        this.handler.removeCallbacks(this.endRunnable);
        this.cycleActive = false;
        OverlayView overlayView = this.view;
        if (overlayView != null) {
            overlayView.endOrb();
        }
    }

    private final int[] screenSize() {
        if (Build.VERSION.SDK_INT >= 30) {
            WindowManager windowManager = this.wm;
            Intrinsics.checkNotNull(windowManager);
            Rect b = windowManager.getCurrentWindowMetrics().getBounds();
            Intrinsics.checkNotNullExpressionValue(b, "getBounds(...)");
            return new int[]{b.width(), b.height()};
        }
        DisplayMetrics m = new DisplayMetrics();
        WindowManager windowManager2 = this.wm;
        Intrinsics.checkNotNull(windowManager2);
        windowManager2.getDefaultDisplay().getRealMetrics(m);
        return new int[]{m.widthPixels, m.heightPixels};
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        OverlayView v = this.view;
        if (v == null) {
            return;
        }
        try {
            ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
            WindowManager.LayoutParams lp = (WindowManager.LayoutParams) layoutParams;
            int[] sz = screenSize();
            lp.width = sz[0];
            lp.height = sz[1];
            WindowManager windowManager = this.wm;
            if (windowManager != null) {
                windowManager.updateViewLayout(v, lp);
            }
        } catch (Exception e) {
        }
    }

    private final void ensure() {
        if (this.view != null || !Settings.canDrawOverlays(this) || !sessionOn()) {
            return;
        }
        try {
            OverlayView v = new OverlayView(this);
            int[] sz = screenSize();
            WindowManager.LayoutParams $this$ensure_u24lambda_u243 = new WindowManager.LayoutParams(sz[0], sz[1], 2038, 16778008, -3);
            $this$ensure_u24lambda_u243.gravity = 8388659;
            $this$ensure_u24lambda_u243.x = 0;
            $this$ensure_u24lambda_u243.y = 0;
            if (Build.VERSION.SDK_INT >= 30) {
                $this$ensure_u24lambda_u243.setFitInsetsTypes(0);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                $this$ensure_u24lambda_u243.alpha = 0.79f;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                $this$ensure_u24lambda_u243.layoutInDisplayCutoutMode = 3;
            } else if (Build.VERSION.SDK_INT >= 28) {
                $this$ensure_u24lambda_u243.layoutInDisplayCutoutMode = 1;
            }
            this.view = v;
            WindowManager windowManager = this.wm;
            if (windowManager != null) {
                windowManager.addView(v, $this$ensure_u24lambda_u243);
            }
        } catch (Exception e) {
            this.view = null;
        }
    }

    private final void remove() {
        OverlayView v = this.view;
        if (v == null) {
            return;
        }
        v.hide();
        try {
            WindowManager windowManager = this.wm;
            if (windowManager != null) {
                windowManager.removeViewImmediate(v);
            }
        } catch (Exception e) {
            try {
                WindowManager windowManager2 = this.wm;
                if (windowManager2 != null) {
                    windowManager2.removeView(v);
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Exception e2) {
                Unit unit2 = Unit.INSTANCE;
            }
        }
        this.view = null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        getSharedPreferences("mira_session", 0).unregisterOnSharedPreferenceChangeListener(this.sessionListener);
        this.handler.removeCallbacks(this.endRunnable);
        this.cycleActive = false;
        remove();
        instance = null;
        super.onDestroy();
    }

    /* JADX INFO: compiled from: CandyOverlayService.kt */
    @Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010>\u001a\u00020?J\u0006\u0010@\u001a\u00020?J\u0006\u0010A\u001a\u00020?J(\u0010B\u001a\u00020?2\u0006\u0010C\u001a\u00020\f2\u0006\u0010D\u001a\u00020\f2\u0006\u0010E\u001a\u00020\f2\u0006\u0010F\u001a\u00020\fH\u0014J\u0018\u0010G\u001a\u00020?2\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020\u0007H\u0002J\u0010\u0010K\u001a\u0002022\u0006\u0010L\u001a\u00020\fH\u0002J\u0018\u0010M\u001a\u00020\f2\u0006\u0010H\u001a\u00020\f2\u0006\u0010N\u001a\u00020\fH\u0002J\u0010\u0010O\u001a\u00020?2\u0006\u0010P\u001a\u00020\fH\u0002J\u0010\u0010Q\u001a\u00020?2\u0006\u0010H\u001a\u00020IH\u0014J0\u0010R\u001a\u00020?2\u0006\u0010H\u001a\u00020I2\u0006\u0010S\u001a\u00020\u00072\u0006\u0010T\u001a\u00020\u00072\u0006\u0010U\u001a\u00020\u00072\u0006\u0010J\u001a\u00020\u0007H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001908X\u0082\u0004¢\u0006\u0004\n\u0002\u00109R\u0010\u0010:\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010<\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006V"}, d2 = {"Lcom/candy/assistant/CandyOverlayService$OverlayView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "d", "", "time", "last", "", "frame", "", "alive", "", "createdMs", "orbActive", "startMs", "edge", "Landroid/graphics/Paint;", "edgeRect", "Landroid/graphics/RectF;", "edgeMatrix", "Landroid/graphics/Matrix;", "edgeShader", "Landroid/graphics/Shader;", "cometShader", "cometShader2", "cometMatrix", "edgeWidths", "", "edgeAlphas", "cornerShader", "cornerPaint", "particle", "ring", "fill", "dotPaint", "candyGlowText", "candyText", "candyTextHighlight", "logoPlate", "logoPlateStroke", "add", "mask", "prefs", "Landroid/content/SharedPreferences;", "oval", "themeIdx", "colors", "", "glowShader", "baseShader", "specShader", "fresnelShader", "blobShaders", "", "[Landroid/graphics/Shader;", "ringShader", "swirlA", "swirlB", "domeShader", "begin", "", "endOrb", "hide", "onSizeChanged", "w", "h", "ow", "oh", "drawEdgeGlow", "c", "Landroid/graphics/Canvas;", "vis", "themeColors", "i", "al", "a", "buildShaders", "idx", "onDraw", "drawOrb", "cx", "cy", "base", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    private static final class OverlayView extends View {
        private final Paint add;
        private boolean alive;
        private Shader baseShader;
        private final Shader[] blobShaders;
        private final Paint candyGlowText;
        private final Paint candyText;
        private final Paint candyTextHighlight;
        private int[] colors;
        private final Matrix cometMatrix;
        private Shader cometShader;
        private Shader cometShader2;
        private final Paint cornerPaint;
        private final Shader cornerShader;
        private final long createdMs;
        private final float d;
        private Shader domeShader;
        private final Paint dotPaint;
        private final Paint edge;
        private final float[] edgeAlphas;
        private final Matrix edgeMatrix;
        private final RectF edgeRect;
        private Shader edgeShader;
        private final float[] edgeWidths;
        private final Paint fill;
        private int frame;
        private Shader fresnelShader;
        private Shader glowShader;
        private long last;
        private final Paint logoPlate;
        private final Paint logoPlateStroke;
        private final Paint mask;
        private boolean orbActive;
        private final RectF oval;
        private final Paint particle;
        private final SharedPreferences prefs;
        private final Paint ring;
        private Shader ringShader;
        private Shader specShader;
        private long startMs;
        private Shader swirlA;
        private Shader swirlB;
        private int themeIdx;
        private float time;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OverlayView(Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.d = getResources().getDisplayMetrics().density;
            this.last = System.nanoTime();
            this.alive = true;
            this.createdMs = SystemClock.uptimeMillis();
            Paint $this$edge_u24lambda_u240 = new Paint(1);
            $this$edge_u24lambda_u240.setStyle(Paint.Style.STROKE);
            this.edge = $this$edge_u24lambda_u240;
            this.edgeRect = new RectF();
            this.edgeMatrix = new Matrix();
            this.cometMatrix = new Matrix();
            this.edgeWidths = new float[]{34.0f, 20.0f, 11.0f, 5.5f, 2.8f};
            this.edgeAlphas = new float[]{26.0f, 46.0f, 90.0f, 170.0f, 255.0f};
            this.cornerShader = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{Color.argb(210, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE), Color.argb(80, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE), 0}, new float[]{0.0f, 0.45f, 1.0f}, Shader.TileMode.CLAMP);
            Paint $this$cornerPaint_u24lambda_u241 = new Paint(1);
            $this$cornerPaint_u24lambda_u241.setStyle(Paint.Style.FILL);
            $this$cornerPaint_u24lambda_u241.setShader(this.cornerShader);
            this.cornerPaint = $this$cornerPaint_u24lambda_u241;
            Paint $this$particle_u24lambda_u242 = new Paint(1);
            $this$particle_u24lambda_u242.setStyle(Paint.Style.FILL);
            this.particle = $this$particle_u24lambda_u242;
            Paint $this$ring_u24lambda_u243 = new Paint(1);
            $this$ring_u24lambda_u243.setStyle(Paint.Style.STROKE);
            $this$ring_u24lambda_u243.setStrokeCap(Paint.Cap.ROUND);
            this.ring = $this$ring_u24lambda_u243;
            this.fill = new Paint(1);
            Paint $this$dotPaint_u24lambda_u244 = new Paint(1);
            $this$dotPaint_u24lambda_u244.setStyle(Paint.Style.FILL);
            this.dotPaint = $this$dotPaint_u24lambda_u244;
            Paint $this$candyGlowText_u24lambda_u245 = new Paint(1);
            $this$candyGlowText_u24lambda_u245.setStyle(Paint.Style.FILL);
            $this$candyGlowText_u24lambda_u245.setTextAlign(Paint.Align.CENTER);
            $this$candyGlowText_u24lambda_u245.setTypeface(Typeface.create("sans-serif", 1));
            $this$candyGlowText_u24lambda_u245.setLetterSpacing(0.1f);
            this.candyGlowText = $this$candyGlowText_u24lambda_u245;
            Paint $this$candyText_u24lambda_u246 = new Paint(1);
            $this$candyText_u24lambda_u246.setStyle(Paint.Style.FILL);
            $this$candyText_u24lambda_u246.setTextAlign(Paint.Align.CENTER);
            $this$candyText_u24lambda_u246.setTypeface(Typeface.create("sans-serif", 1));
            $this$candyText_u24lambda_u246.setLetterSpacing(0.12f);
            this.candyText = $this$candyText_u24lambda_u246;
            Paint $this$candyTextHighlight_u24lambda_u247 = new Paint(1);
            $this$candyTextHighlight_u24lambda_u247.setStyle(Paint.Style.STROKE);
            $this$candyTextHighlight_u24lambda_u247.setTextAlign(Paint.Align.CENTER);
            $this$candyTextHighlight_u24lambda_u247.setTypeface(Typeface.create("sans-serif", 1));
            $this$candyTextHighlight_u24lambda_u247.setLetterSpacing(0.12f);
            $this$candyTextHighlight_u24lambda_u247.setStrokeWidth(1.1f);
            this.candyTextHighlight = $this$candyTextHighlight_u24lambda_u247;
            Paint $this$logoPlate_u24lambda_u248 = new Paint(1);
            $this$logoPlate_u24lambda_u248.setStyle(Paint.Style.FILL);
            this.logoPlate = $this$logoPlate_u24lambda_u248;
            Paint $this$logoPlateStroke_u24lambda_u249 = new Paint(1);
            $this$logoPlateStroke_u24lambda_u249.setStyle(Paint.Style.STROKE);
            $this$logoPlateStroke_u24lambda_u249.setStrokeWidth(1.2f);
            this.logoPlateStroke = $this$logoPlateStroke_u24lambda_u249;
            Paint $this$add_u24lambda_u2410 = new Paint(1);
            $this$add_u24lambda_u2410.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.ADD));
            this.add = $this$add_u24lambda_u2410;
            Paint $this$mask_u24lambda_u2411 = new Paint(1);
            $this$mask_u24lambda_u2411.setColor(-1);
            $this$mask_u24lambda_u2411.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            this.mask = $this$mask_u24lambda_u2411;
            SharedPreferences sharedPreferences = context.getSharedPreferences("mira_settings", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            this.prefs = sharedPreferences;
            this.oval = new RectF();
            this.themeIdx = -1;
            this.colors = new int[3];
            this.blobShaders = new Shader[3];
        }

        public final void begin() {
            this.startMs = SystemClock.uptimeMillis();
            this.orbActive = true;
            invalidate();
        }

        public final void endOrb() {
            this.orbActive = false;
        }

        public final void hide() {
            this.alive = false;
            this.orbActive = false;
        }

        @Override // android.view.View
        protected void onSizeChanged(int w, int h, int ow, int oh) {
            super.onSizeChanged(w, h, ow, oh);
            this.edgeShader = new SweepGradient(w / 2.0f, h / 2.0f, new int[]{Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 40, 90), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 200, 40), Color.rgb(60, KotlinVersion.MAX_COMPONENT_VALUE, 120), Color.rgb(40, 220, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(80, 80, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(230, 60, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 40, 90)}, (float[]) null);
            this.cometShader = new SweepGradient(w / 2.0f, h / 2.0f, new int[]{0, 0, Color.argb(150, 120, 230, KotlinVersion.MAX_COMPONENT_VALUE), -1, 0}, new float[]{0.0f, 0.62f, 0.92f, 0.985f, 1.0f});
            this.cometShader2 = new SweepGradient(w / 2.0f, h / 2.0f, new int[]{0, 0, Color.argb(150, KotlinVersion.MAX_COMPONENT_VALUE, 90, 200), -1, 0}, new float[]{0.0f, 0.7f, 0.93f, 0.985f, 1.0f});
        }

        private final void drawEdgeGlow(Canvas c, float vis) {
            float px;
            Shader sh = this.edgeShader;
            if (sh == null) {
                return;
            }
            float cx = getWidth() / 2.0f;
            float cy = getHeight() / 2.0f;
            this.edgeMatrix.setRotate(this.time * 120.0f, cx, cy);
            sh.setLocalMatrix(this.edgeMatrix);
            this.edge.setShader(sh);
            this.edgeRect.set(0.0f, 0.0f, getWidth(), getHeight());
            float rad = this.d * 40.0f;
            float breath = (((float) Math.sin(this.time * 2.2f)) * 0.2f) + 0.8f;
            float wave = (((float) Math.sin(this.time * 1.7f)) * 0.16f) + 1.0f;
            int length = this.edgeWidths.length;
            for (int i = 0; i < length; i++) {
                this.edge.setStrokeWidth(this.d * this.edgeWidths[i] * wave);
                this.edge.setAlpha(RangesKt.coerceIn((int) (this.edgeAlphas[i] * vis * breath), 0, KotlinVersion.MAX_COMPONENT_VALUE));
                c.drawRoundRect(this.edgeRect, rad, rad, this.edge);
            }
            Shader c1 = this.cometShader;
            if (c1 != null) {
                this.cometMatrix.setRotate((-this.time) * 210.0f, cx, cy);
                c1.setLocalMatrix(this.cometMatrix);
                this.edge.setShader(c1);
                this.edge.setStrokeWidth(this.d * 9.0f);
                this.edge.setAlpha(RangesKt.coerceIn((int) (vis * 90.0f), 0, KotlinVersion.MAX_COMPONENT_VALUE));
                c.drawRoundRect(this.edgeRect, rad, rad, this.edge);
                this.edge.setStrokeWidth(this.d * 3.2f);
                this.edge.setAlpha(RangesKt.coerceIn((int) (255.0f * vis), 0, KotlinVersion.MAX_COMPONENT_VALUE));
                c.drawRoundRect(this.edgeRect, rad, rad, this.edge);
            }
            Shader c2 = this.cometShader2;
            if (c2 != null) {
                this.cometMatrix.setRotate((this.time * 150.0f) + 180.0f, cx, cy);
                c2.setLocalMatrix(this.cometMatrix);
                this.edge.setShader(c2);
                this.edge.setStrokeWidth(this.d * 7.0f);
                this.edge.setAlpha(RangesKt.coerceIn((int) (80.0f * vis), 0, KotlinVersion.MAX_COMPONENT_VALUE));
                c.drawRoundRect(this.edgeRect, rad, rad, this.edge);
                this.edge.setStrokeWidth(this.d * 2.6f);
                this.edge.setAlpha(RangesKt.coerceIn((int) (230.0f * vis), 0, KotlinVersion.MAX_COMPONENT_VALUE));
                c.drawRoundRect(this.edgeRect, rad, rad, this.edge);
            }
            this.edge.setShader(null);
            int k = 0;
            while (k < 4) {
                switch (k) {
                    case 0:
                    case 3:
                        px = 0.0f;
                        break;
                    default:
                        px = getWidth();
                        break;
                }
                float py = k < 2 ? 0.0f : getHeight();
                float phase = (this.time * 3.0f) + (k * 1.57f);
                float r = this.d * ((((float) Math.sin(phase)) * 16.0f) + 44.0f);
                float hue = ((this.time * 70.0f) + (k * 90.0f)) % 360.0f;
                this.cornerPaint.setColorFilter(new PorterDuffColorFilter(Color.HSVToColor(new float[]{hue, 0.75f, 1.0f}), PorterDuff.Mode.SRC_IN));
                this.cornerPaint.setAlpha(RangesKt.coerceIn((int) (vis * 150.0f * ((((float) Math.sin(phase + 1.0f)) * 0.35f) + 0.65f)), 0, KotlinVersion.MAX_COMPONENT_VALUE));
                c.save();
                c.translate(px, py);
                c.scale(r, r);
                c.drawCircle(0.0f, 0.0f, 1.0f, this.cornerPaint);
                c.restore();
                k++;
                c2 = c2;
                sh = sh;
                cx = cx;
                rad = rad;
            }
        }

        private final int[] themeColors(int i) {
            CandyTheme t = CandyThemes.INSTANCE.getAll().get(RangesKt.coerceIn(i, 0, CollectionsKt.getLastIndex(CandyThemes.INSTANCE.getAll())));
            return new int[]{t.getAccent(), t.getAccent2(), t.getAccent3()};
        }

        private final int al(int c, int a) {
            return Color.argb(RangesKt.coerceIn(a, 0, KotlinVersion.MAX_COMPONENT_VALUE), Color.red(c), Color.green(c), Color.blue(c));
        }

        private final void buildShaders(int idx) {
            this.themeIdx = idx;
            this.colors = themeColors(idx);
            int c0 = this.colors[0];
            int c1 = this.colors[1];
            int c2 = this.colors[2];
            this.glowShader = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{al(c1, 120), al(c0, 60), al(c2, 18), 0}, new float[]{0.0f, 0.45f, 0.75f, 1.0f}, Shader.TileMode.CLAMP);
            this.baseShader = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{Color.rgb(24, 20, 64), Color.rgb(10, 10, 36), Color.rgb(6, 6, 22)}, new float[]{0.0f, 0.6f, 1.0f}, Shader.TileMode.CLAMP);
            for (int i = 0; i < 3; i++) {
                int c = this.colors[i];
                this.blobShaders[i] = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{al(c, 235), al(c, 120), 0}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
            }
            this.specShader = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{Color.argb(230, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE), Color.argb(60, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE), 0}, new float[]{0.0f, 0.4f, 1.0f}, Shader.TileMode.CLAMP);
            this.fresnelShader = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{0, 0, Color.argb(70, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE), Color.argb(150, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE)}, new float[]{0.0f, 0.7f, 0.92f, 1.0f}, Shader.TileMode.CLAMP);
            this.ringShader = new SweepGradient(0.0f, 0.0f, new int[]{0, al(c0, 230), -1, al(c2, 230), 0}, new float[]{0.0f, 0.25f, 0.5f, 0.75f, 1.0f});
            RadialGradient centerFade = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{0, Color.argb(KotlinVersion.MAX_COMPONENT_VALUE, 0, 0, 0), Color.argb(KotlinVersion.MAX_COMPONENT_VALUE, 0, 0, 0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
            SweepGradient sa = new SweepGradient(0.0f, 0.0f, new int[]{al(c0, 210), 0, al(c1, 210), 0, al(c0, 210)}, new float[]{0.0f, 0.3f, 0.55f, 0.82f, 1.0f});
            SweepGradient sb = new SweepGradient(0.0f, 0.0f, new int[]{al(c2, 190), 0, Color.argb(120, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE), 0, al(c2, 190)}, new float[]{0.0f, 0.28f, 0.52f, 0.78f, 1.0f});
            this.swirlA = new ComposeShader(sa, centerFade, PorterDuff.Mode.DST_IN);
            this.swirlB = new ComposeShader(sb, centerFade, PorterDuff.Mode.DST_IN);
            this.domeShader = new LinearGradient(0.0f, -1.0f, 0.0f, 0.1f, new int[]{Color.argb(120, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE), Color.argb(26, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE), 0}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP);
        }

        @Override // android.view.View
        protected void onDraw(Canvas c) {
            int idx;
            Intrinsics.checkNotNullParameter(c, "c");
            long now = System.nanoTime();
            float dt = RangesKt.coerceIn((now - this.last) / 1.0E9f, 0.0f, 0.05f);
            this.last = now;
            this.time += dt;
            this.frame++;
            if ((this.themeIdx < 0 || this.frame % 90 == 0) && (idx = RangesKt.coerceIn(this.prefs.getInt("theme_index", 0), 0, CollectionsKt.getLastIndex(CandyThemes.INSTANCE.getAll()))) != this.themeIdx) {
                buildShaders(idx);
            }
            if (this.alive) {
                long nowMs = SystemClock.uptimeMillis();
                drawEdgeGlow(c, Math.min(1.0f, (nowMs - this.createdMs) / 400.0f));
                if (this.orbActive) {
                    long elapsed = nowMs - this.startMs;
                    if (elapsed < 3000) {
                        float vis = RangesKt.coerceIn(Math.min(1.0f, Math.min(elapsed / 150.0f, (3000 - elapsed) / 180.0f)), 0.0f, 1.0f);
                        drawOrb(c, getWidth() * 0.5f, getHeight() * 0.5f, Math.min(getWidth(), getHeight()) * 0.16f, vis);
                    } else {
                        this.orbActive = false;
                    }
                }
                postInvalidateOnAnimation();
            }
        }

        private final void drawOrb(Canvas c, float cx, float cy, float base, float vis) {
            Canvas canvas = c;
            float pulse = (float) Math.sin(this.time * 2.2f);
            float r = base * ((0.022f * pulse) + 1.0f);
            float r1 = r * 1.32f;
            float r2 = r * 1.58f;
            float r3 = r * 1.85f;
            float outer = r * 2.75f;
            int save = c.saveLayerAlpha(cx - outer, cy - outer, cx + outer, cy + outer, RangesKt.coerceIn((int) (vis * 255.0f), 0, KotlinVersion.MAX_COMPONENT_VALUE));
            c.translate(cx, cy);
            int cPurple = this.colors[1];
            int cBlue = this.colors[0];
            int cCyan = Color.rgb(34, 229, KotlinVersion.MAX_COMPONENT_VALUE);
            int cPink = this.colors[2];
            this.fill.setShader(this.glowShader);
            canvas.drawCircle(0.0f, 0.0f, 2.7f * r, this.fill);
            float rp = (this.time % 2.4f) / 2.4f;
            this.ring.setShader(null);
            this.ring.setStrokeWidth(this.d * 1.5f);
            Paint paint = this.ring;
            int iCoerceIn = RangesKt.coerceIn((int) ((1.0f - rp) * 100.0f * vis), 0, KotlinVersion.MAX_COMPONENT_VALUE);
            int iRed = Color.red(cBlue);
            int iGreen = Color.green(cBlue);
            int save2 = Color.blue(cBlue);
            paint.setColor(Color.argb(iCoerceIn, iRed, iGreen, save2));
            canvas.drawCircle(0.0f, 0.0f, ((rp * 1.0f) + 1.05f) * r, this.ring);
            this.ring.setStrokeWidth(this.d);
            this.ring.setColor(Color.argb((int) (26.0f * vis), KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE));
            canvas.drawCircle(0.0f, 0.0f, r3, this.ring);
            int[] dotColors = {cCyan, cPink, cPurple};
            int k = 0;
            while (k < 3) {
                double ang = Math.toRadians((this.time * 38.0f) + (k * 120.0f));
                int cCyan2 = cCyan;
                int cPurple2 = cPurple;
                float dx = ((float) Math.cos(ang)) * r3;
                float dy = ((float) Math.sin(ang)) * r3;
                this.dotPaint.setColor(Color.argb((int) (80.0f * vis), Color.red(dotColors[k]), Color.green(dotColors[k]), Color.blue(dotColors[k])));
                canvas.drawCircle(dx, dy, this.d * 8.0f, this.dotPaint);
                this.dotPaint.setColor(Color.argb((int) (vis * 255.0f), Color.red(dotColors[k]), Color.green(dotColors[k]), Color.blue(dotColors[k])));
                canvas.drawCircle(dx, dy, this.d * 3.0f, this.dotPaint);
                k++;
                cPink = cPink;
                cPurple = cPurple2;
                cCyan = cCyan2;
                pulse = pulse;
            }
            int cPink2 = cPink;
            int cPurple3 = cPurple;
            c.save();
            canvas.rotate((-this.time) * 95.0f);
            this.ring.setShader(this.ringShader);
            this.ring.setStrokeWidth(this.d * 8.0f);
            this.ring.setAlpha((int) (52.0f * vis));
            this.oval.set(-r2, -r2, r2, r2);
            c.drawArc(this.oval, 0.0f, 75.0f, false, this.ring);
            c.drawArc(this.oval, 180.0f, 75.0f, false, this.ring);
            this.ring.setStrokeWidth(this.d * 2.2f);
            this.ring.setAlpha((int) (vis * 255.0f));
            c.drawArc(this.oval, 0.0f, 75.0f, false, this.ring);
            c.drawArc(this.oval, 180.0f, 75.0f, false, this.ring);
            c.restore();
            c.save();
            canvas.rotate(this.time * 140.0f);
            this.ring.setShader(this.ringShader);
            this.ring.setStrokeWidth(this.d * 11.0f);
            this.ring.setAlpha((int) (vis * 72.0f));
            this.oval.set(-r1, -r1, r1, r1);
            c.drawArc(this.oval, 0.0f, 359.0f, false, this.ring);
            this.ring.setStrokeWidth(this.d * 2.6f);
            this.ring.setAlpha((int) (vis * 255.0f));
            c.drawArc(this.oval, 0.0f, 359.0f, false, this.ring);
            this.dotPaint.setShader(null);
            this.dotPaint.setColor(Color.argb((int) (90.0f * vis), Color.red(cPink2), Color.green(cPink2), Color.blue(cPink2)));
            canvas.drawCircle(r1, 0.0f, this.d * 8.0f, this.dotPaint);
            this.dotPaint.setColor(Color.argb((int) (vis * 255.0f), KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE));
            canvas.drawCircle(r1, 0.0f, this.d * 3.0f, this.dotPaint);
            c.restore();
            this.fill.setShader(this.baseShader);
            canvas.drawCircle(0.0f, 0.0f, r, this.fill);
            for (int k2 = 0; k2 < 3; k2++) {
                float ang2 = (this.time * ((k2 * 0.35f) + 0.9f)) + (k2 * 2.1f);
                float bx = r * 0.3f * ((float) Math.cos(ang2));
                float by = 0.3f * r * ((float) Math.sin(ang2 * 1.2f));
                c.save();
                canvas.translate(bx, by);
                canvas.scale(0.56f * r, 0.56f * r);
                this.fill.setShader(this.blobShaders[k2]);
                this.fill.setAlpha(RangesKt.coerceIn((int) (200.0f * vis), 0, KotlinVersion.MAX_COMPONENT_VALUE));
                canvas.drawCircle(0.0f, 0.0f, 1.0f, this.fill);
                c.restore();
            }
            this.fill.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
            c.save();
            canvas.rotate(this.time * 40.0f);
            canvas.scale(r * 0.92f, r * 0.92f);
            this.fill.setShader(this.swirlA);
            this.fill.setAlpha(RangesKt.coerceIn((int) (120.0f * vis), 0, KotlinVersion.MAX_COMPONENT_VALUE));
            canvas.drawCircle(0.0f, 0.0f, 1.0f, this.fill);
            c.restore();
            c.save();
            canvas.rotate((-this.time) * 62.0f);
            canvas.scale(r * 0.92f, 0.92f * r);
            this.fill.setShader(this.swirlB);
            this.fill.setAlpha(RangesKt.coerceIn((int) (110.0f * vis), 0, KotlinVersion.MAX_COMPONENT_VALUE));
            canvas.drawCircle(0.0f, 0.0f, 1.0f, this.fill);
            c.restore();
            this.fill.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
            c.save();
            canvas.scale(r, r);
            this.fill.setShader(this.fresnelShader);
            canvas.drawCircle(0.0f, 0.0f, 1.0f, this.fill);
            c.restore();
            c.save();
            canvas.translate(((-r) * 0.34f) + (r * 0.05f * ((float) Math.sin(this.time * 1.4f))), (-r) * 0.4f);
            canvas.scale(0.3f * r, 0.17f * r);
            this.fill.setShader(this.specShader);
            canvas.drawCircle(0.0f, 0.0f, 1.0f, this.fill);
            c.restore();
            this.fill.setShader(this.domeShader);
            canvas.drawCircle(0.0f, 0.0f, 0.94f * r, this.fill);
            c.save();
            canvas.rotate(this.time * 35.0f);
            this.ring.setShader(this.ringShader);
            this.ring.setStrokeWidth(this.d * 7.0f);
            this.ring.setAlpha((int) (64.0f * vis));
            canvas.drawCircle(0.0f, 0.0f, r, this.ring);
            this.ring.setStrokeWidth(this.d * 2.2f);
            this.ring.setAlpha((int) (vis * 255.0f));
            canvas.drawCircle(0.0f, 0.0f, r, this.ring);
            c.restore();
            this.ring.setShader(null);
            this.ring.setStrokeWidth(this.d * 2.0f);
            this.ring.setColor(Color.argb((int) (72.0f * vis), KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE));
            this.oval.set((-r) * 0.86f, (-r) * 0.86f, r * 0.86f, r * 0.86f);
            c.drawArc(this.oval, 200.0f, 130.0f, false, this.ring);
            float textSize = r * 0.42f;
            this.candyText.setTextSize(textSize);
            this.candyGlowText.setTextSize(1.02f * textSize);
            Paint.FontMetrics fm = this.candyText.getFontMetrics();
            float baseline = (-(fm.ascent + fm.descent)) / 2.0f;
            float tw = this.candyText.measureText("CANDY");
            RectF plate = new RectF((-tw) * 0.66f, (fm.ascent + baseline) - (0.06f * r), tw * 0.66f, fm.descent + baseline + (0.06f * r));
            this.logoPlate.setColor(Color.argb((int) (115.0f * vis), 5, 8, 30));
            canvas.drawRoundRect(plate, r * 0.12f, r * 0.12f, this.logoPlate);
            this.logoPlateStroke.setColor(Color.argb((int) (145.0f * vis), 75, 225, KotlinVersion.MAX_COMPONENT_VALUE));
            this.logoPlateStroke.setStrokeWidth(this.d);
            canvas.drawRoundRect(plate, r * 0.12f, 0.12f * r, this.logoPlateStroke);
            this.candyGlowText.setShadowLayer(this.d * 9.0f, 0.0f, 0.0f, Color.argb((int) (245.0f * vis), 55, 215, KotlinVersion.MAX_COMPONENT_VALUE));
            this.candyGlowText.setColor(Color.argb((int) (250.0f * vis), 95, 235, KotlinVersion.MAX_COMPONENT_VALUE));
            canvas.drawText("CANDY", 0.0f, baseline, this.candyGlowText);
            this.candyGlowText.clearShadowLayer();
            this.candyText.setColor(Color.argb((int) (vis * 255.0f), KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE));
            canvas.drawText("CANDY", 0.0f, baseline, this.candyText);
            this.candyTextHighlight.setTextSize(textSize);
            this.candyTextHighlight.setColor(Color.argb((int) (175.0f * vis), 135, 245, KotlinVersion.MAX_COMPONENT_VALUE));
            canvas.drawText("CANDY", 0.0f, baseline, this.candyTextHighlight);
            this.ring.setShader(null);
            this.ring.setStrokeWidth(this.d * 1.8f);
            this.ring.setColor(Color.argb((int) (155.0f * vis), Color.red(cPurple3), Color.green(cPurple3), Color.blue(cPurple3)));
            c.save();
            canvas.rotate((this.time * 10.0f) + 22.0f);
            this.oval.set((-r) * 1.2f, (-r) * 0.84f, r * 1.2f, 0.84f * r);
            float tw2 = tw;
            Paint.FontMetrics fm2 = fm;
            c.drawArc(this.oval, 198.0f, 145.0f, false, this.ring);
            c.restore();
            this.ring.setStrokeWidth(this.d * 1.55f);
            this.ring.setColor(Color.argb((int) (135.0f * vis), Color.red(cBlue), Color.green(cBlue), Color.blue(cBlue)));
            c.save();
            canvas.rotate((-34.0f) - (this.time * 8.0f));
            this.oval.set((-r) * 0.86f, (-r) * 1.2f, r * 0.86f, r * 1.2f);
            c.drawArc(this.oval, 12.0f, 132.0f, false, this.ring);
            c.restore();
            this.ring.setStrokeWidth(this.d);
            this.ring.setColor(Color.argb((int) (105.0f * vis), Color.red(cPink2), Color.green(cPink2), Color.blue(cPink2)));
            c.save();
            canvas.rotate((this.time * 5.0f) + 68.0f);
            this.oval.set((-r) * 1.34f, (-r) * 0.54f, 1.34f * r, 0.54f * r);
            c.drawArc(this.oval, 300.0f, 96.0f, false, this.ring);
            c.restore();
            int k3 = 0;
            while (k3 < 14) {
                float seed = k3 * 2.399f;
                float orbit = (((((k3 * 37) % 10) * 0.75f) / 10.0f) + 1.12f) * r;
                float ang3 = (this.time * (((k3 % 5) * 0.05f) + 0.25f) * (k3 % 2 == 0 ? 1.0f : -1.0f)) + seed;
                float tw3 = (((float) Math.sin((this.time * 2.5f) + k3)) * 0.5f) + 0.5f;
                int pc = this.colors[k3 % 3];
                this.particle.setColor(Color.argb(RangesKt.coerceIn((int) (150.0f * tw3 * vis), 0, KotlinVersion.MAX_COMPONENT_VALUE), Color.red(pc), Color.green(pc), Color.blue(pc)));
                c.drawCircle(((float) Math.cos(ang3)) * orbit, ((float) Math.sin(ang3)) * orbit, this.d * ((tw3 * 1.2f) + 1.2f), this.particle);
                k3++;
                canvas = c;
                tw2 = tw2;
                fm2 = fm2;
            }
            canvas.restoreToCount(save);
            this.fill.setShader(null);
            this.ring.setShader(null);
        }
    }
}

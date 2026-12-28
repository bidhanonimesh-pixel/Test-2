package com.candy.assistant;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.accessibility.AccessibilityManager;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AccessibilityHealth.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0018J\u001a\u0010$\u001a\u00020\u00102\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eJ\u001a\u0010&\u001a\u00020\u00102\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eJ\u0010\u0010'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u000fH\u0002J\u000e\u0010,\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u0018J\u000e\u0010-\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u0018J\u0010\u0010.\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u0018H\u0002J\"\u0010/\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u00182\b\b\u0002\u00100\u001a\u00020\u001a2\b\b\u0002\u00101\u001a\u00020\u001aJ\u000e\u00102\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0018J\u000e\u00103\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0018J\u0018\u00100\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u00182\u0006\u00101\u001a\u00020\u001aH\u0002J\u000e\u00107\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0018J\b\u00108\u001a\u00020\u0010H\u0002J\u000e\u00109\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u0018J\u0010\u0010:\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0018H\u0002J\u0006\u0010;\u001a\u00020\u001aJ\u0010\u0010<\u001a\u00020\t2\u0006\u0010=\u001a\u00020\tH\u0002J\u000e\u0010>\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u0018J\u0010\u0010?\u001a\u00020\u001a2\b\b\u0002\u0010(\u001a\u00020\u000fJ\u0016\u0010@\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u000fJ\u000e\u0010A\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u0018J\u000e\u0010B\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u0018J\u000e\u0010C\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010)\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u000e\u00104\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/candy/assistant/AccessibilityHealth;", "", "<init>", "()V", "RETRY_DELAYS_MS", "", "AUTO_RETRY_COOLDOWN_MS", "", "WRITE_SECURE", "", "main", "Landroid/os/Handler;", "listeners", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lkotlin/Function1;", "Lcom/candy/assistant/AccessibilityState;", "", "worker", "Ljava/util/concurrent/ExecutorService;", "value", "state", "getState", "()Lcom/candy/assistant/AccessibilityState;", "appCtx", "Landroid/content/Context;", "recovering", "", "failed", "lastFailedAt", "attempt", "", "screenReceiver", "Landroid/content/BroadcastReceiver;", "lastSettingsOpenAt", "init", "ctx", "addListener", "l", "removeListener", "setState", "s", "serviceClassName", "getServiceClassName", "()Ljava/lang/String;", "isEnabledInSettings", "isBoundPerManager", "compute", "refresh", "startRecovery", "force", "onServiceConnected", "onServiceDisconnected", "settleRunnable", "Ljava/lang/Runnable;", "stepRunnable", "retryNow", "step", "canAuthorizedRebind", "runAuthorizedRebind", "isMiui", "readSystemProperty", "key", "subText", "needsUserAction", "dialogMessage", "openAccessibilitySettings", "openSettingsIfOff", "openAutostartSettings", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class AccessibilityHealth {
    private static final long AUTO_RETRY_COOLDOWN_MS = 120000;
    private static final String WRITE_SECURE = "android.permission.WRITE_SECURE_SETTINGS";
    private static volatile Context appCtx;
    private static int attempt;
    private static volatile boolean failed;
    private static volatile long lastFailedAt;
    private static long lastSettingsOpenAt;
    private static volatile boolean recovering;
    private static BroadcastReceiver screenReceiver;
    private static ExecutorService worker;
    public static final AccessibilityHealth INSTANCE = new AccessibilityHealth();
    private static final long[] RETRY_DELAYS_MS = {AssistantStateMachine.QUIET_SLEEP_MS, AssistantStateMachine.STOP_TIMEOUT_MS, 10000, 25000};
    private static final Handler main = new Handler(Looper.getMainLooper());
    private static final CopyOnWriteArraySet<Function1<AccessibilityState, Unit>> listeners = new CopyOnWriteArraySet<>();
    private static volatile AccessibilityState state = AccessibilityState.ACCESSIBILITY_DISABLED;
    private static final Runnable settleRunnable = new Runnable() { // from class: com.candy.assistant.AccessibilityHealth$$ExternalSyntheticLambda0
        @Override // java.lang.Runnable
        public final void run() {
            AccessibilityHealth.settleRunnable$lambda$5();
        }
    };
    private static final Runnable stepRunnable = new Runnable() { // from class: com.candy.assistant.AccessibilityHealth$$ExternalSyntheticLambda1
        @Override // java.lang.Runnable
        public final void run() {
            AccessibilityHealth.stepRunnable$lambda$6();
        }
    };

    /* JADX INFO: compiled from: AccessibilityHealth.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AccessibilityState.values().length];
            try {
                iArr[AccessibilityState.ACCESSIBILITY_CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[AccessibilityState.ACCESSIBILITY_RECOVERING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[AccessibilityState.ACCESSIBILITY_ENABLED_BUT_DISCONNECTED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[AccessibilityState.ACCESSIBILITY_RECOVERY_FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[AccessibilityState.ACCESSIBILITY_DISABLED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private AccessibilityHealth() {
    }

    public final AccessibilityState getState() {
        return state;
    }

    public final synchronized void init(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Context appTmp = ctx.getApplicationContext();
        final Context app = appTmp != null ? appTmp : ctx;
        appCtx = app;
        if (screenReceiver == null) {
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.candy.assistant.AccessibilityHealth$init$r$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context c, Intent i) {
                    AccessibilityHealth.INSTANCE.refresh(app, true, false);
                }
            };
            try {
                IntentFilter f = new IntentFilter();
                f.addAction("android.intent.action.SCREEN_ON");
                f.addAction("android.intent.action.USER_PRESENT");
                app.registerReceiver(broadcastReceiver, f);
                screenReceiver = broadcastReceiver;
            } catch (Throwable th) {
            }
        }
        refresh(app, true, false);
    }

    public final void addListener(Function1<? super AccessibilityState, Unit> l) {
        Intrinsics.checkNotNullParameter(l, "l");
        listeners.add((Function1<AccessibilityState, Unit>) l);
    }

    public final void removeListener(Function1<? super AccessibilityState, Unit> l) {
        Intrinsics.checkNotNullParameter(l, "l");
        listeners.remove(l);
    }

    private final void setState(final AccessibilityState s) {
        if (state == s) {
            return;
        }
        state = s;
        main.post(new Runnable() { // from class: com.candy.assistant.AccessibilityHealth$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                AccessibilityHealth.setState$lambda$1(s);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setState$lambda$1(AccessibilityState $s) {
        Iterator<Function1<AccessibilityState, Unit>> it = listeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().invoke($s);
        }
    }

    private final String getServiceClassName() {
        String name = CandyAccessibilityService.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    public final boolean isEnabledInSettings(Context ctx) {
        String raw;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Context app = ctx.getApplicationContext();
        if (app == null) {
            app = ctx;
        }
        ComponentName me = new ComponentName(app.getPackageName(), getServiceClassName());
        try {
            raw = Settings.Secure.getString(app.getContentResolver(), "enabled_accessibility_services");
        } catch (Throwable th) {
            raw = null;
        }
        if (raw == null) {
            raw = "";
        }
        boolean z = false;
        Iterable $this$any$iv = KtCompat.split$default((CharSequence) raw, new char[]{':'}, false, 0, 6, (Object) null);
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                String e = (String) element$iv;
                ComponentName c = ComponentName.unflattenFromString(StringsKt.trim((CharSequence) e).toString());
                if (c != null && Intrinsics.areEqual(c, me)) {
                    z = true;
                    break;
                }
            }
        }
        if (z) {
            return true;
        }
        return isBoundPerManager(app);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0076  */
    public final boolean isBoundPerManager(Context ctx) {
        Iterable enabledAccessibilityServiceList;
        boolean z;
        boolean z2;
        ServiceInfo si;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            Object systemService = ctx.getApplicationContext().getSystemService("accessibility");
            AccessibilityManager am = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
            if (am == null || (enabledAccessibilityServiceList = am.getEnabledAccessibilityServiceList(-1)) == null) {
                return false;
            }
            Iterable $this$any$iv = enabledAccessibilityServiceList;
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                z = false;
            } else {
                for (Object element$iv : $this$any$iv) {
                    AccessibilityServiceInfo it = (AccessibilityServiceInfo) element$iv;
                    ResolveInfo resolveInfo = it.getResolveInfo();
                    if (resolveInfo == null || (si = resolveInfo.serviceInfo) == null) {
                        z2 = false;
                    } else if (Intrinsics.areEqual(si.packageName, ctx.getPackageName()) && Intrinsics.areEqual(si.name, INSTANCE.getServiceClassName())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z = true;
                    }
                }
                z = false;
            }
            return z;
        } catch (Throwable th) {
            return false;
        }
    }

    private final AccessibilityState compute(Context ctx) {
        if (CandyAccessibilityService.INSTANCE.getInstance() != null) {
            return AccessibilityState.ACCESSIBILITY_CONNECTED;
        }
        if (!isEnabledInSettings(ctx)) {
            return AccessibilityState.ACCESSIBILITY_DISABLED;
        }
        if (recovering) {
            return AccessibilityState.ACCESSIBILITY_RECOVERING;
        }
        return failed ? AccessibilityState.ACCESSIBILITY_RECOVERY_FAILED : AccessibilityState.ACCESSIBILITY_ENABLED_BUT_DISCONNECTED;
    }

    public static /* synthetic */ AccessibilityState refresh$default(AccessibilityHealth accessibilityHealth, Context context, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        return accessibilityHealth.refresh(context, z, z2);
    }

    public final AccessibilityState refresh(Context ctx, boolean startRecovery, boolean force) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Context app = ctx.getApplicationContext();
        if (app == null) {
            app = ctx;
        }
        if (appCtx == null) {
            appCtx = app;
        }
        AccessibilityState s = compute(app);
        if ((s == AccessibilityState.ACCESSIBILITY_CONNECTED || s == AccessibilityState.ACCESSIBILITY_DISABLED) && (recovering || failed)) {
            recovering = false;
            failed = false;
            attempt = 0;
            main.removeCallbacks(stepRunnable);
        }
        setState(s);
        if (!startRecovery) {
            return s;
        }
        if (s == AccessibilityState.ACCESSIBILITY_ENABLED_BUT_DISCONNECTED || s == AccessibilityState.ACCESSIBILITY_RECOVERY_FAILED) {
            startRecovery(app, force);
            return state;
        }
        return s;
    }

    public final void onServiceConnected(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Context app = ctx.getApplicationContext();
        if (app == null) {
            app = ctx;
        }
        if (appCtx == null) {
            appCtx = app;
        }
        main.removeCallbacks(stepRunnable);
        main.removeCallbacks(settleRunnable);
        recovering = false;
        failed = false;
        attempt = 0;
        setState(AccessibilityState.ACCESSIBILITY_CONNECTED);
    }

    public final void onServiceDisconnected(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Context app = ctx.getApplicationContext();
        if (app == null) {
            app = ctx;
        }
        if (appCtx == null) {
            appCtx = app;
        }
        if (CandyAccessibilityService.INSTANCE.getInstance() != null) {
            return;
        }
        setState(compute(app));
        main.removeCallbacks(settleRunnable);
        main.postDelayed(settleRunnable, 800L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void settleRunnable$lambda$5() {
        Context c = appCtx;
        if (c == null) {
            return;
        }
        INSTANCE.refresh(c, true, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stepRunnable$lambda$6() {
        INSTANCE.step();
    }

    private final void startRecovery(Context ctx, boolean force) {
        if (recovering) {
            return;
        }
        long now = System.currentTimeMillis();
        if (force || !failed || now - lastFailedAt >= AUTO_RETRY_COOLDOWN_MS) {
            if (compute(ctx) == AccessibilityState.ACCESSIBILITY_ENABLED_BUT_DISCONNECTED || failed) {
                recovering = true;
                failed = false;
                attempt = 0;
                setState(AccessibilityState.ACCESSIBILITY_RECOVERING);
                main.removeCallbacks(stepRunnable);
                main.postDelayed(stepRunnable, RETRY_DELAYS_MS[0]);
            }
        }
    }

    public final void retryNow(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        refresh(ctx, true, true);
    }

    private final void step() {
        Context c = appCtx;
        if (c == null) {
            recovering = false;
            return;
        }
        if (CandyAccessibilityService.INSTANCE.getInstance() != null) {
            onServiceConnected(c);
            return;
        }
        if (!isEnabledInSettings(c)) {
            recovering = false;
            failed = false;
            attempt = 0;
            setState(AccessibilityState.ACCESSIBILITY_DISABLED);
            return;
        }
        attempt++;
        if (attempt == 2 && canAuthorizedRebind(c)) {
            runAuthorizedRebind(c);
        }
        if (attempt >= RETRY_DELAYS_MS.length) {
            recovering = false;
            failed = true;
            lastFailedAt = System.currentTimeMillis();
            attempt = 0;
            setState(AccessibilityState.ACCESSIBILITY_RECOVERY_FAILED);
            return;
        }
        main.postDelayed(stepRunnable, RETRY_DELAYS_MS[attempt]);
    }

    public final boolean canAuthorizedRebind(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            return ctx.getApplicationContext().checkSelfPermission(WRITE_SECURE) == 0;
        } catch (Throwable th) {
            return false;
        }
    }

    private final synchronized void runAuthorizedRebind(final Context ctx) {
        ExecutorService it = worker;
        if (it == null) {
            it = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.candy.assistant.AccessibilityHealth$$ExternalSyntheticLambda3
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    return AccessibilityHealth.runAuthorizedRebind$lambda$9(runnable);
                }
            });
            worker = it;
        }
        it.execute(new Runnable() { // from class: com.candy.assistant.AccessibilityHealth$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                AccessibilityHealth.runAuthorizedRebind$lambda$12(ctx);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread runAuthorizedRebind$lambda$9(Runnable r) {
        Thread $this$runAuthorizedRebind_u24lambda_u249_u24lambda_u248 = new Thread(r, "candy-a11y-recover");
        $this$runAuthorizedRebind_u24lambda_u249_u24lambda_u248.setDaemon(true);
        return $this$runAuthorizedRebind_u24lambda_u249_u24lambda_u248;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runAuthorizedRebind$lambda$12(final Context $ctx) {
        try {
            CandyAccessibilityService.INSTANCE.selfHeal($ctx);
        } catch (Throwable th) {
        }
        main.post(new Runnable() { // from class: com.candy.assistant.AccessibilityHealth$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                AccessibilityHealth.runAuthorizedRebind$lambda$12$lambda$11($ctx);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runAuthorizedRebind$lambda$12$lambda$11(Context $ctx) {
        if (CandyAccessibilityService.INSTANCE.getInstance() != null) {
            INSTANCE.onServiceConnected($ctx);
        }
    }

    public final boolean isMiui() {
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        String maker = MANUFACTURER.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(maker, "toLowerCase(...)");
        if (KtCompat.contains$default((CharSequence) maker, (CharSequence) "xiaomi", false, 2, (Object) null) || KtCompat.contains$default((CharSequence) maker, (CharSequence) "redmi", false, 2, (Object) null) || KtCompat.contains$default((CharSequence) maker, (CharSequence) "poco", false, 2, (Object) null)) {
            return true;
        }
        return !StringsKt.isBlank(readSystemProperty("ro.miui.ui.version.name"));
    }

    private final String readSystemProperty(String key) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            Intrinsics.checkNotNullExpressionValue(cls, "forName(...)");
            Method method = cls.getMethod("get", String.class);
            Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
            Object value = method.invoke(null, key);
            if (!(value instanceof String)) {
                return "";
            }
            String result = (String) value;
            return result;
        } catch (Throwable th) {
            return "";
        }
    }

    public final String subText(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Context applicationContext = ctx.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = ctx;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[compute(applicationContext).ordinal()]) {
            case 1:
                return "Connected ✓";
            case 2:
                return "Settings me ON · reconnect ho raha hai…";
            case 3:
                return "Settings me ON · par connect nahi hua";
            case 4:
                return "Settings me ON · reconnect ke liye tumhari help chahiye";
            case 5:
                return "Settings me OFF · Accessibility service";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static /* synthetic */ boolean needsUserAction$default(AccessibilityHealth accessibilityHealth, AccessibilityState accessibilityState, int i, Object obj) {
        if ((i & 1) != 0) {
            accessibilityState = state;
        }
        return accessibilityHealth.needsUserAction(accessibilityState);
    }

    public final boolean needsUserAction(AccessibilityState s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s == AccessibilityState.ACCESSIBILITY_RECOVERY_FAILED || s == AccessibilityState.ACCESSIBILITY_ENABLED_BUT_DISCONNECTED || s == AccessibilityState.ACCESSIBILITY_DISABLED;
    }

    public final String dialogMessage(Context ctx, AccessibilityState s) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(s, "s");
        String miui = isMiui() ? "\n\nXiaomi/MIUI ke liye (ek baar karo):\n• Settings > Apps > Candy > Autostart ON\n• Battery saver > Candy > 'No restrictions'\n• Recent apps me Candy ko lock karo (card pe neeche kheencho > lock)" : "\n\nPhone baar baar band kare to: Candy ko Battery 'No restrictions' do aur Recent apps me lock karo.";
        String grant = canAuthorizedRebind(ctx) ? "\n\nAdb permission mili hui hai: Candy apna switch khud dobara bind kar sakti hai." : "";
        switch (WhenMappings.$EnumSwitchMapping$0[s.ordinal()]) {
            case 1:
                return "Candy Phone Control ON aur connected hai ✓\n\nBand karna ho to Accessibility settings me OFF kar sakte ho.";
            case 2:
                return "Settings me Candy Phone Control ON hai, par Android ne use abhi connect nahi kiya. Candy kuch seconds me khud dobara check kar rahi hai…\n\nAgar kuch der me connect na ho to ye screen dobara kholo, tab fix ka button milega." + grant;
            case 3:
            case 4:
                return "Settings me Candy Phone Control ON dikh raha hai, par Android ne use Candy se CONNECT nahi kiya, isliye phone control abhi kaam nahi karega. (Ye OFF nahi hai: sirf connection toota hai.)\n\nTheek karne ke liye:\n1. \"Open Settings\" dabao\n2. Candy Phone Control ko OFF karo, phir wapas ON karo" + miui + grant;
            case 5:
                return "Candy ko phone control (apps kholna, Back/Home, WhatsApp message...) karne ke liye ye ON karna hoga:\n\n1. \"Open Settings\" dabao\n2. Installed apps / Downloaded apps > Candy Phone Control\n3. ON karo aur Allow dabao\n\nAgar option grey ho: Phone Settings > Apps > Candy > ⋮ (3 dots) > Allow restricted settings, phir dobara try karo.";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean openAccessibilitySettings(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            Intent i = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
            if (!(ctx instanceof Activity)) {
                i.addFlags(268435456);
            }
            ctx.startActivity(i);
            return true;
        } catch (Throwable th) {
            return false;
        }
    }

    public final boolean openSettingsIfOff(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Context app = ctx.getApplicationContext();
        if (app == null) {
            app = ctx;
        }
        AccessibilityState s = refresh$default(this, app, true, false, 4, null);
        if (s != AccessibilityState.ACCESSIBILITY_DISABLED) {
            return false;
        }
        long now = System.currentTimeMillis();
        if (now - lastSettingsOpenAt < 300000) {
            return false;
        }
        lastSettingsOpenAt = now;
        return openAccessibilitySettings(app);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0069 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean openAutostartSettings(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        List tries = CollectionsKt.listOf(new Intent[]{new Intent().setComponent(new ComponentName("com.miui.securitycenter", "com.miui.permcenter.autostart.AutoStartManagementActivity")), new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + ctx.getPackageName()))});
        for (Object obj : tries) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            Intent i = (Intent) obj;
            if (!(ctx instanceof Activity)) {
                i.addFlags(268435456);
            }
            ctx.startActivity(i);
            return true;
        }
        return false;
    }
}

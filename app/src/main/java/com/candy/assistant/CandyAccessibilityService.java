package com.candy.assistant;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.accessibilityservice.InputMethod;
import android.app.KeyguardManager;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okio.Segment;
import org.json.JSONException;

/* JADX INFO: compiled from: CandyAccessibilityService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¹\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u000b\u0018\u0000 \u0083\u00012\u00020\u0001:\u0004\u0083\u0001\u0084\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u000eH\u0014J\b\u0010\u0012\u001a\u00020\u000eH\u0002J\u0012\u0010\u0013\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u000eH\u0016J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0012\u0010\u001c\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001d\u001a\u00020\u000eH\u0002J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002J\b\u0010 \u001a\u00020\tH\u0002J\u0010\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u001fH\u0002J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0$H\u0002J\b\u0010%\u001a\u00020\u000eH\u0016J\u000e\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u001fJ\b\u0010*\u001a\u00020+H\u0002J\n\u0010,\u001a\u0004\u0018\u00010+H\u0002J.\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u0002012\u0006\u00104\u001a\u00020\u0018J\u0018\u00105\u001a\u00020\t2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u0018H\u0002J$\u00109\u001a\u00020\t2\b\b\u0002\u0010:\u001a\u0002012\b\b\u0002\u0010;\u001a\u0002012\b\b\u0002\u00108\u001a\u00020\u0018J\u000e\u0010<\u001a\u00020\t2\u0006\u0010=\u001a\u00020\u001fJ\u000e\u0010>\u001a\u00020\t2\u0006\u0010?\u001a\u00020\u001fJ\u0014\u0010@\u001a\u00020\t2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u001f0BJ\b\u0010C\u001a\u0004\u0018\u00010\u001fJ\b\u0010D\u001a\u0004\u0018\u00010EJ\u0016\u0010F\u001a\u00020\t2\u0006\u0010G\u001a\u00020\u001f2\u0006\u0010H\u001a\u00020\u0018J\u0018\u0010I\u001a\b\u0012\u0004\u0012\u00020E0B2\b\u0010\"\u001a\u0004\u0018\u00010\u001fH\u0002J\u001c\u0010J\u001a\u0004\u0018\u00010E2\u0006\u0010K\u001a\u00020\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001fJ\u001c\u0010L\u001a\u0004\u0018\u00010E2\u0006\u0010M\u001a\u00020\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001fJ\u0014\u0010N\u001a\u0004\u0018\u00010E2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001fJ,\u0010O\u001a\b\u0012\u0004\u0012\u00020E0B2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001f2\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\t0QJ \u0010R\u001a\u0004\u0018\u00010E2\u0006\u0010H\u001a\u00020\u00182\u000e\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010E0TJ\u000e\u0010U\u001a\u00020\t2\u0006\u0010V\u001a\u00020EJ\u000e\u0010W\u001a\u00020\t2\u0006\u0010V\u001a\u00020EJ\u0016\u0010X\u001a\u00020\t2\u0006\u0010Y\u001a\u0002012\u0006\u0010Z\u001a\u000201J\u0016\u0010[\u001a\u00020\t2\u0006\u0010Y\u001a\u0002012\u0006\u0010Z\u001a\u000201J\u0016\u0010\\\u001a\u00020\t2\u0006\u0010V\u001a\u00020E2\u0006\u0010?\u001a\u00020\u001fJ\u0010\u0010]\u001a\u0004\u0018\u00010E2\u0006\u0010V\u001a\u00020EJ\u000e\u0010^\u001a\u00020\t2\u0006\u0010V\u001a\u00020EJ\u0010\u0010_\u001a\u00020\u001f2\u0006\u0010`\u001a\u00020\u001fH\u0002J\u0010\u0010a\u001a\u00020\u001f2\u0006\u0010V\u001a\u00020EH\u0002J\u0018\u0010b\u001a\u00020\t2\u0006\u0010V\u001a\u00020E2\u0006\u0010?\u001a\u00020\u001fH\u0002J\u0016\u0010c\u001a\u00020\t2\u0006\u0010V\u001a\u00020E2\u0006\u0010?\u001a\u00020\u001fJ\u0018\u0010d\u001a\u00020\t2\u0006\u0010?\u001a\u00020\u001f2\b\b\u0002\u0010e\u001a\u00020\tJ\n\u0010f\u001a\u0004\u0018\u00010EH\u0002J\u000e\u0010g\u001a\u00020\t2\u0006\u0010?\u001a\u00020\u001fJ\u000e\u0010h\u001a\u00020\t2\u0006\u0010i\u001a\u00020\u001fJ\b\u0010j\u001a\u00020\tH\u0002J\u000e\u0010k\u001a\b\u0012\u0004\u0012\u00020\u001f0$H\u0002J$\u0010l\u001a\u00020\t2\f\u0010m\u001a\b\u0012\u0004\u0012\u00020\u001f0$2\f\u0010n\u001a\b\u0012\u0004\u0012\u00020\u001f0$H\u0002J8\u0010o\u001a\u00020\t2\u0006\u0010p\u001a\u00020\u001f2\b\b\u0002\u0010q\u001a\u00020\t2\b\b\u0002\u0010r\u001a\u0002012\b\b\u0002\u0010s\u001a\u0002012\b\b\u0002\u0010t\u001a\u000201H\u0002J\u0010\u0010u\u001a\u00020\t2\u0006\u0010p\u001a\u00020\u001fH\u0002J\u0010\u0010v\u001a\u00020\u001f2\b\b\u0002\u0010w\u001a\u00020xJ&\u0010y\u001a\u00020\u000e2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001f2\u0012\u0010z\u001a\u000e\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\t0QJ&\u0010{\u001a\u0004\u0018\u00010|2\b\b\u0002\u0010}\u001a\u00020x2\b\b\u0002\u0010H\u001a\u00020\u00182\b\b\u0002\u0010~\u001a\u00020xJ\u0013\u0010\u007f\u001a\u0005\u0018\u00010\u0080\u00012\b\b\u0002\u0010H\u001a\u00020\u0018J.\u0010\u0081\u0001\u001a\u00020\t2\u0006\u0010V\u001a\u00020E2\u0007\u0010\u0082\u0001\u001a\u00020x2\u0012\u0010z\u001a\u000e\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\t0QH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0085\u0001"}, d2 = {"Lcom/candy/assistant/CandyAccessibilityService;", "Landroid/accessibilityservice/AccessibilityService;", "<init>", "()V", "main", "Landroid/os/Handler;", "evaluateRunnable", "Ljava/lang/Runnable;", "pollScheduled", "", "pollRunnable", "com/candy/assistant/CandyAccessibilityService$pollRunnable$1", "Lcom/candy/assistant/CandyAccessibilityService$pollRunnable$1;", "ensurePoll", "", "sessionListener", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "onServiceConnected", "releaseInstance", "onUnbind", "intent", "Landroid/content/Intent;", "onDestroy", "lastGeminiIntercept", "", "maybeReplaceGemini", "event", "Landroid/view/accessibility/AccessibilityEvent;", "onAccessibilityEvent", "evaluateForeground", "foregroundAppPackage", "", "isCandySessionActive", "isTransientSystemUi", "pkg", "launcherPackages", "", "onInterrupt", "performGlobal", "button", "patternBusy", "Ljava/util/concurrent/atomic/AtomicBoolean;", "realScreenBounds", "Landroid/graphics/Rect;", "detectPatternGridBounds", "dispatchConfiguredPattern", "Lcom/candy/assistant/CandyAccessibilityService$PatternResult;", "pattern", "centerXFraction", "", "centerYFraction", "gridSizeFraction", "speedMs", "runGestureBlocking", "path", "Landroid/graphics/Path;", "ms", "swipeUpBlocking", "fromFrac", "toFrac", "tapDigits", "digits", "typeIntoLockField", "text", "clickByText", "labels", "", "currentPackage", "frontAppRoot", "Landroid/view/accessibility/AccessibilityNodeInfo;", "waitForPackage", "prefix", "timeoutMs", "rootsFor", "findById", "fullId", "findByText", "query", "findEditable", "findNodes", "matcher", "Lkotlin/Function1;", "waitFor", "finder", "Lkotlin/Function0;", "click", "node", "tapCenter", "tapAt", "x", "y", "doubleTapAt", "setText", "clickableAncestor", "press", "normTxt", "t", "currentTextOf", "collapseDouble", "setTextRobust", "commitTextViaIme", "replaceExisting", "findEditorLike", "typeText", "scroll", "direction", "screenHasShortsUi", "screenTexts", "textsChanged", "a", "b", "swipeScroll", "dir", "fast", "near", "far", "xFrac", "nodeScroll", "readScreen", "maxChars", "", "forEachNode", "visit", "takeScreenshotJpeg", "", "maxDim", "quality", "takeScreenshotBitmap", "Landroid/graphics/Bitmap;", "walk", "depth", "Companion", "PatternResult", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyAccessibilityService extends AccessibilityService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile Context appCtxForHeal;
    private static volatile CandyAccessibilityService instance;
    private static volatile long lastHealAt;
    private long lastGeminiIntercept;
    private boolean pollScheduled;
    private final Handler main = new Handler(Looper.getMainLooper());
    private final Runnable evaluateRunnable = new Runnable() { // from class: com.candy.assistant.CandyAccessibilityService$$ExternalSyntheticLambda5
        @Override // java.lang.Runnable
        public final void run() {
            CandyAccessibilityService.this.evaluateForeground();
        }
    };
    private final Runnable pollRunnable = new Runnable() { // from class: com.candy.assistant.CandyAccessibilityService$pollRunnable$1
        @Override // java.lang.Runnable
        public void run() {
            CandyAccessibilityService.this.pollScheduled = false;
            if (CandyAccessibilityService.INSTANCE.getInstance() == CandyAccessibilityService.this && CandyAccessibilityService.this.isCandySessionActive()) {
                CandyAccessibilityService.this.evaluateForeground();
                CandyAccessibilityService.this.ensurePoll();
            }
        }
    };
    private final SharedPreferences.OnSharedPreferenceChangeListener sessionListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.candy.assistant.CandyAccessibilityService$$ExternalSyntheticLambda6
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            CandyAccessibilityService.sessionListener$lambda$2(CandyAccessibilityService.this, sharedPreferences, str);
        }
    };
    private final AtomicBoolean patternBusy = new AtomicBoolean(false);

    /* JADX INFO: compiled from: CandyAccessibilityService.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\nJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\u0013J\u000e\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nJ\u000e\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\nR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/candy/assistant/CandyAccessibilityService$Companion;", "", "<init>", "()V", "value", "Lcom/candy/assistant/CandyAccessibilityService;", "instance", "getInstance", "()Lcom/candy/assistant/CandyAccessibilityService;", "appCtxForHeal", "Landroid/content/Context;", "getAppCtxForHeal", "()Landroid/content/Context;", "setAppCtxForHeal", "(Landroid/content/Context;)V", "status", "", "ctx", "lastHealAt", "", "selfHeal", "", "awaitInstance", "ms", "explain", "isEnabled", "context", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Companion {

        /* JADX INFO: compiled from: CandyAccessibilityService.kt */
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
                    iArr[AccessibilityState.ACCESSIBILITY_DISABLED.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CandyAccessibilityService getInstance() {
            return CandyAccessibilityService.instance;
        }

        public final Context getAppCtxForHeal() {
            return CandyAccessibilityService.appCtxForHeal;
        }

        public final void setAppCtxForHeal(Context context) {
            CandyAccessibilityService.appCtxForHeal = context;
        }

        public final String status(Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            switch (WhenMappings.$EnumSwitchMapping$0[AccessibilityHealth.refresh$default(AccessibilityHealth.INSTANCE, ctx, false, false, 6, null).ordinal()]) {
                case 1:
                    return "connected";
                case 2:
                    return "off";
                default:
                    return "enabled_not_connected";
            }
        }

        /* JADX WARN: Code duplicated, block: B:46:0x00fc A[Catch: all -> 0x0188, TryCatch #3 {all -> 0x0188, blocks: (B:34:0x00de, B:46:0x00fc, B:50:0x010d, B:52:0x013c, B:55:0x0141, B:56:0x0167, B:58:0x016d, B:62:0x0177, B:66:0x017e), top: B:82:0x00de }] */
        /* JADX WARN: Code duplicated, block: B:92:0x00ff A[SYNTHETIC] */
        /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
        public final boolean selfHeal(Context ctx) {
            Iterable $this$filter$iv;
            long now;
            boolean z;
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            if (getInstance() != null) {
                return true;
            }
            boolean z2 = false;
            if (!AccessibilityHealth.INSTANCE.isEnabledInSettings(ctx)) {
                return false;
            }
            long now2 = System.currentTimeMillis();
            if (now2 - CandyAccessibilityService.lastHealAt < 15000) {
                return false;
            }
            CandyAccessibilityService.lastHealAt = now2;
            try {
                Context app = ctx.getApplicationContext();
                if (app.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") != 0) {
                    return false;
                }
                ContentResolver cr = app.getContentResolver();
                String me = new ComponentName(app.getPackageName(), CandyAccessibilityService.class.getName()).flattenToString();
                Intrinsics.checkNotNullExpressionValue(me, "flattenToString(...)");
                String string = Settings.Secure.getString(cr, "enabled_accessibility_services");
                if (string == null) {
                    string = "";
                }
                Iterable $this$filter$iv2 = KtCompat.split$default((CharSequence) string, new char[]{':'}, false, 0, 6, (Object) null);
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv2) {
                    String it = (String) element$iv$iv;
                    try {
                        if (StringsKt.isBlank(it)) {
                            $this$filter$iv = $this$filter$iv2;
                            now = now2;
                            z2 = false;
                        } else {
                            $this$filter$iv = $this$filter$iv2;
                            now = now2;
                            try {
                                if (KtCompat.startsWith$default(it, app.getPackageName() + "/", false, 2, (Object) null)) {
                                    try {
                                        z2 = false;
                                        boolean z = false;
                                        try {
                                            if (!KtCompat.contains$default((CharSequence) it, (CharSequence) "CandyAccessibilityService", false, 2, (Object) null)) {
                                            }
                                            if (z) {
                                                destination$iv$iv.add(element$iv$iv);
                                            }
                                            $this$filter$iv2 = $this$filter$iv;
                                            now2 = now;
                                        } catch (Throwable th) {
                                            return z2;
                                        }
                                    } catch (Throwable th2) {
                                        return false;
                                    }
                                } else {
                                    z2 = false;
                                }
                                z = true;
                                if (z) {
                                    destination$iv$iv.add(element$iv$iv);
                                }
                                $this$filter$iv2 = $this$filter$iv;
                                now2 = now;
                            } catch (Throwable th3) {
                                return false;
                            }
                        }
                        z = z2;
                        if (z) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        $this$filter$iv2 = $this$filter$iv;
                        now2 = now;
                    } catch (Throwable th4) {
                        return false;
                    }
                }
                List others = (List) destination$iv$iv;
                Settings.Secure.putString(cr, "enabled_accessibility_services", KtCompat.joinToString$default(others, ":", null, null, 0, null, null, 62, null));
                Settings.Secure.putInt(cr, "accessibility_enabled", 1);
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException e) {
                }
                Settings.Secure.putString(cr, "enabled_accessibility_services", KtCompat.joinToString$default(CollectionsKt.plus((Collection<? extends String>) others, me), ":", null, null, 0, null, null, 62, null));
                long end = System.currentTimeMillis() + EnergyCoreView.ERROR_MS;
                while (getInstance() == null && System.currentTimeMillis() < end) {
                    try {
                        Thread.sleep(200L);
                    } catch (InterruptedException e2) {
                    }
                }
                return getInstance() == null ? z2 : true;
            } catch (Throwable th5) {
                return z2;
            }
        }

        public final CandyAccessibilityService awaitInstance(long ms) {
            Context c;
            if (getInstance() == null && (c = getAppCtxForHeal()) != null) {
                selfHeal(c);
            }
            long end = System.currentTimeMillis() + ms;
            while (getInstance() == null && System.currentTimeMillis() < end) {
                try {
                    Thread.sleep(250L);
                } catch (InterruptedException e) {
                }
            }
            return getInstance();
        }

        public final String explain(Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            String strStatus = status(ctx);
            if (Intrinsics.areEqual(strStatus, "enabled_not_connected")) {
                return "Accessibility settings me ON hai (OFF nahi), par Android ne 'Candy Phone Control' ko abhi Candy se connect nahi kiya (Xiaomi/MIUI aur kuch phones ise background me band kar dete hain). " + (AccessibilityHealth.INSTANCE.getState() == AccessibilityState.ACCESSIBILITY_RECOVERING ? "Candy khud reconnect try kar rahi hai, kuch seconds baad dobara try karo. " : "") + "Agar phir bhi na ho to user ko bolo: Candy menu > Phone control kholo, wahan Settings ka button hai; Candy Phone Control ko ek baar OFF karke ON kare. Hamesha ke liye: Candy ko Autostart allow karo, Battery 'No restrictions' karo aur Recent apps me Candy ko lock karo.";
            }
            return Intrinsics.areEqual(strStatus, "connected") ? "Accessibility chal rahi hai." : "Accessibility service OFF hai: Settings > Accessibility > Candy Phone Control ko ON karna hoga (grey ho to App info > 3 dots > Allow restricted settings).";
        }

        public final boolean isEnabled(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return getInstance() != null || AccessibilityHealth.INSTANCE.isEnabledInSettings(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ensurePoll() {
        if (this.pollScheduled) {
            return;
        }
        this.pollScheduled = true;
        this.main.postDelayed(this.pollRunnable, 1200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sessionListener$lambda$2(final CandyAccessibilityService this$0, SharedPreferences sharedPreferences, String key) {
        if (!Intrinsics.areEqual(key, "active") || instance != this$0) {
            return;
        }
        this$0.main.post(new Runnable() { // from class: com.candy.assistant.CandyAccessibilityService$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                CandyAccessibilityService.sessionListener$lambda$2$lambda$1(this$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sessionListener$lambda$2$lambda$1(CandyAccessibilityService this$0) {
        if (this$0.isCandySessionActive()) {
            this$0.ensurePoll();
        }
    }

    @Override // android.accessibilityservice.AccessibilityService
    protected void onServiceConnected() {
        super.onServiceConnected();
        instance = this;
        try {
            AccessibilityHealth accessibilityHealth = AccessibilityHealth.INSTANCE;
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            accessibilityHealth.init(applicationContext);
        } catch (Throwable th) {
        }
        try {
            AccessibilityHealth accessibilityHealth2 = AccessibilityHealth.INSTANCE;
            Context applicationContext2 = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            accessibilityHealth2.onServiceConnected(applicationContext2);
        } catch (Throwable th2) {
        }
        CandyLock.INSTANCE.restoreIfEngaged(this);
        this.main.removeCallbacks(this.pollRunnable);
        this.pollScheduled = false;
        try {
            getSharedPreferences("mira_session", 0).registerOnSharedPreferenceChangeListener(this.sessionListener);
        } catch (Throwable th3) {
        }
        if (isCandySessionActive()) {
            ensurePoll();
        }
    }

    private final void releaseInstance() {
        this.main.removeCallbacksAndMessages(null);
        this.pollScheduled = false;
        try {
            getSharedPreferences("mira_session", 0).unregisterOnSharedPreferenceChangeListener(this.sessionListener);
        } catch (Throwable th) {
        }
        if (instance == this) {
            instance = null;
        }
        try {
            AccessibilityHealth accessibilityHealth = AccessibilityHealth.INSTANCE;
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            accessibilityHealth.onServiceDisconnected(applicationContext);
        } catch (Throwable th2) {
        }
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        releaseInstance();
        return super.onUnbind(intent);
    }

    @Override // android.app.Service
    public void onDestroy() {
        releaseInstance();
        super.onDestroy();
    }

    private final void maybeReplaceGemini(AccessibilityEvent event) {
        CharSequence packageName;
        String pkg;
        CharSequence className;
        String string;
        String it;
        if (event.getEventType() != 32 || (packageName = event.getPackageName()) == null || (pkg = packageName.toString()) == null) {
            return;
        }
        if ((!Intrinsics.areEqual(pkg, "com.google.android.googlequicksearchbox") && !Intrinsics.areEqual(pkg, ImageTools.GEMINI_PKG) && !Intrinsics.areEqual(pkg, "com.google.android.apps.assistant")) || (className = event.getClassName()) == null || (string = className.toString()) == null) {
            return;
        }
        String cls = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(cls, "toLowerCase(...)");
        if (cls == null) {
            return;
        }
        boolean z = true;
        Iterable $this$any$iv = CollectionsKt.listOf(new String[]{"assist", "gemini", "bard", "robin", "hotword", "voiceinteraction"});
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it2 = $this$any$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                } else {
                    Object element$iv = it2.next();
                    it = (String) element$iv;
                }
            } while (!KtCompat.contains$default((CharSequence) cls, (CharSequence) it, false, 2, (Object) null));
        } else {
            z = false;
        }
        boolean assistantLike = z;
        if (assistantLike && !getSharedPreferences("candy_prefs", 0).getBoolean("replace_gemini_off", false) && AssistantState.INSTANCE.canBegin(this, StartSource.HEURISTIC, AssistantState.OWNER_INPLACE).getOk()) {
            long now = System.currentTimeMillis();
            if (now - this.lastGeminiIntercept < AssistantStateMachine.STOP_TIMEOUT_MS) {
                return;
            }
            this.lastGeminiIntercept = now;
            this.main.post(new Runnable() { // from class: com.candy.assistant.CandyAccessibilityService$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    CandyAccessibilityService.maybeReplaceGemini$lambda$5(CandyAccessibilityService.this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void maybeReplaceGemini$lambda$5(final CandyAccessibilityService this$0) {
        try {
            this$0.performGlobalAction(1);
        } catch (Exception e) {
        }
        this$0.main.postDelayed(new Runnable() { // from class: com.candy.assistant.CandyAccessibilityService$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                try {
                CandyAccessibilityService.maybeReplaceGemini$lambda$5$lambda$4(this$0);
                            } catch (Exception _e) {
                    throw (_e instanceof RuntimeException) ? (RuntimeException) _e : new RuntimeException(_e);
                }
            }
        }, 250L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void maybeReplaceGemini$lambda$5$lambda$4(CandyAccessibilityService this$0) throws JSONException {
        boolean started = false;
        if (CandyInPlaceSession.INSTANCE.enabled(this$0)) {
            try {
                started = CandyInPlaceSession.INSTANCE.start(this$0, "", StartSource.HEURISTIC);
            } catch (Throwable th) {
                try {
                    CandyInPlaceSession.stop$default(CandyInPlaceSession.INSTANCE, null, 1, null);
                } catch (Throwable th2) {
                }
            }
        }
        if (!started && AssistantState.INSTANCE.canBegin(this$0, StartSource.HEURISTIC, AssistantState.OWNER_APP).getOk()) {
            try {
                this$0.startActivity(AssistantState.INSTANCE.stampWakeIntent(this$0, new Intent(this$0, (Class<?>) MainActivity.class), StartSource.HEURISTIC).addFlags(872415232));
            } catch (Exception e) {
            }
        }
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event == null) {
            return;
        }
        try {
            maybeReplaceGemini(event);
        } catch (Exception e) {
        }
        if (event.getEventType() == 2048 || event.getEventType() == 16) {
            try {
                CharSequence packageName = event.getPackageName();
                String pkg = packageName != null ? packageName.toString() : null;
                boolean z = false;
                if (pkg != null && StringsKt.contains((CharSequence) pkg, (CharSequence) "youtube", true)) {
                    z = true;
                }
                if (z) {
                    YouTubeAdSkip.INSTANCE.trySkip(getRootInActiveWindow(), pkg);
                }
            } catch (Throwable th) {
            }
        }
        if ((event.getEventType() == 32 || event.getEventType() == 4194304) && isCandySessionActive()) {
            ensurePoll();
            this.main.removeCallbacks(this.evaluateRunnable);
            this.main.postDelayed(this.evaluateRunnable, 120L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void evaluateForeground() {
        if (isCandySessionActive()) {
            Object systemService = getSystemService("keyguard");
            KeyguardManager km = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
            boolean z = false;
            if (km != null && km.isKeyguardLocked()) {
                z = true;
            }
            if (z) {
                CandyOverlayService.INSTANCE.hideOrb(this);
                return;
            }
            String pkg = foregroundAppPackage();
            if (pkg == null) {
                return;
            }
            if (launcherPackages().contains(pkg)) {
                CandyOverlayService.INSTANCE.start(this);
                CandyOverlayService.INSTANCE.showOrb(this);
            } else if (!isTransientSystemUi(pkg)) {
                CandyOverlayService.INSTANCE.hideOrb(this);
            }
        }
    }

    private final String foregroundAppPackage() {
        CharSequence packageName;
        AccessibilityNodeInfo root;
        String fallback = null;
        try {
            for (AccessibilityWindowInfo w : getWindows()) {
                if (w.getType() == 1 && (root = w.getRoot()) != null) {
                    CharSequence packageName2 = root.getPackageName();
                    String p = packageName2 != null ? packageName2.toString() : null;
                    try {
                        root.recycle();
                    } catch (Exception e) {
                    }
                    if (p == null) {
                        continue;
                    } else {
                        if (w.isActive() || w.isFocused()) {
                            return p;
                        }
                        if (fallback == null) {
                            fallback = p;
                        }
                    }
                }
            }
            if (fallback != null) {
                return fallback;
            }
        } catch (Exception e2) {
            return active;
        }
        try {
            AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
            if (rootInActiveWindow == null || (packageName = rootInActiveWindow.getPackageName()) == null) {
                return null;
            }
            return packageName.toString();
        } catch (Exception e3) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCandySessionActive() {
        SharedPreferences p = getSharedPreferences("mira_session", 0);
        return p.getBoolean("active", false);
    }

    private final boolean isTransientSystemUi(String pkg) {
        return Intrinsics.areEqual(pkg, "com.android.systemui") || Intrinsics.areEqual(pkg, "android") || Intrinsics.areEqual(pkg, "com.google.android.permissioncontroller") || Intrinsics.areEqual(pkg, "com.android.permissioncontroller");
    }

    private final Set<String> launcherPackages() {
        ActivityInfo activityInfo;
        Intent i = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME");
        Intrinsics.checkNotNullExpressionValue(i, "addCategory(...)");
        LinkedHashSet out = new LinkedHashSet();
        try {
            ResolveInfo ri = getPackageManager().resolveActivity(i, 65536);
            String pkg = (ri == null || (activityInfo = ri.activityInfo) == null) ? null : activityInfo.packageName;
            if (pkg != null && !Intrinsics.areEqual(pkg, "android")) {
                out.add(pkg);
                return out;
            }
        } catch (Exception e) {
        }
        try {
            Iterable iterableQueryIntentActivities = getPackageManager().queryIntentActivities(i, 0);
            Intrinsics.checkNotNullExpressionValue(iterableQueryIntentActivities, "queryIntentActivities(...)");
            Iterable $this$forEach$iv = iterableQueryIntentActivities;
            for (Object element$iv : $this$forEach$iv) {
                ResolveInfo it = (ResolveInfo) element$iv;
                out.add(it.activityInfo.packageName);
            }
        } catch (Exception e2) {
            return active;
        }
        return out;
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onInterrupt() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003e, code lost:
    
        if (r0.equals("notification") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
    
        r0 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
    
        if (r0.equals("power_menu") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
    
        if (r0.equals("power") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        r0 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005f, code lost:
    
        if (r0.equals("lock") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007e, code lost:
    
        if (r0.equals("lock_screen") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0083, code lost:
    
        if (android.os.Build.VERSION.SDK_INT < 28) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0085, code lost:
    
        r0 = 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0088, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a0, code lost:
    
        if (r0.equals("quick_settings") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a9, code lost:
    
        if (r0.equals("recent") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b3, code lost:
    
        if (r0.equals("quicksettings") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00b7, code lost:
    
        r0 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00bf, code lost:
    
        if (r0.equals("recent_apps") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00c3, code lost:
    
        r0 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x002c, code lost:
    
        if (r0.equals("notifications") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0035, code lost:
    
        if (r0.equals("recents") == false) goto L63;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean performGlobal(String button) {
        int action;
        Intrinsics.checkNotNullParameter(button, "button");
        String lowerCase = button.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String string = StringsKt.trim((CharSequence) lowerCase).toString();
        switch (string.hashCode()) {
            case -2023293482:
                break;
            case -1537759984:
                break;
            case -934918565:
                break;
            case -424664523:
                break;
            case -416447130:
                if (!string.equals("screenshot") || Build.VERSION.SDK_INT < 28) {
                    return false;
                }
                action = 9;
                return performGlobalAction(action);
            case -381820416:
                break;
            case 3015911:
                if (string.equals("back")) {
                    action = 1;
                    return performGlobalAction(action);
                }
                return false;
            case 3208415:
                if (string.equals("home")) {
                    action = 2;
                    return performGlobalAction(action);
                }
                return false;
            case 3327275:
                break;
            case 106858757:
                break;
            case 440737881:
                break;
            case 595233003:
                break;
            case 1082295672:
                break;
            case 1272354024:
                return false;
            default:
                return false;
        }
    }

    /* JADX INFO: compiled from: CandyAccessibilityService.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/candy/assistant/CandyAccessibilityService$PatternResult;", "", "completed", "", "gridSource", "", "message", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "getCompleted", "()Z", "getGridSource", "()Ljava/lang/String;", "getMessage", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final /* data */ class PatternResult {
        private final boolean completed;
        private final String gridSource;
        private final String message;

        public static /* synthetic */ PatternResult copy$default(PatternResult patternResult, boolean z, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = patternResult.completed;
            }
            if ((i & 2) != 0) {
                str = patternResult.gridSource;
            }
            if ((i & 4) != 0) {
                str2 = patternResult.message;
            }
            return patternResult.copy(z, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean component1() {
            return this.completed;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String component2() {
            return this.gridSource;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String component3() {
            return this.message;
        }

        public final PatternResult copy(boolean completed, String gridSource, String message) {
            Intrinsics.checkNotNullParameter(gridSource, "gridSource");
            Intrinsics.checkNotNullParameter(message, "message");
            return new PatternResult(completed, gridSource, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PatternResult)) {
                return false;
            }
            PatternResult patternResult = (PatternResult) other;
            return this.completed == patternResult.completed && Intrinsics.areEqual(this.gridSource, patternResult.gridSource) && Intrinsics.areEqual(this.message, patternResult.message);
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.completed) * 31) + this.gridSource.hashCode()) * 31) + this.message.hashCode();
        }

        public String toString() {
            return "PatternResult(completed=" + this.completed + ", gridSource=" + this.gridSource + ", message=" + this.message + ")";
        }

        public PatternResult(boolean completed, String gridSource, String message) {
            Intrinsics.checkNotNullParameter(gridSource, "gridSource");
            Intrinsics.checkNotNullParameter(message, "message");
            this.completed = completed;
            this.gridSource = gridSource;
            this.message = message;
        }

        public final boolean getCompleted() {
            return this.completed;
        }

        public final String getGridSource() {
            return this.gridSource;
        }

        public final String getMessage() {
            return this.message;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.graphics.Rect] */
    /* JADX WARN: Type inference failed for: r0v6 */
    private final Rect realScreenBounds() {
        Rect rect = null;
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                Object systemService = getSystemService("window");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                rect = ((WindowManager) systemService).getMaximumWindowMetrics().getBounds();
            } else {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                Object systemService2 = getSystemService("window");
                Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
                ((WindowManager) systemService2).getDefaultDisplay().getRealMetrics(displayMetrics);
                rect = new Rect(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
            }
            return rect;
        } catch (Exception e) {
            DisplayMetrics displayMetrics2 = getResources().getDisplayMetrics();
            return new Rect(0, 0, displayMetrics2.widthPixels, displayMetrics2.heightPixels);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Rect detectPatternGridBounds() {
        final Rect screen = realScreenBounds();
        final Ref.ObjectRef best = new Ref.ObjectRef();
        ArrayList roots = new ArrayList();
        try {
            AccessibilityNodeInfo it = getRootInActiveWindow();
            if (it != null) {
                roots.add(it);
            }
        } catch (Exception e) {
        }
        try {
            for (AccessibilityWindowInfo w : getWindows()) {
                AccessibilityNodeInfo it2 = w.getRoot();
                if (it2 != null) {
                    roots.add(it2);
                }
            }
        } catch (Exception e2) {
            return active;
        }
        Iterator it3 = roots.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            Object next = it3.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            AccessibilityNodeInfo root = (AccessibilityNodeInfo) next;
            try {
                walk(root, 0, new Function1() { // from class: com.candy.assistant.CandyAccessibilityService$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(CandyAccessibilityService.detectPatternGridBounds$lambda$9(screen, best, (AccessibilityNodeInfo) obj));
                    }
                });
            } catch (Exception e3) {
            }
        }
        return (Rect) best.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [T, android.graphics.Rect] */
    private static final void detectPatternGridBounds$consider(Rect screen, Ref.ObjectRef<Rect> objectRef, AccessibilityNodeInfo accessibilityNodeInfo) {
        String id;
        String lowerCase;
        String string;
        String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
        if (viewIdResourceName != null) {
            id = viewIdResourceName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(id, "toLowerCase(...)");
        } else {
            id = null;
        }
        if (id == null) {
            id = "";
        }
        CharSequence className = accessibilityNodeInfo.getClassName();
        if (className == null || (string = className.toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        String cls = lowerCase != null ? lowerCase : "";
        boolean looksLikePattern = KtCompat.contains$default((CharSequence) id, (CharSequence) "lockpatternview", false, 2, (Object) null) || KtCompat.contains$default((CharSequence) id, (CharSequence) "lock_pattern_view", false, 2, (Object) null) || KtCompat.contains$default((CharSequence) id, (CharSequence) "patternview", false, 2, (Object) null) || KtCompat.contains$default((CharSequence) cls, (CharSequence) "lockpatternview", false, 2, (Object) null) || KtCompat.contains$default((CharSequence) cls, (CharSequence) "patternview", false, 2, (Object) null);
        if (looksLikePattern) {
            var rect = new Rect();
            accessibilityNodeInfo.getBoundsInScreen(rect);
            if (rect.width() < 200 || rect.height() < 200 || rect.width() > screen.width() * 1.01f || rect.height() > screen.height() * 1.01f) {
                return;
            }
            if (objectRef.element != null) {
                int iWidth = rect.width() * rect.height();
                Rect rect2 = objectRef.element;
                Intrinsics.checkNotNull(rect2);
                int iWidth2 = rect2.width();
                Rect rect3 = objectRef.element;
                Intrinsics.checkNotNull(rect3);
                if (iWidth <= iWidth2 * rect3.height()) {
                    return;
                }
            }
            objectRef.element = rect;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean detectPatternGridBounds$lambda$9(Rect $screen, Ref.ObjectRef $best, AccessibilityNodeInfo n) {
        Intrinsics.checkNotNullParameter(n, "n");
        detectPatternGridBounds$consider($screen, $best, n);
        return true;
    }

    public final PatternResult dispatchConfiguredPattern(String pattern, float centerXFraction, float centerYFraction, float gridSizeFraction, long speedMs) throws InterruptedException {
        boolean z;
        float top;
        float side;
        float w;
        float cellW;
        String source;
        boolean z2;
        PatternResult patternResult;
        boolean z3;
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        int length = pattern.length();
        if (4 <= length && length < 10) {
            String $this$any$iv = pattern;
            int i = 0;
            while (true) {
                if (i >= $this$any$iv.length()) {
                    z = false;
                    break;
                }
                char element$iv = $this$any$iv.charAt(i);
                if (!('1' <= element$iv && element$iv < ':')) {
                    z = true;
                    break;
                }
                i++;
            }
            if (!z && StringsKt.toSet(pattern).size() == pattern.length()) {
                if (!this.patternBusy.compareAndSet(false, true)) {
                    return new PatternResult(false, "none", "Pehla unlock gesture abhi chal raha hai.");
                }
                try {
                    Rect screen = realScreenBounds();
                    Rect detected = detectPatternGridBounds();
                    if (detected != null) {
                        float left = detected.left;
                        top = detected.top;
                        w = detected.width() / 3.0f;
                        cellW = detected.height() / 3.0f;
                        source = "detected";
                        side = left;
                    } else {
                        float w2 = screen.width();
                        float h = screen.height();
                        float cx = screen.left + (RangesKt.coerceIn(centerXFraction, 0.1f, 0.9f) * w2);
                        float cy = screen.top + (RangesKt.coerceIn(centerYFraction, 0.1f, 0.9f) * h);
                        float side2 = RangesKt.coerceIn(gridSizeFraction, 0.15f, 0.85f) * Math.min(w2, h);
                        float left2 = cx - (side2 / 2.0f);
                        top = cy - (side2 / 2.0f);
                        float cellW2 = side2 / 3.0f;
                        float cellH = side2 / 3.0f;
                        side = left2;
                        w = cellW2;
                        cellW = cellH;
                        source = "fallback";
                    }
                    CharSequence $this$map$iv = pattern;
                    Collection destination$iv$iv = new ArrayList($this$map$iv.length());
                    int i2 = 0;
                    while (true) {
                        CharSequence $this$map$iv2 = $this$map$iv;
                        if (i2 >= $this$map$iv.length()) {
                            break;
                        }
                        destination$iv$iv.add(dispatchConfiguredPattern$point(side, w, top, cellW, $this$map$iv.charAt(i2)));
                        i2++;
                        $this$map$iv = $this$map$iv2;
                    }
                    List pts = (List) destination$iv$iv;
                    List $this$any$iv2 = pts;
                    if (($this$any$iv2 instanceof Collection) && $this$any$iv2.isEmpty()) {
                        z2 = false;
                    } else {
                        Iterator it = $this$any$iv2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z2 = false;
                                break;
                            }
                            Object element$iv2 = it.next();
                            Pair it2 = (Pair) element$iv2;
                            Iterable $this$any$iv3 = $this$any$iv2;
                            if (((Number) it2.getFirst()).floatValue() < ((float) screen.left) || ((Number) it2.getFirst()).floatValue() > ((float) screen.right) || ((Number) it2.getSecond()).floatValue() < ((float) screen.top) || ((Number) it2.getSecond()).floatValue() > ((float) screen.bottom)) {
                                z2 = true;
                                break;
                            }
                        }
                    }
                    if (z2) {
                        PatternResult patternResult2 = new PatternResult(false, source, "Grid screen ke bahar hai - X/Y/size settings check karein.");
                        this.patternBusy.set(false);
                        return patternResult2;
                    }
                    Path $this$dispatchConfiguredPattern_u24lambda_u2414 = new Path();
                    int i3 = 0;
                    $this$dispatchConfiguredPattern_u24lambda_u2414.moveTo(((Number) ((Pair) pts.get(0)).getFirst()).floatValue(), ((Number) ((Pair) pts.get(0)).getSecond()).floatValue());
                    Iterable $this$forEach$iv = CollectionsKt.drop(pts, 1);
                    for (Object element$iv3 : $this$forEach$iv) {
                        Pair it3 = (Pair) element$iv3;
                        $this$dispatchConfiguredPattern_u24lambda_u2414.lineTo(((Number) it3.getFirst()).floatValue(), ((Number) it3.getSecond()).floatValue());
                        i3 = i3;
                        $this$forEach$iv = $this$forEach$iv;
                    }
                    long duration = Math.max(RangesKt.coerceIn(speedMs, 250L, ToolScheduler.DUPLICATE_WINDOW_MS), ((long) (pts.size() - 1)) * 200);
                    GestureDescription gesture = new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription($this$dispatchConfiguredPattern_u24lambda_u2414, 0L, duration)).build();
                    final CountDownLatch done = new CountDownLatch(1);
                    final AtomicBoolean completed = new AtomicBoolean(false);
                    boolean accepted = dispatchGesture(gesture, new AccessibilityService.GestureResultCallback() { // from class: com.candy.assistant.CandyAccessibilityService$dispatchConfiguredPattern$accepted$1
                        @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
                        public void onCompleted(GestureDescription gestureDescription) {
                            completed.set(true);
                            done.countDown();
                        }

                        @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
                        public void onCancelled(GestureDescription gestureDescription) {
                            done.countDown();
                        }
                    }, null);
                    if (!accepted) {
                        PatternResult patternResult3 = new PatternResult(false, source, "Android ne gesture accept nahi kiya.");
                        this.patternBusy.set(false);
                        return patternResult3;
                    }
                    try {
                        done.await(AssistantStateMachine.QUIET_SLEEP_MS + duration, TimeUnit.MILLISECONDS);
                        if (completed.get()) {
                            patternResult = new PatternResult(true, source, "Gesture complete.");
                            z3 = false;
                        } else {
                            z3 = false;
                            patternResult = new PatternResult(false, source, "Gesture cancel hua (lock screen ne reject kiya ya user ne touch kiya).");
                        }
                        this.patternBusy.set(z3);
                        return patternResult;
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        PatternResult patternResult4 = new PatternResult(false, source, "Gesture interrupt ho gaya.");
                        this.patternBusy.set(false);
                        return patternResult4;
                    }
                } catch (Throwable th) {
                    this.patternBusy.set(false);
                    throw th;
                }
            }
        }
        return new PatternResult(false, "none", "Saved pattern invalid hai (4-9 unique dots chahiye).");
    }

    private static final Pair<Float, Float> dispatchConfiguredPattern$point(float left, float cellW, float top, float cellH, char c) {
        int n = CharsKt.digitToInt(c) - 1;
        return new Pair<>(Float.valueOf((((n % 3) + 0.5f) * cellW) + left), Float.valueOf((((n / 3) + 0.5f) * cellH) + top));
    }

    private final boolean runGestureBlocking(Path path, long ms) {
        final CountDownLatch done = new CountDownLatch(1);
        final AtomicBoolean completed = new AtomicBoolean(false);
        GestureDescription gesture = new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, ms)).build();
        boolean accepted = dispatchGesture(gesture, new AccessibilityService.GestureResultCallback() { // from class: com.candy.assistant.CandyAccessibilityService$runGestureBlocking$accepted$1
            @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
            public void onCompleted(GestureDescription gestureDescription) {
                completed.set(true);
                done.countDown();
            }

            @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
            public void onCancelled(GestureDescription gestureDescription) {
                done.countDown();
            }
        }, null);
        if (!accepted) {
            return false;
        }
        try {
            done.await(AssistantStateMachine.QUIET_SLEEP_MS + ms, TimeUnit.MILLISECONDS);
            return completed.get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    public static /* synthetic */ boolean swipeUpBlocking$default(CandyAccessibilityService candyAccessibilityService, float f, float f2, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.82f;
        }
        if ((i & 2) != 0) {
            f2 = 0.3f;
        }
        if ((i & 4) != 0) {
            j = 450;
        }
        return candyAccessibilityService.swipeUpBlocking(f, f2, j);
    }

    public final boolean swipeUpBlocking(float fromFrac, float toFrac, long ms) {
        Rect s = realScreenBounds();
        float x = s.left + (s.width() * 0.5f);
        Path path = new Path();
        path.moveTo(x, s.top + (s.height() * fromFrac));
        path.lineTo(x, s.top + (s.height() * toFrac));
        return runGestureBlocking(path, ms);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean tapDigits(String digits) throws InterruptedException {
        AccessibilityNodeInfo root;
        Intrinsics.checkNotNullParameter(digits, "digits");
        int length = digits.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                return true;
            }
            char ch = digits.charAt(i);
            final String d = String.valueOf(ch);
            final Ref.ObjectRef target = new Ref.ObjectRef();
            for (AccessibilityWindowInfo w : getWindows()) {
                try {
                    root = w.getRoot();
                } catch (Exception e) {
                    root = null;
                }
                if (root != null) {
                    walk(root, 0, new Function1() { // from class: com.candy.assistant.CandyAccessibilityService$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(CandyAccessibilityService.tapDigits$lambda$16(target, d, (AccessibilityNodeInfo) obj));
                        }
                    });
                    if (target.element != null) {
                        break;
                    }
                }
            }
            AccessibilityNodeInfo node = (AccessibilityNodeInfo) target.element;
            if (node == null) {
                return false;
            }
            if (!node.performAction(16)) {
                AccessibilityNodeInfo parent = node.getParent();
                if (!(parent != null && parent.performAction(16))) {
                    return false;
                }
            }
            Thread.sleep(180L);
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x0021  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean tapDigits$lambda$16(Ref.ObjectRef $target, String $d, AccessibilityNodeInfo n) {
        boolean clickable;
        Intrinsics.checkNotNullParameter(n, "n");
        if (n.isClickable()) {
            clickable = true;
        } else {
            AccessibilityNodeInfo parent = n.getParent();
            if (parent != null && parent.isClickable()) {
                clickable = true;
            } else {
                clickable = false;
            }
        }
        if ($target.element == null) {
            CharSequence text = n.getText();
            if (Intrinsics.areEqual(text != null ? text.toString() : null, $d) && clickable) {
                $target.element = n;
            }
        }
        return $target.element == null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean typeIntoLockField(String text) {
        AccessibilityNodeInfo root;
        Intrinsics.checkNotNullParameter(text, "text");
        final Ref.ObjectRef field = new Ref.ObjectRef();
        for (AccessibilityWindowInfo w : getWindows()) {
            try {
                root = w.getRoot();
            } catch (Exception e) {
                root = null;
            }
            if (root != null) {
                walk(root, 0, new Function1() { // from class: com.candy.assistant.CandyAccessibilityService$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(CandyAccessibilityService.typeIntoLockField$lambda$17(field, (AccessibilityNodeInfo) obj));
                    }
                });
                if (field.element != null) {
                    break;
                }
            }
        }
        AccessibilityNodeInfo node = (AccessibilityNodeInfo) field.element;
        if (node == null) {
            return false;
        }
        node.performAction(1);
        Bundle args = new Bundle();
        args.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", text);
        return node.performAction(2097152, args);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean typeIntoLockField$lambda$17(Ref.ObjectRef $field, AccessibilityNodeInfo n) {
        String string;
        Intrinsics.checkNotNullParameter(n, "n");
        if ($field.element == null) {
            CharSequence className = n.getClassName();
            if ((className == null || (string = className.toString()) == null || !KtCompat.contains$default((CharSequence) string, (CharSequence) "EditText", false, 2, (Object) null)) ? false : true) {
                $field.element = n;
            }
        }
        return $field.element == null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean clickByText(final List<String> labels) {
        AccessibilityNodeInfo root;
        Intrinsics.checkNotNullParameter(labels, "labels");
        final Ref.ObjectRef target = new Ref.ObjectRef();
        for (AccessibilityWindowInfo w : getWindows()) {
            try {
                root = w.getRoot();
            } catch (Exception e) {
                root = null;
            }
            if (root != null) {
                walk(root, 0, new Function1() { // from class: com.candy.assistant.CandyAccessibilityService$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(CandyAccessibilityService.clickByText$lambda$19(target, labels, (AccessibilityNodeInfo) obj));
                    }
                });
                if (target.element != null) {
                    break;
                }
            }
        }
        AccessibilityNodeInfo node = (AccessibilityNodeInfo) target.element;
        if (node == null) {
            return false;
        }
        if (!node.performAction(16)) {
            AccessibilityNodeInfo parent = node.getParent();
            if (!(parent != null && parent.performAction(16))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean clickByText$lambda$19(Ref.ObjectRef $target, List $labels, AccessibilityNodeInfo n) {
        String string;
        Intrinsics.checkNotNullParameter(n, "n");
        CharSequence text = n.getText();
        String t = (text == null || (string = text.toString()) == null) ? null : StringsKt.trim((CharSequence) string).toString();
        if ($target.element == null && t != null && $labels.contains(t)) {
            if (n.isClickable()) {
                $target.element = n;
            } else {
                AccessibilityNodeInfo parent = n.getParent();
                if (parent != null && parent.isClickable()) {
                    $target.element = n;
                }
            }
        }
        return $target.element == null;
    }

    public final String currentPackage() {
        CharSequence packageName;
        try {
            AccessibilityNodeInfo accessibilityNodeInfoFrontAppRoot = frontAppRoot();
            if (accessibilityNodeInfoFrontAppRoot == null || (packageName = accessibilityNodeInfoFrontAppRoot.getPackageName()) == null) {
                return null;
            }
            return packageName.toString();
        } catch (Exception e) {
            return null;
        }
    }

    public final AccessibilityNodeInfo frontAppRoot() {
        AccessibilityNodeInfo active;
        AccessibilityNodeInfo r;
        CharSequence packageName;
        try {
            active = getRootInActiveWindow();
        } catch (Exception e) {
            active = null;
        }
        String own = getPackageName();
        String activePkg = (active == null || (packageName = active.getPackageName()) == null) ? null : packageName.toString();
        if (active != null && !Intrinsics.areEqual(activePkg, own) && !Intrinsics.areEqual(activePkg, "com.android.systemui")) {
            return active;
        }
        AccessibilityNodeInfo best = null;
        int bestLayer = IntCompanionObject.MIN_VALUE;
        try {
            for (AccessibilityWindowInfo w : getWindows()) {
                if (w.getType() == 1 && (r = w.getRoot()) != null) {
                    CharSequence packageName2 = r.getPackageName();
                    String p = packageName2 != null ? packageName2.toString() : null;
                    if (p != null && !Intrinsics.areEqual(p, own) && !Intrinsics.areEqual(p, "com.android.systemui") && w.getLayer() > bestLayer) {
                        bestLayer = w.getLayer();
                        best = r;
                    }
                }
            }
            return best != null ? best : active;
        } catch (Exception e2) {
            return active;
        }
    }

    public final boolean waitForPackage(String prefix, long timeoutMs) throws InterruptedException {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        long end = System.currentTimeMillis() + timeoutMs;
        while (true) {
            boolean z = false;
            if (System.currentTimeMillis() >= end) {
                return false;
            }
            String strCurrentPackage = currentPackage();
            if (strCurrentPackage != null && KtCompat.startsWith$default(strCurrentPackage, prefix, false, 2, (Object) null)) {
                z = true;
            }
            if (z) {
                return true;
            }
            Thread.sleep(100L);
        }
    }

    private final List<AccessibilityNodeInfo> rootsFor(String pkg) {
        Iterable out = new ArrayList();
        AccessibilityNodeInfo active = pkg == null ? frontAppRoot() : getRootInActiveWindow();
        if (pkg == null) {
            if (active != null) {
                ((Collection) out).add(active);
            }
            return (List) out;
        }
        if (active != null) {
            CharSequence packageName = active.getPackageName();
            if (Intrinsics.areEqual(packageName != null ? packageName.toString() : null, pkg)) {
                ((Collection) out).add(active);
            }
        }
        try {
            for (AccessibilityWindowInfo w : getWindows()) {
                AccessibilityNodeInfo r = w.getRoot();
                if (r != null) {
                    CharSequence packageName2 = r.getPackageName();
                    if (Intrinsics.areEqual(packageName2 != null ? packageName2.toString() : null, pkg)) {
                        Iterable $this$any$iv = out;
                        boolean z = false;
                        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                            for (Object element$iv : $this$any$iv) {
                                AccessibilityNodeInfo it = (AccessibilityNodeInfo) element$iv;
                                if (Intrinsics.areEqual(it, r)) {
                                    z = true;
                                    break;
                                }
                            }
                        }
                        if (!z) {
                            ((Collection) out).add(r);
                        }
                    }
                }
            }
        } catch (Exception e) {
        }
        return (List) out;
    }

    public static /* synthetic */ AccessibilityNodeInfo findById$default(CandyAccessibilityService candyAccessibilityService, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return candyAccessibilityService.findById(str, str2);
    }

    public final AccessibilityNodeInfo findById(String fullId, String pkg) {
        AccessibilityNodeInfo n;
        Intrinsics.checkNotNullParameter(fullId, "fullId");
        Iterator<AccessibilityNodeInfo> it = rootsFor(pkg).iterator();
        do {
            n = null;
            if (!it.hasNext()) {
                return null;
            }
            AccessibilityNodeInfo root = it.next();
            try {
                List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId = root.findAccessibilityNodeInfosByViewId(fullId);
                if (listFindAccessibilityNodeInfosByViewId != null) {
                    n = (AccessibilityNodeInfo) CollectionsKt.firstOrNull((List) listFindAccessibilityNodeInfosByViewId);
                }
            } catch (Exception e) {
            }
        } while (n == null);
        return n;
    }

    public static /* synthetic */ AccessibilityNodeInfo findByText$default(CandyAccessibilityService candyAccessibilityService, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return candyAccessibilityService.findByText(str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AccessibilityNodeInfo findByText(String query, String pkg) {
        Intrinsics.checkNotNullParameter(query, "query");
        final String q = StringsKt.trim((CharSequence) query).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(q, "toLowerCase(...)");
        if (q.length() == 0) {
            return null;
        }
        final Ref.ObjectRef partial = new Ref.ObjectRef();
        final Ref.ObjectRef exact = new Ref.ObjectRef();
        for (AccessibilityNodeInfo root : rootsFor(pkg)) {
            walk(root, 0, new Function1() { // from class: com.candy.assistant.CandyAccessibilityService$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(CandyAccessibilityService.findByText$lambda$21(q, exact, partial, (AccessibilityNodeInfo) obj));
                }
            });
            if (exact.element != null) {
                break;
            }
        }
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) exact.element;
        return accessibilityNodeInfo == null ? (AccessibilityNodeInfo) partial.element : accessibilityNodeInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean findByText$lambda$21(String $q, Ref.ObjectRef $exact, Ref.ObjectRef $partial, AccessibilityNodeInfo node) {
        Intrinsics.checkNotNullParameter(node, "node");
        if (node.isPassword()) {
            return true;
        }
        String[] strArr = new String[3];
        CharSequence text = node.getText();
        strArr[0] = text != null ? text.toString() : null;
        CharSequence contentDescription = node.getContentDescription();
        strArr[1] = contentDescription != null ? contentDescription.toString() : null;
        CharSequence hintText = node.getHintText();
        strArr[2] = hintText != null ? hintText.toString() : null;
        List<String> labels = CollectionsKt.listOfNotNull(strArr);
        for (String l : labels) {
            String v = StringsKt.trim((CharSequence) l).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(v, "toLowerCase(...)");
            if (Intrinsics.areEqual(v, $q)) {
                $exact.element = node;
                return false;
            }
            if ($partial.element == null && KtCompat.contains$default((CharSequence) v, (CharSequence) $q, false, 2, (Object) null)) {
                $partial.element = node;
            }
        }
        return true;
    }

    public static /* synthetic */ AccessibilityNodeInfo findEditable$default(CandyAccessibilityService candyAccessibilityService, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return candyAccessibilityService.findEditable(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AccessibilityNodeInfo findEditable(String pkg) {
        List<AccessibilityNodeInfo> listRootsFor = rootsFor(pkg);
        for (AccessibilityNodeInfo root : listRootsFor) {
            try {
                AccessibilityNodeInfo it = root.findFocus(1);
                if (it == null) {
                    continue;
                } else {
                    if (it.isEditable()) {
                        return it;
                    }
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Exception e) {
                Unit unit2 = Unit.INSTANCE;
            }
        }
        final Ref.ObjectRef found = new Ref.ObjectRef();
        for (AccessibilityNodeInfo root2 : listRootsFor) {
            walk(root2, 0, new Function1() { // from class: com.candy.assistant.CandyAccessibilityService$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(CandyAccessibilityService.findEditable$lambda$23(found, (AccessibilityNodeInfo) obj));
                }
            });
            if (found.element != null) {
                break;
            }
        }
        return (AccessibilityNodeInfo) found.element;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean findEditable$lambda$23(Ref.ObjectRef $found, AccessibilityNodeInfo node) {
        Intrinsics.checkNotNullParameter(node, "node");
        if (!node.isEditable() || node.isPassword()) {
            return true;
        }
        $found.element = node;
        return false;
    }

    public static /* synthetic */ List findNodes$default(CandyAccessibilityService candyAccessibilityService, String str, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return candyAccessibilityService.findNodes(str, function1);
    }

    public final List<AccessibilityNodeInfo> findNodes(String pkg, final Function1<? super AccessibilityNodeInfo, Boolean> matcher) {
        Intrinsics.checkNotNullParameter(matcher, "matcher");
        final ArrayList out = new ArrayList();
        for (AccessibilityNodeInfo root : rootsFor(pkg)) {
            walk(root, 0, new Function1() { // from class: com.candy.assistant.CandyAccessibilityService$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(CandyAccessibilityService.findNodes$lambda$24(matcher, out, (AccessibilityNodeInfo) obj));
                }
            });
        }
        return out;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean findNodes$lambda$24(Function1 $matcher, ArrayList $out, AccessibilityNodeInfo node) {
        Intrinsics.checkNotNullParameter(node, "node");
        if (node.isPassword() || !((Boolean) $matcher.invoke(node)).booleanValue()) {
            return true;
        }
        $out.add(node);
        return true;
    }

    public final AccessibilityNodeInfo waitFor(long timeoutMs, Function0<? extends AccessibilityNodeInfo> finder) throws InterruptedException {
        Intrinsics.checkNotNullParameter(finder, "finder");
        long end = System.currentTimeMillis() + timeoutMs;
        while (System.currentTimeMillis() < end) {
            AccessibilityNodeInfo it = finder.invoke();
            if (it != null) {
                return it;
            }
            Thread.sleep(120L);
        }
        return null;
    }

    public final boolean click(AccessibilityNodeInfo node) throws InterruptedException {
        Intrinsics.checkNotNullParameter(node, "node");
        AccessibilityNodeInfo cur = node;
        for (int depth = 0; cur != null && depth < 7; depth++) {
            if (cur.isClickable() && cur.isEnabled() && cur.performAction(16)) {
                return true;
            }
            cur = cur.getParent();
        }
        return tapCenter(node);
    }

    public final boolean tapCenter(AccessibilityNodeInfo node) throws InterruptedException {
        Intrinsics.checkNotNullParameter(node, "node");
        Rect r = new Rect();
        node.getBoundsInScreen(r);
        if (r.isEmpty()) {
            return false;
        }
        Path $this$tapCenter_u24lambda_u2426 = new Path();
        $this$tapCenter_u24lambda_u2426.moveTo(r.exactCenterX(), r.exactCenterY());
        GestureDescription gesture = new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription($this$tapCenter_u24lambda_u2426, 0L, 60L)).build();
        final CountDownLatch latch = new CountDownLatch(1);
        final Ref.BooleanRef done = new Ref.BooleanRef();
        boolean dispatched = dispatchGesture(gesture, new AccessibilityService.GestureResultCallback() { // from class: com.candy.assistant.CandyAccessibilityService$tapCenter$dispatched$1
            @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
            public void onCompleted(GestureDescription gestureDescription) {
                done.element = true;
                latch.countDown();
            }

            @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
            public void onCancelled(GestureDescription gestureDescription) {
                latch.countDown();
            }
        }, null);
        if (!dispatched) {
            return false;
        }
        latch.await(AssistantStateMachine.QUIET_SLEEP_MS, TimeUnit.MILLISECONDS);
        return done.element;
    }

    public final boolean tapAt(float x, float y) throws InterruptedException {
        Path $this$tapAt_u24lambda_u2427 = new Path();
        $this$tapAt_u24lambda_u2427.moveTo(x, y);
        GestureDescription gesture = new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription($this$tapAt_u24lambda_u2427, 0L, 60L)).build();
        final CountDownLatch latch = new CountDownLatch(1);
        final Ref.BooleanRef done = new Ref.BooleanRef();
        boolean dispatched = dispatchGesture(gesture, new AccessibilityService.GestureResultCallback() { // from class: com.candy.assistant.CandyAccessibilityService$tapAt$dispatched$1
            @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
            public void onCompleted(GestureDescription gestureDescription) {
                done.element = true;
                latch.countDown();
            }

            @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
            public void onCancelled(GestureDescription gestureDescription) {
                latch.countDown();
            }
        }, null);
        if (!dispatched) {
            return false;
        }
        latch.await(AssistantStateMachine.QUIET_SLEEP_MS, TimeUnit.MILLISECONDS);
        return done.element;
    }

    public final boolean doubleTapAt(float x, float y) throws InterruptedException {
        GestureDescription.Builder builder = new GestureDescription.Builder();
        Path $this$doubleTapAt_u24lambda_u2428 = new Path();
        $this$doubleTapAt_u24lambda_u2428.moveTo(x, y);
        builder.addStroke(new GestureDescription.StrokeDescription($this$doubleTapAt_u24lambda_u2428, 0L, 40L));
        Path $this$doubleTapAt_u24lambda_u2429 = new Path();
        $this$doubleTapAt_u24lambda_u2429.moveTo(x, y);
        builder.addStroke(new GestureDescription.StrokeDescription($this$doubleTapAt_u24lambda_u2429, 130L, 40L));
        final CountDownLatch latch = new CountDownLatch(1);
        final Ref.BooleanRef done = new Ref.BooleanRef();
        boolean dispatched = dispatchGesture(builder.build(), new AccessibilityService.GestureResultCallback() { // from class: com.candy.assistant.CandyAccessibilityService$doubleTapAt$dispatched$1
            @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
            public void onCompleted(GestureDescription gestureDescription) {
                done.element = true;
                latch.countDown();
            }

            @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
            public void onCancelled(GestureDescription gestureDescription) {
                latch.countDown();
            }
        }, null);
        if (!dispatched) {
            return false;
        }
        latch.await(AssistantStateMachine.QUIET_SLEEP_MS, TimeUnit.MILLISECONDS);
        return done.element;
    }

    public final boolean setText(AccessibilityNodeInfo node, String text) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(text, "text");
        node.performAction(1);
        Bundle args = new Bundle();
        args.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", text);
        return node.performAction(2097152, args);
    }

    public final AccessibilityNodeInfo clickableAncestor(AccessibilityNodeInfo node) {
        Intrinsics.checkNotNullParameter(node, "node");
        AccessibilityNodeInfo cur = node;
        for (int depth = 0; cur != null && depth < 7; depth++) {
            if (cur.isClickable() && cur.isEnabled()) {
                return cur;
            }
            cur = cur.getParent();
        }
        return null;
    }

    public final boolean press(AccessibilityNodeInfo node) throws InterruptedException {
        Intrinsics.checkNotNullParameter(node, "node");
        AccessibilityNodeInfo target = clickableAncestor(node);
        if (target == null) {
            target = node;
        }
        if (target.isVisibleToUser() && tapCenter(target)) {
            return true;
        }
        return click(node);
    }

    private final String normTxt(String t) throws IOException {
        CharSequence $this$filter$iv = t.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue($this$filter$iv, "toLowerCase(...)");
        CharSequence $this$filterTo$iv$iv = $this$filter$iv;
        Appendable destination$iv$iv = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (Character.isLetterOrDigit(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String string = ((StringBuilder) destination$iv$iv).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String currentTextOf(AccessibilityNodeInfo node) {
        try {
            node.refresh();
        } catch (Exception e) {
        }
        if (node.isShowingHintText()) {
            return "";
        }
        CharSequence text = node.getText();
        String string = text != null ? text.toString() : null;
        return string == null ? "" : string;
    }

    private final boolean collapseDouble(AccessibilityNodeInfo node, String text) throws IOException {
        String want = normTxt(text);
        if (want.length() == 0) {
            return true;
        }
        String now = normTxt(currentTextOf(node));
        if (now.length() >= want.length() * 2 && KtCompat.startsWith$default(now, want, false, 2, (Object) null)) {
            if (KtCompat.replace$default(now, want, "", false, 4, (Object) null).length() == 0) {
                Bundle a = new Bundle();
                a.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", text);
                node.performAction(2097152, a);
            }
        }
        return true;
    }

    public final boolean setTextRobust(AccessibilityNodeInfo node, String text) throws IOException {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(text, "text");
        node.performAction(1);
        node.performAction(16);
        Bundle args = new Bundle();
        args.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", text);
        boolean set = node.performAction(2097152, args);
        if (set) {
            String now = currentTextOf(node);
            int tries = 0;
            while (true) {
                if (now.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z || tries >= 4) {
                    break;
                }
                try {
                    Thread.sleep(80L);
                    now = currentTextOf(node);
                    tries++;
                } catch (InterruptedException e) {
                }
            }
            if (now.length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                return collapseDouble(node, text);
            }
        }
        try {
            Object systemService = getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ClipboardManager cm = (ClipboardManager) systemService;
            cm.setPrimaryClip(ClipData.newPlainText("mira", text));
            node.performAction(1);
            Bundle sel = new Bundle();
            sel.putInt("ACTION_ARGUMENT_SELECTION_START_INT", 0);
            sel.putInt("ACTION_ARGUMENT_SELECTION_END_INT", currentTextOf(node).length());
            node.performAction(131072, sel);
            boolean pasted = node.performAction(32768);
            try {
                Thread.sleep(120L);
            } catch (InterruptedException e2) {
            }
            if (pasted) {
                collapseDouble(node, text);
            }
            if (pasted || set) {
                return true;
            }
            return false;
        } catch (Exception e3) {
            return set;
        }
    }

    public static /* synthetic */ boolean commitTextViaIme$default(CandyAccessibilityService candyAccessibilityService, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return candyAccessibilityService.commitTextViaIme(str, z);
    }

    public final boolean commitTextViaIme(String text, boolean replaceExisting) {
        InputMethod.AccessibilityInputConnection ic;
        Intrinsics.checkNotNullParameter(text, "text");
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        try {
            InputMethod inputMethod = getInputMethod();
            if (inputMethod != null && (ic = inputMethod.getCurrentInputConnection()) != null) {
                if (replaceExisting) {
                    ic.deleteSurroundingText(200, 200);
                }
                ic.commitText(text, 1, null);
                return true;
            }
            return false;
        } catch (Throwable th) {
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final AccessibilityNodeInfo findEditorLike() {
        final Ref.ObjectRef found = new Ref.ObjectRef();
        for (AccessibilityNodeInfo root : rootsFor(null)) {
            walk(root, 0, new Function1() { // from class: com.candy.assistant.CandyAccessibilityService$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(CandyAccessibilityService.findEditorLike$lambda$35(found, (AccessibilityNodeInfo) obj));
                }
            });
            if (found.element != null) {
                break;
            }
        }
        return (AccessibilityNodeInfo) found.element;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean findEditorLike$lambda$35(Ref.ObjectRef $found, AccessibilityNodeInfo node) {
        Intrinsics.checkNotNullParameter(node, "node");
        CharSequence className = node.getClassName();
        String cn = className != null ? className.toString() : null;
        if (cn == null) {
            cn = "";
        }
        if (node.isPassword() || !node.isVisibleToUser()) {
            return true;
        }
        if (!StringsKt.contains((CharSequence) cn, (CharSequence) "EditText", true) && !StringsKt.contains((CharSequence) cn, (CharSequence) "Editor", true)) {
            return true;
        }
        $found.element = node;
        return false;
    }

    public final boolean typeText(String text) throws IOException {
        Intrinsics.checkNotNullParameter(text, "text");
        AccessibilityNodeInfo field = findEditable$default(this, null, 1, null);
        if (field == null && (field = findEditorLike()) == null) {
            return false;
        }
        if (Intrinsics.areEqual(normTxt(currentTextOf(field)), normTxt(text))) {
            if (normTxt(text).length() > 0) {
                return true;
            }
        }
        return setTextRobust(field, text);
    }

    public final boolean scroll(String direction) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        String lowerCase = direction.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String dir = StringsKt.trim((CharSequence) lowerCase).toString();
        String strCurrentPackage = currentPackage();
        if (strCurrentPackage == null) {
            strCurrentPackage = "";
        }
        String pkg = strCurrentPackage;
        boolean shortVideo = KtCompat.contains$default((CharSequence) pkg, (CharSequence) "instagram", false, 2, (Object) null) || KtCompat.contains$default((CharSequence) pkg, (CharSequence) "youtube", false, 2, (Object) null) || KtCompat.contains$default((CharSequence) pkg, (CharSequence) "facebook", false, 2, (Object) null) || KtCompat.contains$default((CharSequence) pkg, (CharSequence) "musically", false, 2, (Object) null) || KtCompat.contains$default((CharSequence) pkg, (CharSequence) "tiktok", false, 2, (Object) null) || KtCompat.contains$default((CharSequence) pkg, (CharSequence) "snapchat", false, 2, (Object) null) || KtCompat.contains$default((CharSequence) pkg, (CharSequence) "reel", false, 2, (Object) null) || KtCompat.contains$default((CharSequence) pkg, (CharSequence) "shorts", false, 2, (Object) null) || screenHasShortsUi();
        if (!shortVideo) {
            if (swipeScroll$default(this, dir, false, 0.0f, 0.0f, 0.0f, 30, null)) {
                return true;
            }
            return nodeScroll(dir);
        }
        Set<String> setScreenTexts = screenTexts();
        if (setScreenTexts.size() < 2) {
            boolean ok = swipeScroll(dir, true, 0.78f, 0.22f, 0.5f);
            if (ok) {
                return true;
            }
            return nodeScroll(dir);
        }
        List<Triple> tries = CollectionsKt.listOf(new Triple[]{new Triple(true, TuplesKt.to(Float.valueOf(0.75f), Float.valueOf(0.25f)), Float.valueOf(0.5f)), new Triple(true, TuplesKt.to(Float.valueOf(0.85f), Float.valueOf(0.18f)), Float.valueOf(0.35f)), null, new Triple(false, TuplesKt.to(Float.valueOf(0.8f), Float.valueOf(0.3f)), Float.valueOf(0.62f))});
        for (Triple t : tries) {
            if (t == null) {
                nodeScroll(dir);
            } else {
                swipeScroll(dir, ((Boolean) t.getFirst()).booleanValue(), ((Number) ((Pair) t.getSecond()).getFirst()).floatValue(), ((Number) ((Pair) t.getSecond()).getSecond()).floatValue(), ((Number) t.getThird()).floatValue());
            }
            try {
                Thread.sleep(650L);
            } catch (InterruptedException e) {
            }
            if (textsChanged(setScreenTexts, screenTexts())) {
                return true;
            }
        }
        return false;
    }

    private final boolean screenHasShortsUi() {
        AccessibilityNodeInfo root = frontAppRoot();
        if (root == null) {
            return false;
        }
        final Ref.BooleanRef hit = new Ref.BooleanRef();
        walk(root, 0, new Function1() { // from class: com.candy.assistant.CandyAccessibilityService$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CandyAccessibilityService.screenHasShortsUi$lambda$36(hit, (AccessibilityNodeInfo) obj));
            }
        });
        return hit.element;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean screenHasShortsUi$lambda$36(Ref.BooleanRef $hit, AccessibilityNodeInfo n) {
        String id;
        Intrinsics.checkNotNullParameter(n, "n");
        String viewIdResourceName = n.getViewIdResourceName();
        if (viewIdResourceName != null) {
            id = viewIdResourceName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(id, "toLowerCase(...)");
        } else {
            id = null;
        }
        if (id == null) {
            id = "";
        }
        if ((id.length() > 0) && n.isVisibleToUser() && (KtCompat.contains$default((CharSequence) id, (CharSequence) "reel", false, 2, (Object) null) || KtCompat.contains$default((CharSequence) id, (CharSequence) "shorts", false, 2, (Object) null) || KtCompat.contains$default((CharSequence) id, (CharSequence) "clips_viewer", false, 2, (Object) null) || KtCompat.contains$default((CharSequence) id, (CharSequence) "clips_video", false, 2, (Object) null))) {
            $hit.element = true;
        }
        return !$hit.element;
    }

    private final Set<String> screenTexts() {
        AccessibilityNodeInfo root = frontAppRoot();
        if (root == null) {
            return SetsKt.emptySet();
        }
        final HashSet out = new HashSet();
        walk(root, 0, new Function1() { // from class: com.candy.assistant.CandyAccessibilityService$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CandyAccessibilityService.screenTexts$lambda$38(out, (AccessibilityNodeInfo) obj));
            }
        });
        return out;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean screenTexts$lambda$38(HashSet $out, AccessibilityNodeInfo n) {
        boolean z;
        String string;
        Intrinsics.checkNotNullParameter(n, "n");
        if (n.isVisibleToUser() && !n.isPassword()) {
            CharSequence text = n.getText();
            if (text == null) {
                text = n.getContentDescription();
            }
            String t = (text == null || (string = text.toString()) == null) ? null : StringsKt.trim((CharSequence) string).toString();
            if (t == null) {
                t = "";
            }
            String masked = StringsKt.take(new Regex("[0-9][0-9.,:]*[KkMmBb]?").replace(t, "#"), 80);
            if (masked.length() >= 4) {
                String $this$any$iv = masked;
                int i = 0;
                while (true) {
                    if (i < $this$any$iv.length()) {
                        char element$iv = $this$any$iv.charAt(i);
                        if (Character.isLetter(element$iv)) {
                            z = true;
                            break;
                        }
                        i++;
                    } else {
                        z = false;
                        break;
                    }
                }
                if (z) {
                    $out.add(masked);
                }
            }
        }
        return $out.size() < 120;
    }

    private final boolean textsChanged(Set<String> a, Set<String> b) {
        if (a.isEmpty() && b.isEmpty()) {
            return false;
        }
        int diff = SetsKt.minus((Set) a, (Iterable) b).size() + SetsKt.minus((Set) b, (Iterable) a).size();
        return diff >= 2 || (diff >= 1 && Math.min(a.size(), b.size()) <= 6);
    }

    static /* synthetic */ boolean swipeScroll$default(CandyAccessibilityService candyAccessibilityService, String str, boolean z, float f, float f2, float f3, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i & 4) != 0) {
            f = 0.72f;
        }
        float f4 = f;
        if ((i & 8) != 0) {
            f2 = 0.3f;
        }
        float f5 = f2;
        if ((i & 16) != 0) {
            f3 = 0.5f;
        }
        return candyAccessibilityService.swipeScroll(str, z2, f4, f5, f3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final boolean swipeScroll(String dir, boolean fast, float near, float far, float xFrac) {
        float sx;
        float ey;
        float ey2;
        float ex;
        try {
            Rect b = realScreenBounds();
            float w = b.width();
            float h = b.height();
            if (w > 0.0f && h > 0.0f) {
                float cx = (w * xFrac) + b.left;
                float cy = (h / 2.0f) + b.top;
                switch (dir.hashCode()) {
                    case 3739:
                        if (dir.equals("up")) {
                            sx = cx;
                            float sy = b.top + (h * far);
                            ey = b.top + (h * near);
                            ey2 = cx;
                            ex = sy;
                        } else {
                            sx = cx;
                            float sy2 = b.top + (h * near);
                            float ey3 = b.top + (h * far);
                            ey = ey3;
                            ey2 = cx;
                            ex = sy2;
                        }
                        break;
                    case 3317767:
                        if (dir.equals("left")) {
                            sx = b.left + (0.25f * w);
                            float ex2 = b.left + (0.75f * w);
                            ey = cy;
                            ey2 = ex2;
                            ex = cy;
                        } else {
                            sx = cx;
                            float sy3 = b.top + (h * near);
                            float ey4 = b.top + (h * far);
                            ey = ey4;
                            ey2 = cx;
                            ex = sy3;
                        }
                        break;
                    case 108511772:
                        if (dir.equals("right")) {
                            sx = b.left + (0.75f * w);
                            float ex3 = b.left + (0.25f * w);
                            ey = cy;
                            ey2 = ex3;
                            ex = cy;
                        } else {
                            sx = cx;
                            float sy4 = b.top + (h * near);
                            float ey5 = b.top + (h * far);
                            ey = ey5;
                            ey2 = cx;
                            ex = sy4;
                        }
                        break;
                    default:
                        sx = cx;
                        float sy5 = b.top + (h * near);
                        float ey6 = b.top + (h * far);
                        ey = ey6;
                        ey2 = cx;
                        ex = sy5;
                        break;
                }
                Path $this$swipeScroll_u24lambda_u2439 = new Path();
                $this$swipeScroll_u24lambda_u2439.moveTo(sx, ex);
                $this$swipeScroll_u24lambda_u2439.lineTo(ey2, ey);
                long duration = fast ? 150L : 380L;
                GestureDescription gesture = new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription($this$swipeScroll_u24lambda_u2439, 0L, duration)).build();
                final CountDownLatch done = new CountDownLatch(1);
                final AtomicBoolean completed = new AtomicBoolean(false);
                boolean accepted = dispatchGesture(gesture, new AccessibilityService.GestureResultCallback() { // from class: com.candy.assistant.CandyAccessibilityService$swipeScroll$accepted$1
                    @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
                    public void onCompleted(GestureDescription gestureDescription) {
                        completed.set(true);
                        done.countDown();
                    }

                    @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
                    public void onCancelled(GestureDescription gestureDescription) {
                        done.countDown();
                    }
                }, null);
                if (!accepted) {
                    return false;
                }
                try {
                    done.await(duration + 1200, TimeUnit.MILLISECONDS);
                    if (completed.get()) {
                        try {
                            Thread.sleep(550L);
                        } catch (InterruptedException e) {
                        }
                    }
                    return completed.get();
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    return false;
                }
            }
            return false;
        } catch (Throwable th) {
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean nodeScroll(String dir) {
        int action;
        AccessibilityNodeInfo root = frontAppRoot();
        if (root == null) {
            return false;
        }
        final Ref.ObjectRef target = new Ref.ObjectRef();
        final Ref.LongRef bestArea = new Ref.LongRef();
        walk(root, 0, new Function1() { // from class: com.candy.assistant.CandyAccessibilityService$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CandyAccessibilityService.nodeScroll$lambda$40(bestArea, target, (AccessibilityNodeInfo) obj));
            }
        });
        AccessibilityNodeInfo node = (AccessibilityNodeInfo) target.element;
        if (node == null) {
            return false;
        }
        if (Intrinsics.areEqual(dir, "up") || Intrinsics.areEqual(dir, "left")) {
            action = 8192;
        } else {
            action = 4096;
        }
        return node.performAction(action);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean nodeScroll$lambda$40(Ref.LongRef $bestArea, Ref.ObjectRef $target, AccessibilityNodeInfo node) {
        Intrinsics.checkNotNullParameter(node, "node");
        if (node.isScrollable() && node.isVisibleToUser()) {
            Rect r = new Rect();
            node.getBoundsInScreen(r);
            long area = ((long) r.width()) * ((long) r.height());
            if (area > $bestArea.element) {
                $bestArea.element = area;
                $target.element = node;
                return true;
            }
            return true;
        }
        return true;
    }

    public static /* synthetic */ String readScreen$default(CandyAccessibilityService candyAccessibilityService, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1500;
        }
        return candyAccessibilityService.readScreen(i);
    }

    public final String readScreen(final int maxChars) {
        AccessibilityNodeInfo root = frontAppRoot();
        if (root == null) {
            return "";
        }
        final LinkedHashSet seen = new LinkedHashSet();
        final Ref.IntRef total = new Ref.IntRef();
        walk(root, 0, new Function1() { // from class: com.candy.assistant.CandyAccessibilityService$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CandyAccessibilityService.readScreen$lambda$41(seen, total, maxChars, (AccessibilityNodeInfo) obj));
            }
        });
        return StringsKt.take(KtCompat.joinToString$default(seen, " | ", null, null, 0, null, null, 62, null), maxChars);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean readScreen$lambda$41(LinkedHashSet $seen, Ref.IntRef $total, int $maxChars, AccessibilityNodeInfo node) {
        String string;
        Intrinsics.checkNotNullParameter(node, "node");
        if (node.isPassword()) {
            return true;
        }
        CharSequence text = node.getText();
        if (text == null) {
            text = node.getContentDescription();
        }
        String t = (text == null || (string = text.toString()) == null) ? null : StringsKt.trim((CharSequence) string).toString();
        if (t == null) {
            t = "";
        }
        if ((t.length() > 0) && $seen.add(t)) {
            $total.element += t.length() + 3;
        }
        return $total.element < $maxChars;
    }

    public static /* synthetic */ void forEachNode$default(CandyAccessibilityService candyAccessibilityService, String str, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        candyAccessibilityService.forEachNode(str, function1);
    }

    public final void forEachNode(String pkg, Function1<? super AccessibilityNodeInfo, Boolean> visit) {
        Intrinsics.checkNotNullParameter(visit, "visit");
        for (AccessibilityNodeInfo root : rootsFor(pkg)) {
            if (!walk(root, 0, visit)) {
                return;
            }
        }
    }

    public static /* synthetic */ byte[] takeScreenshotJpeg$default(CandyAccessibilityService candyAccessibilityService, int i, long j, int i2, int i3, Object obj) throws InterruptedException {
        if ((i3 & 1) != 0) {
            i = Segment.SHARE_MINIMUM;
        }
        if ((i3 & 2) != 0) {
            j = AssistantStateMachine.STOP_TIMEOUT_MS;
        }
        if ((i3 & 4) != 0) {
            i2 = 72;
        }
        return candyAccessibilityService.takeScreenshotJpeg(i, j, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final byte[] takeScreenshotJpeg(final int maxDim, long timeoutMs, final int quality) throws InterruptedException {
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        final CountDownLatch latch = new CountDownLatch(1);
        final Ref.ObjectRef out = new Ref.ObjectRef();
        try {
            takeScreenshot(0, getMainExecutor(), new AccessibilityService.TakeScreenshotCallback() { // from class: com.candy.assistant.CandyAccessibilityService.takeScreenshotJpeg.1
                /* JADX WARN: Type inference failed for: r7v2, types: [T, byte[]] */
                @Override // android.accessibilityservice.AccessibilityService.TakeScreenshotCallback
                public void onSuccess(AccessibilityService.ScreenshotResult result) {
                    Bitmap small;
                    Intrinsics.checkNotNullParameter(result, "result");
                    try {
                        HardwareBuffer hw = result.getHardwareBuffer();
                        Intrinsics.checkNotNullExpressionValue(hw, "getHardwareBuffer(...)");
                        Bitmap hwBmp = Bitmap.wrapHardwareBuffer(hw, result.getColorSpace());
                        Bitmap soft = hwBmp != null ? hwBmp.copy(Bitmap.Config.ARGB_8888, false) : null;
                        if (hwBmp != null) {
                            hwBmp.recycle();
                        }
                        try {
                            hw.close();
                        } catch (Exception e) {
                        }
                        if (soft != null) {
                            float scale = maxDim / Math.max(soft.getWidth(), soft.getHeight());
                            if (scale < 1.0f) {
                                small = Bitmap.createScaledBitmap(soft, RangesKt.coerceAtLeast((int) (soft.getWidth() * scale), 1), RangesKt.coerceAtLeast((int) (soft.getHeight() * scale), 1), true);
                            } else {
                                small = soft;
                            }
                            Intrinsics.checkNotNull(small);
                            ByteArrayOutputStream bos = new ByteArrayOutputStream();
                            small.compress(Bitmap.CompressFormat.JPEG, RangesKt.coerceIn(quality, 30, 95), bos);
                            out.element = bos.toByteArray();
                            if (small != soft) {
                                small.recycle();
                            }
                            soft.recycle();
                        }
                    } catch (Throwable th) {
                    }
                    latch.countDown();
                }

                @Override // android.accessibilityservice.AccessibilityService.TakeScreenshotCallback
                public void onFailure(int errorCode) {
                    latch.countDown();
                }
            });
            latch.await(timeoutMs, TimeUnit.MILLISECONDS);
            return (byte[]) out.element;
        } catch (Throwable th) {
            return null;
        }
    }

    public static /* synthetic */ Bitmap takeScreenshotBitmap$default(CandyAccessibilityService candyAccessibilityService, long j, int i, Object obj) throws InterruptedException {
        if ((i & 1) != 0) {
            j = AssistantStateMachine.STOP_TIMEOUT_MS;
        }
        return candyAccessibilityService.takeScreenshotBitmap(j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Bitmap takeScreenshotBitmap(long timeoutMs) throws InterruptedException {
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        final CountDownLatch latch = new CountDownLatch(1);
        final Ref.ObjectRef out = new Ref.ObjectRef();
        try {
            takeScreenshot(0, getMainExecutor(), new AccessibilityService.TakeScreenshotCallback() { // from class: com.candy.assistant.CandyAccessibilityService.takeScreenshotBitmap.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.accessibilityservice.AccessibilityService.TakeScreenshotCallback
                public void onSuccess(AccessibilityService.ScreenshotResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    try {
                        HardwareBuffer hardwareBuffer = result.getHardwareBuffer();
                        Intrinsics.checkNotNullExpressionValue(hardwareBuffer, "getHardwareBuffer(...)");
                        Bitmap bitmapWrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBuffer, result.getColorSpace());
                        out.element = bitmapWrapHardwareBuffer != null ? bitmapWrapHardwareBuffer.copy(Bitmap.Config.ARGB_8888, false) : 0;
                        if (bitmapWrapHardwareBuffer != null) {
                            bitmapWrapHardwareBuffer.recycle();
                        }
                        try {
                            hardwareBuffer.close();
                        } catch (Exception e) {
                        }
                    } catch (Throwable th) {
                    }
                    latch.countDown();
                }

                @Override // android.accessibilityservice.AccessibilityService.TakeScreenshotCallback
                public void onFailure(int errorCode) {
                    latch.countDown();
                }
            });
            latch.await(timeoutMs, TimeUnit.MILLISECONDS);
            return (Bitmap) out.element;
        } catch (Throwable th) {
            return null;
        }
    }

    private final boolean walk(AccessibilityNodeInfo node, int depth, Function1<? super AccessibilityNodeInfo, Boolean> visit) {
        AccessibilityNodeInfo child;
        if (depth > 60) {
            return true;
        }
        if (!visit.invoke(node).booleanValue()) {
            return false;
        }
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            try {
                child = node.getChild(i);
            } catch (Exception e) {
                child = null;
            }
            if (child != null && !walk(child, depth + 1, visit)) {
                return false;
            }
        }
        return true;
    }
}

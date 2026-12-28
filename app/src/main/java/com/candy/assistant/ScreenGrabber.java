package com.candy.assistant;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.vosk.BuildConfig;

/* JADX INFO: compiled from: ScreenGrabber.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J$\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0014\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\rH\u0002J,\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\r2\b\b\u0002\u0010\u001c\u001a\u00020\u001aJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\n\u001a\u00020\u000bJ\u001a\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0 2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010!\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\"\u001a\u00020\rJ\u0006\u0010#\u001a\u00020\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/candy/assistant/ScreenGrabber;", "", "<init>", "()V", "deniedMsg", "", "denied", "", "msg", "ensureReady", "ctx", "Landroid/content/Context;", "waitMs", "", "forceProjection", "", "IDLE_RELEASE_MS", "lastUse", "idleHandler", "Landroid/os/Handler;", "releaseSoon", "freshProjection", "ms", "jpeg", "", "maxDim", "", "timeoutMs", "quality", "bitmap", "Landroid/graphics/Bitmap;", "realSize", "Lkotlin/Pair;", BuildConfig.BUILD_TYPE, "idleMs", "touch", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class ScreenGrabber {
    private static final long IDLE_RELEASE_MS = 600000;
    private static volatile String deniedMsg;
    private static volatile long lastUse;
    public static final ScreenGrabber INSTANCE = new ScreenGrabber();
    private static final Handler idleHandler = new Handler(Looper.getMainLooper());

    private ScreenGrabber() {
    }

    public final void denied(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        deniedMsg = msg;
    }

    public static /* synthetic */ String ensureReady$default(ScreenGrabber screenGrabber, Context context, long j, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            j = ConfirmationGate.TIMEOUT_MS;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return screenGrabber.ensureReady(context, j, z);
    }

    public final String ensureReady(Context ctx, long waitMs, boolean forceProjection) {
        CandyAccessibilityService starter;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        CandyAccessibilityService.INSTANCE.setAppCtxForHeal(ctx.getApplicationContext());
        if (!forceProjection && Build.VERSION.SDK_INT >= 30 && CandyAccessibilityService.INSTANCE.getInstance() == null) {
            CandyAccessibilityService.INSTANCE.selfHeal(ctx);
        }
        if (!forceProjection && Build.VERSION.SDK_INT >= 30 && CandyAccessibilityService.INSTANCE.getInstance() != null) {
            return null;
        }
        lastUse = System.currentTimeMillis();
        if (ScreenCaptureService.INSTANCE.getActive()) {
            return null;
        }
        deniedMsg = null;
        ScreenCaptureService.INSTANCE.setFailure(null);
        Context app = ctx.getApplicationContext();
        try {
            Intent i = new Intent(app, (Class<?>) ScreenCaptureActivity.class).addFlags(268435456);
            Intrinsics.checkNotNullExpressionValue(i, "addFlags(...)");
            CandyAccessibilityService companion = CandyAccessibilityService.INSTANCE.getInstance();
            if (companion != null) {
                starter = companion;
            } else {
                Intrinsics.checkNotNull(app);
                starter = app;
            }
            starter.startActivity(i);
            long end = System.currentTimeMillis() + waitMs;
            while (System.currentTimeMillis() < end) {
                if (ScreenCaptureService.INSTANCE.getActive()) {
                    return null;
                }
                String it = deniedMsg;
                if (it != null) {
                    return it;
                }
                String it2 = ScreenCaptureService.INSTANCE.getFailure();
                if (it2 != null) {
                    return it2;
                }
                try {
                    Thread.sleep(250L);
                } catch (InterruptedException e) {
                    return "Screen share ka popup time par allow nahi hua. User se kaho popup aane par 'Start now' dabaye aur dobara bole.";
                }
            }
            return "Screen share ka popup time par allow nahi hua. User se kaho popup aane par 'Start now' dabaye aur dobara bole.";
        } catch (Exception e2) {
            return "Screen share ka popup khul nahi paya. Candy app ek baar kholkar wahin se command bolo (ya Settings me Candy ko 'Display pop-up windows' allow karo).";
        }
    }

    public final void releaseSoon(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        final Context app = ctx.getApplicationContext();
        idleHandler.removeCallbacksAndMessages(null);
        idleHandler.postDelayed(new Runnable() { // from class: com.candy.assistant.ScreenGrabber.releaseSoon.1
            @Override // java.lang.Runnable
            public void run() {
                if (ScreenCaptureService.INSTANCE.getActive()) {
                    long idle = System.currentTimeMillis() - ScreenGrabber.lastUse;
                    if (GameCommentary.INSTANCE.getActive() || idle < ScreenGrabber.IDLE_RELEASE_MS) {
                        ScreenGrabber.idleHandler.postDelayed(this, AssistantStateMachine.EVENT_AFTER_USER_OFF_MS);
                        return;
                    }
                    ScreenCaptureService.Companion companion = ScreenCaptureService.INSTANCE;
                    Context context = app;
                    Intrinsics.checkNotNull(context);
                    companion.stop(context);
                }
            }
        }, IDLE_RELEASE_MS);
    }

    private final void freshProjection(long ms) {
        long start = SystemClock.elapsedRealtime();
        ScreenCaptureService.Companion.want$default(ScreenCaptureService.INSTANCE, 0L, 1, null);
        while (SystemClock.elapsedRealtime() - start < ms && ScreenCaptureService.INSTANCE.getLastFrameAt() < start) {
            try {
                Thread.sleep(40L);
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    public static /* synthetic */ byte[] jpeg$default(ScreenGrabber screenGrabber, Context context, int i, long j, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            j = AssistantStateMachine.STOP_TIMEOUT_MS;
        }
        long j2 = j;
        if ((i3 & 8) != 0) {
            i2 = 72;
        }
        return screenGrabber.jpeg(context, i, j2, i2);
    }

    public final byte[] jpeg(Context ctx, int maxDim, long timeoutMs, int quality) {
        CandyAccessibilityService companion;
        byte[] it;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        lastUse = System.currentTimeMillis();
        if (ScreenCaptureService.INSTANCE.getActive()) {
            freshProjection(350L);
            byte[] it2 = ScreenCaptureService.INSTANCE.latestJpeg(maxDim, quality);
            if (it2 != null) {
                return it2;
            }
        }
        if (Build.VERSION.SDK_INT >= 30 && (companion = CandyAccessibilityService.INSTANCE.getInstance()) != null && (it = companion.takeScreenshotJpeg(maxDim, timeoutMs, quality)) != null) {
            return it;
        }
        return ScreenCaptureService.INSTANCE.latestJpeg(maxDim, quality);
    }

    public final Bitmap bitmap(Context ctx) {
        CandyAccessibilityService companion;
        Bitmap it;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        lastUse = System.currentTimeMillis();
        if (ScreenCaptureService.INSTANCE.getActive()) {
            freshProjection(350L);
            Bitmap it2 = ScreenCaptureService.INSTANCE.latestBitmapCopy();
            if (it2 != null) {
                return it2;
            }
        }
        if (Build.VERSION.SDK_INT >= 30 && (companion = CandyAccessibilityService.INSTANCE.getInstance()) != null && (it = CandyAccessibilityService.takeScreenshotBitmap$default(companion, 0L, 1, null)) != null) {
            return it;
        }
        return ScreenCaptureService.INSTANCE.latestBitmapCopy();
    }

    public final Pair<Integer, Integer> realSize(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ScreenCaptureService.Companion companion = ScreenCaptureService.INSTANCE;
        Context applicationContext = ctx.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Triple<Integer, Integer, Integer> tripleRealSize = companion.realSize(applicationContext);
        int w = tripleRealSize.component1().intValue();
        int h = tripleRealSize.component2().intValue();
        return TuplesKt.to(Integer.valueOf(w), Integer.valueOf(h));
    }

    public final void release(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            idleHandler.removeCallbacksAndMessages(null);
        } catch (Throwable th) {
        }
        ScreenCaptureService.INSTANCE.stop(ctx);
    }

    public final long idleMs() {
        return System.currentTimeMillis() - lastUse;
    }

    public final void touch() {
        lastUse = System.currentTimeMillis();
    }
}

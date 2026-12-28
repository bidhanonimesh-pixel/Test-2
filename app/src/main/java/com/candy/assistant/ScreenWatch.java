package com.candy.assistant;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ScreenWatch.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000M\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\b\u0003*\u0001$\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\u0017J\u0006\u0010!\u001a\u00020\u001dJ\b\u0010\"\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0004\n\u0002\u0010%¨\u0006&"}, d2 = {"Lcom/candy/assistant/ScreenWatch;", "", "<init>", "()V", "IDLE_MS", "", "FRAME_MS", "DIM_MAX", "", "DIM_MIN", "DECLINE_COOLDOWN_MS", "value", "", "active", "getActive", "()Z", "lastLookAt", "declinedUntil", "thread", "Landroid/os/HandlerThread;", "handler", "Landroid/os/Handler;", "appCtx", "Landroid/content/Context;", "dim", "quality", "lastSentFrame", "lastVisualHash", "touch", "", "start", "", "ctx", "stop", "currentVisualHash", "tick", "com/candy/assistant/ScreenWatch$tick$1", "Lcom/candy/assistant/ScreenWatch$tick$1;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class ScreenWatch {
    private static final long DECLINE_COOLDOWN_MS = 300000;
    private static final int DIM_MIN = 448;
    private static final long FRAME_MS = 500;
    private static final long IDLE_MS = 300000;
    private static volatile boolean active;
    private static Context appCtx;
    private static volatile long declinedUntil;
    private static Handler handler;
    private static volatile long lastLookAt;
    private static long lastSentFrame;
    private static HandlerThread thread;
    public static final ScreenWatch INSTANCE = new ScreenWatch();
    private static final int DIM_MAX = 768;
    private static int dim = DIM_MAX;
    private static int quality = 62;
    private static long lastVisualHash = Long.MIN_VALUE;
    private static final ScreenWatch$tick$1 tick = new Runnable() { // from class: com.candy.assistant.ScreenWatch$tick$1
        @Override // java.lang.Runnable
        public void run() {
            byte[] jpeg;
            Handler h = ScreenWatch.handler;
            if (h != null && ScreenWatch.INSTANCE.getActive()) {
                CandyLiveClient client = CandyLiveClient.INSTANCE.getShared();
                boolean canStream = true;
                boolean idle = SystemClock.elapsedRealtime() - ScreenWatch.lastLookAt > 300000;
                if (client == null || !client.getUserWantsRunning() || idle || GameCommentary.INSTANCE.getActive() || !ScreenCaptureService.INSTANCE.getActive()) {
                    ScreenWatch.INSTANCE.stop();
                    return;
                }
                try {
                    ScreenCaptureService.INSTANCE.want(AssistantStateMachine.QUIET_MS);
                    long frameAt = ScreenCaptureService.INSTANCE.getLastFrameAt();
                    long visualHash = ScreenWatch.INSTANCE.currentVisualHash();
                    if (client.isEngine25() || client.sendQueueBytes() >= 6000 || client.userSpokeWithin(900L)) {
                        canStream = false;
                    }
                    if (client.isReady() && canStream && frameAt != ScreenWatch.lastSentFrame && visualHash != Long.MIN_VALUE && visualHash != ScreenWatch.lastVisualHash && (jpeg = ScreenCaptureService.INSTANCE.latestJpeg(ScreenWatch.dim, ScreenWatch.quality)) != null) {
                        boolean sent = client.sendVideoFrame(jpeg);
                        if (sent) {
                            ScreenWatch screenWatch = ScreenWatch.INSTANCE;
                            ScreenWatch.lastSentFrame = frameAt;
                            ScreenWatch screenWatch2 = ScreenWatch.INSTANCE;
                            ScreenWatch.lastVisualHash = visualHash;
                            if (ScreenWatch.dim < 768) {
                                ScreenWatch screenWatch3 = ScreenWatch.INSTANCE;
                                ScreenWatch.dim = RangesKt.coerceAtMost(ScreenWatch.dim + 32, 768);
                                ScreenWatch screenWatch4 = ScreenWatch.INSTANCE;
                                ScreenWatch.quality = RangesKt.coerceAtMost(ScreenWatch.quality + 2, 62);
                            }
                        } else {
                            ScreenWatch screenWatch5 = ScreenWatch.INSTANCE;
                            ScreenWatch.dim = RangesKt.coerceAtLeast(ScreenWatch.dim - 64, 448);
                            ScreenWatch screenWatch6 = ScreenWatch.INSTANCE;
                            ScreenWatch.quality = RangesKt.coerceAtLeast(ScreenWatch.quality - 4, 46);
                        }
                    }
                } catch (Throwable th) {
                }
                if (ScreenWatch.INSTANCE.getActive()) {
                    h.postDelayed(this, 500L);
                }
            }
        }
    };

    private ScreenWatch() {
    }

    public final boolean getActive() {
        return active;
    }

    public final void touch() {
        lastLookAt = SystemClock.elapsedRealtime();
    }

    public final String start(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        touch();
        if (GameCommentary.INSTANCE.getActive() || active) {
            return null;
        }
        if (SystemClock.elapsedRealtime() < declinedUntil) {
            return "Screen share allow nahi hua tha.";
        }
        Context app = ctx.getApplicationContext();
        ScreenGrabber screenGrabber = ScreenGrabber.INSTANCE;
        Intrinsics.checkNotNull(app);
        String why = ScreenGrabber.ensureReady$default(screenGrabber, app, 0L, true, 2, null);
        if (why != null) {
            declinedUntil = SystemClock.elapsedRealtime() + 300000;
            return why;
        }
        synchronized (this) {
            if (active) {
                return null;
            }
            appCtx = app;
            dim = DIM_MAX;
            quality = 62;
            lastSentFrame = 0L;
            lastVisualHash = Long.MIN_VALUE;
            active = true;
            HandlerThread t = new HandlerThread("candy-watch");
            t.start();
            thread = t;
            Handler it = new Handler(t.getLooper());
            it.postDelayed(tick, FRAME_MS);
            handler = it;
            Unit unit = Unit.INSTANCE;
            return null;
        }
    }

    public final synchronized void stop() {
        if (active) {
            active = false;
            Handler handler2 = handler;
            if (handler2 != null) {
                handler2.removeCallbacksAndMessages(null);
            }
            handler = null;
            HandlerThread handlerThread = thread;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
            thread = null;
            Context it = appCtx;
            if (it != null && !GameCommentary.INSTANCE.getActive()) {
                ScreenGrabber.INSTANCE.releaseSoon(it);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long currentVisualHash() {
        Bitmap source = ScreenCaptureService.INSTANCE.latestBitmapCopy();
        if (source == null) {
            return Long.MIN_VALUE;
        }
        Bitmap tiny = null;
        try {
            tiny = Bitmap.createScaledBitmap(source, 24, 24, false);
            long hash = 1125899906842597L;
            for (int y = 0; y < 24; y++) {
                for (int x = 0; x < 24; x++) {
                    int c = tiny.getPixel(x, y);
                    int coarse = ((Color.red(c) >> 4) << 8) | ((Color.green(c) >> 4) << 4) | (Color.blue(c) >> 4);
                    hash = (31 * hash) + ((long) coarse);
                }
            }
            if (tiny != null) {
                try {
                    tiny.recycle();
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    Unit unit2 = Unit.INSTANCE;
                }
            }
            try {
                source.recycle();
            } catch (Throwable th2) {
            }
            return hash;
        } catch (Throwable th3) {
            if (tiny != null) {
                try {
                    tiny.recycle();
                    Unit unit3 = Unit.INSTANCE;
                } catch (Throwable th4) {
                    Unit unit4 = Unit.INSTANCE;
                }
            }
            try {
                source.recycle();
            } catch (Throwable th5) {
            }
            return Long.MIN_VALUE;
        }
    }
}

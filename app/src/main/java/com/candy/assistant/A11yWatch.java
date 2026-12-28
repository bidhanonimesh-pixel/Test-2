package com.candy.assistant;

import android.os.SystemClock;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: A11yWatch.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\b\u0010\u0010\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/candy/assistant/A11yWatch;", "", "<init>", "()V", "FRAME_MS", "", "WINDOW_MS", "DIM", "", "QUALITY", "until", "running", "", "start", "", "stop", "loop", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class A11yWatch {
    private static final int DIM = 768;
    private static final long FRAME_MS = 1200;
    public static final A11yWatch INSTANCE = new A11yWatch();
    private static final int QUALITY = 58;
    private static final long WINDOW_MS = 20000;
    private static volatile boolean running;
    private static volatile long until;

    private A11yWatch() {
    }

    public final void start() {
        until = SystemClock.elapsedRealtime() + 20000;
        synchronized (this) {
            if (running) {
                return;
            }
            running = true;
            Unit unit = Unit.INSTANCE;
            Thread t = new Thread(new Runnable() { // from class: com.candy.assistant.A11yWatch$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    A11yWatch.start$lambda$1();
                }
            }, "candy-a11y-watch");
            t.setDaemon(true);
            try {
                t.start();
            } catch (Throwable th) {
                running = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$1() {
        INSTANCE.loop();
    }

    public final void stop() {
        until = 0L;
    }

    private final void loop() {
        int h;
        int lastHash = 0;
        while (true) {
            try {
                CandyLiveClient client = CandyLiveClient.INSTANCE.getShared();
                if (SystemClock.elapsedRealtime() >= until || client == null || !client.getUserWantsRunning() || client.isEngine25() || GameCommentary.INSTANCE.getActive() || ScreenCaptureService.INSTANCE.getActive()) {
                    break;
                }
                try {
                    if (client.isReady() && client.sendQueueBytes() < 6000 && !client.userSpokeWithin(900L)) {
                        CandyAccessibilityService companion = CandyAccessibilityService.INSTANCE.getInstance();
                        byte[] jpeg = companion != null ? companion.takeScreenshotJpeg(DIM, ToolScheduler.DUPLICATE_WINDOW_MS, QUALITY) : null;
                        if (jpeg != null && (h = Arrays.hashCode(jpeg)) != lastHash && client.sendVideoFrame(jpeg)) {
                            lastHash = h;
                        }
                    }
                } catch (Throwable th) {
                }
                try {
                    Thread.sleep(FRAME_MS);
                } catch (InterruptedException e) {
                }
            } catch (Throwable th2) {
                running = false;
                throw th2;
            }
        }
        running = false;
    }
}

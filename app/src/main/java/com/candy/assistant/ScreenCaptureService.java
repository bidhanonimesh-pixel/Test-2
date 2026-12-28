package com.candy.assistant;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.Display;
import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ScreenCaptureService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000o\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0006*\u0001/\u0018\u0000 32\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\"\u0010\u001a\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000fH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\"H\u0002J\u0018\u0010(\u001a\u00020\r2\u0006\u0010)\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u000fH\u0002J\u0018\u0010+\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u0019H\u0002J\b\u00101\u001a\u00020\u001eH\u0002J\b\u00102\u001a\u00020\u001eH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0004\n\u0002\u00100¨\u00064"}, d2 = {"Lcom/candy/assistant/ScreenCaptureService;", "Landroid/app/Service;", "<init>", "()V", "thread", "Landroid/os/HandlerThread;", "handler", "Landroid/os/Handler;", "projection", "Landroid/media/projection/MediaProjection;", "display", "Landroid/hardware/display/VirtualDisplay;", "reader", "Landroid/media/ImageReader;", "curW", "", "curH", "dpi", "lastStore", "", "closing", "", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onStartCommand", "flags", "startId", "startFg", "", "captureSize", "", "pendingImg", "Landroid/media/Image;", "pendingScheduled", "store", "img", "onImage", "Landroid/media/ImageReader$OnImageAvailableListener;", "newReader", "w", "h", "setup", "code", "data", "sizeCheck", "com/candy/assistant/ScreenCaptureService$sizeCheck$1", "Lcom/candy/assistant/ScreenCaptureService$sizeCheck$1;", "teardown", "onDestroy", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class ScreenCaptureService extends Service {
    public static final String ACTION_START = "com.candy.assistant.SCREEN_START";
    public static final String ACTION_STOP = "com.candy.assistant.SCREEN_STOP";
    private static final String CHANNEL_ID = "candy_screen_quiet";
    public static final String EXTRA_CODE = "code";
    public static final String EXTRA_DATA = "data";
    private static final long FRAME_GAP_MS = 300;
    private static final long IDLE_GAP_MS = 900;
    private static final int MAX_CAPTURE_DIM = 1280;
    private static final int NOTIFICATION_ID = 4712;
    private static final long SELF_STOP_IDLE_MS = 600000;
    private static volatile boolean active;
    private static volatile String failure;
    private static volatile long lastFrameAt;
    private static Bitmap latest;
    private static volatile long wantUntil;
    private volatile boolean closing;
    private int curH;
    private int curW;
    private VirtualDisplay display;
    private Handler handler;
    private long lastStore;
    private Image pendingImg;
    private boolean pendingScheduled;
    private MediaProjection projection;
    private ImageReader reader;
    private HandlerThread thread;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Object lock = new Object();
    private int dpi = 320;
    private final ImageReader.OnImageAvailableListener onImage = new ImageReader.OnImageAvailableListener() { // from class: com.candy.assistant.ScreenCaptureService$$ExternalSyntheticLambda0
        @Override // android.media.ImageReader.OnImageAvailableListener
        public final void onImageAvailable(ImageReader imageReader) {
            ScreenCaptureService.onImage$lambda$4(ScreenCaptureService.this, imageReader);
        }
    };
    private final Runnable sizeCheck = new Runnable() { // from class: com.candy.assistant.ScreenCaptureService$sizeCheck$1
        @Override // java.lang.Runnable
        public void run() {
            if (!ScreenCaptureService.INSTANCE.getActive() || ScreenCaptureService.this.closing) {
                return;
            }
            if (GameCommentary.INSTANCE.getActive() || ScreenGrabber.INSTANCE.idleMs() <= 600000) {
                try {
                    int[] s = ScreenCaptureService.this.captureSize();
                    if (s[0] != ScreenCaptureService.this.curW || s[1] != ScreenCaptureService.this.curH) {
                        ImageReader old = ScreenCaptureService.this.reader;
                        ImageReader nr = ScreenCaptureService.this.newReader(s[0], s[1]);
                        VirtualDisplay virtualDisplay = ScreenCaptureService.this.display;
                        if (virtualDisplay != null) {
                            virtualDisplay.resize(s[0], s[1], s[2]);
                        }
                        VirtualDisplay virtualDisplay2 = ScreenCaptureService.this.display;
                        if (virtualDisplay2 != null) {
                            virtualDisplay2.setSurface(nr.getSurface());
                        }
                        ScreenCaptureService.this.reader = nr;
                        ScreenCaptureService.this.curW = s[0];
                        ScreenCaptureService.this.curH = s[1];
                        ScreenCaptureService.this.dpi = s[2];
                        if (old != null) {
                            try {
                                old.close();
                            } catch (Throwable th) {
                            }
                        }
                        synchronized (ScreenCaptureService.lock) {
                            Bitmap bitmap = ScreenCaptureService.latest;
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            ScreenCaptureService.Companion companion = ScreenCaptureService.INSTANCE;
                            ScreenCaptureService.latest = null;
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                } catch (Throwable th2) {
                }
                Handler handler = ScreenCaptureService.this.handler;
                if (handler != null) {
                    handler.postDelayed(this, 1000L);
                    return;
                }
                return;
            }
            ScreenCaptureService.this.teardown();
            ScreenCaptureService.this.stopSelf();
        }
    };

    /* JADX INFO: compiled from: ScreenCaptureService.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u000bJ\u001e\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020*J\u000e\u0010+\u001a\u00020\u00172\u0006\u0010&\u001a\u00020'J\b\u0010,\u001a\u0004\u0018\u00010$J\u001a\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010/\u001a\u00020\u00072\b\b\u0002\u00100\u001a\u00020\u0007J \u00101\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007022\u0006\u0010&\u001a\u00020'R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/candy/assistant/ScreenCaptureService$Companion;", "", "<init>", "()V", "CHANNEL_ID", "", "NOTIFICATION_ID", "", "ACTION_START", "ACTION_STOP", "SELF_STOP_IDLE_MS", "", "EXTRA_CODE", "EXTRA_DATA", "MAX_CAPTURE_DIM", "FRAME_GAP_MS", "IDLE_GAP_MS", "wantUntil", "value", "lastFrameAt", "getLastFrameAt", "()J", "want", "", "ms", "", "active", "getActive", "()Z", "failure", "getFailure", "()Ljava/lang/String;", "setFailure", "(Ljava/lang/String;)V", "lock", "latest", "Landroid/graphics/Bitmap;", "start", "ctx", "Landroid/content/Context;", "code", "data", "Landroid/content/Intent;", "stop", "latestBitmapCopy", "latestJpeg", "", "maxDim", "quality", "realSize", "Lkotlin/Triple;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final long getLastFrameAt() {
            return ScreenCaptureService.lastFrameAt;
        }

        public static /* synthetic */ void want$default(Companion companion, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = 5000;
            }
            companion.want(j);
        }

        public final void want(long ms) {
            ScreenCaptureService.wantUntil = SystemClock.elapsedRealtime() + ms;
        }

        public final boolean getActive() {
            return ScreenCaptureService.active;
        }

        public final String getFailure() {
            return ScreenCaptureService.failure;
        }

        public final void setFailure(String str) {
            ScreenCaptureService.failure = str;
        }

        public final void start(Context ctx, int code, Intent data) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(data, "data");
            Context app = ctx.getApplicationContext();
            app.startForegroundService(new Intent(app, (Class<?>) ScreenCaptureService.class).setAction(ScreenCaptureService.ACTION_START).putExtra("code", code).putExtra("data", data));
        }

        public final void stop(Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            try {
                Context app = ctx.getApplicationContext();
                app.stopService(new Intent(app, (Class<?>) ScreenCaptureService.class));
            } catch (Exception e) {
            }
        }

        public final Bitmap latestBitmapCopy() {
            Bitmap bitmapCopy;
            synchronized (ScreenCaptureService.lock) {
                bitmapCopy = null;
                try {
                    Bitmap bitmap = ScreenCaptureService.latest;
                    if (bitmap != null) {
                        bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                    }
                } catch (Throwable th) {
                }
            }
            return bitmapCopy;
        }

        public static /* synthetic */ byte[] latestJpeg$default(Companion companion, int i, int i2, int i3, Object obj) {
            if ((i3 & 2) != 0) {
                i2 = 72;
            }
            return companion.latestJpeg(i, i2);
        }

        public final byte[] latestJpeg(int maxDim, int quality) {
            byte[] byteArray;
            synchronized (ScreenCaptureService.lock) {
                Bitmap b = ScreenCaptureService.latest;
                byteArray = null;
                if (b != null) {
                    try {
                        float scale = maxDim / Math.max(b.getWidth(), b.getHeight());
                        Bitmap small = scale < 1.0f ? Bitmap.createScaledBitmap(b, RangesKt.coerceAtLeast((int) (b.getWidth() * scale), 1), RangesKt.coerceAtLeast((int) (b.getHeight() * scale), 1), true) : b;
                        Intrinsics.checkNotNull(small);
                        ByteArrayOutputStream bos = new ByteArrayOutputStream();
                        small.compress(Bitmap.CompressFormat.JPEG, RangesKt.coerceIn(quality, 30, 95), bos);
                        if (small != b) {
                            small.recycle();
                        }
                        byteArray = bos.toByteArray();
                    } catch (Throwable th) {
                    }
                }
            }
            return byteArray;
        }

        public final Triple<Integer, Integer, Integer> realSize(Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            DisplayMetrics dm = new DisplayMetrics();
            try {
                Object systemService = ctx.getSystemService("display");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
                Display d = ((DisplayManager) systemService).getDisplay(0);
                d.getRealMetrics(dm);
                return new Triple<>(Integer.valueOf(dm.widthPixels), Integer.valueOf(dm.heightPixels), Integer.valueOf(dm.densityDpi));
            } catch (Throwable th) {
                DisplayMetrics m = ctx.getResources().getDisplayMetrics();
                return new Triple<>(Integer.valueOf(m.widthPixels), Integer.valueOf(m.heightPixels), Integer.valueOf(m.densityDpi));
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent == null || !Intrinsics.areEqual(intent.getAction(), ACTION_START)) {
            stopSelf();
            return 2;
        }
        try {
            startFg();
            int code = intent.getIntExtra("code", 0);
            Intent data = (Intent) (Build.VERSION.SDK_INT >= 33 ? intent.getParcelableExtra("data", Intent.class) : intent.getParcelableExtra("data"));
            if (data == null) {
                failure = "Screen share ki permission ka data nahi mila";
                stopSelf();
                return 2;
            }
            try {
                setup(code, data);
            } catch (Throwable e) {
                failure = "Screen capture shuru nahi ho paya: " + e.getMessage();
                teardown();
                stopSelf();
            }
            return 2;
        } catch (Throwable e2) {
            failure = "Screen capture service shuru nahi ho payi: " + e2.getMessage();
            stopSelf();
            return 2;
        }
    }

    private final void startFg() {
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager nm = (NotificationManager) systemService;
        NotificationChannel $this$startFg_u24lambda_u240 = new NotificationChannel(CHANNEL_ID, "Candy screen", 1);
        $this$startFg_u24lambda_u240.setLockscreenVisibility(-1);
        $this$startFg_u24lambda_u240.setShowBadge(false);
        nm.createNotificationChannel($this$startFg_u24lambda_u240);
        try {
            nm.deleteNotificationChannel("candy_screen");
        } catch (Throwable th) {
        }
        Notification n = new Notification.Builder(this, CHANNEL_ID).setContentTitle("Candy live screen view").setContentText("Live screen observation active").setSmallIcon(android.R.drawable.ic_menu_view).setVisibility(-1).setOngoing(true).addAction(new Notification.Action.Builder(Icon.createWithResource(this, android.R.drawable.ic_menu_close_clear_cancel), "Band karo", PendingIntent.getService(this, 9, new Intent(this, (Class<?>) ScreenCaptureService.class).setAction(ACTION_STOP), 201326592)).build()).build();
        Intrinsics.checkNotNullExpressionValue(n, "build(...)");
        if (Build.VERSION.SDK_INT < 29) {
            startForeground(NOTIFICATION_ID, n);
        } else {
            startForeground(NOTIFICATION_ID, n, 32);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int[] captureSize() {
        Triple<Integer, Integer, Integer> tripleRealSize = INSTANCE.realSize(this);
        int rw = tripleRealSize.component1().intValue();
        int rh = tripleRealSize.component2().intValue();
        int d = tripleRealSize.component3().intValue();
        float s = Math.min(1.0f, 1280.0f / RangesKt.coerceAtLeast(Math.max(rw, rh), 1));
        int w = RangesKt.coerceAtLeast(((int) (rw * s)) & (-2), 2);
        int h = RangesKt.coerceAtLeast(((int) (rh * s)) & (-2), 2);
        return new int[]{w, h, d};
    }

    private final void store(Image img) {
        Bitmap frame;
        try {
            Image.Plane plane = img.getPlanes()[0];
            int bmpW = plane.getRowStride() / plane.getPixelStride();
            Bitmap tmp = Bitmap.createBitmap(bmpW, img.getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(tmp, "createBitmap(...)");
            tmp.copyPixelsFromBuffer(plane.getBuffer());
            if (bmpW != img.getWidth()) {
                frame = Bitmap.createBitmap(tmp, 0, 0, img.getWidth(), img.getHeight());
                tmp.recycle();
            } else {
                frame = tmp;
            }
            Intrinsics.checkNotNull(frame);
            synchronized (lock) {
                Bitmap bitmap = latest;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                latest = frame;
                Unit unit = Unit.INSTANCE;
            }
            long now = SystemClock.elapsedRealtime();
            this.lastStore = now;
            lastFrameAt = now;
            try {
                img.close();
            } catch (Throwable th) {
            }
        } catch (Throwable th2) {
            try {
                img.close();
            } catch (Throwable th3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onImage$lambda$4(final ScreenCaptureService this$0, ImageReader r) {
        Image img;
        try {
            img = r.acquireLatestImage();
        } catch (Throwable th) {
            img = null;
        }
        if (img == null) {
            return;
        }
        long now = SystemClock.elapsedRealtime();
        long gap = now < wantUntil ? FRAME_GAP_MS : IDLE_GAP_MS;
        if (now - this$0.lastStore >= gap) {
            try {
                Image image = this$0.pendingImg;
                if (image != null) {
                    image.close();
                }
            } catch (Throwable th2) {
            }
            this$0.pendingImg = null;
            this$0.store(img);
            return;
        }
        try {
            Image image2 = this$0.pendingImg;
            if (image2 != null) {
                image2.close();
            }
        } catch (Throwable th3) {
        }
        this$0.pendingImg = img;
        if (!this$0.pendingScheduled) {
            this$0.pendingScheduled = true;
            Handler handler = this$0.handler;
            if (handler != null) {
                handler.postDelayed(new Runnable() { // from class: com.candy.assistant.ScreenCaptureService$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ScreenCaptureService.onImage$lambda$4$lambda$3(this$0);
                    }
                }, RangesKt.coerceAtLeast(gap - (now - this$0.lastStore), 30L));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onImage$lambda$4$lambda$3(ScreenCaptureService this$0) {
        this$0.pendingScheduled = false;
        Image p = this$0.pendingImg;
        this$0.pendingImg = null;
        if (p != null && !this$0.closing) {
            this$0.store(p);
        } else if (p != null) {
            try {
                p.close();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                Unit unit2 = Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageReader newReader(int w, int h) {
        ImageReader it = ImageReader.newInstance(w, h, 1, 3);
        Intrinsics.checkNotNullExpressionValue(it, "newInstance(...)");
        it.setOnImageAvailableListener(this.onImage, this.handler);
        return it;
    }

    private final void setup(int code, Intent data) {
        this.closing = false;
        HandlerThread t = new HandlerThread("candy-screen");
        t.start();
        this.thread = t;
        Handler h = new Handler(t.getLooper());
        this.handler = h;
        Object systemService = getSystemService("media_projection");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
        MediaProjectionManager mpm = (MediaProjectionManager) systemService;
        MediaProjection mp = mpm.getMediaProjection(code, data);
        if (mp == null) {
            throw new IllegalStateException("projection nahi mila");
        }
        this.projection = mp;
        mp.registerCallback(new AnonymousClass1(h), h);
        int[] s = captureSize();
        this.curW = s[0];
        this.curH = s[1];
        this.dpi = s[2];
        ImageReader r = newReader(this.curW, this.curH);
        this.reader = r;
        this.display = mp.createVirtualDisplay("candy-screen", this.curW, this.curH, this.dpi, 16, r.getSurface(), null, h);
        failure = null;
        active = true;
        ScreenGrabber.INSTANCE.touch();
        h.postDelayed(this.sizeCheck, 1000L);
    }

    /* JADX INFO: renamed from: com.candy.assistant.ScreenCaptureService$setup$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScreenCaptureService.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/candy/assistant/ScreenCaptureService$setup$1", "Landroid/media/projection/MediaProjection$Callback;", "onStop", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class AnonymousClass1 extends MediaProjection.Callback {
        final /* synthetic */ Handler $h;

        AnonymousClass1(Handler $h) {
            this.$h = $h;
        }

        @Override // android.media.projection.MediaProjection.Callback
        public void onStop() {
            if (ScreenCaptureService.this.closing) {
                return;
            }
            Handler handler = this.$h;
            final ScreenCaptureService screenCaptureService = ScreenCaptureService.this;
            handler.post(new Runnable() { // from class: com.candy.assistant.ScreenCaptureService$setup$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ScreenCaptureService.AnonymousClass1.onStop$lambda$0(screenCaptureService);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onStop$lambda$0(ScreenCaptureService this$0) {
            this$0.teardown();
            this$0.stopSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void teardown() {
        if (this.closing) {
            return;
        }
        this.closing = true;
        active = false;
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        try {
            Image image = this.pendingImg;
            if (image != null) {
                image.close();
            }
        } catch (Throwable th) {
        }
        this.pendingImg = null;
        this.pendingScheduled = false;
        try {
            VirtualDisplay virtualDisplay = this.display;
            if (virtualDisplay != null) {
                virtualDisplay.release();
            }
        } catch (Throwable th2) {
        }
        this.display = null;
        try {
            ImageReader imageReader = this.reader;
            if (imageReader != null) {
                imageReader.close();
            }
        } catch (Throwable th3) {
        }
        this.reader = null;
        try {
            MediaProjection mediaProjection = this.projection;
            if (mediaProjection != null) {
                mediaProjection.stop();
            }
        } catch (Throwable th4) {
        }
        this.projection = null;
        HandlerThread handlerThread = this.thread;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        this.thread = null;
        this.handler = null;
        synchronized (lock) {
            Bitmap bitmap = latest;
            if (bitmap != null) {
                bitmap.recycle();
            }
            latest = null;
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        teardown();
        super.onDestroy();
    }
}

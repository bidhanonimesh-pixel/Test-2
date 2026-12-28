package com.candy.assistant;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.hardware.display.VirtualDisplay;
import android.media.MediaRecorder;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import java.io.File;
import java.io.FileNotFoundException;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BrainRecorder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 02\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\"\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0017H\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0015H\u0002J \u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u0017H\u0002J\u0010\u0010!\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\tH\u0002J\b\u0010\"\u001a\u00020\u001cH\u0002J\b\u0010#\u001a\u00020\u001cH\u0002J\u0012\u0010$\u001a\u00020\u001c2\b\u0010%\u001a\u0004\u0018\u00010&H\u0002J\n\u0010'\u001a\u0004\u0018\u00010&H\u0002J\u0010\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u0011H\u0002J\b\u0010*\u001a\u00020\tH\u0002J\u001a\u0010+\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170,H\u0002J\u0010\u0010-\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020\u0011H\u0002J\b\u0010/\u001a\u00020\u001cH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/candy/assistant/BrainRecordService;", "Landroid/app/Service;", "<init>", "()V", "projection", "Landroid/media/projection/MediaProjection;", "display", "Landroid/hardware/display/VirtualDisplay;", "recorder", "Landroid/media/MediaRecorder;", "pendingUri", "Landroid/net/Uri;", "pendingFd", "Landroid/os/ParcelFileDescriptor;", "outFile", "Ljava/io/File;", "withAudio", "", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onStartCommand", "", "i", "flags", "startId", "beginRecording", "", "configure", "rec", "w", "h", "openOutput", "pauseRecording", "resumeRecording", "finishRecording", "note", "", "currentPath", "teardown", "keepFile", "newRecorder", "screenSize", "Lkotlin/Triple;", "startFg", BrainRecordService.EXTRA_AUDIO, "onDestroy", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class BrainRecordService extends Service {
    public static final String ACTION_PAUSE = "com.candy.assistant.RECORD_PAUSE";
    public static final String ACTION_RESUME = "com.candy.assistant.RECORD_RESUME";
    public static final String ACTION_START = "com.candy.assistant.RECORD_START";
    public static final String ACTION_STOP = "com.candy.assistant.RECORD_STOP";
    private static final String CHANNEL_ID = "candy_record";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String EXTRA_AUDIO = "audio";
    public static final String EXTRA_CODE = "code";
    public static final String EXTRA_DATA = "data";
    private static final int NOTIFICATION_ID = 4713;
    private VirtualDisplay display;
    private File outFile;
    private ParcelFileDescriptor pendingFd;
    private Uri pendingUri;
    private MediaProjection projection;
    private MediaRecorder recorder;
    private boolean withAudio;

    /* JADX INFO: compiled from: BrainRecorder.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/candy/assistant/BrainRecordService$Companion;", "", "<init>", "()V", "CHANNEL_ID", "", "NOTIFICATION_ID", "", "ACTION_START", "ACTION_PAUSE", "ACTION_RESUME", "ACTION_STOP", "EXTRA_CODE", "EXTRA_DATA", "EXTRA_AUDIO", "start", "", "ctx", "Landroid/content/Context;", "code", "data", "Landroid/content/Intent;", BrainRecordService.EXTRA_AUDIO, "", "send", "action", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void start(Context ctx, int code, Intent data, boolean audio) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(data, "data");
            Context app = ctx.getApplicationContext();
            app.startForegroundService(new Intent(app, (Class<?>) BrainRecordService.class).setAction(BrainRecordService.ACTION_START).putExtra("code", code).putExtra("data", data).putExtra(BrainRecordService.EXTRA_AUDIO, audio));
        }

        public final void send(Context ctx, String action) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(action, "action");
            Context app = ctx.getApplicationContext();
            app.startService(new Intent(app, (Class<?>) BrainRecordService.class).setAction(action));
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Service
    public int onStartCommand(Intent i, int flags, int startId) {
        String action = i != null ? i.getAction() : null;
        if (action != null) {
            switch (action.hashCode()) {
                case -1714996626:
                    if (action.equals(ACTION_PAUSE)) {
                        pauseRecording();
                        return 2;
                    }
                    break;
                case -1711679270:
                    if (action.equals(ACTION_START)) {
                        beginRecording(i);
                        return 2;
                    }
                    break;
                case -1564392811:
                    if (action.equals(ACTION_RESUME)) {
                        resumeRecording();
                        return 2;
                    }
                    break;
                case 1053163626:
                    if (action.equals(ACTION_STOP)) {
                        finishRecording(null);
                        return 2;
                    }
                    break;
            }
        }
        if (RecordState.INSTANCE.getActive()) {
            return 2;
        }
        stopSelf();
        return 2;
    }

    private final void beginRecording(Intent i) {
        if (RecordState.INSTANCE.getActive()) {
            return;
        }
        this.withAudio = i.getBooleanExtra(EXTRA_AUDIO, false);
        startFg(this.withAudio);
        try {
            int code = i.getIntExtra("code", 0);
            Intent data = (Intent) (Build.VERSION.SDK_INT >= 33 ? i.getParcelableExtra("data", Intent.class) : i.getParcelableExtra("data"));
            Object systemService = getSystemService("media_projection");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
            MediaProjectionManager mpm = (MediaProjectionManager) systemService;
            if (data == null) {
                throw new IllegalStateException("consent data nahi mila");
            }
            MediaProjection mp = mpm.getMediaProjection(code, data);
            this.projection = mp;
            mp.registerCallback(new MediaProjection.Callback() { // from class: com.candy.assistant.BrainRecordService.beginRecording.1
                @Override // android.media.projection.MediaProjection.Callback
                public void onStop() {
                    if (RecordState.INSTANCE.getActive()) {
                        BrainRecordService.this.finishRecording("Screen sharing band ho gayi, recording save kar di.");
                    }
                }
            }, null);
            Triple<Integer, Integer, Integer> tripleScreenSize = screenSize();
            int w = tripleScreenSize.component1().intValue();
            int h = tripleScreenSize.component2().intValue();
            int dpi = tripleScreenSize.component3().intValue();
            MediaRecorder rec = newRecorder();
            this.recorder = rec;
            configure(rec, w, h);
            rec.prepare();
            this.display = mp.createVirtualDisplay("candy-record", w, h, dpi, 16, rec.getSurface(), null, null);
            rec.start();
            RecordState.INSTANCE.setAudio(this.withAudio);
            RecordState.INSTANCE.setPaused(false);
            RecordState.INSTANCE.setPausedTotalMs(0L);
            RecordState.INSTANCE.setStartedAt(System.currentTimeMillis());
            RecordState.INSTANCE.setFailure(null);
            RecordState.INSTANCE.setActive(true);
        } catch (Throwable e) {
            RecordState recordState = RecordState.INSTANCE;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            recordState.setFailure("Recording shuru nahi ho paya: " + message);
            teardown(false);
            stopSelf();
        }
    }

    private final void configure(MediaRecorder rec, int w, int h) throws FileNotFoundException {
        if (this.withAudio) {
            rec.setAudioSource(1);
        }
        rec.setVideoSource(2);
        rec.setOutputFormat(2);
        rec.setVideoEncoder(2);
        rec.setVideoSize(w, h);
        rec.setVideoFrameRate(30);
        rec.setVideoEncodingBitRate(6000000);
        if (this.withAudio) {
            rec.setAudioEncoder(3);
            rec.setAudioEncodingBitRate(128000);
            rec.setAudioSamplingRate(44100);
        }
        openOutput(rec);
    }

    private final void openOutput(MediaRecorder rec) throws FileNotFoundException {
        String name = "candy_rec_" + System.currentTimeMillis() + ".mp4";
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues cv = new ContentValues();
            cv.put("_display_name", name);
            cv.put("mime_type", "video/mp4");
            cv.put("relative_path", "Movies/Candy");
            cv.put("is_pending", (Integer) 1);
            Uri uri = getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, cv);
            if (uri == null) {
                throw new IllegalStateException("gallery me file nahi bani");
            }
            ParcelFileDescriptor pfd = getContentResolver().openFileDescriptor(uri, "rw");
            if (pfd == null) {
                throw new IllegalStateException("file khul nahi payi");
            }
            this.pendingUri = uri;
            this.pendingFd = pfd;
            rec.setOutputFile(pfd.getFileDescriptor());
            return;
        }
        File base = getExternalFilesDir(Environment.DIRECTORY_MOVIES);
        if (base == null) {
            base = new File(getFilesDir(), "Movies");
        }
        base.mkdirs();
        File f = new File(base, name);
        this.outFile = f;
        rec.setOutputFile(f.getAbsolutePath());
    }

    private final void pauseRecording() {
        if (!RecordState.INSTANCE.getActive() || RecordState.INSTANCE.getPaused()) {
            return;
        }
        try {
            MediaRecorder mediaRecorder = this.recorder;
            if (mediaRecorder != null) {
                mediaRecorder.pause();
            }
            RecordState.INSTANCE.setPausedAt(System.currentTimeMillis());
            RecordState.INSTANCE.setPaused(true);
        } catch (Throwable e) {
            RecordState.INSTANCE.setFailure("Pause nahi ho paya: " + e.getMessage());
        }
    }

    private final void resumeRecording() {
        if (!RecordState.INSTANCE.getActive() || !RecordState.INSTANCE.getPaused()) {
            return;
        }
        try {
            MediaRecorder mediaRecorder = this.recorder;
            if (mediaRecorder != null) {
                mediaRecorder.resume();
            }
            RecordState.INSTANCE.setPausedTotalMs(RecordState.INSTANCE.getPausedTotalMs() + (System.currentTimeMillis() - RecordState.INSTANCE.getPausedAt()));
            RecordState.INSTANCE.setPaused(false);
        } catch (Throwable e) {
            RecordState.INSTANCE.setFailure("Resume nahi ho paya: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishRecording(String note) {
        if (!RecordState.INSTANCE.getActive()) {
            stopSelf();
            return;
        }
        if (RecordState.INSTANCE.getPaused()) {
            resumeRecording();
        }
        long duration = RecordState.INSTANCE.elapsedMs();
        boolean ok = true;
        try {
            MediaRecorder mediaRecorder = this.recorder;
            if (mediaRecorder != null) {
                mediaRecorder.stop();
            }
        } catch (Throwable th) {
            ok = false;
        }
        String path = currentPath();
        teardown(ok);
        RecordState.INSTANCE.setLastPath(ok ? path : null);
        RecordState.INSTANCE.setLastDurationMs(duration);
        if (!ok) {
            RecordState.INSTANCE.setFailure(note == null ? "Recording bahut chhoti thi, file nahi bani." : note);
        }
        RecordState.INSTANCE.setActive(false);
        RecordState.INSTANCE.setPaused(false);
        RecordState.INSTANCE.setFinishSeq(RecordState.INSTANCE.getFinishSeq() + 1);
        stopForeground(true);
        stopSelf();
    }

    private final String currentPath() {
        Uri u = this.pendingUri;
        if (u != null) {
            try {
                ContentValues cv = new ContentValues();
                cv.put("is_pending", (Integer) 0);
                getContentResolver().update(u, cv, null, null);
            } catch (Exception e) {
            }
            return u.toString();
        }
        File file = this.outFile;
        if (file != null) {
            return file.getAbsolutePath();
        }
        return null;
    }

    private final void teardown(boolean keepFile) {
        try {
            MediaRecorder mediaRecorder = this.recorder;
            if (mediaRecorder != null) {
                mediaRecorder.reset();
            }
        } catch (Throwable th) {
        }
        try {
            MediaRecorder mediaRecorder2 = this.recorder;
            if (mediaRecorder2 != null) {
                mediaRecorder2.release();
            }
        } catch (Throwable th2) {
        }
        this.recorder = null;
        try {
            VirtualDisplay virtualDisplay = this.display;
            if (virtualDisplay != null) {
                virtualDisplay.release();
            }
        } catch (Throwable th3) {
        }
        this.display = null;
        try {
            MediaProjection mediaProjection = this.projection;
            if (mediaProjection != null) {
                mediaProjection.stop();
            }
        } catch (Throwable th4) {
        }
        this.projection = null;
        try {
            ParcelFileDescriptor parcelFileDescriptor = this.pendingFd;
            if (parcelFileDescriptor != null) {
                parcelFileDescriptor.close();
            }
        } catch (Throwable th5) {
        }
        this.pendingFd = null;
        if (!keepFile) {
            Uri u = this.pendingUri;
            if (u != null) {
                try {
                    getContentResolver().delete(u, null, null);
                } catch (Throwable th6) {
                }
            }
            File file = this.outFile;
            if (file != null) {
                file.delete();
            }
            this.pendingUri = null;
            this.outFile = null;
        }
    }

    private final MediaRecorder newRecorder() {
        return Build.VERSION.SDK_INT >= 31 ? new MediaRecorder(this) : new MediaRecorder();
    }

    private final Triple<Integer, Integer, Integer> screenSize() {
        DisplayMetrics dm = new DisplayMetrics();
        Object systemService = getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(dm);
        int w = dm.widthPixels;
        int h = dm.heightPixels;
        float s = Math.min(1.0f, 1080.0f / RangesKt.coerceAtLeast(Math.max(w, h), 1));
        return new Triple<>(Integer.valueOf(RangesKt.coerceAtLeast(((int) (w * s)) & (-2), 2)), Integer.valueOf(RangesKt.coerceAtLeast(((int) (h * s)) & (-2), 2)), Integer.valueOf(dm.densityDpi));
    }

    private final void startFg(boolean audio) {
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager nm = (NotificationManager) systemService;
        nm.createNotificationChannel(new NotificationChannel(CHANNEL_ID, "Candy recording", 2));
        Notification n = new Notification.Builder(this, CHANNEL_ID).setContentTitle("Candy screen record kar rahi hai").setContentText("Recording chal rahi hai; 'recording band karo' bolo to ruk jayegi").setSmallIcon(android.R.drawable.ic_media_play).setOngoing(true).build();
        Intrinsics.checkNotNullExpressionValue(n, "build(...)");
        if (Build.VERSION.SDK_INT >= 29) {
            int type = audio ? 32 | 128 : 32;
            startForeground(NOTIFICATION_ID, n, type);
        } else {
            startForeground(NOTIFICATION_ID, n);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        if (RecordState.INSTANCE.getActive()) {
            RecordState.INSTANCE.setActive(false);
            teardown(false);
        }
        super.onDestroy();
    }
}

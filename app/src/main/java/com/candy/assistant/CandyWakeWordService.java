package com.candy.assistant;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Icon;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Process;
import android.provider.Settings;
import java.io.File;
import java.util.Arrays;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import org.vosk.Recognizer;

/* JADX INFO: compiled from: CandyWakeWordService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0087\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\b*\u0001\u0015\u0018\u0000 F2\u00020\u0001:\u0001FB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0019\u001a\u00020\u0007H\u0002J\b\u0010 \u001a\u00020\u0007H\u0002J\u0014\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\b\u0010+\u001a\u00020\u000fH\u0016J\"\u0010,\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\rH\u0016J\b\u0010/\u001a\u00020\u000fH\u0002J\b\u00100\u001a\u00020\u000fH\u0016J\u0010\u00101\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u0012H\u0002J\b\u00103\u001a\u00020\u000fH\u0002J\b\u00104\u001a\u00020\u000fH\u0002J\b\u0010;\u001a\u00020\u001fH\u0002J\b\u0010<\u001a\u00020\u000fH\u0002J\u0010\u0010=\u001a\u00020\u00072\u0006\u0010>\u001a\u00020?H\u0002J\b\u0010@\u001a\u00020\u000fH\u0002J\b\u0010A\u001a\u00020\u000fH\u0002J\b\u0010B\u001a\u00020\u0007H\u0002J\u0010\u0010C\u001a\u00020\u000f2\u0006\u0010D\u001a\u000207H\u0002J\u0010\u0010E\u001a\u00020\u000f2\u0006\u0010D\u001a\u000207H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0018\u00010\nR\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u000f0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020:X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/candy/assistant/CandyWakeWordService;", "Landroid/app/Service;", "<init>", "()V", "handler", "Landroid/os/Handler;", "fired", "", "destroyed", "cpuLock", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "staleSessionStrikes", "", "acquireCpuLock", "", "releaseCpuLock", "staleSince", "", "deadSince", "watchdog", "com/candy/assistant/CandyWakeWordService$watchdog$1", "Lcom/candy/assistant/CandyWakeWordService$watchdog$1;", "micRun", "lastBeatAt", "sessionReallyAlive", "micGen", "micFailures", "micThread", "Ljava/lang/Thread;", "micRec", "Landroid/media/AudioRecord;", "sessionOn", "stateListener", "Lkotlin/Function1;", "Lcom/candy/assistant/AssistantMode;", "restartQueued", "restart", "Ljava/lang/Runnable;", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onCreate", "onStartCommand", "flags", "startId", "notifyStopped", "onDestroy", "scheduleListen", "delayMs", "pauseListening", "startListening", "silentSince", "lastFailure", "", "srcIdx", "MIC_SOURCES", "", "openMic", "startMic", "ownerSaid", BrainRecordService.EXTRA_AUDIO, "", "onMicFailure", "stopMic", "mediaPlaying", "fire", "command", "openCandy", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyWakeWordService extends Service {
    public static final String ACTION_EXIT = "com.candy.assistant.ACTION_EXIT_CANDY";
    private static final String CHANNEL_ID = "mira_wake";
    public static final String EXTRA_COMMAND = "mira_wake_command";
    public static final String EXTRA_WAKE = "mira_wake";
    private static final int KEEP_BYTES = 80000;
    private static final String MODEL_URL = "https://alphacephei.com/vosk/models/vosk-model-small-en-in-0.4.zip";
    private static final int NOTIFICATION_ID = 4712;
    private static final String OLD_CUSTOM_PREF = "wake_custom_word";
    public static final String PREF_ENABLED = "wake_word_enabled";
    private static final boolean USE_NOISE_SUPPRESSOR = false;
    private static final double WAKE_MEDIA_RISE = 1.6d;
    private static final double WAKE_MIN_PEAK = 60.0d;
    private static final double WAKE_MIN_PEAK_MEDIA = 1100.0d;
    public static final String WAKE_NAME = "Hey Candy";
    private static final float WAKE_THRESHOLD = 0.3f;
    private static final float WAKE_THRESHOLD_MEDIA = 0.92f;
    private static final long WARMUP_MS = 3000;
    private static volatile boolean enrolling;
    private static volatile CandyWakeWordService instance;
    private static volatile boolean modelBusy;
    private static volatile boolean running;
    private PowerManager.WakeLock cpuLock;
    private long deadSince;
    private boolean destroyed;
    private boolean fired;
    private volatile long lastBeatAt;
    private int micFailures;
    private volatile int micGen;
    private volatile AudioRecord micRec;
    private volatile boolean micRun;
    private Thread micThread;
    private volatile boolean restartQueued;
    private volatile long silentSince;
    private volatile int srcIdx;
    private int staleSessionStrikes;
    private long staleSince;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile int modelPct = -1;
    private static volatile String modelError = "";
    private static volatile String status = "—";
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable watchdog = new Runnable() { // from class: com.candy.assistant.CandyWakeWordService$watchdog$1
        @Override // java.lang.Runnable
        public void run() {
            if (CandyWakeWordService.this.destroyed) {
                return;
            }
            try {
                long now = System.currentTimeMillis();
                if (AssistantState.INSTANCE.wakeEnabled(CandyWakeWordService.this) || CandyWakeWordService.this.sessionOn()) {
                    if (CandyWakeWordService.this.micRun || CandyWakeWordService.this.restartQueued) {
                        CandyWakeWordService.this.acquireCpuLock();
                    } else {
                        CandyWakeWordService.this.releaseCpuLock();
                    }
                    if (CandyWakeWordService.this.sessionOn()) {
                        CandyWakeWordService.this.deadSince = 0L;
                        if (CandyWakeWordService.this.sessionReallyAlive()) {
                            CandyWakeWordService.this.staleSince = 0L;
                        } else if (CandyWakeWordService.this.staleSince == 0) {
                            CandyWakeWordService.this.staleSince = now;
                        } else if (now - CandyWakeWordService.this.staleSince > 12000) {
                            CandyWakeWordService.this.staleSince = 0L;
                            CandyWakeWordService.this.fired = false;
                            AssistantState.INSTANCE.forceReset(CandyWakeWordService.this, StopReason.STALE);
                        }
                    } else {
                        CandyWakeWordService.this.staleSince = 0L;
                        if (!CandyWakeWordService.this.micRun || CandyWakeWordService.this.lastBeatAt == 0 || now - CandyWakeWordService.this.lastBeatAt <= 10000) {
                            if (CandyWakeWordService.this.micRun || CandyWakeWordService.this.restartQueued || CandyWakeWordService.INSTANCE.getEnrolling() || !AssistantState.INSTANCE.shouldWakeListen(CandyWakeWordService.this)) {
                                CandyWakeWordService.this.deadSince = 0L;
                            } else if (CandyWakeWordService.this.deadSince == 0) {
                                CandyWakeWordService.this.deadSince = now;
                            } else if (now - CandyWakeWordService.this.deadSince > ToolScheduler.DUPLICATE_WINDOW_MS) {
                                CandyWakeWordService.this.deadSince = 0L;
                                CandyWakeWordService.this.fired = false;
                                CandyWakeWordService.this.scheduleListen(50L);
                            }
                        } else {
                            CandyWakeWordService.this.lastBeatAt = 0L;
                            CandyWakeWordService.this.micFailures = 0;
                            CandyWakeWordService.this.stopMic();
                            CandyWakeWordService.this.fired = false;
                            CandyWakeWordService.this.scheduleListen(100L);
                        }
                    }
                    CandyWakeWordService.this.handler.postDelayed(this, AssistantStateMachine.QUIET_SLEEP_MS);
                    return;
                }
                CandyWakeWordService.this.pauseListening();
                CandyWakeWordService.this.stopSelf();
            } catch (Exception e) {
            }
        }
    };
    private final Function1<AssistantMode, Unit> stateListener = new Function1() { // from class: com.candy.assistant.CandyWakeWordService$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return CandyWakeWordService.stateListener$lambda$2(CandyWakeWordService.this, (AssistantMode) obj);
        }
    };
    private final Runnable restart = new Runnable() { // from class: com.candy.assistant.CandyWakeWordService$$ExternalSyntheticLambda1
        @Override // java.lang.Runnable
        public final void run() {
            CandyWakeWordService.restart$lambda$3(CandyWakeWordService.this);
        }
    };
    private volatile String lastFailure = "";
    private final int[] MIC_SOURCES = {6, 1, 7, 0};

    /* JADX INFO: compiled from: CandyWakeWordService.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[AssistantMode.values().length];
            try {
                iArr[AssistantMode.ASSISTANT_ACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[AssistantMode.STOPPING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[AssistantMode.WAKE_LISTENING.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[AssistantMode.STOPPED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Decision.values().length];
            try {
                iArr2[Decision.DENIED_QUIET.ordinal()] = 1;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[Decision.DENIED_BACKOFF.ordinal()] = 2;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: compiled from: CandyWakeWordService.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010&\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010'\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010(\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u0019J\u000e\u0010*\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010+\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010,\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0006\u0010A\u001a\u00020\u000fJ\u000e\u0010B\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010C\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010D\u001a\u00020\u0019J\u000e\u0010E\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010F\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001b\"\u0004\b%\u0010\u001dR\u000e\u0010-\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020/X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000202X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000202X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0019X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u001e\u0010:\u001a\u00020\u00192\u0006\u00109\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u001bR\u001a\u0010<\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010 \"\u0004\b>\u0010\"R\u0010\u0010?\u001a\u0004\u0018\u00010@X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/candy/assistant/CandyWakeWordService$Companion;", "", "<init>", "()V", "PREF_ENABLED", "", "EXTRA_WAKE", "EXTRA_COMMAND", "CHANNEL_ID", "WAKE_NAME", "NOTIFICATION_ID", "", "OLD_CUSTOM_PREF", "ACTION_EXIT", "exitCompletely", "", "context", "Landroid/content/Context;", "wakeWord", "modelPct", "getModelPct", "()I", "setModelPct", "(I)V", "modelBusy", "", "getModelBusy", "()Z", "setModelBusy", "(Z)V", "modelError", "getModelError", "()Ljava/lang/String;", "setModelError", "(Ljava/lang/String;)V", "enrolling", "getEnrolling", "setEnrolling", "modelLine", "downloadModel", "holdMic", "hold", "modelReady", "problem", "clearOldCustomName", "MODEL_URL", "WAKE_THRESHOLD", "", "WAKE_THRESHOLD_MEDIA", "WAKE_MIN_PEAK_MEDIA", "", "WAKE_MIN_PEAK", "WARMUP_MS", "", "WAKE_MEDIA_RISE", "USE_NOISE_SUPPRESSOR", "KEEP_BYTES", "value", "running", "getRunning", "status", "getStatus", "setStatus", "instance", "Lcom/candy/assistant/CandyWakeWordService;", "reload", "isEnabled", "setEnabled", "on", "start", "stop", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void exitCompletely(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Context app = context.getApplicationContext();
            try {
                AssistantState assistantState = AssistantState.INSTANCE;
                Intrinsics.checkNotNull(app);
                assistantState.exit(app);
            } catch (Throwable th) {
            }
            try {
                CandyInPlaceSession.stopIfRunning$default(CandyInPlaceSession.INSTANCE, null, 1, null);
            } catch (Throwable th2) {
            }
            try {
                app.stopService(new Intent(app, (Class<?>) CandyWakeWordService.class));
            } catch (Exception e) {
            }
            try {
                Object systemService = app.getSystemService("notification");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                ((NotificationManager) systemService).cancelAll();
            } catch (Exception e2) {
            }
        }

        public final String wakeWord(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return CandyWakeWordService.WAKE_NAME;
        }

        public final int getModelPct() {
            return CandyWakeWordService.modelPct;
        }

        public final void setModelPct(int i) {
            CandyWakeWordService.modelPct = i;
        }

        public final boolean getModelBusy() {
            return CandyWakeWordService.modelBusy;
        }

        public final void setModelBusy(boolean z) {
            CandyWakeWordService.modelBusy = z;
        }

        public final String getModelError() {
            return CandyWakeWordService.modelError;
        }

        public final void setModelError(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            CandyWakeWordService.modelError = str;
        }

        public final boolean getEnrolling() {
            return CandyWakeWordService.enrolling;
        }

        public final void setEnrolling(boolean z) {
            CandyWakeWordService.enrolling = z;
        }

        public final String modelLine(Context context) {
            String str;
            Intrinsics.checkNotNullParameter(context, "context");
            if (modelReady(context)) {
                return "✓ Install ho gaya (offline, ~36 MB)";
            }
            if (!getModelBusy()) {
                if (StringsKt.isBlank(getModelError())) {
                    return "Hey Candy sunne + voice lock ke liye • tap = download (~36 MB)";
                }
                return "⚠ " + getModelError() + " • tap = dobara download";
            }
            int modelPct = getModelPct();
            boolean z = false;
            if (modelPct >= 0 && modelPct < 101) {
                z = true;
            }
            if (z) {
                str = getModelPct() + "%";
            } else {
                str = "shuru";
            }
            return "Download ho raha hai... " + str + " (internet chalu rakho)";
        }

        public final synchronized void downloadModel(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            final Context app = context.getApplicationContext();
            if (!getModelBusy()) {
                Intrinsics.checkNotNull(app);
                if (!modelReady(app)) {
                    setModelBusy(true);
                    setModelPct(0);
                    setModelError("");
                    new Thread(new Runnable() { // from class: com.candy.assistant.CandyWakeWordService$Companion$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            CandyWakeWordService.Companion.downloadModel$lambda$1(app);
                        }
                    }).start();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void downloadModel$lambda$1(Context $app) {
            try {
                VoskShared voskShared = VoskShared.INSTANCE;
                Intrinsics.checkNotNull($app);
                voskShared.downloadZip($app, CandyWakeWordService.MODEL_URL, new File($app.getFilesDir(), "vosk-model"), new Function1() { // from class: com.candy.assistant.CandyWakeWordService$Companion$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CandyWakeWordService.Companion.downloadModel$lambda$1$lambda$0(((Integer) obj).intValue());
                    }
                });
                CandyWakeWordService.INSTANCE.setModelPct(100);
                CandyWakeWordService.INSTANCE.reload();
            } catch (Throwable e) {
                try {
                    Companion companion = CandyWakeWordService.INSTANCE;
                    String message = e.getMessage();
                    if (message == null) {
                        message = e.getClass().getSimpleName();
                    }
                    Intrinsics.checkNotNull(message);
                    companion.setModelError("Download fail: " + StringsKt.take(message, 50) + " - internet check karo");
                    FilesKt.deleteRecursively(new File($app.getFilesDir(), "vosk-model.tmp"));
                } finally {
                    CandyWakeWordService.INSTANCE.setModelBusy(false);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit downloadModel$lambda$1$lambda$0(int it) {
            CandyWakeWordService.INSTANCE.setModelPct(it);
            return Unit.INSTANCE;
        }

        public final void holdMic(final boolean hold) {
            setEnrolling(hold);
            final CandyWakeWordService s = CandyWakeWordService.instance;
            if (s == null) {
                return;
            }
            s.handler.post(new Runnable() { // from class: com.candy.assistant.CandyWakeWordService$Companion$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    CandyWakeWordService.Companion.holdMic$lambda$2(hold, s);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void holdMic$lambda$2(boolean $hold, CandyWakeWordService $s) {
            if ($hold) {
                $s.pauseListening();
            } else {
                if ($s.destroyed || $s.sessionOn()) {
                    return;
                }
                $s.scheduleListen(0L);
            }
        }

        public final boolean modelReady(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new File(new File(context.getApplicationContext().getFilesDir(), "vosk-model"), ".ok").exists();
        }

        public final String problem(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Context c = context.getApplicationContext();
            Intrinsics.checkNotNull(c);
            if (!isEnabled(c)) {
                return "OFF hai - tap karke ON karo";
            }
            if (c.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                return "Microphone permission nahi hai (Settings > Apps > Candy > Permissions > Microphone)";
            }
            if (!getRunning()) {
                return "Service chal nahi rahi - Candy app khol kar ON/OFF karo";
            }
            if (Settings.canDrawOverlays(c)) {
                return null;
            }
            return "'Display over other apps' OFF hai - lock screen / background me Candy nahi khulegi";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void clearOldCustomName(Context context) {
            try {
                SharedPreferences p = context.getSharedPreferences("mira_settings", 0);
                if (p.contains(CandyWakeWordService.OLD_CUSTOM_PREF)) {
                    p.edit().remove(CandyWakeWordService.OLD_CUSTOM_PREF).apply();
                }
            } catch (Exception e) {
            }
        }

        public final boolean getRunning() {
            return CandyWakeWordService.running;
        }

        public final String getStatus() {
            return CandyWakeWordService.status;
        }

        public final void setStatus(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            CandyWakeWordService.status = str;
        }

        public final void reload() {
            final CandyWakeWordService s = CandyWakeWordService.instance;
            if (s == null) {
                return;
            }
            s.handler.post(new Runnable() { // from class: com.candy.assistant.CandyWakeWordService$Companion$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    CandyWakeWordService.Companion.reload$lambda$3(s);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void reload$lambda$3(CandyWakeWordService $s) {
            if ($s.destroyed || $s.sessionOn()) {
                return;
            }
            $s.pauseListening();
            $s.scheduleListen(0L);
        }

        public final boolean isEnabled(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return AssistantState.INSTANCE.wakeEnabled(context);
        }

        public final void setEnabled(Context context, boolean on) {
            Intrinsics.checkNotNullParameter(context, "context");
            AssistantState.INSTANCE.setWakeEnabled(context, on);
            if (on) {
                start(context);
            } else {
                stop(context);
            }
        }

        public final void start(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (AssistantState.INSTANCE.wakeEnabled(context) && !getRunning() && context.checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
                try {
                    Context app = context.getApplicationContext();
                    app.startForegroundService(new Intent(app, (Class<?>) CandyWakeWordService.class));
                } catch (Exception e) {
                }
            }
        }

        public final void stop(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                Context app = context.getApplicationContext();
                app.stopService(new Intent(app, (Class<?>) CandyWakeWordService.class));
            } catch (Exception e) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void acquireCpuLock() {
        try {
            PowerManager.WakeLock it = this.cpuLock;
            if (it == null) {
                Object systemService = getSystemService("power");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
                it = ((PowerManager) systemService).newWakeLock(1, "Candy:HeyCandyListen");
                it.setReferenceCounted(false);
                this.cpuLock = it;
            }
            it.acquire(1800000L);
        } catch (Exception e) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void releaseCpuLock() {
        try {
            PowerManager.WakeLock it = this.cpuLock;
            if (it != null && it.isHeld()) {
                it.release();
            }
        } catch (Exception e) {
        }
        this.cpuLock = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean sessionReallyAlive() {
        if (CandyInPlaceSession.INSTANCE.getRunning()) {
            return true;
        }
        CandyLiveClient shared = CandyLiveClient.INSTANCE.getShared();
        return shared != null && shared.getUserWantsRunning();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean sessionOn() {
        return AssistantState.INSTANCE.sessionActive(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit stateListener$lambda$2(CandyWakeWordService this$0, AssistantMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (!this$0.destroyed) {
            switch (WhenMappings.$EnumSwitchMapping$0[mode.ordinal()]) {
                case 1:
                case 2:
                    status = "Candy session chal raha hai";
                    this$0.pauseListening();
                    break;
                case 3:
                    this$0.micFailures = 0;
                    this$0.fired = false;
                    this$0.scheduleListen(0L);
                    break;
                case 4:
                    this$0.pauseListening();
                    status = "Hey Candy OFF hai";
                    this$0.stopSelf();
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void restart$lambda$3(CandyWakeWordService this$0) {
        this$0.restartQueued = false;
        this$0.startListening();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        INSTANCE.clearOldCustomName(this);
        instance = this;
        AssistantState.INSTANCE.addListener(this.stateListener);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, ACTION_EXIT)) {
            INSTANCE.exitCompletely(this);
            stopSelf();
            return 2;
        }
        try {
            Object systemService = getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager manager = (NotificationManager) systemService;
            manager.createNotificationChannel(new NotificationChannel("mira_wake", "Hey Candy wake word", 2));
            PendingIntent open = PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) MainActivity.class), 201326592);
            PendingIntent exitPi = PendingIntent.getService(this, 7, new Intent(this, (Class<?>) CandyWakeWordService.class).setAction(ACTION_EXIT), 201326592);
            Notification.Action exitAction = new Notification.Action.Builder(Icon.createWithResource(this, android.R.drawable.ic_menu_close_clear_cancel), "Exit", exitPi).build();
            Intrinsics.checkNotNullExpressionValue(exitAction, "build(...)");
            Notification.Builder $this$onStartCommand_u24lambda_u244 = new Notification.Builder(this, "mira_wake").setContentTitle("Candy Abhi So😴 Rhi Hai").setContentText("Hey Candy Bolo — Candy Jaag Jayegi 🥰").setSmallIcon(android.R.drawable.ic_btn_speak_now).setContentIntent(open).addAction(exitAction).setOngoing(true).setOnlyAlertOnce(true);
            if (Build.VERSION.SDK_INT >= 31) {
                $this$onStartCommand_u24lambda_u244.setForegroundServiceBehavior(1);
            }
            Notification notification = $this$onStartCommand_u24lambda_u244.build();
            Intrinsics.checkNotNullExpressionValue(notification, "build(...)");
            if (Build.VERSION.SDK_INT >= 30) {
                startForeground(NOTIFICATION_ID, notification, 128);
            } else {
                startForeground(NOTIFICATION_ID, notification);
            }
            running = true;
            if (INSTANCE.isEnabled(this) && checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
                this.handler.removeCallbacks(this.watchdog);
                this.handler.postDelayed(this.watchdog, AssistantStateMachine.QUIET_SLEEP_MS);
                if (sessionOn()) {
                    pauseListening();
                } else if (!this.micRun && !this.restartQueued) {
                    acquireCpuLock();
                    scheduleListen(200L);
                }
                return 1;
            }
            try {
                stopForeground(true);
            } catch (Exception e) {
            }
            running = false;
            stopSelf();
            return 2;
        } catch (Exception e2) {
            notifyStopped();
            stopSelf();
            return 2;
        }
    }

    private final void notifyStopped() {
        try {
            Object systemService = getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager manager = (NotificationManager) systemService;
            manager.createNotificationChannel(new NotificationChannel("mira_wake_alert", "Hey Candy alert", 3));
            PendingIntent open = PendingIntent.getActivity(this, 2, new Intent(this, (Class<?>) MainActivity.class).addFlags(268435456), 201326592);
            Notification n = new Notification.Builder(this, "mira_wake_alert").setContentTitle("Hey Candy ruk gaya").setContentText("Tap karo - Candy dobara sunna shuru kar degi").setSmallIcon(android.R.drawable.ic_btn_speak_now).setContentIntent(open).setAutoCancel(true).build();
            Intrinsics.checkNotNullExpressionValue(n, "build(...)");
            manager.notify(4714, n);
        } catch (Exception e) {
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.destroyed = true;
        running = false;
        if (instance == this) {
            instance = null;
        }
        releaseCpuLock();
        CandyInPlaceSession.stopIfRunning$default(CandyInPlaceSession.INSTANCE, null, 1, null);
        this.handler.removeCallbacksAndMessages(null);
        AssistantState.INSTANCE.removeListener(this.stateListener);
        stopMic();
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scheduleListen(long delayMs) {
        if (this.destroyed) {
            return;
        }
        this.handler.removeCallbacks(this.restart);
        this.restartQueued = true;
        this.handler.postDelayed(this.restart, delayMs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pauseListening() {
        stopMic();
        this.handler.removeCallbacks(this.restart);
        this.restartQueued = false;
    }

    private final void startListening() {
        if (this.destroyed || sessionOn() || this.micRun || enrolling) {
            return;
        }
        if (!AssistantState.INSTANCE.shouldWakeListen(this)) {
            status = "Hey Candy OFF hai";
        } else if (checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            status = "Microphone permission band hai (Settings > Apps > Candy > Permissions > Microphone > Allow)";
            scheduleListen(5000L);
        } else {
            startMic();
        }
    }

    private final AudioRecord openMic() {
        int minRaw = AudioRecord.getMinBufferSize(16000, 16, 2);
        int size = Math.max((minRaw > 0 ? minRaw : 0) * 2, 64000);
        String err = "";
        int length = this.MIC_SOURCES.length;
        for (int k = 0; k < length; k++) {
            int idx = (this.srcIdx + k) % this.MIC_SOURCES.length;
            AudioRecord r = null;
            try {
                r = new AudioRecord(this.MIC_SOURCES[idx], 16000, 16, 2, size);
                if (r.getState() == 1) {
                    this.srcIdx = idx;
                    return r;
                }
                err = "source " + this.MIC_SOURCES[idx] + " init nahi hua";
            } catch (Throwable t) {
                int i = this.MIC_SOURCES[idx];
                String simpleName = t.getClass().getSimpleName();
                String message = t.getMessage();
                if (message == null) {
                    message = "";
                }
                err = "source " + i + ": " + simpleName + " " + message;
            }
            if (r != null) {
                try {
                    r.release();
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        }
        throw new IllegalStateException("mic busy (" + err + ")");
    }

    private final void startMic() {
        this.silentSince = 0L;
        this.lastBeatAt = System.currentTimeMillis();
        this.micGen++;
        final int gen = this.micGen;
        this.micRun = true;
        this.fired = false;
        Thread t = new Thread(new Runnable() { // from class: com.candy.assistant.CandyWakeWordService$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                CandyWakeWordService.startMic$lambda$12(CandyWakeWordService.this, gen);
            }
        });
        this.micThread = t;
        t.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:103:0x0220 A[Catch: all -> 0x01c8, TRY_LEAVE, TryCatch #19 {all -> 0x01c8, blocks: (B:76:0x01ad, B:78:0x01ba, B:80:0x01be, B:91:0x01ea, B:92:0x0202, B:97:0x0213, B:100:0x0219, B:103:0x0220, B:116:0x0258, B:109:0x023d), top: B:423:0x01ad }] */
    /* JADX WARN: Code duplicated, block: B:105:0x022e  */
    /* JADX WARN: Code duplicated, block: B:109:0x023d A[Catch: all -> 0x01c8, TRY_ENTER, TRY_LEAVE, TryCatch #19 {all -> 0x01c8, blocks: (B:76:0x01ad, B:78:0x01ba, B:80:0x01be, B:91:0x01ea, B:92:0x0202, B:97:0x0213, B:100:0x0219, B:103:0x0220, B:116:0x0258, B:109:0x023d), top: B:423:0x01ad }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0246 A[Catch: all -> 0x07d7, TRY_ENTER, TRY_LEAVE, TryCatch #24 {all -> 0x07d7, blocks: (B:85:0x01d1, B:94:0x0209, B:118:0x0265, B:106:0x0235, B:111:0x0246), top: B:432:0x01d1 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0258 A[Catch: all -> 0x01c8, TRY_ENTER, TRY_LEAVE, TryCatch #19 {all -> 0x01c8, blocks: (B:76:0x01ad, B:78:0x01ba, B:80:0x01be, B:91:0x01ea, B:92:0x0202, B:97:0x0213, B:100:0x0219, B:103:0x0220, B:116:0x0258, B:109:0x023d), top: B:423:0x01ad }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0281  */
    /* JADX WARN: Code duplicated, block: B:129:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:132:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:137:0x02db  */
    /* JADX WARN: Code duplicated, block: B:138:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:140:0x02e0 A[Catch: all -> 0x03d5, TryCatch #23 {all -> 0x03d5, blocks: (B:125:0x02a0, B:127:0x02a5, B:133:0x02cc, B:135:0x02d4, B:140:0x02e0, B:142:0x02f2, B:147:0x031d, B:149:0x0337, B:154:0x0345, B:156:0x035b, B:165:0x03cd, B:196:0x0427, B:201:0x046f, B:231:0x04f8, B:233:0x0536, B:235:0x055b), top: B:430:0x02a0 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:144:0x0318  */
    /* JADX WARN: Code duplicated, block: B:145:0x031a  */
    /* JADX WARN: Code duplicated, block: B:147:0x031d A[Catch: all -> 0x03d5, TryCatch #23 {all -> 0x03d5, blocks: (B:125:0x02a0, B:127:0x02a5, B:133:0x02cc, B:135:0x02d4, B:140:0x02e0, B:142:0x02f2, B:147:0x031d, B:149:0x0337, B:154:0x0345, B:156:0x035b, B:165:0x03cd, B:196:0x0427, B:201:0x046f, B:231:0x04f8, B:233:0x0536, B:235:0x055b), top: B:430:0x02a0 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0335  */
    /* JADX WARN: Code duplicated, block: B:151:0x0340  */
    /* JADX WARN: Code duplicated, block: B:152:0x0342  */
    /* JADX WARN: Code duplicated, block: B:154:0x0345 A[Catch: all -> 0x03d5, TryCatch #23 {all -> 0x03d5, blocks: (B:125:0x02a0, B:127:0x02a5, B:133:0x02cc, B:135:0x02d4, B:140:0x02e0, B:142:0x02f2, B:147:0x031d, B:149:0x0337, B:154:0x0345, B:156:0x035b, B:165:0x03cd, B:196:0x0427, B:201:0x046f, B:231:0x04f8, B:233:0x0536, B:235:0x055b), top: B:430:0x02a0 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0359  */
    /* JADX WARN: Code duplicated, block: B:165:0x03cd A[Catch: all -> 0x03d5, TRY_LEAVE, TryCatch #23 {all -> 0x03d5, blocks: (B:125:0x02a0, B:127:0x02a5, B:133:0x02cc, B:135:0x02d4, B:140:0x02e0, B:142:0x02f2, B:147:0x031d, B:149:0x0337, B:154:0x0345, B:156:0x035b, B:165:0x03cd, B:196:0x0427, B:201:0x046f, B:231:0x04f8, B:233:0x0536, B:235:0x055b), top: B:430:0x02a0 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:172:0x03e3 A[Catch: all -> 0x07ad, TryCatch #7 {all -> 0x07ad, blocks: (B:170:0x03d9, B:172:0x03e3, B:184:0x0406, B:188:0x0411, B:193:0x041f, B:198:0x044a, B:218:0x049a, B:225:0x04bf, B:239:0x05b5), top: B:399:0x03d9 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:175:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:178:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:179:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:182:0x0401  */
    /* JADX WARN: Code duplicated, block: B:183:0x0404  */
    /* JADX WARN: Code duplicated, block: B:186:0x040c  */
    /* JADX WARN: Code duplicated, block: B:187:0x040f  */
    /* JADX WARN: Code duplicated, block: B:190:0x0419  */
    /* JADX WARN: Code duplicated, block: B:191:0x041b  */
    /* JADX WARN: Code duplicated, block: B:201:0x046f A[Catch: all -> 0x03d5, TRY_ENTER, TRY_LEAVE, TryCatch #23 {all -> 0x03d5, blocks: (B:125:0x02a0, B:127:0x02a5, B:133:0x02cc, B:135:0x02d4, B:140:0x02e0, B:142:0x02f2, B:147:0x031d, B:149:0x0337, B:154:0x0345, B:156:0x035b, B:165:0x03cd, B:196:0x0427, B:201:0x046f, B:231:0x04f8, B:233:0x0536, B:235:0x055b), top: B:430:0x02a0 }] */
    /* JADX WARN: Code duplicated, block: B:204:0x0475  */
    /* JADX WARN: Code duplicated, block: B:213:0x048f  */
    /* JADX WARN: Code duplicated, block: B:214:0x0491  */
    /* JADX WARN: Code duplicated, block: B:216:0x0494  */
    /* JADX WARN: Code duplicated, block: B:221:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:223:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:227:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:228:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:233:0x0536 A[Catch: all -> 0x03d5, TryCatch #23 {all -> 0x03d5, blocks: (B:125:0x02a0, B:127:0x02a5, B:133:0x02cc, B:135:0x02d4, B:140:0x02e0, B:142:0x02f2, B:147:0x031d, B:149:0x0337, B:154:0x0345, B:156:0x035b, B:165:0x03cd, B:196:0x0427, B:201:0x046f, B:231:0x04f8, B:233:0x0536, B:235:0x055b), top: B:430:0x02a0 }] */
    /* JADX WARN: Code duplicated, block: B:245:0x05d5 A[Catch: all -> 0x0764, TRY_LEAVE, TryCatch #2 {all -> 0x0764, blocks: (B:241:0x05b9, B:243:0x05ca, B:244:0x05d2, B:245:0x05d5, B:252:0x05e3, B:253:0x05fc), top: B:390:0x05b9 }] */
    /* JADX WARN: Code duplicated, block: B:247:0x05da  */
    /* JADX WARN: Code duplicated, block: B:248:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:263:0x0689  */
    /* JADX WARN: Code duplicated, block: B:265:0x068c A[Catch: all -> 0x07ce, TryCatch #21 {all -> 0x07ce, blocks: (B:255:0x0631, B:256:0x065e, B:258:0x0671, B:260:0x067c, B:265:0x068c, B:267:0x0693, B:268:0x06a8, B:270:0x06b0, B:273:0x0706, B:280:0x071f, B:276:0x070f, B:289:0x07b3, B:290:0x07cd), top: B:426:0x0631 }] */
    /* JADX WARN: Code duplicated, block: B:267:0x0693 A[Catch: all -> 0x07ce, LOOP:5: B:266:0x0691->B:267:0x0693, LOOP_END, TryCatch #21 {all -> 0x07ce, blocks: (B:255:0x0631, B:256:0x065e, B:258:0x0671, B:260:0x067c, B:265:0x068c, B:267:0x0693, B:268:0x06a8, B:270:0x06b0, B:273:0x0706, B:280:0x071f, B:276:0x070f, B:289:0x07b3, B:290:0x07cd), top: B:426:0x0631 }] */
    /* JADX WARN: Code duplicated, block: B:275:0x070c  */
    /* JADX WARN: Code duplicated, block: B:276:0x070f A[Catch: all -> 0x07ce, TryCatch #21 {all -> 0x07ce, blocks: (B:255:0x0631, B:256:0x065e, B:258:0x0671, B:260:0x067c, B:265:0x068c, B:267:0x0693, B:268:0x06a8, B:270:0x06b0, B:273:0x0706, B:280:0x071f, B:276:0x070f, B:289:0x07b3, B:290:0x07cd), top: B:426:0x0631 }] */
    /* JADX WARN: Code duplicated, block: B:278:0x071a  */
    /* JADX WARN: Code duplicated, block: B:279:0x071d  */
    /* JADX WARN: Code duplicated, block: B:298:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:335:0x0894  */
    /* JADX WARN: Code duplicated, block: B:336:0x0897  */
    /* JADX WARN: Code duplicated, block: B:339:0x08d1 A[Catch: all -> 0x0937, TRY_LEAVE, TryCatch #13 {all -> 0x0937, blocks: (B:333:0x0886, B:337:0x0898, B:339:0x08d1, B:343:0x08f9, B:345:0x08ff), top: B:411:0x0886 }] */
    /* JADX WARN: Code duplicated, block: B:345:0x08ff A[Catch: all -> 0x0937, TRY_LEAVE, TryCatch #13 {all -> 0x0937, blocks: (B:333:0x0886, B:337:0x0898, B:339:0x08d1, B:343:0x08f9, B:345:0x08ff), top: B:411:0x0886 }] */
    /* JADX WARN: Code duplicated, block: B:348:0x0910 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:351:0x0918 A[Catch: Exception -> 0x091e, DONT_GENERATE, TRY_LEAVE, TryCatch #9 {Exception -> 0x091e, blocks: (B:349:0x0913, B:351:0x0918), top: B:403:0x0913 }] */
    /* JADX WARN: Code duplicated, block: B:356:0x0924 A[Catch: Exception -> 0x092a, DONT_GENERATE, TRY_LEAVE, TryCatch #3 {Exception -> 0x092a, blocks: (B:354:0x091f, B:356:0x0924), top: B:392:0x091f }] */
    /* JADX WARN: Code duplicated, block: B:409:0x092e A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:421:0x0804 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:440:0x07fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:447:0x07b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:448:0x0779 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:449:0x0766 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:450:0x044a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:451:0x0427 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:452:0x0534 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:453:0x04f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:454:0x05b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:455:0x05ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:456:0x055b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:457:0x065e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:458:0x0702 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:459:0x06fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:460:0x05ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:461:0x06b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:462:0x041f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:475:0x0387 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:476:0x03c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:477:0x039e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:478:0x02d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:479:0x02a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:491:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static final void startMic$lambda$12(CandyWakeWordService this$0, int $gen) {
        String str;
        String message;
        String str2;
        AudioRecord mic;
        AudioRecord audioRecord;
        boolean nz;
        int k;
        int keepLen;
        double sq;
        int q;
        int z;
        boolean stepped;
        float s2;
        int keepLen2;
        String str3;
        byte[] keep;
        WakeEngine engine;
        double dSqrt;
        float s0;
        float s1;
        boolean mediaOn;
        float thr;
        int i;
        int i2;
        int i3;
        int hits;
        int i4;
        double low;
        int i5;
        double peak;
        boolean z2;
        String lastReject;
        String str4;
        String tag;
        double d;
        Decision dec;
        String str5;
        String str6;
        boolean lockOn;
        int keepLen3;
        String str7;
        int keepLen4;
        byte[] last;
        int i6;
        double median;
        int filled;
        WakeEngine engine2;
        float now;
        long tNow;
        boolean z3;
        int lvl;
        boolean z4;
        String str8;
        boolean z5;
        String str9;
        StringBuilder sbAppend;
        final CandyWakeWordService candyWakeWordService = this$0;
        String str10 = "state ";
        String str11 = "Video / reel ki awaaz lagi - ignore kiya";
        String str12 = "Awaaz bahut dheemi thi - ignore kiya";
        String str13 = "run";
        String str14 = " ";
        AudioRecord audioRecord2 = null;
        AutoCloseable model = null;
        String stage = "model";
        try {
            Process.setThreadPriority(-19);
        } catch (Throwable th) {
        }
        try {
            try {
                if (!INSTANCE.modelReady(candyWakeWordService)) {
                    INSTANCE.downloadModel(candyWakeWordService);
                    if (StringsKt.isBlank(modelError)) {
                        int i7 = modelPct;
                        sbAppend = new StringBuilder().append("Speech model download ho raha hai ").append(i7 >= 0 && i7 < 101 ? modelPct + "%" : "").append(" - internet chalu rakho, phir Hey Candy sunegi");
                    } else {
                        sbAppend = new StringBuilder().append("Speech model download fail: ").append(modelError);
                    }
                    status = sbAppend.toString();
                    if (startMic$lambda$12$alive(this$0, $gen)) {
                        candyWakeWordService.micRun = false;
                        candyWakeWordService.handler.post(new Runnable() { // from class: com.candy.assistant.CandyWakeWordService$$ExternalSyntheticLambda2
                            @Override // java.lang.Runnable
                            public final void run() {
                                this$0.scheduleListen(AssistantStateMachine.STOP_TIMEOUT_MS);
                            }
                        });
                    }
                    if (candyWakeWordService.micRec == null) {
                        candyWakeWordService.micRec = null;
                        return;
                    }
                    return;
                }
                WakeEngine engine3 = new VoskWakeEngine(candyWakeWordService);
                model = engine3;
                try {
                    if (VoiceLock.INSTANCE.active(candyWakeWordService)) {
                        if (!INSTANCE.modelReady(candyWakeWordService)) {
                            INSTANCE.downloadModel(candyWakeWordService);
                        }
                        if (!VoskShared.INSTANCE.speakerReady(candyWakeWordService) && !VoskShared.INSTANCE.getSpeakerBusy()) {
                            new Thread(new Runnable() { // from class: com.candy.assistant.CandyWakeWordService$$ExternalSyntheticLambda3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    CandyWakeWordService.startMic$lambda$12$lambda$6(this$0);
                                }
                            }).start();
                        }
                    }
                    stage = "mic";
                    if (!AssistantState.INSTANCE.shouldWakeListen(candyWakeWordService)) {
                        if (startMic$lambda$12$alive(this$0, $gen)) {
                            candyWakeWordService.micRun = false;
                        }
                        if (candyWakeWordService.micRec == null) {
                            candyWakeWordService.micRec = null;
                        }
                        try {
                            model.close();
                            Unit unit = Unit.INSTANCE;
                        } catch (Throwable th2) {
                        }
                        return;
                    }
                    AudioRecord mic2 = this$0.openMic();
                    audioRecord2 = mic2;
                    try {
                        candyWakeWordService.micRec = mic2;
                        stage = "startRecording";
                        mic2.startRecording();
                        if (mic2.getRecordingState() == 3) {
                            stage = "run";
                            try {
                                candyWakeWordService.micFailures = 0;
                                candyWakeWordService.lastFailure = "";
                                status = "Sun rahi hai ✓ (\"Hey Candy\" bolo) - " + engine3.getEngineName();
                                byte[] buf = new byte[1600];
                                short[] chunk = new short[VoskWakeEngine.CHUNK];
                                int filled2 = 0;
                                float s3 = 0.0f;
                                float s4 = 0.0f;
                                float thr2 = 0.0f;
                                float best = 0.0f;
                                long bestAt = 0;
                                long diagAt = 0;
                                int badReads = 0;
                                long warmUntil = System.currentTimeMillis() + 3000;
                                int gate = 0;
                                str = "";
                                try {
                                    byte[] keep2 = new byte[KEEP_BYTES];
                                    int keepPos = 0;
                                    int z6 = 0;
                                    try {
                                        double[] peaks = new double[40];
                                        int peakPos = 0;
                                        String stage2 = "";
                                        try {
                                            while (startMic$lambda$12$alive(this$0, $gen)) {
                                                try {
                                                    int filled3 = filled2;
                                                    int filled4 = gate + 1;
                                                    str13 = str13;
                                                    if (filled4 >= 20) {
                                                        try {
                                                            gate = 0;
                                                            if (!AssistantState.INSTANCE.shouldWakeListen(candyWakeWordService) && !enrolling) {
                                                                candyWakeWordService.micRun = false;
                                                                mic = candyWakeWordService.micRec;
                                                                audioRecord = audioRecord2;
                                                                if (mic == audioRecord) {
                                                                    candyWakeWordService.micRec = null;
                                                                }
                                                                if (audioRecord != null) {
                                                                    try {
                                                                        audioRecord.stop();
                                                                        Unit unit2 = Unit.INSTANCE;
                                                                    } catch (Exception e) {
                                                                    }
                                                                }
                                                                if (audioRecord != null) {
                                                                    try {
                                                                        audioRecord.release();
                                                                        Unit unit3 = Unit.INSTANCE;
                                                                    } catch (Exception e2) {
                                                                    }
                                                                }
                                                                model.close();
                                                                Unit unit4 = Unit.INSTANCE;
                                                                return;
                                                            }
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            candyWakeWordService = candyWakeWordService;
                                                            str14 = str14;
                                                            stage = stage;
                                                        }
                                                    } else {
                                                        gate = filled4;
                                                    }
                                                    try {
                                                        int n = mic2.read(buf, 0, buf.length);
                                                        if (n <= 0) {
                                                            AudioRecord mic3 = mic2;
                                                            int badReads2 = badReads + 1;
                                                            if (badReads2 >= 8) {
                                                                throw new IllegalStateException("AudioRecord read failed: " + n);
                                                            }
                                                            badReads = badReads2;
                                                            filled2 = filled3;
                                                            mic2 = mic3;
                                                        } else {
                                                            AudioRecord mic4 = mic2;
                                                            badReads = 0;
                                                            WakeEngine engine4 = engine3;
                                                            candyWakeWordService.lastBeatAt = System.currentTimeMillis();
                                                            boolean nz2 = false;
                                                            for (int k2 = 0; k2 < n; k2++) {
                                                                if (buf[k2] != 0) {
                                                                    nz2 = true;
                                                                    if (nz2) {
                                                                        nz = nz2;
                                                                        this$0.silentSince = 0L;
                                                                    } else {
                                                                        nz = nz2;
                                                                        if (this$0.silentSince == 0) {
                                                                            this$0.silentSince = this$0.lastBeatAt;
                                                                        } else {
                                                                            if (this$0.lastBeatAt - this$0.silentSince <= AssistantStateMachine.BACKOFF_BASE_MS) {
                                                                                candyWakeWordService = this$0;
                                                                                str14 = str14;
                                                                                audioRecord2 = audioRecord2;
                                                                                model = model;
                                                                                candyWakeWordService.silentSince = 0L;
                                                                                throw new IllegalStateException("mic silenced");
                                                                            }
                                                                            th = th;
                                                                            stage = stage;
                                                                            model = model;
                                                                            audioRecord2 = audioRecord2;
                                                                        }
                                                                    }
                                                                    for (k = 0; k < n; k++) {
                                                                        keep2[keepPos] = buf[k];
                                                                        keepPos = (keepPos + 1) % keep2.length;
                                                                    }
                                                                    int k3 = keep2.length;
                                                                    keepLen = Math.min(k3, z6 + n);
                                                                    sq = 0.0d;
                                                                    q = 0;
                                                                    z = 0;
                                                                    stepped = false;
                                                                    s2 = thr2;
                                                                    while (true) {
                                                                        model = model;
                                                                        audioRecord2 = audioRecord2;
                                                                        if (z + 1 < n) {
                                                                            try {
                                                                                n = n;
                                                                                short sv = (short) ((buf[z] & KotlinVersion.MAX_COMPONENT_VALUE) | (buf[z + 1] << 8));
                                                                                str14 = str14;
                                                                                keep2 = keep2;
                                                                                keepLen = keepLen;
                                                                                sq += ((double) sv) * ((double) sv);
                                                                                q++;
                                                                                z += 2;
                                                                                filled = filled3 + 1;
                                                                                try {
                                                                                    chunk[filled3] = sv;
                                                                                    if (filled == chunk.length) {
                                                                                        filled3 = 0;
                                                                                        engine2 = engine4;
                                                                                        now = engine2.feed(chunk);
                                                                                        s2 = s4;
                                                                                        s4 = s3;
                                                                                        s3 = now;
                                                                                        stepped = true;
                                                                                        tNow = System.currentTimeMillis();
                                                                                        if (tNow - bestAt > AssistantStateMachine.EVENT_AFTER_USER_OFF_MS) {
                                                                                            best = 0.0f;
                                                                                        }
                                                                                        if (now > best) {
                                                                                            best = now;
                                                                                            bestAt = tNow;
                                                                                        }
                                                                                        if (tNow - diagAt > 500) {
                                                                                            diagAt = tNow;
                                                                                            if (peaks.length == 0) {
                                                                                                z3 = true;
                                                                                            } else {
                                                                                                z3 = false;
                                                                                            }
                                                                                            if (z3) {
                                                                                                lvl = 0;
                                                                                            } else {
                                                                                                lvl = (int) peaks[((peakPos + peaks.length) - 1) % peaks.length];
                                                                                            }
                                                                                            String str15 = String.format("Sun rahi hai ✓ (\"Hey Candy\" bolo) | mic %d", Arrays.copyOf(new Object[]{Integer.valueOf(lvl)}, 1));
                                                                                            Intrinsics.checkNotNullExpressionValue(str15, "format(...)");
                                                                                            if (engine2.getHeard().length() > 0) {
                                                                                                z4 = true;
                                                                                            } else {
                                                                                                z4 = false;
                                                                                            }
                                                                                            if (z4) {
                                                                                                str8 = " | suna: " + engine2.getHeard();
                                                                                            } else {
                                                                                                str8 = str;
                                                                                            }
                                                                                            if (stage2.length() > 0) {
                                                                                                z5 = true;
                                                                                            } else {
                                                                                                z5 = false;
                                                                                            }
                                                                                            if (z5) {
                                                                                                str9 = " | last: " + stage2;
                                                                                            } else {
                                                                                                str9 = str;
                                                                                            }
                                                                                            status = str15 + str8 + str9;
                                                                                            s2 = s2;
                                                                                            q = q;
                                                                                            engine4 = engine2;
                                                                                        } else {
                                                                                            engine4 = engine2;
                                                                                        }
                                                                                    } else {
                                                                                        filled3 = filled;
                                                                                    }
                                                                                } catch (Throwable th4) {
                                                                                    th = th4;
                                                                                    candyWakeWordService = this$0;
                                                                                    stage = stage;
                                                                                    model = model;
                                                                                    audioRecord2 = audioRecord2;
                                                                                    str14 = str14;
                                                                                    Throwable t = th;
                                                                                    String simpleName = t.getClass().getSimpleName();
                                                                                    message = t.getMessage();
                                                                                    if (message == null) {
                                                                                        str2 = str;
                                                                                    } else {
                                                                                        str2 = message;
                                                                                    }
                                                                                    candyWakeWordService.lastFailure = StringsKt.trim((CharSequence) (stage + ": " + simpleName + str14 + StringsKt.take(str2, 60))).toString();
                                                                                    if (!Intrinsics.areEqual(stage, str13)) {
                                                                                        candyWakeWordService.srcIdx = (candyWakeWordService.srcIdx + 1) % candyWakeWordService.MIC_SOURCES.length;
                                                                                    }
                                                                                    VoiceDiag.INSTANCE.log(VoiceDiag.Ev.SERVICE, "mic/model fail " + candyWakeWordService.lastFailure);
                                                                                    if (startMic$lambda$12$alive(this$0, $gen)) {
                                                                                        candyWakeWordService.micRun = false;
                                                                                        candyWakeWordService.handler.post(new Runnable() { // from class: com.candy.assistant.CandyWakeWordService$$ExternalSyntheticLambda5
                                                                                            @Override // java.lang.Runnable
                                                                                            public final void run() {
                                                                                                this$0.onMicFailure();
                                                                                            }
                                                                                        });
                                                                                    }
                                                                                    if (model != null) {
                                                                                        try {
                                                                                        } catch (Throwable th5) {
                                                                                            return;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } catch (Throwable th6) {
                                                                                th = th6;
                                                                                str14 = str14;
                                                                            }
                                                                        } else {
                                                                            keepLen2 = keepLen;
                                                                            str3 = str14;
                                                                            keep = keep2;
                                                                            engine = engine4;
                                                                            if (q > 0) {
                                                                                dSqrt = Math.sqrt(sq / ((double) q));
                                                                            } else {
                                                                                dSqrt = 0.0d;
                                                                            }
                                                                            try {
                                                                                peaks[peakPos] = dSqrt;
                                                                                peakPos = (peakPos + 1) % peaks.length;
                                                                                if (stepped) {
                                                                                    mediaOn = this$0.mediaPlaying();
                                                                                    if (mediaOn) {
                                                                                        thr = WAKE_THRESHOLD_MEDIA;
                                                                                    } else {
                                                                                        thr = 0.3f;
                                                                                    }
                                                                                    s0 = s3;
                                                                                    if (s0 >= thr) {
                                                                                        i = 1;
                                                                                    } else {
                                                                                        i = 0;
                                                                                    }
                                                                                    s1 = s4;
                                                                                    if (s1 >= thr) {
                                                                                        i2 = 1;
                                                                                    } else {
                                                                                        i2 = 0;
                                                                                    }
                                                                                    int i8 = i + i2;
                                                                                    if (s2 >= thr) {
                                                                                        i3 = 1;
                                                                                    } else {
                                                                                        i3 = 0;
                                                                                    }
                                                                                    hits = i8 + i3;
                                                                                    if (mediaOn) {
                                                                                        i4 = 3;
                                                                                    } else {
                                                                                        i4 = 2;
                                                                                    }
                                                                                    if (hits >= i4) {
                                                                                        if (System.currentTimeMillis() < warmUntil) {
                                                                                            engine.reset();
                                                                                            s4 = 0.0f;
                                                                                            candyWakeWordService = this$0;
                                                                                            thr2 = 0.0f;
                                                                                            engine3 = engine;
                                                                                            s3 = 0.0f;
                                                                                            keep2 = keep;
                                                                                            filled2 = filled3;
                                                                                            mic2 = mic4;
                                                                                            z6 = keepLen2;
                                                                                            str10 = str10;
                                                                                            str11 = str11;
                                                                                            model = model;
                                                                                            audioRecord2 = audioRecord2;
                                                                                            str14 = str3;
                                                                                        } else {
                                                                                            float s5 = Math.max(s1, s2);
                                                                                            float calledScore = Math.max(s0, s5);
                                                                                            engine.reset();
                                                                                            low = Double.MAX_VALUE;
                                                                                            peak = 0.0d;
                                                                                            for (double p : peaks) {
                                                                                                if (p > peak) {
                                                                                                    peak = p;
                                                                                                }
                                                                                                if (p <= 0.5d && p < low) {
                                                                                                    low = p;
                                                                                                }
                                                                                            }
                                                                                            if (low == Double.MAX_VALUE) {
                                                                                                z2 = true;
                                                                                            } else {
                                                                                                z2 = false;
                                                                                            }
                                                                                            if (z2) {
                                                                                                low = 1.0d;
                                                                                            }
                                                                                            double low2 = low;
                                                                                            lastReject = stage2;
                                                                                            String str16 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(calledScore)}, 1));
                                                                                            Intrinsics.checkNotNullExpressionValue(str16, "format(...)");
                                                                                            int i9 = (int) peak;
                                                                                            int i10 = (int) low2;
                                                                                            if (mediaOn) {
                                                                                                str4 = " media";
                                                                                            } else {
                                                                                                str4 = str;
                                                                                            }
                                                                                            tag = "score=" + str16 + " peak=" + i9 + " low=" + i10 + str4;
                                                                                            if (mediaOn) {
                                                                                                d = WAKE_MIN_PEAK_MEDIA;
                                                                                            } else {
                                                                                                d = WAKE_MIN_PEAK;
                                                                                            }
                                                                                            if (peak < d) {
                                                                                                status = str12;
                                                                                                stage2 = str12;
                                                                                                VoiceDiag.INSTANCE.log(VoiceDiag.Ev.WAKE_REJECTED, "too soft " + tag);
                                                                                                candyWakeWordService = this$0;
                                                                                                keep2 = keep;
                                                                                                filled2 = filled3;
                                                                                                mic2 = mic4;
                                                                                                thr2 = 0.0f;
                                                                                                z6 = keepLen2;
                                                                                                str10 = str10;
                                                                                                str11 = str11;
                                                                                                model = model;
                                                                                                audioRecord2 = audioRecord2;
                                                                                                str14 = str3;
                                                                                                s3 = 0.0f;
                                                                                                engine3 = engine;
                                                                                                s4 = 0.0f;
                                                                                            } else {
                                                                                                if (mediaOn) {
                                                                                                    double[] sorted = Arrays.copyOf(peaks, peaks.length);
                                                                                                    Intrinsics.checkNotNullExpressionValue(sorted, "copyOf(...)");
                                                                                                    ArraysKt.sort(sorted);
                                                                                                    median = sorted[sorted.length / 2];
                                                                                                    if (peak < median * WAKE_MEDIA_RISE) {
                                                                                                        status = str11;
                                                                                                        stage2 = str11;
                                                                                                        String str17 = str12;
                                                                                                        VoiceDiag.INSTANCE.log(VoiceDiag.Ev.WAKE_REJECTED, "steady media " + tag + " med=" + ((int) median));
                                                                                                        candyWakeWordService = this$0;
                                                                                                        keep2 = keep;
                                                                                                        filled2 = filled3;
                                                                                                        mic2 = mic4;
                                                                                                        thr2 = 0.0f;
                                                                                                        z6 = keepLen2;
                                                                                                        str10 = str10;
                                                                                                        str11 = str11;
                                                                                                        model = model;
                                                                                                        audioRecord2 = audioRecord2;
                                                                                                        str14 = str3;
                                                                                                        s3 = 0.0f;
                                                                                                        engine3 = engine;
                                                                                                        s4 = 0.0f;
                                                                                                        str12 = str17;
                                                                                                    }
                                                                                                }
                                                                                                candyWakeWordService = this$0;
                                                                                                try {
                                                                                                    dec = AssistantState.INSTANCE.canBegin(candyWakeWordService, StartSource.WAKE_WORD, AssistantState.OWNER_INPLACE);
                                                                                                    if (dec.getOk()) {
                                                                                                        str6 = str10;
                                                                                                        if (!VoiceLock.INSTANCE.active(candyWakeWordService) && VoskShared.INSTANCE.speakerReady(candyWakeWordService) && INSTANCE.modelReady(candyWakeWordService)) {
                                                                                                            lockOn = true;
                                                                                                        } else {
                                                                                                            lockOn = false;
                                                                                                        }
                                                                                                        if (lockOn) {
                                                                                                            keepLen4 = keepLen2;
                                                                                                            last = new byte[keepLen4];
                                                                                                            i6 = 0;
                                                                                                            while (i6 < keepLen4) {
                                                                                                                int i11 = (keepPos - keepLen4) + i6;
                                                                                                                int keepLen5 = keepLen4;
                                                                                                                int keepLen6 = keep.length;
                                                                                                                last[i6] = keep[(i11 + keepLen6) % keep.length];
                                                                                                                i6++;
                                                                                                                keepLen4 = keepLen5;
                                                                                                            }
                                                                                                            keepLen3 = keepLen4;
                                                                                                            if (!candyWakeWordService.ownerSaid(last)) {
                                                                                                                status = "Awaaz match nahi hui • " + VoiceLock.INSTANCE.getLastNote();
                                                                                                                stage2 = "voice lock";
                                                                                                                VoiceDiag.INSTANCE.log(VoiceDiag.Ev.WAKE_REJECTED, VoiceLock.INSTANCE.getLastNote());
                                                                                                                candyWakeWordService = candyWakeWordService;
                                                                                                                str14 = str3;
                                                                                                                str10 = str6;
                                                                                                                keep2 = keep;
                                                                                                                filled2 = filled3;
                                                                                                                mic2 = mic4;
                                                                                                                thr2 = 0.0f;
                                                                                                                str11 = str11;
                                                                                                                model = model;
                                                                                                                audioRecord2 = audioRecord2;
                                                                                                                z6 = keepLen3;
                                                                                                                s3 = 0.0f;
                                                                                                                engine3 = engine;
                                                                                                                s4 = 0.0f;
                                                                                                                str12 = str12;
                                                                                                            }
                                                                                                        } else {
                                                                                                            keepLen3 = keepLen2;
                                                                                                        }
                                                                                                        VoiceDiag voiceDiag = VoiceDiag.INSTANCE;
                                                                                                        VoiceDiag.Ev ev = VoiceDiag.Ev.WAKE_OK;
                                                                                                        if (lockOn) {
                                                                                                            str7 = " voice-checked";
                                                                                                        } else if (VoiceLock.INSTANCE.active(candyWakeWordService)) {
                                                                                                            str7 = " speaker model not ready - session tools stay locked";
                                                                                                        } else {
                                                                                                            str7 = " lock off";
                                                                                                        }
                                                                                                        voiceDiag.log(ev, tag + str7);
                                                                                                        status = "Wake ✓";
                                                                                                        candyWakeWordService.micRun = false;
                                                                                                        candyWakeWordService.handler.post(new Runnable() { // from class: com.candy.assistant.CandyWakeWordService$$ExternalSyntheticLambda4
                                                                                                            @Override // java.lang.Runnable
                                                                                                            public final void run() {
                                                                                                                this$0.fire("");
                                                                                                            }
                                                                                                        });
                                                                                                        candyWakeWordService = candyWakeWordService;
                                                                                                        str14 = str3;
                                                                                                        str10 = str6;
                                                                                                        keep2 = keep;
                                                                                                        filled2 = filled3;
                                                                                                        mic2 = mic4;
                                                                                                        thr2 = 0.0f;
                                                                                                        str11 = str11;
                                                                                                        model = model;
                                                                                                        audioRecord2 = audioRecord2;
                                                                                                        z6 = keepLen3;
                                                                                                        s3 = 0.0f;
                                                                                                        stage2 = lastReject;
                                                                                                        engine3 = engine;
                                                                                                        s4 = 0.0f;
                                                                                                        str12 = str12;
                                                                                                    } else {
                                                                                                        switch (WhenMappings.$EnumSwitchMapping$1[dec.ordinal()]) {
                                                                                                            case 1:
                                                                                                                str5 = "Abhi session band hua hai - thodi der ruk kar sun rahi hoon";
                                                                                                                break;
                                                                                                            case 2:
                                                                                                                str5 = "Bar bar galat trigger hua - thodi der ruk kar sun rahi hoon";
                                                                                                                break;
                                                                                                            default:
                                                                                                                str5 = "Candy abhi on nahi ho sakti (" + dec.name() + ")";
                                                                                                                break;
                                                                                                        }
                                                                                                        status = str5;
                                                                                                        String str18 = str10;
                                                                                                        stage2 = str18 + dec.name();
                                                                                                        str14 = str3;
                                                                                                        try {
                                                                                                            VoiceDiag.INSTANCE.log(VoiceDiag.Ev.WAKE_REJECTED, str18 + dec.name() + str14 + tag);
                                                                                                            candyWakeWordService = candyWakeWordService;
                                                                                                            str14 = str14;
                                                                                                            str10 = str18;
                                                                                                            keep2 = keep;
                                                                                                            filled2 = filled3;
                                                                                                            mic2 = mic4;
                                                                                                            thr2 = 0.0f;
                                                                                                            z6 = keepLen2;
                                                                                                            str11 = str11;
                                                                                                            model = model;
                                                                                                            audioRecord2 = audioRecord2;
                                                                                                            s3 = 0.0f;
                                                                                                            engine3 = engine;
                                                                                                            s4 = 0.0f;
                                                                                                            str12 = str12;
                                                                                                        } catch (Throwable th7) {
                                                                                                            th = th7;
                                                                                                        }
                                                                                                    }
                                                                                                } catch (Throwable th8) {
                                                                                                    th = th8;
                                                                                                    str14 = str3;
                                                                                                    stage = stage;
                                                                                                    model = model;
                                                                                                    audioRecord2 = audioRecord2;
                                                                                                    Throwable t2 = th;
                                                                                                    String simpleName2 = t2.getClass().getSimpleName();
                                                                                                    message = t2.getMessage();
                                                                                                    if (message == null) {
                                                                                                        str2 = str;
                                                                                                    } else {
                                                                                                        str2 = message;
                                                                                                    }
                                                                                                    candyWakeWordService.lastFailure = StringsKt.trim((CharSequence) (stage + ": " + simpleName2 + str14 + StringsKt.take(str2, 60))).toString();
                                                                                                    if (!Intrinsics.areEqual(stage, str13)) {
                                                                                                        candyWakeWordService.srcIdx = (candyWakeWordService.srcIdx + 1) % candyWakeWordService.MIC_SOURCES.length;
                                                                                                    }
                                                                                                    VoiceDiag.INSTANCE.log(VoiceDiag.Ev.SERVICE, "mic/model fail " + candyWakeWordService.lastFailure);
                                                                                                    if (startMic$lambda$12$alive(this$0, $gen)) {
                                                                                                        candyWakeWordService.micRun = false;
                                                                                                        candyWakeWordService.handler.post(new Runnable() { // from class: com.candy.assistant.CandyWakeWordService$$ExternalSyntheticLambda5
                                                                                                            @Override // java.lang.Runnable
                                                                                                            public final void run() {
                                                                                                                this$0.onMicFailure();
                                                                                                            }
                                                                                                        });
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    s0 = s3;
                                                                                    s1 = s4;
                                                                                }
                                                                                thr2 = s2;
                                                                                candyWakeWordService = this$0;
                                                                                s4 = s1;
                                                                                s3 = s0;
                                                                                str10 = str10;
                                                                                keep2 = keep;
                                                                                filled2 = filled3;
                                                                                mic2 = mic4;
                                                                                str11 = str11;
                                                                                model = model;
                                                                                audioRecord2 = audioRecord2;
                                                                                z6 = keepLen2;
                                                                                stage2 = stage2;
                                                                                engine3 = engine;
                                                                                str12 = str12;
                                                                                str14 = str3;
                                                                            } catch (Throwable th9) {
                                                                                th = th9;
                                                                                candyWakeWordService = this$0;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            if (nz2) {
                                                                nz = nz2;
                                                                this$0.silentSince = 0L;
                                                            } else {
                                                                nz = nz2;
                                                                if (this$0.silentSince == 0) {
                                                                    this$0.silentSince = this$0.lastBeatAt;
                                                                } else {
                                                                    if (this$0.lastBeatAt - this$0.silentSince <= AssistantStateMachine.BACKOFF_BASE_MS) {
                                                                        candyWakeWordService = this$0;
                                                                        str14 = str14;
                                                                        audioRecord2 = audioRecord2;
                                                                        model = model;
                                                                        candyWakeWordService.silentSince = 0L;
                                                                        throw new IllegalStateException("mic silenced");
                                                                    }
                                                                    th = th7;
                                                                    stage = stage;
                                                                    model = model;
                                                                    audioRecord2 = audioRecord2;
                                                                }
                                                            }
                                                            while (k < n) {
                                                                keep2[keepPos] = buf[k];
                                                                keepPos = (keepPos + 1) % keep2.length;
                                                            }
                                                            int k4 = keep2.length;
                                                            keepLen = Math.min(k4, z6 + n);
                                                            sq = 0.0d;
                                                            q = 0;
                                                            z = 0;
                                                            stepped = false;
                                                            s2 = thr2;
                                                            while (true) {
                                                                model = model;
                                                                audioRecord2 = audioRecord2;
                                                                if (z + 1 < n) {
                                                                    n = n;
                                                                    short sv2 = (short) ((buf[z] & KotlinVersion.MAX_COMPONENT_VALUE) | (buf[z + 1] << 8));
                                                                    str14 = str14;
                                                                    keep2 = keep2;
                                                                    keepLen = keepLen;
                                                                    sq += ((double) sv2) * ((double) sv2);
                                                                    q++;
                                                                    z += 2;
                                                                    filled = filled3 + 1;
                                                                    chunk[filled3] = sv2;
                                                                    if (filled == chunk.length) {
                                                                        filled3 = 0;
                                                                        engine2 = engine4;
                                                                        now = engine2.feed(chunk);
                                                                        s2 = s4;
                                                                        s4 = s3;
                                                                        s3 = now;
                                                                        stepped = true;
                                                                        tNow = System.currentTimeMillis();
                                                                        if (tNow - bestAt > AssistantStateMachine.EVENT_AFTER_USER_OFF_MS) {
                                                                            best = 0.0f;
                                                                        }
                                                                        if (now > best) {
                                                                            best = now;
                                                                            bestAt = tNow;
                                                                        }
                                                                        if (tNow - diagAt > 500) {
                                                                            diagAt = tNow;
                                                                            if (peaks.length == 0) {
                                                                                z3 = true;
                                                                            } else {
                                                                                z3 = false;
                                                                            }
                                                                            if (z3) {
                                                                                lvl = (int) peaks[((peakPos + peaks.length) - 1) % peaks.length];
                                                                            } else {
                                                                                lvl = 0;
                                                                            }
                                                                            String str19 = String.format("Sun rahi hai ✓ (\"Hey Candy\" bolo) | mic %d", Arrays.copyOf(new Object[]{Integer.valueOf(lvl)}, 1));
                                                                            Intrinsics.checkNotNullExpressionValue(str19, "format(...)");
                                                                            if (engine2.getHeard().length() > 0) {
                                                                                z4 = true;
                                                                            } else {
                                                                                z4 = false;
                                                                            }
                                                                            if (z4) {
                                                                                str8 = " | suna: " + engine2.getHeard();
                                                                            } else {
                                                                                str8 = str;
                                                                            }
                                                                            if (stage2.length() > 0) {
                                                                                z5 = true;
                                                                            } else {
                                                                                z5 = false;
                                                                            }
                                                                            if (z5) {
                                                                                str9 = " | last: " + stage2;
                                                                            } else {
                                                                                str9 = str;
                                                                            }
                                                                            status = str19 + str8 + str9;
                                                                            s2 = s2;
                                                                            q = q;
                                                                            engine4 = engine2;
                                                                        } else {
                                                                            engine4 = engine2;
                                                                        }
                                                                    } else {
                                                                        filled3 = filled;
                                                                    }
                                                                } else {
                                                                    keepLen2 = keepLen;
                                                                    str3 = str14;
                                                                    keep = keep2;
                                                                    engine = engine4;
                                                                    if (q > 0) {
                                                                        dSqrt = Math.sqrt(sq / ((double) q));
                                                                    } else {
                                                                        dSqrt = 0.0d;
                                                                    }
                                                                    peaks[peakPos] = dSqrt;
                                                                    peakPos = (peakPos + 1) % peaks.length;
                                                                    if (stepped) {
                                                                        mediaOn = this$0.mediaPlaying();
                                                                        if (mediaOn) {
                                                                            thr = WAKE_THRESHOLD_MEDIA;
                                                                        } else {
                                                                            thr = 0.3f;
                                                                        }
                                                                        s0 = s3;
                                                                        if (s0 >= thr) {
                                                                            i = 1;
                                                                        } else {
                                                                            i = 0;
                                                                        }
                                                                        s1 = s4;
                                                                        if (s1 >= thr) {
                                                                            i2 = 1;
                                                                        } else {
                                                                            i2 = 0;
                                                                        }
                                                                        int i12 = i + i2;
                                                                        if (s2 >= thr) {
                                                                            i3 = 1;
                                                                        } else {
                                                                            i3 = 0;
                                                                        }
                                                                        hits = i12 + i3;
                                                                        if (mediaOn) {
                                                                            i4 = 3;
                                                                        } else {
                                                                            i4 = 2;
                                                                        }
                                                                        if (hits >= i4) {
                                                                            if (System.currentTimeMillis() < warmUntil) {
                                                                                engine.reset();
                                                                                s4 = 0.0f;
                                                                                candyWakeWordService = this$0;
                                                                                thr2 = 0.0f;
                                                                                engine3 = engine;
                                                                                s3 = 0.0f;
                                                                                keep2 = keep;
                                                                                filled2 = filled3;
                                                                                mic2 = mic4;
                                                                                z6 = keepLen2;
                                                                                str10 = str10;
                                                                                str11 = str11;
                                                                                model = model;
                                                                                audioRecord2 = audioRecord2;
                                                                                str14 = str3;
                                                                            } else {
                                                                                float s6 = Math.max(s1, s2);
                                                                                float calledScore2 = Math.max(s0, s6);
                                                                                engine.reset();
                                                                                low = Double.MAX_VALUE;
                                                                                peak = 0.0d;
                                                                                while (i5 < r0) {
                                                                                    if (p > peak) {
                                                                                        peak = p;
                                                                                    }
                                                                                    if (p <= 0.5d) {
                                                                                    }
                                                                                }
                                                                                if (low == Double.MAX_VALUE) {
                                                                                    z2 = true;
                                                                                } else {
                                                                                    z2 = false;
                                                                                }
                                                                                if (z2) {
                                                                                    low = 1.0d;
                                                                                }
                                                                                double low3 = low;
                                                                                lastReject = stage2;
                                                                                String str110 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(calledScore2)}, 1));
                                                                                Intrinsics.checkNotNullExpressionValue(str110, "format(...)");
                                                                                int i13 = (int) peak;
                                                                                int i14 = (int) low3;
                                                                                if (mediaOn) {
                                                                                    str4 = " media";
                                                                                } else {
                                                                                    str4 = str;
                                                                                }
                                                                                tag = "score=" + str110 + " peak=" + i13 + " low=" + i14 + str4;
                                                                                if (mediaOn) {
                                                                                    d = WAKE_MIN_PEAK_MEDIA;
                                                                                } else {
                                                                                    d = WAKE_MIN_PEAK;
                                                                                }
                                                                                if (peak < d) {
                                                                                    status = str12;
                                                                                    stage2 = str12;
                                                                                    VoiceDiag.INSTANCE.log(VoiceDiag.Ev.WAKE_REJECTED, "too soft " + tag);
                                                                                    candyWakeWordService = this$0;
                                                                                    keep2 = keep;
                                                                                    filled2 = filled3;
                                                                                    mic2 = mic4;
                                                                                    thr2 = 0.0f;
                                                                                    z6 = keepLen2;
                                                                                    str10 = str10;
                                                                                    str11 = str11;
                                                                                    model = model;
                                                                                    audioRecord2 = audioRecord2;
                                                                                    str14 = str3;
                                                                                    s3 = 0.0f;
                                                                                    engine3 = engine;
                                                                                    s4 = 0.0f;
                                                                                } else {
                                                                                    if (mediaOn) {
                                                                                        double[] sorted2 = Arrays.copyOf(peaks, peaks.length);
                                                                                        Intrinsics.checkNotNullExpressionValue(sorted2, "copyOf(...)");
                                                                                        ArraysKt.sort(sorted2);
                                                                                        median = sorted2[sorted2.length / 2];
                                                                                        if (peak < median * WAKE_MEDIA_RISE) {
                                                                                            status = str11;
                                                                                            stage2 = str11;
                                                                                            String str111 = str12;
                                                                                            VoiceDiag.INSTANCE.log(VoiceDiag.Ev.WAKE_REJECTED, "steady media " + tag + " med=" + ((int) median));
                                                                                            candyWakeWordService = this$0;
                                                                                            keep2 = keep;
                                                                                            filled2 = filled3;
                                                                                            mic2 = mic4;
                                                                                            thr2 = 0.0f;
                                                                                            z6 = keepLen2;
                                                                                            str10 = str10;
                                                                                            str11 = str11;
                                                                                            model = model;
                                                                                            audioRecord2 = audioRecord2;
                                                                                            str14 = str3;
                                                                                            s3 = 0.0f;
                                                                                            engine3 = engine;
                                                                                            s4 = 0.0f;
                                                                                            str12 = str111;
                                                                                        }
                                                                                    }
                                                                                    candyWakeWordService = this$0;
                                                                                    dec = AssistantState.INSTANCE.canBegin(candyWakeWordService, StartSource.WAKE_WORD, AssistantState.OWNER_INPLACE);
                                                                                    if (dec.getOk()) {
                                                                                        switch (WhenMappings.$EnumSwitchMapping$1[dec.ordinal()]) {
                                                                                            case 1:
                                                                                                str5 = "Abhi session band hua hai - thodi der ruk kar sun rahi hoon";
                                                                                                break;
                                                                                            case 2:
                                                                                                str5 = "Bar bar galat trigger hua - thodi der ruk kar sun rahi hoon";
                                                                                                break;
                                                                                            default:
                                                                                                str5 = "Candy abhi on nahi ho sakti (" + dec.name() + ")";
                                                                                                break;
                                                                                        }
                                                                                        status = str5;
                                                                                        String str112 = str10;
                                                                                        stage2 = str112 + dec.name();
                                                                                        str14 = str3;
                                                                                        VoiceDiag.INSTANCE.log(VoiceDiag.Ev.WAKE_REJECTED, str112 + dec.name() + str14 + tag);
                                                                                        candyWakeWordService = candyWakeWordService;
                                                                                        str14 = str14;
                                                                                        str10 = str112;
                                                                                        keep2 = keep;
                                                                                        filled2 = filled3;
                                                                                        mic2 = mic4;
                                                                                        thr2 = 0.0f;
                                                                                        z6 = keepLen2;
                                                                                        str11 = str11;
                                                                                        model = model;
                                                                                        audioRecord2 = audioRecord2;
                                                                                        s3 = 0.0f;
                                                                                        engine3 = engine;
                                                                                        s4 = 0.0f;
                                                                                        str12 = str12;
                                                                                    } else {
                                                                                        str6 = str10;
                                                                                        if (!VoiceLock.INSTANCE.active(candyWakeWordService)) {
                                                                                            lockOn = false;
                                                                                        } else {
                                                                                            lockOn = false;
                                                                                        }
                                                                                        if (lockOn) {
                                                                                            keepLen4 = keepLen2;
                                                                                            last = new byte[keepLen4];
                                                                                            i6 = 0;
                                                                                            while (i6 < keepLen4) {
                                                                                                int i15 = (keepPos - keepLen4) + i6;
                                                                                                int keepLen7 = keepLen4;
                                                                                                int keepLen8 = keep.length;
                                                                                                last[i6] = keep[(i15 + keepLen8) % keep.length];
                                                                                                i6++;
                                                                                                keepLen4 = keepLen7;
                                                                                            }
                                                                                            keepLen3 = keepLen4;
                                                                                            if (!candyWakeWordService.ownerSaid(last)) {
                                                                                                status = "Awaaz match nahi hui • " + VoiceLock.INSTANCE.getLastNote();
                                                                                                stage2 = "voice lock";
                                                                                                VoiceDiag.INSTANCE.log(VoiceDiag.Ev.WAKE_REJECTED, VoiceLock.INSTANCE.getLastNote());
                                                                                                candyWakeWordService = candyWakeWordService;
                                                                                                str14 = str3;
                                                                                                str10 = str6;
                                                                                                keep2 = keep;
                                                                                                filled2 = filled3;
                                                                                                mic2 = mic4;
                                                                                                thr2 = 0.0f;
                                                                                                str11 = str11;
                                                                                                model = model;
                                                                                                audioRecord2 = audioRecord2;
                                                                                                z6 = keepLen3;
                                                                                                s3 = 0.0f;
                                                                                                engine3 = engine;
                                                                                                s4 = 0.0f;
                                                                                                str12 = str12;
                                                                                            }
                                                                                        } else {
                                                                                            keepLen3 = keepLen2;
                                                                                        }
                                                                                        VoiceDiag voiceDiag2 = VoiceDiag.INSTANCE;
                                                                                        VoiceDiag.Ev ev2 = VoiceDiag.Ev.WAKE_OK;
                                                                                        if (lockOn) {
                                                                                            str7 = " voice-checked";
                                                                                        } else if (VoiceLock.INSTANCE.active(candyWakeWordService)) {
                                                                                            str7 = " speaker model not ready - session tools stay locked";
                                                                                        } else {
                                                                                            str7 = " lock off";
                                                                                        }
                                                                                        voiceDiag2.log(ev2, tag + str7);
                                                                                        status = "Wake ✓";
                                                                                        candyWakeWordService.micRun = false;
                                                                                        candyWakeWordService.handler.post(new Runnable() { // from class: com.candy.assistant.CandyWakeWordService$$ExternalSyntheticLambda4
                                                                                            @Override // java.lang.Runnable
                                                                                            public final void run() {
                                                                                                this$0.fire("");
                                                                                            }
                                                                                        });
                                                                                        candyWakeWordService = candyWakeWordService;
                                                                                        str14 = str3;
                                                                                        str10 = str6;
                                                                                        keep2 = keep;
                                                                                        filled2 = filled3;
                                                                                        mic2 = mic4;
                                                                                        thr2 = 0.0f;
                                                                                        str11 = str11;
                                                                                        model = model;
                                                                                        audioRecord2 = audioRecord2;
                                                                                        z6 = keepLen3;
                                                                                        s3 = 0.0f;
                                                                                        stage2 = lastReject;
                                                                                        engine3 = engine;
                                                                                        s4 = 0.0f;
                                                                                        str12 = str12;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        s0 = s3;
                                                                        s1 = s4;
                                                                    }
                                                                    thr2 = s2;
                                                                    candyWakeWordService = this$0;
                                                                    s4 = s1;
                                                                    s3 = s0;
                                                                    str10 = str10;
                                                                    keep2 = keep;
                                                                    filled2 = filled3;
                                                                    mic2 = mic4;
                                                                    str11 = str11;
                                                                    model = model;
                                                                    audioRecord2 = audioRecord2;
                                                                    z6 = keepLen2;
                                                                    stage2 = stage2;
                                                                    engine3 = engine;
                                                                    str12 = str12;
                                                                    str14 = str3;
                                                                }
                                                            }
                                                        }
                                                    } catch (Throwable th10) {
                                                        th = th10;
                                                        candyWakeWordService = candyWakeWordService;
                                                        str14 = str14;
                                                        stage = stage;
                                                    }
                                                } catch (Throwable th11) {
                                                    th = th11;
                                                    candyWakeWordService = candyWakeWordService;
                                                    str13 = str13;
                                                    str14 = str14;
                                                    stage = stage;
                                                }
                                            }
                                            model.close();
                                            Unit unit5 = Unit.INSTANCE;
                                        } catch (Throwable th12) {
                                        }
                                        mic = candyWakeWordService.micRec;
                                        audioRecord = audioRecord2;
                                        if (mic == audioRecord) {
                                            candyWakeWordService.micRec = null;
                                        }
                                        if (audioRecord != null) {
                                            audioRecord.stop();
                                            Unit unit6 = Unit.INSTANCE;
                                        }
                                        if (audioRecord != null) {
                                            audioRecord.release();
                                            Unit unit7 = Unit.INSTANCE;
                                        }
                                        return;
                                    } catch (Throwable th13) {
                                        th = th13;
                                        candyWakeWordService = candyWakeWordService;
                                        str13 = "run";
                                        str14 = " ";
                                    }
                                } catch (Throwable th14) {
                                    th = th14;
                                }
                            } catch (Throwable th15) {
                                th = th15;
                                str = "";
                            }
                        } else {
                            candyWakeWordService = candyWakeWordService;
                            str13 = "run";
                            str14 = " ";
                            str = "";
                            try {
                                throw new IllegalStateException("mic start nahi hua (kisi aur app / system ne mic roka hai)");
                            } catch (Throwable th16) {
                                th = th16;
                                audioRecord2 = audioRecord2;
                                model = model;
                            }
                        }
                    } catch (Throwable th17) {
                        th = th17;
                        candyWakeWordService = candyWakeWordService;
                        str13 = "run";
                        str14 = " ";
                        str = "";
                    }
                } catch (Throwable th18) {
                    th = th18;
                    candyWakeWordService = candyWakeWordService;
                    str13 = "run";
                    str14 = " ";
                    str = "";
                }
            } catch (Throwable th19) {
                th = th19;
                candyWakeWordService = candyWakeWordService;
                str13 = "run";
                str14 = " ";
                str = "";
            }
        } catch (Throwable th20) {
            th = th20;
            candyWakeWordService = candyWakeWordService;
            str13 = "run";
            str14 = " ";
            str = "";
        }
        Throwable t3 = th;
        try {
            String simpleName3 = t3.getClass().getSimpleName();
            message = t3.getMessage();
            if (message == null) {
                str2 = str;
            } else {
                str2 = message;
            }
            candyWakeWordService.lastFailure = StringsKt.trim((CharSequence) (stage + ": " + simpleName3 + str14 + StringsKt.take(str2, 60))).toString();
            if (!Intrinsics.areEqual(stage, str13)) {
                candyWakeWordService.srcIdx = (candyWakeWordService.srcIdx + 1) % candyWakeWordService.MIC_SOURCES.length;
            }
            try {
                VoiceDiag.INSTANCE.log(VoiceDiag.Ev.SERVICE, "mic/model fail " + candyWakeWordService.lastFailure);
            } catch (Throwable th21) {
            }
            if (startMic$lambda$12$alive(this$0, $gen)) {
                candyWakeWordService.micRun = false;
                candyWakeWordService.handler.post(new Runnable() { // from class: com.candy.assistant.CandyWakeWordService$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        this$0.onMicFailure();
                    }
                });
            }
        } finally {
            if (candyWakeWordService.micRec == audioRecord2) {
                candyWakeWordService.micRec = null;
            }
            try {
                AudioRecord audioRecord3 = audioRecord2;
                if (audioRecord3 != null) {
                    audioRecord3.stop();
                    Unit unit8 = Unit.INSTANCE;
                }
            } catch (Exception e3) {
            }
            try {
                AudioRecord audioRecord4 = audioRecord2;
                if (audioRecord4 != null) {
                    audioRecord4.release();
                    Unit unit9 = Unit.INSTANCE;
                }
            } catch (Exception e4) {
            }
            if (model != null) {
                try {
                    model.close();
                    Unit unit10 = Unit.INSTANCE;
                } catch (Throwable th22) {
                }
            }
        }
    }

    private static final boolean startMic$lambda$12$alive(CandyWakeWordService this$0, int gen) {
        return this$0.micRun && this$0.micGen == gen;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startMic$lambda$12$lambda$6(CandyWakeWordService this$0) {
        VoskShared.INSTANCE.downloadSpeaker(this$0);
    }

    private final boolean ownerSaid(byte[] audio) {
        boolean zAllowWake;
        Recognizer recognizer = null;
        try {
            Recognizer rec = new Recognizer(VoskShared.INSTANCE.model(this), 16000.0f);
            recognizer = rec;
            rec.setSpeakerModel(VoskShared.INSTANCE.speaker(this));
            new AudioAgc().process(audio, audio.length);
            rec.acceptWaveForm(audio, audio.length);
            JSONObject j = new JSONObject(rec.getFinalResult());
            zAllowWake = VoiceLock.INSTANCE.allowWake(this, VoiceLock.INSTANCE.parseSpk(j), j.optInt("spk_frames", 0));
            try {
                recognizer.close();
            } catch (Throwable th) {
            }
        } catch (Throwable e) {
            try {
                VoiceDiag.INSTANCE.log(VoiceDiag.Ev.SERVICE, "voice check fail " + e.getClass().getSimpleName());
            } catch (Throwable th2) {
            }
            try {
                zAllowWake = VoiceLock.INSTANCE.allowWake(this, null, 0);
            } finally {
                try {
                    Recognizer recognizer2 = recognizer;
                    if (recognizer2 != null) {
                        recognizer2.close();
                    }
                } catch (Throwable th3) {
                }
            }
        }
        return zAllowWake;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onMicFailure() {
        String str;
        long j;
        if (this.destroyed) {
            return;
        }
        this.micFailures++;
        int i = this.micFailures;
        if (StringsKt.isBlank(this.lastFailure)) {
            str = "";
        } else {
            str = " - " + this.lastFailure;
        }
        status = "Mic start nahi ho paya (koshish " + i + ")" + str + " - dobara try ho raha hai";
        if (this.micFailures <= 3) {
            j = 300;
        } else {
            j = this.micFailures <= 10 ? AssistantStateMachine.QUIET_SLEEP_MS : 8000L;
        }
        scheduleListen(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopMic() {
        this.micRun = false;
        this.micGen++;
        try {
            AudioRecord audioRecord = this.micRec;
            if (audioRecord != null) {
                audioRecord.stop();
            }
        } catch (Throwable th) {
        }
        Thread t = this.micThread;
        this.micThread = null;
        if (t != null) {
            try {
                if (t != Thread.currentThread()) {
                    t.join(AssistantStateMachine.QUIET_SLEEP_MS);
                }
            } catch (Exception e) {
            }
        }
    }

    private final boolean mediaPlaying() {
        try {
            Object systemService = getSystemService(BrainRecordService.EXTRA_AUDIO);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            return ((AudioManager) systemService).isMusicActive();
        } catch (Throwable th) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fire(String command) {
        if (this.destroyed) {
            return;
        }
        if (this.fired || sessionOn()) {
            if (!sessionReallyAlive()) {
                this.fired = false;
                AssistantState.INSTANCE.forceReset(this, StopReason.STALE);
                scheduleListen(300L);
                return;
            }
            return;
        }
        if (!AssistantState.INSTANCE.canBegin(this, StartSource.WAKE_WORD, AssistantState.OWNER_INPLACE).getOk()) {
            scheduleListen(300L);
            return;
        }
        this.fired = true;
        pauseListening();
        openCandy(command);
        scheduleListen(8000L);
    }

    private final void openCandy(String command) {
        if (CandyInPlaceSession.INSTANCE.enabled(this)) {
            try {
                if (CandyInPlaceSession.INSTANCE.start(this, command, StartSource.WAKE_WORD)) {
                    return;
                }
            } catch (Throwable th) {
                CandyInPlaceSession.stop$default(CandyInPlaceSession.INSTANCE, null, 1, null);
            }
        }
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.addFlags(805437440);
        AssistantState.INSTANCE.stampWakeIntent(this, intent, StartSource.WAKE_WORD);
        if (!StringsKt.isBlank(command)) {
            intent.putExtra(EXTRA_COMMAND, command);
        }
        try {
            if (Settings.canDrawOverlays(this)) {
                startActivity(intent);
                return;
            }
        } catch (Exception e) {
        }
        try {
            PendingIntent pi = PendingIntent.getActivity(this, 1, intent, 201326592);
            Notification n = new Notification.Builder(this, "mira_wake").setContentTitle("Candy").setContentText("Tap to talk to Candy").setSmallIcon(android.R.drawable.ic_btn_speak_now).setCategory("call").setFullScreenIntent(pi, true).setAutoCancel(true).build();
            Intrinsics.checkNotNullExpressionValue(n, "build(...)");
            Object systemService = getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager) systemService).notify(4713, n);
        } catch (Exception e2) {
        }
    }
}

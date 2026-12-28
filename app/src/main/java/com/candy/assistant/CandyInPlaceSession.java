package com.candy.assistant;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.media.ToneGenerator;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.util.Locale;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: compiled from: CandyInPlaceSession.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0002=@\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002VWB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u0014J\u0016\u0010(\u001a\u00020)2\u0006\u0010'\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u000fJ\u001e\u0010.\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u00142\u0006\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u000202J\u0010\u00103\u001a\u00020)2\b\b\u0002\u00104\u001a\u000205J\u0010\u00106\u001a\u00020)2\b\b\u0002\u00104\u001a\u000205J\u000e\u00109\u001a\u00020)2\u0006\u0010:\u001a\u00020\u0007J\b\u0010;\u001a\u00020)H\u0002J\u0010\u0010B\u001a\u00020)2\u0006\u0010C\u001a\u00020\u0014H\u0002J\b\u0010D\u001a\u00020)H\u0002J\u0010\u0010E\u001a\u00020)2\u0006\u0010C\u001a\u00020\u0014H\u0002J\b\u0010F\u001a\u00020)H\u0002J\b\u0010G\u001a\u00020\u0014H\u0016J\u0018\u0010H\u001a\u00020)2\u0006\u0010I\u001a\u00020\u00052\u0006\u0010J\u001a\u00020\u000fH\u0016J\u0010\u0010K\u001a\u00020)2\u0006\u0010I\u001a\u00020\u0005H\u0016J\u0010\u0010N\u001a\u00020\u000f2\u0006\u0010O\u001a\u00020\u0005H\u0002J\u0010\u0010P\u001a\u00020)2\u0006\u0010I\u001a\u00020\u0005H\u0016J\u0010\u0010Q\u001a\u00020)2\u0006\u0010I\u001a\u00020\u0005H\u0016J\b\u0010R\u001a\u00020)H\u0016J\b\u0010S\u001a\u00020)H\u0016J\u0010\u0010T\u001a\u00020)2\u0006\u0010C\u001a\u00020\u0014H\u0002J\b\u0010U\u001a\u00020)H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0018\u00010\u001dR\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0018\u00010\u001dR\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010+\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020)0,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010<\u001a\u00020=X\u0082\u0004¢\u0006\u0004\n\u0002\u0010>R\u0010\u0010?\u001a\u00020@X\u0082\u0004¢\u0006\u0004\n\u0002\u0010AR\u000e\u0010L\u001a\u00020MX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006X"}, d2 = {"Lcom/candy/assistant/CandyInPlaceSession;", "Lcom/candy/assistant/CandyLiveClient$Listener;", "<init>", "()V", "PREF_IN_PLACE", "", "IDLE_MS", "", "NO_SPEECH_MS", "CONNECT_MS", "LOST_MS", "WAKE_GREET_PROMPT", "main", "Landroid/os/Handler;", "value", "", "running", "getRunning", "()Z", "appCtx", "Landroid/content/Context;", "client", "Lcom/candy/assistant/CandyLiveClient;", "prevShared", "pill", "Lcom/candy/assistant/CandyInPlaceSession$Pill;", "wm", "Landroid/view/WindowManager;", "wakeLock", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "screenLock", "stateListenerRegistered", "beeped", "lastActivity", "heardUser", "startedAt", "lastLiveAt", "enabled", "c", "setEnabled", "", "on", "stateListener", "Lkotlin/Function1;", "Lcom/candy/assistant/AssistantMode;", "start", "ctx", "firstCommand", "source", "Lcom/candy/assistant/StartSource;", "stop", "reason", "Lcom/candy/assistant/StopReason;", "stopIfRunning", "endRunnable", "Ljava/lang/Runnable;", "endSoon", "delayMs", "touch", "idleCheck", "com/candy/assistant/CandyInPlaceSession$idleCheck$1", "Lcom/candy/assistant/CandyInPlaceSession$idleCheck$1;", "levelTick", "com/candy/assistant/CandyInPlaceSession$levelTick$1", "Lcom/candy/assistant/CandyInPlaceSession$levelTick$1;", "acquireWakeLock", AssistantState.OWNER_APP, "releaseWakeLock", "wakeScreen", "readyTone", "context", "onStatus", "text", "connected", "onUserTranscript", "STOP_WORDS", "Lkotlin/text/Regex;", "isStopCommand", "t", "onCandyTranscript", "onError", "onStopped", "onSleepCommand", "showPill", "hidePill", "Pill", "Dot", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyInPlaceSession implements CandyLiveClient.Listener {
    private static final long CONNECT_MS = 30000;
    private static final long IDLE_MS = 60000;
    private static final long LOST_MS = 45000;
    private static final long NO_SPEECH_MS = 25000;
    private static final String PREF_IN_PLACE = "wake_in_place";
    private static final String WAKE_GREET_PROMPT = "[Wake word] User ne abhi sirf \"Hey Candy\" bola hai. Turant apni awaaz me ek bahut chhoti (3-6 shabd) Hindi/Hinglish line bolo jaise \"Ji, boliye, main sun rahi hoon\" - apne chune hue style ke lehje me, har baar naye shabdon me. Koi tool call mat karo, lamba mat bolo, bolkar chup ho jao aur user ke agle command ka wait karo.";
    private static volatile Context appCtx;
    private static boolean beeped;
    private static CandyLiveClient client;
    private static volatile boolean heardUser;
    private static volatile long lastActivity;
    private static volatile long lastLiveAt;
    private static Pill pill;
    private static CandyLiveClient prevShared;
    private static volatile boolean running;
    private static PowerManager.WakeLock screenLock;
    private static volatile long startedAt;
    private static boolean stateListenerRegistered;
    private static PowerManager.WakeLock wakeLock;
    private static WindowManager wm;
    public static final CandyInPlaceSession INSTANCE = new CandyInPlaceSession();
    private static final Handler main = new Handler(Looper.getMainLooper());
    private static final Function1<AssistantMode, Unit> stateListener = new Function1() { // from class: com.candy.assistant.CandyInPlaceSession$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return CandyInPlaceSession.stateListener$lambda$0((AssistantMode) obj);
        }
    };
    private static final Runnable endRunnable = new Runnable() { // from class: com.candy.assistant.CandyInPlaceSession$$ExternalSyntheticLambda3
        @Override // java.lang.Runnable
        public final void run() {
            CandyInPlaceSession.endRunnable$lambda$3();
        }
    };
    private static final CandyInPlaceSession$idleCheck$1 idleCheck = new Runnable() { // from class: com.candy.assistant.CandyInPlaceSession$idleCheck$1
        @Override // java.lang.Runnable
        public void run() {
            if (CandyInPlaceSession.INSTANCE.getRunning()) {
                long nowMs = SystemClock.elapsedRealtime();
                long idle = nowMs - CandyInPlaceSession.lastActivity;
                long limit = CandyInPlaceSession.heardUser ? AssistantStateMachine.EVENT_AFTER_USER_OFF_MS : 25000L;
                CandyLiveClient candyLiveClient = CandyInPlaceSession.client;
                boolean busy = (candyLiveClient != null ? candyLiveClient.speechLevel() : 0.0f) > 0.0f;
                CandyLiveClient cl = CandyInPlaceSession.client;
                if (cl != null && cl.isReady()) {
                    CandyInPlaceSession candyInPlaceSession = CandyInPlaceSession.INSTANCE;
                    CandyInPlaceSession.lastLiveAt = nowMs;
                }
                boolean neverConnected = cl != null && !cl.isReady() && CandyInPlaceSession.lastLiveAt == CandyInPlaceSession.startedAt && nowMs - CandyInPlaceSession.startedAt > AssistantStateMachine.WAKE_TOKEN_TTL_MS;
                boolean lost = (cl == null || cl.isReady() || CandyInPlaceSession.lastLiveAt == CandyInPlaceSession.startedAt || nowMs - CandyInPlaceSession.lastLiveAt <= ConfirmationGate.TIMEOUT_MS) ? false : true;
                if (cl != null && cl.getUserWantsRunning() && !neverConnected && !lost && (idle <= limit || busy || GameCommentary.INSTANCE.getActive() || CallAssist.INSTANCE.callInProgress())) {
                    CandyInPlaceSession.main.postDelayed(this, AssistantStateMachine.STOP_TIMEOUT_MS);
                } else {
                    CandyInPlaceSession.INSTANCE.stop(StopReason.IDLE);
                }
            }
        }
    };
    private static final CandyInPlaceSession$levelTick$1 levelTick = new Runnable() { // from class: com.candy.assistant.CandyInPlaceSession$levelTick$1
        @Override // java.lang.Runnable
        public void run() {
            CandyInPlaceSession.Pill pill2;
            if (CandyInPlaceSession.INSTANCE.getRunning()) {
                CandyLiveClient c = CandyInPlaceSession.client;
                if (c != null && (pill2 = CandyInPlaceSession.pill) != null) {
                    pill2.level(Math.max(c.micLevel(), c.speechLevel()));
                }
                CandyInPlaceSession.main.postDelayed(this, 70L);
            }
        }
    };
    private static final Regex STOP_WORDS = new Regex("(^|\\s)(bas|band kar|band karo|band kar do|bye|bye bye|alvida|stop|ruk jao|ho gaya|chalo bye|thank you candy|thanks candy)(\\s|$)", RegexOption.IGNORE_CASE);

    private CandyInPlaceSession() {
    }

    @Override // com.candy.assistant.CandyLiveClient.Listener
    public void onCandyCue(String cue) {
        CandyLiveClient.Listener.DefaultImpls.onCandyCue(this, cue);
    }

    public final boolean getRunning() {
        return running;
    }

    public final boolean enabled(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return c.getApplicationContext().getSharedPreferences("mira_settings", 0).getBoolean(PREF_IN_PLACE, true);
    }

    public final void setEnabled(Context c, boolean on) {
        Intrinsics.checkNotNullParameter(c, "c");
        c.getApplicationContext().getSharedPreferences("mira_settings", 0).edit().putBoolean(PREF_IN_PLACE, on).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit stateListener$lambda$0(AssistantMode assistantMode) {
        Intrinsics.checkNotNullParameter(assistantMode, "<unused var>");
        Context c = appCtx;
        if (running && c != null && (AssistantState.INSTANCE.mode(c) != AssistantMode.ASSISTANT_ACTIVE || !Intrinsics.areEqual(AssistantState.INSTANCE.owner(c), AssistantState.OWNER_INPLACE))) {
            INSTANCE.stop(StopReason.USER);
        }
        return Unit.INSTANCE;
    }

    public final boolean start(Context ctx, String firstCommand, StartSource source) throws JSONException {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(firstCommand, "firstCommand");
        Intrinsics.checkNotNullParameter(source, "source");
        Context app = ctx.getApplicationContext();
        appCtx = app;
        if (app.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            return false;
        }
        if (running) {
            CandyLiveClient cl = client;
            boolean healthy = cl != null && cl.getUserWantsRunning() && (cl.isReady() || SystemClock.elapsedRealtime() - startedAt < 30000);
            if (healthy) {
                touch();
                if (!StringsKt.isBlank(firstCommand) && cl != null) {
                    VoiceLock voiceLock = VoiceLock.INSTANCE;
                    Intrinsics.checkNotNull(app);
                    cl.sendText(firstCommand, voiceLock.wakeVerified(app));
                }
                return true;
            }
            stop(StopReason.ERROR);
        }
        AssistantState assistantState = AssistantState.INSTANCE;
        Intrinsics.checkNotNull(app);
        Decision decision = assistantState.tryBegin(app, source, AssistantState.OWNER_INPLACE);
        if (decision == Decision.REUSE) {
            AssistantState.endSession$default(AssistantState.INSTANCE, app, AssistantState.OWNER_INPLACE, StopReason.STALE, false, 8, null);
            decision = AssistantState.INSTANCE.tryBegin(app, source, AssistantState.OWNER_INPLACE);
        }
        if (!decision.getOk()) {
            return false;
        }
        running = true;
        heardUser = false;
        beeped = false;
        startedAt = SystemClock.elapsedRealtime();
        lastLiveAt = startedAt;
        touch();
        if (!stateListenerRegistered) {
            AssistantState.INSTANCE.addListener(stateListener);
            stateListenerRegistered = true;
        }
        CandyOverlayService.INSTANCE.setOrbSuppressed(true);
        CandyOverlayService.INSTANCE.start(app);
        acquireWakeLock(app);
        wakeScreen(app);
        CandyLiveClient c = new CandyLiveClient(this);
        client = c;
        prevShared = CandyLiveClient.INSTANCE.getShared();
        CandyLiveClient.INSTANCE.setShared(c);
        showPill(app);
        LiveGirlOverlay.INSTANCE.show(app);
        c.connectAndStart();
        if (!StringsKt.isBlank(firstCommand)) {
            c.sendText(firstCommand, VoiceLock.INSTANCE.wakeVerified(app));
            heardUser = true;
            Pill pill2 = pill;
            if (pill2 != null) {
                pill2.show("Aap: " + firstCommand);
            }
        } else {
            CandyLiveClient.sendText$default(c, WAKE_GREET_PROMPT, false, 2, null);
        }
        main.removeCallbacks(idleCheck);
        main.postDelayed(idleCheck, AssistantStateMachine.STOP_TIMEOUT_MS);
        main.removeCallbacks(levelTick);
        main.postDelayed(levelTick, 80L);
        return true;
    }

    public static /* synthetic */ void stop$default(CandyInPlaceSession candyInPlaceSession, StopReason stopReason, int i, Object obj) {
        if ((i & 1) != 0) {
            stopReason = StopReason.USER;
        }
        candyInPlaceSession.stop(stopReason);
    }

    public final void stop(StopReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (running) {
            running = false;
            main.removeCallbacks(idleCheck);
            main.removeCallbacks(levelTick);
            main.removeCallbacks(endRunnable);
            hidePill();
            LiveGirlOverlay.INSTANCE.hide();
            CandyOverlayService.INSTANCE.setOrbSuppressed(false);
            final CandyLiveClient c = client;
            client = null;
            if (c != null) {
                if (CandyLiveClient.INSTANCE.getShared() == c) {
                    CandyLiveClient.INSTANCE.setShared(prevShared);
                }
                prevShared = null;
                try {
                    c.stop();
                } catch (Exception e) {
                }
                new Thread(new Runnable() { // from class: com.candy.assistant.CandyInPlaceSession$$ExternalSyntheticLambda8
                    @Override // java.lang.Runnable
                    public final void run() {
                        CandyInPlaceSession.stop$lambda$1(c);
                    }
                }).start();
            }
            releaseWakeLock();
            Context app = appCtx;
            if (app != null) {
                AssistantState.INSTANCE.endSession(app, AssistantState.OWNER_INPLACE, reason, heardUser);
                CandyOverlayService.INSTANCE.stop(app);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stop$lambda$1(CandyLiveClient $c) {
        try {
            $c.destroy();
        } catch (Exception e) {
        }
    }

    public static /* synthetic */ void stopIfRunning$default(CandyInPlaceSession candyInPlaceSession, StopReason stopReason, int i, Object obj) {
        if ((i & 1) != 0) {
            stopReason = StopReason.USER;
        }
        candyInPlaceSession.stopIfRunning(stopReason);
    }

    public final void stopIfRunning(final StopReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (running) {
            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                stop(reason);
            } else {
                main.post(new Runnable() { // from class: com.candy.assistant.CandyInPlaceSession$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        CandyInPlaceSession.stopIfRunning$lambda$2(reason);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stopIfRunning$lambda$2(StopReason $reason) {
        INSTANCE.stop($reason);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void endRunnable$lambda$3() {
        INSTANCE.stop(StopReason.USER);
    }

    public final void endSoon(long delayMs) {
        main.removeCallbacks(endRunnable);
        main.postDelayed(endRunnable, delayMs);
    }

    private final void touch() {
        lastActivity = SystemClock.elapsedRealtime();
    }

    private final void acquireWakeLock(Context app) {
        try {
            Object systemService = app.getSystemService("power");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            PowerManager pm = (PowerManager) systemService;
            PowerManager.WakeLock $this$acquireWakeLock_u24lambda_u244 = pm.newWakeLock(1, "Candy:InPlaceSession");
            $this$acquireWakeLock_u24lambda_u244.acquire(600000L);
            wakeLock = $this$acquireWakeLock_u24lambda_u244;
        } catch (Exception e) {
        }
    }

    private final void releaseWakeLock() {
        try {
            PowerManager.WakeLock it = wakeLock;
            if (it != null && it.isHeld()) {
                it.release();
            }
        } catch (Exception e) {
        }
        wakeLock = null;
        try {
            PowerManager.WakeLock it2 = screenLock;
            if (it2 != null && it2.isHeld()) {
                it2.release();
            }
        } catch (Exception e2) {
        }
        screenLock = null;
    }

    private final void wakeScreen(Context app) {
        try {
            Object systemService = app.getSystemService("power");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            PowerManager pm = (PowerManager) systemService;
            if (pm.isInteractive()) {
                return;
            }
            PowerManager.WakeLock $this$wakeScreen_u24lambda_u247 = pm.newWakeLock(268435466, "Candy:ScreenOn");
            $this$wakeScreen_u24lambda_u247.acquire(AssistantStateMachine.BACKOFF_BASE_MS);
            screenLock = $this$wakeScreen_u24lambda_u247;
        } catch (Exception e) {
        }
    }

    private final void readyTone() {
        try {
            final ToneGenerator tg = new ToneGenerator(3, 55);
            tg.startTone(25, 140);
            main.postDelayed(new Runnable() { // from class: com.candy.assistant.CandyInPlaceSession$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    CandyInPlaceSession.readyTone$lambda$8(tg);
                }
            }, 500L);
        } catch (Exception e) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readyTone$lambda$8(ToneGenerator $tg) {
        try {
            $tg.release();
        } catch (Exception e) {
        }
    }

    @Override // com.candy.assistant.CandyLiveClient.Listener
    public Context context() {
        Context context = appCtx;
        Intrinsics.checkNotNull(context);
        return context;
    }

    @Override // com.candy.assistant.CandyLiveClient.Listener
    public void onStatus(final String text, boolean connected) {
        Intrinsics.checkNotNullParameter(text, "text");
        main.post(new Runnable() { // from class: com.candy.assistant.CandyInPlaceSession$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                CandyInPlaceSession.onStatus$lambda$9(text);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onStatus$lambda$9(String $text) {
        if (running) {
            if (StringsKt.startsWith$default($text, "Listening", false, 2, (Object) null) || StringsKt.startsWith$default($text, "Speaking", false, 2, (Object) null) || StringsKt.startsWith$default($text, "Doing", false, 2, (Object) null)) {
                INSTANCE.touch();
            }
            if (StringsKt.startsWith$default($text, "Listening", false, 2, (Object) null)) {
                LiveGirlOverlay.INSTANCE.setState(VoiceState.LISTENING);
                Pill pill2 = pill;
                if (pill2 != null) {
                    pill2.setState(0, heardUser ? null : "Boliye, main sun rahi hoon…");
                }
                if (!beeped) {
                    beeped = true;
                    INSTANCE.readyTone();
                    return;
                }
                return;
            }
            if (StringsKt.startsWith$default($text, "Speaking", false, 2, (Object) null)) {
                LiveGirlOverlay.INSTANCE.setState(VoiceState.SPEAKING);
                Pill pill3 = pill;
                if (pill3 != null) {
                    pill3.setState(1, null);
                    return;
                }
                return;
            }
            if (!StringsKt.startsWith$default($text, "Doing", false, 2, (Object) null)) {
                Pill pill4 = pill;
                if (pill4 != null) {
                    pill4.setState(3, StringsKt.take($text, 80));
                    return;
                }
                return;
            }
            LiveGirlOverlay.INSTANCE.setState(VoiceState.THINKING);
            Pill pill5 = pill;
            if (pill5 != null) {
                pill5.setState(2, StringsKt.take(StringsKt.replace$default($text, "Doing:", "Kaam:", false, 4, (Object) null), 80));
            }
        }
    }

    @Override // com.candy.assistant.CandyLiveClient.Listener
    public void onUserTranscript(final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        main.post(new Runnable() { // from class: com.candy.assistant.CandyInPlaceSession$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                CandyInPlaceSession.onUserTranscript$lambda$10(text);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onUserTranscript$lambda$10(String $text) {
        if (running) {
            heardUser = true;
            INSTANCE.touch();
            Pill pill2 = pill;
            if (pill2 != null) {
                pill2.show("Aap: " + $text);
            }
            if (INSTANCE.isStopCommand($text)) {
                INSTANCE.endSoon(900L);
            }
        }
    }

    private final boolean isStopCommand(String t) {
        String s = StringsKt.trimEnd(StringsKt.trim((CharSequence) t).toString(), '.', '!', '?', ',').toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(s, "toLowerCase(...)");
        return s.length() <= 22 && STOP_WORDS.containsMatchIn(s);
    }

    @Override // com.candy.assistant.CandyLiveClient.Listener
    public void onCandyTranscript(final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        main.post(new Runnable() { // from class: com.candy.assistant.CandyInPlaceSession$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                CandyInPlaceSession.onCandyTranscript$lambda$11(text);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCandyTranscript$lambda$11(String $text) {
        if (running) {
            INSTANCE.touch();
            Pill pill2 = pill;
            if (pill2 != null) {
                pill2.show("Candy: " + $text);
            }
        }
    }

    @Override // com.candy.assistant.CandyLiveClient.Listener
    public void onError(final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        final Context app = appCtx;
        if (app == null) {
            return;
        }
        main.post(new Runnable() { // from class: com.candy.assistant.CandyInPlaceSession$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                CandyInPlaceSession.onError$lambda$12(app, text);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onError$lambda$12(Context $app, String $text) {
        try {
            Toast.makeText($app, StringsKt.take($text, 180), 1).show();
        } catch (Exception e) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onStopped$lambda$13() {
        INSTANCE.stop(StopReason.ERROR);
    }

    @Override // com.candy.assistant.CandyLiveClient.Listener
    public void onStopped() {
        main.post(new Runnable() { // from class: com.candy.assistant.CandyInPlaceSession$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                CandyInPlaceSession.onStopped$lambda$13();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSleepCommand$lambda$14() {
        if (running) {
            INSTANCE.stop(StopReason.SLEEP_COMMAND);
        }
    }

    @Override // com.candy.assistant.CandyLiveClient.Listener
    public void onSleepCommand() {
        main.post(new Runnable() { // from class: com.candy.assistant.CandyInPlaceSession$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                CandyInPlaceSession.onSleepCommand$lambda$14();
            }
        });
    }

    private final void showPill(Context app) {
        if (Settings.canDrawOverlays(app)) {
            try {
                Object systemService = app.getSystemService("window");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                WindowManager manager = (WindowManager) systemService;
                wm = manager;
                Pill p = new Pill(app, new Function0() { // from class: com.candy.assistant.CandyInPlaceSession$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CandyInPlaceSession.showPill$lambda$15();
                    }
                });
                WindowManager.LayoutParams $this$showPill_u24lambda_u2416 = new WindowManager.LayoutParams(-2, -2, 2038, 524328, -3);
                $this$showPill_u24lambda_u2416.gravity = 49;
                $this$showPill_u24lambda_u2416.y = (int) (40 * app.getResources().getDisplayMetrics().density);
                manager.addView(p, $this$showPill_u24lambda_u2416);
                pill = p;
                p.setState(3, "Candy on ho rahi hai…");
            } catch (Exception e) {
                pill = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showPill$lambda$15() {
        INSTANCE.stop(StopReason.USER);
        return Unit.INSTANCE;
    }

    private final void hidePill() {
        Pill p = pill;
        pill = null;
        if (p != null) {
            try {
                WindowManager windowManager = wm;
                if (windowManager != null) {
                    windowManager.removeView(p);
                }
            } catch (Exception e) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CandyInPlaceSession.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0002\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000eJ\u000e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/candy/assistant/CandyInPlaceSession$Pill;", "Landroid/widget/LinearLayout;", "ctx", "Landroid/content/Context;", "onClose", "Lkotlin/Function0;", "", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "dot", "Lcom/candy/assistant/CandyInPlaceSession$Dot;", "label", "Landroid/widget/TextView;", "sentence", "", "setState", "state", "", "text", "show", "level", "l", "", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    static final class Pill extends LinearLayout {
        public static final int CONNECTING = 3;
        public static final int LISTENING = 0;
        public static final int SPEAKING = 1;
        public static final int WORKING = 2;
        private final Dot dot;
        private final TextView label;
        private String sentence;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Pill(Context ctx, final Function0<Unit> onClose) {
            super(ctx);
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(onClose, "onClose");
            this.dot = new Dot(ctx);
            this.label = new TextView(ctx);
            this.sentence = "";
            float d = ctx.getResources().getDisplayMetrics().density;
            setOrientation(0);
            setGravity(16);
            float f = 8;
            setPadding((int) (12 * d), (int) (f * d), (int) (4 * d), (int) (f * d));
            GradientDrawable $this$_init__u24lambda_u240 = new GradientDrawable();
            $this$_init__u24lambda_u240.setCornerRadius(28 * d);
            $this$_init__u24lambda_u240.setColor(Color.parseColor("#E61A1D24"));
            $this$_init__u24lambda_u240.setStroke(Math.max(1, (int) d), Color.parseColor("#33FFFFFF"));
            setBackground($this$_init__u24lambda_u240);
            setElevation(f * d);
            float f2 = 26;
            addView(this.dot, new LinearLayout.LayoutParams((int) (f2 * d), (int) (f2 * d)));
            TextView $this$_init__u24lambda_u241 = this.label;
            $this$_init__u24lambda_u241.setTextColor(-1);
            $this$_init__u24lambda_u241.setTextSize(2, 13.0f);
            $this$_init__u24lambda_u241.setMaxLines(2);
            $this$_init__u24lambda_u241.setEllipsize(TextUtils.TruncateAt.END);
            $this$_init__u24lambda_u241.setMaxWidth((int) (ctx.getResources().getDisplayMetrics().widthPixels * 0.62f));
            $this$_init__u24lambda_u241.setPadding((int) (10 * d), 0, (int) (f * d), 0);
            addView(this.label, new LinearLayout.LayoutParams(-2, -2));
            TextView $this$_init__u24lambda_u243 = new TextView(ctx);
            $this$_init__u24lambda_u243.setText("✕");
            $this$_init__u24lambda_u243.setTextColor(Color.parseColor("#CCFFFFFF"));
            $this$_init__u24lambda_u243.setTextSize(2, 16.0f);
            $this$_init__u24lambda_u243.setGravity(17);
            $this$_init__u24lambda_u243.setOnClickListener(new View.OnClickListener() { // from class: com.candy.assistant.CandyInPlaceSession$Pill$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    onClose.invoke();
                }
            });
            float f3 = 36;
            addView($this$_init__u24lambda_u243, new LinearLayout.LayoutParams((int) (f3 * d), (int) (f3 * d)));
        }

        public final void setState(int state, String text) {
            int color;
            String text2;
            Dot dot = this.dot;
            switch (state) {
                case 0:
                    color = Color.parseColor("#4FE3C1");
                    break;
                case 1:
                    color = Color.parseColor("#B28CFF");
                    break;
                case 2:
                    color = Color.parseColor("#FFC857");
                    break;
                default:
                    color = Color.parseColor("#8AA4FF");
                    break;
            }
            dot.setColor(color);
            if (text == null) {
                if (this.sentence.length() == 0) {
                    TextView textView = this.label;
                    switch (state) {
                        case 0:
                            break;
                        case 1:
                            break;
                        default:
                            text2 = this.label.getText();
                            break;
                    }
                    textView.setText(text2);
                    return;
                }
                return;
            }
            this.sentence = "";
            this.label.setText(text);
        }

        public final void show(String text) {
            String str;
            Intrinsics.checkNotNullParameter(text, "text");
            this.sentence = text;
            TextView textView = this.label;
            if (text.length() > 110) {
                str = "…" + StringsKt.takeLast(text, 108);
            } else {
                str = text;
            }
            textView.setText(str);
        }

        public final void level(float l) {
            this.dot.setLevel(l);
        }
    }

    /* JADX INFO: compiled from: CandyInPlaceSession.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\tJ\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/candy/assistant/CandyInPlaceSession$Dot;", "Landroid/view/View;", "ctx", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "paint", "Landroid/graphics/Paint;", "lvl", "", "v", "", "color", "getColor", "()I", "setColor", "(I)V", "setLevel", "", "l", "onDraw", "canvas", "Landroid/graphics/Canvas;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    private static final class Dot extends View {
        private int color;
        private float lvl;
        private final Paint paint;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Dot(Context ctx) {
            super(ctx);
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            this.paint = new Paint(1);
            this.color = Color.parseColor("#4FE3C1");
        }

        public final int getColor() {
            return this.color;
        }

        public final void setColor(int v) {
            this.color = v;
            invalidate();
        }

        public final void setLevel(float l) {
            this.lvl += (RangesKt.coerceIn(l, 0.0f, 1.0f) - this.lvl) * 0.5f;
            invalidate();
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            float cx = getWidth() / 2.0f;
            float cy = getHeight() / 2.0f;
            float half = Math.min(getWidth(), getHeight()) / 2.0f;
            float base = 0.56f * half;
            this.paint.setColor(this.color);
            this.paint.setAlpha(70);
            canvas.drawCircle(cx, cy, ((half - base) * this.lvl) + base, this.paint);
            this.paint.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
            canvas.drawCircle(cx, cy, base, this.paint);
        }
    }
}

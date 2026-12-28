package com.candy.assistant;

import android.content.Context;
import android.media.AudioRecord;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import android.os.Looper;
import android.speech.tts.TextToSpeech;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import org.vosk.Model;
import org.vosk.Recognizer;

/* JADX INFO: compiled from: OfflineCandy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000s\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f*\u0001\u001c\u0018\u0000 ?2\u00020\u0001:\u0002>?B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010 \u001a\u00020\u001fJ\u000e\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020#J\b\u0010&\u001a\u00020\u001fH\u0002J\u001a\u0010'\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020#2\b\b\u0002\u0010(\u001a\u00020#H\u0002J\u0010\u0010)\u001a\u00020#2\u0006\u0010*\u001a\u00020#H\u0002J)\u0010+\u001a\u00020\u00132\u0006\u0010,\u001a\u00020#2\u0012\u0010-\u001a\n\u0012\u0006\b\u0001\u0012\u00020#0.\"\u00020#H\u0002¢\u0006\u0002\u0010/J\u001a\u00100\u001a\u0002012\u0006\u00102\u001a\u00020#2\b\b\u0002\u00103\u001a\u000204H\u0002J\u0018\u00105\u001a\u00020\u001f2\u0006\u00106\u001a\u00020#2\u0006\u00107\u001a\u00020\u0013H\u0002J\u0010\u00108\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020#H\u0002J\u0010\u00109\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020#H\u0002J\u0010\u0010:\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020#H\u0002J\u0010\u0010;\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020#H\u0002J\u0010\u0010<\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020#H\u0002J\u0010\u0010=\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020#H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001d¨\u0006@"}, d2 = {"Lcom/candy/assistant/OfflineCandy;", "", AssistantState.OWNER_APP, "Landroid/content/Context;", "cb", "Lcom/candy/assistant/OfflineCandy$Callback;", "<init>", "(Landroid/content/Context;Lcom/candy/assistant/OfflineCandy$Callback;)V", "awakeMs", "", "getAwakeMs", "()J", "main", "Landroid/os/Handler;", "worker", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/ExecutorService;", "running", "", "speaking", "awakeUntil", "tts", "Landroid/speech/tts/TextToSpeech;", "ttsReady", "thread", "Ljava/lang/Thread;", "netCheck", "com/candy/assistant/OfflineCandy$netCheck$1", "Lcom/candy/assistant/OfflineCandy$netCheck$1;", "start", "", "stop", "handleTyped", "text", "", "handleEvent", "event", "listenLoop", "say", "display", "norm", "s", "has", "t", "w", "", "(Ljava/lang/String;[Ljava/lang/String;)Z", "run", "Lcom/candy/assistant/ActionResult;", "tool", "args", "Lorg/json/JSONObject;", "handle", "raw", "typed", "openOrTap", "volume", "alarm", "timer", "call", "recall", "Callback", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class OfflineCandy {
    private static final long AWAKE_MS = 25000;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Context app;
    private volatile long awakeUntil;
    private final Callback cb;
    private final Handler main;
    private final Runnable netCheck;
    private volatile boolean running;
    private volatile boolean speaking;
    private Thread thread;
    private TextToSpeech tts;
    private boolean ttsReady;
    private final ExecutorService worker;

    /* JADX INFO: compiled from: OfflineCandy.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H&¨\u0006\f"}, d2 = {"Lcom/candy/assistant/OfflineCandy$Callback;", "", "onStatus", "", "text", "", "onUser", "onCandy", "onBackOnline", "onStopRequested", "onFailed", "message", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public interface Callback {
        void onBackOnline();

        void onCandy(String text);

        void onFailed(String message);

        void onStatus(String text);

        void onStopRequested();

        void onUser(String text);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.candy.assistant.OfflineCandy$netCheck$1] */
    public OfflineCandy(Context app, Callback cb) {
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.app = app;
        this.cb = cb;
        this.main = new Handler(Looper.getMainLooper());
        this.worker = Executors.newSingleThreadExecutor();
        this.netCheck = new Runnable() { // from class: com.candy.assistant.OfflineCandy$netCheck$1
            @Override // java.lang.Runnable
            public void run() {
                if (OfflineCandy.this.running) {
                    if (OfflineCandy.INSTANCE.hasInternet(OfflineCandy.this.app)) {
                        OfflineCandy.this.cb.onBackOnline();
                    } else {
                        OfflineCandy.this.main.postDelayed(this, 6000L);
                    }
                }
            }
        };
    }

    /* JADX INFO: compiled from: OfflineCandy.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0007J\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/candy/assistant/OfflineCandy$Companion;", "", "<init>", "()V", "AWAKE_MS", "", "hasInternet", "", "c", "Landroid/content/Context;", "enabled", "setEnabled", "", "on", "modelReady", "subText", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean hasInternet(Context c) {
            Intrinsics.checkNotNullParameter(c, "c");
            try {
                Object systemService = c.getApplicationContext().getSystemService("connectivity");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                ConnectivityManager cm = (ConnectivityManager) systemService;
                Network n = cm.getActiveNetwork();
                NetworkCapabilities caps = n != null ? cm.getNetworkCapabilities(n) : null;
                return caps != null && caps.hasCapability(12) && caps.hasCapability(16);
            } catch (Throwable th) {
                return true;
            }
        }

        public final boolean enabled(Context c) {
            Intrinsics.checkNotNullParameter(c, "c");
            return c.getApplicationContext().getSharedPreferences("mira_settings", 0).getBoolean("offline_mode", true);
        }

        public final void setEnabled(Context c, boolean on) {
            Intrinsics.checkNotNullParameter(c, "c");
            c.getApplicationContext().getSharedPreferences("mira_settings", 0).edit().putBoolean("offline_mode", on).apply();
        }

        public final boolean modelReady(Context c) {
            Intrinsics.checkNotNullParameter(c, "c");
            return new File(new File(c.getApplicationContext().getFilesDir(), "vosk-model"), ".ok").exists();
        }

        public final String subText(Context c) {
            Intrinsics.checkNotNullParameter(c, "c");
            if (enabled(c)) {
                return modelReady(c) ? "ON • net na ho to phone ke kaam offline karti hai" : "ON • pehle Settings > Hey Candy me model download karo";
            }
            return "OFF • internet na ho to Candy kaam nahi karegi";
        }
    }

    private final long getAwakeMs() {
        return AWAKE_MS;
    }

    public final void start() {
        if (this.running) {
            return;
        }
        this.running = true;
        this.awakeUntil = System.currentTimeMillis() + getAwakeMs();
        this.main.post(new Runnable() { // from class: com.candy.assistant.OfflineCandy$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                OfflineCandy.start$lambda$1(OfflineCandy.this);
            }
        });
        this.main.postDelayed(this.netCheck, 6000L);
        this.cb.onStatus("Offline mode • 'Candy' bol ke kaam batao");
        Thread it = new Thread(new Runnable() { // from class: com.candy.assistant.OfflineCandy$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                OfflineCandy.this.listenLoop();
            }
        });
        it.start();
        this.thread = it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$1(final OfflineCandy this$0) {
        try {
            this$0.tts = new TextToSpeech(this$0.app, new TextToSpeech.OnInitListener() { // from class: com.candy.assistant.OfflineCandy$$ExternalSyntheticLambda1
                @Override // android.speech.tts.TextToSpeech.OnInitListener
                public final void onInit(int i) {
                    OfflineCandy.start$lambda$1$lambda$0(this$0, i);
                }
            });
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$1$lambda$0(OfflineCandy this$0, int st) {
        TextToSpeech t;
        if (st != 0 || (t = this$0.tts) == null) {
            return;
        }
        int r = t.setLanguage(new Locale("hi", "IN"));
        switch (r) {
            case -2:
            case -1:
                t.setLanguage(new Locale("en", "IN"));
                break;
        }
        t.setOnUtteranceProgressListener(new OfflineCandy$start$1$1$1(this$0));
        this$0.ttsReady = true;
        say$default(this$0, "Internet nahi hai, main offline mode me hu. Phone ke kaam bol do: app kholna, time, alarm, call, yaad rakhna.", null, 2, null);
    }

    public final void stop() {
        this.running = false;
        this.main.removeCallbacks(this.netCheck);
        final TextToSpeech t = this.tts;
        this.tts = null;
        this.ttsReady = false;
        this.main.post(new Runnable() { // from class: com.candy.assistant.OfflineCandy$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                OfflineCandy.stop$lambda$4(t);
            }
        });
        this.worker.shutdown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stop$lambda$4(TextToSpeech $t) {
        if ($t != null) {
            try {
                $t.stop();
            } catch (Throwable th) {
                return;
            }
        }
        if ($t != null) {
            $t.shutdown();
        }
    }

    public final void handleTyped(final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.awakeUntil = System.currentTimeMillis() + getAwakeMs();
        try {
            this.worker.execute(new Runnable() { // from class: com.candy.assistant.OfflineCandy$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                try {
                    OfflineCandy.this.handle(text, true);
                                } catch (Exception _e) {
                    throw (_e instanceof RuntimeException) ? (RuntimeException) _e : new RuntimeException(_e);
                }
            }
            });
        } catch (Throwable th) {
        }
    }

    public final void handleEvent(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void listenLoop() {
        String text;
        AudioRecord rec = null;
        Recognizer r = null;
        try {
            Model model = VoskShared.INSTANCE.model(this.app);
            Recognizer r2 = new Recognizer(model, 16000.0f);
            int min = AudioRecord.getMinBufferSize(16000, 16, 2);
            AudioRecord rec2 = new AudioRecord(6, 16000, 16, 2, Math.max(min, 6400) * 2);
            if (rec2.getState() != 1) {
                throw new IllegalStateException("mic busy");
            }
            rec2.startRecording();
            byte[] buf = new byte[3200];
            boolean wasSpeaking = false;
            while (this.running) {
                int n = rec2.read(buf, 0, buf.length);
                if (n <= 0) {
                    Thread.sleep(20L);
                } else if (this.speaking) {
                    wasSpeaking = true;
                } else {
                    if (wasSpeaking) {
                        wasSpeaking = false;
                        try {
                            r2.reset();
                        } catch (Throwable th) {
                        }
                    }
                    if (r2.acceptWaveForm(buf, n)) {
                        try {
                            text = new JSONObject(r2.getResult()).optString("text");
                        } catch (Throwable th2) {
                            text = "";
                        }
                        Intrinsics.checkNotNull(text);
                        if (!StringsKt.isBlank(text)) {
                            final String t = text;
                            this.worker.execute(new Runnable() { // from class: com.candy.assistant.OfflineCandy$$ExternalSyntheticLambda6
                                @Override // java.lang.Runnable
                                public final void run() {
                try {
                                    OfflineCandy.listenLoop$lambda$6(OfflineCandy.this, t);
                                                } catch (Exception _e) {
                    throw (_e instanceof RuntimeException) ? (RuntimeException) _e : new RuntimeException(_e);
                }
            }
                            });
                        }
                    }
                }
            }
            try {
                rec2.stop();
            } catch (Throwable th3) {
            }
            try {
                rec2.release();
            } catch (Throwable th4) {
            }
            try {
                r2.close();
            } catch (Throwable th5) {
            }
        } catch (Throwable e) {
            try {
                if (this.running) {
                    Callback callback = this.cb;
                    String message = e.getMessage();
                    if (message == null) {
                        message = "mic ya model ki dikkat";
                    }
                    callback.onFailed("Offline mode shuru nahi hua: " + message + ". Settings > Hey Candy me offline speech model download karo.");
                }
            } finally {
                if (0 != 0) {
                    try {
                        rec.stop();
                    } catch (Throwable th6) {
                    }
                }
                if (0 != 0) {
                    try {
                        rec.release();
                    } catch (Throwable th7) {
                    }
                }
                if (0 != 0) {
                    try {
                        r.close();
                    } catch (Throwable th8) {
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenLoop$lambda$6(OfflineCandy this$0, String $t) throws JSONException, IOException {
        Intrinsics.checkNotNull($t);
        this$0.handle($t, false);
    }

    static /* synthetic */ void say$default(OfflineCandy offlineCandy, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        offlineCandy.say(str, str2);
    }

    private final void say(String text, String display) {
        this.cb.onCandy(display);
        TextToSpeech t = this.tts;
        if (t != null && this.ttsReady) {
            this.speaking = true;
            try {
                t.speak(text, 0, null, "oc" + System.nanoTime());
            } catch (Throwable th) {
                this.speaking = false;
            }
        }
    }

    private final String norm(String s) {
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = s.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.trim((CharSequence) new Regex("\\s+").replace(new Regex("[^\\p{L}\\p{N}\\p{M}: ]").replace(lowerCase, " "), " ")).toString();
    }

    private final boolean has(String t, String... w) {
        for (String x : w) {
            if (KtCompat.contains$default((CharSequence) t, (CharSequence) x, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    static /* synthetic */ ActionResult run$default(OfflineCandy offlineCandy, String str, JSONObject jSONObject, int i, Object obj) {
        if ((i & 2) != 0) {
            jSONObject = new JSONObject();
        }
        return offlineCandy.run(str, jSONObject);
    }

    private final ActionResult run(String tool, JSONObject args) {
        try {
            return new ActionExecutor(this.app).execute(tool, args);
        } catch (Exception e) {
            return new ActionResult(false, "Nahi ho paya: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handle(String raw, boolean typed) throws JSONException, IOException {
        String t = norm(raw);
        if (StringsKt.isBlank(t)) {
            return;
        }
        long now = System.currentTimeMillis();
        boolean named = new Regex("(^| )(candy|kandy|kandi|candie|कैंडी)( |$)").containsMatchIn(t);
        if (typed || named || now <= this.awakeUntil) {
            this.awakeUntil = getAwakeMs() + now;
            this.cb.onUser(raw);
            String t2 = StringsKt.trim((CharSequence) new Regex("\\s+").replace(new Regex("(^| )(hey|hi|hello|ok|okay|oye|arre|candy|kandy|kandi|candie|कैंडी)( |$)").replace(t, " "), " ")).toString();
            if (StringsKt.isBlank(t2)) {
                say$default(this, "Haan, bolo.", null, 2, null);
                return;
            }
            if (has(t2, "band karo", "bye", "alvida", "stop candy", "session band", "बंद करो")) {
                say$default(this, "Theek hai, bye.", null, 2, null);
                this.main.postDelayed(new Runnable() { // from class: com.candy.assistant.OfflineCandy$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        OfflineCandy.handle$lambda$7(OfflineCandy.this);
                    }
                }, AssistantStateMachine.QUIET_SLEEP_MS);
                return;
            }
            if (!has(t2, "time", "samay", "kitne baje", "baje hain", "date", "tarikh", "aaj kaun sa din", "kya din", "टाइम", "समय") || has(t2, "alarm", "timer")) {
                if (has(t2, "battery", "charge", "बैटरी")) {
                    say$default(this, run$default(this, "battery_status", null, 2, null).getMessage(), null, 2, null);
                    return;
                }
                if (has(t2, "torch", "flashlight", "flash light", "टॉर्च")) {
                    boolean off = has(t2, "off", "band", "bujha", "बंद");
                    JSONObject jSONObjectPut = new JSONObject().put("on", !off);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                    String message = run("flashlight", jSONObjectPut).getMessage();
                    if (StringsKt.isBlank(message)) {
                        message = off ? "Torch band." : "Torch on.";
                    }
                    say$default(this, message, null, 2, null);
                    return;
                }
                if (has(t2, "volume", "awaaz", "आवाज़")) {
                    volume(t2);
                    return;
                }
                if (has(t2, "alarm")) {
                    alarm(t2);
                    return;
                }
                if (has(t2, "timer")) {
                    timer(t2);
                    return;
                }
                if (new Regex("(^| )(call|dial|phone laga|फोन)( |$)").containsMatchIn(t2) || has(t2, " ko call", "call karo", "call kar do", "call laga")) {
                    call(t2);
                    return;
                }
                if (KtCompat.find$default(new Regex("^(yaad rakho|yaad rakh|remember|note kar|याद रखो)\\s+(.+)"), t2, 0, 2, null) == null) {
                    if (has(t2, "mera naam", "my name")) {
                        String n = LocalMemory.INSTANCE.userName(this.app);
                        say$default(this, !StringsKt.isBlank(n) ? "Tumhara naam " + n + " hai." : "Mujhe abhi tumhara naam pata nahi hai.", null, 2, null);
                        return;
                    }
                    if (has(t2, "yaad hai", "yaad he", "kya pata", "mere baare", "maine bataya", "pasand", "याद है")) {
                        recall(t2);
                        return;
                    }
                    if (has(t2, "scroll", "स्क्रॉल")) {
                        boolean up = new Regex("(^| )(up|upar|oopar|ऊपर)( |$)").containsMatchIn(t2);
                        JSONObject jSONObjectPut2 = new JSONObject().put("direction", up ? "up" : "down");
                        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
                        String message2 = run("scroll_screen", jSONObjectPut2).getMessage();
                        if (StringsKt.isBlank(message2)) {
                            message2 = "Scroll kar diya.";
                        }
                        say$default(this, message2, null, 2, null);
                        return;
                    }
                    openOrTap(t2);
                    return;
                }
                MatchResult matchResultFind$default = KtCompat.find$default(new Regex("^(yaad rakho|yaad rakh|remember|note kar|याद रखो)\\s+(.+)"), t2, 0, 2, null);
                Intrinsics.checkNotNull(matchResultFind$default);
                String fact = matchResultFind$default.getGroupValues().get(2);
                CandyMemory.INSTANCE.addFact(this.app, fact, 2);
                say$default(this, "Yaad rakh liya.", null, 2, null);
                return;
            }
            say$default(this, StringsKt.removePrefix(run$default(this, "get_current_time", null, 2, null).getMessage(), (CharSequence) "Abhi ka sahi samay: "), null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handle$lambda$7(OfflineCandy this$0) {
        this$0.cb.onStopRequested();
    }

    private final void openOrTap(String t) throws JSONException {
        String str;
        List<String> groupValues;
        List<String> groupValues2;
        Set filler = SetsKt.setOf(new String[]{"please", "plz", "zara", "jara", "ek", "baar", "ab", "bhai", "yaar", "mujhe", AssistantState.OWNER_APP, "ko", "ka", "ki", "ke", "me", "mein", "par", "pe"});
        List<String> openVerbs = CollectionsKt.listOf(new String[]{"khol do", "khol de", "kholo", "khol", "open karo", "open kar do", "open kar", "chalu karo", "chalu kar do", "start karo", "खोलो", "खोल दो", "खोल"});
        String appName = null;
        if (KtCompat.startsWith$default(t, "open ", false, 2, (Object) null)) {
            appName = openOrTap$clean(filler, StringsKt.removePrefix(t, (CharSequence) "open "));
        } else {
            for (String v : openVerbs) {
                if (KtCompat.endsWith$default(t, " " + v, false, 2, (Object) null)) {
                    appName = openOrTap$clean(filler, StringsKt.removeSuffix(t, (CharSequence) (" " + v)));
                    break;
                }
            }
        }
        String str2 = appName;
        if (!(str2 == null || StringsKt.isBlank(str2)) && KtCompat.split$default((CharSequence) appName, new String[]{" "}, false, 0, 6, (Object) null).size() <= 3) {
            JSONObject jSONObjectPut = new JSONObject().put("app_name", appName);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            ActionResult r = run("open_app", jSONObjectPut);
            say$default(this, r.getOk() ? appName + " khol diya." : StringsKt.take(r.getMessage(), 120), null, 2, null);
            return;
        }
        MatchResult m1 = KtCompat.find$default(new Regex("^(.+?) (par|pe|पर) (click|tap|touch|dabao|क्लिक|टैप|दबाओ)"), t, 0, 2, null);
        MatchResult m2 = KtCompat.find$default(new Regex("^(click|tap|क्लिक|टैप) (.+)$"), t, 0, 2, null);
        if (m1 == null || (groupValues2 = m1.getGroupValues()) == null || (str = groupValues2.get(1)) == null) {
            str = (m2 == null || (groupValues = m2.getGroupValues()) == null) ? "" : groupValues.get(2);
        }
        String target = openOrTap$clean(filler, str);
        if (StringsKt.isBlank(target) || KtCompat.split$default((CharSequence) target, new String[]{" "}, false, 0, 6, (Object) null).size() > 4) {
            say$default(this, "Abhi internet nahi hai, isliye main sirf phone ke kaam kar sakti hu: app kholna, time, battery, alarm, timer, call, torch, volume ya yaad rakhna. Baaki baat net aane par karungi.", null, 2, null);
            return;
        }
        JSONObject jSONObjectPut2 = new JSONObject().put("text", target);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        String message = run("click_on_screen", jSONObjectPut2).getMessage();
        if (StringsKt.isBlank(message)) {
            message = "Click kar diya.";
        }
        say$default(this, message, null, 2, null);
    }

    private static final String openOrTap$clean(Set<String> set, String x) {
        Iterable $this$filter$iv = KtCompat.split$default((CharSequence) StringsKt.trim((CharSequence) x).toString(), new String[]{" "}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!StringsKt.isBlank(it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List w = CollectionsKt.toMutableList(destination$iv$iv);
        while (!w.isEmpty() && set.contains(CollectionsKt.first(w))) {
            w.remove(0);
        }
        while (!w.isEmpty() && set.contains(CollectionsKt.last(w))) {
            w.remove(w.size() - 1);
        }
        return KtCompat.joinToString$default(w, " ", null, null, 0, null, null, 62, null);
    }

    private final void volume(String t) throws JSONException {
        String str = "mute";
        if (!has(t, "mute", "chup", "silent")) {
            str = "max";
            if (!has(t, "max", "full", "poori")) {
                str = "down";
                if (!has(t, "kam", "down", "ghata", "low", "decrease", "कम")) {
                    str = "up";
                }
            }
        }
        String a = str;
        JSONObject jSONObjectPut = new JSONObject().put("action", a);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        String message = run("control_volume", jSONObjectPut).getMessage();
        if (StringsKt.isBlank(message)) {
            message = "Volume badal diya.";
        }
        say$default(this, message, null, 2, null);
    }

    private final void alarm(String t) throws JSONException {
        String strTake;
        MatchResult m = KtCompat.find$default(new Regex("(\\d{1,2})(?::| )?(\\d{2})?"), t, 0, 2, null);
        if (m == null) {
            say$default(this, "Alarm kitne baje ka lagana hai?", null, 2, null);
            return;
        }
        int h = Integer.parseInt(m.getGroupValues().get(1));
        String str = m.getGroupValues().get(2);
        if (StringsKt.isBlank(str)) {
            str = "0";
        }
        int mi = Integer.parseInt(str);
        boolean pm = has(t, "pm", "shaam", "sham", "raat", "dopahar", "evening", "night", "शाम", "रात");
        if (pm && h < 12) {
            h += 12;
        }
        if (h > 23 || mi > 59) {
            say$default(this, "Time samajh nahi aaya, dobara bolo.", null, 2, null);
            return;
        }
        JSONObject jSONObjectPut = new JSONObject().put("hour", h).put("minute", mi);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        ActionResult r = run("set_alarm", jSONObjectPut);
        if (r.getOk()) {
            String str2 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(mi)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            strTake = "Alarm " + h + ":" + str2 + " ka laga diya.";
        } else {
            strTake = StringsKt.take(r.getMessage(), 120);
        }
        say$default(this, strTake, null, 2, null);
    }

    private final void timer(String t) throws JSONException {
        int sec;
        MatchResult m = KtCompat.find$default(new Regex("(\\d{1,4})"), t, 0, 2, null);
        if (m == null) {
            say$default(this, "Timer kitni der ka lagana hai?", null, 2, null);
            return;
        }
        int n = Integer.parseInt(m.getGroupValues().get(1));
        if (has(t, "ghant", "hour", "घंट")) {
            sec = n * 3600;
        } else {
            sec = has(t, "second", "sec", "सेकंड") ? n : n * 60;
        }
        JSONObject jSONObjectPut = new JSONObject().put("seconds", sec);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        ActionResult r = run("set_timer", jSONObjectPut);
        say$default(this, r.getOk() ? "Timer laga diya." : StringsKt.take(r.getMessage(), 120), null, 2, null);
    }

    private final void call(String t) throws JSONException, IOException {
        String $this$filterTo$iv$iv = t;
        Appendable destination$iv$iv = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (Character.isDigit(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String digits = ((StringBuilder) destination$iv$iv).toString();
        Intrinsics.checkNotNullExpressionValue(digits, "toString(...)");
        if (digits.length() >= 8) {
            JSONObject jSONObjectPut = new JSONObject().put("number", digits);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            String strTake = StringsKt.take(run("make_phone_call", jSONObjectPut).getMessage(), 140);
            if (StringsKt.isBlank(strTake)) {
                strTake = "Call laga rahi hu.";
            }
            say$default(this, strTake, null, 2, null);
            return;
        }
        String strReplace$default = t;
        for (String w : CollectionsKt.listOf(new String[]{"call karo", "call kar do", "call laga do", "call laga", "ko call", "call", "dial", "phone laga", "karo", "kar do", "फोन"})) {
            strReplace$default = KtCompat.replace$default(strReplace$default, w, " ", false, 4, (Object) null);
        }
        Object name = StringsKt.trim((CharSequence) new Regex("\\s+").replace(strReplace$default, " ")).toString();
        if (StringsKt.isBlank((CharSequence) name)) {
            say$default(this, "Kisko call karna hai?", null, 2, null);
            return;
        }
        JSONObject jSONObjectPut2 = new JSONObject().put("contact_name", name);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        String strTake2 = StringsKt.take(run("make_phone_call", jSONObjectPut2).getMessage(), 140);
        if (StringsKt.isBlank(strTake2)) {
            strTake2 = name + " ko call laga rahi hu.";
        }
        say$default(this, strTake2, null, 2, null);
    }

    private final void recall(String t) {
        Set stop = SetsKt.setOf(new String[]{"kya", "hai", "he", "mere", "mera", "baare", "me", "mein", "yaad", "tumhe", "tumko", "pata", "maine", "bataya", "tha", "kab", "ko", "ki", "ka", "ke"});
        Iterable $this$filter$iv = KtCompat.split$default((CharSequence) t, new String[]{" "}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (it.length() >= 3 && !stop.contains(it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        String q = KtCompat.joinToString$default((List) destination$iv$iv, " ", null, null, 0, null, null, 62, null);
        String res = CandyMemory.INSTANCE.search(this.app, StringsKt.isBlank(q) ? t : q, 4);
        Iterable $this$filter$iv2 = StringsKt.lines(res);
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            String it2 = (String) element$iv$iv2;
            if (KtCompat.startsWith$default(it2, "- ", false, 2, (Object) null)) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it3 = (String) item$iv$iv;
            destination$iv$iv3.add(StringsKt.trim((CharSequence) StringsKt.removePrefix(it3, (CharSequence) "- ")).toString());
        }
        List lines = CollectionsKt.take((List) destination$iv$iv3, 3);
        say$default(this, lines.isEmpty() ? "Is baare me mujhe kuch yaad nahi aa raha." : "Mujhe ye yaad hai: " + KtCompat.joinToString$default(lines, ". ", null, null, 0, null, null, 62, null), null, 2, null);
    }
}

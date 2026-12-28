package com.candy.assistant;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.media.audiofx.LoudnessEnhancer;
import android.util.Base64;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: CandyBackgroundAnnouncer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\fJ\u000e\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0005J\b\u0010\u001c\u001a\u00020\u0018H\u0002J\u0010\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\fH\u0002J\u0010\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u0005H\u0002J@\u0010!\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$\u0018\u00010\"2\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\b\u0010'\u001a\u0004\u0018\u00010\u00052\u0006\u0010(\u001a\u00020$H\u0002J\u0018\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020#2\u0006\u0010+\u001a\u00020$H\u0002J\u0006\u0010,\u001a\u00020\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u0006-"}, d2 = {"Lcom/candy/assistant/CandyBackgroundAnnouncer;", "", "<init>", "()V", "TTS_MODEL", "", "TTS_MODEL_OLD", "TTS_VOICE", "TTS_STYLE", "queue", "Ljava/util/concurrent/LinkedBlockingQueue;", "appCtx", "Landroid/content/Context;", "worker", "Ljava/lang/Thread;", "track", "Landroid/media/AudioTrack;", "http", "Lokhttp3/OkHttpClient;", "getHttp", "()Lokhttp3/OkHttpClient;", "http$delegate", "Lkotlin/Lazy;", "initialize", "", "context", "speak", "message", "ensureWorker", "apiKey", "ctx", "say", "text", "fetch", "Lkotlin/Pair;", "", "", "key", "model", "style", "voiceShape", "play", "pcm", "rate", "shutdown", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyBackgroundAnnouncer {
    private static final String TTS_MODEL = "gemini-3.8-flash-lite-tts";
    private static final String TTS_MODEL_OLD = "gemini-3.1-flash-tts-preview";
    private static final String TTS_VOICE = "Zephyr";
    private static volatile Context appCtx;
    private static volatile AudioTrack track;
    private static volatile Thread worker;
    public static final CandyBackgroundAnnouncer INSTANCE = new CandyBackgroundAnnouncer();
    private static final String TTS_STYLE = ZephyrTune.STYLE;
    private static final LinkedBlockingQueue<String> queue = new LinkedBlockingQueue<>(5);

    /* JADX INFO: renamed from: http$delegate, reason: from kotlin metadata */
    private static final Lazy http = LazyKt.lazy(new Function0() { // from class: com.candy.assistant.CandyBackgroundAnnouncer$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CandyBackgroundAnnouncer.http_delegate$lambda$0();
        }
    });

    private CandyBackgroundAnnouncer() {
    }

    private final OkHttpClient getHttp() {
        return (OkHttpClient) http.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient http_delegate$lambda$0() {
        return new OkHttpClient.Builder().connectTimeout(10L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).build();
    }

    public final void initialize(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        appCtx = context.getApplicationContext();
        ensureWorker();
    }

    public final void speak(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String clean = StringsKt.take(StringsKt.trim((CharSequence) new Regex("\\s+").replace(message, " ")).toString(), 300);
        if (StringsKt.isBlank(clean)) {
            return;
        }
        ensureWorker();
        if (!queue.offer(clean)) {
            queue.poll();
            queue.offer(clean);
        }
    }

    private final void ensureWorker() {
        Thread thread = worker;
        boolean z = false;
        if (thread != null && thread.isAlive()) {
            return;
        }
        synchronized (this) {
            Thread thread2 = worker;
            if (thread2 != null && thread2.isAlive()) {
                z = true;
            }
            if (z) {
                return;
            }
            Thread t = new Thread(new Runnable() { // from class: com.candy.assistant.CandyBackgroundAnnouncer$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CandyBackgroundAnnouncer.ensureWorker$lambda$2$lambda$1();
                }
            });
            t.setDaemon(true);
            t.setName("candy-announcer");
            worker = t;
            t.start();
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ensureWorker$lambda$2$lambda$1() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                String text = queue.take();
                try {
                    CandyBackgroundAnnouncer candyBackgroundAnnouncer = INSTANCE;
                    Intrinsics.checkNotNull(text);
                    candyBackgroundAnnouncer.say(text);
                } catch (InterruptedException e) {
                    throw new InterruptedException();
                }
            } catch (InterruptedException e2) {
                return;
            }
        }
    }

    private final String apiKey(Context ctx) {
        String saved = ctx.getSharedPreferences("mira_settings", 0).getString("gemini_api_key", "");
        if (saved == null) {
            saved = "";
        }
        String raw = StringsKt.isBlank(CandyLiveClient.INSTANCE.sanitizeKey(saved)) ? "" : saved;
        return CandyLiveClient.INSTANCE.sanitizeKey(raw);
    }

    private final void say(String text) throws InterruptedException {
        Context ctx = appCtx;
        if (ctx == null) {
            return;
        }
        String key = apiKey(ctx);
        if (StringsKt.isBlank(key)) {
            return;
        }
        byte[] pcm = null;
        int rate = 24000;
        for (int attempt = 0; attempt < 2; attempt++) {
            Pair<byte[], Integer> pairFetch = fetch(key, TTS_MODEL, text, TTS_STYLE, 0);
            if (pairFetch == null) {
                pairFetch = fetch(key, TTS_MODEL, text, TTS_STYLE, 1);
            }
            if (pairFetch == null) {
                pairFetch = fetch(key, TTS_MODEL_OLD, "Say in a friendly, lively young Indian woman's voice, naturally (Hinglish): " + text, null, 0);
            }
            if (pairFetch != null) {
                byte[] pcm2 = pairFetch.getFirst();
                pcm = pcm2;
                rate = pairFetch.getSecond().intValue();
                break;
            }
            try {
                Thread.sleep(600L);
            } catch (InterruptedException e) {
                return;
            }
        }
        if (pcm == null) {
            return;
        }
        byte[] data = pcm;
        play(data, rate);
    }

    /* JADX WARN: Code duplicated, block: B:132:0x0245 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x0233 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x0247 A[EDGE_INSN: B:134:0x0247->B:75:0x0247 BREAK  A[LOOP:0: B:67:0x01f7->B:73:0x0238], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:69:0x01fc A[Catch: all -> 0x019e, TryCatch #9 {all -> 0x019e, blocks: (B:35:0x0185, B:37:0x018b, B:39:0x0193, B:41:0x0199, B:50:0x01ab, B:52:0x01b1, B:54:0x01b7, B:56:0x01bd, B:58:0x01c2, B:67:0x01f7, B:69:0x01fc, B:71:0x0233, B:75:0x0247, B:73:0x0238), top: B:129:0x0185 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0236 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x0238 A[Catch: all -> 0x019e, LOOP:0: B:67:0x01f7->B:73:0x0238, LOOP_END, TryCatch #9 {all -> 0x019e, blocks: (B:35:0x0185, B:37:0x018b, B:39:0x0193, B:41:0x0199, B:50:0x01ab, B:52:0x01b1, B:54:0x01b7, B:56:0x01bd, B:58:0x01c2, B:67:0x01f7, B:69:0x01fc, B:71:0x0233, B:75:0x0247, B:73:0x0238), top: B:129:0x0185 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x025d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0260  */
    /* JADX WARN: Code duplicated, block: B:82:0x0264  */
    /* JADX WARN: Code duplicated, block: B:83:0x0266 A[Catch: all -> 0x0275, TRY_LEAVE, TryCatch #3 {all -> 0x0275, blocks: (B:46:0x01a5, B:77:0x0257, B:83:0x0266), top: B:118:0x01a5 }] */
    /* JADX WARN: Multi-variable type inference failed */
    private final Pair<byte[], Integer> fetch(String key, String model, String text, String style, int voiceShape) {
        Throwable th;
        String strString;
        String str;
        Integer intOrNull;
        int rate;
        boolean z;
        Pair<byte[], Integer> pair;
        int rate2;
        boolean z2;
        int off;
        int start;
        int rate3;
        String id;
        int len;
        String str2 = style;
        try {
            try {
                JSONObject part = new JSONObject().put("text", text);
                if (str2 != null) {
                    part.put("speechMetadata", new JSONObject().put("style", str2));
                }
                JSONObject voiceCfg = voiceShape == 0 ? new JSONObject().put("prebuiltVoiceConfig", new JSONObject().put("voiceName", "Zephyr")) : new JSONObject().put("voice", "Zephyr");
                JSONObject $this$fetch_u24lambda_u244 = new JSONObject();
                $this$fetch_u24lambda_u244.put("contents", new JSONArray().put(new JSONObject().put("role", "user").put("parts", new JSONArray().put(part))));
                JSONObject $this$fetch_u24lambda_u244_u24lambda_u243 = new JSONObject();
                $this$fetch_u24lambda_u244_u24lambda_u243.put("responseModalities", new JSONArray().put("AUDIO"));
                $this$fetch_u24lambda_u244_u24lambda_u243.put("speechConfig", new JSONObject().put("voiceConfig", voiceCfg));
                Unit unit = Unit.INSTANCE;
                $this$fetch_u24lambda_u244.put("generationConfig", $this$fetch_u24lambda_u244_u24lambda_u243);
                String body = $this$fetch_u24lambda_u244.toString();
                Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
                try {
                    try {
                        try {
                            Request req = new Request.Builder().url("https://generativelanguage.googleapis.com/v1beta/models/" + model + ":generateContent").header("x-goog-api-key", key).post(RequestBody.Companion.create(body, MediaType.Companion.get("application/json"))).build();
                            Response responseExecute = getHttp().newCall(req).execute();
                            try {
                                Response resp = responseExecute;
                                if (!resp.isSuccessful()) {
                                    CloseableKt.closeFinally(responseExecute, null);
                                    return null;
                                }
                                ResponseBody responseBodyBody = resp.body();
                                if (responseBodyBody != null) {
                                    try {
                                        strString = responseBodyBody.string();
                                    } catch (Throwable th2) {
                                        th = th2;
                                        str2 = null;
                                    }
                                } else {
                                    strString = null;
                                }
                                if (strString == null) {
                                    strString = "";
                                }
                                JSONObject j = new JSONObject(strString);
                                JSONObject inline = j.getJSONArray("candidates").getJSONObject(0).getJSONObject("content").getJSONArray("parts").getJSONObject(0).getJSONObject("inlineData");
                                byte[] bytes = Base64.decode(inline.getString("data"), 0);
                                String mime = inline.optString("mimeType");
                                Regex regex = new Regex("rate=(\\d+)");
                                Intrinsics.checkNotNull(mime);
                                try {
                                    MatchResult matchResultFind$default = KtCompat.find$default(regex, mime, 0, 2, null);
                                    if (matchResultFind$default == null) {
                                        rate = 24000;
                                        if (bytes.length > 44) {
                                            rate2 = (bytes[24] & UByte.MAX_VALUE) | ((bytes[25] & UByte.MAX_VALUE) << 8) | ((bytes[26] & UByte.MAX_VALUE) << 16) | ((bytes[27] & UByte.MAX_VALUE) << 24);
                                            if (8000 <= rate2) {
                                                z2 = false;
                                            } else {
                                                z2 = false;
                                            }
                                            if (!z2) {
                                                rate2 = 24000;
                                            }
                                            off = 12;
                                            start = 44;
                                            while (true) {
                                                if (off + 8 <= bytes.length) {
                                                    rate3 = rate2;
                                                    break;
                                                }
                                                Intrinsics.checkNotNull(bytes);
                                                rate3 = rate2;
                                                id = new String(bytes, off, 4, Charsets.US_ASCII);
                                                len = (bytes[off + 4] & UByte.MAX_VALUE) | ((bytes[off + 5] & UByte.MAX_VALUE) << 8) | ((bytes[off + 6] & UByte.MAX_VALUE) << 16) | ((bytes[off + 7] & UByte.MAX_VALUE) << 24);
                                                if (Intrinsics.areEqual(id, "data")) {
                                                    if (len >= 0) {
                                                        break;
                                                        break;
                                                    }
                                                    off += len + 8 + (len & 1);
                                                    rate2 = rate3;
                                                } else {
                                                    start = off + 8;
                                                    break;
                                                }
                                            }
                                            Intrinsics.checkNotNull(bytes);
                                            bytes = ArraysKt.copyOfRange(bytes, RangesKt.coerceAtMost(start, bytes.length), bytes.length);
                                            rate = rate3;
                                        }
                                        Intrinsics.checkNotNull(bytes);
                                        if (bytes.length == 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z) {
                                            pair = null;
                                        } else {
                                            pair = new Pair<>(bytes, Integer.valueOf(rate));
                                        }
                                        CloseableKt.closeFinally(responseExecute, null);
                                        return pair;
                                    }
                                    try {
                                        List<String> groupValues = matchResultFind$default.getGroupValues();
                                        if (groupValues == null || (str = groupValues.get(1)) == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
                                            rate = 24000;
                                        } else {
                                            rate = intOrNull.intValue();
                                        }
                                        try {
                                            if (bytes.length > 44 && bytes[0] == 82 && bytes[1] == 73 && bytes[2] == 70 && bytes[3] == 70) {
                                                rate2 = (bytes[24] & UByte.MAX_VALUE) | ((bytes[25] & UByte.MAX_VALUE) << 8) | ((bytes[26] & UByte.MAX_VALUE) << 16) | ((bytes[27] & UByte.MAX_VALUE) << 24);
                                                if (8000 <= rate2 || rate2 >= 48001) {
                                                    z2 = false;
                                                } else {
                                                    z2 = true;
                                                }
                                                if (!z2) {
                                                    rate2 = 24000;
                                                }
                                                off = 12;
                                                start = 44;
                                                while (true) {
                                                    if (off + 8 <= bytes.length) {
                                                        rate3 = rate2;
                                                        break;
                                                    }
                                                    Intrinsics.checkNotNull(bytes);
                                                    rate3 = rate2;
                                                    id = new String(bytes, off, 4, Charsets.US_ASCII);
                                                    len = (bytes[off + 4] & UByte.MAX_VALUE) | ((bytes[off + 5] & UByte.MAX_VALUE) << 8) | ((bytes[off + 6] & UByte.MAX_VALUE) << 16) | ((bytes[off + 7] & UByte.MAX_VALUE) << 24);
                                                    if (Intrinsics.areEqual(id, "data")) {
                                                        if (len >= 0) {
                                                            break;
                                                        }
                                                        off += len + 8 + (len & 1);
                                                        rate2 = rate3;
                                                    } else {
                                                        start = off + 8;
                                                        break;
                                                    }
                                                }
                                                Intrinsics.checkNotNull(bytes);
                                                bytes = ArraysKt.copyOfRange(bytes, RangesKt.coerceAtMost(start, bytes.length), bytes.length);
                                                rate = rate3;
                                            }
                                            Intrinsics.checkNotNull(bytes);
                                            if (bytes.length == 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            if (z) {
                                                pair = null;
                                            } else {
                                                pair = new Pair<>(bytes, Integer.valueOf(rate));
                                            }
                                            CloseableKt.closeFinally(responseExecute, null);
                                            return pair;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            str2 = null;
                                            th = th;
                                            throw th;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        str2 = null;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    str2 = null;
                                }
                            } catch (Throwable th6) {
                                str2 = null;
                                th = th6;
                            }
                            try {
                                throw th;
                            } catch (Throwable th7) {
                                CloseableKt.closeFinally(responseExecute, th);
                                throw th7;
                            }
                        } catch (Throwable th8) {
                            return str2;
                        }
                    } catch (Throwable th9) {
                        str2 = null;
                        return str2;
                    }
                } catch (Throwable th10) {
                }
            } catch (Throwable th11) {
            }
        } catch (Throwable th12) {
        }
    }

    private final void play(byte[] pcm, int rate) throws InterruptedException {
        AudioTrack t = null;
        LoudnessEnhancer boost = null;
        try {
            ZephyrTune.HighPass.process$default(new ZephyrTune.HighPass(rate, 0.0f, 2, null), pcm, 0, 0, 6, null);
        } catch (Throwable th) {
        }
        try {
            t = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(11).setContentType(1).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(rate).setChannelMask(4).build()).setBufferSizeInBytes(pcm.length).setTransferMode(0).build();
            track = t;
            try {
                LoudnessEnhancer it = new LoudnessEnhancer(t.getAudioSessionId());
                it.setTargetGain(ZephyrTune.GAIN_MB);
                it.setEnabled(true);
                boost = it;
            } catch (Throwable th2) {
            }
            try {
                t.setPlaybackParams(new PlaybackParams().setPitch(1.04f).setSpeed(1.0f));
            } catch (Throwable th3) {
            }
            t.write(pcm, 0, pcm.length);
            t.play();
            int frames = pcm.length / 2;
            long deadline = System.currentTimeMillis() + ((long) (((((long) frames) * 1000) / ((long) rate)) / 1.0f)) + AssistantStateMachine.QUIET_SLEEP_MS;
            while (System.currentTimeMillis() < deadline && t.getPlaybackHeadPosition() < frames) {
                Thread.sleep(80L);
            }
            if (t != null) {
                try {
                    t.stop();
                } catch (Throwable th4) {
                }
            }
            if (boost != null) {
                try {
                    boost.release();
                } catch (Throwable th5) {
                }
            }
            if (t != null) {
                try {
                    t.release();
                } catch (Throwable th6) {
                }
            }
        } catch (InterruptedException e) {
            try {
                throw new InterruptedException();
            } catch (Throwable th7) {
                if (t != null) {
                    try {
                        t.stop();
                    } catch (Throwable th8) {
                    }
                }
                if (boost != null) {
                    try {
                        boost.release();
                    } catch (Throwable th9) {
                    }
                }
                if (t != null) {
                    try {
                        t.release();
                    } catch (Throwable th10) {
                    }
                }
                track = null;
                throw th7;
            }
        } catch (Throwable th11) {
            if (t != null) {
                try {
                    t.stop();
                } catch (Throwable th12) {
                }
            }
            if (boost != null) {
                try {
                    boost.release();
                } catch (Throwable th13) {
                }
            }
            if (t != null) {
                try {
                    t.release();
                } catch (Throwable th14) {
                }
            }
        }
        track = null;
    }

    public final void shutdown() {
        queue.clear();
        try {
            AudioTrack audioTrack = track;
            if (audioTrack != null) {
                audioTrack.stop();
            }
        } catch (Throwable th) {
        }
        Thread thread = worker;
        if (thread != null) {
            thread.interrupt();
        }
        worker = null;
    }
}

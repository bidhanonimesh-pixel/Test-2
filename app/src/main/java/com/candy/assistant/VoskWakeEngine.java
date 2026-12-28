package com.candy.assistant;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;
import org.vosk.Recognizer;

/* JADX INFO: compiled from: CandyVoskWake.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 !2\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\rH\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u001fH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0016X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0014¨\u0006\""}, d2 = {"Lcom/candy/assistant/VoskWakeEngine;", "Lcom/candy/assistant/WakeEngine;", "ctx", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "rec", "Lorg/vosk/Recognizer;", "agc", "Lcom/candy/assistant/AudioAgc;", "bytes", "", "boosted", "", "hold", "", "heard", "", "engineName", "getEngineName", "()Ljava/lang/String;", "lexical", "", "getLexical", "()Z", "note", "getNote", "feed", "", "chunk", "reset", "", "close", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class VoskWakeEngine implements WakeEngine {
    public static final int CHUNK = 1280;
    private static final String GRAMMAR;
    private final AudioAgc agc;
    private final short[] boosted;
    private final byte[] bytes;
    private final String engineName;
    private volatile String heard;
    private int hold;
    private final boolean lexical;
    private final Recognizer rec;

    public VoskWakeEngine(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Recognizer it = new Recognizer(VoskShared.INSTANCE.model(ctx), 16000.0f, GRAMMAR);
        it.setWords(true);
        this.rec = it;
        this.agc = new AudioAgc();
        this.bytes = new byte[2560];
        this.boosted = new short[CHUNK];
        this.heard = "";
        this.engineName = "Vosk offline";
        this.lexical = true;
    }

    @Override // com.candy.assistant.WakeEngine
    public String getEngineName() {
        return this.engineName;
    }

    @Override // com.candy.assistant.WakeEngine
    public boolean getLexical() {
        return this.lexical;
    }

    @Override // com.candy.assistant.WakeEngine
    /* JADX INFO: renamed from: getNote, reason: from getter */
    public String getHeard() {
        return this.heard;
    }

    @Override // com.candy.assistant.WakeEngine
    public float feed(short[] chunk) {
        Intrinsics.checkNotNullParameter(chunk, "chunk");
        int n = Math.min(chunk.length, this.boosted.length);
        for (int i = 0; i < n; i++) {
            short s = chunk[i];
            this.bytes[i * 2] = (byte) (s & 255);
            this.bytes[(i * 2) + 1] = (byte) ((s >> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
        }
        this.agc.process(this.bytes, n * 2);
        for (int i2 = 0; i2 < n; i2++) {
            this.boosted[i2] = (short) ((this.bytes[(i2 * 2) + 1] << 8) | (this.bytes[i2 * 2] & UByte.MAX_VALUE));
        }
        if (this.rec.acceptWaveForm(this.boosted, n)) {
            JSONObject j = new JSONObject(this.rec.getResult());
            String text = j.optString("text", "");
            CandyWakeMatcher candyWakeMatcher = CandyWakeMatcher.INSTANCE;
            Intrinsics.checkNotNull(text);
            String why = candyWakeMatcher.explain(text, j.optJSONArray("result"));
            if (!StringsKt.isBlank(text)) {
                this.heard = StringsKt.take(text, 30) + " [" + why + "]";
            }
            if (Intrinsics.areEqual(why, "ok")) {
                this.hold = 4;
            }
        }
        if (this.hold <= 0) {
            return 0.0f;
        }
        this.hold--;
        return 1.0f;
    }

    @Override // com.candy.assistant.WakeEngine
    public void reset() {
        this.hold = 0;
        this.agc.reset();
        try {
            this.rec.reset();
        } catch (Throwable th) {
        }
    }

    static {
        Iterable $this$map$iv = CollectionsKt.listOf((Object[]) new String[]{"hey", "hello", "hi", "ok", "okay", "sun", "suno", "hlo", "helo"});
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(it + " candy");
        }
        String string = new JSONArray((Collection) CollectionsKt.plus((Collection<? extends String>) destination$iv$iv, "[unk]")).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        GRAMMAR = string;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        try {
            this.rec.close();
        } catch (Throwable th) {
        }
    }
}

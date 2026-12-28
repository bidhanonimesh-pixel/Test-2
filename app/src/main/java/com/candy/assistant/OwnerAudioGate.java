package com.candy.assistant;

import android.content.Context;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import org.json.JSONObject;
import org.vosk.Recognizer;

/* JADX INFO: compiled from: OwnerAudioGate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0005\u0018\u0000 I2\u00020\u0001:\u0002HIB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ.\u0010/\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u001a2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u00182\u0006\u00105\u001a\u00020\u0018J\u0006\u00106\u001a\u00020\u0007J\u000e\u00107\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010#J\u0006\u00108\u001a\u00020\u0007J\u0018\u00109\u001a\u00020\u00072\u0006\u00105\u001a\u00020\u00182\u0006\u0010:\u001a\u00020\u001aH\u0002J\u0012\u0010;\u001a\u00020\u00072\b\b\u0002\u0010<\u001a\u00020\u0018H\u0002J\u0010\u0010=\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u0006H\u0002J\b\u0010?\u001a\u00020\u0007H\u0002J\b\u0010@\u001a\u00020\u0007H\u0002J*\u0010A\u001a\u00020\u00072\u0006\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010E2\u0006\u0010F\u001a\u00020\u001a2\u0006\u0010G\u001a\u00020\u0018H\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\n\u001a\n \u000b*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0015j\n\u0012\u0004\u0012\u00020\u0013\u0018\u0001`\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130#0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020&@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/candy/assistant/OwnerAudioGate;", "", "context", "Landroid/content/Context;", "notify", "Lkotlin/Function1;", "", "", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", AssistantState.OWNER_APP, "kotlin.jvm.PlatformType", "Landroid/content/Context;", "prof", "Lcom/candy/assistant/AudioCaps$Profile;", "vad", "Lcom/candy/assistant/SpeechVad;", "preRoll", "Ljava/util/ArrayDeque;", "", "seg", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "segHold", "", "segMs", "", "segSpeechMs", "streaming", "segId", "", "pending", "Ljava/util/concurrent/atomic/AtomicInteger;", "released", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "", "lastNotifyAt", "value", "Lcom/candy/assistant/SpeakerState;", "lastState", "getLastState", "()Lcom/candy/assistant/SpeakerState;", "msgs", "Ljava/util/concurrent/LinkedBlockingQueue;", "Lcom/candy/assistant/OwnerAudioGate$Msg;", "workerOn", "closed", "push", "raw", "count", "rms", "", "focusPass", "hold", "bypass", "poll", "close", "begin", "ms", "end", "discard", "tell", "msg", "ensureWorker", "work", "verdict", "m", "Lcom/candy/assistant/OwnerAudioGate$Msg$End;", "spk", "", "frames", "engineOk", "Msg", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class OwnerAudioGate {
    private static final int MAX_BACKLOG = 600;
    private static final long NOTIFY_GAP_MS = 10000;
    private static final int PRE_ROLL = 6;
    private final Context app;
    private volatile boolean closed;
    private long lastNotifyAt;
    private volatile SpeakerState lastState;
    private final LinkedBlockingQueue<Msg> msgs;
    private final Function1<String, Unit> notify;
    private final AtomicInteger pending;
    private final ArrayDeque<byte[]> preRoll;
    private final AudioCaps.Profile prof;
    private final ConcurrentLinkedQueue<List<byte[]>> released;
    private ArrayList<byte[]> seg;
    private boolean segHold;
    private long segId;
    private int segMs;
    private int segSpeechMs;
    private boolean streaming;
    private final SpeechVad vad;
    private boolean workerOn;

    /* JADX INFO: compiled from: OwnerAudioGate.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SpeakerState.values().length];
            try {
                iArr[SpeakerState.OWNER_CONFIRMED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[SpeakerState.UNKNOWN_SPEAKER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[SpeakerState.UNCERTAIN_SPEAKER.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OwnerAudioGate(Context context, Function1<? super String, Unit> notify) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notify, "notify");
        this.notify = notify;
        this.app = context.getApplicationContext();
        AudioCaps audioCaps = AudioCaps.INSTANCE;
        Context app = this.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        this.prof = audioCaps.profile(app);
        this.vad = new SpeechVad(2, this.prof.getHangoverMs());
        this.preRoll = new ArrayDeque<>();
        this.segHold = true;
        this.pending = new AtomicInteger(0);
        this.released = new ConcurrentLinkedQueue<>();
        this.lastState = SpeakerState.NO_SPEECH;
        this.msgs = new LinkedBlockingQueue<>();
        ensureWorker();
        this.msgs.offer(Msg.Warm.INSTANCE);
    }

    public final SpeakerState getLastState() {
        return this.lastState;
    }

    /* JADX INFO: compiled from: OwnerAudioGate.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/candy/assistant/OwnerAudioGate$Msg;", "", "<init>", "()V", "Warm", "Stop", "Begin", "Chunk", "End", "Lcom/candy/assistant/OwnerAudioGate$Msg$Begin;", "Lcom/candy/assistant/OwnerAudioGate$Msg$Chunk;", "Lcom/candy/assistant/OwnerAudioGate$Msg$End;", "Lcom/candy/assistant/OwnerAudioGate$Msg$Stop;", "Lcom/candy/assistant/OwnerAudioGate$Msg$Warm;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    private static abstract class Msg {
        public /* synthetic */ Msg(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: OwnerAudioGate.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/candy/assistant/OwnerAudioGate$Msg$Warm;", "Lcom/candy/assistant/OwnerAudioGate$Msg;", "<init>", "()V", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
        public static final class Warm extends Msg {
            public static final Warm INSTANCE = new Warm();

            private Warm() {
                super(null);
            }
        }

        private Msg() {
        }

        /* JADX INFO: compiled from: OwnerAudioGate.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/candy/assistant/OwnerAudioGate$Msg$Stop;", "Lcom/candy/assistant/OwnerAudioGate$Msg;", "<init>", "()V", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
        public static final class Stop extends Msg {
            public static final Stop INSTANCE = new Stop();

            private Stop() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: OwnerAudioGate.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/candy/assistant/OwnerAudioGate$Msg$Begin;", "Lcom/candy/assistant/OwnerAudioGate$Msg;", "id", "", "<init>", "(J)V", "getId", "()J", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
        public static final class Begin extends Msg {
            private final long id;

            public Begin(long id) {
                super(null);
                this.id = id;
            }

            public final long getId() {
                return this.id;
            }
        }

        /* JADX INFO: compiled from: OwnerAudioGate.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/candy/assistant/OwnerAudioGate$Msg$Chunk;", "Lcom/candy/assistant/OwnerAudioGate$Msg;", "id", "", "b", "", "<init>", "(J[B)V", "getId", "()J", "getB", "()[B", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
        public static final class Chunk extends Msg {
            private final byte[] b;
            private final long id;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Chunk(long id, byte[] b) {
                super(null);
                Intrinsics.checkNotNullParameter(b, "b");
                this.id = id;
                this.b = b;
            }

            public final byte[] getB() {
                return this.b;
            }

            public final long getId() {
                return this.id;
            }
        }

        /* JADX INFO: compiled from: OwnerAudioGate.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/candy/assistant/OwnerAudioGate$Msg$End;", "Lcom/candy/assistant/OwnerAudioGate$Msg;", "id", "", "chunks", "", "", "speechMs", "", "hold", "", "discard", "<init>", "(JLjava/util/List;IZZ)V", "getId", "()J", "getChunks", "()Ljava/util/List;", "getSpeechMs", "()I", "getHold", "()Z", "getDiscard", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
        public static final class End extends Msg {
            private final List<byte[]> chunks;
            private final boolean discard;
            private final boolean hold;
            private final long id;
            private final int speechMs;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public End(long id, List<byte[]> chunks, int speechMs, boolean hold, boolean discard) {
                super(null);
                Intrinsics.checkNotNullParameter(chunks, "chunks");
                this.id = id;
                this.chunks = chunks;
                this.speechMs = speechMs;
                this.hold = hold;
                this.discard = discard;
            }

            public final List<byte[]> getChunks() {
                return this.chunks;
            }

            public final boolean getDiscard() {
                return this.discard;
            }

            public final boolean getHold() {
                return this.hold;
            }

            public final long getId() {
                return this.id;
            }

            public final int getSpeechMs() {
                return this.speechMs;
            }
        }
    }

    public final void push(byte[] raw, int count, float rms, boolean focusPass, boolean hold) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        if (this.closed) {
            return;
        }
        boolean z = true;
        int ms = RangesKt.coerceAtLeast(count / 32, 1);
        boolean act = this.vad.update(rms, SpeechVad.INSTANCE.zcr(raw, count), ms, focusPass);
        ArrayList<byte[]> arrayList = this.seg;
        if (arrayList == null) {
            this.preRoll.addLast(raw);
            while (this.preRoll.size() > 6) {
                this.preRoll.removeFirst();
            }
            if (act) {
                begin(hold, ms);
            }
        } else {
            arrayList.add(raw);
            this.segMs += ms;
            if (act) {
                this.segSpeechMs += ms;
            }
            if (this.streaming) {
                if (this.msgs.size() > MAX_BACKLOG) {
                    this.streaming = false;
                    this.msgs.offer(new Msg.End(this.segId, CollectionsKt.emptyList(), 0, this.segHold, true));
                } else {
                    this.msgs.offer(new Msg.Chunk(this.segId, raw));
                }
            }
            if (!act || this.segMs >= this.prof.getMaxSegmentMs()) {
                end$default(this, false, 1, null);
            }
        }
        VoiceLock voiceLock = VoiceLock.INSTANCE;
        if (this.seg == null && this.pending.get() <= 0) {
            z = false;
        }
        voiceLock.setGateBusy(z);
    }

    public final void bypass() {
        if (this.seg != null) {
            end(true);
        }
        this.preRoll.clear();
        this.vad.reset();
    }

    public final List<byte[]> poll() {
        return this.released.poll();
    }

    public final void close() {
        this.closed = true;
        VoiceLock.INSTANCE.setGateBusy(false);
        this.seg = null;
        this.preRoll.clear();
        this.released.clear();
        this.msgs.offer(Msg.Stop.INSTANCE);
    }

    private final void begin(boolean hold, int ms) {
        this.segId++;
        this.segHold = hold;
        this.seg = new ArrayList<>(this.preRoll);
        this.preRoll.clear();
        ArrayList<byte[]> arrayList = this.seg;
        Intrinsics.checkNotNull(arrayList);
        this.segMs = arrayList.size() * ms;
        this.segSpeechMs = ms * 2;
        this.streaming = this.pending.get() < this.prof.getMaxPending();
        if (this.streaming) {
            this.pending.incrementAndGet();
            this.msgs.offer(new Msg.Begin(this.segId));
            ArrayList<byte[]> arrayList2 = this.seg;
            Intrinsics.checkNotNull(arrayList2);
            Iterator<byte[]> it = arrayList2.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                byte[] next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                byte[] b = next;
                this.msgs.offer(new Msg.Chunk(this.segId, b));
            }
            ensureWorker();
        }
    }

    static /* synthetic */ void end$default(OwnerAudioGate ownerAudioGate, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        ownerAudioGate.end(z);
    }

    private final void end(boolean discard) {
        ArrayList<byte[]> arrayList = this.seg;
        if (arrayList == null) {
            return;
        }
        this.seg = null;
        int speech = this.segSpeechMs;
        boolean wasStreaming = this.streaming;
        this.streaming = false;
        boolean noise = speech < this.prof.getMinSpeechMs();
        if (wasStreaming) {
            this.msgs.offer(new Msg.End(this.segId, arrayList, speech, this.segHold, discard || noise));
        } else if (!discard && !noise) {
            this.lastState = SpeakerState.UNCERTAIN_SPEAKER;
            VoiceDiag.INSTANCE.log(VoiceDiag.Ev.UNCERTAIN, "speaker check busy - sentence dropped");
            tell("Awaaz check abhi busy hai - dobara bolo");
        }
        if (!noise || discard) {
            return;
        }
        this.lastState = SpeakerState.BACKGROUND_NOISE;
        VoiceDiag.INSTANCE.log(VoiceDiag.Ev.NOISE, "short sound " + speech + "ms");
    }

    private final void tell(String msg) {
        long now = System.currentTimeMillis();
        if (now - this.lastNotifyAt < NOTIFY_GAP_MS) {
            return;
        }
        this.lastNotifyAt = now;
        try {
            this.notify.invoke(msg);
        } catch (Throwable th) {
        }
    }

    private final synchronized void ensureWorker() {
        if (!this.workerOn && !this.closed) {
            this.workerOn = true;
            try {
                Thread it = new Thread(new Runnable() { // from class: com.candy.assistant.OwnerAudioGate$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        OwnerAudioGate.this.work();
                    }
                }, "owner-gate");
                it.setDaemon(true);
                it.start();
            } catch (Throwable th) {
                this.workerOn = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:87:0x0133  */
    /* JADX WARN: Code duplicated, block: B:92:0x013f A[Catch: all -> 0x0143, TRY_LEAVE, TryCatch #4 {all -> 0x0143, blocks: (B:90:0x0139, B:92:0x013f), top: B:124:0x0139 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v15, types: [kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r8v22, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r8v31, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void work() {
        Recognizer recognizer;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        long id = -1;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        try {
            while (true) {
                int r6 = 0;
                r6 = 0;
                r6 = 0;
                r6 = 0;
                r6 = 0;
                r6 = 0;
                try {
                    Msg msgPoll = this.msgs.poll(1000L, TimeUnit.MILLISECONDS);
                    if (msgPoll == null) {
                        boolean z = false;
                        synchronized (this) {
                            if (this.msgs.isEmpty() && (this.closed || this.pending.get() == 0)) {
                                this.workerOn = false;
                                z = true;
                            }
                            Unit unit = Unit.INSTANCE;
                        }
                        if (z) {
                            break;
                        }
                    } else {
                        if (msgPoll instanceof Msg.Stop) {
                            synchronized (this) {
                                this.workerOn = false;
                                Unit unit2 = Unit.INSTANCE;
                                break;
                            }
                        }
                        if (msgPoll instanceof Msg.Warm) {
                            work$ensureRec(objectRef, booleanRef, this);
                        } else if (msgPoll instanceof Msg.Begin) {
                            id = ((Msg.Begin) msgPoll).getId();
                            objectRef2.element = null;
                            intRef.element = 0;
                            try {
                                Recognizer recognizerWork$ensureRec = work$ensureRec(objectRef, booleanRef, this);
                                if (recognizerWork$ensureRec != null) {
                                    recognizerWork$ensureRec.reset();
                                    r6 = Unit.INSTANCE;
                                }
                            } catch (Throwable th) {
                                Unit unit3 = Unit.INSTANCE;
                            }
                        } else if (msgPoll instanceof Msg.Chunk) {
                            if (((Msg.Chunk) msgPoll).getId() == id) {
                                Recognizer recognizer2 = (Recognizer) objectRef.element;
                                if (recognizer2 != null) {
                                    try {
                                        if (recognizer2.acceptWaveForm(((Msg.Chunk) msgPoll).getB(), ((Msg.Chunk) msgPoll).getB().length)) {
                                            String result = recognizer2.getResult();
                                            Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                                            work$take(intRef, objectRef2, result);
                                        }
                                    } catch (Throwable th2) {
                                    }
                                }
                            }
                        } else {
                            if (!(msgPoll instanceof Msg.End)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (((Msg.End) msgPoll).getId() == id) {
                                id = -1;
                                this.pending.decrementAndGet();
                                if (!((Msg.End) msgPoll).getDiscard()) {
                                    Recognizer recognizer3 = (Recognizer) objectRef.element;
                                    if (recognizer3 != null) {
                                        try {
                                            String finalResult = recognizer3.getFinalResult();
                                            Intrinsics.checkNotNullExpressionValue(finalResult, "getFinalResult(...)");
                                            work$take(intRef, objectRef2, finalResult);
                                        } catch (Throwable th3) {
                                        }
                                    }
                                    verdict((Msg.End) msgPoll, (float[]) objectRef2.element, intRef.element, recognizer3 != null);
                                }
                            }
                        }
                        try {
                            synchronized (this) {
                                this.workerOn = r6;
                                Unit unit4 = Unit.INSTANCE;
                                try {
                                    recognizer = (Recognizer) objectRef.element;
                                    if (recognizer != null) {
                                        recognizer.close();
                                    }
                                } catch (Throwable th4) {
                                }
                                this.pending.set(r6);
                                VoiceLock.INSTANCE.setGateBusy(r6);
                                if (!this.closed || this.msgs.isEmpty()) {
                                    return;
                                }
                            }
                        } catch (Throwable th5) {
                            try {
                                Recognizer recognizer4 = (Recognizer) objectRef.element;
                                if (recognizer4 != null) {
                                    recognizer4.close();
                                }
                            } catch (Throwable th6) {
                            }
                            this.pending.set(r6);
                            VoiceLock.INSTANCE.setGateBusy(r6);
                            if (this.closed || this.msgs.isEmpty()) {
                                throw th5;
                            }
                            ensureWorker();
                            throw th5;
                        }
                    }
                } catch (Throwable th7) {
                    synchronized (this) {
                        this.workerOn = r6;
                        Unit unit5 = Unit.INSTANCE;
                        recognizer = (Recognizer) objectRef.element;
                        if (recognizer != null) {
                            recognizer.close();
                        }
                        this.pending.set(r6);
                        VoiceLock.INSTANCE.setGateBusy(r6);
                        if (!this.closed) {
                            return;
                        } else {
                            return;
                        }
                    }
                }
                ensureWorker();
            }
            Recognizer recognizer5 = (Recognizer) objectRef.element;
            if (recognizer5 != null) {
                recognizer5.close();
            }
        } catch (Throwable th8) {
        }
        this.pending.set(0);
        VoiceLock.INSTANCE.setGateBusy(false);
        if (this.closed || this.msgs.isEmpty()) {
            return;
        }
        ensureWorker();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, float[]] */
    private static final void work$take(Ref.IntRef bestFrames, Ref.ObjectRef<float[]> objectRef, String json) {
        int f;
        try {
            JSONObject j = new JSONObject(json);
            var spk = VoiceLock.INSTANCE.parseSpk(j);
            if (spk != 0 && (f = j.optInt("spk_frames", 0)) > bestFrames.element) {
                objectRef.element = spk;
                bestFrames.element = f;
            }
        } catch (Throwable th) {
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [T, org.vosk.Recognizer] */
    private static final Recognizer work$ensureRec(Ref.ObjectRef<Recognizer> objectRef, Ref.BooleanRef failed, OwnerAudioGate this$0) {
        Recognizer it = objectRef.element;
        if (it != null) {
            return it;
        }
        if (failed.element) {
            return null;
        }
        try {
            VoskShared voskShared = VoskShared.INSTANCE;
            Context app = this$0.app;
            Intrinsics.checkNotNullExpressionValue(app, "app");
            var recognizer = new Recognizer(voskShared.model(app), 16000.0f);
            VoskShared voskShared2 = VoskShared.INSTANCE;
            Context app2 = this$0.app;
            Intrinsics.checkNotNullExpressionValue(app2, "app");
            recognizer.setSpeakerModel(voskShared2.speaker(app2));
            objectRef.element = recognizer;
            return recognizer;
        } catch (Throwable th) {
            failed.element = true;
            VoiceDiag.INSTANCE.log(VoiceDiag.Ev.SERVICE, "speaker engine failed to start");
            return null;
        }
    }

    private final void verdict(Msg.End m, float[] spk, int frames, boolean engineOk) {
        SegResult segResultClassifySegment;
        if (engineOk) {
            VoiceLock voiceLock = VoiceLock.INSTANCE;
            Context app = this.app;
            Intrinsics.checkNotNullExpressionValue(app, "app");
            segResultClassifySegment = voiceLock.classifySegment(app, spk, frames, m.getSpeechMs());
        } else {
            segResultClassifySegment = new SegResult(SpeakerState.UNCERTAIN_SPEAKER, false, false, 6, null);
        }
        SegResult res = segResultClassifySegment;
        this.lastState = res.getState();
        switch (WhenMappings.$EnumSwitchMapping$0[res.getState().ordinal()]) {
            case 1:
                VoiceDiag.INSTANCE.log(VoiceDiag.Ev.OWNER_OK, res.getContinuation() ? "short continuation" : "");
                if (m.getHold() && !this.closed) {
                    this.released.add(m.getChunks());
                    break;
                }
                break;
            case 2:
                VoiceDiag.INSTANCE.log(VoiceDiag.Ev.UNKNOWN, "sentence not sent");
                break;
            case 3:
                if (res.getSoft() && m.getHold() && !this.closed) {
                    VoiceDiag.INSTANCE.log(VoiceDiag.Ev.UNCERTAIN, "soft match - sentence sent to Candy, tools stay locked");
                    this.released.add(m.getChunks());
                } else {
                    VoiceDiag.INSTANCE.log(VoiceDiag.Ev.UNCERTAIN, "sentence not sent");
                    tell("Awaaz pakki nahi hui - dobara bolo");
                }
                break;
        }
    }
}

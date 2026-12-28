package com.candy.assistant;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: AssistantStateMachine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 E2\u00020\u0001:\u0002DEB1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0006\u0010\u0019\u001a\u00020\u0006J\u0006\u0010%\u001a\u00020\tJ\u0006\u0010&\u001a\u00020\tJ\u0006\u0010'\u001a\u00020\tJ\u0006\u0010(\u001a\u00020\u0006J\u0006\u0010)\u001a\u00020\nJ\u000e\u0010*\u001a\u00020\n2\u0006\u0010+\u001a\u00020\tJ\u001a\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00122\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0016\u0010/\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010J\"\u00100\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00122\b\u00101\u001a\u0004\u0018\u00010\u00102\u0006\u00102\u001a\u00020\u0006H\u0002J\u000e\u00103\u001a\u00020\t2\u0006\u00104\u001a\u00020\u001bJ,\u00105\u001a\u00020\t2\b\u00101\u001a\u0004\u0018\u00010\u00102\u0006\u00104\u001a\u00020\u001b2\b\b\u0002\u00106\u001a\u00020\t2\b\b\u0002\u00107\u001a\u00020\tJ\u000e\u00108\u001a\u00020\t2\u0006\u00104\u001a\u00020\u001bJ\b\u00109\u001a\u00020\nH\u0002J\u0018\u0010:\u001a\u00020\n2\u0006\u00104\u001a\u00020\u001b2\u0006\u00106\u001a\u00020\tH\u0002J\u000e\u0010?\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u0012J\u0010\u0010@\u001a\u0004\u0018\u00010\u00122\u0006\u0010A\u001a\u00020\u0006J\b\u0010B\u001a\u00020\nH\u0002J\b\u0010C\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000RB\u0010\u001c\u001a6\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00100\u001e0\u001dj\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00100\u001e`\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010 \u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n0\"0!¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R*\u0010;\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120<j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0012`=X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006F"}, d2 = {"Lcom/candy/assistant/AssistantStateMachine;", "", "store", "Lcom/candy/assistant/AssistantStateMachine$Store;", "clock", "Lkotlin/Function0;", "", "mirrorActive", "Lkotlin/Function1;", "", "", "<init>", "(Lcom/candy/assistant/AssistantStateMachine$Store;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "mode", "Lcom/candy/assistant/AssistantMode;", "owner", "", "startedBy", "Lcom/candy/assistant/StartSource;", "stoppingSince", "quietUntil", "lastUserStopAt", "strikes", "", "backoffUntil", "epoch", "stopReason", "Lcom/candy/assistant/StopReason;", "events", "Ljava/util/ArrayList;", "Lkotlin/Triple;", "Lkotlin/collections/ArrayList;", "listeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lkotlin/Function3;", "getListeners", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "wakeEnabled", "sessionActive", "shouldWakeListen", "quietRemainingMs", "normalizeAfterProcessStart", "setWakeEnabled", "on", "canBegin", "Lcom/candy/assistant/Decision;", "source", "tryBegin", "decideLocked", "who", "now", "requestStop", "reason", "endSession", "heardUser", "force", "forceReset", "tickLocked", "finishLocked", "issuedTokens", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "lastIssued", "issueWakeToken", "consumeWakeToken", "token", "persistMode", "flush", "Store", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class AssistantStateMachine {
    public static final long BACKOFF_BASE_MS = 20000;
    public static final long BACKOFF_MAX_MS = 300000;
    public static final long EVENT_AFTER_USER_OFF_MS = 60000;
    public static final String K_MODE = "assistant_mode";
    public static final String K_WAKE = "wake_word_enabled";
    public static final String K_WAKE_TOKEN = "last_wake_token";
    public static final long QUIET_MS = 3000;
    public static final long QUIET_SLEEP_MS = 1500;
    public static final long STOP_TIMEOUT_MS = 4000;
    public static final long WAKE_TOKEN_TTL_MS = 30000;
    private long backoffUntil;
    private final Function0<Long> clock;
    private long epoch;
    private final ArrayList<Triple<AssistantMode, AssistantMode, String>> events;
    private final HashMap<Long, StartSource> issuedTokens;
    private long lastIssued;
    private long lastUserStopAt;
    private final CopyOnWriteArrayList<Function3<AssistantMode, AssistantMode, String, Unit>> listeners;
    private final Function1<Boolean, Unit> mirrorActive;
    private AssistantMode mode;
    private String owner;
    private long quietUntil;
    private StartSource startedBy;
    private StopReason stopReason;
    private long stoppingSince;
    private final Store store;
    private int strikes;

    /* JADX INFO: compiled from: AssistantStateMachine.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0003H&J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000bH&J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u000bH&J\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H&¨\u0006\u000e"}, d2 = {"Lcom/candy/assistant/AssistantStateMachine$Store;", "", "getBool", "", "key", "", "def", "setBool", "", "value", "getLong", "", "setLong", "setStr", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public interface Store {
        boolean getBool(String key, boolean def);

        long getLong(String key, long def);

        void setBool(String key, boolean value);

        void setLong(String key, long value);

        void setStr(String key, String value);
    }

    /* JADX INFO: compiled from: AssistantStateMachine.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AssistantMode.values().length];
            try {
                iArr[AssistantMode.STOPPED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[AssistantMode.WAKE_LISTENING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AssistantStateMachine(Store store, Function0<Long> clock, Function1<? super Boolean, Unit> mirrorActive) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(mirrorActive, "mirrorActive");
        this.store = store;
        this.clock = clock;
        this.mirrorActive = (Function1<Boolean, Unit>) mirrorActive;
        this.mode = AssistantMode.STOPPED;
        this.lastUserStopAt = Long.MIN_VALUE;
        this.stopReason = StopReason.USER;
        this.events = new ArrayList<>();
        this.listeners = new CopyOnWriteArrayList<>();
        this.issuedTokens = new HashMap<>();
    }

    public final CopyOnWriteArrayList<Function3<AssistantMode, AssistantMode, String, Unit>> getListeners() {
        return this.listeners;
    }

    public final synchronized AssistantMode mode() {
        tickLocked();
        return this.mode;
    }

    public final synchronized String owner() {
        return this.owner;
    }

    public final synchronized long epoch() {
        return this.epoch;
    }

    public final synchronized boolean wakeEnabled() {
        return this.store.getBool("wake_word_enabled", false);
    }

    public final synchronized boolean sessionActive() {
        return this.mode == AssistantMode.ASSISTANT_ACTIVE || this.mode == AssistantMode.STOPPING;
    }

    public final synchronized boolean shouldWakeListen() {
        boolean z;
        z = false;
        if (this.mode == AssistantMode.WAKE_LISTENING && this.store.getBool("wake_word_enabled", false)) {
            z = true;
        }
        return z;
    }

    public final synchronized long quietRemainingMs() {
        return Math.max(0L, this.quietUntil - this.clock.invoke().longValue());
    }

    public final void normalizeAfterProcessStart() {
        synchronized (this) {
            AssistantMode old = this.mode;
            this.mode = this.store.getBool("wake_word_enabled", false) ? AssistantMode.WAKE_LISTENING : AssistantMode.STOPPED;
            this.owner = null;
            this.startedBy = null;
            this.stoppingSince = 0L;
            this.quietUntil = 0L;
            this.strikes = 0;
            this.backoffUntil = 0L;
            this.lastUserStopAt = Long.MIN_VALUE;
            persistMode();
            this.mirrorActive.invoke(false);
            if (old != this.mode) {
                this.events.add(new Triple<>(old, this.mode, "process start"));
            }
            Unit unit = Unit.INSTANCE;
        }
        flush();
    }

    public final void setWakeEnabled(boolean on) {
        synchronized (this) {
            this.store.setBool("wake_word_enabled", on);
            AssistantMode old = this.mode;
            switch (WhenMappings.$EnumSwitchMapping$0[this.mode.ordinal()]) {
                case 1:
                    if (on) {
                        this.mode = AssistantMode.WAKE_LISTENING;
                    }
                    break;
                case 2:
                    if (!on) {
                        this.mode = AssistantMode.STOPPED;
                    }
                    break;
            }
            if (old != this.mode) {
                persistMode();
                this.events.add(new Triple<>(old, this.mode, on ? "wake ON" : "wake OFF"));
            }
            Unit unit = Unit.INSTANCE;
        }
        flush();
    }

    public static /* synthetic */ Decision canBegin$default(AssistantStateMachine assistantStateMachine, StartSource startSource, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return assistantStateMachine.canBegin(startSource, str);
    }

    public final synchronized Decision canBegin(StartSource source, String owner) {
        Intrinsics.checkNotNullParameter(source, "source");
        tickLocked();
        return decideLocked(source, owner, this.clock.invoke().longValue());
    }

    public final Decision tryBegin(StartSource source, String owner) {
        Decision decisionDecideLocked;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(owner, "owner");
        synchronized (this) {
            tickLocked();
            long now = this.clock.invoke().longValue();
            decisionDecideLocked = decideLocked(source, owner, now);
            if (decisionDecideLocked == Decision.ALLOWED) {
                AssistantMode old = this.mode;
                this.mode = AssistantMode.ASSISTANT_ACTIVE;
                this.owner = owner;
                this.startedBy = source;
                this.epoch++;
                if (source.getUserIntent()) {
                    this.strikes = 0;
                    this.backoffUntil = 0L;
                }
                persistMode();
                this.mirrorActive.invoke(true);
                this.events.add(new Triple<>(old, this.mode, "begin " + source.name() + " by " + owner));
            }
            Unit unit = Unit.INSTANCE;
        }
        flush();
        return decisionDecideLocked;
    }

    private final Decision decideLocked(StartSource source, String who, long now) {
        if (this.mode == AssistantMode.ASSISTANT_ACTIVE) {
            return (who == null || !Intrinsics.areEqual(who, this.owner)) ? Decision.DENIED_BUSY : Decision.REUSE;
        }
        if (this.mode == AssistantMode.STOPPING) {
            return Decision.DENIED_BUSY;
        }
        if (source.getUserIntent()) {
            return Decision.ALLOWED;
        }
        if (this.mode == AssistantMode.STOPPED) {
            return Decision.DENIED_OFF;
        }
        if (source == StartSource.WAKE_WORD) {
            if (now < this.quietUntil) {
                return Decision.DENIED_QUIET;
            }
            return now < this.backoffUntil ? Decision.DENIED_BACKOFF : Decision.ALLOWED;
        }
        long since = this.lastUserStopAt == Long.MIN_VALUE ? LongCompanionObject.MAX_VALUE : now - this.lastUserStopAt;
        boolean z = false;
        if (0 <= since && since < EVENT_AFTER_USER_OFF_MS) {
            z = true;
        }
        if (z) {
            return Decision.DENIED_AFTER_OFF;
        }
        return now < this.quietUntil ? Decision.DENIED_QUIET : Decision.ALLOWED;
    }

    public final boolean requestStop(StopReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        boolean started = false;
        synchronized (this) {
            if (this.mode == AssistantMode.ASSISTANT_ACTIVE) {
                this.mode = AssistantMode.STOPPING;
                this.stoppingSince = this.clock.invoke().longValue();
                this.stopReason = reason;
                persistMode();
                this.events.add(new Triple<>(AssistantMode.ASSISTANT_ACTIVE, this.mode, "stop requested: " + reason.name()));
                started = true;
            }
            Unit unit = Unit.INSTANCE;
        }
        flush();
        return started;
    }

    public static /* synthetic */ boolean endSession$default(AssistantStateMachine assistantStateMachine, String str, StopReason stopReason, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        return assistantStateMachine.endSession(str, stopReason, z, z2);
    }

    public final boolean endSession(String who, StopReason reason, boolean heardUser, boolean force) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        boolean ended = false;
        synchronized (this) {
            tickLocked();
            if ((this.mode == AssistantMode.ASSISTANT_ACTIVE || this.mode == AssistantMode.STOPPING) && (force || who == null || this.owner == null || Intrinsics.areEqual(who, this.owner))) {
                finishLocked(this.mode == AssistantMode.STOPPING ? this.stopReason : reason, heardUser);
                ended = true;
            }
            Unit unit = Unit.INSTANCE;
        }
        flush();
        return ended;
    }

    public final boolean forceReset(StopReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        return endSession(null, reason, true, true);
    }

    private final void tickLocked() {
        if (this.mode == AssistantMode.STOPPING && this.clock.invoke().longValue() - this.stoppingSince > STOP_TIMEOUT_MS) {
            finishLocked(this.stopReason, true);
        }
    }

    private final void finishLocked(StopReason reason, boolean heardUser) {
        AssistantMode old = this.mode;
        long now = this.clock.invoke().longValue();
        this.mirrorActive.invoke(false);
        if (reason.getByUser()) {
            this.lastUserStopAt = now;
        }
        this.quietUntil = (reason == StopReason.SLEEP_COMMAND ? QUIET_SLEEP_MS : QUIET_MS) + now;
        if (this.startedBy == StartSource.WAKE_WORD) {
            if (heardUser) {
                this.strikes = 0;
                this.backoffUntil = 0L;
            } else {
                this.strikes++;
                if (this.strikes >= 2) {
                    this.backoffUntil = Math.min(300000L, BACKOFF_BASE_MS << Math.min(this.strikes - 2, 10)) + now;
                }
            }
        }
        this.owner = null;
        this.startedBy = null;
        this.stoppingSince = 0L;
        boolean keepWake = (!this.store.getBool("wake_word_enabled", false) || reason == StopReason.EXIT || reason == StopReason.WAKE_DISABLED) ? false : true;
        if (reason == StopReason.EXIT || reason == StopReason.WAKE_DISABLED) {
            this.store.setBool("wake_word_enabled", false);
        }
        this.mode = keepWake ? AssistantMode.WAKE_LISTENING : AssistantMode.STOPPED;
        persistMode();
        this.events.add(new Triple<>(old, this.mode, "end: " + reason.name()));
    }

    public final synchronized long issueWakeToken(StartSource source) {
        long t;
        Intrinsics.checkNotNullParameter(source, "source");
        final long now = this.clock.invoke().longValue();
        Set<Map.Entry<Long, StartSource>> setEntrySet = this.issuedTokens.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        CollectionsKt.removeAll(setEntrySet, new Function1() { // from class: com.candy.assistant.AssistantStateMachine$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AssistantStateMachine.issueWakeToken$lambda$5(now, (Map.Entry) obj));
            }
        });
        t = now;
        if (t <= this.lastIssued) {
            t = this.lastIssued + 1;
        }
        this.lastIssued = t;
        this.issuedTokens.put(Long.valueOf(t), source);
        return t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean issueWakeToken$lambda$5(long $now, Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object key = it.getKey();
        Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
        return $now - ((Number) key).longValue() > WAKE_TOKEN_TTL_MS;
    }

    public final synchronized StartSource consumeWakeToken(long token) {
        long now = this.clock.invoke().longValue();
        if (token <= 0) {
            return null;
        }
        if (Math.abs(now - token) > WAKE_TOKEN_TTL_MS) {
            this.issuedTokens.remove(Long.valueOf(token));
            return null;
        }
        StartSource src = this.issuedTokens.remove(Long.valueOf(token));
        if (src == null) {
            return null;
        }
        if (token <= this.store.getLong(K_WAKE_TOKEN, 0L)) {
            return null;
        }
        this.store.setLong(K_WAKE_TOKEN, token);
        return src;
    }

    private final void persistMode() {
        this.store.setStr(K_MODE, this.mode.name());
    }

    private final void flush() {
        Object batch;
        synchronized (this) {
            batch = new ArrayList(this.events);
            this.events.clear();
            Unit unit = Unit.INSTANCE;
        }
        for (Object _e : (List) batch) {
            Triple e = (Triple) _e;
            Iterator<Function3<AssistantMode, AssistantMode, String, Unit>> it = this.listeners.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Function3 l = it.next();
                l.invoke(e.getFirst(), e.getSecond(), e.getThird());
            }
        }
    }
}

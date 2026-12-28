package com.candy.assistant;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ToolScheduler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000u\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f*\u0001\u0010\u0018\u0000 12\u00020\u0001:\u0004./01B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u001b\u001a\u00020\u001cJ\u0014\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070 J\u0006\u0010!\u001a\u00020\u001eJ\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0#J\u0010\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u0007H\u0002J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a2\u0006\u0010*\u001a\u00020&H\u0002J\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a2\u0006\u0010*\u001a\u00020&H\u0002J\u0010\u0010,\u001a\u00020\u00162\u0006\u0010*\u001a\u00020&H\u0002J\b\u0010-\u001a\u00020\u001eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R&\u0010\u0012\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/candy/assistant/ToolScheduler;", "", "serialExecutor", "Ljava/util/concurrent/ExecutorService;", "parallelExecutor", "isReadOnly", "Lkotlin/Function1;", "", "", "<init>", "(Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ExecutorService;Lkotlin/jvm/functions/Function1;)V", "cancelledIds", "", "startedIds", "cancellationLock", "handledById", "com/candy/assistant/ToolScheduler$handledById$1", "Lcom/candy/assistant/ToolScheduler$handledById$1;", "recentByKey", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlin/Pair;", "", "Lcom/candy/assistant/ToolScheduler$Result;", "running", "Ljava/util/concurrent/atomic/AtomicInteger;", "liveFutures", "Ljava/util/concurrent/Future;", "activeCount", "", "cancel", "", "ids", "", "cancelAll", "execute", "", "Lcom/candy/assistant/ToolScheduler$Outcome;", "calls", "Lcom/candy/assistant/ToolScheduler$Call;", "beginCall", "id", "submitReadOnly", "call", "submitSerial", "safely", "pruneRecent", "Result", "Call", "Outcome", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class ToolScheduler {
    public static final long DUPLICATE_WINDOW_MS = 2500;
    private final Object cancellationLock;
    private final Set<String> cancelledIds;
    private final ToolScheduler$handledById$1 handledById;
    private final Function1<String, Boolean> isReadOnly;
    private final ConcurrentHashMap<String, Future<?>> liveFutures;
    private final ExecutorService parallelExecutor;
    private final ConcurrentHashMap<String, Pair<Long, Result>> recentByKey;
    private final AtomicInteger running;
    private final ExecutorService serialExecutor;
    private final Set<String> startedIds;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> READ_ONLY_TOOLS = SetsKt.setOf(new String[]{"get_current_time", "battery_status", "get_my_location", "app_build_status", "list_projects", "get_recent_messages", "guard_status"});

    /* JADX WARN: Multi-variable type inference failed */
    public ToolScheduler(ExecutorService serialExecutor, ExecutorService parallelExecutor, Function1<? super String, Boolean> isReadOnly) {
        Intrinsics.checkNotNullParameter(serialExecutor, "serialExecutor");
        Intrinsics.checkNotNullParameter(parallelExecutor, "parallelExecutor");
        Intrinsics.checkNotNullParameter(isReadOnly, "isReadOnly");
        this.serialExecutor = serialExecutor;
        this.parallelExecutor = parallelExecutor;
        this.isReadOnly = (Function1<String, Boolean>) isReadOnly;
        ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
        Intrinsics.checkNotNullExpressionValue(keySetViewNewKeySet, "newKeySet(...)");
        this.cancelledIds = keySetViewNewKeySet;
        ConcurrentHashMap.KeySetView keySetViewNewKeySet2 = ConcurrentHashMap.newKeySet();
        Intrinsics.checkNotNullExpressionValue(keySetViewNewKeySet2, "newKeySet(...)");
        this.startedIds = keySetViewNewKeySet2;
        this.cancellationLock = new Object();
        this.handledById = new ToolScheduler$handledById$1();
        this.recentByKey = new ConcurrentHashMap<>();
        this.running = new AtomicInteger(0);
        this.liveFutures = new ConcurrentHashMap<>();
    }

    public /* synthetic */ ToolScheduler(ExecutorService executorService, ExecutorService executorService2, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(executorService, executorService2, (i & 4) != 0 ? new Function1() { // from class: com.candy.assistant.ToolScheduler$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ToolScheduler._init_$lambda$0((String) obj));
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    /* JADX INFO: compiled from: ToolScheduler.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/candy/assistant/ToolScheduler$Result;", "", "ok", "", "message", "", "<init>", "(ZLjava/lang/String;)V", "getOk", "()Z", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final /* data */ class Result {
        private final String message;
        private final boolean ok;

        public static /* synthetic */ Result copy$default(Result result, boolean z, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                z = result.ok;
            }
            if ((i & 2) != 0) {
                str = result.message;
            }
            return result.copy(z, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean component1() {
            return this.ok;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String component2() {
            return this.message;
        }

        public final Result copy(boolean ok, String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new Result(ok, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return this.ok == result.ok && Intrinsics.areEqual(this.message, result.message);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.ok) * 31) + this.message.hashCode();
        }

        public String toString() {
            return "Result(ok=" + this.ok + ", message=" + this.message + ")";
        }

        public Result(boolean ok, String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.ok = ok;
            this.message = message;
        }

        public final String getMessage() {
            return this.message;
        }

        public final boolean getOk() {
            return this.ok;
        }
    }

    /* JADX INFO: compiled from: ToolScheduler.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/candy/assistant/ToolScheduler$Call;", "", "id", "", "name", "key", "run", "Lkotlin/Function0;", "Lcom/candy/assistant/ToolScheduler$Result;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getId", "()Ljava/lang/String;", "getName", "getKey", "getRun", "()Lkotlin/jvm/functions/Function0;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Call {
        private final String id;
        private final String key;
        private final String name;
        private final Function0<Result> run;

        public Call(String id, String name, String key, Function0<Result> run) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(run, "run");
            this.id = id;
            this.name = name;
            this.key = key;
            this.run = run;
        }

        public final String getId() {
            return this.id;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getName() {
            return this.name;
        }

        public final Function0<Result> getRun() {
            return this.run;
        }
    }

    /* JADX INFO: compiled from: ToolScheduler.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/candy/assistant/ToolScheduler$Outcome;", "", "id", "", "name", "result", "Lcom/candy/assistant/ToolScheduler$Result;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/candy/assistant/ToolScheduler$Result;)V", "getId", "()Ljava/lang/String;", "getName", "getResult", "()Lcom/candy/assistant/ToolScheduler$Result;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Outcome {
        private final String id;
        private final String name;
        private final Result result;

        public Outcome(String id, String name, Result result) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            this.id = id;
            this.name = name;
            this.result = result;
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final Result getResult() {
            return this.result;
        }
    }

    public final int activeCount() {
        return this.running.get();
    }

    public final void cancel(Collection<String> ids) {
        Future<?> future;
        Intrinsics.checkNotNullParameter(ids, "ids");
        for (String id : ids) {
            synchronized (this.cancellationLock) {
                this.cancelledIds.add(id);
                if (!this.startedIds.contains(id) && (future = this.liveFutures.get(id)) != null) {
                    future.cancel(false);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void cancelAll() {
        for (Map.Entry<String, Future<?>> entry : this.liveFutures.entrySet()) {
            String id = entry.getKey();
            Future<?> value = entry.getValue();
            synchronized (this.cancellationLock) {
                this.cancelledIds.add(id);
                if (!this.startedIds.contains(id)) {
                    value.cancel(false);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: compiled from: ToolScheduler.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/candy/assistant/ToolScheduler$execute$Slot", "", "call", "Lcom/candy/assistant/ToolScheduler$Call;", "future", "Ljava/util/concurrent/Future;", "Lcom/candy/assistant/ToolScheduler$Result;", "early", "<init>", "(Lcom/candy/assistant/ToolScheduler$Call;Ljava/util/concurrent/Future;Lcom/candy/assistant/ToolScheduler$Result;)V", "getCall", "()Lcom/candy/assistant/ToolScheduler$Call;", "getFuture", "()Ljava/util/concurrent/Future;", "getEarly", "()Lcom/candy/assistant/ToolScheduler$Result;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Slot {
        private final Call call;
        private final Result early;
        private final Future<Result> future;

        public Slot(Call call, Future<Result> future, Result early) {
            Intrinsics.checkNotNullParameter(call, "call");
            this.call = call;
            this.future = future;
            this.early = early;
        }

        public final Call getCall() {
            return this.call;
        }

        public final Result getEarly() {
            return this.early;
        }

        public final Future<Result> getFuture() {
            return this.future;
        }
    }

    public final List<Outcome> execute(List<Call> calls) {
        boolean z;
        String str;
        boolean wasCancelled;
        String simpleName;
        Class<?> cls;
        Result seen;
        ToolScheduler toolScheduler = this;
        Intrinsics.checkNotNullParameter(calls, "calls");
        ArrayList slots = new ArrayList(calls.size());
        Iterator<Call> it = calls.iterator();
        while (true) {
            z = false;
            str = null;
            if (!it.hasNext()) {
                break;
            }
            Call call = it.next();
            synchronized (toolScheduler.handledById) {
                seen = (Result) toolScheduler.handledById.get((Object) call.getId());
            }
            if (seen != null) {
                slots.add(new Slot(call, null, new Result(seen.getOk(), "DUPLICATE_CALL: this call id was already handled, it was NOT run again. Earlier result: " + StringsKt.take(seen.getMessage(), 600))));
            } else {
                toolScheduler.running.incrementAndGet();
                try {
                    Future<Result> futureSubmitReadOnly = toolScheduler.isReadOnly.invoke(call.getName()).booleanValue() ? toolScheduler.submitReadOnly(call) : toolScheduler.submitSerial(call);
                    toolScheduler.liveFutures.put(call.getId(), futureSubmitReadOnly);
                    slots.add(new Slot(call, futureSubmitReadOnly, null));
                } catch (Throwable th) {
                    toolScheduler.running.decrementAndGet();
                    slots.add(new Slot(call, null, new Result(false, "Action failed: tool system is stopped.")));
                }
            }
        }
        ArrayList out = new ArrayList(slots.size());
        Iterator it2 = slots.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Slot slot = (Slot) next;
            Call c = slot.getCall();
            if (slot.getEarly() != null) {
                out.add(new Outcome(c.getId(), c.getName(), slot.getEarly()));
            } else {
                boolean completed = false;
                Result result = null;
                boolean wasInterrupted = false;
                while (!completed) {
                    try {
                        try {
                            Future<Result> future = slot.getFuture();
                            Intrinsics.checkNotNull(future);
                            result = future.get();
                            completed = true;
                        } catch (Throwable th2) {
                            if (wasInterrupted) {
                                Thread.currentThread().interrupt();
                            }
                            throw th2;
                        }
                    } catch (InterruptedException e) {
                        wasInterrupted = true;
                        str = null;
                    } catch (CancellationException e2) {
                        if (wasInterrupted) {
                        }
                    } catch (ExecutionException e3) {
                        Throwable cause = e3.getCause();
                        if (cause == null || (simpleName = cause.getMessage()) == null) {
                            Throwable cause2 = e3.getCause();
                            simpleName = (cause2 == null || (cls = cause2.getClass()) == null) ? str : cls.getSimpleName();
                            if (simpleName == null) {
                                simpleName = "unknown";
                            }
                        }
                        result = new Result(z, "Action failed: " + simpleName);
                        if (wasInterrupted) {
                        }
                    }
                }
                if (wasInterrupted) {
                    Thread.currentThread().interrupt();
                }
                Result r = result;
                toolScheduler.liveFutures.remove(c.getId());
                toolScheduler.running.decrementAndGet();
                synchronized (toolScheduler.cancellationLock) {
                    toolScheduler.startedIds.remove(c.getId());
                    wasCancelled = toolScheduler.cancelledIds.remove(c.getId());
                }
                if (r == null || wasCancelled) {
                    out.add(new Outcome(c.getId(), c.getName(), null));
                    z = false;
                    str = null;
                    toolScheduler = this;
                } else {
                    synchronized (toolScheduler.handledById) {
                        toolScheduler.handledById.put(c.getId(), r);
                        Unit unit = Unit.INSTANCE;
                    }
                    out.add(new Outcome(c.getId(), c.getName(), r));
                    z = false;
                    str = null;
                }
            }
        }
        return out;
    }

    private final boolean beginCall(String id) {
        boolean z;
        synchronized (this.cancellationLock) {
            if (this.cancelledIds.contains(id)) {
                z = false;
            } else {
                this.startedIds.add(id);
                z = true;
            }
        }
        return z;
    }

    private final Future<Result> submitReadOnly(final Call call) {
        Future<Result> futureSubmit = this.parallelExecutor.submit(new Callable() { // from class: com.candy.assistant.ToolScheduler$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ToolScheduler.submitReadOnly$lambda$7(ToolScheduler.this, call);
            }
        });
        Intrinsics.checkNotNullExpressionValue(futureSubmit, "submit(...)");
        return futureSubmit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Result submitReadOnly$lambda$7(ToolScheduler this$0, Call $call) {
        if (!this$0.beginCall($call.getId())) {
            throw new CancellationException("cancelled before start");
        }
        return this$0.safely($call);
    }

    private final Future<Result> submitSerial(final Call call) {
        Future<Result> futureSubmit = this.serialExecutor.submit(new Callable() { // from class: com.candy.assistant.ToolScheduler$$ExternalSyntheticLambda2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ToolScheduler.submitSerial$lambda$8(ToolScheduler.this, call);
            }
        });
        Intrinsics.checkNotNullExpressionValue(futureSubmit, "submit(...)");
        return futureSubmit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Result submitSerial$lambda$8(ToolScheduler this$0, Call $call) throws InterruptedException {
        if (!this$0.beginCall($call.getId())) {
            throw new CancellationException("cancelled before start");
        }
        long now = System.currentTimeMillis();
        Pair<Long, Result> pair = this$0.recentByKey.get($call.getKey());
        if (pair != null && now - pair.getFirst().longValue() < DUPLICATE_WINDOW_MS) {
            return new Result(true, "ALREADY_DONE: the same action was run a moment ago and was NOT repeated. Earlier result: " + StringsKt.take(pair.getSecond().getMessage(), 600));
        }
        Result r = this$0.safely($call);
        if (r.getOk()) {
            this$0.recentByKey.put($call.getKey(), TuplesKt.to(Long.valueOf(System.currentTimeMillis()), r));
        }
        this$0.pruneRecent();
        return r;
    }

    private final Result safely(Call call) throws InterruptedException {
        try {
            return call.getRun().invoke();
        } catch (InterruptedException e) {
            throw e;
        } catch (Throwable e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = e2.getClass().getSimpleName();
            }
            return new Result(false, "Action failed: " + message);
        }
    }

    private final void pruneRecent() {
        if (this.recentByKey.size() < 64) {
            return;
        }
        long cut = System.currentTimeMillis() - DUPLICATE_WINDOW_MS;
        for (Map.Entry<String, Pair<Long, Result>> entry : this.recentByKey.entrySet()) {
            String k = entry.getKey();
            Pair<Long, Result> value = entry.getValue();
            if (value.getFirst().longValue() < cut) {
                this.recentByKey.remove(k, value);
            }
        }
    }

    /* JADX INFO: compiled from: ToolScheduler.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/candy/assistant/ToolScheduler$Companion;", "", "<init>", "()V", "DUPLICATE_WINDOW_MS", "", "READ_ONLY_TOOLS", "", "", "getREAD_ONLY_TOOLS", "()Ljava/util/Set;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<String> getREAD_ONLY_TOOLS() {
            return ToolScheduler.READ_ONLY_TOOLS;
        }
    }
}

package com.candy.assistant;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AssistantState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u00019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0016H\u0002J\u000e\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0016J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u0016J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0016J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u0016J\u000e\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u0016J\u000e\u0010 \u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u0016J\u000e\u0010!\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0016J\u0016\u0010\"\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u001eJ\"\u0010$\u001a\u00020%2\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010&\u001a\u00020'2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0005J\u001e\u0010(\u001a\u00020%2\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010&\u001a\u00020'2\u0006\u0010\u001a\u001a\u00020\u0005J\u0016\u0010)\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010*\u001a\u00020+J*\u0010,\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0006\u0010*\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020\u001eJ\u0016\u0010.\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010*\u001a\u00020+J\u000e\u0010/\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0016J\u001e\u00101\u001a\u0002022\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u00103\u001a\u0002022\u0006\u0010&\u001a\u00020'J\u0018\u00104\u001a\u0004\u0018\u00010'2\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u00105\u001a\u00020\u001cJ\u001a\u00106\u001a\u00020\u00132\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011J\u001a\u00108\u001a\u00020\u00132\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/candy/assistant/AssistantState;", "", "<init>", "()V", "OWNER_APP", "", "OWNER_INPLACE", "OWNER_CAMERA", "STATE_PREFS", "SETTINGS_PREFS", "SESSION_PREFS", "machine", "Lcom/candy/assistant/AssistantStateMachine;", "main", "Landroid/os/Handler;", "uiListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lkotlin/Function1;", "Lcom/candy/assistant/AssistantMode;", "", "init", "context", "Landroid/content/Context;", "m", "c", "mode", "owner", "epoch", "", "sessionActive", "", "shouldWakeListen", "wakeEnabled", "quietRemainingMs", "setWakeEnabled", "on", "canBegin", "Lcom/candy/assistant/Decision;", "source", "Lcom/candy/assistant/StartSource;", "tryBegin", "requestStop", "reason", "Lcom/candy/assistant/StopReason;", "endSession", "heardUser", "forceReset", "exit", "EXTRA_WAKE_AT", "stampWakeIntent", "Landroid/content/Intent;", "i", "consumeWakeToken", "token", "addListener", "l", "removeListener", "PrefStore", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class AssistantState {
    public static final String EXTRA_WAKE_AT = "mira_wake_at";
    public static final String OWNER_APP = "app";
    public static final String OWNER_CAMERA = "camera";
    public static final String OWNER_INPLACE = "inplace";
    private static final String SESSION_PREFS = "mira_session";
    private static final String SETTINGS_PREFS = "mira_settings";
    private static final String STATE_PREFS = "candy_assistant_state";
    private static volatile AssistantStateMachine machine;
    public static final AssistantState INSTANCE = new AssistantState();
    private static final Handler main = new Handler(Looper.getMainLooper());
    private static final CopyOnWriteArrayList<Function1<AssistantMode, Unit>> uiListeners = new CopyOnWriteArrayList<>();

    private AssistantState() {
    }

    /* JADX INFO: compiled from: AssistantState.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0011H\u0016J\u0018\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/candy/assistant/AssistantState$PrefStore;", "Lcom/candy/assistant/AssistantStateMachine$Store;", AssistantState.OWNER_APP, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "file", "Landroid/content/SharedPreferences;", "key", "", "getBool", "", "def", "setBool", "", "value", "getLong", "", "setLong", "setStr", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    private static final class PrefStore implements AssistantStateMachine.Store {
        private final Context app;

        public PrefStore(Context app) {
            Intrinsics.checkNotNullParameter(app, "app");
            this.app = app;
        }

        private final SharedPreferences file(String key) {
            SharedPreferences sharedPreferences = this.app.getSharedPreferences(Intrinsics.areEqual(key, "wake_word_enabled") ? AssistantState.SETTINGS_PREFS : AssistantState.STATE_PREFS, 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            return sharedPreferences;
        }

        @Override // com.candy.assistant.AssistantStateMachine.Store
        public boolean getBool(String key, boolean def) {
            Intrinsics.checkNotNullParameter(key, "key");
            return file(key).getBoolean(key, def);
        }

        @Override // com.candy.assistant.AssistantStateMachine.Store
        public void setBool(String key, boolean value) {
            Intrinsics.checkNotNullParameter(key, "key");
            file(key).edit().putBoolean(key, value).commit();
        }

        @Override // com.candy.assistant.AssistantStateMachine.Store
        public long getLong(String key, long def) {
            Intrinsics.checkNotNullParameter(key, "key");
            return file(key).getLong(key, def);
        }

        @Override // com.candy.assistant.AssistantStateMachine.Store
        public void setLong(String key, long value) {
            Intrinsics.checkNotNullParameter(key, "key");
            file(key).edit().putLong(key, value).commit();
        }

        @Override // com.candy.assistant.AssistantStateMachine.Store
        public void setStr(String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            file(key).edit().putString(key, value).commit();
        }
    }

    public final synchronized AssistantStateMachine init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AssistantStateMachine it = machine;
        if (it != null) {
            return it;
        }
        final Context app = context.getApplicationContext();
        Intrinsics.checkNotNull(app);
        final AssistantStateMachine m = new AssistantStateMachine(new PrefStore(app), new Function0() { // from class: com.candy.assistant.AssistantState$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(System.currentTimeMillis());
            }
        }, new Function1() { // from class: com.candy.assistant.AssistantState$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AssistantState.init$lambda$2(app, ((Boolean) obj).booleanValue());
            }
        });
        m.getListeners().add(new Function3() { // from class: com.candy.assistant.AssistantState$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return AssistantState.init$lambda$4(m, app, (AssistantMode) obj, (AssistantMode) obj2, (String) obj3);
            }
        });
        machine = m;
        m.normalizeAfterProcessStart();
        return m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit init$lambda$2(Context $app, boolean on) {
        try {
            $app.getSharedPreferences(SESSION_PREFS, 0).edit().putBoolean("active", on).commit();
        } catch (Throwable th) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit init$lambda$4(final AssistantStateMachine $m, final Context $app, AssistantMode assistantMode, final AssistantMode now, String str) {
        Intrinsics.checkNotNullParameter(assistantMode, "<unused var>");
        Intrinsics.checkNotNullParameter(now, "now");
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        main.post(new Runnable() { // from class: com.candy.assistant.AssistantState$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                AssistantState.init$lambda$4$lambda$3($m, $app, now);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$4$lambda$3(AssistantStateMachine $m, Context $app, AssistantMode $snapshot) {
        if (!$m.sessionActive()) {
            try {
                CandyKeepAliveService.Companion companion = CandyKeepAliveService.INSTANCE;
                Intrinsics.checkNotNull($app);
                companion.stop($app);
            } catch (Throwable th) {
            }
        }
        Iterator<Function1<AssistantMode, Unit>> it = uiListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().invoke($snapshot);
        }
    }

    private final AssistantStateMachine m(Context c) {
        AssistantStateMachine assistantStateMachine = machine;
        return assistantStateMachine == null ? init(c) : assistantStateMachine;
    }

    public final AssistantMode mode(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return m(c).mode();
    }

    public final String owner(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return m(c).owner();
    }

    public final long epoch(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return m(c).epoch();
    }

    public final boolean sessionActive(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return m(c).sessionActive();
    }

    public final boolean shouldWakeListen(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return m(c).shouldWakeListen();
    }

    public final boolean wakeEnabled(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return m(c).wakeEnabled();
    }

    public final long quietRemainingMs(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return m(c).quietRemainingMs();
    }

    public final void setWakeEnabled(Context c, boolean on) {
        Intrinsics.checkNotNullParameter(c, "c");
        m(c).setWakeEnabled(on);
    }

    public static /* synthetic */ Decision canBegin$default(AssistantState assistantState, Context context, StartSource startSource, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        return assistantState.canBegin(context, startSource, str);
    }

    public final Decision canBegin(Context c, StartSource source, String owner) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(source, "source");
        return m(c).canBegin(source, owner);
    }

    public final Decision tryBegin(Context c, StartSource source, String owner) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(owner, "owner");
        return m(c).tryBegin(source, owner);
    }

    public final boolean requestStop(Context c, StopReason reason) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return m(c).requestStop(reason);
    }

    public static /* synthetic */ boolean endSession$default(AssistantState assistantState, Context context, String str, StopReason stopReason, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = true;
        }
        return assistantState.endSession(context, str, stopReason, z);
    }

    public final boolean endSession(Context c, String owner, StopReason reason, boolean heardUser) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return AssistantStateMachine.endSession$default(m(c), owner, reason, heardUser, false, 8, null);
    }

    public final boolean forceReset(Context c, StopReason reason) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return m(c).forceReset(reason);
    }

    public final void exit(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        AssistantStateMachine mm = m(c);
        mm.setWakeEnabled(false);
        if (mm.requestStop(StopReason.EXIT)) {
            main.post(new Runnable() { // from class: com.candy.assistant.AssistantState$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    AssistantState.exit$lambda$5();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void exit$lambda$5() {
        try {
            CandyInPlaceSession.stopIfRunning$default(CandyInPlaceSession.INSTANCE, null, 1, null);
        } catch (Throwable th) {
        }
        try {
            CandyLiveClient shared = CandyLiveClient.INSTANCE.getShared();
            if (shared != null) {
                shared.stop();
            }
        } catch (Throwable th2) {
        }
    }

    public final Intent stampWakeIntent(Context c, Intent i, StartSource source) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(i, "i");
        Intrinsics.checkNotNullParameter(source, "source");
        Intent intentPutExtra = i.putExtra(CandyWakeWordService.EXTRA_WAKE, true).putExtra(EXTRA_WAKE_AT, m(c).issueWakeToken(source));
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        return intentPutExtra;
    }

    public final StartSource consumeWakeToken(Context c, long token) {
        Intrinsics.checkNotNullParameter(c, "c");
        return m(c).consumeWakeToken(token);
    }

    public final void addListener(Function1<? super AssistantMode, Unit> l) {
        Intrinsics.checkNotNullParameter(l, "l");
        uiListeners.add((Function1<AssistantMode, Unit>) l);
    }

    public final void removeListener(Function1<? super AssistantMode, Unit> l) {
        Intrinsics.checkNotNullParameter(l, "l");
        uiListeners.remove(l);
    }
}

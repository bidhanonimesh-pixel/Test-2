package com.candy.assistant;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: AssistantStateMachine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/candy/assistant/Decision;", "", "ok", "", "<init>", "(Ljava/lang/String;IZ)V", "getOk", "()Z", "ALLOWED", "REUSE", "DENIED_OFF", "DENIED_BUSY", "DENIED_QUIET", "DENIED_BACKOFF", "DENIED_AFTER_OFF", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public enum Decision {
    ALLOWED(true),
    REUSE(true),
    DENIED_OFF(false),
    DENIED_BUSY(false),
    DENIED_QUIET(false),
    DENIED_BACKOFF(false),
    DENIED_AFTER_OFF(false);

    private final boolean ok;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    Decision(boolean ok) {
        this.ok = ok;
    }

    public final boolean getOk() {
        return this.ok;
    }

    public static EnumEntries<Decision> getEntries() {
        return $ENTRIES;
    }
}

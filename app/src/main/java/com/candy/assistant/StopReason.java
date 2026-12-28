package com.candy.assistant;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: AssistantStateMachine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/candy/assistant/StopReason;", "", "byUser", "", "<init>", "(Ljava/lang/String;IZ)V", "getByUser", "()Z", "USER", "SLEEP_COMMAND", "EXIT", "WAKE_DISABLED", "IDLE", "ERROR", "STALE", "OWNER_GONE", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public enum StopReason {
    USER(true),
    SLEEP_COMMAND(true),
    EXIT(true),
    WAKE_DISABLED(true),
    IDLE(false),
    ERROR(false),
    STALE(false),
    OWNER_GONE(false);

    private final boolean byUser;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    StopReason(boolean byUser) {
        this.byUser = byUser;
    }

    public final boolean getByUser() {
        return this.byUser;
    }

    public static EnumEntries<StopReason> getEntries() {
        return $ENTRIES;
    }
}

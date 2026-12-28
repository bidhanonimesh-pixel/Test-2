package com.candy.assistant;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: AssistantStateMachine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/candy/assistant/StartSource;", "", "userIntent", "", "<init>", "(Ljava/lang/String;IZ)V", "getUserIntent", "()Z", "USER_APP", "USER_ASSIST", "WAKE_WORD", "EVENT", "HEURISTIC", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public enum StartSource {
    USER_APP(true),
    USER_ASSIST(true),
    WAKE_WORD(false),
    EVENT(false),
    HEURISTIC(false);

    private final boolean userIntent;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    StartSource(boolean userIntent) {
        this.userIntent = userIntent;
    }

    public final boolean getUserIntent() {
        return this.userIntent;
    }

    public static EnumEntries<StartSource> getEntries() {
        return $ENTRIES;
    }
}

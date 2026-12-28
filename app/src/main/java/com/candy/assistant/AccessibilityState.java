package com.candy.assistant;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: AccessibilityHealth.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/candy/assistant/AccessibilityState;", "", "<init>", "(Ljava/lang/String;I)V", "ACCESSIBILITY_DISABLED", "ACCESSIBILITY_ENABLED_BUT_DISCONNECTED", "ACCESSIBILITY_CONNECTED", "ACCESSIBILITY_RECOVERING", "ACCESSIBILITY_RECOVERY_FAILED", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public enum AccessibilityState {
    ACCESSIBILITY_DISABLED,
    ACCESSIBILITY_ENABLED_BUT_DISCONNECTED,
    ACCESSIBILITY_CONNECTED,
    ACCESSIBILITY_RECOVERING,
    ACCESSIBILITY_RECOVERY_FAILED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<AccessibilityState> getEntries() {
        return $ENTRIES;
    }
}

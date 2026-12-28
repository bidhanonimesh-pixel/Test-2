package com.candy.assistant;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActionExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/candy/assistant/ActionResult;", "", "ok", "", "message", "", "<init>", "(ZLjava/lang/String;)V", "getOk", "()Z", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final /* data */ class ActionResult {
    private final String message;
    private final boolean ok;

    public static /* synthetic */ ActionResult copy$default(ActionResult actionResult, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = actionResult.ok;
        }
        if ((i & 2) != 0) {
            str = actionResult.message;
        }
        return actionResult.copy(z, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean component1() {
        return this.ok;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String component2() {
        return this.message;
    }

    public final ActionResult copy(boolean ok, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new ActionResult(ok, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionResult)) {
            return false;
        }
        ActionResult actionResult = (ActionResult) other;
        return this.ok == actionResult.ok && Intrinsics.areEqual(this.message, actionResult.message);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.ok) * 31) + this.message.hashCode();
    }

    public String toString() {
        return "ActionResult(ok=" + this.ok + ", message=" + this.message + ")";
    }

    public ActionResult(boolean ok, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.ok = ok;
        this.message = message;
    }

    public final boolean getOk() {
        return this.ok;
    }

    public final String getMessage() {
        return this.message;
    }
}

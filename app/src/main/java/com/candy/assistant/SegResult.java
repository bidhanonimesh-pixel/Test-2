package com.candy.assistant;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OwnerAudioGate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/candy/assistant/SegResult;", "", "state", "Lcom/candy/assistant/SpeakerState;", "continuation", "", CandyStyle.SOFT, "<init>", "(Lcom/candy/assistant/SpeakerState;ZZ)V", "getState", "()Lcom/candy/assistant/SpeakerState;", "getContinuation", "()Z", "getSoft", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final /* data */ class SegResult {
    private final boolean continuation;
    private final boolean soft;
    private final SpeakerState state;

    public static /* synthetic */ SegResult copy$default(SegResult segResult, SpeakerState speakerState, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            speakerState = segResult.state;
        }
        if ((i & 2) != 0) {
            z = segResult.continuation;
        }
        if ((i & 4) != 0) {
            z2 = segResult.soft;
        }
        return segResult.copy(speakerState, z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SpeakerState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getContinuation() {
        return this.continuation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSoft() {
        return this.soft;
    }

    public final SegResult copy(SpeakerState state, boolean continuation, boolean soft) {
        Intrinsics.checkNotNullParameter(state, "state");
        return new SegResult(state, continuation, soft);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SegResult)) {
            return false;
        }
        SegResult segResult = (SegResult) other;
        return this.state == segResult.state && this.continuation == segResult.continuation && this.soft == segResult.soft;
    }

    public int hashCode() {
        return (((this.state.hashCode() * 31) + Boolean.hashCode(this.continuation)) * 31) + Boolean.hashCode(this.soft);
    }

    public String toString() {
        return "SegResult(state=" + this.state + ", continuation=" + this.continuation + ", soft=" + this.soft + ")";
    }

    public SegResult(SpeakerState state, boolean continuation, boolean soft) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.state = state;
        this.continuation = continuation;
        this.soft = soft;
    }

    public /* synthetic */ SegResult(SpeakerState speakerState, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(speakerState, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2);
    }

    public final boolean getContinuation() {
        return this.continuation;
    }

    public final boolean getSoft() {
        return this.soft;
    }

    public final SpeakerState getState() {
        return this.state;
    }
}

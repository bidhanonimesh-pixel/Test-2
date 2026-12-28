package com.candy.assistant;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimeAvatar.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/candy/assistant/EmotionGuess;", "", "face", "Lcom/candy/assistant/Face;", "confidence", "", "<init>", "(Lcom/candy/assistant/Face;F)V", "getFace", "()Lcom/candy/assistant/Face;", "getConfidence", "()F", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class EmotionGuess {
    private final float confidence;
    private final Face face;

    public EmotionGuess(Face face, float confidence) {
        Intrinsics.checkNotNullParameter(face, "face");
        this.face = face;
        this.confidence = confidence;
    }

    public final float getConfidence() {
        return this.confidence;
    }

    public final Face getFace() {
        return this.face;
    }
}

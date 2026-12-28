package com.candy.assistant;

import android.speech.tts.UtteranceProgressListener;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IntroActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0017¨\u0006\b"}, d2 = {"com/candy/assistant/IntroActivity$initTts$1$1$1", "Landroid/speech/tts/UtteranceProgressListener;", "onStart", "", "utteranceId", "", "onDone", "onError", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class IntroActivity$initTts$1$1$1 extends UtteranceProgressListener {
    final /* synthetic */ IntroActivity this$0;

    IntroActivity$initTts$1$1$1(IntroActivity $receiver) {
        this.this$0 = $receiver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onStart$lambda$0(IntroActivity this$0) {
        IntroActivity.IconView iconView = this$0.iconView;
        if (iconView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconView");
            iconView = null;
        }
        iconView.setSpeaking(true);
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public void onStart(String utteranceId) {
        IntroActivity introActivity = this.this$0;
        final IntroActivity introActivity2 = this.this$0;
        introActivity.runOnUiThread(new Runnable() { // from class: com.candy.assistant.IntroActivity$initTts$1$1$1$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                IntroActivity$initTts$1$1$1.onStart$lambda$0(introActivity2);
            }
        });
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public void onDone(final String utteranceId) {
        IntroActivity introActivity = this.this$0;
        final IntroActivity introActivity2 = this.this$0;
        introActivity.runOnUiThread(new Runnable() { // from class: com.candy.assistant.IntroActivity$initTts$1$1$1$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                IntroActivity$initTts$1$1$1.onDone$lambda$1(introActivity2, utteranceId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onDone$lambda$1(IntroActivity this$0, String $utteranceId) {
        IntroActivity.IconView iconView = this$0.iconView;
        if (iconView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconView");
            iconView = null;
        }
        iconView.setSpeaking(false);
        if (Intrinsics.areEqual($utteranceId, this$0.currentId)) {
            this$0.handler.postDelayed(this$0.advance, 800L);
        }
    }

    @Override // android.speech.tts.UtteranceProgressListener
    @Deprecated(message = "Deprecated in Java")
    public void onError(final String utteranceId) {
        IntroActivity introActivity = this.this$0;
        final IntroActivity introActivity2 = this.this$0;
        introActivity.runOnUiThread(new Runnable() { // from class: com.candy.assistant.IntroActivity$initTts$1$1$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                IntroActivity$initTts$1$1$1.onError$lambda$2(introActivity2, utteranceId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onError$lambda$2(IntroActivity this$0, String $utteranceId) {
        IntroActivity.IconView iconView = this$0.iconView;
        if (iconView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconView");
            iconView = null;
        }
        iconView.setSpeaking(false);
        if (Intrinsics.areEqual($utteranceId, this$0.currentId)) {
            this$0.handler.postDelayed(this$0.advance, AssistantStateMachine.QUIET_MS);
        }
    }
}

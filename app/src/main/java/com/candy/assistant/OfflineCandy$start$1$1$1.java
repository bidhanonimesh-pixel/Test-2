package com.candy.assistant;

import android.os.Handler;
import android.speech.tts.UtteranceProgressListener;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: OfflineCandy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0017¨\u0006\b"}, d2 = {"com/candy/assistant/OfflineCandy$start$1$1$1", "Landroid/speech/tts/UtteranceProgressListener;", "onStart", "", "id", "", "onDone", "onError", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class OfflineCandy$start$1$1$1 extends UtteranceProgressListener {
    final /* synthetic */ OfflineCandy this$0;

    OfflineCandy$start$1$1$1(OfflineCandy $receiver) {
        this.this$0 = $receiver;
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public void onStart(String id) {
        this.this$0.speaking = true;
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public void onDone(String id) {
        Handler handler = this.this$0.main;
        final OfflineCandy offlineCandy = this.this$0;
        handler.postDelayed(new Runnable() { // from class: com.candy.assistant.OfflineCandy$start$1$1$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                OfflineCandy.access$setSpeaking$p(offlineCandy, false);
            }
        }, 350L);
    }

    @Override // android.speech.tts.UtteranceProgressListener
    @Deprecated(message = "Deprecated in Java")
    public void onError(String id) {
        this.this$0.speaking = false;
    }
}

package com.candy.assistant;

import android.content.Intent;
import android.speech.RecognitionService;
import kotlin.Metadata;

/* JADX INFO: compiled from: CandyAssistService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0018\u00010\tR\u00020\u0001H\u0014J\u0016\u0010\n\u001a\u00020\u00052\f\u0010\b\u001a\b\u0018\u00010\tR\u00020\u0001H\u0014J\u0016\u0010\u000b\u001a\u00020\u00052\f\u0010\b\u001a\b\u0018\u00010\tR\u00020\u0001H\u0014¨\u0006\f"}, d2 = {"Lcom/candy/assistant/CandyRecognitionService;", "Landroid/speech/RecognitionService;", "<init>", "()V", "onStartListening", "", "recognizerIntent", "Landroid/content/Intent;", "listener", "Landroid/speech/RecognitionService$Callback;", "onCancel", "onStopListening", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyRecognitionService extends RecognitionService {
    @Override // android.speech.RecognitionService
    protected void onStartListening(Intent recognizerIntent, RecognitionService.Callback listener) {
        if (listener != null) {
            try {
                listener.error(5);
            } catch (Throwable th) {
            }
        }
    }

    @Override // android.speech.RecognitionService
    protected void onCancel(RecognitionService.Callback listener) {
    }

    @Override // android.speech.RecognitionService
    protected void onStopListening(RecognitionService.Callback listener) {
    }
}

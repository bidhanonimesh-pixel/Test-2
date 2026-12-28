package com.candy.assistant;

import java.util.concurrent.ScheduledExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CandyLiveClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"com/candy/assistant/CandyLiveClient$startOffline$o$1", "Lcom/candy/assistant/OfflineCandy$Callback;", "onStatus", "", "text", "", "onUser", "onCandy", "onBackOnline", "onStopRequested", "onFailed", "message", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyLiveClient$startOffline$o$1 implements OfflineCandy.Callback {
    final /* synthetic */ CandyLiveClient this$0;

    CandyLiveClient$startOffline$o$1(CandyLiveClient $receiver) {
        this.this$0 = $receiver;
    }

    @Override // com.candy.assistant.OfflineCandy.Callback
    public void onStatus(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.this$0.listener.onStatus(text, true);
    }

    @Override // com.candy.assistant.OfflineCandy.Callback
    public void onUser(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.this$0.listener.onUserTranscript(text);
        if (SleepCommand.INSTANCE.matches(text)) {
            this.this$0.handleSleepCommand(text);
        }
    }

    @Override // com.candy.assistant.OfflineCandy.Callback
    public void onCandy(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.this$0.listener.onCandyTranscript(text);
    }

    @Override // com.candy.assistant.OfflineCandy.Callback
    public void onBackOnline() {
        OfflineCandy old = this.this$0.offline;
        this.this$0.offline = null;
        if (old != null) {
            old.stop();
        }
        if (this.this$0.userWantsRunning) {
            this.this$0.listener.onStatus("Internet wapas aa gaya, Gemini par ja rahi hu…", false);
            this.this$0.reconnectAttempt = 0;
            try {
                ScheduledExecutorService scheduledExecutorService = this.this$0.reconnectExecutor;
                final CandyLiveClient candyLiveClient = this.this$0;
                scheduledExecutorService.execute(new Runnable() { // from class: com.candy.assistant.CandyLiveClient$startOffline$o$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        CandyLiveClient$startOffline$o$1.onBackOnline$lambda$0(candyLiveClient);
                    }
                });
            } catch (Exception e) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBackOnline$lambda$0(CandyLiveClient this$0) {
        if (this$0.userWantsRunning) {
            this$0.connectNow();
        }
    }

    @Override // com.candy.assistant.OfflineCandy.Callback
    public void onStopRequested() {
        this.this$0.stop();
        this.this$0.listener.onStopped();
    }

    @Override // com.candy.assistant.OfflineCandy.Callback
    public void onFailed(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.this$0.offline = null;
        this.this$0.fatalStop(message);
    }
}

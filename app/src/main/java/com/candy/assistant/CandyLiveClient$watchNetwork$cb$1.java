package com.candy.assistant;

import android.net.ConnectivityManager;
import android.net.Network;
import android.os.SystemClock;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CandyLiveClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/candy/assistant/CandyLiveClient$watchNetwork$cb$1", "Landroid/net/ConnectivityManager$NetworkCallback;", "onAvailable", "", "network", "Landroid/net/Network;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyLiveClient$watchNetwork$cb$1 extends ConnectivityManager.NetworkCallback {
    final /* synthetic */ long $startedAt;
    final /* synthetic */ CandyLiveClient this$0;

    CandyLiveClient$watchNetwork$cb$1(long $startedAt, CandyLiveClient $receiver) {
        this.$startedAt = $startedAt;
        this.this$0 = $receiver;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        Intrinsics.checkNotNullParameter(network, "network");
        if (SystemClock.elapsedRealtime() - this.$startedAt >= AssistantStateMachine.QUIET_MS && this.this$0.userWantsRunning && !this.this$0.ready && this.this$0.offline == null && this.this$0.reconnectAttempt >= 1) {
            this.this$0.reconnectAttempt = 0;
            this.this$0.reconnectScheduled = false;
            ScheduledFuture scheduledFuture = this.this$0.reconnectTask;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            try {
                ScheduledExecutorService scheduledExecutorService = this.this$0.reconnectExecutor;
                final CandyLiveClient candyLiveClient = this.this$0;
                scheduledExecutorService.execute(new Runnable() { // from class: com.candy.assistant.CandyLiveClient$watchNetwork$cb$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        CandyLiveClient$watchNetwork$cb$1.onAvailable$lambda$0(candyLiveClient);
                    }
                });
            } catch (Exception e) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAvailable$lambda$0(CandyLiveClient this$0) {
        if (!this$0.userWantsRunning || this$0.ready) {
            return;
        }
        this$0.connectNow();
    }
}

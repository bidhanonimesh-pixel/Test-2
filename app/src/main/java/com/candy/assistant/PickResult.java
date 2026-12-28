package com.candy.assistant;

import android.net.Uri;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;

/* JADX INFO: compiled from: PickMediaActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/candy/assistant/PickResult;", "", "<init>", "()V", "latch", "Ljava/util/concurrent/CountDownLatch;", "getLatch", "()Ljava/util/concurrent/CountDownLatch;", "setLatch", "(Ljava/util/concurrent/CountDownLatch;)V", "uri", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "setUri", "(Landroid/net/Uri;)V", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class PickResult {
    public static final PickResult INSTANCE = new PickResult();
    private static volatile CountDownLatch latch;
    private static volatile Uri uri;

    private PickResult() {
    }

    public final CountDownLatch getLatch() {
        return latch;
    }

    public final void setLatch(CountDownLatch countDownLatch) {
        latch = countDownLatch;
    }

    public final Uri getUri() {
        return uri;
    }

    public final void setUri(Uri uri2) {
        uri = uri2;
    }
}

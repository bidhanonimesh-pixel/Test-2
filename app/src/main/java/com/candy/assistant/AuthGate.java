package com.candy.assistant;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: AuthGate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0010\u001a\u00020\u000bJ\u0016\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/candy/assistant/AuthGate;", "", "<init>", "()V", "REQUIRE_AUTH", "", "WINDOW_MS", "", "validUntil", "pending", "Lkotlin/Function1;", "", "getPending$app_debug", "()Lkotlin/jvm/functions/Function1;", "setPending$app_debug", "(Lkotlin/jvm/functions/Function1;)V", "reset", "require", "ctx", "Landroid/content/Context;", "reason", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class AuthGate {
    public static final AuthGate INSTANCE = new AuthGate();
    public static final boolean REQUIRE_AUTH = false;
    public static final long WINDOW_MS = 300000;
    private static volatile Function1<? super Boolean, Unit> pending;
    private static volatile long validUntil;

    private AuthGate() {
    }

    public final Function1<Boolean, Unit> getPending$app_debug() {
        return (Function1<Boolean, Unit>) pending;
    }

    public final void setPending$app_debug(Function1<? super Boolean, Unit> function1) {
        pending = function1;
    }

    public final void reset() {
        validUntil = 0L;
    }

    public final boolean require(Context ctx, String reason) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return true;
    }

    private static final Unit require$lambda$0(Ref.BooleanRef $ok, CountDownLatch $latch, boolean r) {
        $ok.element = r;
        $latch.countDown();
        return Unit.INSTANCE;
    }
}

package com.candy.assistant;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: compiled from: CandyAssistService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0007H\u0002¨\u0006\n"}, d2 = {"Lcom/candy/assistant/CandyAssistLauncher;", "", "<init>", "()V", "launch", "", "ctx", "Landroid/content/Context;", "openApp", AssistantState.OWNER_APP, "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyAssistLauncher {
    public static final CandyAssistLauncher INSTANCE = new CandyAssistLauncher();

    private CandyAssistLauncher() {
    }

    public final void launch(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        final Context app = ctx.getApplicationContext();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.candy.assistant.CandyAssistLauncher$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                try {
                CandyAssistLauncher.launch$lambda$0(app);
                            } catch (Exception _e) {
                    throw (_e instanceof RuntimeException) ? (RuntimeException) _e : new RuntimeException(_e);
                }
            }
        }, 150L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launch$lambda$0(Context $app) throws JSONException {
        boolean started = false;
        CandyInPlaceSession candyInPlaceSession = CandyInPlaceSession.INSTANCE;
        Intrinsics.checkNotNull($app);
        if (candyInPlaceSession.enabled($app)) {
            try {
                started = CandyInPlaceSession.INSTANCE.start($app, "", StartSource.USER_ASSIST);
            } catch (Throwable th) {
                try {
                    CandyInPlaceSession.stop$default(CandyInPlaceSession.INSTANCE, null, 1, null);
                } catch (Throwable th2) {
                }
            }
        }
        if (!started) {
            INSTANCE.openApp($app);
        }
    }

    private final void openApp(Context app) {
        try {
            app.startActivity(AssistantState.INSTANCE.stampWakeIntent(app, new Intent(app, (Class<?>) MainActivity.class), StartSource.USER_ASSIST).addFlags(872415232));
        } catch (Exception e) {
        }
    }
}

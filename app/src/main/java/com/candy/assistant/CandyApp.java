package com.candy.assistant;

import android.app.Application;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CandyApp.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/candy/assistant/CandyApp;", "Landroid/app/Application;", "<init>", "()V", "onCreate", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyApp extends Application {
    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        try {
            AssistantState.INSTANCE.init(this);
        } catch (Throwable th) {
            Unit unit = Unit.INSTANCE;
        }
        try {
            LicenseManager.refreshAsync$default(LicenseManager.INSTANCE, this, false, null, 6, null);
        } catch (Throwable th2) {
        }
        try {
            CandyGuard.INSTANCE.restore(this);
        } catch (Throwable th3) {
        }
        try {
            BrainRegistry.INSTANCE.init(this);
        } catch (Throwable th4) {
        }
        try {
            BrainScheduler.INSTANCE.restoreAll(this);
        } catch (Throwable th5) {
        }
        try {
            BrainLife.INSTANCE.startWatching(this);
        } catch (Throwable th6) {
        }
        try {
            MemoryDigest.INSTANCE.catchUp(this);
        } catch (Throwable th7) {
        }
        try {
            CandyNudges.INSTANCE.sync(this);
        } catch (Throwable th8) {
        }
        try {
            AccessibilityHealth.INSTANCE.init(this);
        } catch (Throwable th9) {
        }
        final Thread.UncaughtExceptionHandler prev = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.candy.assistant.CandyApp$$ExternalSyntheticLambda0
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th10) {
                CandyApp.onCreate$lambda$0(CandyApp.this, prev, thread, th10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(CandyApp this$0, Thread.UncaughtExceptionHandler $prev, Thread t, Throwable e) {
        try {
            StringWriter sw = new StringWriter();
            e.printStackTrace(new PrintWriter(sw));
            String txt = "Thread: " + t.getName() + "\nTime: " + new Date() + "\n\n" + sw;
            CrashLog.INSTANCE.record(this$0, StringsKt.take(txt, 12000));
        } catch (Throwable th) {
        }
        if ($prev != null) {
            $prev.uncaughtException(t, e);
        }
    }
}

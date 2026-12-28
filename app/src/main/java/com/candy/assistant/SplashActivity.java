package com.candy.assistant;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SplashActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u000eH\u0002J\b\u0010\u0012\u001a\u00020\u000eH\u0014J\b\u0010\u0013\u001a\u00020\u000eH\u0014J\b\u0010\u0014\u001a\u00020\u000eH\u0014J\b\u0010\u0015\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/candy/assistant/SplashActivity;", "Landroid/app/Activity;", "<init>", "()V", "splashView", "Lcom/candy/assistant/SplashView;", "ui", "Landroid/os/Handler;", "timelineDone", "", "isResumed", "launched", "holdForCrash", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "showCrashIfAny", "onDestroy", "onResume", "onPause", "openNextIfReady", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class SplashActivity extends Activity {
    public static final String EXTRA_FROM_SPLASH = "candy_from_splash";
    private boolean holdForCrash;
    private boolean isResumed;
    private boolean launched;
    private SplashView splashView;
    private boolean timelineDone;
    private final Handler ui = new Handler(Looper.getMainLooper());

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.splashView = new SplashView(this);
        SplashView splashView = this.splashView;
        SplashView splashView2 = null;
        if (splashView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("splashView");
            splashView = null;
        }
        splashView.setOnFinished(new Function0() { // from class: com.candy.assistant.SplashActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SplashActivity.onCreate$lambda$0(SplashActivity.this);
            }
        });
        FrameLayout root = new FrameLayout(this);
        SplashView splashView3 = this.splashView;
        if (splashView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("splashView");
        } else {
            splashView2 = splashView3;
        }
        root.addView(splashView2, new FrameLayout.LayoutParams(-1, -1));
        setContentView(root);
        showCrashIfAny();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(SplashActivity this$0) {
        this$0.timelineDone = true;
        this$0.openNextIfReady();
        return Unit.INSTANCE;
    }

    private final void showCrashIfAny() {
        final String txt = CrashLog.INSTANCE.pending(this);
        if (txt == null) {
            return;
        }
        this.holdForCrash = true;
        try {
            TextView $this$showCrashIfAny_u24lambda_u241 = new TextView(this);
            $this$showCrashIfAny_u24lambda_u241.setText(txt);
            $this$showCrashIfAny_u24lambda_u241.setTextSize(11.0f);
            $this$showCrashIfAny_u24lambda_u241.setTextIsSelectable(true);
            $this$showCrashIfAny_u24lambda_u241.setPadding(40, 20, 40, 20);
            ScrollView $this$showCrashIfAny_u24lambda_u242 = new ScrollView(this);
            $this$showCrashIfAny_u24lambda_u242.addView($this$showCrashIfAny_u24lambda_u241);
            new AlertDialog.Builder(this).setTitle("Pichhli baar app crash hui").setView($this$showCrashIfAny_u24lambda_u242).setPositiveButton("Copy", new DialogInterface.OnClickListener() { // from class: com.candy.assistant.SplashActivity$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    SplashActivity.showCrashIfAny$lambda$3(SplashActivity.this, txt, dialogInterface, i);
                }
            }).setNegativeButton("Aage badho", (DialogInterface.OnClickListener) null).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.candy.assistant.SplashActivity$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    SplashActivity.showCrashIfAny$lambda$4(SplashActivity.this, dialogInterface);
                }
            }).show();
        } catch (Throwable th) {
            this.holdForCrash = false;
            CrashLog.INSTANCE.clear(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCrashIfAny$lambda$3(SplashActivity this$0, String $txt, DialogInterface dialogInterface, int i) {
        try {
            Object systemService = this$0.getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("Candy crash", $txt));
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCrashIfAny$lambda$4(SplashActivity this$0, DialogInterface it) {
        CrashLog.INSTANCE.clear(this$0);
        this$0.holdForCrash = false;
        this$0.openNextIfReady();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        this.ui.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.isResumed = true;
        SplashView splashView = this.splashView;
        if (splashView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("splashView");
            splashView = null;
        }
        splashView.invalidate();
        openNextIfReady();
    }

    @Override // android.app.Activity
    protected void onPause() {
        this.isResumed = false;
        super.onPause();
    }

    private final void openNextIfReady() {
        Bundle it;
        if (!this.timelineDone || !this.isResumed || this.launched || isFinishing() || this.holdForCrash) {
            return;
        }
        this.launched = true;
        Intent next = new Intent(this, (Class<?>) MainActivity.class);
        Intent intent = getIntent();
        if (intent != null && (it = intent.getExtras()) != null) {
            next.putExtras(it);
        }
        next.putExtra(EXTRA_FROM_SPLASH, true);
        startActivity(next);
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        finish();
    }
}

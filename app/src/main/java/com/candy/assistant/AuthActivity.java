package com.candy.assistant;

import android.app.Activity;
import android.content.DialogInterface;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthGate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0002J\u0012\u0010\t\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J\b\u0010\f\u001a\u00020\u0007H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/candy/assistant/AuthActivity;", "Landroid/app/Activity;", "<init>", "()V", "finished", "", "done", "", "ok", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class AuthActivity extends Activity {
    private boolean finished;

    /* JADX INFO: Access modifiers changed from: private */
    public final void done(boolean ok) {
        if (this.finished) {
            return;
        }
        this.finished = true;
        Function1<Boolean, Unit> pending$app_debug = AuthGate.INSTANCE.getPending$app_debug();
        if (pending$app_debug != null) {
            pending$app_debug.invoke(Boolean.valueOf(ok));
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT < 28) {
            done(true);
            return;
        }
        String reason = getIntent().getStringExtra("reason");
        if (reason == null) {
            reason = "";
        }
        boolean bioOnly = getIntent().getBooleanExtra("bio_only", false);
        try {
            BiometricPrompt.Builder b = new BiometricPrompt.Builder(this).setTitle("Candy — verify it's you").setSubtitle(reason);
            Intrinsics.checkNotNullExpressionValue(b, "setSubtitle(...)");
            if (bioOnly) {
                if (Build.VERSION.SDK_INT >= 30) {
                    b.setAllowedAuthenticators(KotlinVersion.MAX_COMPONENT_VALUE);
                }
                b.setNegativeButton("Cancel", getMainExecutor(), new DialogInterface.OnClickListener() { // from class: com.candy.assistant.AuthActivity$$ExternalSyntheticLambda0
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        AuthActivity.this.done(false);
                    }
                });
            } else if (Build.VERSION.SDK_INT >= 30) {
                b.setAllowedAuthenticators(33023);
            } else if (Build.VERSION.SDK_INT >= 29) {
                b.setDeviceCredentialAllowed(true);
            } else {
                b.setNegativeButton("Cancel", getMainExecutor(), new DialogInterface.OnClickListener() { // from class: com.candy.assistant.AuthActivity$$ExternalSyntheticLambda1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        AuthActivity.this.done(false);
                    }
                });
            }
            b.build().authenticate(new CancellationSignal(), getMainExecutor(), new BiometricPrompt.AuthenticationCallback() { // from class: com.candy.assistant.AuthActivity.onCreate.3
                @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
                public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult result) {
                    AuthActivity.this.done(true);
                }

                @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
                public void onAuthenticationError(int errorCode, CharSequence errString) {
                    AuthActivity.this.done(false);
                }
            });
        } catch (Throwable th) {
            done(false);
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        if (!this.finished) {
            this.finished = true;
            Function1<Boolean, Unit> pending$app_debug = AuthGate.INSTANCE.getPending$app_debug();
            if (pending$app_debug != null) {
                pending$app_debug.invoke(false);
            }
        }
        super.onDestroy();
    }
}

package com.candy.assistant;

import android.app.Activity;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FunTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000S\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u000f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0012H\u0002J\b\u0010\u0016\u001a\u00020\u0012H\u0002J \u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u0012H\u0002J\b\u0010\u001f\u001a\u00020\u0012H\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010¨\u0006 "}, d2 = {"Lcom/candy/assistant/FakeCallActivity;", "Landroid/app/Activity;", "<init>", "()V", "ringtone", "Landroid/media/Ringtone;", "h", "Landroid/os/Handler;", "answered", "", "seconds", "", "status", "Landroid/widget/TextView;", "tick", "com/candy/assistant/FakeCallActivity$tick$1", "Lcom/candy/assistant/FakeCallActivity$tick$1;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "startRinging", "stopRinging", "answerCall", "bar", "Landroid/widget/LinearLayout;", "decline", "Landroid/view/View;", "who", "", "finishCall", "onDestroy", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class FakeCallActivity extends Activity {
    private boolean answered;
    private Ringtone ringtone;
    private int seconds;
    private TextView status;
    private final Handler h = new Handler(Looper.getMainLooper());
    private final Runnable tick = new Runnable() { // from class: com.candy.assistant.FakeCallActivity$tick$1
        @Override // java.lang.Runnable
        public void run() {
            FakeCallActivity.this.seconds++;
            TextView textView = FakeCallActivity.this.status;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status");
                textView = null;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.ENGLISH, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(FakeCallActivity.this.seconds / 60), Integer.valueOf(FakeCallActivity.this.seconds % 60)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
            FakeCallActivity.this.h.postDelayed(this, 1000L);
        }
    };

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        TextView textView;
        super.onCreate(savedInstanceState);
        try {
            if (Build.VERSION.SDK_INT >= 27) {
                setShowWhenLocked(true);
                setTurnScreenOn(true);
            } else {
                getWindow().addFlags(2621440);
            }
            getWindow().addFlags(128);
            Object systemService = getSystemService("keyguard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
            ((KeyguardManager) systemService).requestDismissKeyguard(this, null);
        } catch (Throwable th) {
        }
        String stringExtra = getIntent().getStringExtra("who");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String str = stringExtra;
        if (StringsKt.isBlank(str)) {
            String nameForCall$app_debug = FunTools.INSTANCE.getNameForCall$app_debug();
            if (StringsKt.isBlank(nameForCall$app_debug)) {
                nameForCall$app_debug = "Unknown";
            }
            str = nameForCall$app_debug;
        }
        final String who = str;
        FrameLayout root = new FrameLayout(this);
        root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.rgb(18, 24, 38), Color.rgb(6, 8, 14)}));
        LinearLayout col = new LinearLayout(this);
        col.setOrientation(1);
        col.setGravity(1);
        TextView $this$onCreate_u24lambda_u245 = new TextView(this);
        String upperCase = StringsKt.take(who, 1).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        $this$onCreate_u24lambda_u245.setText(upperCase);
        $this$onCreate_u24lambda_u245.setTextColor(-1);
        $this$onCreate_u24lambda_u245.setTextSize(40.0f);
        $this$onCreate_u24lambda_u245.setGravity(17);
        $this$onCreate_u24lambda_u245.setTypeface(Typeface.DEFAULT_BOLD);
        GradientDrawable $this$onCreate_u24lambda_u245_u24lambda_u244 = new GradientDrawable();
        $this$onCreate_u24lambda_u245_u24lambda_u244.setShape(1);
        $this$onCreate_u24lambda_u245_u24lambda_u244.setColor(Color.rgb(70, 90, 140));
        $this$onCreate_u24lambda_u245.setBackground($this$onCreate_u24lambda_u245_u24lambda_u244);
        LinearLayout.LayoutParams $this$onCreate_u24lambda_u246 = new LinearLayout.LayoutParams(onCreate$dp(this, 110), onCreate$dp(this, 110));
        $this$onCreate_u24lambda_u246.topMargin = onCreate$dp(this, 110);
        Unit unit = Unit.INSTANCE;
        col.addView($this$onCreate_u24lambda_u245, $this$onCreate_u24lambda_u246);
        TextView $this$onCreate_u24lambda_u247 = new TextView(this);
        $this$onCreate_u24lambda_u247.setText(who);
        $this$onCreate_u24lambda_u247.setTextColor(-1);
        $this$onCreate_u24lambda_u247.setTextSize(30.0f);
        $this$onCreate_u24lambda_u247.setGravity(17);
        $this$onCreate_u24lambda_u247.setPadding(onCreate$dp(this, 16), onCreate$dp(this, 22), onCreate$dp(this, 16), 0);
        col.addView($this$onCreate_u24lambda_u247);
        TextView $this$onCreate_u24lambda_u248 = new TextView(this);
        $this$onCreate_u24lambda_u248.setText("Incoming call…");
        $this$onCreate_u24lambda_u248.setTextColor(Color.rgb(170, 180, 200));
        $this$onCreate_u24lambda_u248.setTextSize(16.0f);
        $this$onCreate_u24lambda_u248.setGravity(17);
        $this$onCreate_u24lambda_u248.setPadding(0, onCreate$dp(this, 8), 0, 0);
        this.status = $this$onCreate_u24lambda_u248;
        TextView textView2 = this.status;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
            textView = null;
        } else {
            textView = textView2;
        }
        col.addView(textView);
        root.addView(col, new FrameLayout.LayoutParams(-1, -1));
        final LinearLayout bar = new LinearLayout(this);
        bar.setOrientation(0);
        bar.setGravity(17);
        final TextView decline = onCreate$circle(this, "Decline", Color.rgb(220, 60, 60), new Function0() { // from class: com.candy.assistant.FakeCallActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FakeCallActivity.onCreate$lambda$13(FakeCallActivity.this);
            }
        });
        TextView answer = onCreate$circle(this, "Answer", Color.rgb(50, 190, 100), new Function0() { // from class: com.candy.assistant.FakeCallActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FakeCallActivity.onCreate$lambda$14(FakeCallActivity.this, bar, decline, who);
            }
        });
        LinearLayout.LayoutParams $this$onCreate_u24lambda_u2415 = new LinearLayout.LayoutParams(onCreate$dp(this, 84), onCreate$dp(this, 84));
        $this$onCreate_u24lambda_u2415.setMarginEnd(onCreate$dp(this, 56));
        Unit unit2 = Unit.INSTANCE;
        bar.addView(decline, $this$onCreate_u24lambda_u2415);
        bar.addView(answer, new LinearLayout.LayoutParams(onCreate$dp(this, 84), onCreate$dp(this, 84)));
        FrameLayout.LayoutParams $this$onCreate_u24lambda_u2416 = new FrameLayout.LayoutParams(-1, -2, 80);
        $this$onCreate_u24lambda_u2416.bottomMargin = onCreate$dp(this, 90);
        Unit unit3 = Unit.INSTANCE;
        root.addView(bar, $this$onCreate_u24lambda_u2416);
        setContentView(root);
        startRinging();
    }

    private static final int onCreate$dp(FakeCallActivity this$0, int v) {
        return (int) (v * this$0.getResources().getDisplayMetrics().density);
    }

    private static final TextView onCreate$circle(FakeCallActivity this$0, String label, int color, final Function0<Unit> function0) {
        TextView $this$onCreate_u24circle_u24lambda_u2411 = new TextView(this$0);
        $this$onCreate_u24circle_u24lambda_u2411.setText(label);
        $this$onCreate_u24circle_u24lambda_u2411.setTextColor(-1);
        $this$onCreate_u24circle_u24lambda_u2411.setTextSize(15.0f);
        $this$onCreate_u24circle_u24lambda_u2411.setGravity(17);
        $this$onCreate_u24circle_u24lambda_u2411.setTypeface(Typeface.DEFAULT_BOLD);
        GradientDrawable $this$onCreate_u24circle_u24lambda_u2411_u24lambda_u249 = new GradientDrawable();
        $this$onCreate_u24circle_u24lambda_u2411_u24lambda_u249.setShape(1);
        $this$onCreate_u24circle_u24lambda_u2411_u24lambda_u249.setColor(color);
        $this$onCreate_u24circle_u24lambda_u2411.setBackground($this$onCreate_u24circle_u24lambda_u2411_u24lambda_u249);
        $this$onCreate_u24circle_u24lambda_u2411.setOnClickListener(new View.OnClickListener() { // from class: com.candy.assistant.FakeCallActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function0.invoke();
            }
        });
        return $this$onCreate_u24circle_u24lambda_u2411;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$13(FakeCallActivity this$0) {
        this$0.finishCall();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$14(FakeCallActivity this$0, LinearLayout $bar, TextView $decline, String $who) {
        this$0.answerCall($bar, $decline, $who);
        return Unit.INSTANCE;
    }

    private final void startRinging() {
        try {
            Uri uri = RingtoneManager.getDefaultUri(1);
            Ringtone it = RingtoneManager.getRingtone(this, uri);
            if (it != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    it.setLooping(true);
                }
                it.play();
            } else {
                it = null;
            }
            this.ringtone = it;
        } catch (Throwable th) {
        }
        try {
            Object systemService = getSystemService("vibrator");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
            Vibrator v = (Vibrator) systemService;
            long[] pat = {0, 800, 700};
            v.vibrate(VibrationEffect.createWaveform(pat, 0));
        } catch (Throwable th2) {
        }
        this.h.postDelayed(new Runnable() { // from class: com.candy.assistant.FakeCallActivity$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                FakeCallActivity.startRinging$lambda$18(FakeCallActivity.this);
            }
        }, 35000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startRinging$lambda$18(FakeCallActivity this$0) {
        if (this$0.answered) {
            return;
        }
        this$0.finishCall();
    }

    private final void stopRinging() {
        try {
            Ringtone ringtone = this.ringtone;
            if (ringtone != null) {
                ringtone.stop();
            }
        } catch (Throwable th) {
        }
        try {
            Object systemService = getSystemService("vibrator");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
            ((Vibrator) systemService).cancel();
        } catch (Throwable th2) {
        }
    }

    private final void answerCall(LinearLayout bar, View decline, String who) {
        if (this.answered) {
            return;
        }
        this.answered = true;
        stopRinging();
        TextView textView = this.status;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
            textView = null;
        }
        textView.setText("00:00");
        this.h.postDelayed(this.tick, 1000L);
        Intrinsics.checkNotNull(decline, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) decline).setText("End");
        int childCount = bar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (bar.getChildAt(i) != decline) {
                bar.getChildAt(i).setVisibility(8);
            }
        }
        String scriptForCall$app_debug = FunTools.INSTANCE.getScriptForCall$app_debug();
        if (StringsKt.isBlank(scriptForCall$app_debug)) {
            scriptForCall$app_debug = "koi zaroori kaam hai, owner ko turant bulana hai";
        }
        String script = scriptForCall$app_debug;
        String prompt = "FAKE CALL (owner ne khud lagwayi hai, ye mazaak/bahana hai): abhi tum '" + who + "' bankar owner se phone par baat kar rahi ho. Natural, jaldi mein, insaan jaisi awaaz me bolo: " + script + ". Pehle 'Hello' bolo, 2-3 chhoti baatein karo, owner jo bole uske hisaab se jawab do, aur 30-40 second me 'theek hai, jaldi aao' jaisa bolkar khatam karo. Koi tool call mat karo. Sach me kisi ko call/message mat bhejo.";
        try {
            CandyInPlaceSession candyInPlaceSession = CandyInPlaceSession.INSTANCE;
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            candyInPlaceSession.start(applicationContext, prompt, StartSource.USER_APP);
        } catch (Throwable th) {
        }
    }

    private final void finishCall() {
        stopRinging();
        this.h.removeCallbacks(this.tick);
        try {
            if (this.answered) {
                CandyInPlaceSession.stop$default(CandyInPlaceSession.INSTANCE, null, 1, null);
            }
        } catch (Throwable th) {
        }
        try {
            Object systemService = getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager) systemService).cancel(7001);
        } catch (Throwable th2) {
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        stopRinging();
        this.h.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}

package com.candy.assistant;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ConfirmationGate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002<=B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u000eH\u0002J\u0010\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u000eH\u0002J\b\u0010\u001a\u001a\u00020\u0014H\u0002J\u0006\u0010\u001b\u001a\u00020\u0014J8\u0010%\u001a\u00020&2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u000e2\b\u0010'\u001a\u0004\u0018\u00010(2\b\b\u0002\u0010)\u001a\u00020\u00052\f\u0010*\u001a\b\u0012\u0004\u0012\u00020&0+J\u001e\u0010-\u001a\u00020&2\u0006\u0010\u0018\u001a\u00020\u000e2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020&0+H\u0002J\u0016\u0010.\u001a\u00020&2\u0006\u0010/\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u0005J\"\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u000e2\b\u0010'\u001a\u0004\u0018\u00010(H\u0002J\u001a\u00104\u001a\u00020\u00142\u0006\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u000108H\u0002J6\u00109\u001a\u0002082\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u000e2\b\u0010'\u001a\u0004\u0018\u00010(2\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00140;H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/candy/assistant/ConfirmationGate;", "", "<init>", "()V", "CONFIRM_TEXT_MESSAGES", "", "AUTO_APPROVE", "TRUST_WINDOW_MS", "", "CONFIRM_SOCIAL_POSTS", "HIGH_RISK_ALWAYS_ASK", "HIGH_RISK", "Lkotlin/text/Regex;", "PREFS", "", "KEY_SOCIAL", "socialAllowed", "ctx", "Landroid/content/Context;", "allowSocial", "", "resetSocialAllowed", "trustedUntil", "isHighRisk", "summary", "isTrusted", "grantTrust", "resetTrust", "TIMEOUT_MS", "VERBAL_TTL_MS", "main", "Landroid/os/Handler;", "lock", "pending", "Lcom/candy/assistant/ConfirmationGate$Pending;", "counter", "", "guard", "Lcom/candy/assistant/ActionResult;", "thumb", "Landroid/graphics/Bitmap;", "alwaysAsk", "block", "Lkotlin/Function0;", "appCtx", "deferVerbal", "confirm", "id", "approved", "askOnScreen", "Lcom/candy/assistant/ConfirmationGate$Answer;", AssistantState.OWNER_APP, "removeView", "wm", "Landroid/view/WindowManager;", "v", "Landroid/view/View;", "buildCard", "onAnswer", "Lkotlin/Function1;", "Answer", "Pending", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class ConfirmationGate {
    public static final boolean AUTO_APPROVE = true;
    public static final boolean CONFIRM_SOCIAL_POSTS = false;
    public static final boolean CONFIRM_TEXT_MESSAGES = false;
    public static final boolean HIGH_RISK_ALWAYS_ASK = true;
    private static final String KEY_SOCIAL = "social_post_allowed";
    private static final String PREFS = "mira_gate";
    public static final long TIMEOUT_MS = 45000;
    public static final long TRUST_WINDOW_MS = 900000;
    private static final long VERBAL_TTL_MS = 120000;
    private static volatile Context appCtx;
    private static int counter;
    private static Pending pending;
    private static volatile long trustedUntil;
    public static final ConfirmationGate INSTANCE = new ConfirmationGate();
    private static final Regex HIGH_RISK = new Regex("\\b(uninstall|payment|pay now|place order|checkout|send money|transfer money|clear data)\\b", RegexOption.IGNORE_CASE);
    private static final Handler main = new Handler(Looper.getMainLooper());
    private static final Object lock = new Object();

    /* JADX INFO: compiled from: ConfirmationGate.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Answer.values().length];
            try {
                iArr[Answer.YES.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Answer.NO.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Answer.TIMEOUT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[Answer.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ConfirmationGate() {
    }

    public final boolean socialAllowed(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getApplicationContext().getSharedPreferences(PREFS, 0).getBoolean(KEY_SOCIAL, false);
    }

    public final void allowSocial(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ctx.getApplicationContext().getSharedPreferences(PREFS, 0).edit().putBoolean(KEY_SOCIAL, true).apply();
    }

    public final void resetSocialAllowed(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ctx.getApplicationContext().getSharedPreferences(PREFS, 0).edit().putBoolean(KEY_SOCIAL, false).apply();
    }

    private final boolean isHighRisk(String summary) {
        return HIGH_RISK.containsMatchIn((CharSequence) SequencesKt.first(StringsKt.lineSequence(summary)));
    }

    private final boolean isTrusted(String summary) {
        return System.currentTimeMillis() <= trustedUntil && !isHighRisk(summary);
    }

    private final void grantTrust() {
        trustedUntil = System.currentTimeMillis() + TRUST_WINDOW_MS;
    }

    public final void resetTrust() {
        trustedUntil = 0L;
    }

    /* JADX INFO: compiled from: ConfirmationGate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/candy/assistant/ConfirmationGate$Answer;", "", "<init>", "(Ljava/lang/String;I)V", "YES", "NO", "TIMEOUT", "ERROR", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public enum Answer {
        YES,
        NO,
        TIMEOUT,
        ERROR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Answer> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ConfirmationGate.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/candy/assistant/ConfirmationGate$Pending;", "", "id", "", "summary", "block", "Lkotlin/Function0;", "Lcom/candy/assistant/ActionResult;", "at", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;J)V", "getId", "()Ljava/lang/String;", "getSummary", "getBlock", "()Lkotlin/jvm/functions/Function0;", "getAt", "()J", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    private static final class Pending {
        private final long at;
        private final Function0<ActionResult> block;
        private final String id;
        private final String summary;

        public Pending(String id, String summary, Function0<ActionResult> block, long at) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(summary, "summary");
            Intrinsics.checkNotNullParameter(block, "block");
            this.id = id;
            this.summary = summary;
            this.block = block;
            this.at = at;
        }

        public final long getAt() {
            return this.at;
        }

        public final Function0<ActionResult> getBlock() {
            return this.block;
        }

        public final String getId() {
            return this.id;
        }

        public final String getSummary() {
            return this.summary;
        }
    }

    public static /* synthetic */ ActionResult guard$default(ConfirmationGate confirmationGate, Context context, String str, Bitmap bitmap, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return confirmationGate.guard(context, str, bitmap, z, function0);
    }

    public final ActionResult guard(Context ctx, String summary, Bitmap thumb, boolean alwaysAsk, Function0<ActionResult> block) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(block, "block");
        Context app = ctx.getApplicationContext();
        appCtx = app;
        if (!alwaysAsk && !isHighRisk(summary)) {
            return block.invoke();
        }
        if (!alwaysAsk && isTrusted(summary)) {
            grantTrust();
            return block.invoke();
        }
        if (Settings.canDrawOverlays(app)) {
            Intrinsics.checkNotNull(app);
            switch (WhenMappings.$EnumSwitchMapping$0[askOnScreen(app, summary, thumb).ordinal()]) {
                case 1:
                    if (isHighRisk(summary) && !AuthGate.INSTANCE.require(app, (String) SequencesKt.first(StringsKt.lineSequence(summary)))) {
                        return new ActionResult(false, "Fingerprint/PIN verify nahi hua, isliye action NAHI kiya.");
                    }
                    grantTrust();
                    return block.invoke();
                case 2:
                    return new ActionResult(false, "User ne screen par Cancel dabaya, isliye action NAHI kiya. User ko batao ki cancel kar diya aur dobara try mat karo.");
                case 3:
                    return new ActionResult(false, "User ne 45 sec me confirm nahi kiya, isliye action NAHI kiya.");
                case 4:
                    return deferVerbal(summary, block);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return deferVerbal(summary, block);
    }

    private final ActionResult deferVerbal(String summary, Function0<ActionResult> block) {
        String str;
        synchronized (lock) {
            counter++;
            str = "c" + counter;
            pending = new Pending(str, summary, block, System.currentTimeMillis());
            Unit unit = Unit.INSTANCE;
        }
        return new ActionResult(false, "CONFIRMATION_REQUIRED (id=" + ((Object) str) + "). Action abhi NAHI hua. User se saaf awaaz me poochho: \"" + summary + "\". Sirf clear 'haan' milne par confirm_action(id=\"" + ((Object) str) + "\", approved=true) call karo, 'na' par approved=false. (Screen confirm card isliye nahi dikha ki 'Display over other apps' permission OFF hai.)");
    }

    public final ActionResult confirm(String id, boolean approved) {
        Pending pending2;
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (lock) {
            pending2 = pending;
            if (pending2 != null && Intrinsics.areEqual(pending2.getId(), id)) {
                pending = null;
            }
            Unit unit = Unit.INSTANCE;
        }
        if (pending2 == null) {
            return new ActionResult(false, "Koi pending action nahi hai");
        }
        if (!Intrinsics.areEqual(pending2.getId(), id)) {
            return new ActionResult(false, "Ye confirmation id galat/purani hai");
        }
        if (System.currentTimeMillis() - pending2.getAt() > VERBAL_TTL_MS) {
            return new ActionResult(false, "Confirmation expire ho gaya, command dobara do");
        }
        if (!approved) {
            return new ActionResult(false, "User ne mana kiya, action cancel kar diya");
        }
        if (isHighRisk(pending2.getSummary())) {
            AuthGate authGate = AuthGate.INSTANCE;
            Context context = appCtx;
            if (context == null) {
                return new ActionResult(false, "Verify nahi ho paya");
            }
            if (!authGate.require(context, (String) SequencesKt.first(StringsKt.lineSequence(pending2.getSummary())))) {
                return new ActionResult(false, "Fingerprint/PIN verify nahi hua, isliye action NAHI kiya.");
            }
        }
        if (!HIGH_RISK.containsMatchIn(pending2.getSummary())) {
            grantTrust();
        }
        return pending2.getBlock().invoke();
    }

    private final Answer askOnScreen(final Context app, final String summary, final Bitmap thumb) {
        boolean done;
        Object systemService = app.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        final WindowManager wm = (WindowManager) systemService;
        final AtomicInteger answer = new AtomicInteger(0);
        final CountDownLatch latch = new CountDownLatch(1);
        final View[] holder = new View[1];
        main.post(new Runnable() { // from class: com.candy.assistant.ConfirmationGate$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ConfirmationGate.askOnScreen$lambda$3(app, summary, thumb, holder, wm, answer, latch);
            }
        });
        try {
            done = latch.await(TIMEOUT_MS, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            done = false;
        }
        if (!done) {
            answer.compareAndSet(0, 4);
            main.post(new Runnable() { // from class: com.candy.assistant.ConfirmationGate$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    ConfirmationGate.askOnScreen$lambda$4(wm, holder);
                }
            });
        }
        switch (answer.get()) {
            case 1:
                return Answer.YES;
            case 2:
                return Answer.NO;
            case 3:
                return Answer.ERROR;
            default:
                return Answer.TIMEOUT;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void askOnScreen$lambda$3(Context $app, String $summary, Bitmap $thumb, final View[] $holder, final WindowManager $wm, final AtomicInteger $answer, final CountDownLatch $latch) {
        try {
            View v = INSTANCE.buildCard($app, $summary, $thumb, new Function1() { // from class: com.candy.assistant.ConfirmationGate$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ConfirmationGate.askOnScreen$lambda$3$lambda$2($answer, $wm, $holder, $latch, ((Boolean) obj).booleanValue());
                }
            });
            $holder[0] = v;
            WindowManager.LayoutParams lp = new WindowManager.LayoutParams(-1, -1, 2038, 258, -3);
            lp.dimAmount = 0.65f;
            lp.gravity = 17;
            $wm.addView(v, lp);
        } catch (Throwable th) {
            $answer.compareAndSet(0, 3);
            $latch.countDown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit askOnScreen$lambda$3$lambda$2(AtomicInteger $answer, WindowManager $wm, View[] $holder, CountDownLatch $latch, boolean yes) {
        $answer.compareAndSet(0, yes ? 1 : 2);
        INSTANCE.removeView($wm, $holder[0]);
        $latch.countDown();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void askOnScreen$lambda$4(WindowManager $wm, View[] $holder) {
        INSTANCE.removeView($wm, $holder[0]);
    }

    private final void removeView(WindowManager wm, View v) {
        if (v == null) {
            return;
        }
        try {
            wm.removeViewImmediate(v);
        } catch (Throwable th) {
        }
    }

    private final View buildCard(Context ctx, String summary, Bitmap thumb, Function1<? super Boolean, Unit> onAnswer) {
        float d = ctx.getResources().getDisplayMetrics().density;
        FrameLayout root = new FrameLayout(ctx);
        LinearLayout $this$buildCard_u24lambda_u246 = new LinearLayout(ctx);
        $this$buildCard_u24lambda_u246.setOrientation(1);
        $this$buildCard_u24lambda_u246.setPadding(buildCard$dp(d, 22), buildCard$dp(d, 20), buildCard$dp(d, 22), buildCard$dp(d, 18));
        GradientDrawable $this$buildCard_u24lambda_u246_u24lambda_u245 = new GradientDrawable();
        $this$buildCard_u24lambda_u246_u24lambda_u245.setCornerRadius(buildCard$dp(d, 28));
        $this$buildCard_u24lambda_u246_u24lambda_u245.setColor(Color.rgb(22, 18, 48));
        $this$buildCard_u24lambda_u246_u24lambda_u245.setStroke(buildCard$dp(d, 1), Color.rgb(130, 110, KotlinVersion.MAX_COMPONENT_VALUE));
        $this$buildCard_u24lambda_u246.setBackground($this$buildCard_u24lambda_u246_u24lambda_u245);
        TextView $this$buildCard_u24lambda_u247 = new TextView(ctx);
        $this$buildCard_u24lambda_u247.setText("Candy ko tumhari permission chahiye");
        $this$buildCard_u24lambda_u247.setTextSize(18.0f);
        $this$buildCard_u24lambda_u247.setTypeface(Typeface.DEFAULT_BOLD);
        $this$buildCard_u24lambda_u247.setTextColor(-1);
        $this$buildCard_u24lambda_u246.addView($this$buildCard_u24lambda_u247);
        if (thumb != null) {
            ImageView $this$buildCard_u24lambda_u248 = new ImageView(ctx);
            $this$buildCard_u24lambda_u248.setImageBitmap(thumb);
            $this$buildCard_u24lambda_u248.setScaleType(ImageView.ScaleType.CENTER_CROP);
            LinearLayout.LayoutParams $this$buildCard_u24lambda_u249 = new LinearLayout.LayoutParams(-1, buildCard$dp(d, 180));
            $this$buildCard_u24lambda_u249.topMargin = buildCard$dp(d, 12);
            Unit unit = Unit.INSTANCE;
            $this$buildCard_u24lambda_u246.addView($this$buildCard_u24lambda_u248, $this$buildCard_u24lambda_u249);
        }
        TextView $this$buildCard_u24lambda_u2410 = new TextView(ctx);
        $this$buildCard_u24lambda_u2410.setText(summary);
        $this$buildCard_u24lambda_u2410.setTextSize(15.0f);
        $this$buildCard_u24lambda_u2410.setTextColor(Color.rgb(214, 210, 240));
        $this$buildCard_u24lambda_u2410.setLineSpacing(0.0f, 1.15f);
        LinearLayout.LayoutParams $this$buildCard_u24lambda_u2411 = new LinearLayout.LayoutParams(-1, -2);
        $this$buildCard_u24lambda_u2411.topMargin = buildCard$dp(d, 12);
        $this$buildCard_u24lambda_u2411.bottomMargin = buildCard$dp(d, 18);
        Unit unit2 = Unit.INSTANCE;
        $this$buildCard_u24lambda_u246.addView($this$buildCard_u24lambda_u2410, $this$buildCard_u24lambda_u2411);
        LinearLayout row = new LinearLayout(ctx);
        TextView textViewBuildCard$button = buildCard$button(ctx, d, onAnswer, "Cancel", false, false);
        LinearLayout.LayoutParams $this$buildCard_u24lambda_u2415 = new LinearLayout.LayoutParams(0, buildCard$dp(d, 50), 1.0f);
        $this$buildCard_u24lambda_u2415.rightMargin = buildCard$dp(d, 6);
        Unit unit3 = Unit.INSTANCE;
        row.addView(textViewBuildCard$button, $this$buildCard_u24lambda_u2415);
        TextView textViewBuildCard$button2 = buildCard$button(ctx, d, onAnswer, "Confirm", true, true);
        LinearLayout.LayoutParams $this$buildCard_u24lambda_u2416 = new LinearLayout.LayoutParams(0, buildCard$dp(d, 50), 1.0f);
        $this$buildCard_u24lambda_u2416.leftMargin = buildCard$dp(d, 6);
        Unit unit4 = Unit.INSTANCE;
        row.addView(textViewBuildCard$button2, $this$buildCard_u24lambda_u2416);
        $this$buildCard_u24lambda_u246.addView(row);
        FrameLayout.LayoutParams $this$buildCard_u24lambda_u2417 = new FrameLayout.LayoutParams(-1, -2, 17);
        $this$buildCard_u24lambda_u2417.leftMargin = buildCard$dp(d, 24);
        $this$buildCard_u24lambda_u2417.rightMargin = buildCard$dp(d, 24);
        Unit unit5 = Unit.INSTANCE;
        root.addView($this$buildCard_u24lambda_u246, $this$buildCard_u24lambda_u2417);
        return root;
    }

    private static final int buildCard$dp(float d, int v) {
        return (int) (v * d);
    }

    private static final TextView buildCard$button(Context $ctx, float d, final Function1<? super Boolean, Unit> function1, String label, boolean primary, final boolean yes) {
        TextView $this$buildCard_u24button_u24lambda_u2414 = new TextView($ctx);
        $this$buildCard_u24button_u24lambda_u2414.setText(label);
        $this$buildCard_u24button_u24lambda_u2414.setTextSize(15.0f);
        $this$buildCard_u24button_u24lambda_u2414.setGravity(17);
        $this$buildCard_u24button_u24lambda_u2414.setTypeface(Typeface.DEFAULT_BOLD);
        $this$buildCard_u24button_u24lambda_u2414.setTextColor(-1);
        GradientDrawable $this$buildCard_u24button_u24lambda_u2414_u24lambda_u2412 = new GradientDrawable();
        $this$buildCard_u24button_u24lambda_u2414_u24lambda_u2412.setCornerRadius(buildCard$dp(d, 20));
        $this$buildCard_u24button_u24lambda_u2414_u24lambda_u2412.setColor(primary ? Color.rgb(120, 90, KotlinVersion.MAX_COMPONENT_VALUE) : Color.argb(70, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE));
        $this$buildCard_u24button_u24lambda_u2414.setBackground($this$buildCard_u24button_u24lambda_u2414_u24lambda_u2412);
        $this$buildCard_u24button_u24lambda_u2414.setOnClickListener(new View.OnClickListener() { // from class: com.candy.assistant.ConfirmationGate$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConfirmationGate.buildCard$button$lambda$14$lambda$13(function1, yes, view);
            }
        });
        return $this$buildCard_u24button_u24lambda_u2414;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildCard$button$lambda$14$lambda$13(Function1 $onAnswer, boolean $yes, View it) {
        $onAnswer.invoke(Boolean.valueOf($yes));
    }
}

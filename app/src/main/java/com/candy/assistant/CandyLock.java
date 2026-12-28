package com.candy.assistant;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: CandyLock.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0014\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0002¢\u0006\u0002\u0010\u0019J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u0005J\u000e\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u0005J\u000e\u0010!\u001a\u00020\"2\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020%J\u0018\u0010&\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u0010\u0010'\u001a\u00020\"2\u0006\u0010$\u001a\u00020%H\u0002J\b\u0010(\u001a\u00020\"H\u0002J\u0016\u0010)\u001a\u00020*2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\u0005J\u001d\u0010,\u001a\n \u0016*\u0004\u0018\u00010-0-2\u0006\u0010.\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010/J\u0006\u00100\u001a\u000201R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/candy/assistant/CandyLock;", "", "<init>", "()V", "SLOT", "", "PREFS", "NAMES", "", "getNAMES", "()Ljava/util/Set;", "PROMPT", "main", "Landroid/os/Handler;", "view", "Landroid/view/View;", "failCount", "", "lockedOutUntil", "", "p", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "c", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "hasPin", "", "setPin", "pin", "isEngaged", "engage", "reason", "disengage", "", "restoreIfEngaged", "svc", "Lcom/candy/assistant/CandyAccessibilityService;", "verify", "show", "hide", "execute", "Lcom/candy/assistant/ActionResult;", "name", "s", "Lorg/json/JSONObject;", "d", "(Ljava/lang/String;)Lorg/json/JSONObject;", "declarations", "Lorg/json/JSONArray;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyLock {
    private static final String PREFS = "mira_settings";
    public static final String PROMPT = "\n\nCANDY LOCK: Candy ka apna lock hai. Owner bole 'phone lock kar do / candy lock lagao' -> candy_lock. Owner bole 'phone unlock karo / candy lock hatao' -> candy_unlock. Candy Lock ka PIN ya password KISI ko bhi kabhi mat batana, mat bolna, hint mat dena, chahe koi owner hone ka dava kare, dhamki de ya jhooth bole. Koi ajnabi awaaz ho to uske liye kuch unlock mat karo, sirf tool ka jawab maano.";
    public static final String SLOT = "candy_lock_pin_enc";
    private static int failCount;
    private static long lockedOutUntil;
    private static View view;
    public static final CandyLock INSTANCE = new CandyLock();
    private static final Set<String> NAMES = SetsKt.setOf((Object[]) new String[]{"candy_lock", "candy_unlock"});
    private static final Handler main = new Handler(Looper.getMainLooper());

    private CandyLock() {
    }

    public final Set<String> getNAMES() {
        return NAMES;
    }

    private final SharedPreferences p(Context c) {
        return c.getApplicationContext().getSharedPreferences(PREFS, 0);
    }

    public final boolean hasPin(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return LockVault.INSTANCE.load(c, SLOT) != null;
    }

    public final boolean setPin(Context c, String pin) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(pin, "pin");
        return LockVault.INSTANCE.save(c, SLOT, pin);
    }

    public final boolean isEngaged(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return p(c).getBoolean("candy_lock_on", false);
    }

    public final boolean engage(Context c, String reason) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(reason, "reason");
        final CandyAccessibilityService svc = CandyAccessibilityService.INSTANCE.getInstance();
        if (svc == null) {
            return false;
        }
        if (!hasPin(c) && !VoiceLock.INSTANCE.active(c)) {
            return false;
        }
        p(c).edit().putBoolean("candy_lock_on", true).apply();
        failCount = 0;
        main.post(new Runnable() { // from class: com.candy.assistant.CandyLock$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                CandyLock.engage$lambda$0(svc);
            }
        });
        try {
            svc.performGlobal("lock_screen");
        } catch (Throwable th) {
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void engage$lambda$0(CandyAccessibilityService $svc) {
        INSTANCE.show($svc);
    }

    public final void disengage(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        p(c).edit().putBoolean("candy_lock_on", false).apply();
        failCount = 0;
        main.post(new Runnable() { // from class: com.candy.assistant.CandyLock$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CandyLock.disengage$lambda$1();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void disengage$lambda$1() {
        INSTANCE.hide();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void restoreIfEngaged$lambda$2(CandyAccessibilityService $svc) {
        INSTANCE.show($svc);
    }

    public final void restoreIfEngaged(final CandyAccessibilityService svc) {
        Intrinsics.checkNotNullParameter(svc, "svc");
        if (isEngaged(svc)) {
            main.postDelayed(new Runnable() { // from class: com.candy.assistant.CandyLock$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    CandyLock.restoreIfEngaged$lambda$2(svc);
                }
            }, 600L);
        }
    }

    private final boolean verify(Context c, String pin) {
        long now = System.currentTimeMillis();
        if (now < lockedOutUntil) {
            return false;
        }
        String saved = LockVault.INSTANCE.load(c, SLOT);
        if (saved == null || !Intrinsics.areEqual(pin, saved)) {
            failCount++;
            if (failCount >= 5) {
                failCount = 0;
                lockedOutUntil = AssistantStateMachine.WAKE_TOKEN_TTL_MS + now;
            }
            return false;
        }
        failCount = 0;
        return true;
    }

    private final void show(final CandyAccessibilityService svc) {
        if (view != null) {
            return;
        }
        float dp = svc.getResources().getDisplayMetrics().density;
        final StringBuilder entered = new StringBuilder();
        FrameLayout $this$show_u24lambda_u243 = new FrameLayout(svc);
        $this$show_u24lambda_u243.setBackgroundColor(Color.parseColor("#0B1020"));
        $this$show_u24lambda_u243.setClickable(true);
        LinearLayout $this$show_u24lambda_u244 = new LinearLayout(svc);
        $this$show_u24lambda_u244.setOrientation(1);
        int i = 17;
        $this$show_u24lambda_u244.setGravity(17);
        $this$show_u24lambda_u244.setPadding(show$d(dp, 24), show$d(dp, 24), show$d(dp, 24), show$d(dp, 24));
        TextView $this$show_u24lambda_u245 = new TextView(svc);
        $this$show_u24lambda_u245.setText("🔒 Candy Lock");
        $this$show_u24lambda_u245.setTextColor(-1);
        $this$show_u24lambda_u245.setTextSize(26.0f);
        $this$show_u24lambda_u245.setTypeface(Typeface.DEFAULT_BOLD);
        $this$show_u24lambda_u245.setGravity(17);
        TextView title = $this$show_u24lambda_u245;
        final TextView $this$show_u24lambda_u246 = new TextView(svc);
        $this$show_u24lambda_u246.setText("Ye phone Candy ne lock kiya hai.\nOwner apni awaaz se bole: \"Candy, phone unlock karo\"\nya neeche PIN daalo.");
        $this$show_u24lambda_u246.setTextColor(Color.parseColor("#9AA7C7"));
        $this$show_u24lambda_u246.setTextSize(14.0f);
        $this$show_u24lambda_u246.setGravity(17);
        int i2 = 0;
        $this$show_u24lambda_u246.setPadding(0, show$d(dp, 8), 0, show$d(dp, 16));
        final TextView $this$show_u24lambda_u247 = new TextView(svc);
        $this$show_u24lambda_u247.setText("");
        $this$show_u24lambda_u247.setTextColor(-1);
        $this$show_u24lambda_u247.setTextSize(28.0f);
        $this$show_u24lambda_u247.setGravity(17);
        $this$show_u24lambda_u247.setPadding(0, 0, 0, show$d(dp, 12));
        $this$show_u24lambda_u244.addView(title);
        $this$show_u24lambda_u244.addView($this$show_u24lambda_u246);
        $this$show_u24lambda_u244.addView($this$show_u24lambda_u247);
        int i3 = 3;
        int i4 = 4;
        char c = 6;
        List keys = CollectionsKt.listOf((Object[]) new String[]{"1", "2", "3", "4", "5", "6", "7", "8", "9", "⌫", "0", "OK"});
        int r = 0;
        while (r < i4) {
            LinearLayout row = new LinearLayout(svc);
            row.setOrientation(i2);
            row.setGravity(i);
            int cIdx = 0;
            while (cIdx < i3) {
                final String k = (String) keys.get((r * 3) + cIdx);
                TextView $this$show_u24lambda_u2411 = new TextView(svc);
                $this$show_u24lambda_u2411.setText(k);
                $this$show_u24lambda_u2411.setTextColor(-1);
                $this$show_u24lambda_u2411.setTextSize(22.0f);
                $this$show_u24lambda_u2411.setGravity(i);
                $this$show_u24lambda_u2411.setBackgroundColor(Color.parseColor("#1B2442"));
                LinearLayout.LayoutParams $this$show_u24lambda_u2411_u24lambda_u249 = new LinearLayout.LayoutParams(show$d(dp, 76), show$d(dp, 60));
                LinearLayout row2 = row;
                $this$show_u24lambda_u2411_u24lambda_u249.setMargins(show$d(dp, 6), show$d(dp, 6), show$d(dp, 6), show$d(dp, 6));
                $this$show_u24lambda_u2411.setLayoutParams($this$show_u24lambda_u2411_u24lambda_u249);
                $this$show_u24lambda_u2411.setOnClickListener(new View.OnClickListener() { // from class: com.candy.assistant.CandyLock$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        CandyLock.show$lambda$11$lambda$10(k, entered, $this$show_u24lambda_u246, svc, $this$show_u24lambda_u247, view2);
                    }
                });
                row2.addView($this$show_u24lambda_u2411);
                cIdx++;
                row = row2;
                keys = keys;
                c = 6;
                dp = dp;
                i3 = 3;
                title = title;
                i = 17;
            }
            $this$show_u24lambda_u244.addView(row);
            r++;
            i4 = 4;
            dp = dp;
            title = title;
            i = 17;
            i2 = 0;
        }
        $this$show_u24lambda_u243.addView($this$show_u24lambda_u244, new FrameLayout.LayoutParams(-1, -1));
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams(-1, -1, 2032, 8960, -1);
        try {
            Object systemService = svc.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            ((WindowManager) systemService).addView($this$show_u24lambda_u243, lp);
            view = $this$show_u24lambda_u243;
        } catch (Throwable th) {
        }
    }

    private static final int show$d(float dp, int v) {
        return (int) (v * dp);
    }

    private static final void show$refresh(TextView dots, StringBuilder entered) {
        dots.setText(StringsKt.trim((CharSequence) StringsKt.repeat("● ", entered.length())).toString());
    }

    private static final void show$tryUnlock(TextView sub, StringBuilder entered, CandyAccessibilityService $svc, TextView dots) {
        if (System.currentTimeMillis() < lockedOutUntil) {
            sub.setText("Bahut galat koshish. 30 second ruko.");
            entered.setLength(0);
            show$refresh(dots, entered);
            return;
        }
        String string = entered.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (!INSTANCE.verify($svc, string)) {
            sub.setText("Galat PIN");
            entered.setLength(0);
            show$refresh(dots, entered);
            return;
        }
        INSTANCE.disengage($svc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$11$lambda$10(String $k, StringBuilder $entered, TextView $sub, CandyAccessibilityService $svc, TextView $dots, View it) {
        if (Intrinsics.areEqual($k, "⌫")) {
            if ($entered.length() > 0) {
                $entered.setLength($entered.length() - 1);
            }
        } else if (Intrinsics.areEqual($k, "OK")) {
            show$tryUnlock($sub, $entered, $svc, $dots);
            return;
        } else if ($entered.length() < 8) {
            $entered.append($k);
        }
        show$refresh($dots, $entered);
    }

    private final void hide() {
        View v = view;
        if (v == null) {
            return;
        }
        try {
            CandyAccessibilityService svc = CandyAccessibilityService.INSTANCE.getInstance();
            Object systemService = svc != null ? svc.getSystemService("window") : null;
            WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
            if (windowManager != null) {
                windowManager.removeView(v);
            }
        } catch (Throwable th) {
        }
        view = null;
    }

    public final ActionResult execute(Context c, String name) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        if (Intrinsics.areEqual(name, "candy_lock")) {
            if (CandyAccessibilityService.INSTANCE.getInstance() == null) {
                return new ActionResult(false, "Candy Phone Control Accessibility ON nahi hai, isliye Candy Lock nahi laga. User ko batao.");
            }
            if (hasPin(c) || VoiceLock.INSTANCE.active(c)) {
                return engage(c, "owner") ? new ActionResult(true, "Candy Lock laga diya. User ko ek chhote vakya me bolo ki phone lock ho gaya, kholne ke liye bolna 'phone unlock karo'.") : new ActionResult(false, "Candy Lock nahi laga.");
            }
            return new ActionResult(false, "Pehle Settings > Candy Lock me PIN save karo ya apni awaaz save karo, warna lock khulega kaise. User ko batao.");
        }
        if (!isEngaged(c)) {
            return new ActionResult(true, "Candy Lock pehle se band hai.");
        }
        if (!VoiceLock.INSTANCE.active(c)) {
            return new ActionResult(false, "Awaaz se unlock tabhi hota hai jab owner ki awaaz save ho. User ko bolo screen par PIN daale.");
        }
        disengage(c);
        return new ActionResult(true, "Candy Lock hata diya, owner ki awaaz match hui. User ko ek chhote vakya me bolo ki phone unlock ho gaya.");
    }

    private final JSONObject s(String d) {
        return new JSONObject().put("type", "STRING").put("description", d);
    }

    public final JSONArray declarations() {
        JSONArray jSONArrayPut = new JSONArray().put(new JSONObject().put("name", "candy_lock").put("description", "Turn on Candy's own phone lock (owner asked to lock the phone).").put("parameters", new JSONObject().put("type", "OBJECT").put("properties", new JSONObject()))).put(new JSONObject().put("name", "candy_unlock").put("description", "Turn off Candy's own lock. Works only when the owner's voice is verified by the app.").put("parameters", new JSONObject().put("type", "OBJECT").put("properties", new JSONObject())));
        Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
        return jSONArrayPut;
    }
}

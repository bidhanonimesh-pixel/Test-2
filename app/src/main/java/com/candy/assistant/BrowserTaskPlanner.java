package com.candy.assistant;

import android.content.Context;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: BrowserTaskPlanner.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\u0010R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/candy/assistant/BrowserTaskPlanner;", "", "<init>", "()V", "allowed", "", "", "MAX_STEPS", "", "task", "steps", "Lorg/json/JSONArray;", "cursor", "running", "", "create", "Lcom/candy/assistant/ActionResult;", "args", "Lorg/json/JSONObject;", "next", "context", "Landroid/content/Context;", "status", "cancel", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class BrowserTaskPlanner {
    private static final int MAX_STEPS = 8;
    private static int cursor;
    private static boolean running;
    public static final BrowserTaskPlanner INSTANCE = new BrowserTaskPlanner();
    private static final Set<String> allowed = SetsKt.setOf((Object[]) new String[]{"browser_open_url", "browser_search", "browser_read_page", "browser_inspect_page", "browser_go_back", "browser_scroll"});
    private static String task = "";
    private static JSONArray steps = new JSONArray();

    private BrowserTaskPlanner() {
    }

    public final synchronized ActionResult create(JSONObject args) {
        Intrinsics.checkNotNullParameter(args, "args");
        String strOptString = args.optString("task");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String label = StringsKt.trim((CharSequence) strOptString).toString();
        JSONArray input = args.optJSONArray("steps");
        if (input == null) {
            return new ActionResult(false, "Plan ke steps array missing hain.");
        }
        if (!StringsKt.isBlank(label) && label.length() <= 300) {
            int length = input.length();
            if (!(1 <= length && length < 9)) {
                return new ActionResult(false, "Browser plan mein 1 se 8 safe steps hone chahiye.");
            }
            JSONArray checked = new JSONArray();
            int length2 = input.length();
            for (int i = 0; i < length2; i++) {
                JSONObject step = input.optJSONObject(i);
                if (step == null) {
                    return new ActionResult(false, "Step " + (i + 1) + " object format mein nahi hai.");
                }
                String action = step.optString("action");
                JSONObject a = step.optJSONObject("args");
                if (a == null) {
                    a = new JSONObject();
                }
                if (!allowed.contains(action)) {
                    return new ActionResult(false, "Step " + (i + 1) + " blocked: sirf read-only/navigation browser actions allowed hain.");
                }
                if (Intrinsics.areEqual(action, "browser_open_url")) {
                    BrowserIntelligence browserIntelligence = BrowserIntelligence.INSTANCE;
                    String strOptString2 = a.optString("url");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    if (browserIntelligence.validateUrl(strOptString2) == null) {
                        return new ActionResult(false, "Step " + (i + 1) + " ka URL valid http/https website nahi hai.");
                    }
                }
                if (Intrinsics.areEqual(action, "browser_search")) {
                    String strOptString3 = a.optString("query");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    if (StringsKt.isBlank(strOptString3) || a.optString("query").length() > 500) {
                        return new ActionResult(false, "Step " + (i + 1) + " ka search query invalid hai.");
                    }
                }
                if (Intrinsics.areEqual(action, "browser_scroll")) {
                    Set of = SetsKt.setOf((Object[]) new String[]{"up", "down"});
                    String strOptString4 = a.optString("direction");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    String lowerCase = strOptString4.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (!of.contains(lowerCase)) {
                        return new ActionResult(false, "Step " + (i + 1) + " scroll direction up/down honi chahiye.");
                    }
                }
                checked.put(new JSONObject().put("action", action).put("args", a));
            }
            task = label;
            steps = checked;
            cursor = 0;
            running = true;
            return new ActionResult(true, "Browser plan created: " + task + " (" + steps.length() + " safe steps). User ke request ke mutabik next step execute karne ke liye browser_run_next_step call karo.");
        }
        return new ActionResult(false, "Task description khali ya bahut lambi hai.");
    }

    public final synchronized ActionResult next(Context context) {
        StringBuilder sbAppend;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!running) {
            return new ActionResult(false, "Koi active browser plan nahi. Pehle browser_plan_task banao.");
        }
        if (cursor >= steps.length()) {
            running = false;
            return new ActionResult(true, "Browser plan complete: " + task);
        }
        JSONObject item = steps.optJSONObject(cursor);
        if (item == null) {
            BrowserTaskPlanner browserTaskPlanner = this;
            running = false;
            return new ActionResult(false, "Plan step corrupt hai.");
        }
        String action = item.optString("action");
        JSONObject args = item.optJSONObject("args");
        if (args == null) {
            args = new JSONObject();
        }
        int number = cursor + 1;
        BrowserIntelligence browserIntelligence = BrowserIntelligence.INSTANCE;
        Intrinsics.checkNotNull(action);
        ActionResult result = browserIntelligence.execute(context, action, args);
        if (result.getOk()) {
            cursor++;
        }
        if (result.getOk()) {
            sbAppend = new StringBuilder().append("Step ").append(number).append("/").append(steps.length()).append(" done.");
        } else {
            sbAppend = new StringBuilder().append("Step ").append(number).append(" failed; plan paused.");
        }
        String status = sbAppend.toString();
        if (cursor >= steps.length() && result.getOk()) {
            running = false;
        }
        return new ActionResult(result.getOk(), status + " " + result.getMessage());
    }

    public final synchronized ActionResult status() {
        String str;
        if (StringsKt.isBlank(task)) {
            str = "No browser plan created.";
        } else {
            str = "Task: " + task + " | progress: " + cursor + "/" + steps.length() + " | " + (running ? "active" : "complete/paused");
        }
        return new ActionResult(true, str);
    }

    public final synchronized ActionResult cancel() {
        String old;
        old = task;
        running = false;
        steps = new JSONArray();
        cursor = 0;
        task = "";
        return new ActionResult(true, StringsKt.isBlank(old) ? "No browser plan to cancel." : "Browser plan cancelled: " + old);
    }
}

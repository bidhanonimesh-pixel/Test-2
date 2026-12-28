package com.candy.assistant;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: BrainFuturePack.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000e\u001a\u00020\u000fJ\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0006H\u0002J\u0010\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0006H\u0002R#\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/candy/assistant/BrainFuturePack;", "", "<init>", "()V", "CATEGORIES", "", "", "", "getCATEGORIES", "()Ljava/util/Map;", "PROMPT", "SUG", "PLANS", "LESSONS", "declarations", "Lorg/json/JSONArray;", "execute", "Lcom/candy/assistant/ActionResult;", "c", "Landroid/content/Context;", "name", "a", "Lorg/json/JSONObject;", "risky", "", "s", "sensitive", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class BrainFuturePack {
    private static final String LESSONS = "future_recovery_lessons";
    private static final String PLANS = "future_app_plans";
    public static final String PROMPT = "\n\nCANDY FUTURE CAPABILITIES: proactive_suggestion_save/list se useful reminder ya suggestion user ke liye store karo (scheduled reminder ke liye reminder_add use karo); multi_app_plan se apps ke beech ek bounded plan banao, execute karne se pehle user confirmation lo; knowledge_brain_search se saved notes/projects/docs me search karo; privacy_risk_check se sensitive/risky action assess karo; automation_recovery_note se failed automation ka safe recovery hint record karo. Password, OTP, PIN, payment details ya private secrets save/search result me expose mat karo. High-impact actions par explicit user confirmation zaroori hai.";
    private static final String SUG = "future_suggestions";
    public static final BrainFuturePack INSTANCE = new BrainFuturePack();
    private static final Map<String, Set<String>> CATEGORIES = MapsKt.mapOf(TuplesKt.to("future", SetsKt.setOf((Object[]) new String[]{"proactive_suggestion_save", "proactive_suggestion_list", "multi_app_plan", "knowledge_brain_search", "privacy_risk_check", "automation_recovery_note"})));

    private BrainFuturePack() {
    }

    public final Map<String, Set<String>> getCATEGORIES() {
        return CATEGORIES;
    }

    public final JSONArray declarations() {
        return BrainCore.INSTANCE.declList(BrainCore.INSTANCE.decl("proactive_suggestion_save", "Save a useful user-approved proactive suggestion/reminder idea (does not silently schedule).", new JSONObject().put("text", BrainCore.INSTANCE.str("Suggestion or reminder idea")), CollectionsKt.listOf("text")), BrainCore.decl$default(BrainCore.INSTANCE, "proactive_suggestion_list", "List saved proactive suggestions.", new JSONObject(), null, 8, null), BrainCore.INSTANCE.decl("multi_app_plan", "Create a bounded multi-app task plan for user review; this only stores the plan and does not execute it.", new JSONObject().put("goal", BrainCore.INSTANCE.str("Task goal")).put("steps_json", BrainCore.INSTANCE.str("JSON array of ordered app/action steps")), CollectionsKt.listOf((Object[]) new String[]{"goal", "steps_json"})), BrainCore.INSTANCE.decl("knowledge_brain_search", "Search Candy's local indexed documents and saved project/notes text by keyword. This helper searches its own saved notes only.", new JSONObject().put("query", BrainCore.INSTANCE.str("Search terms")), CollectionsKt.listOf("query")), BrainCore.INSTANCE.decl("privacy_risk_check", "Classify a proposed action's privacy and safety risk before execution.", new JSONObject().put("action", BrainCore.INSTANCE.str("Proposed action")), CollectionsKt.listOf("action")), BrainCore.INSTANCE.decl("automation_recovery_note", "Record a short safe recovery lesson after an automation failure.", new JSONObject().put("failed_action", BrainCore.INSTANCE.str("What failed")).put("recovery", BrainCore.INSTANCE.str("Safe next step")), CollectionsKt.listOf((Object[]) new String[]{"failed_action", "recovery"})));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ActionResult execute(Context c, String name, JSONObject a) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(a, "a");
        try {
            boolean z = false;
            switch (name.hashCode()) {
                case -1746843473:
                    if (name.equals("privacy_risk_check")) {
                        String action = BrainCore.INSTANCE.clean(a.optString("action"), 300);
                        String level = risky(action) ? "HIGH" : new Regex("(?i)message|share|upload|location|contact|camera|microphone|file access").containsMatchIn(action) ? "MEDIUM" : "LOW";
                        return BrainCore.INSTANCE.ok("Risk=" + level + ". HIGH: explicit confirmation/authentication; MEDIUM: user consent and destination review; LOW: normal tool checks. Candy will not bypass its existing AuthGate/ConfirmationGate.");
                    }
                    break;
                    break;
                case -19253966:
                    if (name.equals("knowledge_brain_search")) {
                        String q = BrainCore.INSTANCE.clean(a.optString("query"), 120).toLowerCase(Locale.ROOT);
                        String str = "toLowerCase(...)";
                        Intrinsics.checkNotNullExpressionValue(q, str);
                        if (StringsKt.isBlank(q)) {
                            return BrainCore.INSTANCE.fail("Search query do.");
                        }
                        JSONArray arr = BrainCore.INSTANCE.readArr(c, SUG);
                        Iterable $this$mapNotNull$iv = RangesKt.until(0, arr.length());
                        Collection destination$iv$iv = new ArrayList();
                        Iterator<Integer> it = $this$mapNotNull$iv.iterator();
                        while (it.hasNext()) {
                            int element$iv$iv$iv = ((IntIterator) it).nextInt();
                            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                            JSONObject jSONObjectOptJSONObject = arr.optJSONObject(element$iv$iv$iv);
                            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("text") : null;
                            if (strOptString != null) {
                                destination$iv$iv.add(strOptString);
                            }
                            $this$mapNotNull$iv = $this$mapNotNull$iv2;
                        }
                        Iterable $this$filter$iv = (List) destination$iv$iv;
                        int $i$f$filter = 0;
                        Collection destination$iv$iv2 = new ArrayList();
                        Iterable $this$filterTo$iv$iv = $this$filter$iv;
                        int $i$f$filterTo = 0;
                        Iterator it2 = $this$filterTo$iv$iv.iterator();
                        while (true) {
                            JSONArray arr2 = arr;
                            if (!it2.hasNext()) {
                                List hits = CollectionsKt.take((List) destination$iv$iv2, 10);
                                JSONArray lessons = BrainCore.INSTANCE.readArr(c, LESSONS);
                                Iterable $this$mapNotNull$iv3 = RangesKt.until(0, lessons.length());
                                Collection destination$iv$iv3 = new ArrayList();
                                Iterator<Integer> it3 = $this$mapNotNull$iv3.iterator();
                                while (it3.hasNext()) {
                                    int element$iv$iv$iv2 = ((IntIterator) it3).nextInt();
                                    JSONObject jSONObjectOptJSONObject2 = lessons.optJSONObject(element$iv$iv$iv2);
                                    String strOptString2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("recovery") : null;
                                    if (strOptString2 != null) {
                                        destination$iv$iv3.add(strOptString2);
                                    }
                                }
                                Iterable $this$filter$iv2 = (List) destination$iv$iv3;
                                int $i$f$filter2 = 0;
                                Collection destination$iv$iv4 = new ArrayList();
                                for (Object element$iv$iv : $this$filter$iv2) {
                                    String it4 = (String) element$iv$iv;
                                    Iterable $this$filter$iv3 = $this$filter$iv2;
                                    String lowerCase = it4.toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase, str);
                                    String str2 = str;
                                    String q2 = q;
                                    int $i$f$filter3 = $i$f$filter2;
                                    JSONArray lessons2 = lessons;
                                    if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) q, false, 2, (Object) null)) {
                                        destination$iv$iv4.add(element$iv$iv);
                                    }
                                    $i$f$filter2 = $i$f$filter3;
                                    $this$filter$iv2 = $this$filter$iv3;
                                    lessons = lessons2;
                                    str = str2;
                                    q = q2;
                                }
                                List lh = CollectionsKt.take((List) destination$iv$iv4, 10);
                                BrainCore brainCore = BrainCore.INSTANCE;
                                String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) hits, (Iterable) lh), "\n- ", "- ", null, 0, null, null, 60, null);
                                if (StringsKt.isBlank(strJoinToString$default)) {
                                    strJoinToString$default = "Is local notes store me match nahi mila. Documents ke liye index_folder + ask_documents use karo.";
                                }
                                return brainCore.ok("Candy local Future notes search (suggestions/recovery notes only):\n" + ((Object) strJoinToString$default));
                            }
                            Object element$iv$iv2 = it2.next();
                            String it5 = (String) element$iv$iv2;
                            Iterable $this$filter$iv4 = $this$filter$iv;
                            int $i$f$filter4 = $i$f$filter;
                            String lowerCase2 = it5.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase2, str);
                            Iterable $this$filterTo$iv$iv2 = $this$filterTo$iv$iv;
                            int $i$f$filterTo2 = $i$f$filterTo;
                            Iterator it6 = it2;
                            if (StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) q, false, 2, (Object) null)) {
                                destination$iv$iv2.add(element$iv$iv2);
                            }
                            it2 = it6;
                            arr = arr2;
                            $this$filter$iv = $this$filter$iv4;
                            $i$f$filter = $i$f$filter4;
                            $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
                            $i$f$filterTo = $i$f$filterTo2;
                        }
                    }
                    break;
                case 577637805:
                    if (name.equals("proactive_suggestion_list")) {
                        BrainCore brainCore2 = BrainCore.INSTANCE;
                        JSONArray arr3 = BrainCore.INSTANCE.readArr(c, SUG);
                        int i = 0;
                        Iterable $this$mapNotNull$iv4 = RangesKt.until(0, arr3.length());
                        Collection destination$iv$iv5 = new ArrayList();
                        Iterator<Integer> it7 = $this$mapNotNull$iv4.iterator();
                        while (it7.hasNext()) {
                            int element$iv$iv$iv3 = ((IntIterator) it7).nextInt();
                            int i2 = i;
                            Iterable $this$mapNotNull$iv5 = $this$mapNotNull$iv4;
                            JSONObject jSONObjectOptJSONObject3 = arr3.optJSONObject(element$iv$iv$iv3);
                            String strOptString3 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("text") : null;
                            if (strOptString3 != null) {
                                destination$iv$iv5.add(strOptString3);
                            }
                            $this$mapNotNull$iv4 = $this$mapNotNull$iv5;
                            i = i2;
                        }
                        String strJoinToString$default2 = CollectionsKt.joinToString$default(CollectionsKt.takeLast((List) destination$iv$iv5, 30), "\n- ", "- ", null, 0, null, null, 60, null);
                        if (StringsKt.isBlank(strJoinToString$default2)) {
                            strJoinToString$default2 = "Koi saved suggestion nahi.";
                        }
                        return brainCore2.ok("Saved suggestions:\n" + ((Object) strJoinToString$default2));
                    }
                    break;
                    break;
                case 577838732:
                    if (name.equals("proactive_suggestion_save")) {
                        String s = BrainCore.INSTANCE.clean(a.optString("text"), 350);
                        if (!StringsKt.isBlank(s) && !sensitive(s)) {
                            JSONArray arr4 = BrainCore.INSTANCE.readArr(c, SUG);
                            arr4.put(new JSONObject().put("text", s).put("at", System.currentTimeMillis()));
                            BrainCore.INSTANCE.writeArr(c, SUG, BrainCore.INSTANCE.tail(arr4, 100));
                            return BrainCore.INSTANCE.ok("Suggestion Candy ke local list me save hui; reminder automatically schedule nahi hua.");
                        }
                        return BrainCore.INSTANCE.fail("Suggestion blank ya sensitive hai; save nahi ki.");
                    }
                    break;
                    break;
                case 919146804:
                    if (name.equals("automation_recovery_note")) {
                        String f = BrainCore.INSTANCE.clean(a.optString("failed_action"), 180);
                        String r = BrainCore.INSTANCE.clean(a.optString("recovery"), 250);
                        if (!StringsKt.isBlank(f) && !StringsKt.isBlank(r) && !sensitive(f + r)) {
                            JSONArray arr5 = BrainCore.INSTANCE.readArr(c, LESSONS);
                            arr5.put(new JSONObject().put("failed", f).put("recovery", r).put("at", System.currentTimeMillis()));
                            BrainCore.INSTANCE.writeArr(c, LESSONS, BrainCore.INSTANCE.tail(arr5, 80));
                            return BrainCore.INSTANCE.ok("Safe recovery lesson saved locally; it won't edit app code or auto-repeat the failed action.");
                        }
                        return BrainCore.INSTANCE.fail("Blank ya sensitive recovery note; save nahi ki.");
                    }
                    break;
                    break;
                case 1627529933:
                    if (name.equals("multi_app_plan")) {
                        String goal = BrainCore.INSTANCE.clean(a.optString("goal"), 300);
                        String raw = a.optString("steps_json");
                        JSONArray steps = new JSONArray(raw);
                        if (!StringsKt.isBlank(goal)) {
                            int length = steps.length();
                            if (1 <= length && length < 11) {
                                z = true;
                            }
                            if (z) {
                                JSONArray safe = new JSONArray();
                                int i3 = 0;
                                int length2 = steps.length();
                                while (i3 < length2) {
                                    JSONObject s2 = steps.optJSONObject(i3);
                                    if (s2 == null) {
                                        return BrainCore.INSTANCE.fail("Har step JSON object ho.");
                                    }
                                    String raw2 = raw;
                                    JSONArray steps2 = steps;
                                    int i4 = length2;
                                    String app = BrainCore.INSTANCE.clean(s2.optString(AssistantState.OWNER_APP), 60);
                                    String action2 = BrainCore.INSTANCE.clean(s2.optString("action"), 180);
                                    if (!StringsKt.isBlank(app) && !StringsKt.isBlank(action2) && !risky(action2)) {
                                        safe.put(new JSONObject().put(AssistantState.OWNER_APP, app).put("action", action2));
                                        i3++;
                                        raw = raw2;
                                        steps = steps2;
                                        length2 = i4;
                                    }
                                    return BrainCore.INSTANCE.fail("Plan me risky/blank step hai; safe read-only steps hi do.");
                                }
                                JSONArray arr6 = BrainCore.INSTANCE.readArr(c, PLANS);
                                arr6.put(new JSONObject().put("goal", goal).put("steps", safe).put("status", "awaiting_user_confirmation").put("at", System.currentTimeMillis()));
                                BrainCore.INSTANCE.writeArr(c, PLANS, BrainCore.INSTANCE.tail(arr6, 30));
                                return BrainCore.INSTANCE.ok("Multi-app plan saved for review (" + safe.length() + " steps). Execute nahi hua; user confirmation required.");
                            }
                        }
                        return BrainCore.INSTANCE.fail("Plan me 1 se 10 steps chahiye.");
                    }
                    break;
                    break;
            }
            return BrainCore.INSTANCE.fail("Unknown future tool");
        } catch (Throwable t) {
            BrainCore brainCore3 = BrainCore.INSTANCE;
            String message = t.getMessage();
            if (message == null) {
                message = "unknown";
            }
            return brainCore3.fail("Future tool error: " + message);
        }
    }

    private final boolean risky(String s) {
        return new Regex("(?i)send|post|publish|delete|buy|purchase|pay|transfer|password|otp|pin|login|submit|install|uninstall|permission|unlock").containsMatchIn(s);
    }

    private final boolean sensitive(String s) {
        return new Regex("(?i)\\b(password|passcode|otp|one.time.password|pin|cvv|card number|api key|secret token)\\b").containsMatchIn(s);
    }
}

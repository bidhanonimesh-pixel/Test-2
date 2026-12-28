package com.candy.assistant;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: UltronIntelligenceBridge.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0011\u001a\u00020\u0012J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0019R#\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/candy/assistant/UltronIntelligenceBridge;", "", "<init>", "()V", "CATEGORIES", "", "", "", "getCATEGORIES", "()Ljava/util/Map;", "PROMPT", "KEY", "MAX_STEPS", "", "SECRET_WORDS", "Lkotlin/text/Regex;", "allowed", "declarations", "Lorg/json/JSONArray;", "execute", "Lcom/candy/assistant/ActionResult;", "c", "Landroid/content/Context;", "name", "a", "Lorg/json/JSONObject;", "RankedSnippet", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class UltronIntelligenceBridge {
    private static final String KEY = "ultron_bridge_task_queue";
    private static final int MAX_STEPS = 12;
    public static final String PROMPT = "\n\nULTRON INTELLIGENCE BRIDGE: ultron_task_plan (ultron_task_plan) me goal aur steps_json do; steps mein existing Candy read-only tool name + args object ho. Allowed tools: web_search, fetch_page, browse_web, read_document, summarize_document, ask_documents, list_documents, find_notes, recall_detail, search_memory, describe_screen, read_screen, screen_ocr. Plan ko ulron_task_run_next se ek step per run execute karo; status ulron_task_status, cancel ulron_task_cancel. Failed step par queue pause hoti hai; ulron_recovery_advice safe options deta hai, automatic risky retry nahi. ulron_memory_rank stored memory snippets ko relevance score deta hai, secrets ko ignore karta hai.";
    public static final UltronIntelligenceBridge INSTANCE = new UltronIntelligenceBridge();
    private static final Map<String, Set<String>> CATEGORIES = MapsKt.mapOf(TuplesKt.to("ultron_bridge", SetsKt.setOf((Object[]) new String[]{"ultron_task_plan", "ultron_task_run_next", "ultron_task_status", "ultron_task_cancel", "ultron_recovery_advice", "ultron_memory_rank"})));
    private static final Regex SECRET_WORDS = new Regex("(?i)password|passcode|otp|cvv|api key|secret token");
    private static final Set<String> allowed = SetsKt.setOf((Object[]) new String[]{"web_search", "fetch_page", "browse_web", "read_document", "summarize_document", "ask_documents", "list_documents", "find_notes", "recall_detail", "search_memory", "describe_screen", "read_screen", "screen_ocr"});

    private UltronIntelligenceBridge() {
    }

    public final Map<String, Set<String>> getCATEGORIES() {
        return CATEGORIES;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: UltronIntelligenceBridge.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/candy/assistant/UltronIntelligenceBridge$RankedSnippet;", "", "score", "", "index", "text", "", "<init>", "(IILjava/lang/String;)V", "getScore", "()I", "getIndex", "getText", "()Ljava/lang/String;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    static final class RankedSnippet {
        private final int index;
        private final int score;
        private final String text;

        public RankedSnippet(int score, int index, String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.score = score;
            this.index = index;
            this.text = text;
        }

        public final int getIndex() {
            return this.index;
        }

        public final int getScore() {
            return this.score;
        }

        public final String getText() {
            return this.text;
        }
    }

    public final JSONArray declarations() {
        return BrainCore.INSTANCE.declList(BrainCore.INSTANCE.decl("ultron_task_plan", "Create a persistent bounded plan from existing safe read-only Candy tools. Does not execute it.", new JSONObject().put("goal", BrainCore.INSTANCE.str("Task goal")).put("steps_json", BrainCore.INSTANCE.str("JSON array; each item has tool and args object")), CollectionsKt.listOf((Object[]) new String[]{"goal", "steps_json"})), BrainCore.decl$default(BrainCore.INSTANCE, "ultron_task_run_next", "Execute exactly the next step of the saved read-only task plan; pauses on failure.", new JSONObject(), null, 8, null), BrainCore.decl$default(BrainCore.INSTANCE, "ultron_task_status", "Show persistent task queue goal and progress.", new JSONObject(), null, 8, null), BrainCore.decl$default(BrainCore.INSTANCE, "ultron_task_cancel", "Cancel and clear the saved task plan.", new JSONObject(), null, 8, null), BrainCore.INSTANCE.decl("ultron_recovery_advice", "Suggest safe recovery choices for a failed automation; never retries automatically.", new JSONObject().put("failed", BrainCore.INSTANCE.str("Failed tool/action")).put("error", BrainCore.INSTANCE.str("Error or outcome")), CollectionsKt.listOf((Object[]) new String[]{"failed", "error"})), BrainCore.INSTANCE.decl("ultron_memory_rank", "Rank supplied non-sensitive memory snippets by simple keyword relevance; does not store them.", new JSONObject().put("query", BrainCore.INSTANCE.str("Recall query")).put("snippets_json", BrainCore.INSTANCE.str("JSON array of text snippets")), CollectionsKt.listOf((Object[]) new String[]{"query", "snippets_json"})));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final synchronized ActionResult execute(Context c, String name, JSONObject a) {
        ActionResult actionResultFail;
        JSONArray arr;
        Set terms;
        int i;
        char c2;
        String advice;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(a, "a");
        try {
            switch (name.hashCode()) {
                case -1855540456:
                    if (name.equals("ultron_task_plan")) {
                        String goal = BrainCore.INSTANCE.clean(a.optString("goal"), 250);
                        JSONArray raw = new JSONArray(a.optString("steps_json", HttpUrl.PATH_SEGMENT_ENCODE_SET_URI));
                        if (StringsKt.isBlank(goal)) {
                            actionResultFail = BrainCore.INSTANCE.fail("Goal aur 1 se 12 steps chahiye.");
                        } else {
                            int length = raw.length();
                            boolean z = true;
                            if (1 > length || length >= 13) {
                                z = false;
                            }
                            if (z) {
                                JSONArray safe = new JSONArray();
                                int length2 = raw.length();
                                for (int i2 = 0; i2 < length2; i2++) {
                                    JSONObject step = raw.optJSONObject(i2);
                                    if (step == null) {
                                        return BrainCore.INSTANCE.fail("Step " + (i2 + 1) + " object format mein hona chahiye.");
                                    }
                                    String tool = step.optString("tool");
                                    JSONObject args = step.optJSONObject("args");
                                    if (args == null) {
                                        args = new JSONObject();
                                    }
                                    if (allowed.contains(tool) && BrainRegistry.INSTANCE.getNAMES().contains(tool)) {
                                        safe.put(new JSONObject().put("tool", tool).put("args", args));
                                    }
                                    return BrainCore.INSTANCE.fail("Step " + (i2 + 1) + " blocked: " + tool + " safe allowlist mein nahi hai.");
                                }
                                BrainCore brainCore = BrainCore.INSTANCE;
                                JSONObject jSONObjectPut = new JSONObject().put("goal", goal).put("steps", safe).put("cursor", 0).put("state", "ready").put("created", System.currentTimeMillis());
                                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                                brainCore.writeObj(c, KEY, jSONObjectPut);
                                actionResultFail = BrainCore.INSTANCE.ok("ULTRON-inspired task plan saved: " + goal + " (" + safe.length() + " read-only steps). Execute ulron_task_run_next se ek-ek step.");
                            } else {
                                actionResultFail = BrainCore.INSTANCE.fail("Goal aur 1 se 12 steps chahiye.");
                            }
                        }
                    } else {
                        actionResultFail = BrainCore.INSTANCE.fail("Unknown ULTRON bridge tool");
                    }
                    return actionResultFail;
                case -1290293025:
                    if (name.equals("ultron_memory_rank")) {
                        String q = BrainCore.INSTANCE.clean(a.optString("query"), 180).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(q, "toLowerCase(...)");
                        JSONArray arr2 = new JSONArray(a.optString("snippets_json", HttpUrl.PATH_SEGMENT_ENCODE_SET_URI));
                        if (StringsKt.isBlank(q) || arr2.length() > 60) {
                            actionResultFail = BrainCore.INSTANCE.fail("Query required; maximum 60 snippets.");
                        } else {
                            Iterable $this$filter$iv = new Regex("[^a-z0-9]+").split(q, 0);
                            Collection destination$iv$iv = new ArrayList();
                            Iterator it = $this$filter$iv.iterator();
                            while (true) {
                                char c3 = 2;
                                if (it.hasNext()) {
                                    Object element$iv$iv = it.next();
                                    String it2 = (String) element$iv$iv;
                                    if (it2.length() > 2) {
                                        destination$iv$iv.add(element$iv$iv);
                                    }
                                } else {
                                    Set<String> terms2 = CollectionsKt.toSet((List) destination$iv$iv);
                                    ArrayList scored = new ArrayList();
                                    int i3 = 0;
                                    int length3 = arr2.length();
                                    while (i3 < length3) {
                                        String s = BrainCore.INSTANCE.clean(arr2.optString(i3), ZephyrTune.GAIN_MB);
                                        if (StringsKt.isBlank(s)) {
                                            arr = arr2;
                                            terms = terms2;
                                            i = length3;
                                            c2 = c3;
                                        } else if (SECRET_WORDS.containsMatchIn(s)) {
                                            arr = arr2;
                                            terms = terms2;
                                            i = length3;
                                            c2 = c3;
                                        } else {
                                            String lower = s.toLowerCase(Locale.ROOT);
                                            Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
                                            int score = 0;
                                            for (String t : terms2) {
                                                arr2 = arr2;
                                                terms2 = terms2;
                                                length3 = length3;
                                                if (StringsKt.contains$default((CharSequence) lower, (CharSequence) t, false, 2, (Object) null)) {
                                                    score += 2;
                                                }
                                            }
                                            arr = arr2;
                                            terms = terms2;
                                            i = length3;
                                            c2 = 2;
                                            if (StringsKt.contains$default((CharSequence) lower, (CharSequence) q, false, 2, (Object) null)) {
                                                score += 5;
                                            }
                                            if (score > 0) {
                                                scored.add(new RankedSnippet(score, i3, s));
                                            }
                                        }
                                        i3++;
                                        c3 = c2;
                                        arr2 = arr;
                                        terms2 = terms;
                                        length3 = i;
                                    }
                                    final Comparator comparator = new Comparator() { // from class: com.candy.assistant.UltronIntelligenceBridge$execute$$inlined$compareByDescending$1
                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // java.util.Comparator
                                        public final int compare(T t2, T t3) {
                                            UltronIntelligenceBridge.RankedSnippet it3 = (UltronIntelligenceBridge.RankedSnippet) t3;
                                            Integer numValueOf = Integer.valueOf(it3.getScore());
                                            UltronIntelligenceBridge.RankedSnippet it4 = (UltronIntelligenceBridge.RankedSnippet) t2;
                                            return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(it4.getScore()));
                                        }
                                    };
                                    List ranked = CollectionsKt.take(CollectionsKt.sortedWith(scored, new Comparator() { // from class: com.candy.assistant.UltronIntelligenceBridge$execute$$inlined$thenBy$1
                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // java.util.Comparator
                                        public final int compare(T t2, T t3) {
                                            int previousCompare = comparator.compare(t2, t3);
                                            if (previousCompare != 0) {
                                                return previousCompare;
                                            }
                                            UltronIntelligenceBridge.RankedSnippet it3 = (UltronIntelligenceBridge.RankedSnippet) t2;
                                            Integer numValueOf = Integer.valueOf(it3.getIndex());
                                            UltronIntelligenceBridge.RankedSnippet it4 = (UltronIntelligenceBridge.RankedSnippet) t3;
                                            return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(it4.getIndex()));
                                        }
                                    }), 8);
                                    BrainCore brainCore2 = BrainCore.INSTANCE;
                                    String strJoinToString$default = CollectionsKt.joinToString$default(ranked, "\n", null, null, 0, null, new Function1() { // from class: com.candy.assistant.UltronIntelligenceBridge$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return UltronIntelligenceBridge.execute$lambda$3((UltronIntelligenceBridge.RankedSnippet) obj);
                                        }
                                    }, 30, null);
                                    if (StringsKt.isBlank(strJoinToString$default)) {
                                        strJoinToString$default = "No relevant non-sensitive snippets.";
                                    }
                                    actionResultFail = brainCore2.ok("Relevant snippets (keyword score, not semantic AI):\n" + ((Object) strJoinToString$default));
                                }
                            }
                        }
                    } else {
                        actionResultFail = BrainCore.INSTANCE.fail("Unknown ULTRON bridge tool");
                    }
                    return actionResultFail;
                case -1144908119:
                    if (name.equals("ultron_task_cancel")) {
                        BrainCore brainCore3 = BrainCore.INSTANCE;
                        JSONObject jSONObjectPut2 = new JSONObject().put("state", "cancelled");
                        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
                        brainCore3.writeObj(c, KEY, jSONObjectPut2);
                        actionResultFail = BrainCore.INSTANCE.ok("Task queue cancelled and cleared.");
                    } else {
                        actionResultFail = BrainCore.INSTANCE.fail("Unknown ULTRON bridge tool");
                    }
                    return actionResultFail;
                case -669665247:
                    if (name.equals("ultron_task_status")) {
                        JSONObject p = BrainCore.INSTANCE.readObj(c, KEY);
                        JSONArray jSONArrayOptJSONArray = p.optJSONArray("steps");
                        int n = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0;
                        actionResultFail = BrainCore.INSTANCE.ok(p.optString("goal", "No task") + ": " + p.optInt("cursor", 0) + "/" + n + " | " + p.optString("state", "empty"));
                    } else {
                        actionResultFail = BrainCore.INSTANCE.fail("Unknown ULTRON bridge tool");
                    }
                    return actionResultFail;
                case 194052246:
                    if (name.equals("ultron_task_run_next")) {
                        JSONObject plan = BrainCore.INSTANCE.readObj(c, KEY);
                        JSONArray steps = plan.optJSONArray("steps");
                        if (steps == null) {
                            steps = new JSONArray();
                        }
                        int cursor = plan.optInt("cursor", 0);
                        if (!Intrinsics.areEqual(plan.optString("state"), "ready")) {
                            actionResultFail = BrainCore.INSTANCE.fail("No ready task plan. Pehle ultron_task_plan banao ya status check karo.");
                        } else if (cursor >= steps.length()) {
                            plan.put("state", "complete");
                            BrainCore.INSTANCE.writeObj(c, KEY, plan);
                            actionResultFail = BrainCore.INSTANCE.ok("Task complete: " + plan.optString("goal"));
                        } else {
                            JSONObject s2 = steps.optJSONObject(cursor);
                            if (s2 == null) {
                                s2 = new JSONObject();
                            }
                            BrainRegistry brainRegistry = BrainRegistry.INSTANCE;
                            String strOptString = s2.optString("tool");
                            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                            JSONObject jSONObjectOptJSONObject = s2.optJSONObject("args");
                            if (jSONObjectOptJSONObject == null) {
                                jSONObjectOptJSONObject = new JSONObject();
                            }
                            ActionResult result = brainRegistry.execute(c, strOptString, jSONObjectOptJSONObject);
                            if (result.getOk()) {
                                plan.put("cursor", cursor + 1);
                                if (cursor + 1 >= steps.length()) {
                                    plan.put("state", "complete");
                                }
                                BrainCore.INSTANCE.writeObj(c, KEY, plan);
                                actionResultFail = BrainCore.INSTANCE.ok("Step " + (cursor + 1) + "/" + steps.length() + " succeeded. " + result.getMessage());
                            } else {
                                plan.put("state", "paused_on_failure");
                                plan.put("last_error", BrainCore.INSTANCE.clean(result.getMessage(), 300));
                                BrainCore.INSTANCE.writeObj(c, KEY, plan);
                                actionResultFail = BrainCore.INSTANCE.fail("Step " + (cursor + 1) + " failed; queue paused, no automatic retry. " + result.getMessage());
                            }
                        }
                    } else {
                        actionResultFail = BrainCore.INSTANCE.fail("Unknown ULTRON bridge tool");
                    }
                    return actionResultFail;
                case 303859351:
                    if (name.equals("ultron_recovery_advice")) {
                        String failed = BrainCore.INSTANCE.clean(a.optString("failed"), 160);
                        String err = BrainCore.INSTANCE.clean(a.optString("error"), 250);
                        if (StringsKt.isBlank(failed)) {
                            actionResultFail = BrainCore.INSTANCE.fail("Failed action describe karo.");
                        } else {
                            if (StringsKt.contains((CharSequence) err, (CharSequence) "permission", true) || StringsKt.contains((CharSequence) err, (CharSequence) "denied", true)) {
                                advice = "Permission/status inspect karo; user se required permission confirm karwao, bypass mat karo.";
                            } else if (StringsKt.contains((CharSequence) err, (CharSequence) "timeout", true) || StringsKt.contains((CharSequence) err, (CharSequence) "network", true)) {
                                advice = "Connection check, wait, then same read-only step manually retry after user approval.";
                            } else {
                                advice = (StringsKt.contains((CharSequence) err, (CharSequence) "not found", true) || StringsKt.contains((CharSequence) err, (CharSequence) "element", true)) ? "Screen/page dobara inspect karo; updated element identify karke fresh plan banao." : "Task pause rakho, current state inspect karo, alternate read-only tool choose karo; risky action auto-repeat mat karo.";
                            }
                            actionResultFail = BrainCore.INSTANCE.ok("Safe recovery advice for " + failed + ": " + advice);
                        }
                    } else {
                        actionResultFail = BrainCore.INSTANCE.fail("Unknown ULTRON bridge tool");
                    }
                    return actionResultFail;
                default:
                    actionResultFail = BrainCore.INSTANCE.fail("Unknown ULTRON bridge tool");
                    return actionResultFail;
            }
        } catch (Throwable t2) {
            BrainCore brainCore4 = BrainCore.INSTANCE;
            String message = t2.getMessage();
            if (message == null) {
                message = "unknown";
            }
            actionResultFail = brainCore4.fail("ULTRON bridge error: " + message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence execute$lambda$3(RankedSnippet it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "[" + it.getScore() + "] " + it.getText();
    }
}

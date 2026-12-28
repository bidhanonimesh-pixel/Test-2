package com.candy.assistant;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BrainMacros.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0017\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0006J\u0012\u0010\u001d\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002J\u0018\u0010#\u001a\u00020$2\u0006\u0010!\u001a\u00020\"2\u0006\u0010%\u001a\u00020 H\u0002J\u0010\u0010&\u001a\u00020$2\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010'\u001a\u00020$2\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010(\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0006H\u0002J&\u0010)\u001a\u00020$2\u0006\u0010!\u001a\u00020\"2\u0006\u0010*\u001a\u00020\u00062\u0006\u0010+\u001a\u00020 2\u0006\u0010,\u001a\u00020-J\u0016\u0010.\u001a\u00020-2\u0006\u0010!\u001a\u00020\"2\u0006\u0010*\u001a\u00020\u0006J\u0006\u0010/\u001a\u00020\u0015J\u001e\u00100\u001a\u00020-2\u0006\u0010!\u001a\u00020\"2\u0006\u0010*\u001a\u00020\u00062\u0006\u0010+\u001a\u00020 J\u0018\u00101\u001a\u00020-2\u0006\u0010!\u001a\u00020\"2\u0006\u00102\u001a\u00020\u0006H\u0002J\u0010\u00103\u001a\u00020-2\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u00104\u001a\u00020-2\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u00105\u001a\u00020-2\u0006\u0010!\u001a\u00020\"H\u0002J\u0018\u00106\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u000e2\u0006\u00108\u001a\u00020 H\u0002J\u0018\u00109\u001a\u00020-2\u0006\u0010!\u001a\u00020\"2\u0006\u00102\u001a\u00020\u0006H\u0002J\u0018\u0010:\u001a\u00020-2\u0006\u0010!\u001a\u00020\"2\u0006\u00102\u001a\u00020\u0006H\u0002J(\u0010;\u001a\u00020-2\u0006\u0010!\u001a\u00020\"2\u0006\u0010<\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\u0012H\u0002J\u0018\u0010?\u001a\u00020-2\u0006\u0010!\u001a\u00020\"2\u0006\u0010+\u001a\u00020 H\u0002J\u0018\u0010@\u001a\u00020-2\u0006\u0010!\u001a\u00020\"2\u0006\u0010+\u001a\u00020 H\u0002J\u0018\u0010A\u001a\u00020-2\u0006\u0010!\u001a\u00020\"2\u0006\u00102\u001a\u00020\u0006H\u0002J\u0018\u0010B\u001a\u00020-2\u0006\u0010!\u001a\u00020\"2\u0006\u0010C\u001a\u00020\u0006H\u0002R#\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/candy/assistant/BrainMacros;", "", "<init>", "()V", "CATEGORIES", "", "", "", "getCATEGORIES", "()Ljava/util/Map;", "PROMPT", "KEY_MACROS", "KEY_REC", "MAX_MACROS", "", "MAX_STEPS", "lock", "recLoaded", "", "recName", "recSteps", "Lorg/json/JSONArray;", "runningName", "IGNORE_PREFIXES", "", "UI_PREFIXES", "SENSITIVE_EXACT", "isSensitiveTool", "tool", "norm", "s", "loadAll", "Lorg/json/JSONObject;", "c", "Landroid/content/Context;", "saveAll", "", "o", "ensureRec", "persistRec", "waitFor", "onToolExecuted", "name", "args", "result", "Lcom/candy/assistant/ActionResult;", "runByName", "declarations", "execute", "recordStart", "nameRaw", "recordStop", "recordStatus", "list", "describeStep", "i", "st", "show", "delete", "rename", "oldRaw", "newRaw", "copy", "editStep", "schedule", "export", "import", "jsonText", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class BrainMacros {
    private static final String KEY_MACROS = "macros_store";
    private static final String KEY_REC = "macro_rec";
    private static final int MAX_MACROS = 30;
    private static final int MAX_STEPS = 60;
    public static final String PROMPT = "\n\nMACROS: 'macro record karo <naam>' / 'ye sikho' -> macro_record_start; user kaam bolta jao aur tum tools chalate jao (har safal kadam record hota hai); 'bas / stop' -> macro_record_stop. 'macro chalao <naam>' / 'morning setup chalao' -> macro_run. Dekhne ko macro_list / macro_show, badalne ko macro_edit_step, naam badalne macro_rename, copy macro_duplicate, roz/kisi time chalane macro_schedule (at 'HH:mm', repeat daily/weekdays/weekly), share ke liye macro_export, lene ke liye macro_import.";
    private static boolean recLoaded;
    private static volatile String recName;
    private static volatile String runningName;
    public static final BrainMacros INSTANCE = new BrainMacros();
    private static final Map<String, Set<String>> CATEGORIES = MapsKt.mapOf(TuplesKt.to("macros", SetsKt.setOf((Object[]) new String[]{"macro_record_start", "macro_record_stop", "macro_record_status", "macro_list", "macro_show", "macro_run", "macro_delete", "macro_rename", "macro_duplicate", "macro_edit_step", "macro_schedule", "macro_export", "macro_import"})));
    private static final Object lock = new Object();
    private static JSONArray recSteps = new JSONArray();
    private static final List<String> IGNORE_PREFIXES = CollectionsKt.listOf((Object[]) new String[]{"macro_", "reminder_", "schedule_", "agent_", "hermes_", "skill_", "plugin_", "confirm_action", "end_session", "get_current_time", "look_at_screen", "describe_screen", "read_screen"});
    private static final List<String> UI_PREFIXES = CollectionsKt.listOf((Object[]) new String[]{"open_", "tap_", "click_", "type_", "scroll", "press_", "whatsapp_", "play_", "search_", "browse_", "toggle_", "swipe", "long_press", "drag", "instagram_", "facebook_", "maps", "navigate", "send_", "fill_", "create_", "unlock", "lock", "wake", "chrome_"});
    private static final Set<String> SENSITIVE_EXACT = SetsKt.setOf((Object[]) new String[]{"make_phone_call", "compose_sms", "send_whatsapp_message", "whatsapp_send_media", "whatsapp_status_text", "whatsapp_status_media", "instagram_story", "facebook_story", "telegram_send", "facebook_post", "instagram_post", "youtube_upload", "reply_to_message", "send_media_to_contact", "send_emergency_location", "send_live_location", "send_location_message", "email_send", "email_reply", "trash_file", "delete_document", "unlock_phone", "emergency_dial", "build_app", "build_project_zip", "play_store", "fill_form"});

    private BrainMacros() {
    }

    public final Map<String, Set<String>> getCATEGORIES() {
        return CATEGORIES;
    }

    public final boolean isSensitiveTool(String tool) {
        Intrinsics.checkNotNullParameter(tool, "tool");
        String t = tool.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(t, "toLowerCase(...)");
        return SENSITIVE_EXACT.contains(t) || StringsKt.contains$default((CharSequence) t, (CharSequence) "send", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) t, (CharSequence) "delete", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) t, (CharSequence) "trash", false, 2, (Object) null) || StringsKt.endsWith$default(t, "_post", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) t, (CharSequence) "upload", false, 2, (Object) null);
    }

    private final String norm(String s) {
        String lowerCase = BrainCore.INSTANCE.clean(s, 40).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    private final JSONObject loadAll(Context c) {
        return BrainCore.INSTANCE.readObj(c, KEY_MACROS);
    }

    private final void saveAll(Context c, JSONObject o) {
        BrainCore.INSTANCE.writeObj(c, KEY_MACROS, o);
    }

    private final void ensureRec(Context c) {
        if (recLoaded) {
            return;
        }
        recLoaded = true;
        JSONObject o = BrainCore.INSTANCE.readObj(c, KEY_REC);
        String n = o.optString("name");
        Intrinsics.checkNotNull(n);
        if (!StringsKt.isBlank(n)) {
            recName = n;
            JSONArray jSONArrayOptJSONArray = o.optJSONArray("steps");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            recSteps = jSONArrayOptJSONArray;
        }
    }

    private final void persistRec(Context c) throws JSONException {
        String n = recName;
        if (n == null) {
            BrainCore.INSTANCE.prefs(c).edit().remove(KEY_REC).apply();
            return;
        }
        BrainCore brainCore = BrainCore.INSTANCE;
        JSONObject jSONObjectPut = new JSONObject().put("name", n).put("steps", recSteps);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        brainCore.writeObj(c, KEY_REC, jSONObjectPut);
    }

    private final int waitFor(String tool) {
        Iterable $this$any$iv = UI_PREFIXES;
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                String it = (String) element$iv;
                if (StringsKt.startsWith$default(tool, it, false, 2, (Object) null)) {
                    z = true;
                    break;
                }
            }
        }
        return z ? 900 : 200;
    }

    public final void onToolExecuted(Context c, String name, JSONObject args, ActionResult result) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(result, "result");
        try {
            if (result.getOk() && !BrainCore.INSTANCE.isAgentThread()) {
                Iterable $this$any$iv = IGNORE_PREFIXES;
                boolean z = false;
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    for (Object element$iv : $this$any$iv) {
                        String it = (String) element$iv;
                        if (StringsKt.startsWith$default(name, it, false, 2, (Object) null)) {
                            z = true;
                            break;
                        }
                    }
                }
                if (z) {
                    return;
                }
                synchronized (lock) {
                    INSTANCE.ensureRec(c);
                    if (recName == null) {
                        return;
                    }
                    if (recSteps.length() >= MAX_STEPS) {
                        return;
                    }
                    recSteps.put(new JSONObject().put("tool", name).put("args", new JSONObject(args.toString())).put("wait_ms", INSTANCE.waitFor(name)));
                    INSTANCE.persistRec(c);
                    Unit unit = Unit.INSTANCE;
                }
            }
        } catch (Throwable th) {
        }
    }

    public final ActionResult runByName(Context c, String name) throws Throwable {
        String str;
        JSONObject m;
        JSONArray steps;
        ActionResult actionResult;
        final Context c2 = c;
        Intrinsics.checkNotNullParameter(c2, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        String n = norm(name);
        JSONObject jSONObjectOptJSONObject = loadAll(c).optJSONObject(n);
        if (jSONObjectOptJSONObject == null) {
            return BrainCore.INSTANCE.fail("Macro '" + n + "' nahi mila. macro_list se naam dekho.");
        }
        JSONObject m2 = jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray = m2.optJSONArray("steps");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        JSONArray steps2 = jSONArrayOptJSONArray;
        if (steps2.length() == 0) {
            return BrainCore.INSTANCE.fail("Macro '" + n + "' me koi step nahi hai.");
        }
        synchronized (lock) {
            try {
                if (runningName != null) {
                    try {
                        return BrainCore.INSTANCE.fail("Macro '" + runningName + "' abhi chal raha hai. Khatam hone do.");
                    } catch (Throwable th) {
                        th = th;
                    }
                } else {
                    runningName = n;
                    Unit unit = Unit.INSTANCE;
                    try {
                        boolean fromAgent = BrainCore.INSTANCE.isAgentThread();
                        int total = steps2.length();
                        ArrayList skipped = new ArrayList();
                        int i = 0;
                        int done = 0;
                        while (i < total) {
                            try {
                                JSONObject st = steps2.optJSONObject(i);
                                if (st == null) {
                                    m = m2;
                                    steps = steps2;
                                } else {
                                    final String tool = st.optString("tool");
                                    Intrinsics.checkNotNull(tool);
                                    if (StringsKt.isBlank(tool)) {
                                        m = m2;
                                        steps = steps2;
                                    } else {
                                        boolean sensitive = isSensitiveTool(tool);
                                        if (!sensitive || !fromAgent) {
                                            JSONObject jSONObjectOptJSONObject2 = st.optJSONObject("args");
                                            if (jSONObjectOptJSONObject2 == null) {
                                                jSONObjectOptJSONObject2 = new JSONObject();
                                            }
                                            final JSONObject a = new JSONObject(jSONObjectOptJSONObject2.toString());
                                            if (sensitive) {
                                                try {
                                                    actionResult = new ActionExecutor(c2).execute(tool, a);
                                                } catch (Throwable e) {
                                                    String message = e.getMessage();
                                                    if (message == null) {
                                                        message = e.getClass().getSimpleName();
                                                    }
                                                    String str2 = message;
                                                    Intrinsics.checkNotNull(str2);
                                                    actionResult = new ActionResult(false, str2);
                                                }
                                            } else {
                                                actionResult = (ActionResult) BrainCore.INSTANCE.asAgent(new Function0() { // from class: com.candy.assistant.BrainMacros$$ExternalSyntheticLambda0
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return BrainMacros.runByName$lambda$4(c2, tool, a);
                                                    }
                                                });
                                            }
                                            ActionResult r = actionResult;
                                            if (r.getOk()) {
                                                m = m2;
                                                steps = steps2;
                                                done++;
                                                try {
                                                    int w = RangesKt.coerceIn(st.optInt("wait_ms", waitFor(tool)), 0, 15000);
                                                    if (w > 0) {
                                                        try {
                                                            Thread.sleep(w);
                                                        } catch (InterruptedException e2) {
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                }
                                            } else {
                                                try {
                                                    ActionResult actionResultFail = BrainCore.INSTANCE.fail("Macro '" + n + "' ruk gaya: step " + (i + 1) + "/" + total + " " + tool + " fail hua: " + BrainCore.INSTANCE.clean(r.getMessage(), 160) + ". User ko sach batao.");
                                                    synchronized (lock) {
                                                        runningName = null;
                                                        Unit unit2 = Unit.INSTANCE;
                                                    }
                                                    return actionResultFail;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                }
                                            }
                                            synchronized (lock) {
                                                runningName = null;
                                                Unit unit3 = Unit.INSTANCE;
                                            }
                                            throw th;
                                        }
                                        try {
                                            skipped.add((i + 1) + ":" + tool);
                                            m = m2;
                                            steps = steps2;
                                        } catch (Throwable th4) {
                                            th = th4;
                                        }
                                    }
                                }
                                i++;
                                c2 = c;
                                m2 = m;
                                steps2 = steps;
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        }
                        if (skipped.isEmpty()) {
                            str = "";
                        } else {
                            str = " Ye sensitive step(s) background me skip kiye (messaging/delete): " + CollectionsKt.joinToString$default(skipped, null, null, null, 0, null, null, 63, null) + ".";
                        }
                        String extra = str;
                        synchronized (lock) {
                            try {
                                try {
                                    try {
                                        JSONObject all = INSTANCE.loadAll(c);
                                        JSONObject cur = all.optJSONObject(n);
                                        if (cur != null) {
                                            cur.put("runs", cur.optInt("runs", 0) + 1);
                                            cur.put("last_run", System.currentTimeMillis());
                                            INSTANCE.saveAll(c, all);
                                        }
                                        Unit unit4 = Unit.INSTANCE;
                                        ActionResult actionResultOk = BrainCore.INSTANCE.ok("Macro '" + n + "' poora chala: " + done + "/" + total + " step ho gaye." + extra + " Chhote vakya me user ko batao.");
                                        synchronized (lock) {
                                            runningName = null;
                                            Unit unit5 = Unit.INSTANCE;
                                        }
                                        return actionResultOk;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        throw th;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                            }
                        }
                    } catch (Throwable th9) {
                        th = th9;
                    }
                }
            } catch (Throwable th10) {
                th = th10;
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActionResult runByName$lambda$4(Context $c, String $tool, JSONObject $a) {
        ActionExecutor actionExecutor = new ActionExecutor($c);
        Intrinsics.checkNotNull($tool);
        return actionExecutor.execute($tool, $a);
    }

    public final JSONArray declarations() throws JSONException {
        JSONObject nameP = new JSONObject().put("name", BrainCore.INSTANCE.str("Macro name"));
        return BrainCore.INSTANCE.declList(BrainCore.INSTANCE.decl("macro_record_start", "Start recording a macro: every tool Candy then runs successfully becomes a step.", nameP, CollectionsKt.listOf("name")), BrainCore.decl$default(BrainCore.INSTANCE, "macro_record_stop", "Stop recording and save the macro.", null, null, 12, null), BrainCore.decl$default(BrainCore.INSTANCE, "macro_record_status", "Tell whether a macro is being recorded and how many steps so far.", null, null, 12, null), BrainCore.decl$default(BrainCore.INSTANCE, "macro_list", "List saved macros.", null, null, 12, null), BrainCore.INSTANCE.decl("macro_show", "Show the numbered steps of a macro.", nameP, CollectionsKt.listOf("name")), BrainCore.INSTANCE.decl("macro_run", "Run a saved macro by name.", nameP, CollectionsKt.listOf("name")), BrainCore.INSTANCE.decl("macro_delete", "Delete a macro.", nameP, CollectionsKt.listOf("name")), BrainCore.INSTANCE.decl("macro_rename", "Rename a macro.", new JSONObject().put("name", BrainCore.INSTANCE.str("Current name")).put("new_name", BrainCore.INSTANCE.str("New name")), CollectionsKt.listOf((Object[]) new String[]{"name", "new_name"})), BrainCore.INSTANCE.decl("macro_duplicate", "Copy a macro under a new name.", new JSONObject().put("name", BrainCore.INSTANCE.str("Existing macro")).put("new_name", BrainCore.INSTANCE.str("Name of the copy")), CollectionsKt.listOf((Object[]) new String[]{"name", "new_name"})), BrainCore.INSTANCE.decl("macro_edit_step", "Edit one step (1-based) of a macro: remove, replace, insert_before, insert_after or set_wait.", new JSONObject().put("name", BrainCore.INSTANCE.str("Macro name")).put("step", BrainCore.INSTANCE.m46int("Step number, 1-based")).put("action", BrainCore.INSTANCE.strEnum("What to do", "remove", "replace", "insert_before", "insert_after", "set_wait")).put("tool", BrainCore.INSTANCE.str("Tool name for replace/insert")).put("args_json", BrainCore.INSTANCE.str("Tool arguments as JSON text")).put("wait_ms", BrainCore.INSTANCE.m46int("Wait after the step, ms (set_wait)")), CollectionsKt.listOf((Object[]) new String[]{"name", "step", "action"})), BrainCore.INSTANCE.decl("macro_schedule", "Run a macro at a time, once or repeating.", new JSONObject().put("name", BrainCore.INSTANCE.str("Macro name")).put("at", BrainCore.INSTANCE.str("'HH:mm' or 'YYYY-MM-DD HH:mm' (local time)")).put("repeat", BrainCore.INSTANCE.strEnum("Repeat", "none", "daily", "weekdays", "weekly")), CollectionsKt.listOf((Object[]) new String[]{"name", "at"})), BrainCore.INSTANCE.decl("macro_export", "Export a macro as JSON text and open the share sheet.", nameP, CollectionsKt.listOf("name")), BrainCore.INSTANCE.decl("macro_import", "Import a macro from JSON text (made by macro_export).", new JSONObject().put("json", BrainCore.INSTANCE.str("Macro JSON")), CollectionsKt.listOf("json")));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final ActionResult execute(Context c, String name, JSONObject args) {
        ActionResult actionResultFail;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            switch (name) {
                case "macro_delete":
                    String strOptString = args.optString("name");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    actionResultFail = delete(c, strOptString);
                    break;
                case "macro_export":
                    String strOptString2 = args.optString("name");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    actionResultFail = export(c, strOptString2);
                    break;
                case "macro_import":
                    String strOptString3 = args.optString("json");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    actionResultFail = m53import(c, strOptString3);
                    break;
                case "macro_schedule":
                    actionResultFail = schedule(c, args);
                    break;
                case "macro_rename":
                    String strOptString4 = args.optString("name");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    String strOptString5 = args.optString("new_name");
                    Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                    actionResultFail = rename(c, strOptString4, strOptString5, false);
                    break;
                case "macro_list":
                    actionResultFail = list(c);
                    break;
                case "macro_show":
                    String strOptString6 = args.optString("name");
                    Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                    actionResultFail = show(c, strOptString6);
                    break;
                case "macro_record_stop":
                    actionResultFail = recordStop(c);
                    break;
                case "macro_run":
                    String strOptString7 = args.optString("name");
                    Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                    actionResultFail = runByName(c, strOptString7);
                    break;
                case "macro_duplicate":
                    String strOptString8 = args.optString("name");
                    Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
                    String strOptString9 = args.optString("new_name");
                    Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
                    actionResultFail = rename(c, strOptString8, strOptString9, true);
                    break;
                case "macro_record_status":
                    actionResultFail = recordStatus(c);
                    break;
                case "macro_edit_step":
                    actionResultFail = editStep(c, args);
                    break;
                case "macro_record_start":
                    String strOptString10 = args.optString("name");
                    Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
                    actionResultFail = recordStart(c, strOptString10);
                    break;
                default:
                    actionResultFail = BrainCore.INSTANCE.fail("Unknown macro action: " + name);
                    break;
            }
            return actionResultFail;
        } catch (Throwable e) {
            BrainCore brainCore = BrainCore.INSTANCE;
            String simpleName = e.getClass().getSimpleName();
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            return brainCore.fail("Macro kaam fail hua (" + simpleName + ": " + message + "). User ko batao.");
        }
    }

    private final ActionResult recordStart(Context c, String nameRaw) {
        String n = norm(nameRaw);
        if (n.length() < 2) {
            return BrainCore.INSTANCE.fail("Macro ka naam chahiye. User se poochho.");
        }
        synchronized (lock) {
            INSTANCE.ensureRec(c);
            String cur = recName;
            if (cur != null) {
                return BrainCore.INSTANCE.fail("Recording pehle se chal rahi hai ('" + cur + "'). Pehle macro_record_stop karo.");
            }
            recName = n;
            recSteps = new JSONArray();
            INSTANCE.persistRec(c);
            Unit unit = Unit.INSTANCE;
            return BrainCore.INSTANCE.ok("Macro '" + n + "' ki recording shuru. Ab jo kaam bolega wo step ban kar save hoga; 'bas' bole to macro_record_stop call karo. Chhote vakya me bolo.");
        }
    }

    private final ActionResult recordStop(Context c) {
        synchronized (lock) {
            INSTANCE.ensureRec(c);
            String cur = recName;
            if (cur == null) {
                return BrainCore.INSTANCE.fail("Abhi koi recording nahi chal rahi.");
            }
            JSONArray jSONArray = recSteps;
            recName = null;
            recSteps = new JSONArray();
            INSTANCE.persistRec(c);
            Unit unit = Unit.INSTANCE;
            if (jSONArray.length() == 0) {
                return BrainCore.INSTANCE.fail("Recording me koi step nahi aaya, macro save nahi hua.");
            }
            synchronized (lock) {
                JSONObject all = INSTANCE.loadAll(c);
                if (!all.has(cur) && all.length() >= 30) {
                    return BrainCore.INSTANCE.fail("Macro limit (30) poori. Koi purana macro_delete karo.");
                }
                all.put(cur, new JSONObject().put("name", cur).put("steps", jSONArray).put("created", System.currentTimeMillis()).put("runs", 0));
                INSTANCE.saveAll(c, all);
                Unit unit2 = Unit.INSTANCE;
                return BrainCore.INSTANCE.ok("Macro '" + ((Object) cur) + "' save ho gaya: " + jSONArray.length() + " step. Chhote vakya me confirm karo.");
            }
        }
    }

    private final ActionResult recordStatus(Context c) {
        synchronized (lock) {
            INSTANCE.ensureRec(c);
            String cur = recName;
            if (cur == null) {
                return BrainCore.INSTANCE.ok("Koi recording nahi chal rahi.");
            }
            return BrainCore.INSTANCE.ok("Recording chal rahi hai: '" + cur + "', " + recSteps.length() + " step ab tak.");
        }
    }

    private final ActionResult list(Context c) {
        JSONObject all = loadAll(c);
        if (all.length() == 0) {
            return BrainCore.INSTANCE.ok("Koi macro saved nahi hai.");
        }
        StringBuilder sb = new StringBuilder("Macros:\n");
        Iterator<String> itKeys = all.keys();
        ArrayList names = new ArrayList();
        while (itKeys.hasNext()) {
            names.add(itKeys.next());
        }
        CollectionsKt.sort(names);
        Iterator it = names.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String k = (String) next;
            JSONObject m = all.optJSONObject(k);
            if (m != null) {
                StringBuilder sbAppend = sb.append("- ").append(k).append(" (");
                JSONArray jSONArrayOptJSONArray = m.optJSONArray("steps");
                sbAppend.append(jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0).append(" step, ").append(m.optInt("runs", 0)).append(" baar chala)\n");
            }
        }
        BrainCore brainCore = BrainCore.INSTANCE;
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return brainCore.ok(StringsKt.trim((CharSequence) string).toString());
    }

    private final String describeStep(int i, JSONObject st) {
        int i2 = i + 1;
        String strOptString = st.optString("tool");
        JSONObject jSONObjectOptJSONObject = st.optJSONObject("args");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        String string = jSONObjectOptJSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return i2 + ") " + strOptString + " " + StringsKt.take(string, 120) + " [wait " + st.optInt("wait_ms", 0) + "ms]";
    }

    private final ActionResult show(Context c, String nameRaw) {
        String n = norm(nameRaw);
        JSONObject m = loadAll(c).optJSONObject(n);
        if (m == null) {
            return BrainCore.INSTANCE.fail("Macro '" + n + "' nahi mila.");
        }
        JSONArray steps = m.optJSONArray("steps");
        if (steps == null) {
            steps = new JSONArray();
        }
        StringBuilder sb = new StringBuilder("Macro '" + n + "':\n");
        int length = steps.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = steps.optJSONObject(i);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            sb.append(describeStep(i, jSONObjectOptJSONObject)).append('\n');
        }
        BrainCore brainCore = BrainCore.INSTANCE;
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return brainCore.ok(StringsKt.trim((CharSequence) string).toString());
    }

    private final ActionResult delete(Context c, String nameRaw) {
        String n = norm(nameRaw);
        synchronized (lock) {
            JSONObject all = INSTANCE.loadAll(c);
            if (!all.has(n)) {
                return BrainCore.INSTANCE.fail("Macro '" + n + "' nahi mila.");
            }
            all.remove(n);
            INSTANCE.saveAll(c, all);
            Unit unit = Unit.INSTANCE;
            return BrainCore.INSTANCE.ok("Macro '" + n + "' delete ho gaya.");
        }
    }

    private final ActionResult rename(Context c, String oldRaw, String newRaw, boolean copy) {
        StringBuilder sb;
        StringBuilder sbAppend;
        String str;
        String o = norm(oldRaw);
        String nn = norm(newRaw);
        if (nn.length() < 2) {
            return BrainCore.INSTANCE.fail("Naya naam chahiye.");
        }
        synchronized (lock) {
            JSONObject all = INSTANCE.loadAll(c);
            JSONObject m = all.optJSONObject(o);
            if (m == null) {
                return BrainCore.INSTANCE.fail("Macro '" + o + "' nahi mila.");
            }
            if (all.has(nn)) {
                return BrainCore.INSTANCE.fail("'" + nn + "' naam ka macro pehle se hai.");
            }
            if (copy && all.length() >= 30) {
                return BrainCore.INSTANCE.fail("Macro limit (30) poori.");
            }
            JSONObject clone = new JSONObject(m.toString()).put("name", nn).put("runs", 0).put("created", System.currentTimeMillis());
            all.put(nn, clone);
            if (!copy) {
                all.remove(o);
            }
            INSTANCE.saveAll(c, all);
            Unit unit = Unit.INSTANCE;
            BrainCore brainCore = BrainCore.INSTANCE;
            if (copy) {
                sb = new StringBuilder();
                sbAppend = sb.append("Macro '").append(o).append("' ki copy '").append(nn);
                str = "' naam se ban gayi.";
            } else {
                sb = new StringBuilder();
                sbAppend = sb.append("Macro ka naam '").append(o).append("' se '").append(nn);
                str = "' ho gaya.";
            }
            return brainCore.ok(sbAppend.append(str).toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0168 A[Catch: all -> 0x01b4, TRY_LEAVE, TryCatch #0 {all -> 0x01b4, blocks: (B:50:0x0130, B:94:0x01da, B:53:0x0140, B:63:0x0168, B:66:0x0172, B:68:0x0178, B:71:0x0182, B:73:0x018a, B:78:0x019f, B:80:0x01a7, B:83:0x01b1, B:74:0x018e, B:76:0x0196, B:77:0x019a, B:56:0x014b, B:59:0x0156), top: B:117:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0172 A[Catch: all -> 0x01b4, TRY_ENTER, TryCatch #0 {all -> 0x01b4, blocks: (B:50:0x0130, B:94:0x01da, B:53:0x0140, B:63:0x0168, B:66:0x0172, B:68:0x0178, B:71:0x0182, B:73:0x018a, B:78:0x019f, B:80:0x01a7, B:83:0x01b1, B:74:0x018e, B:76:0x0196, B:77:0x019a, B:56:0x014b, B:59:0x0156), top: B:117:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0178 A[Catch: all -> 0x01b4, TRY_LEAVE, TryCatch #0 {all -> 0x01b4, blocks: (B:50:0x0130, B:94:0x01da, B:53:0x0140, B:63:0x0168, B:66:0x0172, B:68:0x0178, B:71:0x0182, B:73:0x018a, B:78:0x019f, B:80:0x01a7, B:83:0x01b1, B:74:0x018e, B:76:0x0196, B:77:0x019a, B:56:0x014b, B:59:0x0156), top: B:117:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0182 A[Catch: all -> 0x01b4, TRY_ENTER, TryCatch #0 {all -> 0x01b4, blocks: (B:50:0x0130, B:94:0x01da, B:53:0x0140, B:63:0x0168, B:66:0x0172, B:68:0x0178, B:71:0x0182, B:73:0x018a, B:78:0x019f, B:80:0x01a7, B:83:0x01b1, B:74:0x018e, B:76:0x0196, B:77:0x019a, B:56:0x014b, B:59:0x0156), top: B:117:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x018a A[Catch: all -> 0x01b4, TryCatch #0 {all -> 0x01b4, blocks: (B:50:0x0130, B:94:0x01da, B:53:0x0140, B:63:0x0168, B:66:0x0172, B:68:0x0178, B:71:0x0182, B:73:0x018a, B:78:0x019f, B:80:0x01a7, B:83:0x01b1, B:74:0x018e, B:76:0x0196, B:77:0x019a, B:56:0x014b, B:59:0x0156), top: B:117:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x018e A[Catch: all -> 0x01b4, TryCatch #0 {all -> 0x01b4, blocks: (B:50:0x0130, B:94:0x01da, B:53:0x0140, B:63:0x0168, B:66:0x0172, B:68:0x0178, B:71:0x0182, B:73:0x018a, B:78:0x019f, B:80:0x01a7, B:83:0x01b1, B:74:0x018e, B:76:0x0196, B:77:0x019a, B:56:0x014b, B:59:0x0156), top: B:117:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0196 A[Catch: all -> 0x01b4, TryCatch #0 {all -> 0x01b4, blocks: (B:50:0x0130, B:94:0x01da, B:53:0x0140, B:63:0x0168, B:66:0x0172, B:68:0x0178, B:71:0x0182, B:73:0x018a, B:78:0x019f, B:80:0x01a7, B:83:0x01b1, B:74:0x018e, B:76:0x0196, B:77:0x019a, B:56:0x014b, B:59:0x0156), top: B:117:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x019a A[Catch: all -> 0x01b4, TryCatch #0 {all -> 0x01b4, blocks: (B:50:0x0130, B:94:0x01da, B:53:0x0140, B:63:0x0168, B:66:0x0172, B:68:0x0178, B:71:0x0182, B:73:0x018a, B:78:0x019f, B:80:0x01a7, B:83:0x01b1, B:74:0x018e, B:76:0x0196, B:77:0x019a, B:56:0x014b, B:59:0x0156), top: B:117:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01a7 A[Catch: all -> 0x01b4, TRY_LEAVE, TryCatch #0 {all -> 0x01b4, blocks: (B:50:0x0130, B:94:0x01da, B:53:0x0140, B:63:0x0168, B:66:0x0172, B:68:0x0178, B:71:0x0182, B:73:0x018a, B:78:0x019f, B:80:0x01a7, B:83:0x01b1, B:74:0x018e, B:76:0x0196, B:77:0x019a, B:56:0x014b, B:59:0x0156), top: B:117:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01b1 A[Catch: all -> 0x01b4, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x01b4, blocks: (B:50:0x0130, B:94:0x01da, B:53:0x0140, B:63:0x0168, B:66:0x0172, B:68:0x0178, B:71:0x0182, B:73:0x018a, B:78:0x019f, B:80:0x01a7, B:83:0x01b1, B:74:0x018e, B:76:0x0196, B:77:0x019a, B:56:0x014b, B:59:0x0156), top: B:117:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01da A[Catch: all -> 0x01b4, LOOP:1: B:92:0x01d4->B:94:0x01da, LOOP_END, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x01b4, blocks: (B:50:0x0130, B:94:0x01da, B:53:0x0140, B:63:0x0168, B:66:0x0172, B:68:0x0178, B:71:0x0182, B:73:0x018a, B:78:0x019f, B:80:0x01a7, B:83:0x01b1, B:74:0x018e, B:76:0x0196, B:77:0x019a, B:56:0x014b, B:59:0x0156), top: B:117:0x00f6 }] */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x015e, code lost:
    
        if (r0.equals("insert_before") == false) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final ActionResult editStep(Context c, JSONObject args) throws Throwable {
        int step;
        JSONArray out;
        Iterator it;
        JSONObject s;
        String n = norm(args.optString("name"));
        int step2 = args.optInt("step", 0);
        String strOptString = args.optString("action");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String action = strOptString.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(action, "toLowerCase(...)");
        String strOptString2 = args.optString("tool");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String tool = StringsKt.trim((CharSequence) strOptString2).toString();
        String strOptString3 = args.optString("args_json");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String argsText = StringsKt.trim((CharSequence) strOptString3).toString();
        synchronized (lock) {
            int i = 0;
            try {
                JSONObject all = INSTANCE.loadAll(c);
                JSONObject m = all.optJSONObject(n);
                try {
                    if (m == null) {
                        return BrainCore.INSTANCE.fail("Macro '" + n + "' nahi mila.");
                    }
                    JSONArray old = m.optJSONArray("steps");
                    if (old == null) {
                        old = new JSONArray();
                    }
                    ArrayList list = new ArrayList();
                    int i2 = 0;
                    int length = old.length();
                    while (i2 < length) {
                        JSONObject it2 = old.optJSONObject(i2);
                        if (it2 != null) {
                            it2 = null;
                            list.add(it2);
                        }
                        i2++;
                        i = i;
                    }
                    try {
                        if (step2 < 1 || step2 > list.size()) {
                            return BrainCore.INSTANCE.fail("Step number 1 se " + list.size() + " ke beech chahiye.");
                        }
                        int idx = step2 - 1;
                        boolean badTool = StringsKt.startsWith$default(tool, "macro_", false, 2, (Object) null) || StringsKt.startsWith$default(tool, "schedule_", false, 2, (Object) null) || StringsKt.startsWith$default(tool, "reminder_", false, 2, (Object) null);
                        try {
                            switch (action.hashCode()) {
                                case -934610812:
                                    step = step2;
                                    try {
                                        if (!action.equals("remove")) {
                                            return BrainCore.INSTANCE.fail("action: remove, replace, insert_before, insert_after ya set_wait.");
                                        }
                                        list.remove(idx);
                                        out = new JSONArray();
                                        it = list.iterator();
                                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                        while (it.hasNext()) {
                                            Object next = it.next();
                                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                            out.put((JSONObject) next);
                                        }
                                        m.put("steps", out);
                                        INSTANCE.saveAll(c, all);
                                        return BrainCore.INSTANCE.ok("Macro '" + n + "' ka step " + step + " badal gaya (" + action + "). Ab " + list.size() + " step hain.");
                                    } catch (Throwable th) {
                                        th = th;
                                    }
                                    break;
                                case -860575803:
                                    step = step2;
                                    break;
                                case 1079737558:
                                    step = step2;
                                    if (!action.equals("insert_after")) {
                                        return BrainCore.INSTANCE.fail("action: remove, replace, insert_before, insert_after ya set_wait.");
                                    }
                                    if (badTool) {
                                        return BrainCore.INSTANCE.fail("Macro me macro/schedule/reminder tool nahi daal sakte.");
                                    }
                                    s = editStep$lambda$14$newStep(tool, argsText);
                                    if (s == null) {
                                        return BrainCore.INSTANCE.fail("Valid tool aur args_json (JSON) chahiye.");
                                    }
                                    if (Intrinsics.areEqual(action, "replace")) {
                                        list.set(idx, s);
                                    } else if (Intrinsics.areEqual(action, "insert_before")) {
                                        list.add(idx, s);
                                    } else {
                                        list.add(idx + 1, s);
                                    }
                                    if (list.size() > MAX_STEPS) {
                                        return BrainCore.INSTANCE.fail("Macro me max 60 step ho sakte hain.");
                                    }
                                    Unit unit = Unit.INSTANCE;
                                    out = new JSONArray();
                                    it = list.iterator();
                                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                    while (it.hasNext()) {
                                        Object next2 = it.next();
                                        Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                                        out.put((JSONObject) next2);
                                    }
                                    m.put("steps", out);
                                    INSTANCE.saveAll(c, all);
                                    return BrainCore.INSTANCE.ok("Macro '" + n + "' ka step " + step + " badal gaya (" + action + "). Ab " + list.size() + " step hain.");
                                case 1094496948:
                                    step = step2;
                                    if (!action.equals("replace")) {
                                        return BrainCore.INSTANCE.fail("action: remove, replace, insert_before, insert_after ya set_wait.");
                                    }
                                    if (badTool) {
                                        return BrainCore.INSTANCE.fail("Macro me macro/schedule/reminder tool nahi daal sakte.");
                                    }
                                    s = editStep$lambda$14$newStep(tool, argsText);
                                    if (s == null) {
                                        return BrainCore.INSTANCE.fail("Valid tool aur args_json (JSON) chahiye.");
                                    }
                                    if (Intrinsics.areEqual(action, "replace")) {
                                        list.set(idx, s);
                                    } else if (Intrinsics.areEqual(action, "insert_before")) {
                                        list.add(idx, s);
                                    } else {
                                        list.add(idx + 1, s);
                                    }
                                    if (list.size() > MAX_STEPS) {
                                        return BrainCore.INSTANCE.fail("Macro me max 60 step ho sakte hain.");
                                    }
                                    Unit unit2 = Unit.INSTANCE;
                                    out = new JSONArray();
                                    it = list.iterator();
                                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                    while (it.hasNext()) {
                                        Object next3 = it.next();
                                        Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
                                        out.put((JSONObject) next3);
                                    }
                                    m.put("steps", out);
                                    INSTANCE.saveAll(c, all);
                                    return BrainCore.INSTANCE.ok("Macro '" + n + "' ka step " + step + " badal gaya (" + action + "). Ab " + list.size() + " step hain.");
                                case 1415641906:
                                    try {
                                        if (!action.equals("set_wait")) {
                                            return BrainCore.INSTANCE.fail("action: remove, replace, insert_before, insert_after ya set_wait.");
                                        }
                                        if (!args.has("wait_ms")) {
                                            return BrainCore.INSTANCE.fail("wait_ms chahiye.");
                                        }
                                        step = step2;
                                        ((JSONObject) list.get(idx)).put("wait_ms", RangesKt.coerceIn(args.optInt("wait_ms"), 0, 15000));
                                        out = new JSONArray();
                                        it = list.iterator();
                                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                        while (it.hasNext()) {
                                            Object next4 = it.next();
                                            Intrinsics.checkNotNullExpressionValue(next4, "next(...)");
                                            out.put((JSONObject) next4);
                                        }
                                        m.put("steps", out);
                                        INSTANCE.saveAll(c, all);
                                        return BrainCore.INSTANCE.ok("Macro '" + n + "' ka step " + step + " badal gaya (" + action + "). Ab " + list.size() + " step hain.");
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    break;
                                default:
                                    return BrainCore.INSTANCE.fail("action: remove, replace, insert_before, insert_after ya set_wait.");
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
            }
            throw th;
        }
    }

    private static final JSONObject editStep$lambda$14$newStep(String tool, String argsText) {
        if (StringsKt.isBlank(tool)) {
            return null;
        }
        try {
            JSONObject a = StringsKt.isBlank(argsText) ? new JSONObject() : new JSONObject(argsText);
            return new JSONObject().put("tool", tool).put("args", a).put("wait_ms", INSTANCE.waitFor(tool));
        } catch (Exception e) {
            return null;
        }
    }

    private final ActionResult schedule(Context c, JSONObject args) {
        String n = norm(args.optString("name"));
        if (loadAll(c).optJSONObject(n) == null) {
            return BrainCore.INSTANCE.fail("Macro '" + n + "' nahi mila.");
        }
        Long when = BrainScheduler.INSTANCE.parseWhen(args.optString("at"), 0);
        if (when == null) {
            return BrainCore.INSTANCE.fail("Time samajh nahi aaya. 'HH:mm' ya 'YYYY-MM-DD HH:mm' (future) do.");
        }
        long at = when.longValue();
        String repeat = BrainScheduler.INSTANCE.normRepeat(args.optString("repeat"));
        return BrainScheduler.INSTANCE.addItem(c, "macro", "macro " + n, "", new JSONObject(), n, at, repeat);
    }

    private final ActionResult export(Context c, String nameRaw) throws JSONException {
        String n = norm(nameRaw);
        JSONObject m = loadAll(c).optJSONObject(n);
        if (m == null) {
            return BrainCore.INSTANCE.fail("Macro '" + n + "' nahi mila.");
        }
        JSONObject jSONObjectPut = new JSONObject().put("candy_macro", 1).put("name", n);
        JSONArray jSONArrayOptJSONArray = m.optJSONArray("steps");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        String json = jSONObjectPut.put("steps", jSONArrayOptJSONArray).toString();
        Intrinsics.checkNotNullExpressionValue(json, "toString(...)");
        boolean shared = false;
        try {
            Intent send = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", json).putExtra("android.intent.extra.SUBJECT", "Candy macro: " + n);
            Intrinsics.checkNotNullExpressionValue(send, "putExtra(...)");
            Intent chooser = Intent.createChooser(send, "Macro share karo").addFlags(268435456);
            Intrinsics.checkNotNullExpressionValue(chooser, "addFlags(...)");
            c.getApplicationContext().startActivity(chooser);
            shared = true;
        } catch (Throwable th) {
        }
        return BrainCore.INSTANCE.ok((shared ? "Share sheet khul gayi. " : "Share sheet nahi khul paayi. ") + "Macro JSON:\n" + StringsKt.take(json, 3500));
    }

    /* JADX INFO: renamed from: import, reason: not valid java name */
    private final ActionResult m53import(Context c, String jsonText) throws JSONException {
        try {
            JSONObject o = new JSONObject(StringsKt.trim((CharSequence) jsonText).toString());
            String n = norm(o.optString("name"));
            JSONArray src = o.optJSONArray("steps");
            if (src == null) {
                return BrainCore.INSTANCE.fail("JSON me steps nahi mile.");
            }
            if (n.length() < 2) {
                return BrainCore.INSTANCE.fail("JSON me macro ka naam nahi hai.");
            }
            JSONArray steps = new JSONArray();
            int iMin = Math.min(src.length(), MAX_STEPS);
            for (int i = 0; i < iMin; i++) {
                JSONObject s = src.optJSONObject(i);
                if (s != null) {
                    String strOptString = s.optString("tool");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String tool = StringsKt.trim((CharSequence) strOptString).toString();
                    if (!StringsKt.isBlank(tool) && !StringsKt.startsWith$default(tool, "macro_", false, 2, (Object) null) && !StringsKt.startsWith$default(tool, "schedule_", false, 2, (Object) null) && !StringsKt.startsWith$default(tool, "reminder_", false, 2, (Object) null)) {
                        JSONObject jSONObjectPut = new JSONObject().put("tool", tool);
                        JSONObject jSONObjectOptJSONObject = s.optJSONObject("args");
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = new JSONObject();
                        }
                        steps.put(jSONObjectPut.put("args", jSONObjectOptJSONObject).put("wait_ms", RangesKt.coerceIn(s.optInt("wait_ms", waitFor(tool)), 0, 15000)));
                    }
                }
            }
            int i2 = steps.length();
            if (i2 == 0) {
                return BrainCore.INSTANCE.fail("Koi valid step nahi mila.");
            }
            synchronized (lock) {
                JSONObject all = INSTANCE.loadAll(c);
                if (all.has(n)) {
                    return BrainCore.INSTANCE.fail("'" + n + "' naam ka macro pehle se hai. Pehle delete ya rename karo.");
                }
                if (all.length() >= 30) {
                    return BrainCore.INSTANCE.fail("Macro limit (30) poori.");
                }
                all.put(n, new JSONObject().put("name", n).put("steps", steps).put("created", System.currentTimeMillis()).put("runs", 0));
                INSTANCE.saveAll(c, all);
                Unit unit = Unit.INSTANCE;
                return BrainCore.INSTANCE.ok("Macro '" + n + "' import ho gaya (" + steps.length() + " step). Pehli baar chalane se pehle macro_show se dekh lo. Chhote vakya me batao.");
            }
        } catch (Exception e) {
            return BrainCore.INSTANCE.fail("JSON samajh nahi aaya.");
        }
    }
}

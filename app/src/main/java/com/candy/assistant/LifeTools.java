package com.candy.assistant;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.BatteryManager;
import android.provider.CalendarContract;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: LifeTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0002¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0006H\u0002J \u0010\u0013\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0011H\u0002J\u0018\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u001d\u0010\u0017\u001a\n \f*\u0004\u0018\u00010\u001b0\u001b2\u0006\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010\u001dJ\u001d\u0010\u001e\u001a\n \f*\u0004\u0018\u00010\u001b0\u001b2\u0006\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010\u001dJ\u001d\u0010\u001f\u001a\n \f*\u0004\u0018\u00010\u001b0\u001b2\u0006\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010\u001dJ2\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\u001b2\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060%H\u0002J\u0006\u0010&\u001a\u00020\u0011J\u001e\u0010'\u001a\u00020(2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u001bJ \u0010*\u001a\u00020(2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u0006H\u0002J\u0018\u0010-\u001a\u00020(2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020/H\u0002J\u0018\u00100\u001a\u00020(2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u0006H\u0002J(\u00101\u001a\u00020(2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u00062\u0006\u00103\u001a\u00020/H\u0002J\u0018\u00104\u001a\u00020(2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u00105\u001a\u00020\u0006H\u0002J\u0010\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u0006H\u0002J(\u00109\u001a\u00020(2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u0006H\u0002J\u0010\u0010>\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020;H\u0002J\u0018\u0010?\u001a\u00020;2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010@\u001a\u000207H\u0002J\u0018\u0010A\u001a\u00020(2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u00108\u001a\u00020\u0006H\u0002J\u0010\u0010B\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0002J0\u0010C\u001a\u00020(2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u00062\u0006\u0010D\u001a\u00020\u00062\u0006\u0010E\u001a\u00020\u00062\u0006\u0010F\u001a\u00020\u0019H\u0002J\u0010\u0010G\u001a\u00020(2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/candy/assistant/LifeTools;", "", "<init>", "()V", "NAMES", "", "", "getNAMES", "()Ljava/util/Set;", "PROMPT", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "c", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "read", "Lorg/json/JSONArray;", "key", "write", "", "a", "clean", "s", "max", "", "lock", "Lorg/json/JSONObject;", "d", "(Ljava/lang/String;)Lorg/json/JSONObject;", "n", "bl", "decl", "name", "desc", "props", "req", "", "declarations", "execute", "Lcom/candy/assistant/ActionResult;", "args", "addTask", "text", "due", "listTasks", "includeDone", "", "completeTask", "saveNote", "title", "secret", "findNotes", "query", "startOf", "", "period", "addExpense", "amount", "", "category", "note", "fmt", "total", "since", "expenseSummary", "briefing", "addCalendarEvent", "date", "time", "minutes", "emergencyDial", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class LifeTools {
    public static final String PROMPT = "\n\nLIFE: TASKS: 'task add karo ...', 'kal ye karna hai' -> add_task (due me jab bataye). 'mere tasks kya hain' -> list_tasks. 'ho gaya' -> complete_task. NOTES: 'ye yaad rakhna / note kar lo' -> save_note (secret=true agar password, PIN, private ya user 'secret' bole). 'wo note kya tha' -> find_notes. EXPENSE: 'maine 200 rupaye chai pe kharch kiye' -> add_expense(amount, category, note). 'aaj / is hafte / is mahine kitna kharch hua' -> expense_summary. BRIEFING: 'good morning', 'aaj ka briefing', 'aaj kya hai' -> daily_briefing call karo, phir 4-5 chhote vakyon me bolo: tarikh/samay, tasks, naye zaroori messages (VIP aur [KAAM] pehle), kharch. Mausam poochhe to browse_web se dekho. Lamba mat bolo. CALENDAR: 'kal 5 baje meeting daal do' -> add_calendar_event (date YYYY-MM-DD, time HH:mm 24-hour); calendar khulega, user Save dabata hai, ye bata do. EMERGENCY: 'emergency', 'bachao', 'help' -> pehle send_emergency_location call karo, phir emergency_dial. Shaant, chhote vakya me bolo. SCREEN HELP: 'isko translate karo', 'ye kya likha hai', 'is message ka reply likh do' -> pehle look_at_screen / describe_screen se screen padho, phir translate/samjhao/reply ka draft do; user bole tabhi type karo.";
    public static final LifeTools INSTANCE = new LifeTools();
    private static final Set<String> NAMES = SetsKt.setOf((Object[]) new String[]{"add_task", "list_tasks", "complete_task", "save_note", "find_notes", "add_expense", "expense_summary", "daily_briefing", "add_calendar_event", "emergency_dial"});
    private static final Object lock = new Object();

    private LifeTools() {
    }

    public final Set<String> getNAMES() {
        return NAMES;
    }

    private final SharedPreferences prefs(Context c) {
        return c.getApplicationContext().getSharedPreferences("candy_life", 0);
    }

    private final JSONArray read(Context c, String key) {
        try {
            String string = prefs(c).getString(key, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            if (string == null) {
                string = "";
            }
            return new JSONArray(string);
        } catch (Exception e) {
            return new JSONArray();
        }
    }

    private final void write(Context c, String key, JSONArray a) {
        prefs(c).edit().putString(key, a.toString()).apply();
    }

    private final String clean(String s, int max) {
        return StringsKt.take(StringsKt.trim((CharSequence) new Regex("\\s+").replace(new Regex("[\\r\\n\\t]").replace(s, " "), " ")).toString(), max);
    }

    private final JSONObject s(String d) {
        return new JSONObject().put("type", "STRING").put("description", d);
    }

    private final JSONObject n(String d) {
        return new JSONObject().put("type", "NUMBER").put("description", d);
    }

    private final JSONObject bl(String d) {
        return new JSONObject().put("type", "BOOLEAN").put("description", d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ JSONObject decl$default(LifeTools lifeTools, String str, String str2, JSONObject jSONObject, List list, int i, Object obj) {
        if ((i & 8) != 0) {
            list = CollectionsKt.emptyList();
        }
        return lifeTools.decl(str, str2, jSONObject, list);
    }

    private final JSONObject decl(String name, String desc, JSONObject props, List<String> req) throws JSONException {
        JSONObject o = new JSONObject().put("name", name).put("description", desc);
        if (props != null) {
            o.put("parameters", new JSONObject().put("type", "OBJECT").put("properties", props).put("required", new JSONArray((Collection) req)));
        }
        Intrinsics.checkNotNull(o);
        return o;
    }

    public final JSONArray declarations() {
        JSONArray jSONArrayPut = new JSONArray().put(decl("add_task", "Add a to-do task for the user.", new JSONObject().put("text", s("The task, short")).put("due", s("When it is due in the user's words, e.g. 'kal shaam', empty if none")), CollectionsKt.listOf("text"))).put(decl("list_tasks", "Read the user's pending tasks (and optionally done ones).", new JSONObject().put("include_done", bl("true to include finished tasks")), CollectionsKt.emptyList())).put(decl("complete_task", "Mark a task as done. text = part of the task text.", new JSONObject().put("text", s("Part of the task text")), CollectionsKt.listOf("text"))).put(decl("save_note", "Save a note for the user. secret=true for passwords, PINs or private things: it is then readable only after fingerprint/PIN.", new JSONObject().put("title", s("Short title")).put("text", s("The note")).put("secret", bl("true if private / password")), CollectionsKt.listOf((Object[]) new String[]{"title", "text"}))).put(decl("find_notes", "Find saved notes. query = part of title or text; empty lists the latest notes. Secret notes need fingerprint/PIN.", new JSONObject().put("query", s("Words to look for, may be empty")), CollectionsKt.emptyList())).put(decl("add_expense", "Record money the user spent.", new JSONObject().put("amount", n("Amount in rupees")).put("category", s("food, travel, shopping, bills, other ...")).put("note", s("What it was for")), CollectionsKt.listOf("amount"))).put(decl("expense_summary", "Total spending for a period with a split by category. period: today, week or month.", new JSONObject().put("period", s("today | week | month")), CollectionsKt.emptyList())).put(decl$default(this, "daily_briefing", "One call that returns today's date/time, battery, pending tasks, new messages (VIP and [KAAM] first) and today's spending, for a spoken morning briefing.", null, null, 8, null)).put(decl("add_calendar_event", "Open the calendar with a new event prefilled; the user only taps Save.", new JSONObject().put("title", s("Event title")).put("date", s("YYYY-MM-DD")).put("time", s("HH:mm, 24-hour")).put("minutes", n("Length in minutes, default 60")), CollectionsKt.listOf((Object[]) new String[]{"title", "date", "time"}))).put(decl$default(this, "emergency_dial", "Open the phone dialer with the emergency number 112 ready (the user presses call). Use in an emergency after send_emergency_location.", null, null, 8, null));
        Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
        return jSONArrayPut;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [com.candy.assistant.ActionResult] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v3 */
    public final ActionResult execute(Context c, String name, JSONObject args) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        ActionResult actionResult = 0;
        try {
            switch (name.hashCode()) {
                case -1650169417:
                    if (name.equals("add_calendar_event")) {
                        String strOptString = args.optString("title");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        String strOptString2 = args.optString("date");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        String strOptString3 = args.optString("time");
                        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                        actionResult = addCalendarEvent(c, strOptString, strOptString2, strOptString3, args.optInt("minutes", 60));
                    }
                    break;
                case -1250766498:
                    actionResult = !name.equals("emergency_dial") ? new ActionResult(false, "Unknown life action: " + name) : emergencyDial(c);
                    break;
                case -1235832221:
                    if (name.equals("add_task")) {
                        String strOptString4 = args.optString("text");
                        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                        String strOptString5 = args.optString("due");
                        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                        actionResult = addTask(c, strOptString4, strOptString5);
                    }
                    break;
                case 9942714:
                    if (name.equals("add_expense")) {
                        double dOptDouble = args.optDouble("amount", 0.0d);
                        String strOptString6 = args.optString("category");
                        Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                        String strOptString7 = args.optString("note");
                        Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                        actionResult = addExpense(c, dOptDouble, strOptString6, strOptString7);
                    }
                    break;
                case 168378047:
                    if (name.equals("expense_summary")) {
                        String strOptString8 = args.optString("period");
                        Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
                        actionResult = expenseSummary(c, strOptString8);
                    }
                    break;
                case 183962996:
                    if (name.equals("save_note")) {
                        String strOptString9 = args.optString("title");
                        Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
                        String strOptString10 = args.optString("text");
                        Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
                        actionResult = saveNote(c, strOptString9, strOptString10, args.optBoolean("secret", false));
                    }
                    break;
                case 184981707:
                    if (name.equals("complete_task")) {
                        String strOptString11 = args.optString("text");
                        Intrinsics.checkNotNullExpressionValue(strOptString11, "optString(...)");
                        actionResult = completeTask(c, strOptString11);
                    }
                    break;
                case 442614926:
                    if (name.equals("daily_briefing")) {
                        actionResult = new ActionResult(true, briefing(c));
                    }
                    break;
                case 442742971:
                    if (name.equals("find_notes")) {
                        String strOptString12 = args.optString("query");
                        Intrinsics.checkNotNullExpressionValue(strOptString12, "optString(...)");
                        actionResult = findNotes(c, strOptString12);
                    }
                    break;
                case 708059309:
                    if (name.equals("list_tasks")) {
                        actionResult = listTasks(c, args.optBoolean("include_done", false));
                    }
                    break;
                default:
                    break;
            }
            return actionResult;
        } catch (Throwable th) {
            return new ActionResult(actionResult, "Kaam nahi hua (" + th.getClass().getSimpleName() + "). User ko batao.");
        }
    }

    private final ActionResult addTask(Context c, String text, String due) {
        String t = clean(text, 160);
        if (StringsKt.isBlank(t)) {
            return new ActionResult(false, "Task khaali tha. User se poochho kya karna hai.");
        }
        synchronized (lock) {
            JSONArray a = INSTANCE.read(c, "tasks");
            a.put(new JSONObject().put("text", t).put("due", INSTANCE.clean(due, 40)).put("done", false).put("ts", System.currentTimeMillis()));
            JSONArray out = new JSONArray();
            int length = a.length();
            for (int i = Math.max(0, a.length() - 150); i < length; i++) {
                out.put(a.get(i));
            }
            INSTANCE.write(c, "tasks", out);
            Unit unit = Unit.INSTANCE;
        }
        return new ActionResult(true, "Task add ho gaya: " + t + (!StringsKt.isBlank(due) ? " (" + due + ")" : "") + ". Chhote vakya me confirm karo.");
    }

    private final ActionResult listTasks(Context c, boolean includeDone) {
        JSONArray a = read(c, "tasks");
        StringBuilder sb = new StringBuilder();
        int k = 0;
        int length = a.length();
        for (int i = 0; i < length; i++) {
            JSONObject o = a.optJSONObject(i);
            if (o != null && (!o.optBoolean("done") || includeDone)) {
                k++;
                StringBuilder sbAppend = sb.append(k).append(") ").append(o.optString("text"));
                String strOptString = o.optString("due");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                sbAppend.append(StringsKt.isBlank(strOptString) ? "" : " [" + o.optString("due") + "]").append(o.optBoolean("done") ? " (done)" : "").append('\n');
            }
        }
        return new ActionResult(true, k == 0 ? "Koi pending task nahi hai." : "Tasks:\n" + ((Object) sb));
    }

    private final ActionResult completeTask(Context c, String text) {
        String f = StringsKt.trim((CharSequence) text).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(f, "toLowerCase(...)");
        if (f.length() < 2) {
            return new ActionResult(false, "Kaun sa task done hua, ye poochho.");
        }
        Object done = "";
        synchronized (lock) {
            JSONArray a = INSTANCE.read(c, "tasks");
            int length = a.length();
            for (int i = 0; i < length; i++) {
                JSONObject o = a.optJSONObject(i);
                if (o != null && !o.optBoolean("done")) {
                    String strOptString = o.optString("text");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String lowerCase = strOptString.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) f, false, 2, (Object) null)) {
                        o.put("done", true);
                        done = o.optString("text");
                        break;
                    }
                }
            }
            if (((CharSequence) done).length() > 0) {
                INSTANCE.write(c, "tasks", a);
            }
            Unit unit = Unit.INSTANCE;
        }
        return ((CharSequence) done).length() > 0 ? new ActionResult(true, "Done mark kar diya: " + done + ".") : new ActionResult(false, "Aisa koi pending task nahi mila. list_tasks se dekho.");
    }

    private final ActionResult saveNote(Context c, String title, String text, boolean secret) {
        String t = clean(title, 60);
        String x = clean(text, 600);
        if (StringsKt.isBlank(x)) {
            return new ActionResult(false, "Note khaali tha.");
        }
        synchronized (lock) {
            JSONArray a = INSTANCE.read(c, "notes");
            JSONObject jSONObject = new JSONObject();
            String strTake = t;
            if (StringsKt.isBlank(strTake)) {
                strTake = StringsKt.take(x, 30);
            }
            a.put(jSONObject.put("title", strTake).put("text", x).put("secret", secret).put("ts", System.currentTimeMillis()));
            JSONArray out = new JSONArray();
            int length = a.length();
            for (int i = Math.max(0, a.length() - 100); i < length; i++) {
                out.put(a.get(i));
            }
            INSTANCE.write(c, "notes", out);
            Unit unit = Unit.INSTANCE;
        }
        return new ActionResult(true, "Note save ho gaya" + (secret ? " (secret: sirf fingerprint/PIN ke baad dikhega)" : "") + ". Chhote vakya me confirm karo.");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0083  */
    private final ActionResult findNotes(Context c, String query) {
        boolean z;
        String q = StringsKt.trim((CharSequence) query).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(q, "toLowerCase(...)");
        JSONArray a = read(c, "notes");
        ArrayList hits = new ArrayList();
        boolean z2 = true;
        int i = a.length() - 1;
        while (true) {
            if (-1 >= i) {
                break;
            }
            JSONObject o = a.optJSONObject(i);
            if (o != null) {
                if (q.length() == 0 ? z2 : false) {
                    hits.add(o);
                } else {
                    String strOptString = o.optString("title");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String lowerCase = strOptString.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) q, false, 2, (Object) null)) {
                        hits.add(o);
                    } else {
                        String strOptString2 = o.optString("text");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        String lowerCase2 = strOptString2.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        if (StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) q, false, 2, (Object) null)) {
                            hits.add(o);
                        }
                    }
                }
                if (hits.size() >= 6) {
                    break;
                }
            }
            i--;
            z2 = true;
        }
        if (hits.isEmpty()) {
            return new ActionResult(true, "Aisa koi note nahi mila.");
        }
        ArrayList $this$any$iv = hits;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    JSONObject it2 = (JSONObject) element$iv;
                    if (it2.optBoolean("secret")) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
        }
        boolean needAuth = z;
        boolean ok = !needAuth || AuthGate.INSTANCE.require(c, "Secret note kholna");
        StringBuilder sb = new StringBuilder();
        Iterator it3 = hits.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            Object next = it3.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            JSONObject o2 = (JSONObject) next;
            if (!o2.optBoolean("secret") || ok) {
                sb.append("- ").append(o2.optString("title")).append(": ").append(o2.optString("text")).append('\n');
            } else {
                sb.append("- (secret note: ").append(o2.optString("title")).append(" — fingerprint/PIN verify nahi hua, chhupa hai)\n");
            }
        }
        return new ActionResult(true, "Notes:\n" + ((Object) sb));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0064  */
    /* JADX WARN: Code duplicated, block: B:24:0x0073  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final long startOf(String period) {
        Calendar cal = Calendar.getInstance();
        cal.set(11, 0);
        cal.set(12, 0);
        cal.set(13, 0);
        cal.set(14, 0);
        String lowerCase = StringsKt.trim((CharSequence) period).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -1689629880:
                if (lowerCase.equals("is hafte")) {
                    cal.add(6, -6);
                }
                break;
            case -1081605624:
                if (lowerCase.equals("mahina")) {
                    cal.set(5, 1);
                }
                break;
            case -695723582:
                if (lowerCase.equals("is mahine")) {
                    cal.set(5, 1);
                }
                break;
            case 3645428:
                if (lowerCase.equals("week")) {
                    cal.add(6, -6);
                }
                break;
            case 99037626:
                if (lowerCase.equals("hafta")) {
                    cal.add(6, -6);
                }
                break;
            case 104080000:
                if (lowerCase.equals("month")) {
                    cal.set(5, 1);
                }
                break;
        }
        return cal.getTimeInMillis();
    }

    private final ActionResult addExpense(Context c, double amount, String category, String note) {
        if (amount <= 0.0d || amount > 1.0E7d) {
            return new ActionResult(false, "Amount samajh nahi aaya. User se poochho kitne rupaye.");
        }
        synchronized (lock) {
            JSONArray a = INSTANCE.read(c, "expenses");
            JSONObject jSONObjectPut = new JSONObject().put("amt", amount);
            String lowerCase = INSTANCE.clean(category, 24).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String str = lowerCase;
            if (StringsKt.isBlank(str)) {
                str = "other";
            }
            a.put(jSONObjectPut.put("cat", str).put("note", INSTANCE.clean(note, 60)).put("ts", System.currentTimeMillis()));
            JSONArray out = new JSONArray();
            int length = a.length();
            for (int i = Math.max(0, a.length() - 1500); i < length; i++) {
                out.put(a.get(i));
            }
            INSTANCE.write(c, "expenses", out);
            Unit unit = Unit.INSTANCE;
        }
        double today = total(c, startOf("today"));
        return new ActionResult(true, "Kharch likh liya: ₹" + fmt(amount) + ". Aaj ka total ₹" + fmt(today) + ". Chhote vakya me confirm karo.");
    }

    private final String fmt(double d) {
        if (d == Math.floor(d)) {
            return String.valueOf((long) d);
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.ENGLISH, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final double total(Context c, long since) {
        JSONArray a = read(c, "expenses");
        double t = 0.0d;
        int length = a.length();
        for (int i = 0; i < length; i++) {
            JSONObject o = a.optJSONObject(i);
            if (o != null && o.optLong("ts") >= since) {
                t += o.optDouble("amt");
            }
        }
        return t;
    }

    private final ActionResult expenseSummary(Context c, String period) {
        String str = period;
        if (StringsKt.isBlank(str)) {
            str = "today";
        }
        long since = startOf(str);
        JSONArray a = read(c, "expenses");
        LinkedHashMap byCat = new LinkedHashMap();
        double sum = 0.0d;
        int k = 0;
        int length = a.length();
        for (int i = 0; i < length; i++) {
            JSONObject o = a.optJSONObject(i);
            if (o != null && o.optLong("ts") >= since) {
                sum += o.optDouble("amt");
                k++;
                LinkedHashMap linkedHashMap = byCat;
                String strOptString = o.optString("cat");
                Double d = (Double) byCat.get(o.optString("cat"));
                linkedHashMap.put(strOptString, Double.valueOf((d != null ? d.doubleValue() : 0.0d) + o.optDouble("amt")));
            }
        }
        if (k == 0) {
            return new ActionResult(true, "Is period me koi kharch nahi likha hai.");
        }
        Iterable iterableEntrySet = byCat.entrySet();
        Intrinsics.checkNotNullExpressionValue(iterableEntrySet, "<get-entries>(...)");
        Iterable $this$sortedByDescending$iv = iterableEntrySet;
        String split = CollectionsKt.joinToString$default(CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.candy.assistant.LifeTools$expenseSummary$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Map.Entry it = (Map.Entry) t2;
                Double d2 = (Double) it.getValue();
                Map.Entry it2 = (Map.Entry) t;
                return ComparisonsKt.compareValues(d2, (Double) it2.getValue());
            }
        }), ", ", null, null, 0, null, new Function1() { // from class: com.candy.assistant.LifeTools$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LifeTools.expenseSummary$lambda$9((Map.Entry) obj);
            }
        }, 30, null);
        return new ActionResult(true, "Kul kharch ₹" + fmt(sum) + " (" + k + " entries). Category: " + split);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence expenseSummary$lambda$9(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object key = it.getKey();
        LifeTools lifeTools = INSTANCE;
        Object value = it.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
        return key + " ₹" + lifeTools.fmt(((Number) value).doubleValue());
    }

    private final String briefing(Context c) {
        StringBuilder sb = new StringBuilder();
        Date now = new Date();
        sb.append("Tarikh/samay: ").append(new SimpleDateFormat("EEEE, d MMMM, h:mm a", Locale.ENGLISH).format(now)).append('\n');
        try {
            Object systemService = c.getSystemService("batterymanager");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.BatteryManager");
            BatteryManager bm = (BatteryManager) systemService;
            sb.append("Battery: ").append(bm.getIntProperty(4)).append("%\n");
        } catch (Throwable th) {
        }
        ReplyMode.Mode mode = ReplyMode.INSTANCE.current(c);
        if (!Intrinsics.areEqual(mode.getKey(), "normal")) {
            sb.append("Auto-reply mode: ").append(mode.getLabel()).append('\n');
        }
        String tasks = listTasks(c, false).getMessage();
        sb.append(tasks).append('\n');
        sb.append(MessageInbox.INSTANCE.briefingLine(c)).append('\n');
        double today = total(c, startOf("today"));
        sb.append("Aaj ka kharch: ₹").append(fmt(today)).append('\n');
        sb.append("Ye data hai: isse 4-5 chhote Hinglish vakyon me bolo, zaroori cheezein pehle.");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final ActionResult addCalendarEvent(Context c, String title, String date, String time, int minutes) {
        String t = clean(title, 80);
        if (StringsKt.isBlank(t)) {
            return new ActionResult(false, "Event ka naam chahiye.");
        }
        MatchResult d = Regex.find$default(new Regex("(\\d{4})-(\\d{1,2})-(\\d{1,2})"), date, 0, 2, null);
        if (d == null) {
            return new ActionResult(false, "Date YYYY-MM-DD me chahiye. User se date poochho.");
        }
        MatchResult tm = Regex.find$default(new Regex("(\\d{1,2}):(\\d{2})"), time, 0, 2, null);
        if (tm == null) {
            return new ActionResult(false, "Time HH:mm me chahiye. User se time poochho.");
        }
        Calendar cal = Calendar.getInstance();
        cal.set(Integer.parseInt(d.getGroupValues().get(1)), Integer.parseInt(d.getGroupValues().get(2)) - 1, Integer.parseInt(d.getGroupValues().get(3)), Integer.parseInt(tm.getGroupValues().get(1)), Integer.parseInt(tm.getGroupValues().get(2)), 0);
        cal.set(14, 0);
        long begin = cal.getTimeInMillis();
        Intent i = new Intent("android.intent.action.INSERT").setData(CalendarContract.Events.CONTENT_URI).putExtra("title", t).putExtra("beginTime", begin).putExtra("endTime", (((long) RangesKt.coerceIn(minutes, 5, 1440)) * AssistantStateMachine.EVENT_AFTER_USER_OFF_MS) + begin).addFlags(268435456);
        Intrinsics.checkNotNullExpressionValue(i, "addFlags(...)");
        c.startActivity(i);
        return new ActionResult(true, "Calendar khul gaya '" + t + "' ke saath. User ko bolo ki Save dabaye. Chhota vakya.");
    }

    private final ActionResult emergencyDial(Context c) {
        c.startActivity(new Intent("android.intent.action.DIAL", Uri.parse("tel:112")).addFlags(268435456));
        return new ActionResult(true, "Dialer 112 ke saath khul gaya. User ko bolo ki call dabaye. Shaant rehkar bolo.");
    }
}

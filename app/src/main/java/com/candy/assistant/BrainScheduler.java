package com.candy.assistant;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BrainScheduler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0011H\u0002J\u001f\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0018\u001a\u00020\u000f¢\u0006\u0002\u0010\u0019J'\u0010\u001a\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0011H\u0002¢\u0006\u0002\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J\u0018\u0010\"\u001a\u00020#2\u0006\u0010 \u001a\u00020!2\u0006\u0010$\u001a\u00020\u001fH\u0002J\u0010\u0010%\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020!H\u0002J\u0018\u0010&\u001a\u00020'2\u0006\u0010 \u001a\u00020!2\u0006\u0010(\u001a\u00020\u000fH\u0002J\u0010\u0010)\u001a\u00020*2\u0006\u0010 \u001a\u00020!H\u0002J\u0018\u0010+\u001a\u00020*2\u0006\u0010 \u001a\u00020!2\u0006\u0010,\u001a\u00020-H\u0002J\u0018\u0010.\u001a\u00020#2\u0006\u0010 \u001a\u00020!2\u0006\u0010(\u001a\u00020\u000fH\u0002JF\u0010/\u001a\u0002002\u0006\u0010 \u001a\u00020!2\u0006\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u00062\u0006\u00104\u001a\u00020-2\u0006\u00105\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0006J\u0016\u00106\u001a\u00020*2\u0006\u0010 \u001a\u00020!2\u0006\u00102\u001a\u00020\u0006J\u0016\u00107\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020!2\u0006\u00108\u001a\u00020\u0006J\u0018\u00109\u001a\u00020*2\u0006\u0010 \u001a\u00020!2\u0006\u0010(\u001a\u00020\u000fH\u0002J\u0016\u0010:\u001a\u00020#2\u0006\u0010 \u001a\u00020!2\u0006\u0010(\u001a\u00020\u000fJ\u000e\u0010;\u001a\u00020#2\u0006\u0010 \u001a\u00020!J\u0006\u0010<\u001a\u00020\u001fJ\u001e\u0010=\u001a\u0002002\u0006\u0010 \u001a\u00020!2\u0006\u0010>\u001a\u00020\u00062\u0006\u00104\u001a\u00020-J\u0018\u0010?\u001a\u0002002\u0006\u0010 \u001a\u00020!2\u0006\u00104\u001a\u00020-H\u0002J\u0010\u0010@\u001a\u0002002\u0006\u0010 \u001a\u00020!H\u0002J\u0018\u0010A\u001a\u0002002\u0006\u0010 \u001a\u00020!2\u0006\u0010B\u001a\u00020\u0006H\u0002J\u0018\u0010C\u001a\u0002002\u0006\u0010 \u001a\u00020!2\u0006\u00104\u001a\u00020-H\u0002R#\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/candy/assistant/BrainScheduler;", "", "<init>", "()V", "CATEGORIES", "", "", "", "getCATEGORIES", "()Ljava/util/Map;", "PROMPT", "KEY", "KEY_NEXT", "ACTION", "MAX_ITEMS", "", "MISSED_WINDOW_MS", "", "lock", "normRepeat", "s", "fmt", "at", "parseWhen", "inMinutes", "(Ljava/lang/String;I)Ljava/lang/Long;", "nextAfter", "repeat", "now", "(JLjava/lang/String;J)Ljava/lang/Long;", "load", "Lorg/json/JSONArray;", "c", "Landroid/content/Context;", "store", "", "a", "nextId", "alarmIntent", "Landroid/app/PendingIntent;", "id", "exactAllowed", "", "arm", "item", "Lorg/json/JSONObject;", "cancelAlarm", "addItem", "Lcom/candy/assistant/ActionResult;", "kind", "text", "tool", "args", "macro", "hasText", "removeByPrefix", "prefix", "removeById", "fire", "restoreAll", "declarations", "execute", "name", "reminderAdd", "reminderList", "reminderCancel", "key", "scheduleAction", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class BrainScheduler {
    private static final String ACTION = "com.candy.assistant.BRAIN_ALARM";
    private static final String KEY = "sched_items";
    private static final String KEY_NEXT = "sched_next_id";
    private static final int MAX_ITEMS = 60;
    private static final long MISSED_WINDOW_MS = 21600000;
    public static final String PROMPT = "\n\nREMINDERS: 'yaad dilana / reminder laga do' -> reminder_add(text, at 'HH:mm' ya 'YYYY-MM-DD HH:mm', ya in_minutes; repeat none/daily/weekdays/weekly/monthly). Time ka andaaza get_current_time se lagao. 'mere reminders' -> reminder_list, 'reminder hata do' -> reminder_cancel. 'kal 7 baje ye kaam kar dena' (sach me action, sirf yaad nahi) -> schedule_action(tool + args_json ya macro). Message bhejna/delete schedule nahi hota.";
    public static final BrainScheduler INSTANCE = new BrainScheduler();
    private static final Map<String, Set<String>> CATEGORIES = MapsKt.mapOf(TuplesKt.to("scheduler", SetsKt.setOf((Object[]) new String[]{"reminder_add", "reminder_list", "reminder_cancel", "schedule_action"})));
    private static final Object lock = new Object();

    private BrainScheduler() {
    }

    public final Map<String, Set<String>> getCATEGORIES() {
        return CATEGORIES;
    }

    public final String normRepeat(String s) {
        String r = StringsKt.trim((CharSequence) (s == null ? "" : s)).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r, "toLowerCase(...)");
        return SetsKt.setOf((Object[]) new String[]{"daily", "weekdays", "weekly", "monthly"}).contains(r) ? r : "none";
    }

    private final String fmt(long at) {
        String str = new SimpleDateFormat("EEE, d MMM yyyy HH:mm", Locale.ENGLISH).format(new Date(at));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final Long parseWhen(String at, int inMinutes) {
        long now = System.currentTimeMillis();
        if (inMinutes > 0) {
            return Long.valueOf((((long) RangesKt.coerceAtMost(inMinutes, 525600)) * AssistantStateMachine.EVENT_AFTER_USER_OFF_MS) + now);
        }
        String t = StringsKt.trim((CharSequence) (at == null ? "" : at)).toString();
        if (t.length() == 0) {
            return null;
        }
        MatchResult hm = Regex.find$default(new Regex("^(\\d{1,2}):(\\d{2})$"), t, 0, 2, null);
        if (hm != null) {
            int h = Integer.parseInt(hm.getGroupValues().get(1));
            int m = Integer.parseInt(hm.getGroupValues().get(2));
            if (h > 23 || m > 59) {
                return null;
            }
            Calendar cal = Calendar.getInstance();
            cal.set(11, h);
            cal.set(12, m);
            cal.set(13, 0);
            cal.set(14, 0);
            if (cal.getTimeInMillis() <= 5000 + now) {
                cal.add(6, 1);
            }
            return Long.valueOf(cal.getTimeInMillis());
        }
        MatchResult full = Regex.find$default(new Regex("^(\\d{4})-(\\d{1,2})-(\\d{1,2})[ T](\\d{1,2}):(\\d{2})$"), t, 0, 2, null);
        if (full == null) {
            return null;
        }
        List<String> groupValues = full.getGroupValues();
        Calendar cal2 = Calendar.getInstance();
        cal2.clear();
        cal2.set(Integer.parseInt(groupValues.get(1)), Integer.parseInt(groupValues.get(2)) - 1, Integer.parseInt(groupValues.get(3)), Integer.parseInt(groupValues.get(4)), Integer.parseInt(groupValues.get(5)), 0);
        if (cal2.getTimeInMillis() > now) {
            return Long.valueOf(cal2.getTimeInMillis());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    /* JADX WARN: Code duplicated, block: B:42:0x006b A[SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Long nextAfter(long at, String repeat, long now) {
        if (Intrinsics.areEqual(repeat, "none")) {
            return null;
        }
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(at);
        int guard = 0;
        do {
            switch (repeat.hashCode()) {
                case -791707519:
                    if (!repeat.equals("weekly")) {
                        return null;
                    }
                    cal.add(6, 7);
                    guard++;
                    if (cal.getTimeInMillis() <= now) {
                        break;
                    }
                    return Long.valueOf(cal.getTimeInMillis());
                case -621971893:
                    if (!repeat.equals("weekdays")) {
                        return null;
                    }
                    while (true) {
                        cal.add(6, 1);
                        if (cal.get(7) != 7 && cal.get(7) != 1) {
                            guard++;
                            if (cal.getTimeInMillis() <= now) {
                                break;
                            }
                            return Long.valueOf(cal.getTimeInMillis());
                        }
                    }
                    break;
                case 95346201:
                    if (!repeat.equals("daily")) {
                        return null;
                    }
                    cal.add(6, 1);
                    guard++;
                    if (cal.getTimeInMillis() <= now) {
                        break;
                    }
                    return Long.valueOf(cal.getTimeInMillis());
                case 1236635661:
                    if (!repeat.equals("monthly")) {
                        return null;
                    }
                    cal.add(2, 1);
                    guard++;
                    if (cal.getTimeInMillis() <= now) {
                        break;
                    }
                    return Long.valueOf(cal.getTimeInMillis());
                default:
                    return null;
            }
        } while (guard < 1000);
        return Long.valueOf(cal.getTimeInMillis());
    }

    private final JSONArray load(Context c) {
        return BrainCore.INSTANCE.readArr(c, KEY);
    }

    private final void store(Context c, JSONArray a) {
        BrainCore.INSTANCE.writeArr(c, KEY, a);
    }

    private final int nextId(Context c) {
        SharedPreferences p = BrainCore.INSTANCE.prefs(c);
        int id = p.getInt(KEY_NEXT, 1);
        p.edit().putInt(KEY_NEXT, id < 1000000 ? id + 1 : 1).apply();
        return id;
    }

    private final PendingIntent alarmIntent(Context c, int id) {
        Intent i = new Intent(c, (Class<?>) BrainAlarmReceiver.class).setAction(ACTION).putExtra("id", id);
        Intrinsics.checkNotNullExpressionValue(i, "putExtra(...)");
        PendingIntent broadcast = PendingIntent.getBroadcast(c, id, i, 201326592);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    private final boolean exactAllowed(Context c) {
        if (Build.VERSION.SDK_INT < 31) {
            return true;
        }
        try {
            Object systemService = c.getSystemService("alarm");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
            AlarmManager am = (AlarmManager) systemService;
            return am.canScheduleExactAlarms();
        } catch (Throwable th) {
            return false;
        }
    }

    private final boolean arm(Context c, JSONObject item) {
        Context app = c.getApplicationContext();
        Object systemService = app.getSystemService("alarm");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        AlarmManager am = (AlarmManager) systemService;
        int id = item.optInt("id");
        long at = item.optLong("at");
        Intrinsics.checkNotNull(app);
        PendingIntent pi = alarmIntent(app, id);
        if (exactAllowed(app)) {
            try {
                am.setExactAndAllowWhileIdle(0, at, pi);
                return true;
            } catch (SecurityException e) {
            }
        }
        am.setAndAllowWhileIdle(0, at, pi);
        return false;
    }

    private final void cancelAlarm(Context c, int id) {
        try {
            Context app = c.getApplicationContext();
            Object systemService = app.getSystemService("alarm");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
            AlarmManager am = (AlarmManager) systemService;
            Intrinsics.checkNotNull(app);
            am.cancel(alarmIntent(app, id));
        } catch (Throwable th) {
        }
    }

    public final ActionResult addItem(Context c, String kind, String text, String tool, JSONObject args, String macro, long at, String repeat) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(macro, "macro");
        Intrinsics.checkNotNullParameter(repeat, "repeat");
        synchronized (lock) {
            JSONArray all = INSTANCE.load(c);
            if (all.length() >= MAX_ITEMS) {
                return BrainCore.INSTANCE.fail("Reminder/schedule limit (60) poori. Kuch cancel karo.");
            }
            JSONObject jSONObjectPut = new JSONObject().put("id", INSTANCE.nextId(c)).put("kind", kind).put("text", BrainCore.INSTANCE.clean(text, 200)).put("tool", tool).put("args", args).put("macro", macro).put("at", at).put("repeat", repeat).put("createdAt", System.currentTimeMillis());
            all.put(jSONObjectPut);
            INSTANCE.store(c, all);
            Unit unit = Unit.INSTANCE;
            try {
                boolean exact = arm(c, jSONObjectPut);
                String rep = Intrinsics.areEqual(repeat, "none") ? "" : " (repeat: " + repeat + ")";
                String late = exact ? "" : " Dhyan: Android me 'Alarms & reminders' permission band hai, isliye kuch minute late ho sakta hai. User ko Settings > Apps > Candy > Alarms & reminders ON karne ko bolo.";
                return BrainCore.INSTANCE.ok("Set ho gaya: " + fmt(at) + rep + ". id " + jSONObjectPut.optInt("id") + "." + late + " Chhote vakya me confirm karo.");
            } catch (Throwable e) {
                synchronized (lock) {
                    INSTANCE.removeById(c, jSONObjectPut.optInt("id"));
                    return BrainCore.INSTANCE.fail("Alarm set nahi ho paya (" + e.getClass().getSimpleName() + ").");
                }
            }
        }
    }

    public final boolean hasText(Context c, String text) {
        boolean z;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(text, "text");
        synchronized (lock) {
            String want = BrainCore.INSTANCE.clean(text, 200);
            JSONArray all = INSTANCE.load(c);
            z = false;
            Iterable $this$any$iv = RangesKt.until(0, all.length());
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (it.hasNext()) {
                    int element$iv = ((IntIterator) it).nextInt();
                    JSONObject jSONObjectOptJSONObject = all.optJSONObject(element$iv);
                    if (Intrinsics.areEqual(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("text") : null, want)) {
                        z = true;
                        break;
                    }
                }
            }
        }
        return z;
    }

    public final int removeByPrefix(Context c, String prefix) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        int n = 0;
        ArrayList ids = new ArrayList();
        synchronized (lock) {
            JSONArray all = INSTANCE.load(c);
            int length = all.length();
            for (int i = 0; i < length; i++) {
                JSONObject o = all.optJSONObject(i);
                if (o != null) {
                    String strOptString = o.optString("text");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    if (StringsKt.startsWith$default(strOptString, prefix, false, 2, (Object) null)) {
                        ids.add(Integer.valueOf(o.optInt("id")));
                    }
                }
            }
            Iterator it = ids.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                int id = ((Number) next).intValue();
                if (INSTANCE.removeById(c, id)) {
                    n++;
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        Iterator it2 = ids.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next2 = it2.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            int id2 = ((Number) next2).intValue();
            cancelAlarm(c, id2);
        }
        return n;
    }

    private final boolean removeById(Context c, int id) {
        JSONArray all = load(c);
        JSONArray out = new JSONArray();
        boolean found = false;
        int length = all.length();
        for (int i = 0; i < length; i++) {
            JSONObject o = all.optJSONObject(i);
            if (o != null) {
                if (o.optInt("id") == id) {
                    found = true;
                } else {
                    out.put(o);
                }
            }
        }
        if (found) {
            store(c, out);
        }
        return found;
    }

    public final void fire(Context c, int id) throws Throwable {
        JSONObject jSONObject;
        ActionResult r;
        ActionResult r2;
        Intrinsics.checkNotNullParameter(c, "c");
        final Context app = c.getApplicationContext();
        JSONObject jSONObject2 = null;
        synchronized (lock) {
            try {
                BrainScheduler brainScheduler = INSTANCE;
                Intrinsics.checkNotNull(app);
                JSONArray all = brainScheduler.load(app);
                int length = all.length();
                for (int i = 0; i < length; i++) {
                    JSONObject o = all.optJSONObject(i);
                    if (o != null && o.optInt("id") == id) {
                        jSONObject2 = o;
                        break;
                    }
                }
                if (jSONObject2 == null) {
                    return;
                }
                JSONObject it = jSONObject2;
                BrainScheduler brainScheduler2 = INSTANCE;
                long jOptLong = it.optLong("at");
                String strOptString = it.optString("repeat", "none");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                Long nxt = brainScheduler2.nextAfter(jOptLong, strOptString, System.currentTimeMillis());
                JSONObject snapshot = new JSONObject(it.toString());
                if (nxt != null) {
                    it.put("at", nxt.longValue());
                    INSTANCE.store(app, all);
                    jSONObject = it;
                } else {
                    INSTANCE.removeById(app, id);
                    jSONObject = null;
                }
                try {
                    Unit unit = Unit.INSTANCE;
                    JSONObject ri = jSONObject;
                    if (ri != null) {
                        try {
                            Boolean.valueOf(arm(app, ri));
                        } catch (Throwable th) {
                            Unit unit2 = Unit.INSTANCE;
                        }
                    } else {
                        cancelAlarm(app, id);
                    }
                    String kind = snapshot.optString("kind");
                    String text = snapshot.optString("text");
                    if (!Intrinsics.areEqual(kind, "tool")) {
                        if (Intrinsics.areEqual(kind, "macro")) {
                            final String mn = snapshot.optString("macro");
                            try {
                                r = (ActionResult) BrainCore.INSTANCE.asAgent(new Function0() { // from class: com.candy.assistant.BrainScheduler$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return BrainScheduler.fire$lambda$7(app, mn);
                                    }
                                });
                            } catch (Throwable e) {
                                String message = e.getMessage();
                                if (message == null) {
                                    message = e.getClass().getSimpleName();
                                }
                                Intrinsics.checkNotNull(message);
                                r = new ActionResult(false, message);
                            }
                            BrainCore.announce$default(BrainCore.INSTANCE, app, "Macro " + mn + " " + (r.getOk() ? "chal gaya: " : "fail hua: ") + BrainCore.INSTANCE.clean(r.getMessage(), 200), "Candy macro", null, 8, null);
                            return;
                        }
                        Intrinsics.checkNotNull(text);
                        if (StringsKt.startsWith$default(text, CandyNudges.PREFIX, false, 2, (Object) null)) {
                            BrainCore.announce$default(BrainCore.INSTANCE, app, StringsKt.removePrefix(text, (CharSequence) CandyNudges.PREFIX), "Candy", null, 8, null);
                            return;
                        } else {
                            BrainCore.announce$default(BrainCore.INSTANCE, app, "Reminder: " + text, "Candy reminder", null, 8, null);
                            return;
                        }
                    }
                    final String tool = snapshot.optString("tool");
                    JSONObject jSONObjectOptJSONObject = snapshot.optJSONObject("args");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    final JSONObject a = new JSONObject(jSONObjectOptJSONObject.toString());
                    BrainMacros brainMacros = BrainMacros.INSTANCE;
                    Intrinsics.checkNotNull(tool);
                    if (brainMacros.isSensitiveTool(tool)) {
                        r2 = new ActionResult(false, "sensitive tool background me nahi chalta");
                    } else {
                        try {
                            r2 = (ActionResult) BrainCore.INSTANCE.asAgent(new Function0() { // from class: com.candy.assistant.BrainScheduler$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrainScheduler.fire$lambda$6(app, tool, a);
                                }
                            });
                        } catch (Throwable e2) {
                            String message2 = e2.getMessage();
                            if (message2 == null) {
                                message2 = e2.getClass().getSimpleName();
                            }
                            String str = message2;
                            Intrinsics.checkNotNull(str);
                            r2 = new ActionResult(false, str);
                        }
                    }
                    BrainCore.announce$default(BrainCore.INSTANCE, app, "Scheduled kaam " + tool + " " + (r2.getOk() ? "ho gaya: " : "fail hua: ") + BrainCore.INSTANCE.clean(r2.getMessage(), 200), "Candy scheduled task", null, 8, null);
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActionResult fire$lambda$6(Context $app, String $tool, JSONObject $a) {
        Intrinsics.checkNotNull($app);
        ActionExecutor actionExecutor = new ActionExecutor($app);
        Intrinsics.checkNotNull($tool);
        return actionExecutor.execute($tool, $a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActionResult fire$lambda$7(Context $app, String $mn) {
        BrainMacros brainMacros = BrainMacros.INSTANCE;
        Intrinsics.checkNotNull($app);
        Intrinsics.checkNotNull($mn);
        return brainMacros.runByName($app, $mn);
    }

    public final void restoreAll(Context c) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(c, "c");
        final Context app = c.getApplicationContext();
        long now = System.currentTimeMillis();
        final ArrayList toFire = new ArrayList();
        synchronized (lock) {
            BrainScheduler brainScheduler = INSTANCE;
            Intrinsics.checkNotNull(app);
            JSONArray all = brainScheduler.load(app);
            JSONArray out = new JSONArray();
            int length = all.length();
            int i3 = 0;
            while (i3 < length) {
                JSONObject o = all.optJSONObject(i3);
                if (o == null) {
                    i = length;
                    i2 = i3;
                } else {
                    long at = o.optLong("at");
                    String repeat = o.optString("repeat", "none");
                    if (at > now) {
                        out.put(o);
                        try {
                            INSTANCE.arm(app, o);
                        } catch (Throwable th) {
                        }
                        i = length;
                        i2 = i3;
                    } else if (now - at <= MISSED_WINDOW_MS) {
                        out.put(o);
                        toFire.add(Integer.valueOf(o.optInt("id")));
                        i = length;
                        i2 = i3;
                    } else if (Intrinsics.areEqual(repeat, "none")) {
                        i = length;
                        i2 = i3;
                    } else {
                        BrainScheduler brainScheduler2 = INSTANCE;
                        Intrinsics.checkNotNull(repeat);
                        i = length;
                        i2 = i3;
                        Long n = brainScheduler2.nextAfter(at, repeat, now);
                        if (n != null) {
                            o.put("at", n.longValue());
                            out.put(o);
                            try {
                                INSTANCE.arm(app, o);
                            } catch (Throwable th2) {
                            }
                        }
                    }
                }
                i3 = i2 + 1;
                length = i;
            }
            INSTANCE.store(app, out);
            Unit unit = Unit.INSTANCE;
        }
        if (!toFire.isEmpty()) {
            new Thread(new Runnable() { // from class: com.candy.assistant.BrainScheduler$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    BrainScheduler.restoreAll$lambda$9(toFire, app);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void restoreAll$lambda$9(ArrayList $toFire, Context $app) {
        Iterator it = $toFire.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            int id = ((Number) next).intValue();
            BrainScheduler brainScheduler = INSTANCE;
            Intrinsics.checkNotNull($app);
            brainScheduler.fire($app, id);
        }
    }

    public final JSONArray declarations() throws JSONException {
        JSONObject when1 = new JSONObject().put("at", BrainCore.INSTANCE.str("'HH:mm' or 'YYYY-MM-DD HH:mm', local time")).put("in_minutes", BrainCore.INSTANCE.m46int("Minutes from now (instead of at)")).put("repeat", BrainCore.INSTANCE.strEnum("Repeat", "none", "daily", "weekdays", "weekly", "monthly"));
        JSONObject remProps = new JSONObject().put("text", BrainCore.INSTANCE.str("What to remind, short"));
        for (String k : CollectionsKt.listOf((Object[]) new String[]{"at", "in_minutes", "repeat"})) {
            remProps.put(k, when1.get(k));
        }
        JSONObject actProps = new JSONObject().put("tool", BrainCore.INSTANCE.str("Candy tool name to run (or use macro)")).put("args_json", BrainCore.INSTANCE.str("Tool arguments as JSON text")).put("macro", BrainCore.INSTANCE.str("Saved macro name (instead of tool)"));
        for (String k2 : CollectionsKt.listOf((Object[]) new String[]{"at", "in_minutes", "repeat"})) {
            actProps.put(k2, when1.get(k2));
        }
        return BrainCore.INSTANCE.declList(BrainCore.INSTANCE.decl("reminder_add", "Set a reminder that Candy speaks out loud at a time; one-off or repeating.", remProps, CollectionsKt.listOf("text")), BrainCore.decl$default(BrainCore.INSTANCE, "reminder_list", "List pending reminders and scheduled actions.", null, null, 12, null), BrainCore.INSTANCE.decl("reminder_cancel", "Cancel a reminder/scheduled action by id or by part of its text.", new JSONObject().put("id_or_text", BrainCore.INSTANCE.str("Id number or words from the text")), CollectionsKt.listOf("id_or_text")), BrainCore.decl$default(BrainCore.INSTANCE, "schedule_action", "Schedule a real Candy tool or macro to run later (not just a nudge). No messaging/delete tools.", actProps, null, 8, null));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:5:0x0017  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ActionResult execute(Context c, String name, JSONObject args) {
        ActionResult actionResultReminderAdd;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            switch (name.hashCode()) {
                case -954785717:
                    actionResultReminderAdd = !name.equals("reminder_list") ? BrainCore.INSTANCE.fail("Unknown scheduler action: " + name) : reminderList(c);
                    break;
                case -30810284:
                    if (name.equals("reminder_add")) {
                        actionResultReminderAdd = reminderAdd(c, args);
                    }
                    break;
                case 1222779102:
                    if (name.equals("schedule_action")) {
                        actionResultReminderAdd = scheduleAction(c, args);
                    }
                    break;
                case 1308714727:
                    if (name.equals("reminder_cancel")) {
                        String strOptString = args.optString("id_or_text");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        actionResultReminderAdd = reminderCancel(c, strOptString);
                    }
                    break;
                default:
                    break;
            }
            return actionResultReminderAdd;
        } catch (Throwable e) {
            BrainCore brainCore = BrainCore.INSTANCE;
            String simpleName = e.getClass().getSimpleName();
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            return brainCore.fail("Scheduler fail hua (" + simpleName + ": " + message + "). User ko batao.");
        }
    }

    private final ActionResult reminderAdd(Context c, JSONObject args) {
        String text = BrainCore.INSTANCE.clean(args.optString("text"), 200);
        if (StringsKt.isBlank(text)) {
            return BrainCore.INSTANCE.fail("Reminder ka text chahiye. User se poochho.");
        }
        Long when = parseWhen(args.optString("at"), args.optInt("in_minutes", 0));
        if (when == null) {
            return BrainCore.INSTANCE.fail("Time samajh nahi aaya (ya beet chuka hai). get_current_time dekh kar 'HH:mm' / 'YYYY-MM-DD HH:mm' ya in_minutes do.");
        }
        long at = when.longValue();
        return addItem(c, "reminder", text, "", new JSONObject(), "", at, normRepeat(args.optString("repeat")));
    }

    private final ActionResult reminderList(Context c) {
        String what;
        JSONArray all = load(c);
        if (all.length() == 0) {
            return BrainCore.INSTANCE.ok("Koi reminder ya scheduled kaam pending nahi hai.");
        }
        StringBuilder sb = new StringBuilder("Pending:\n");
        int length = all.length();
        for (int i = 0; i < length; i++) {
            JSONObject o = all.optJSONObject(i);
            if (o != null) {
                String kind = o.optString("kind");
                if (Intrinsics.areEqual(kind, "tool")) {
                    what = "kaam " + o.optString("tool");
                } else if (Intrinsics.areEqual(kind, "macro")) {
                    what = "macro " + o.optString("macro");
                } else {
                    what = o.optString("text");
                }
                String rep = o.optString("repeat", "none");
                sb.append(o.optInt("id")).append(") ").append(what).append(" - ").append(fmt(o.optLong("at"))).append(Intrinsics.areEqual(rep, "none") ? "" : " (repeat " + rep + ")").append('\n');
            }
        }
        BrainCore brainCore = BrainCore.INSTANCE;
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return brainCore.ok(StringsKt.trim((CharSequence) string).toString());
    }

    private final ActionResult reminderCancel(Context c, String key) {
        String k = StringsKt.trim((CharSequence) key).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(k, "toLowerCase(...)");
        if (k.length() == 0) {
            return BrainCore.INSTANCE.fail("Id ya text batao.");
        }
        ArrayList ids = new ArrayList();
        synchronized (lock) {
            JSONArray all = INSTANCE.load(c);
            Integer asId = StringsKt.toIntOrNull(k);
            int length = all.length();
            for (int i = 0; i < length; i++) {
                JSONObject o = all.optJSONObject(i);
                if (o != null) {
                    String hay = (o.optString("text") + " " + o.optString("tool") + " " + o.optString("macro")).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(hay, "toLowerCase(...)");
                    if ((asId != null && o.optInt("id") == asId.intValue()) || (asId == null && StringsKt.contains$default((CharSequence) hay, (CharSequence) k, false, 2, (Object) null))) {
                        ids.add(Integer.valueOf(o.optInt("id")));
                    }
                }
            }
            Iterator it = ids.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                int id = ((Number) next).intValue();
                INSTANCE.removeById(c, id);
            }
            Unit unit = Unit.INSTANCE;
        }
        Iterator it2 = ids.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next2 = it2.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            int id2 = ((Number) next2).intValue();
            cancelAlarm(c, id2);
        }
        if (ids.isEmpty()) {
            return BrainCore.INSTANCE.fail("Aisa koi reminder nahi mila. reminder_list se dekho.");
        }
        return BrainCore.INSTANCE.ok(ids.size() + " reminder/schedule cancel ho gaya. Chhote vakya me confirm karo.");
    }

    private final ActionResult scheduleAction(Context c, JSONObject args) {
        JSONObject jSONObject;
        String strOptString = args.optString("tool");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String tool = StringsKt.trim((CharSequence) strOptString).toString();
        String strOptString2 = args.optString("macro");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String macro = StringsKt.trim((CharSequence) strOptString2).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(macro, "toLowerCase(...)");
        if (StringsKt.isBlank(tool) && StringsKt.isBlank(macro)) {
            return BrainCore.INSTANCE.fail("Tool ya macro ka naam chahiye.");
        }
        Long when = parseWhen(args.optString("at"), args.optInt("in_minutes", 0));
        if (when != null) {
            long at = when.longValue();
            String repeat = normRepeat(args.optString("repeat"));
            if (!StringsKt.isBlank(macro)) {
                return addItem(c, "macro", "macro " + macro, "", new JSONObject(), macro, at, repeat);
            }
            if (StringsKt.startsWith$default(tool, "schedule_", false, 2, (Object) null) || StringsKt.startsWith$default(tool, "reminder_", false, 2, (Object) null) || StringsKt.startsWith$default(tool, "macro_", false, 2, (Object) null)) {
                return BrainCore.INSTANCE.fail("Ye tool schedule nahi ho sakta.");
            }
            if (BrainMacros.INSTANCE.isSensitiveTool(tool)) {
                return BrainCore.INSTANCE.fail("'" + tool + "' (message/post/delete jaisa kaam) background me schedule nahi hota. User ko khud karna hoga; chahe to reminder_add se yaad dilwa do.");
            }
            try {
                String strOptString3 = args.optString("args_json");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                String t = StringsKt.trim((CharSequence) strOptString3).toString();
                if (t.length() == 0) {
                    try {
                        jSONObject = new JSONObject();
                    } catch (Exception e) {
                        return BrainCore.INSTANCE.fail("args_json valid JSON nahi hai.");
                    }
                } else {
                    jSONObject = new JSONObject(t);
                }
                JSONObject a = jSONObject;
                return addItem(c, "tool", "kaam " + tool, tool, a, "", at, repeat);
            } catch (Exception e2) {
            }
        } else {
            return BrainCore.INSTANCE.fail("Time samajh nahi aaya (ya beet chuka hai). 'HH:mm' / 'YYYY-MM-DD HH:mm' ya in_minutes do.");
        }
    }
}

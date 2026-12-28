package com.candy.assistant;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.BatteryManager;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: FunTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001+B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0010\u001a\n \f*\u0004\u0018\u00010\u00110\u00112\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010\u0013J\u0006\u0010\u0014\u001a\u00020\u0015J\u001e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0011J\u0010\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0019H\u0002J \u0010'\u001a\u00020(2\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u0006H\u0002R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u0018\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0014\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u00020\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#¨\u0006,"}, d2 = {"Lcom/candy/assistant/FunTools;", "", "<init>", "()V", "NAMES", "", "", "getNAMES", "()Ljava/util/Set;", "PROMPT", "exec", "Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/ScheduledExecutorService;", "pending", "Ljava/util/concurrent/ScheduledFuture;", "s", "Lorg/json/JSONObject;", "d", "(Ljava/lang/String;)Lorg/json/JSONObject;", "declarations", "Lorg/json/JSONArray;", "execute", "Lcom/candy/assistant/ActionResult;", "c", "Landroid/content/Context;", "name", "args", "roastMaterial", AssistantState.OWNER_APP, "CH", "scriptForCall", "getScriptForCall$app_debug", "()Ljava/lang/String;", "setScriptForCall$app_debug", "(Ljava/lang/String;)V", "nameForCall", "getNameForCall$app_debug", "setNameForCall$app_debug", "ring", "", "who", "script", "Notification26", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class FunTools {
    private static final String CH = "candy_fake_call";
    public static final String PROMPT = "\n\nFUN PACK (sab kuch dosti-mazaak wala, kisi ko hurt karne wala ya gandi baat nahi):\n1) ROAST MODE: 'mujhe roast karo' -> pehle get_roast_material call karo, phir uske asli data se 3-4 chhote, teekhe par pyaar bhare punchline bolo (ek-ek karke, beech me ruko). Sirf data me jo hai wahi use karo, kuch banao mat. Dhokha: jaati, dharm, shakal, ghar-parivaar, bimari ya kamzori par kabhi nahi. User udaas ho to roast band, narmi. DOST KO ROAST: 'mere dost Rahul ko roast karo', 'isko roast karo' (dost saamne ho) -> get_roast_material call MAT karo (wo sirf owner ka data hai, dost par mat lagana). Pehle ek line me poochho 'Rahul ke baare me 2-3 mazedaar baatein batao' (aadat, shauk, kaand), ya agar dost khud bol raha ho to uski baaton ko hi pakdo, ya SAVED MEMORY me jo uske baare me sach me saved ho wahi lo. Fir wahi baatein lekar 3-4 chhote punchline bolo, ek-ek karke. Kuch banao mat. Waise hi: jaati, dharm, shakal, parivaar, bimari par nahi. Dost ke chehre ya awaaz se hurt lage to turant 'mazaak tha yaar' bolke halka kar do. Dost ko bhi ek baar chance do ki wo Candy ko wapis roast kare.\n2) FAKE CALL: 'fake call lagao', 'mujhe is bore se bacha lo', 'mummy bankar call karo 2 minute baad' -> fake_call(seconds, caller_name, script). Script me likho kya bolna hai (jaise urgent kaam, ghar jaldi bulana). seconds na bataye to 20. Rok ne ko cancel_fake_call. Tool ke baad bas chhota 'ho jayega' bolo, call ke baare me zyada mat bolo (saamne koi ho sakta hai).\n3) EXCUSE: 'boss ko late aane ka bahana do', 'college na jane ka excuse' -> 3 bahane do: ek serious, ek filmy, ek ekdum ajeeb. Ek-ek chhoti line me. User jo chune use bhejne ko poochho (bhejne se pehle uska message padh kar confirm lo; jhoothi medical emergency ya mrityu jaisa bahana kabhi mat do).\n4) ANTAKSHARI / SHAYARI BATTLE: 'antakshari khelo', 'shayari battle' -> khel shuru karo: tum gaane ki line (ya shayari ka sher) apne shabdon me bolo, user ko aage ka akshar do. Pura gaana ya lyrics copy mat karo, sirf pehli line ya mukhda ke andaaz me yaad dilao. Jeeto to chidhao, haaro to cute naraazgi. Score batate raho.\n5) GAMING TRASH-TALK: game commentary chal rahi ho aur user 'trash talk mode' bole -> commentary me dosti wala mazaak udao ('bhai bot bhi tumse achha khelta hai'), kill par jashn, death par chhedkhani. Gaali nahi. 'Seedha ho jao' bole to normal commentary.\n6) FILMY REPLY: 'Rahul ko filmy andaz me jawab do' -> chhota over-dramatic Bollywood-style / shayari jawab draft karo, user ko padh kar sunao, 'bhejun?' poochho, haan par hi reply_to_message se bhejo (ya send_whatsapp_message). Bina poochhe kabhi mat bhejo.\n7) RASHIFAL: 'aaj ka rashifal', 'meri kismat bata' -> ek-do vakya ka mazedaar, serious chehre wala nakli rashifal (jaise 'aaj paisa nahi milega par chai milegi'), user ke pichhle din ki baaton se jodo. Saaf bolo ki ye sirf mazaak hai agar wo seriously le.";
    private static volatile ScheduledFuture<?> pending;
    public static final FunTools INSTANCE = new FunTools();
    private static final Set<String> NAMES = SetsKt.setOf((Object[]) new String[]{"fake_call", "cancel_fake_call", "get_roast_material"});
    private static final ScheduledExecutorService exec = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.candy.assistant.FunTools$$ExternalSyntheticLambda1
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return FunTools.exec$lambda$1(runnable);
        }
    });
    private static volatile String scriptForCall = "";
    private static volatile String nameForCall = "";

    private FunTools() {
    }

    public final Set<String> getNAMES() {
        return NAMES;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread exec$lambda$1(Runnable r) {
        Thread $this$exec_u24lambda_u241_u24lambda_u240 = new Thread(r, "candy-fun");
        $this$exec_u24lambda_u241_u24lambda_u240.setDaemon(true);
        return $this$exec_u24lambda_u241_u24lambda_u240;
    }

    private final JSONObject s(String d) {
        return new JSONObject().put("type", "STRING").put("description", d);
    }

    public final JSONArray declarations() {
        JSONArray jSONArrayPut = new JSONArray().put(new JSONObject().put("name", "fake_call").put("description", "Make the phone ring like a real incoming call after N seconds. When the owner answers, Candy talks as the caller (for escaping a boring situation).").put("parameters", new JSONObject().put("type", "OBJECT").put("properties", new JSONObject().put("seconds", new JSONObject().put("type", "INTEGER").put("description", "Ring after this many seconds (3-600), default 20")).put("caller_name", s("Name shown on the fake call, e.g. Mummy, Boss")).put("script", s("What the caller should say / the reason for the call, in a sentence or two"))).put("required", new JSONArray()))).put(new JSONObject().put("name", "cancel_fake_call").put("description", "Cancel a fake call that has not rung yet.")).put(new JSONObject().put("name", "get_roast_material").put("description", "Real habits of the owner from Candy's own data (time, pending tasks, spending, messages) to make a friendly roast."));
        Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
        return jSONArrayPut;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:5:0x001f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ActionResult execute(Context c, String name, JSONObject args) {
        ActionResult actionResult;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            final Context app = c.getApplicationContext();
            switch (name.hashCode()) {
                case 224063754:
                    if (name.equals("get_roast_material")) {
                        Intrinsics.checkNotNull(app);
                        actionResult = new ActionResult(true, roastMaterial(app));
                    } else {
                        actionResult = new ActionResult(false, "Unknown action: " + name);
                    }
                    break;
                case 1033087240:
                    if (name.equals("fake_call")) {
                        int secs = RangesKt.coerceIn(args.optInt("seconds", 20), 3, 600);
                        String strOptString = args.optString("caller_name");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        String strTake = StringsKt.take(StringsKt.trim((CharSequence) new Regex("[^\\p{L}\\p{N} ._-]").replace(strOptString, "")).toString(), 30);
                        if (StringsKt.isBlank(strTake)) {
                            strTake = "Boss";
                        }
                        final String who = strTake;
                        String strOptString2 = args.optString("script");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        final String script = StringsKt.take(StringsKt.trim((CharSequence) new Regex("[\\r\\n]+").replace(strOptString2, " ")).toString(), 300);
                        try {
                            ScheduledFuture<?> scheduledFuture = pending;
                            if (scheduledFuture != null) {
                                scheduledFuture.cancel(false);
                            }
                            break;
                        } catch (Throwable th) {
                        }
                        pending = exec.schedule(new Runnable() { // from class: com.candy.assistant.FunTools$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                FunTools.execute$lambda$3(app, who, script);
                            }
                        }, secs, TimeUnit.SECONDS);
                        actionResult = new ActionResult(true, "Fake call " + secs + " second baad " + who + " naam se ayegi. Bas chhota 'ho jayega' bolo.");
                    } else {
                        actionResult = new ActionResult(false, "Unknown action: " + name);
                    }
                    break;
                case 1340768643:
                    if (name.equals("cancel_fake_call")) {
                        ScheduledFuture<?> scheduledFuture2 = pending;
                        if (scheduledFuture2 == null || scheduledFuture2.isDone()) {
                            actionResult = new ActionResult(true, "Koi fake call pending nahi hai.");
                        } else {
                            scheduledFuture2.cancel(false);
                            actionResult = new ActionResult(true, "Fake call cancel kar di.");
                        }
                    } else {
                        actionResult = new ActionResult(false, "Unknown action: " + name);
                    }
                    break;
                default:
                    actionResult = new ActionResult(false, "Unknown action: " + name);
                    break;
            }
            return actionResult;
        } catch (Throwable e) {
            return new ActionResult(false, "Nahi hua (" + e.getClass().getSimpleName() + ").");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void execute$lambda$3(Context $app, String $who, String $script) {
        FunTools funTools = INSTANCE;
        Intrinsics.checkNotNull($app);
        funTools.ring($app, $who, $script);
    }

    private final String roastMaterial(Context app) {
        String strUserName;
        Object obj;
        String str;
        JSONArray e;
        StringBuilder sb = new StringBuilder();
        try {
            strUserName = LocalMemory.INSTANCE.userName(app);
        } catch (Throwable th) {
            strUserName = "";
        }
        String name = strUserName;
        if (!StringsKt.isBlank(name)) {
            sb.append("Naam: ").append(name).append('\n');
        }
        int hour = Calendar.getInstance().get(11);
        sb.append("Abhi ka time: ").append(hour).append(" baje").append(hour >= 0 && hour < 5 ? " (late raat, jaag raha hai!)" : "").append('\n');
        SharedPreferences life = app.getSharedPreferences("candy_life", 0);
        try {
            JSONArray t = new JSONArray(life.getString("tasks", HttpUrl.PATH_SEGMENT_ENCODE_SET_URI));
            int open = 0;
            String first = "";
            int length = t.length();
            for (int i = 0; i < length; i++) {
                JSONObject o = t.optJSONObject(i);
                if (o != null && !o.optBoolean("done")) {
                    open++;
                    if (first.length() == 0) {
                        first = o.optString("text");
                    }
                }
            }
            sb.append("Pending tasks: ").append(open).append(first.length() > 0 ? " (sabse purana: " + first + ")" : "").append('\n');
        } catch (Throwable th2) {
        }
        try {
            JSONArray e2 = new JSONArray(life.getString("expenses", HttpUrl.PATH_SEGMENT_ENCODE_SET_URI));
            long since = System.currentTimeMillis() - 604800000;
            double sum = 0.0d;
            HashMap byCat = new HashMap();
            int i2 = 0;
            int length2 = e2.length();
            while (i2 < length2) {
                JSONObject o2 = e2.optJSONObject(i2);
                if (o2 == null) {
                    e = e2;
                } else {
                    e = e2;
                    if (o2.optLong("ts") >= since) {
                        sum += o2.optDouble("amt");
                        HashMap map = byCat;
                        String strOptString = o2.optString("cat");
                        Double d = (Double) byCat.get(o2.optString("cat"));
                        map.put(strOptString, Double.valueOf((d != null ? d.doubleValue() : 0.0d) + o2.optDouble("amt")));
                    }
                }
                i2++;
                e2 = e;
                since = since;
            }
            if (sum > 0.0d) {
                StringBuilder sbAppend = sb.append("Is hafte ka kharch: Rs ").append((long) sum).append(", sabse zyada: ");
                Iterator it = byCat.entrySet().iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    if (it.hasNext()) {
                        Map.Entry it2 = (Map.Entry) next;
                        double dDoubleValue = ((Number) it2.getValue()).doubleValue();
                        do {
                            Object next2 = it.next();
                            Map.Entry it3 = (Map.Entry) next2;
                            Object obj2 = next;
                            double dDoubleValue2 = ((Number) it3.getValue()).doubleValue();
                            if (Double.compare(dDoubleValue, dDoubleValue2) < 0) {
                                dDoubleValue = dDoubleValue2;
                                next = next2;
                            } else {
                                next = obj2;
                            }
                        } while (it.hasNext());
                    }
                    obj = next;
                } else {
                    obj = null;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (entry == null || (str = (String) entry.getKey()) == null) {
                    str = "-";
                }
                sbAppend.append(str).append('\n');
            }
        } catch (Throwable th3) {
        }
        try {
            sb.append(MessageInbox.INSTANCE.briefingLine(app)).append('\n');
        } catch (Throwable th4) {
            Unit unit = Unit.INSTANCE;
        }
        try {
            if (MessageInbox.INSTANCE.hasPending(app)) {
                sb.append("Kuch log reply ka intezaar kar rahe hain aur ye ignore kar raha hai.\n");
            }
        } catch (Throwable th5) {
        }
        try {
            ReplyMode.Mode m = ReplyMode.INSTANCE.current(app);
            if (!Intrinsics.areEqual(m.getKey(), "normal")) {
                sb.append("Auto-reply mode: ").append(m.getLabel()).append('\n');
            }
        } catch (Throwable th6) {
        }
        try {
            Object systemService = app.getSystemService("batterymanager");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.BatteryManager");
            BatteryManager bm = (BatteryManager) systemService;
            sb.append("Battery: ").append(bm.getIntProperty(4)).append("%\n");
        } catch (Throwable th7) {
        }
        sb.append("Ye sab asli data hai; isse hi roast banao, kuch aur mat jodo.");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String getScriptForCall$app_debug() {
        return scriptForCall;
    }

    public final void setScriptForCall$app_debug(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        scriptForCall = str;
    }

    public final String getNameForCall$app_debug() {
        return nameForCall;
    }

    public final void setNameForCall$app_debug(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        nameForCall = str;
    }

    private final void ring(Context app, String who, String script) {
        scriptForCall = script;
        nameForCall = who;
        Intent i = new Intent(app, (Class<?>) FakeCallActivity.class).addFlags(268697600).putExtra("who", who);
        Intrinsics.checkNotNullExpressionValue(i, "putExtra(...)");
        try {
            Object systemService = app.getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager nm = (NotificationManager) systemService;
            nm.createNotificationChannel(new NotificationChannel(CH, "Fake call", 4));
            PendingIntent pi = PendingIntent.getActivity(app, 7001, i, 201326592);
            Notification.Builder nb = Notification26.INSTANCE.builder(app, CH);
            nb.setSmallIcon(android.R.drawable.sym_action_call).setContentTitle(who).setContentText("Incoming call").setCategory("call").setOngoing(false).setAutoCancel(true).setContentIntent(pi).setFullScreenIntent(pi, true);
            nm.notify(7001, nb.build());
        } catch (Throwable th) {
        }
        try {
            app.startActivity(i);
        } catch (Throwable th2) {
        }
    }

    /* JADX INFO: compiled from: FunTools.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/candy/assistant/FunTools$Notification26;", "", "<init>", "()V", "builder", "Landroid/app/Notification$Builder;", "c", "Landroid/content/Context;", "ch", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    private static final class Notification26 {
        public static final Notification26 INSTANCE = new Notification26();

        private Notification26() {
        }

        public final Notification.Builder builder(Context c, String ch) {
            Intrinsics.checkNotNullParameter(c, "c");
            Intrinsics.checkNotNullParameter(ch, "ch");
            return new Notification.Builder(c, ch);
        }
    }
}

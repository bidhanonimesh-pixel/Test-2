package com.candy.assistant;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: ContactRules.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0002¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0002J\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0006J \u0010\u0017\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0015H\u0002J\u001d\u0010\u0011\u001a\n \f*\u0004\u0018\u00010\u001a0\u001a2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010\u001cJ\u0006\u0010\u001d\u001a\u00020\u001eJ\u001e\u0010\u001f\u001a\u00020 2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u001aR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/candy/assistant/ContactRules;", "", "<init>", "()V", "NAMES", "", "", "getNAMES", "()Ljava/util/Set;", "PROMPT", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "c", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "norm", "s", "list", "", "isMuted", "", "sender", "set", "name", "blocked", "Lorg/json/JSONObject;", "d", "(Ljava/lang/String;)Lorg/json/JSONObject;", "declarations", "Lorg/json/JSONArray;", "execute", "Lcom/candy/assistant/ActionResult;", "args", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class ContactRules {
    public static final ContactRules INSTANCE = new ContactRules();
    private static final Set<String> NAMES = SetsKt.setOf(new String[]{"set_no_autoreply", "list_no_autoreply", "activity_log", "set_avatar_mood"});
    public static final String PROMPT = "\n\nCONTACT RULES: 'Boss/Rahul ko auto-reply mat dena', 'inko khud reply karunga' -> set_no_autoreply(name, blocked=true). 'Wapas auto-reply chalu karo' -> blocked=false. Kaun kaun band hai -> list_no_autoreply. 'Aaj Candy ne kya kya kiya / kis kis ko reply diya' -> activity_log, phir sirf kaam ki baatein bolo (kitne aaye, kisko Candy ne reply diya), puri chat nahi. AVATAR MOOD: 'apna mood happy/sleepy/caring/shy/curious/excited rakho' -> set_avatar_mood(mood). 'Mood normal / auto kar do' -> mood=auto (raat ko sleepy, subah happy, kisi ka kaam pending ho to curious). Ye sirf screen par tumhara chehra badalta hai. CAMERA TASKS: jab user camera me bill, visiting card, receipt ya medicine dikhaye: pehle open_camera (agar band hai), phir padhkar batao. Bill/receipt par total dikhe to poochho 'Kharch me likh dun?' aur haan par add_expense. Visiting card par naam/number dikhe to poochho 'Note kar dun?' aur haan par save_note. Number galat na padho, dhundhla ho to dobara dikhane ko bolo.";

    private ContactRules() {
    }

    public final Set<String> getNAMES() {
        return NAMES;
    }

    private final SharedPreferences prefs(Context c) {
        return c.getApplicationContext().getSharedPreferences("mira_contact_rules", 0);
    }

    private final String norm(String s) {
        String lowerCase = StringsKt.trim((CharSequence) s).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return new Regex("\\s+").replace(lowerCase, " ");
    }

    public final List<String> list(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        Set<String> stringSet = prefs(c).getStringSet("muted", SetsKt.emptySet());
        if (stringSet == null) {
            stringSet = SetsKt.emptySet();
        }
        return CollectionsKt.sorted(CollectionsKt.toList(stringSet));
    }

    public final boolean isMuted(Context c, String sender) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(sender, "sender");
        String s = norm(sender);
        if (s.length() == 0) {
            return false;
        }
        Iterable $this$any$iv = list(c);
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            if (Intrinsics.areEqual(it, s) || KtCompat.contains$default((CharSequence) s, (CharSequence) it, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    private final boolean set(Context c, String name, boolean blocked) {
        final String n = norm(name);
        if (n.length() < 2) {
            return false;
        }
        Set<String> mutableSet = CollectionsKt.toMutableSet(list(c));
        if (blocked) {
            mutableSet.add(n);
        } else {
            CollectionsKt.removeAll(mutableSet, new Function1() { // from class: com.candy.assistant.ContactRules$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ContactRules.set$lambda$1(n, (String) obj));
                }
            });
        }
        prefs(c).edit().putStringSet("muted", mutableSet).apply();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean set$lambda$1(String $n, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it, $n) || ($n.length() >= 3 && KtCompat.contains$default((CharSequence) it, (CharSequence) $n, false, 2, (Object) null));
    }

    private final JSONObject s(String d) {
        return new JSONObject().put("type", "STRING").put("description", d);
    }

    public final JSONArray declarations() {
        JSONArray jSONArrayPut = new JSONArray().put(new JSONObject().put("name", "set_no_autoreply").put("description", "Stop (blocked=true) or allow again (blocked=false) Candy's automatic replies for one contact. Their messages are still remembered.").put("parameters", new JSONObject().put("type", "OBJECT").put("properties", new JSONObject().put("name", s("Contact name as in the chat app")).put("blocked", new JSONObject().put("type", "BOOLEAN").put("description", "true = never auto-reply, false = allow again"))).put("required", new JSONArray().put("name")))).put(new JSONObject().put("name", "set_avatar_mood").put("description", "Pin Candy's resting face on screen: happy, sleepy, caring, shy, curious, excited, neutral, or auto to let her pick by time of day.").put("parameters", new JSONObject().put("type", "OBJECT").put("properties", new JSONObject().put("mood", s("happy | sleepy | caring | shy | curious | excited | neutral | auto"))).put("required", new JSONArray().put("mood")))).put(new JSONObject().put("name", "list_no_autoreply").put("description", "Tell which contacts never get an automatic reply.")).put(new JSONObject().put("name", "activity_log").put("description", "Summary of what Candy did for the owner in the last hours: how many messages came, who got an automatic reply.").put("parameters", new JSONObject().put("type", "OBJECT").put("properties", new JSONObject().put("hours", new JSONObject().put("type", "INTEGER").put("description", "Look back this many hours, default 24")))));
        Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
        return jSONArrayPut;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ActionResult execute(Context c, String name, JSONObject args) {
        ActionResult actionResult;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            try {
                switch (name.hashCode()) {
                    case -2146977344:
                        if (name.equals("set_avatar_mood")) {
                            String strOptString = args.optString("mood");
                            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                            String m = StringsKt.trim((CharSequence) strOptString).toString().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(m, "toLowerCase(...)");
                            if (Intrinsics.areEqual(m, "auto") || AvatarMood.INSTANCE.getPINNABLE().containsKey(m)) {
                                AvatarMood.INSTANCE.pin(c, m);
                                actionResult = new ActionResult(true, "Mood ab " + m + ". Us mood me ek chhota vakya bolo.");
                            } else {
                                actionResult = new ActionResult(false, "Ye mood nahi hai. Options: auto, " + KtCompat.joinToString$default(AvatarMood.INSTANCE.getPINNABLE().keySet(), null, null, null, 0, null, null, 63, null));
                            }
                        }
                        break;
                    case -1946135974:
                        if (name.equals("set_no_autoreply")) {
                            boolean blocked = args.optBoolean("blocked", true);
                            String strOptString2 = args.optString("name");
                            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                            if (!set(c, strOptString2, blocked)) {
                                actionResult = new ActionResult(false, "Naam samajh nahi aaya, user se poochho.");
                            } else {
                                actionResult = new ActionResult(true, (blocked ? new StringBuilder().append("Ab ").append(args.optString("name")).append(" ko auto-reply nahi jayega (message yaad rahega). Chhota confirm.") : new StringBuilder().append(args.optString("name")).append(" ka auto-reply wapas chalu. Chhota confirm.")).toString());
                            }
                        }
                        break;
                    case -1376313442:
                        if (name.equals("list_no_autoreply")) {
                            String strJoinToString$default = KtCompat.joinToString$default(list(c), null, null, null, 0, null, null, 63, null);
                            if (StringsKt.isBlank(strJoinToString$default)) {
                                strJoinToString$default = "kisi ke liye nahi";
                            }
                            actionResult = new ActionResult(true, "Auto-reply band hai: " + ((Object) strJoinToString$default));
                        }
                        break;
                    case 1629136404:
                        actionResult = !name.equals("activity_log") ? new ActionResult(false, "Unknown action: " + name) : new ActionResult(true, MessageInbox.INSTANCE.activitySummary(c, RangesKt.coerceIn(args.optInt("hours", 24), 1, 168)));
                        break;
                    default:
                        break;
                }
                return actionResult;
            } catch (Throwable th) {
                return new ActionResult(false, "Nahi hua (" + th.getClass().getSimpleName() + ").");
            }
        } catch (Throwable th2) {
            return new ActionResult(false, "Nahi hua (" + th2.getClass().getSimpleName() + ").");
        }
    }
}

package com.candy.assistant;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AssistTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010\u000eJ\u001d\u0010\u000f\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010\u000eJ2\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0015H\u0002J\u0006\u0010\u0016\u001a\u00020\u0017J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u000bJ \u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006H\u0002R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/candy/assistant/AssistTools;", "", "<init>", "()V", "NAMES", "", "", "getNAMES", "()Ljava/util/Set;", "PROMPT", "s", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "d", "(Ljava/lang/String;)Lorg/json/JSONObject;", "n", "decl", "name", "desc", "props", "req", "", "declarations", "Lorg/json/JSONArray;", "execute", "Lcom/candy/assistant/ActionResult;", "c", "Landroid/content/Context;", "args", "replyToMessage", "who", "text", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class AssistTools {
    public static final AssistTools INSTANCE = new AssistTools();
    private static final Set<String> NAMES = SetsKt.setOf(new String[]{"add_vip", "remove_vip", "list_vips", "set_reply_mode", "mark_messages_done", "reply_to_message"});
    public static final String PROMPT = "\n\nASSISTANT: VIP: jab user kahe 'Mummy ko VIP bana do' / 'Rahul VIP hai' to add_vip call karo; hataane ko remove_vip; list ke liye list_vips. VIP ka message sabse pehle aur pehle batao. MODES: jab user kahe 'meeting mode ON', 'busy mode', 'padhai mode', 'driving mode', 'sleep mode' ya 'normal mode' to set_reply_mode call karo (agar user time bataye jaise 2 ghante to minutes me do, warna 0). Mode se Auto-Reply sabko batata hai ki owner abhi kya kar raha hai. FOLLOW-UP: get_recent_messages me jo line [KAAM] se shuru ho wo kisi ka maanga hua kaam hai (call karna, urgent, time/paisa). Usko pehle batao, phir poocho 'Reminder laga dun?'. Haan par set_timer ya set_alarm se laga do. Jab user bole 'ho gaya' / 'call kar liya' to mark_messages_done call karo (sender me naam do). VOICE REPLY: jab user kahe 'Rahul ko bol do main 6 baje call karunga' to reply_to_message(sender, message) call karo, message user ke shabdon me hi, chhota. Agar tool bole ki chat ka reply option nahi mila to send_whatsapp_message use karo.";

    private AssistTools() {
    }

    public final Set<String> getNAMES() {
        return NAMES;
    }

    private final JSONObject s(String d) {
        return new JSONObject().put("type", "STRING").put("description", d);
    }

    private final JSONObject n(String d) {
        return new JSONObject().put("type", "INTEGER").put("description", d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ JSONObject decl$default(AssistTools assistTools, String str, String str2, JSONObject jSONObject, List list, int i, Object obj) {
        if ((i & 8) != 0) {
            list = CollectionsKt.emptyList();
        }
        return assistTools.decl(str, str2, jSONObject, list);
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
        JSONArray jSONArrayPut = new JSONArray().put(decl("add_vip", "Mark a contact as VIP (important person). Their messages are announced first, even when Candy is closed.", new JSONObject().put("name", s("Contact name exactly as it appears in the chat app, e.g. 'Mummy'")), CollectionsKt.listOf("name"))).put(decl("remove_vip", "Remove a contact from the VIP list.", new JSONObject().put("name", s("Contact name")), CollectionsKt.listOf("name"))).put(decl$default(this, "list_vips", "Tell which contacts are VIP right now.", null, null, 8, null)).put(decl("set_reply_mode", "Set the Auto-Reply mode so Candy tells people what the owner is doing. mode: normal, busy, meeting, study, driving or sleep. minutes: how long the mode stays (0 = until the user changes it).", new JSONObject().put("mode", s("normal | busy | meeting | study | driving | sleep")).put("minutes", n("Minutes until the mode ends itself, 0 for no limit")), CollectionsKt.listOf("mode"))).put(decl$default(this, "mark_messages_done", "Mark the pending [KAAM] follow-ups of a person as done (user said 'ho gaya', 'call kar liya'). Leave sender empty to clear all.", new JSONObject().put("sender", s("Part of the contact name, or empty for all")), null, 8, null)).put(decl("reply_to_message", "Send a short text reply to a chat that has a recent message notification, exactly in the words the user wants (no screen control). Use when the user says e.g. 'Rahul ko bol do main 6 baje call karunga'.", new JSONObject().put("sender", s("Contact name as in the chat")).put("message", s("The reply text, short, in the user's words")), CollectionsKt.listOf(new String[]{"sender", "message"})));
        Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
        return jSONArrayPut;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ActionResult execute(Context c, String name, JSONObject args) {
        String str;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        switch (name.hashCode()) {
            case -1224018185:
                if (name.equals("list_vips")) {
                    String strJoinToString$default = KtCompat.joinToString$default(CandyVip.INSTANCE.list(c), null, null, null, 0, null, null, 63, null);
                    if (StringsKt.isBlank(strJoinToString$default)) {
                        strJoinToString$default = "abhi koi nahi";
                    }
                    return new ActionResult(true, "VIP contacts: " + ((Object) strJoinToString$default));
                }
                return new ActionResult(false, "Unknown assist action: " + name);
            case -1148242049:
                if (name.equals("add_vip")) {
                    CandyVip candyVip = CandyVip.INSTANCE;
                    String strOptString = args.optString("name");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    if (!candyVip.add(c, strOptString)) {
                        return new ActionResult(false, "Naam samajh nahi aaya. User se naam dobara poochho.");
                    }
                    String strOptString2 = args.optString("name");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    return new ActionResult(true, "VIP list me add ho gaya: " + StringsKt.trim((CharSequence) strOptString2).toString() + ". Ab inka message sabse pehle bataungi. Chhote vakya me confirm karo.");
                }
                return new ActionResult(false, "Unknown assist action: " + name);
            case -300926813:
                if (name.equals("mark_messages_done")) {
                    MessageInbox messageInbox = MessageInbox.INSTANCE;
                    String strOptString3 = args.optString("sender");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    int k = messageInbox.markDone(c, strOptString3);
                    return new ActionResult(true, k > 0 ? k + " kaam done mark ho gaye." : "Koi pending kaam nahi mila.");
                }
                return new ActionResult(false, "Unknown assist action: " + name);
            case -82299208:
                if (name.equals("reply_to_message")) {
                    String strOptString4 = args.optString("sender");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    String strOptString5 = args.optString("message");
                    Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                    return replyToMessage(c, strOptString4, strOptString5);
                }
                break;
            case 754026965:
                if (name.equals("set_reply_mode")) {
                    ReplyMode replyMode = ReplyMode.INSTANCE;
                    String strOptString6 = args.optString("mode");
                    Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                    ReplyMode.Mode m = replyMode.find(strOptString6);
                    if (m == null) {
                        return new ActionResult(false, "Mode samajh nahi aaya. Options: normal, busy, meeting, study (padhai), driving, sleep.");
                    }
                    int mins = RangesKt.coerceIn(args.optInt("minutes", 0), 0, 1440);
                    ReplyMode.INSTANCE.set(c, m, mins);
                    boolean on = CandyAutoReplyModule.INSTANCE.settings(c).getEnabled();
                    String label = m.getLabel();
                    if (Intrinsics.areEqual(m.getKey(), "normal")) {
                        str = "wapas normal.";
                    } else {
                        str = "ON" + (mins > 0 ? " (" + mins + " minute ke liye)." : ".");
                    }
                    return new ActionResult(true, label + " mode " + str + (!on ? " DHYAN: Auto-Reply abhi OFF hai, to jab tak Settings me Auto-Reply ON nahi hoga koi reply nahi jayega. User ko ye batao." : "") + " Chhote vakya me confirm karo.");
                }
                break;
            case 1098911202:
                if (name.equals("remove_vip")) {
                    CandyVip candyVip2 = CandyVip.INSTANCE;
                    String strOptString7 = args.optString("name");
                    Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                    if (candyVip2.remove(c, strOptString7)) {
                        return new ActionResult(true, "VIP list se hata diya.");
                    }
                    String strJoinToString$default2 = KtCompat.joinToString$default(CandyVip.INSTANCE.list(c), null, null, null, 0, null, null, 63, null);
                    if (StringsKt.isBlank(strJoinToString$default2)) {
                        strJoinToString$default2 = "koi nahi";
                    }
                    return new ActionResult(false, "Ye naam VIP list me nahi mila. Current VIP: " + ((Object) strJoinToString$default2));
                }
                break;
            default:
                return new ActionResult(false, "Unknown assist action: " + name);
        }
        return new ActionResult(false, "Unknown assist action: " + name);
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:52:0x0105  */
    private final ActionResult replyToMessage(Context c, String who, String text) {
        Iterable iterableEmptyList;
        Collection destination$iv$iv;
        Iterable $this$filterTo$iv$iv;
        int $i$f$filterTo;
        Iterator it;
        Notification n;
        Notification.Action action;
        RemoteInput[] inputs;
        CharSequence charSequence;
        String str;
        char c2;
        boolean z;
        boolean z2;
        Bundle bundle;
        CharSequence charSequence2;
        String string;
        String w = StringsKt.trim((CharSequence) who).toString().toLowerCase(Locale.ROOT);
        String str2 = "toLowerCase(...)";
        Intrinsics.checkNotNullExpressionValue(w, "toLowerCase(...)");
        String msg = StringsKt.take(StringsKt.trim((CharSequence) text).toString(), 500);
        if (w.length() < 2 || StringsKt.isBlank(msg)) {
            return new ActionResult(false, "Kisko aur kya bolna hai, ye dono chahiye. User se poochho.");
        }
        CandyNotificationListener l = CallAssist.INSTANCE.getListener();
        if (l == null) {
            return new ActionResult(false, "Notification access OFF hai. User ko Settings > Message reading ON karne ko bolo.");
        }
        if (!AuthGate.INSTANCE.require(c, "Message bhejna")) {
            return new ActionResult(false, "Fingerprint/PIN verify nahi hua, message NAHI bheja.");
        }
        try {
            StatusBarNotification[] activeNotifications = l.getActiveNotifications();
            iterableEmptyList = activeNotifications != null ? ArraysKt.toList(activeNotifications) : null;
            if (iterableEmptyList == null) {
                iterableEmptyList = CollectionsKt.emptyList();
            }
            while (true) {
                int $i$f$filterTo2 = $i$f$filterTo;
                Iterable $this$filterTo$iv$iv2 = $this$filterTo$iv$iv;
                if (!it.hasNext()) {
                    break;
                }
                Object element$iv$iv = it.next();
                StatusBarNotification sbn = (StatusBarNotification) element$iv$iv;
                if (!CandyAutoReplyModule.INSTANCE.getSUPPORTED_PACKAGES().contains(sbn.getPackageName()) || Intrinsics.areEqual(sbn.getPackageName(), c.getPackageName())) {
                    str = str2;
                    c2 = 2;
                } else {
                    Notification notification = sbn.getNotification();
                    if (notification == null || (bundle = notification.extras) == null || (charSequence2 = bundle.getCharSequence("android.title")) == null || (string = charSequence2.toString()) == null) {
                        str = str2;
                        c2 = 2;
                        z = true;
                    } else {
                        String lowerCase = string.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, str2);
                        if (lowerCase != null) {
                            str = str2;
                            c2 = 2;
                            z = true;
                            z2 = KtCompat.contains$default((CharSequence) lowerCase, (CharSequence) w, false, 2, (Object) null);
                        } else {
                            str = str2;
                            c2 = 2;
                            z = true;
                        }
                    }
                    if (!z2) {
                    }
                    if (z) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $i$f$filterTo = $i$f$filterTo2;
                    $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
                    str2 = str;
                }
                z = false;
                if (z) {
                    destination$iv$iv.add(element$iv$iv);
                }
                $i$f$filterTo = $i$f$filterTo2;
                $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
                str2 = str;
            }
        } catch (Throwable th) {
            iterableEmptyList = CollectionsKt.emptyList();
        }
        Iterable active = iterableEmptyList;
        Iterable $this$filter$iv = active;
        destination$iv$iv = new ArrayList();
        $this$filterTo$iv$iv = $this$filter$iv;
        $i$f$filterTo = 0;
        it = $this$filterTo$iv$iv.iterator();
        Iterable $this$sortedByDescending$iv = (List) destination$iv$iv;
        List<StatusBarNotification> match = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.candy.assistant.AssistTools$replyToMessage$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(Object t, Object t2) {
                StatusBarNotification it2 = (StatusBarNotification) t2;
                StatusBarNotification it3 = (StatusBarNotification) t;
                return ComparisonsKt.compareValues(Long.valueOf(it2.getPostTime()), Long.valueOf(it3.getPostTime()));
            }
        });
        for (StatusBarNotification sbn2 : match) {
            Notification n2 = sbn2.getNotification();
            if (n2 != null && (action = CandyAutoReplyModule.INSTANCE.findReplyAction$app_debug((n = n2))) != null && (inputs = action.getRemoteInputs()) != null) {
                try {
                    Intent fill = new Intent();
                    Bundle res = new Bundle();
                    RemoteInput[] remoteInputArr = inputs;
                    int length = remoteInputArr.length;
                    int i = 0;
                    while (i < length) {
                        try {
                            RemoteInput[] remoteInputArr2 = remoteInputArr;
                            Notification n3 = n;
                            try {
                                res.putCharSequence(remoteInputArr[i].getResultKey(), msg);
                                i++;
                                remoteInputArr = remoteInputArr2;
                                n = n3;
                            } catch (Exception e) {
                                return new ActionResult(false, "Reply bhejna fail hua (" + e.getClass().getSimpleName() + "). send_whatsapp_message try karo.");
                            }
                        } catch (Exception e2) {
                            return new ActionResult(false, "Reply bhejna fail hua (" + e2.getClass().getSimpleName() + "). send_whatsapp_message try karo.");
                        }
                    }
                    Notification n4 = n;
                    try {
                        RemoteInput.addResultsToIntent(inputs, fill, res);
                        try {
                            action.actionIntent.send(c, 0, fill, null, null);
                            try {
                                Bundle bundle2 = n4.extras;
                                String string2 = (bundle2 == null || (charSequence = bundle2.getCharSequence("android.title")) == null) ? null : charSequence.toString();
                                if (string2 == null) {
                                    string2 = "";
                                }
                                String str3 = string2;
                                if (StringsKt.isBlank(str3)) {
                                    str3 = who;
                                }
                                String title = str3;
                                MessageInbox messageInbox = MessageInbox.INSTANCE;
                                MessageInbox messageInbox2 = MessageInbox.INSTANCE;
                                String packageName = sbn2.getPackageName();
                                Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                                messageInbox.addOwnerReply(c, messageInbox2.appLabel(c, packageName), title, msg);
                                return new ActionResult(true, "Reply bhej diya (" + title + " ko). Chhote vakya me user ko confirm karo.");
                            } catch (Exception e3) {
                                return new ActionResult(false, "Reply bhejna fail hua (" + e3.getClass().getSimpleName() + "). send_whatsapp_message try karo.");
                            }
                        } catch (Exception e4) {
                            return new ActionResult(false, "Reply bhejna fail hua (" + e4.getClass().getSimpleName() + "). send_whatsapp_message try karo.");
                        }
                    } catch (Exception e5) {
                        return new ActionResult(false, "Reply bhejna fail hua (" + e5.getClass().getSimpleName() + "). send_whatsapp_message try karo.");
                    }
                } catch (Exception e6) {
                    return new ActionResult(false, "Reply bhejna fail hua (" + e6.getClass().getSimpleName() + "). send_whatsapp_message try karo.");
                }
            }
        }
        return new ActionResult(false, "'" + who + "' ki koi taza chat notification nahi mili (ya usme Reply option nahi). Agar WhatsApp hai to send_whatsapp_message tool se bhejo, warna user ko batao.");
    }
}

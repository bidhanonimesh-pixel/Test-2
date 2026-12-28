package com.candy.assistant;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: SingTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0002J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0018J\u001d\u0010\u0019\u001a\n \u001a*\u0004\u0018\u00010\u00180\u00182\u0006\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010\u001cJ\u0006\u0010\u001d\u001a\u00020\u001eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R \u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/candy/assistant/SingTools;", "", "<init>", "()V", "NAMES", "", "", "getNAMES", "()Ljava/util/Set;", "PROMPT", "POOL", "", "", "recent", "Lkotlin/collections/ArrayDeque;", "pick", "mood", "letter", "execute", "Lcom/candy/assistant/ActionResult;", "c", "Landroid/content/Context;", "name", "args", "Lorg/json/JSONObject;", "s", "kotlin.jvm.PlatformType", "d", "(Ljava/lang/String;)Lorg/json/JSONObject;", "declarations", "Lorg/json/JSONArray;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class SingTools {
    public static final String PROMPT = "\n\nSING MODE: jab user bole 'gaana suna', 'koi song suna do', 'random song gao', 'kuch gungunao', 'antakshari ka gaana' -> sing_song call karo (song naam bola ho to song me daalo, warna khali chhodo, mood ya letter bola ho to wo daalo). Tool jo command de wahi karo: apni awaaz me gaana gao, phir ruk jao.";
    public static final SingTools INSTANCE = new SingTools();
    private static final Set<String> NAMES = SetsKt.setOf("sing_song");
    private static final Map<String, List<String>> POOL = MapsKt.mapOf(TuplesKt.to(GirlfriendMode.ROMANTIC, CollectionsKt.listOf((Object[]) new String[]{"Tum Hi Ho", "Raabta", "Tera Ban Jaunga", "Kal Ho Naa Ho", "Pehla Nasha", "Tujhe Dekha To", "Channa Mereya", "Hawayein"})), TuplesKt.to("happy", CollectionsKt.listOf((Object[]) new String[]{"Badtameez Dil", "Gallan Goodiyan", "Zingaat", "London Thumakda", "Kar Gayi Chull", "Balam Pichkari", "Kala Chashma", "Ghungroo"})), TuplesKt.to("sad", CollectionsKt.listOf((Object[]) new String[]{"Agar Tum Saath Ho", "Tum Se Hi", "Phir Bhi Tumko Chahunga", "Tadap Tadap", "Ae Dil Hai Mushkil", "Judaai"})), TuplesKt.to("old", CollectionsKt.listOf((Object[]) new String[]{"Lag Ja Gale", "Pal Pal Dil Ke Paas", "Chura Liya Hai Tumne", "Mere Sapno Ki Rani", "Kabhi Kabhi Mere Dil Mein", "Ek Ladki Ko Dekha"})), TuplesKt.to("kids", CollectionsKt.listOf((Object[]) new String[]{"Twinkle Twinkle Little Star", "Johny Johny Yes Papa", "Chanda Mama Door Ke", "Machli Jal Ki Rani Hai", "Lakdi Ki Kathi"})));
    private static final ArrayDeque<String> recent = new ArrayDeque<>();

    private SingTools() {
    }

    public final Set<String> getNAMES() {
        return NAMES;
    }

    private final String pick(String mood, String letter) {
        List<String> listFlatten = CollectionsKt.flatten(POOL.values());
        Map<String, List<String>> map = POOL;
        String lowerCase = StringsKt.trim((CharSequence) mood).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        List<String> list = map.get(lowerCase);
        if (list == null) {
            list = listFlatten;
        }
        List<String> list2 = list;
        String l = StringsKt.take(StringsKt.trim((CharSequence) letter).toString(), 1);
        if (l.length() > 0) {
            List<String> $this$filter$iv = listFlatten;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String it = (String) element$iv$iv;
                if (StringsKt.startsWith(it, l, true)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            ArrayList arrayList = (List) destination$iv$iv;
            if (!arrayList.isEmpty()) {
                list2 = arrayList;
            }
        }
        Iterable $this$filter$iv2 = list2;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            String it2 = (String) element$iv$iv2;
            if (!recent.contains(it2)) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        Collection collection = (List) destination$iv$iv2;
        if (collection.isEmpty()) {
            collection = list2;
        }
        List fresh = collection;
        String choice = (String) CollectionsKt.random(fresh, Random.INSTANCE);
        recent.addLast(choice);
        while (recent.size() > 6) {
            recent.removeFirst();
        }
        return choice;
    }

    public final ActionResult execute(Context c, String name, JSONObject args) {
        String song;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        if (!Intrinsics.areEqual(name, "sing_song")) {
            return new ActionResult(false, "Unknown action: " + name);
        }
        String strOptString = args.optString("song");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String asked = StringsKt.trim((CharSequence) strOptString).toString();
        boolean random = (asked.length() == 0) || StringsKt.equals(asked, "random", true);
        if (random) {
            String strOptString2 = args.optString("mood");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            String strOptString3 = args.optString("letter");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            song = pick(strOptString2, strOptString3);
        } else {
            song = StringsKt.take(asked, 80);
        }
        int lines = RangesKt.coerceIn(args.optInt("lines", 8), 4, 12);
        String intro = random ? "Gaana tumne chuna nahi, to khud '" + song + "' chuno. " : "";
        return new ActionResult(true, intro + "SINGING COMMAND: '" + song + "' ko ab GAAO, bolo mat. Kam se kam " + lines + " lines gao (mukhda + pehla antara), beech me mat ruko. Gaane ki tarah: har shabd ka swar (vowel) lamba kheencho (jaise tuuum hiii hooo), sur ko upar-neeche ghumao, taal me (beat ke saath) gao, line ke aakhir me note ko thaam ke lamba karo, aur beech me halka 'hmm / aaa / laa laa' gungunao. Awaaz pehle se zyada ooonchi pitch par rakho, har line me melody badalti rahe, ek hi tone me padhna sabse badi galti hai. Pyaar aur emotion ke saath gao jaise stage par gaa rahi ho. Agar lyrics poore yaad na hon, jitne yaad hain gao aur baaki gungunao (hmm hmm) taaki gaana chalta rahe. Poora gaana mat gao, " + lines + " lines ke baad hi ruko. Phir ek chhoti cute line me poocho 'ab tum gao? ya agla suna dun?'. Tag ya tool ka naam kabhi mat bolna.");
    }

    private final JSONObject s(String d) {
        return new JSONObject().put("type", "STRING").put("description", d);
    }

    public final JSONArray declarations() {
        JSONArray jSONArrayPut = new JSONArray().put(new JSONObject().put("name", "sing_song").put("description", "Candy sings a verse (4-12) of a song in her own voice, like in antakshari. Leave song empty for a random song.").put("parameters", new JSONObject().put("type", "OBJECT").put("properties", new JSONObject().put("song", s("Song name if the user asked for one. Empty or 'random' for a random song.")).put("mood", s("Optional for random: romantic, happy, sad, old or kids")).put("letter", s("Optional antakshari letter the song must start with")).put("lines", new JSONObject().put("type", "INTEGER").put("description", "How many lines to sing, 4-12, default 8"))).put("required", new JSONArray())));
        Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
        return jSONArrayPut;
    }
}

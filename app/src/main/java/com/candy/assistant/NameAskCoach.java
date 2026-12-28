package com.candy.assistant;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NameAskCoach.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/candy/assistant/NameAskCoach;", "", "<init>", "()V", "KEY", "", "FIRST", "", "SECOND", "LATER", "prompt", "context", "Landroid/content/Context;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class NameAskCoach {
    private static final String KEY = "name_ask_sessions";
    public static final NameAskCoach INSTANCE = new NameAskCoach();
    private static final List<String> FIRST = CollectionsKt.listOf((Object[]) new String[]{"waise dost, tumhara naam kya hai?", "ek baat batao, tumhe kya bulaun? naam kya hai tumhara?", "chalo pehchaan to ho jaye, tumhara naam kya hai?", "mujhe tumhara naam jaanna hai, bataoge na?", "waise tumhe main kis naam se bulaun?", "tum mujhe jaante ho, par main tumhe nahi, naam to batao apna!"});
    private static final List<String> SECOND = CollectionsKt.listOf((Object[]) new String[]{"arre, tumne abhi tak apna naam nahi bataya!", "hmm, pichli baar bhi poocha tha, naam kya hai tumhara?", "tumne to abhi tak naam hi nahi bataya, kab bataoge?", "mujhe yaad hai tumne naam nahi bataya tha, ab bata do na!", "ruko ruko, pehle apna naam batao, phir aage baat karte hain.", "abhi bhi tumhara naam nahi pata mujhe, kya naam hai tumhara?"});
    private static final List<String> LATER = CollectionsKt.listOf((Object[]) new String[]{"aiyoo, itni baar mil li par tumhara naam abhi tak nahi pata, ab to bata do!", "main rooth jaungi haan, abhi tak tumne naam nahi bataya!", "tumhara naam jaane bina main kisi aur ko nahi bulaungi, batao na!", "kitni baar poochun, naam batao na, please please please?", "sach me abhi tak naam nahi bataya? ab to sharam aani chahiye tumhe, naam batao!", "chalo ek deal: tum naam batao, main ek mazedaar baat bataungi."});

    private NameAskCoach() {
    }

    public final String prompt(Context context) {
        Pair pair;
        Intrinsics.checkNotNullParameter(context, "context");
        if (LocalMemory.INSTANCE.hasName(context)) {
            return "";
        }
        SharedPreferences p = context.getSharedPreferences("mira_settings", 0);
        long now = System.currentTimeMillis();
        long last = p.getLong("name_ask_last", 0L);
        int n = p.getInt(KEY, 0);
        if (n == 0 || now - last > 600000) {
            n++;
            p.edit().putInt(KEY, n).apply();
        }
        p.edit().putLong("name_ask_last", now).apply();
        switch (n) {
            case 1:
                pair = TuplesKt.to("PEHLI baat-cheet", FIRST);
                break;
            case 2:
                pair = TuplesKt.to("DOOSRI baat-cheet", SECOND);
                break;
            default:
                pair = TuplesKt.to(n + "-vi baat-cheet (ab tak naam nahi bataya)", LATER);
                break;
        }
        String stage = (String) pair.component1();
        List pool = (List) pair.component2();
        return "\n\nNAAM POOCHNE KA SILSILA (user ka naam abhi saved nahi hai; ye " + stage + " hai): Har jawab ke bilkul ANT me ek chhoti si nayi line me pyaar se uska naam pucho. Ye ek hi style me kabhi nahi: is baat-cheet me pehle jo line bol chuki ho use kabhi dohrana mat, har baar naye shabd, naya andaaz (mazaak, shikayat, curiosity, thoda rootha hua, pyaar bhara). Purani atki hui line (\"kab se dost bula rahi hoon\") bilkul band. Is baat-cheet ka tone ye hona chahiye (sirf andaaz, word-to-word mat bolo): " + CollectionsKt.joinToString$default(CollectionsKt.shuffled(pool), " | ", null, null, 0, null, null, 62, null) + ". Har naam-wali line me \"naam\" shabd aur ek sawaal zaroor ho. Jaise hi user apna naam bata de, pucho mat, bas naam use karo. Agar user kisi zaroori kaam ke beech me ho (call, alarm, urgent kaam) to us jawab me naam mat pucho.";
    }
}

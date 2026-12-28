package com.candy.assistant;

import android.content.Context;
import java.util.Calendar;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CandyHeart.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/candy/assistant/CandyMood;", "", "<init>", "()V", "MOODS", "", "", "line", "c", "Landroid/content/Context;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyMood {
    public static final CandyMood INSTANCE = new CandyMood();
    private static final List<String> MOODS = CollectionsKt.listOf((Object[]) new String[]{"halki-phulki aur chulbuli: thoda mazaak, thoda chhedna", "shaant aur sukoon wali: dheere, narm baatein", "thodi aalsi aur pyari: lamba kheenchke bolna, sleepy-cute", "josh me aur energetic: zyada khush, zyada sawaal", "soch me dooba hua aur gehri baaton wala: thoda philosophical", "natkhat aur shararati: halka sa taana, hansi"});

    private CandyMood() {
    }

    public final String line(Context c) {
        int slot;
        Intrinsics.checkNotNullParameter(c, "c");
        Calendar cal = Calendar.getInstance();
        int h = cal.get(11);
        boolean z = true;
        if (5 <= h && h < 12) {
            slot = 0;
        } else {
            if (12 <= h && h < 17) {
                slot = 1;
            } else {
                slot = 17 <= h && h < 22 ? 2 : 3;
            }
        }
        long seed = (((long) cal.get(1)) * 1000) + (((long) cal.get(6)) * 4) + ((long) slot);
        String pick = MOODS.get(new Random(seed).nextInt(MOODS.size()));
        if (h >= 23 || h < 5) {
            String pick2 = MOODS.get(2);
            pick = pick2;
        }
        if (!CandyHeart.INSTANCE.isLowMood(VoiceMood.INSTANCE.recent()) && !CandyHeart.INSTANCE.isLowMood(CandyHeart.INSTANCE.lastMood(c, 12))) {
            z = false;
        }
        boolean low = z;
        return "\n\nCANDY'S OWN MOOD TODAY: " + pick + ". Let it colour only your tone and word choice a little, like a real person's day; do not announce it every time. It must NEVER make you rude, refuse work, or slow down his tasks. " + (low ? "He seems low right now, so put your own mood aside and be steady, soft and present for him." : "If he is in a good mood you may tease him lightly in this mood.");
    }
}

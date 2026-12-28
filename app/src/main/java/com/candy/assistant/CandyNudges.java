package com.candy.assistant;

import android.content.Context;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: CandyHeart.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/candy/assistant/CandyNudges;", "", "<init>", "()V", "PREFIX", "", "SLOTS", "", "Lkotlin/Pair;", "sync", "", "c", "Landroid/content/Context;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyNudges {
    public static final String PREFIX = "Nudge: ";
    public static final CandyNudges INSTANCE = new CandyNudges();
    private static final List<Pair<String, String>> SLOTS = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("08:30", "Good morning! Naashta kar liya? Pehle thoda paani pi lo, phir din shuru karo."), TuplesKt.to("23:30", "Der ho gayi hai, ab phone rakh do aur so jao. Kal phir baat karenge.")});

    private CandyNudges() {
    }

    public final void sync(Context c) {
        Long when;
        Intrinsics.checkNotNullParameter(c, "c");
        try {
            Context app = c.getApplicationContext();
            CandyHeart candyHeart = CandyHeart.INSTANCE;
            Intrinsics.checkNotNull(app);
            if (!candyHeart.nudgesOn(app)) {
                BrainScheduler.INSTANCE.removeByPrefix(app, PREFIX);
                return;
            }
            for (Pair<String, String> pair : SLOTS) {
                String at = pair.component1();
                String text = pair.component2();
                String full = PREFIX + text;
                if (!BrainScheduler.INSTANCE.hasText(app, full) && (when = BrainScheduler.INSTANCE.parseWhen(at, 0)) != null) {
                    long whenMs = when.longValue();
                    BrainScheduler.INSTANCE.addItem(app, "reminder", full, "", new JSONObject(), "", whenMs, "daily");
                }
            }
        } catch (Throwable th) {
        }
    }
}

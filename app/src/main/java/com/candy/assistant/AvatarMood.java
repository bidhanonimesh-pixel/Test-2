package com.candy.assistant;

import android.content.Context;
import android.os.SystemClock;
import java.util.Calendar;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimeAvatar.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0006J\u000e\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/candy/assistant/AvatarMood;", "", "<init>", "()V", "PINNABLE", "", "", "Lcom/candy/assistant/Face;", "getPINNABLE", "()Ljava/util/Map;", "cached", "cachedAt", "", "pinned", "c", "Landroid/content/Context;", "pin", "", "mood", "idleFace", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class AvatarMood {
    public static final AvatarMood INSTANCE = new AvatarMood();
    private static final Map<String, Face> PINNABLE = MapsKt.mapOf(TuplesKt.to("happy", Face.HAPPY), TuplesKt.to("sleepy", Face.SLEEPY), TuplesKt.to("caring", Face.CARING), TuplesKt.to("shy", Face.SHY), TuplesKt.to("curious", Face.CURIOUS), TuplesKt.to("neutral", Face.NEUTRAL), TuplesKt.to("excited", Face.EXCITED), TuplesKt.to("angry", Face.ANGRY));
    private static Face cached = Face.NEUTRAL;
    private static long cachedAt;

    private AvatarMood() {
    }

    public final Map<String, Face> getPINNABLE() {
        return PINNABLE;
    }

    public final String pinned(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        String string = c.getApplicationContext().getSharedPreferences("mira_avatar_mood", 0).getString("pinned", "auto");
        return string == null ? "" : string;
    }

    public final void pin(Context c, String mood) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(mood, "mood");
        c.getApplicationContext().getSharedPreferences("mira_avatar_mood", 0).edit().putString("pinned", mood).apply();
        cachedAt = 0L;
    }

    public final Face idleFace(Context c) {
        Face face;
        Intrinsics.checkNotNullParameter(c, "c");
        long now = SystemClock.uptimeMillis();
        if (cachedAt != 0 && now - cachedAt < AssistantStateMachine.WAKE_TOKEN_TTL_MS) {
            return cached;
        }
        cachedAt = now;
        try {
            String p = pinned(c);
            int hour = Calendar.getInstance().get(11);
            String mode = ReplyMode.INSTANCE.current(c).getKey();
            if (PINNABLE.containsKey(p)) {
                face = (Face) MapsKt.getValue(PINNABLE, p);
            } else if (Intrinsics.areEqual(mode, "sleep") || hour < 5) {
                face = Face.SLEEPY;
            } else if (MessageInbox.INSTANCE.hasPending(c)) {
                face = Face.CURIOUS;
            } else {
                boolean z = false;
                if (5 <= hour && hour < 11) {
                    z = true;
                }
                face = z ? Face.HAPPY : Face.NEUTRAL;
            }
        } catch (Throwable th) {
            face = Face.NEUTRAL;
        }
        cached = face;
        return cached;
    }
}

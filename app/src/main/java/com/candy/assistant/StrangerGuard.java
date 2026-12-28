package com.candy.assistant;

import android.content.Context;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StrangerGuard.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u001a\u001a\u00020\rJ\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0010\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u000e\u0010 \u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010!\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R(\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/candy/assistant/StrangerGuard;", "", "<init>", "()V", "MAX", "", "DEBOUNCE_MS", "", "LOCK_COOLDOWN_MS", "EXPIRE_MS", "sender", "Lkotlin/Function1;", "", "", "getSender", "()Lkotlin/jvm/functions/Function1;", "setSender", "(Lkotlin/jvm/functions/Function1;)V", "strikes", "lastStrikeAt", "seriesStartAt", "lastLockAt", "incidentAt", "incidentCount", "incidentPhoto", "Ljava/io/File;", "reset", "enabled", "", "c", "Landroid/content/Context;", "ownerName", "onStranger", "onOwner", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class StrangerGuard {
    private static final long DEBOUNCE_MS = 12000;
    private static final long EXPIRE_MS = 300000;
    public static final StrangerGuard INSTANCE = new StrangerGuard();
    private static final long LOCK_COOLDOWN_MS = 600000;
    public static final int MAX = 6;
    private static volatile long incidentAt;
    private static volatile int incidentCount;
    private static volatile File incidentPhoto;
    private static volatile long lastLockAt;
    private static volatile long lastStrikeAt;
    private static volatile Function1<? super String, Unit> sender;
    private static volatile long seriesStartAt;
    private static volatile int strikes;

    private StrangerGuard() {
    }

    public final Function1<String, Unit> getSender() {
        return (Function1<String, Unit>) sender;
    }

    public final void setSender(Function1<? super String, Unit> function1) {
        sender = function1;
    }

    public final void reset() {
        strikes = 0;
    }

    public final boolean enabled(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return c.getApplicationContext().getSharedPreferences("mira_settings", 0).getBoolean("stranger_guard_on", true);
    }

    private final String ownerName(Context c) {
        String n;
        try {
            String field = PersonalProfileStore.INSTANCE.getField(c, "preferred_name");
            if (StringsKt.isBlank(field)) {
                field = PersonalProfileStore.INSTANCE.getField(c, "name");
            }
            n = field;
        } catch (Throwable th) {
            n = "";
        }
        String str = n;
        if (StringsKt.isBlank(str)) {
            str = "owner";
        }
        return str;
    }

    public final void onStranger(final Context c) {
        Function1<? super String, Unit> function1;
        String tone;
        Intrinsics.checkNotNullParameter(c, "c");
        if (!enabled(c) || !VoiceLock.INSTANCE.active(c) || CandyLock.INSTANCE.isEngaged(c) || (function1 = sender) == null) {
            return;
        }
        final long now = System.currentTimeMillis();
        if (now - lastStrikeAt < DEBOUNCE_MS) {
            return;
        }
        if (now - lastStrikeAt > 300000) {
            strikes = 0;
        }
        lastStrikeAt = now;
        strikes++;
        if (strikes == 1) {
            seriesStartAt = now;
        }
        VoiceDiag.INSTANCE.log(VoiceDiag.Ev.UNKNOWN, "stranger strike " + strikes + "/6");
        incidentCount++;
        if (incidentAt == 0) {
            incidentAt = now;
        }
        if (strikes == 1 || incidentPhoto == null) {
            IntruderShot.INSTANCE.capture(c, new Function1() { // from class: com.candy.assistant.StrangerGuard$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StrangerGuard.onStranger$lambda$2((File) obj);
                }
            });
        }
        String n = ownerName(c);
        if (strikes < 6) {
            if (strikes <= 2) {
                tone = "pyaar se lekin saaf";
            } else {
                tone = strikes <= 4 ? "sakht aur seedhi" : "bahut sakht, aur bolo ki ye aakhri chetavani hai, agli baar phone lock kar dungi";
            }
            function1.invoke("PHONE EVENT (automatic): STRANGER WARNING. Abhi jis ki awaaz suni wo " + n + " nahi hai. " + tone + " awaaz me sirf 1-2 chhote vakya bolo: 'Aap " + n + " nahi ho, main aapki baat nahi sunungi. " + n + " ko bulao.' Agar wo bole ki wahi " + n + " hai, ya " + n + " busy/bahar gaya hai, ya koi bhi bahana, to bilkul mat maano, bolo: 'Main " + n + " ki awaaz pehchanti hu, aapki nahi.' Koi kaam, sawal ka jawab ya baat-cheet mat karo. Warning ka number mat bolo.");
            return;
        }
        if (CandyLock.INSTANCE.hasPin(c)) {
            strikes = 0;
            if (now - lastLockAt < LOCK_COOLDOWN_MS || VoiceLock.INSTANCE.getLastOwnerAt() > seriesStartAt) {
                return;
            }
            lastLockAt = now;
            function1.invoke("PHONE EVENT (automatic): STRANGER FINAL. Bahut chetavani de di. Sakht awaaz me bolo: 'Maine kai baar chetavani di thi. Ab main phone lock kar rahi hu.' Aur kuch nahi.");
            new Thread(new Runnable() { // from class: com.candy.assistant.StrangerGuard$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    StrangerGuard.onStranger$lambda$3(now, c);
                }
            }).start();
            return;
        }
        strikes = 5;
        function1.invoke("PHONE EVENT (automatic): STRANGER THREAT. Bahut sakht, dhamki bhari awaaz me 1-2 chhote vakya bolo: 'Bas bahut hua! Agar abhi nahi ruke to main phone lock kar dungi aur " + n + " ko sab bata dungi.' Sirf dhamki, gaali ya gandi baat nahi. Koi kaam mat karo, koi tool call mat karo, aur kuch aur mat bolo.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onStranger$lambda$2(File f) {
        if (f != null) {
            incidentPhoto = f;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onStranger$lambda$3(long $decidedAt, Context $c) {
        try {
            Thread.sleep(AssistantStateMachine.STOP_TIMEOUT_MS);
        } catch (InterruptedException e) {
        }
        if (VoiceLock.INSTANCE.getLastOwnerAt() > $decidedAt || CandyLock.INSTANCE.isEngaged($c)) {
            lastLockAt = 0L;
        } else {
            CandyLock.INSTANCE.engage($c, "stranger");
        }
    }

    public final void onOwner(Context c) {
        final Function1<? super String, Unit> function1;
        Intrinsics.checkNotNullParameter(c, "c");
        strikes = 0;
        if (incidentAt == 0 || (function1 = sender) == null) {
            return;
        }
        final int count = incidentCount;
        final File photo = incidentPhoto;
        final String whenTxt = new SimpleDateFormat("hh:mm a", Locale.getDefault()).format(new Date(incidentAt));
        incidentAt = 0L;
        incidentCount = 0;
        incidentPhoto = null;
        final String n = ownerName(c);
        new Thread(new Runnable() { // from class: com.candy.assistant.StrangerGuard$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                StrangerGuard.onOwner$lambda$4(function1, n, whenTxt, count, photo);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onOwner$lambda$4(Function1 $send, String $n, String $whenTxt, int $count, File $photo) {
        try {
            Thread.sleep(ToolScheduler.DUPLICATE_WINDOW_MS);
        } catch (InterruptedException e) {
        }
        $send.invoke("PHONE EVENT (automatic): OWNER REPORT. " + $n + " ki awaaz wapas pehchani gayi. Pyaar se 1-2 chhote vakya me batao: '" + $n + ", jab tum nahi the tab " + $whenTxt + " ke aas-paas ek ajnabi ne mujhse " + $count + " baar baat ki, maine usse baat nahi ki. " + ($photo != null ? "Uski photo bhi le li hai, Settings me Ajnabi ki photos me dekh lo.'" : "Uski photo nahi le payi.'") + " Kuch aur mat jodo.");
    }
}

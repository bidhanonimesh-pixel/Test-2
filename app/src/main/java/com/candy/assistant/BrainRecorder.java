package com.candy.assistant;

import android.content.Context;
import android.content.Intent;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: BrainRecorder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\r\u001a\u00020\u000eJ\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0015J\u0018\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u001c\u001a\u00020\u0010H\u0002J\u001e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00180!H\u0002J\u0010\u0010\"\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\fH\u0002R#\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/candy/assistant/BrainRecorder;", "", "<init>", "()V", "CATEGORIES", "", "", "", "getCATEGORIES", "()Ljava/util/Map;", "PROMPT", "POPUP_WAIT_MS", "", "declarations", "Lorg/json/JSONArray;", "execute", "Lcom/candy/assistant/ActionResult;", "c", "Landroid/content/Context;", "name", "args", "Lorg/json/JSONObject;", "start", BrainRecordService.EXTRA_AUDIO, "", "pause", "resume", "stop", "status", "waitFor", "", "ms", "cond", "Lkotlin/Function0;", "secs", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class BrainRecorder {
    private static final long POPUP_WAIT_MS = 45000;
    public static final String PROMPT = "\n\nRECORDING: User screen ki video banane bole to screen_record_start(audio) call karo; popup par 'Start now' dabana padta hai. Pause/resume ke liye screen_record_pause / screen_record_resume, khatam karne ke liye screen_record_stop (file path aur length milega). Kitni der chali ya chal rahi hai, ye screen_record_status se batao. Recording ka result hi batao, andaza mat lagao.";
    public static final BrainRecorder INSTANCE = new BrainRecorder();
    private static final Map<String, Set<String>> CATEGORIES = MapsKt.mapOf(TuplesKt.to("recording", SetsKt.setOf((Object[]) new String[]{"screen_record_start", "screen_record_pause", "screen_record_resume", "screen_record_stop", "screen_record_status"})));

    private BrainRecorder() {
    }

    public final Map<String, Set<String>> getCATEGORIES() {
        return CATEGORIES;
    }

    public final JSONArray declarations() {
        return BrainCore.INSTANCE.declList(BrainCore.INSTANCE.decl("screen_record_start", "Starts screen recording to Movies/Candy. Needs the user to allow the popup.", new JSONObject().put(BrainRecordService.EXTRA_AUDIO, BrainCore.INSTANCE.bool("Also record microphone audio")), CollectionsKt.emptyList()), BrainCore.INSTANCE.decl("screen_record_pause", "Pauses the running screen recording.", null, CollectionsKt.emptyList()), BrainCore.INSTANCE.decl("screen_record_resume", "Resumes a paused screen recording.", null, CollectionsKt.emptyList()), BrainCore.INSTANCE.decl("screen_record_stop", "Stops the screen recording and saves the MP4.", null, CollectionsKt.emptyList()), BrainCore.INSTANCE.decl("screen_record_status", "Tells whether a recording runs, is paused, and its length.", null, CollectionsKt.emptyList()));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:5:0x0017  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ActionResult execute(Context c, String name, JSONObject args) {
        ActionResult actionResultStart;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            switch (name.hashCode()) {
                case -675975813:
                    actionResultStart = !name.equals("screen_record_pause") ? BrainCore.INSTANCE.fail("Ye recording tool pehchana nahi gaya: " + name) : pause(c);
                    break;
                case -672658457:
                    if (name.equals("screen_record_start")) {
                        actionResultStart = start(c, args.optBoolean(BrainRecordService.EXTRA_AUDIO, false));
                    }
                    break;
                case 580481352:
                    if (name.equals("screen_record_resume")) {
                        actionResultStart = resume(c);
                    }
                    break;
                case 622426381:
                    if (name.equals("screen_record_status")) {
                        actionResultStart = status();
                    }
                    break;
                case 671038429:
                    if (name.equals("screen_record_stop")) {
                        actionResultStart = stop(c);
                    }
                    break;
                default:
                    break;
            }
            return actionResultStart;
        } catch (Throwable e) {
            BrainCore brainCore = BrainCore.INSTANCE;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            return brainCore.fail("Recording me problem aayi: " + message);
        }
    }

    private final ActionResult start(Context c, boolean audio) {
        if (RecordState.INSTANCE.getActive()) {
            return BrainCore.INSTANCE.ok("Recording pehle se chal rahi hai (" + secs(RecordState.INSTANCE.elapsedMs()) + "). Ruk-ne ke liye 'recording band karo' bolo.");
        }
        if (audio && c.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            return BrainCore.INSTANCE.fail("Mic audio ke liye RECORD_AUDIO permission chahiye. Settings me Candy ko mic allow karo, ya audio ke bina bolo.");
        }
        RecordState.INSTANCE.setAudio(audio);
        RecordState.INSTANCE.setFailure(null);
        Context app = c.getApplicationContext();
        app.startActivity(new Intent(app, (Class<?>) BrainRecordActivity.class).addFlags(268435456));
        long end = System.currentTimeMillis() + 45000;
        while (System.currentTimeMillis() < end) {
            if (RecordState.INSTANCE.getActive()) {
                return BrainCore.INSTANCE.ok("Screen recording shuru ho gayi" + (audio ? " (mic ke saath)" : "") + ". Band karne ke liye 'recording band karo' bolo.");
            }
            String it = RecordState.INSTANCE.getFailure();
            if (it != null) {
                return BrainCore.INSTANCE.fail(it + " Dobara bolo to popup phir aayega.");
            }
            try {
                Thread.sleep(250L);
            } catch (InterruptedException e) {
            }
        }
        return BrainCore.INSTANCE.fail("Screen recording ka popup time par allow nahi hua. User se kaho popup par 'Start now' dabaye aur dobara bole.");
    }

    private final ActionResult pause(Context c) {
        if (!RecordState.INSTANCE.getActive()) {
            return BrainCore.INSTANCE.fail("Abhi koi recording nahi chal rahi.");
        }
        if (RecordState.INSTANCE.getPaused()) {
            return BrainCore.INSTANCE.ok("Recording pehle se paused hai.");
        }
        BrainRecordService.INSTANCE.send(c, BrainRecordService.ACTION_PAUSE);
        waitFor(AssistantStateMachine.QUIET_MS, new Function0() { // from class: com.candy.assistant.BrainRecorder$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(BrainRecorder.pause$lambda$1());
            }
        });
        if (RecordState.INSTANCE.getPaused()) {
            return BrainCore.INSTANCE.ok("Recording pause ho gayi (" + secs(RecordState.INSTANCE.elapsedMs()) + " tak chali).");
        }
        BrainCore brainCore = BrainCore.INSTANCE;
        String failure = RecordState.INSTANCE.getFailure();
        if (failure == null) {
            failure = "Pause nahi ho paya.";
        }
        return brainCore.fail(failure);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pause$lambda$1() {
        return RecordState.INSTANCE.getPaused();
    }

    private final ActionResult resume(Context c) {
        if (!RecordState.INSTANCE.getActive()) {
            return BrainCore.INSTANCE.fail("Abhi koi recording nahi chal rahi.");
        }
        if (!RecordState.INSTANCE.getPaused()) {
            return BrainCore.INSTANCE.ok("Recording pehle se chal rahi hai.");
        }
        BrainRecordService.INSTANCE.send(c, BrainRecordService.ACTION_RESUME);
        waitFor(AssistantStateMachine.QUIET_MS, new Function0() { // from class: com.candy.assistant.BrainRecorder$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(BrainRecorder.resume$lambda$2());
            }
        });
        if (!RecordState.INSTANCE.getPaused()) {
            return BrainCore.INSTANCE.ok("Recording dobara chal gayi.");
        }
        BrainCore brainCore = BrainCore.INSTANCE;
        String failure = RecordState.INSTANCE.getFailure();
        if (failure == null) {
            failure = "Resume nahi ho paya.";
        }
        return brainCore.fail(failure);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean resume$lambda$2() {
        return !RecordState.INSTANCE.getPaused();
    }

    private final ActionResult stop(Context c) {
        if (!RecordState.INSTANCE.getActive()) {
            String last = RecordState.INSTANCE.getLastPath();
            if (last != null) {
                return BrainCore.INSTANCE.ok("Recording pehle hi band ho chuki hai. File: " + last + ", length " + secs(RecordState.INSTANCE.getLastDurationMs()) + ".");
            }
            return BrainCore.INSTANCE.fail("Abhi koi recording nahi chal rahi.");
        }
        final long before = RecordState.INSTANCE.getFinishSeq();
        BrainRecordService.INSTANCE.send(c, BrainRecordService.ACTION_STOP);
        waitFor(10000L, new Function0() { // from class: com.candy.assistant.BrainRecorder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(BrainRecorder.stop$lambda$3(before));
            }
        });
        if (RecordState.INSTANCE.getFinishSeq() == before) {
            return BrainCore.INSTANCE.fail("Recording band karne me time lag gaya; thodi der baad 'recording status' bolo.");
        }
        String path = RecordState.INSTANCE.getLastPath();
        String failure = RecordState.INSTANCE.getFailure();
        if (path == null) {
            return BrainCore.INSTANCE.fail(failure == null ? "Recording save nahi ho paayi." : failure);
        }
        RecordState.INSTANCE.setFailure(null);
        return BrainCore.INSTANCE.ok("Recording save ho gayi: " + path + ". Length " + secs(RecordState.INSTANCE.getLastDurationMs()) + ". User ko ye batao.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean stop$lambda$3(long $before) {
        return RecordState.INSTANCE.getFinishSeq() != $before;
    }

    private final ActionResult status() {
        String str;
        if (!RecordState.INSTANCE.getActive()) {
            String last = RecordState.INSTANCE.getLastPath();
            BrainCore brainCore = BrainCore.INSTANCE;
            if (last != null) {
                str = "Abhi recording nahi chal rahi. Pichhli file: " + last + " (" + secs(RecordState.INSTANCE.getLastDurationMs()) + ").";
            } else {
                str = "Abhi recording nahi chal rahi.";
            }
            return brainCore.ok(str);
        }
        String state = RecordState.INSTANCE.getPaused() ? "paused" : "chal rahi hai";
        return BrainCore.INSTANCE.ok("Recording " + state + ", ab tak " + secs(RecordState.INSTANCE.elapsedMs()) + ", mic audio " + (RecordState.INSTANCE.getAudio() ? "on" : "off") + ".");
    }

    private final void waitFor(long ms, Function0<Boolean> cond) {
        long end = System.currentTimeMillis() + ms;
        while (System.currentTimeMillis() < end && !cond.invoke().booleanValue()) {
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    private final String secs(long ms) {
        StringBuilder sbAppend;
        long s = ms / ((long) 1000);
        if (s >= 60) {
            long j = 60;
            sbAppend = new StringBuilder().append(s / j).append(" min ").append(s % j);
        } else {
            sbAppend = new StringBuilder().append(s);
        }
        return sbAppend.append(" sec").toString();
    }
}

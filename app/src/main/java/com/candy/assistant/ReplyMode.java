package com.candy.assistant;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AssistTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fJ\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/candy/assistant/ReplyMode;", "", "<init>", "()V", "PREFS", "", "ALL", "", "Lcom/candy/assistant/ReplyMode$Mode;", "getALL", "()Ljava/util/List;", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "c", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "find", "key", "current", "set", "", "mode", "minutes", "", "promptHint", "Mode", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class ReplyMode {
    private static final String PREFS = "mira_reply_mode";
    public static final ReplyMode INSTANCE = new ReplyMode();
    private static final List<Mode> ALL = CollectionsKt.listOf((Object[]) new Mode[]{new Mode("normal", "Normal", ""), new Mode("busy", "Busy", "The owner is busy right now and cannot chat. Say that politely and that they will reply personally when free."), new Mode("meeting", "Meeting", "The owner is in a meeting and cannot talk or call. Say they will reply after the meeting. Do not promise a time."), new Mode("study", "Padhai", "The owner is studying (padhai) and does not want to be disturbed. Say they will reply after studying. Do not promise a time."), new Mode("driving", "Driving", "The owner is driving and cannot read or call now. Say they will reply when they reach / stop. Do not promise a time."), new Mode("sleep", "Sleep", "The owner is sleeping / resting. Say they will reply when they wake up (do not promise a time).")});

    private ReplyMode() {
    }

    /* JADX INFO: compiled from: AssistTools.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/candy/assistant/ReplyMode$Mode;", "", "key", "", "label", "hint", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getLabel", "getHint", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Mode {
        private final String hint;
        private final String key;
        private final String label;

        public Mode(String key, String label, String hint) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(hint, "hint");
            this.key = key;
            this.label = label;
            this.hint = hint;
        }

        public final String getHint() {
            return this.hint;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getLabel() {
            return this.label;
        }
    }

    public final List<Mode> getALL() {
        return ALL;
    }

    private final SharedPreferences prefs(Context c) {
        return c.getApplicationContext().getSharedPreferences(PREFS, 0);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0055  */
    public final Mode find(String key) {
        Object element$iv;
        boolean z;
        Intrinsics.checkNotNullParameter(key, "key");
        String k = StringsKt.trim((CharSequence) key).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(k, "toLowerCase(...)");
        Iterable $this$firstOrNull$iv = ALL;
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
            Mode it2 = (Mode) element$iv;
            if (Intrinsics.areEqual(it2.getKey(), k)) {
                z = true;
            } else {
                String lowerCase = it2.getLabel().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, k)) {
                    z = true;
                } else {
                    z = false;
                }
            }
        } while (!z);
        Mode mode = (Mode) element$iv;
        if (mode != null) {
            return mode;
        }
        if (SetsKt.setOf((Object[]) new String[]{"padhai", "studying", "study mode", "exam"}).contains(k)) {
            Iterable $this$first$iv = ALL;
            for (Object element$iv2 : $this$first$iv) {
                Mode it3 = (Mode) element$iv2;
                if (Intrinsics.areEqual(it3.getKey(), "study")) {
                    return (Mode) element$iv2;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        if (SetsKt.setOf((Object[]) new String[]{"drive", "driving mode", "gaadi"}).contains(k)) {
            Iterable $this$first$iv2 = ALL;
            for (Object element$iv3 : $this$first$iv2) {
                Mode it4 = (Mode) element$iv3;
                if (Intrinsics.areEqual(it4.getKey(), "driving")) {
                    return (Mode) element$iv3;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        if (SetsKt.setOf((Object[]) new String[]{"sleeping", "so raha", "neend", "sleep mode"}).contains(k)) {
            Iterable $this$first$iv3 = ALL;
            for (Object element$iv4 : $this$first$iv3) {
                Mode it5 = (Mode) element$iv4;
                if (Intrinsics.areEqual(it5.getKey(), "sleep")) {
                    return (Mode) element$iv4;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        if (!SetsKt.setOf((Object[]) new String[]{"off", "none", "normal mode", "band"}).contains(k)) {
            return null;
        }
        Iterable $this$first$iv4 = ALL;
        for (Object element$iv5 : $this$first$iv4) {
            Mode it6 = (Mode) element$iv5;
            if (Intrinsics.areEqual(it6.getKey(), "normal")) {
                return (Mode) element$iv5;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final Mode current(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        SharedPreferences p = prefs(c);
        long until = p.getLong("until", 0L);
        if (until > 0 && System.currentTimeMillis() > until) {
            p.edit().putString("key", "normal").putLong("until", 0L).apply();
        }
        String string = p.getString("key", "normal");
        if (string == null) {
            string = "";
        }
        Mode modeFind = find(string);
        return modeFind == null ? ALL.get(0) : modeFind;
    }

    public final void set(Context c, Mode mode, int minutes) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(mode, "mode");
        prefs(c).edit().putString("key", mode.getKey()).putLong("until", (Intrinsics.areEqual(mode.getKey(), "normal") || minutes <= 0) ? 0L : System.currentTimeMillis() + (((long) minutes) * AssistantStateMachine.EVENT_AFTER_USER_OFF_MS)).apply();
    }

    public final String promptHint(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        Mode m = current(c);
        if (StringsKt.isBlank(m.getHint())) {
            return "";
        }
        return "OWNER STATUS (" + m.getLabel() + " mode): " + m.getHint() + " Keep the reply short and natural.\n";
    }
}

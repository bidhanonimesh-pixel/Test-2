package com.candy.assistant;

import android.util.Log;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VoiceDiag.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\bJ\u0010\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/candy/assistant/VoiceDiag;", "", "<init>", "()V", "MAX", "", "events", "Ljava/util/ArrayDeque;", "", "fmt", "Ljava/text/SimpleDateFormat;", "counts", "", "getCounts", "()[I", "log", "", "e", "Lcom/candy/assistant/VoiceDiag$Ev;", "note", "report", "last", "Ev", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class VoiceDiag {
    private static final int MAX = 40;
    public static final VoiceDiag INSTANCE = new VoiceDiag();
    private static final ArrayDeque<String> events = new ArrayDeque<>();
    private static final SimpleDateFormat fmt = new SimpleDateFormat("HH:mm:ss", Locale.US);
    private static final int[] counts = new int[8];

    private VoiceDiag() {
    }

    public final int[] getCounts() {
        return counts;
    }

    /* JADX INFO: compiled from: VoiceDiag.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/candy/assistant/VoiceDiag$Ev;", "", "<init>", "(Ljava/lang/String;I)V", "WAKE_OK", "WAKE_REJECTED", "OWNER_OK", "UNKNOWN", "UNCERTAIN", "NOISE", "SESSION", "SERVICE", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public enum Ev {
        WAKE_OK,
        WAKE_REJECTED,
        OWNER_OK,
        UNKNOWN,
        UNCERTAIN,
        NOISE,
        SESSION,
        SERVICE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Ev> getEntries() {
            return $ENTRIES;
        }
    }

    public static /* synthetic */ void log$default(VoiceDiag voiceDiag, Ev ev, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        voiceDiag.log(ev, str);
    }

    public final synchronized void log(Ev e, String note) {
        String str;
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(note, "note");
        int[] iArr = counts;
        int iOrdinal = e.ordinal();
        iArr[iOrdinal] = iArr[iOrdinal] + 1;
        String str2 = fmt.format(new Date());
        String strName = e.name();
        if (StringsKt.isBlank(note)) {
            str = "";
        } else {
            str = " " + StringsKt.take(note, 80);
        }
        String line = str2 + " " + strName + str;
        events.addLast(line);
        while (events.size() > 40) {
            events.removeFirst();
        }
        try {
            Log.d("VoiceDiag", line);
        } catch (Throwable th) {
        }
    }

    public static /* synthetic */ String report$default(VoiceDiag voiceDiag, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 8;
        }
        return voiceDiag.report(i);
    }

    public final synchronized String report(int last) {
        String string;
        StringBuilder sb = new StringBuilder();
        sb.append("Voice pipeline: wake ok=").append(counts[Ev.WAKE_OK.ordinal()]).append(" rejected=").append(counts[Ev.WAKE_REJECTED.ordinal()]).append("; owner=").append(counts[Ev.OWNER_OK.ordinal()]).append(" unknown=").append(counts[Ev.UNKNOWN.ordinal()]).append(" uncertain=").append(counts[Ev.UNCERTAIN.ordinal()]).append(" noise=").append(counts[Ev.NOISE.ordinal()]).append('\n');
        Iterable $this$forEach$iv = CollectionsKt.takeLast(CollectionsKt.toList(events), last);
        for (Object element$iv : $this$forEach$iv) {
            String it = (String) element$iv;
            sb.append("- ").append(it).append('\n');
        }
        string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}

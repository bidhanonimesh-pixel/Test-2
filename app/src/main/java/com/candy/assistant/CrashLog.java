package com.candy.assistant;

import android.content.Context;
import java.io.File;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CandyApp.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/candy/assistant/CrashLog;", "", "<init>", "()V", "HISTORY_FILE", "", "file", "Ljava/io/File;", "c", "Landroid/content/Context;", "historyFile", "pending", "history", "", "limit", "", "record", "", "stack", "clear", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CrashLog {
    private static final String HISTORY_FILE = "crash_history.log";
    public static final CrashLog INSTANCE = new CrashLog();

    private CrashLog() {
    }

    public final File file(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return new File(c.getApplicationContext().getFilesDir(), "last_crash.txt");
    }

    private final File historyFile(Context c) {
        return new File(c.getApplicationContext().getFilesDir(), HISTORY_FILE);
    }

    public final String pending(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        try {
            File it = file(c);
            if (!it.exists()) {
                it = null;
            }
            if (it != null) {
                return KtCompat.readText$default(it, null, 1, null);
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    public static /* synthetic */ List history$default(CrashLog crashLog, Context context, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 5;
        }
        return crashLog.history(context, i);
    }

    public final List<String> history(Context c, int limit) {
        List lines$default;
        List<String> listTakeLast;
        Intrinsics.checkNotNullParameter(c, "c");
        try {
            File it = historyFile(c);
            if (!it.exists()) {
                it = null;
            }
            return (it == null || (lines$default = KtCompat.readLines$default(it, null, 1, null)) == null || (listTakeLast = CollectionsKt.takeLast(lines$default, RangesKt.coerceIn(limit, 1, 10))) == null) ? CollectionsKt.emptyList() : listTakeLast;
        } catch (Throwable th) {
            return CollectionsKt.emptyList();
        }
    }

    public final void record(Context c, String stack) {
        String strTake;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(stack, "stack");
        try {
            KtCompat.writeText$default(file(c), StringsKt.take(stack, 12000), null, 2, null);
            File h = historyFile(c);
            List old = h.exists() ? CollectionsKt.takeLast(KtCompat.readLines$default(h, null, 1, null), 4) : CollectionsKt.emptyList();
            Object last$iv = null;
            for (Object element$iv : kotlin.sequences.SequencesKt.asIterable(StringsKt.lineSequence(stack))) {
                String it = (String) element$iv;
                if (!StringsKt.isBlank(it)) {
                    last$iv = element$iv;
                }
            }
            String str = (String) last$iv;
            if (str == null || (strTake = StringsKt.take(str, 240)) == null) {
                strTake = "Unknown crash";
            }
            String summary = strTake;
            String line = System.currentTimeMillis() + " | " + KtCompat.replace$default(summary, '\n', ' ', false, 4, (Object) null);
            KtCompat.writeText$default(h, KtCompat.joinToString$default(CollectionsKt.plus((Collection<? extends String>) old, line), "\n", null, null, 0, null, null, 62, null) + "\n", null, 2, null);
        } catch (Throwable th) {
        }
    }

    public final void clear(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        try {
            file(c).delete();
        } catch (Throwable th) {
        }
    }
}

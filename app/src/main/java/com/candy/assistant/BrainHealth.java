package com.candy.assistant;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.audiofx.AcousticEchoCanceler;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import android.os.SystemClock;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: BrainHealth.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000b\u001a\u00020\fJ\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u001a\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R#\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/candy/assistant/BrainHealth;", "", "<init>", "()V", "CATEGORIES", "", "", "", "getCATEGORIES", "()Ljava/util/Map;", "PROMPT", "declarations", "Lorg/json/JSONArray;", "execute", "Lcom/candy/assistant/ActionResult;", "c", "Landroid/content/Context;", "name", "args", "Lorg/json/JSONObject;", "reliability", "safeRecover", "gb", "b", "", "mb", "health", "sizeOf", "f", "Ljava/io/File;", "depth", "", "storage", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class BrainHealth {
    public static final String PROMPT = "\n\nPHONE HEALTH: 'phone slow kyun hai', 'phone ki health', 'battery/RAM/storage kaisa hai' -> system_health. 'Storage me kya jagah le raha hai' -> storage_report. CANDY crash/voice/phone-control issue -> candy_reliability_report. User explicitly says recover/reconnect Candy voice -> candy_safe_recover. Result ka verdict 2-3 chhote vakyon me batao.";
    public static final BrainHealth INSTANCE = new BrainHealth();
    private static final Map<String, Set<String>> CATEGORIES = MapsKt.mapOf(TuplesKt.to("health", SetsKt.setOf((Object[]) new String[]{"system_health", "storage_report"})), TuplesKt.to("reliability", SetsKt.setOf((Object[]) new String[]{"candy_reliability_report", "candy_safe_recover"})));

    private BrainHealth() {
    }

    public final Map<String, Set<String>> getCATEGORIES() {
        return CATEGORIES;
    }

    public final JSONArray declarations() {
        return BrainCore.INSTANCE.declList(BrainCore.decl$default(BrainCore.INSTANCE, "system_health", "Phone health readout: battery, heat, RAM, storage, network, uptime and one verdict.", null, null, 8, null), BrainCore.decl$default(BrainCore.INSTANCE, "storage_report", "Free space and the biggest folders / app cache using storage.", null, null, 8, null), BrainCore.decl$default(BrainCore.INSTANCE, "candy_reliability_report", "CANDY reliability diagnostics: last crash, voice session, accessibility connection, and recovery guidance.", null, null, 8, null), BrainCore.decl$default(BrainCore.INSTANCE, "candy_safe_recover", "Safely restart a stuck CANDY voice session only when it is running but not ready. Does not patch files, clear user data, or restart the phone.", null, null, 8, null));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ActionResult execute(Context c, String name, JSONObject args) {
        ActionResult actionResultReliability;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            switch (name.hashCode()) {
                case -892444808:
                    actionResultReliability = !name.equals("storage_report") ? BrainCore.INSTANCE.fail("Unknown health action: " + name) : storage(c);
                    break;
                case 950915827:
                    if (name.equals("candy_reliability_report")) {
                        actionResultReliability = reliability(c);
                    }
                    break;
                case 1617744972:
                    if (name.equals("candy_safe_recover")) {
                        actionResultReliability = safeRecover(c);
                    }
                    break;
                case 1851492972:
                    if (name.equals("system_health")) {
                        actionResultReliability = health(c);
                    }
                    break;
                default:
                    break;
            }
            return actionResultReliability;
        } catch (Throwable e) {
            return BrainCore.INSTANCE.fail("Health check fail hua (" + e.getClass().getSimpleName() + "). User ko batao.");
        }
    }

    private final ActionResult reliability(Context c) {
        String str;
        Context app = c.getApplicationContext();
        CandyLiveClient live = CandyLiveClient.INSTANCE.getShared();
        CrashLog crashLog = CrashLog.INSTANCE;
        Intrinsics.checkNotNull(app);
        String crash = crashLog.pending(app);
        String a11y = CandyAccessibilityService.INSTANCE.status(app) + " (" + AccessibilityHealth.INSTANCE.getState().name() + ")";
        List crashHistory = CrashLog.history$default(CrashLog.INSTANCE, app, 0, 2, null);
        StringBuilder sb = new StringBuilder("CANDY RELIABILITY REPORT\n");
        StringBuilder sbAppend = sb.append("Voice session: ");
        if (live == null) {
            str = "not initialized";
        } else if (live.isReady()) {
            str = "ready";
        } else {
            str = live.getUserWantsRunning() ? "running / connecting / reconnecting" : "stopped";
        }
        sbAppend.append(str).append('\n');
        sb.append("Echo protection: Android AEC available=").append(AcousticEchoCanceler.isAvailable()).append("; mic/output level gate configured\n");
        if (live != null) {
            StringBuilder sbAppend2 = sb.append("Mic level: ");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(live.micLevel())}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            StringBuilder sbAppend3 = sbAppend2.append(str2).append("; speaker level: ");
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str3 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(live.speechLevel())}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            sbAppend3.append(str3).append("; upload queue: ").append(live.sendQueueBytes()).append(" bytes; dropped video frames: ").append(live.getVideoDropped()).append('\n');
        }
        sb.append("Phone Control: ").append(a11y).append('\n');
        try {
            sb.append("Audio profile: ").append(AudioCaps.INSTANCE.profile(app).summary()).append("; voice lock active=").append(VoiceLock.INSTANCE.active(app)).append("; speaker model ready=").append(VoskShared.INSTANCE.speakerReady(app)).append('\n');
            sb.append(VoiceDiag.INSTANCE.report(12));
        } catch (Throwable th) {
        }
        sb.append("Recent crash records: ").append(crashHistory.size()).append('\n');
        Iterable $this$forEach$iv = CollectionsKt.takeLast(crashHistory, 3);
        for (Object element$iv : $this$forEach$iv) {
            String it = (String) element$iv;
            sb.append("- ").append(it).append('\n');
        }
        String str4 = crash;
        sb.append("Last crash log: ").append(str4 == null || StringsKt.isBlank(str4) ? "none pending" : "available (" + crash.length() + " chars)").append('\n');
        String str5 = crash;
        if (!(str5 == null || StringsKt.isBlank(str5))) {
            String tail = StringsKt.take(CollectionsKt.joinToString$default(CollectionsKt.takeLast(SequencesKt.toList(SequencesKt.filter(StringsKt.lineSequence(crash), new Function1() { // from class: com.candy.assistant.BrainHealth$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(BrainHealth.reliability$lambda$1((String) obj));
                }
            })), 8), " | ", null, null, 0, null, null, 62, null), 900);
            sb.append("Crash tail (diagnostic data): ").append(tail).append('\n');
        }
        sb.append("Safe policy: no automatic source-code edits, no deletion of user data, no forced phone reboot.\n");
        sb.append("Next step: if voice is stuck, run candy_safe_recover; if Phone Control says enabled_not_connected, toggle Candy Phone Control OFF/ON in Android Accessibility settings.");
        BrainCore brainCore = BrainCore.INSTANCE;
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return brainCore.ok(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean reliability$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !StringsKt.isBlank(it);
    }

    private final ActionResult safeRecover(Context c) {
        CandyLiveClient live = CandyLiveClient.INSTANCE.getShared();
        if (live == null) {
            return BrainCore.INSTANCE.fail("Voice client abhi initialize nahi hai. Candy ko ek baar open karke voice session start karo.");
        }
        if (!live.getUserWantsRunning()) {
            return BrainCore.INSTANCE.fail("Voice session already stopped hai. Home screen se Candy voice manually start karo; main bina request ke mic start nahi karunga.");
        }
        if (live.isReady()) {
            return BrainCore.INSTANCE.ok("Voice pipeline already ready hai. Koi reset nahi kiya.");
        }
        try {
            live.stop();
            live.connectAndStart();
            return BrainCore.INSTANCE.ok("Stuck voice session ko safely restart request bhej di. Network/model connect hone me thoda time lag sakta hai. candy_reliability_report se verify karo.");
        } catch (Throwable t) {
            BrainCore brainCore = BrainCore.INSTANCE;
            String message = t.getMessage();
            if (message == null) {
                message = t.getClass().getSimpleName();
            }
            return brainCore.fail("Safe voice recovery fail hui: " + message + ". App ko manually reopen karke try karo.");
        }
    }

    private final String gb(long b) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%.1f GB", Arrays.copyOf(new Object[]{Double.valueOf(b / 1.073741824E9d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final String mb(long b) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%.0f MB", Arrays.copyOf(new Object[]{Double.valueOf(b / 1048576.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x030c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0339  */
    /* JADX WARN: Code duplicated, block: B:124:0x034f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0365  */
    /* JADX WARN: Code duplicated, block: B:130:0x038d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0392  */
    /* JADX WARN: Code duplicated, block: B:133:0x03a0  */
    private final ActionResult health(Context c) {
        int i;
        long days;
        String str;
        String str2;
        NetworkCapabilities caps;
        String str3;
        Context app = c.getApplicationContext();
        ArrayList issues = new ArrayList();
        StringBuilder sb = new StringBuilder();
        Intent bi = app.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int level = bi != null ? bi.getIntExtra("level", -1) : -1;
        int scale = bi != null ? bi.getIntExtra("scale", 100) : 100;
        int pct = (level < 0 || scale <= 0) ? -1 : (level * 100) / scale;
        int status = bi != null ? bi.getIntExtra("status", -1) : -1;
        boolean charging = status == 2 || status == 5;
        double tempC = ((double) (bi != null ? bi.getIntExtra("temperature", -1) : -1)) / 10.0d;
        String str4 = "pata nahi";
        sb.append("Battery: ").append(pct >= 0 ? pct + "%" : "pata nahi").append(charging ? " (charge ho rahi)" : " (charge nahi ho rahi)");
        if (tempC > 0.0d) {
            StringBuilder sbAppend = sb.append(", temperature ");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str5 = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(tempC)}, 1));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            sbAppend.append(str5).append("°C");
        }
        sb.append('\n');
        if ((pct >= 0 && pct < 16) && !charging) {
            issues.add("battery bahut kam hai, charger lagao");
        }
        if (tempC >= 42.0d) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str6 = String.format(Locale.US, "%.0f", Arrays.copyOf(new Object[]{Double.valueOf(tempC)}, 1));
            Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
            issues.add("phone garam hai (" + str6 + "°C), thoda aaram do");
        }
        Object systemService = app.getSystemService("power");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        PowerManager pm = (PowerManager) systemService;
        if (Build.VERSION.SDK_INT >= 29) {
            int t = pm.getCurrentThermalStatus();
            switch (t) {
                case 0:
                    str4 = "normal, throttling nahi";
                    break;
                case 1:
                    str4 = "halka garam";
                    break;
                case 2:
                    str4 = "throttling ho sakti hai";
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                    str4 = "bahut garam, throttling chal rahi hai";
                    break;
            }
            String txt = str4;
            sb.append("Heat/throttling: ").append(txt).append('\n');
            if (t >= 2) {
                issues.add("phone throttle ho raha hai (garam), heavy apps band karo");
            }
        } else {
            sb.append("Heat/throttling: pata nahi (Android 10 se neeche)\n");
        }
        sb.append("Power saver: ").append(pm.isPowerSaveMode() ? "ON (phone dheema chal sakta hai)" : "OFF").append('\n');
        if (pm.isPowerSaveMode()) {
            issues.add("power saver ON hai, isse phone slow lag sakta hai");
        }
        Object systemService2 = app.getSystemService("activity");
        Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager am = (ActivityManager) systemService2;
        ActivityManager.MemoryInfo mi = new ActivityManager.MemoryInfo();
        am.getMemoryInfo(mi);
        if (mi.totalMem > 0) {
            long j = 100;
            i = (int) (j - ((mi.availMem * j) / mi.totalMem));
        } else {
            i = 0;
        }
        int usedPct = i;
        sb.append("RAM: ").append(gb(mi.availMem)).append(" free / ").append(gb(mi.totalMem)).append(" (").append(usedPct).append("% use)");
        if (mi.lowMemory) {
            sb.append(", LOW MEMORY");
        }
        sb.append('\n');
        if (mi.lowMemory || usedPct >= 90) {
            issues.add("RAM lagbhag bhar gayi hai, recent apps band karo");
        }
        StatFs st = new StatFs(Environment.getDataDirectory().getPath());
        long total = st.getTotalBytes();
        long free = st.getAvailableBytes();
        int freePct = total > 0 ? (int) ((((long) 100) * free) / total) : 0;
        sb.append("Storage: ").append(gb(free)).append(" free / ").append(gb(total)).append(" (").append(freePct).append("% khaali)\n");
        if (freePct < 10) {
            issues.add("storage sirf " + freePct + "% khaali hai, purani files/cache hatao");
        }
        Object systemService3 = app.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService3, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager cmgr = (ConnectivityManager) systemService3;
        String net = "internet nahi";
        try {
            Network n = cmgr.getActiveNetwork();
            if (n == null) {
                caps = null;
            } else {
                try {
                    caps = cmgr.getNetworkCapabilities(n);
                } catch (Throwable th) {
                    net = "pata nahi (permission)";
                    sb.append("Network: ").append(net).append('\n');
                    if (StringsKt.startsWith$default(net, "internet nahi", false, 2, (Object) null)) {
                        issues.add("internet nahi hai");
                    }
                    long up = SystemClock.elapsedRealtime() / ((long) 1000);
                    long j2 = 86400;
                    days = up / j2;
                    long hrs = (up % j2) / ((long) 3600);
                    StringBuilder sbAppend2 = sb.append("Uptime (bina restart): ");
                    if (days > 0) {
                        str = days + " din ";
                    } else {
                        str = "";
                    }
                    sbAppend2.append(str).append(hrs).append(" ghante\n");
                    if (days >= 7) {
                        issues.add("phone " + days + " din se restart nahi hua, ek baar restart karo");
                    }
                    StringBuilder sbAppend3 = sb.append("VERDICT: ");
                    if (issues.isEmpty()) {
                        str2 = "sab theek hai.";
                    } else {
                        str2 = "dhyan do. Sabse pehle: " + issues.get(0) + (issues.size() > 1 ? " (aur " + (issues.size() - 1) + " chhoti baatein)" : "") + ".";
                    }
                    sbAppend3.append(str2);
                    sb.append("\nCPU ka live load Android apps ko dikhta nahi, isliye wo nahi bataya. 2-3 chhote vakyon me plain bhasha me batao.");
                    BrainCore brainCore = BrainCore.INSTANCE;
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return brainCore.ok(string);
                }
            }
            if (caps != null) {
                try {
                    if (caps.hasTransport(1)) {
                        str3 = "Wi-Fi";
                    } else if (caps.hasTransport(0)) {
                        str3 = "mobile data";
                    } else {
                        str3 = caps.hasTransport(3) ? "ethernet" : "connected";
                    }
                    net = str3;
                    if (!caps.hasCapability(16)) {
                        net = net + " (par internet verify nahi hua)";
                    }
                } catch (Throwable th2) {
                    net = "pata nahi (permission)";
                }
            }
        } catch (Throwable th3) {
        }
        sb.append("Network: ").append(net).append('\n');
        if (StringsKt.startsWith$default(net, "internet nahi", false, 2, (Object) null)) {
            issues.add("internet nahi hai");
        }
        long up2 = SystemClock.elapsedRealtime() / ((long) 1000);
        long j3 = 86400;
        days = up2 / j3;
        long hrs2 = (up2 % j3) / ((long) 3600);
        StringBuilder sbAppend4 = sb.append("Uptime (bina restart): ");
        if (days > 0) {
            str = days + " din ";
        } else {
            str = "";
        }
        sbAppend4.append(str).append(hrs2).append(" ghante\n");
        if (days >= 7) {
            issues.add("phone " + days + " din se restart nahi hua, ek baar restart karo");
        }
        StringBuilder sbAppend5 = sb.append("VERDICT: ");
        if (issues.isEmpty()) {
            str2 = "sab theek hai.";
        } else {
            str2 = "dhyan do. Sabse pehle: " + issues.get(0) + (issues.size() > 1 ? " (aur " + (issues.size() - 1) + " chhoti baatein)" : "") + ".";
        }
        sbAppend5.append(str2);
        sb.append("\nCPU ka live load Android apps ko dikhta nahi, isliye wo nahi bataya. 2-3 chhote vakyon me plain bhasha me batao.");
        BrainCore brainCore2 = BrainCore.INSTANCE;
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return brainCore2.ok(string2);
    }

    static /* synthetic */ long sizeOf$default(BrainHealth brainHealth, File file, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return brainHealth.sizeOf(file, i);
    }

    private final long sizeOf(File f, int depth) {
        if (depth > 8) {
            return 0L;
        }
        try {
            if (f.isFile()) {
                return f.length();
            }
            File[] kids = f.listFiles();
            if (kids == null) {
                return 0L;
            }
            long s = 0;
            for (File k : kids) {
                Intrinsics.checkNotNull(k);
                s += sizeOf(k, depth + 1);
            }
            return s;
        } catch (Throwable th) {
            return 0L;
        }
    }

    private final ActionResult storage(Context c) {
        long jSizeOf$default;
        long ext;
        File[] kids;
        Context app = c.getApplicationContext();
        StatFs st = new StatFs(Environment.getDataDirectory().getPath());
        StringBuilder sb = new StringBuilder("Free: ").append(gb(st.getAvailableBytes())).append(" / ").append(gb(st.getTotalBytes())).append('\n');
        File cacheDir = app.getCacheDir();
        Intrinsics.checkNotNullExpressionValue(cacheDir, "getCacheDir(...)");
        long jSizeOf$default2 = sizeOf$default(this, cacheDir, 0, 2, null);
        try {
            File it = app.getExternalCacheDir();
            jSizeOf$default = it != null ? sizeOf$default(INSTANCE, it, 0, 2, null) : 0L;
        } catch (Throwable th) {
            jSizeOf$default = 0;
        }
        long cache = jSizeOf$default2 + jSizeOf$default;
        File filesDir = app.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        long own = sizeOf$default(this, filesDir, 0, 2, null);
        try {
            File it2 = app.getExternalFilesDir(null);
            ext = it2 != null ? sizeOf$default(INSTANCE, it2, 0, 2, null) : 0L;
        } catch (Throwable th2) {
            ext = 0;
        }
        sb.append("Candy ka apna data: files ").append(mb(own)).append(", external files ").append(mb(ext)).append(", cache ").append(mb(cache)).append('\n');
        boolean allFiles = false;
        try {
            allFiles = (Build.VERSION.SDK_INT >= 30 && Environment.isExternalStorageManager()) || Build.VERSION.SDK_INT < 30;
        } catch (Throwable th3) {
        }
        if (allFiles) {
            File root = Environment.getExternalStorageDirectory();
            ArrayList list = new ArrayList();
            try {
                kids = root.listFiles();
            } catch (Throwable th4) {
                kids = null;
            }
            if (kids != null) {
                Iterator it3 = ArrayIteratorKt.iterator(kids);
                while (it3.hasNext()) {
                    File k = (File) it3.next();
                    if (Intrinsics.areEqual(k.getName(), "Android")) {
                        st = st;
                        root = root;
                        app = app;
                    } else if (k.isDirectory()) {
                        String name = k.getName();
                        Intrinsics.checkNotNull(k);
                        list.add(new Pair(name, Long.valueOf(sizeOf$default(this, k, 0, 2, null))));
                        st = st;
                        root = root;
                        app = app;
                    }
                }
            }
            ArrayList $this$sortedByDescending$iv = list;
            List<Pair> top = CollectionsKt.take(CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.candy.assistant.BrainHealth$storage$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    Pair it4 = (Pair) t2;
                    Long l = (Long) it4.getSecond();
                    Pair it5 = (Pair) t;
                    return ComparisonsKt.compareValues(l, (Long) it5.getSecond());
                }
            }), 8);
            if (top.isEmpty()) {
                sb.append("Shared storage folders padh nahi paya.\n");
            } else {
                sb.append("Shared storage ke sabse bade folders:\n");
                for (Pair pair : top) {
                    String n = (String) pair.component1();
                    ArrayList list2 = list;
                    List top2 = top;
                    long s = ((Number) pair.component2()).longValue();
                    File[] kids2 = kids;
                    sb.append("- ").append(n).append(": ").append(s >= 1073741824 ? gb(s) : mb(s)).append('\n');
                    list = list2;
                    top = top2;
                    kids = kids2;
                }
                Unit unit = Unit.INSTANCE;
            }
        } else {
            sb.append("Shared storage ke folders padhne ke liye Settings me Candy ko 'All files access' do. Abhi sirf Candy ka data dikha sakta hoon.\n");
        }
        sb.append("Note: dusre apps ka size Android apps ko nahi batata (usage-access chahiye), isliye wo nahi hai. 3-4 chhote vakyon me batao.");
        BrainCore brainCore = BrainCore.INSTANCE;
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return brainCore.ok(string);
    }
}

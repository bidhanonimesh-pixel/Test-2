package com.candy.assistant;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.telephony.SmsManager;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: CandyGuard.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008b\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001.\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u001f\u001a\n \u0011*\u0004\u0018\u00010 0 2\u0006\u0010!\u001a\u00020\"H\u0002¢\u0006\u0002\u0010#J\u000e\u0010$\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"J\u0006\u0010%\u001a\u00020\u0019J\u0010\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0006H\u0002J\u0018\u0010(\u001a\u00020)2\u0006\u0010!\u001a\u00020\"2\u0006\u0010*\u001a\u00020\u0006H\u0002J\u000e\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020\"J\u0010\u00100\u001a\u00020)2\u0006\u00101\u001a\u00020\"H\u0002J\u0010\u00102\u001a\u00020)2\u0006\u00101\u001a\u00020\"H\u0002J\u0010\u00103\u001a\u00020)2\u0006\u00101\u001a\u00020\"H\u0002J\u0018\u00104\u001a\u00020)2\u0006\u00101\u001a\u00020\"2\u0006\u00105\u001a\u00020\u0006H\u0002J\u0010\u00106\u001a\u00020)2\u0006\u00101\u001a\u00020\"H\u0002J\u0012\u00107\u001a\u0004\u0018\u0001082\u0006\u00101\u001a\u00020\"H\u0002J\u0010\u00109\u001a\u00020)2\u0006\u00101\u001a\u00020\"H\u0002J\u0010\u0010:\u001a\u00020)2\u0006\u00101\u001a\u00020\"H\u0002J\u0010\u0010;\u001a\u00020)2\u0006\u00101\u001a\u00020\"H\u0002J\u000e\u0010<\u001a\u00020)2\u0006\u0010,\u001a\u00020\"J\u000e\u0010=\u001a\u00020)2\u0006\u0010>\u001a\u00020?J\u001d\u0010'\u001a\n \u0011*\u0004\u0018\u00010@0@2\u0006\u0010A\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010BJ\u0006\u0010C\u001a\u00020DJ\u0018\u0010E\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"2\u0006\u0010F\u001a\u00020\u0006H\u0002J\u001e\u0010G\u001a\u00020H2\u0006\u0010!\u001a\u00020\"2\u0006\u0010I\u001a\u00020\u00062\u0006\u0010J\u001a\u00020@R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u0018\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0004\n\u0002\u0010/¨\u0006K"}, d2 = {"Lcom/candy/assistant/CandyGuard;", "", "<init>", "()V", "NAMES", "", "", "getNAMES", "()Ljava/util/Set;", "PREFS", "CHALLENGE_SEC", "", "TRUST_MS", "SIREN_MAX_MS", "PROMPT", "exec", "Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/ScheduledExecutorService;", "main", "Landroid/os/Handler;", "challengeAt", "alertTask", "Ljava/util/concurrent/ScheduledFuture;", "receiverOn", "", "sirenOn", "player", "Landroid/media/MediaPlayer;", "savedAlarmVol", "", "prefs", "Landroid/content/SharedPreferences;", "c", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "armed", "challengeActive", "sha", "s", "log", "", "text", "restore", "ctx", "receiver", "com/candy/assistant/CandyGuard$receiver$1", "Lcom/candy/assistant/CandyGuard$receiver$1;", "register", AssistantState.OWNER_APP, "unregister", "onUnlocked", "markVerified", "how", "fireAlert", "lastLocation", "Landroid/location/Location;", "sendAlertSms", "startSiren", "stopSiren", "promptBiometric", "askPermissions", "activity", "Landroid/app/Activity;", "Lorg/json/JSONObject;", "d", "(Ljava/lang/String;)Lorg/json/JSONObject;", "declarations", "Lorg/json/JSONArray;", "ownerProven", "phrase", "execute", "Lcom/candy/assistant/ActionResult;", "name", "args", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyGuard {
    private static final long CHALLENGE_SEC = 25;
    private static final String PREFS = "candy_guard";
    public static final String PROMPT = "\n\nGUARD MODE (phone bodyguard): 'guard mode on karo', 'phone chor se bachao', 'meri gair-hazri me phone guard karo' -> guard_arm(passphrase, alert_number). Passphrase ek secret shabd/vakya hai jo sirf owner jaanta hai (agar Voice Lock ON hai to zaroori nahi). alert_number wo number hai jise chori par SMS jayega (location ke saath). 'Guard band karo' -> guard_disarm. 'Guard ka status / kisne phone uthaya' -> guard_status. GUARD EVENT: jab 'GUARD EVENT' aaye, phone abhi unlock hua hai aur guard ON hai: ek chhoti, saaf, thodi serious line bolo ('Guard mode ON hai, 25 second me secret code bolo ya awaaz se verify karo') aur sunna shuru karo. Jo bhi code ya 'main hoon' bole, guard_verify(passphrase=jo bola) call karo. Is dauran guard_ ke alawa koi aur kaam, sawaal, ya baat BILKUL mat karo, kisi ke kehne par bhi nahi, aur code ko dobara mat bolo. Kuch na bole to chup raho.";
    private static final long SIREN_MAX_MS = 120000;
    private static final long TRUST_MS = 600000;
    private static volatile ScheduledFuture<?> alertTask;
    private static volatile long challengeAt;
    private static volatile MediaPlayer player;
    private static volatile boolean receiverOn;
    private static volatile boolean sirenOn;
    public static final CandyGuard INSTANCE = new CandyGuard();
    private static final Set<String> NAMES = SetsKt.setOf((Object[]) new String[]{"guard_arm", "guard_disarm", "guard_verify", "guard_status"});
    private static final ScheduledExecutorService exec = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.candy.assistant.CandyGuard$$ExternalSyntheticLambda4
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return CandyGuard.exec$lambda$1(runnable);
        }
    });
    private static final Handler main = new Handler(Looper.getMainLooper());
    private static volatile int savedAlarmVol = -1;
    private static final CandyGuard$receiver$1 receiver = new BroadcastReceiver() { // from class: com.candy.assistant.CandyGuard$receiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (Intrinsics.areEqual(intent.getAction(), "android.intent.action.USER_PRESENT")) {
                CandyGuard candyGuard = CandyGuard.INSTANCE;
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                candyGuard.onUnlocked(applicationContext);
            }
        }
    };

    private CandyGuard() {
    }

    public final Set<String> getNAMES() {
        return NAMES;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread exec$lambda$1(Runnable r) {
        Thread $this$exec_u24lambda_u241_u24lambda_u240 = new Thread(r, "candy-guard");
        $this$exec_u24lambda_u241_u24lambda_u240.setDaemon(true);
        return $this$exec_u24lambda_u241_u24lambda_u240;
    }

    private final SharedPreferences prefs(Context c) {
        return c.getApplicationContext().getSharedPreferences(PREFS, 0);
    }

    public final boolean armed(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return prefs(c).getBoolean("armed", false);
    }

    public final boolean challengeActive() {
        return challengeAt != 0;
    }

    private final String sha(String s) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            String lowerCase = StringsKt.trim((CharSequence) s).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            byte[] bytes = ("candy-guard|" + lowerCase).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
            return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.candy.assistant.CandyGuard$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CandyGuard.sha$lambda$2(((Byte) obj).byteValue());
                }
            }, 30, (Object) null);
        } catch (Throwable th) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence sha$lambda$2(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final void log(Context c, String text) {
        JSONArray a;
        try {
            SharedPreferences p = prefs(c);
            try {
                a = new JSONArray(p.getString("log", HttpUrl.PATH_SEGMENT_ENCODE_SET_URI));
            } catch (Exception e) {
                a = new JSONArray();
            }
            a.put(new JSONObject().put("ts", System.currentTimeMillis()).put("t", StringsKt.take(text, 160)));
            JSONArray out = new JSONArray();
            int length = a.length();
            for (int i = Math.max(0, a.length() - 20); i < length; i++) {
                out.put(a.get(i));
            }
            p.edit().putString("log", out.toString()).apply();
        } catch (Throwable th) {
        }
    }

    public final void restore(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (armed(ctx)) {
            Context applicationContext = ctx.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            register(applicationContext);
        }
    }

    private final void register(Context app) {
        if (receiverOn) {
            return;
        }
        try {
            app.registerReceiver(receiver, new IntentFilter("android.intent.action.USER_PRESENT"));
            receiverOn = true;
        } catch (Throwable th) {
        }
    }

    private final void unregister(Context app) {
        if (receiverOn) {
            try {
                app.unregisterReceiver(receiver);
            } catch (Throwable th) {
            }
            receiverOn = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onUnlocked(final Context app) {
        if (armed(app) && System.currentTimeMillis() >= prefs(app).getLong("trusted_until", 0L) && challengeAt == 0) {
            challengeAt = System.currentTimeMillis();
            log(app, "Phone unlock hua (guard ON): verify maanga");
            boolean canTalk = CandyWakeWordService.INSTANCE.getRunning() && AssistantState.INSTANCE.canBegin(app, StartSource.EVENT, AssistantState.OWNER_INPLACE).getOk() && app.checkSelfPermission("android.permission.RECORD_AUDIO") == 0;
            if (canTalk) {
                main.post(new Runnable() { // from class: com.candy.assistant.CandyGuard$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        CandyGuard.onUnlocked$lambda$3(app);
                    }
                });
            } else {
                try {
                    CandyBackgroundAnnouncer.INSTANCE.speak("Guard mode on hai. Owner, Candy app me fingerprint se verify karo, warna alert chala jayega.");
                } catch (Throwable th) {
                }
            }
            try {
                ScheduledFuture<?> scheduledFuture = alertTask;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
            } catch (Throwable th2) {
            }
            alertTask = exec.schedule(new Runnable() { // from class: com.candy.assistant.CandyGuard$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    CandyGuard.onUnlocked$lambda$4(app);
                }
            }, CHALLENGE_SEC, TimeUnit.SECONDS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onUnlocked$lambda$3(Context $app) {
        try {
            CandyInPlaceSession.INSTANCE.start($app, "GUARD EVENT: guard mode ON hai aur phone abhi unlock hua. Abhi owner ko 25 second me verify karne ko bolo.", StartSource.EVENT);
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onUnlocked$lambda$4(Context $app) {
        INSTANCE.fireAlert($app);
    }

    private final void markVerified(Context app, String how) {
        try {
            ScheduledFuture<?> scheduledFuture = alertTask;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
        } catch (Throwable th) {
        }
        alertTask = null;
        boolean wasActive = challengeAt != 0;
        challengeAt = 0L;
        prefs(app).edit().putLong("trusted_until", System.currentTimeMillis() + TRUST_MS).apply();
        stopSiren(app);
        if (wasActive) {
            log(app, "Owner verify hua (" + how + ")");
        }
    }

    private final void fireAlert(Context app) {
        try {
            if (challengeAt != 0 && armed(app)) {
                log(app, "Verify nahi hua: ALERT (siren + SMS)");
                startSiren(app);
                try {
                    CandyBackgroundAnnouncer.INSTANCE.speak("Ye phone surakshit mode me hai. Owner ko alert bhej diya gaya hai. Kripya phone wapas rakh dijiye.");
                } catch (Throwable th) {
                }
                sendAlertSms(app);
            }
        } catch (Throwable th2) {
        }
    }

    private final Location lastLocation(Context app) {
        Object maxElem$iv;
        Location lastKnownLocation;
        if (app.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0 && app.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            return null;
        }
        try {
            Object systemService = app.getSystemService("location");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
            LocationManager lm = (LocationManager) systemService;
            Iterable providers = lm.getProviders(true);
            Intrinsics.checkNotNullExpressionValue(providers, "getProviders(...)");
            Iterable $this$mapNotNull$iv = providers;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                String it = (String) element$iv$iv$iv;
                try {
                    lastKnownLocation = lm.getLastKnownLocation(it);
                } catch (SecurityException e) {
                    lastKnownLocation = null;
                }
                if (lastKnownLocation != null) {
                    destination$iv$iv.add(lastKnownLocation);
                }
            }
            Iterable $this$maxByOrNull$iv = (List) destination$iv$iv;
            Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
            if (iterator$iv.hasNext()) {
                maxElem$iv = iterator$iv.next();
                if (iterator$iv.hasNext()) {
                    Location it2 = (Location) maxElem$iv;
                    long maxValue$iv = it2.getTime();
                    do {
                        Object e$iv = iterator$iv.next();
                        Location it3 = (Location) e$iv;
                        long v$iv = it3.getTime();
                        if (maxValue$iv < v$iv) {
                            maxElem$iv = e$iv;
                            maxValue$iv = v$iv;
                        }
                    } while (iterator$iv.hasNext());
                }
            } else {
                maxElem$iv = null;
            }
            return (Location) maxElem$iv;
        } catch (Throwable th) {
            return null;
        }
    }

    private final void sendAlertSms(Context app) {
        String where;
        String string = prefs(app).getString("alert_number", "");
        String number = string != null ? string : "";
        if (StringsKt.isBlank(number)) {
            log(app, "SMS nahi gaya: alert number set nahi");
            return;
        }
        if (app.checkSelfPermission("android.permission.SEND_SMS") != 0) {
            log(app, "SMS nahi gaya: SMS permission nahi");
            return;
        }
        Location loc = lastLocation(app);
        if (loc != null) {
            String str = String.format(Locale.US, "%.5f", Arrays.copyOf(new Object[]{Double.valueOf(loc.getLatitude())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            String str2 = String.format(Locale.US, "%.5f", Arrays.copyOf(new Object[]{Double.valueOf(loc.getLongitude())}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            where = " Location: https://maps.google.com/?q=" + str + "," + str2;
        } else {
            where = " (location nahi mili)";
        }
        String text = "CANDY ALERT: Aapka phone bina verify ke kisi ne unlock kiya hai." + where;
        try {
            SmsManager sms = SmsManager.getDefault();
            sms.sendMultipartTextMessage(number, null, sms.divideMessage(text), null, null);
            log(app, "Alert SMS bheja");
        } catch (Throwable e) {
            log(app, "SMS fail: " + e.getClass().getSimpleName());
        }
    }

    private final void startSiren(final Context app) {
        if (sirenOn) {
            return;
        }
        sirenOn = true;
        try {
            Object systemService = app.getSystemService(BrainRecordService.EXTRA_AUDIO);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            AudioManager am = (AudioManager) systemService;
            savedAlarmVol = am.getStreamVolume(4);
            am.setStreamVolume(4, am.getStreamMaxVolume(4), 0);
            Uri uri = RingtoneManager.getDefaultUri(4);
            if (uri == null) {
                uri = RingtoneManager.getDefaultUri(1);
            }
            MediaPlayer mp = new MediaPlayer();
            mp.setAudioAttributes(new AudioAttributes.Builder().setUsage(4).setContentType(4).build());
            mp.setDataSource(app, uri);
            mp.setLooping(true);
            mp.prepare();
            player = mp;
            Thread $this$startSiren_u24lambda_u248 = new Thread(new Runnable() { // from class: com.candy.assistant.CandyGuard$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    CandyGuard.startSiren$lambda$7(app);
                }
            });
            $this$startSiren_u24lambda_u248.setDaemon(true);
            $this$startSiren_u24lambda_u248.setName("candy-siren");
            $this$startSiren_u24lambda_u248.start();
        } catch (Throwable th) {
            sirenOn = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startSiren$lambda$7(Context $app) {
        long end = System.currentTimeMillis() + SIREN_MAX_MS;
        while (sirenOn && System.currentTimeMillis() < end) {
            try {
                try {
                    MediaPlayer mediaPlayer = player;
                    if (mediaPlayer != null) {
                        mediaPlayer.start();
                    }
                } catch (Throwable th) {
                }
                for (int t = 0; sirenOn && t < 60; t++) {
                    Thread.sleep(100L);
                }
                try {
                    MediaPlayer mediaPlayer2 = player;
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.pause();
                    }
                } catch (Throwable th2) {
                }
                for (int t2 = 0; sirenOn && t2 < 40; t2++) {
                    Thread.sleep(100L);
                }
            } catch (InterruptedException e) {
            }
        }
        INSTANCE.stopSiren($app);
    }

    private final void stopSiren(Context app) {
        sirenOn = false;
        try {
            MediaPlayer mediaPlayer = player;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
            }
        } catch (Throwable th) {
        }
        try {
            MediaPlayer mediaPlayer2 = player;
            if (mediaPlayer2 != null) {
                mediaPlayer2.release();
                Unit unit = Unit.INSTANCE;
            }
        } catch (Throwable th2) {
            Unit unit2 = Unit.INSTANCE;
        }
        player = null;
        try {
            if (savedAlarmVol >= 0) {
                Object systemService = app.getSystemService(BrainRecordService.EXTRA_AUDIO);
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
                ((AudioManager) systemService).setStreamVolume(4, savedAlarmVol, 0);
            }
        } catch (Throwable th3) {
        }
        savedAlarmVol = -1;
    }

    public final void promptBiometric(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (challengeAt == 0) {
            return;
        }
        final Context app = ctx.getApplicationContext();
        AuthGate.INSTANCE.setPending$app_debug(new Function1() { // from class: com.candy.assistant.CandyGuard$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CandyGuard.promptBiometric$lambda$9(app, ((Boolean) obj).booleanValue());
            }
        });
        try {
            app.startActivity(new Intent(app, (Class<?>) AuthActivity.class).addFlags(268435456).putExtra("reason", "Guard mode: owner verify").putExtra("bio_only", true));
        } catch (Throwable th) {
            AuthGate.INSTANCE.setPending$app_debug(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit promptBiometric$lambda$9(Context $app, boolean ok) {
        if (ok) {
            CandyGuard candyGuard = INSTANCE;
            Intrinsics.checkNotNull($app);
            candyGuard.markVerified($app, "fingerprint");
        }
        return Unit.INSTANCE;
    }

    public final void askPermissions(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            if (armed(activity)) {
                ArrayList need = new ArrayList();
                if (activity.checkSelfPermission("android.permission.SEND_SMS") != 0) {
                    need.add("android.permission.SEND_SMS");
                }
                if (activity.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0) {
                    need.add("android.permission.ACCESS_FINE_LOCATION");
                }
                if (!need.isEmpty()) {
                    ArrayList $this$toTypedArray$iv = need;
                    activity.requestPermissions((String[]) $this$toTypedArray$iv.toArray(new String[0]), 96);
                }
            }
        } catch (Throwable th) {
        }
    }

    private final JSONObject s(String d) {
        return new JSONObject().put("type", "STRING").put("description", d);
    }

    public final JSONArray declarations() {
        JSONArray jSONArrayPut = new JSONArray().put(new JSONObject().put("name", "guard_arm").put("description", "Turn Guard mode ON (phone bodyguard): after every unlock the owner must verify, otherwise siren + SMS alert with location.").put("parameters", new JSONObject().put("type", "OBJECT").put("properties", new JSONObject().put("passphrase", s("Secret word/phrase only the owner knows (optional if Voice Lock is ON)")).put("alert_number", s("Phone number that gets the alert SMS"))).put("required", new JSONArray()))).put(new JSONObject().put("name", "guard_disarm").put("description", "Turn Guard mode OFF (needs the owner's voice or the passphrase).").put("parameters", new JSONObject().put("type", "OBJECT").put("properties", new JSONObject().put("passphrase", s("The passphrase, if Voice Lock is not ON"))).put("required", new JSONArray()))).put(new JSONObject().put("name", "guard_verify").put("description", "During a GUARD EVENT: verify the owner. Pass what was spoken as the passphrase.").put("parameters", new JSONObject().put("type", "OBJECT").put("properties", new JSONObject().put("passphrase", s("What the person said as the secret code"))).put("required", new JSONArray()))).put(new JSONObject().put("name", "guard_status").put("description", "Tell if Guard mode is ON and what happened recently (unlocks, alerts)."));
        Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
        return jSONArrayPut;
    }

    private final boolean ownerProven(Context c, String phrase) {
        String string = prefs(c).getString("pass", "");
        String hash = string != null ? string : "";
        if ((hash.length() > 0) && !StringsKt.isBlank(phrase) && Intrinsics.areEqual(sha(phrase), hash)) {
            return true;
        }
        return VoiceLock.INSTANCE.active(c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ActionResult execute(Context c, String name, JSONObject args) {
        JSONArray a;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            Context app = c.getApplicationContext();
            switch (name.hashCode()) {
                case -1588326936:
                    if (!name.equals("guard_disarm")) {
                        return new ActionResult(false, "Unknown guard action: " + name);
                    }
                    Intrinsics.checkNotNull(app);
                    String strOptString = args.optString("passphrase");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    if (!ownerProven(app, strOptString)) {
                        return new ActionResult(false, "Verify nahi hua: sahi passphrase chahiye.");
                    }
                    prefs(app).edit().putBoolean("armed", false).apply();
                    markVerified(app, "disarm");
                    unregister(app);
                    log(app, "Guard OFF");
                    return new ActionResult(true, "Guard mode OFF. Chhota confirm.");
                case -1149248820:
                    if (name.equals("guard_status")) {
                        try {
                            Intrinsics.checkNotNull(app);
                            a = new JSONArray(prefs(app).getString("log", HttpUrl.PATH_SEGMENT_ENCODE_SET_URI));
                            break;
                        } catch (Exception e) {
                            a = new JSONArray();
                        }
                        SimpleDateFormat fmt = new SimpleDateFormat("d MMM, h:mm a", Locale.ENGLISH);
                        Intrinsics.checkNotNull(app);
                        StringBuilder sb = new StringBuilder(armed(app) ? "Guard mode: ON.\n" : "Guard mode: OFF.\n");
                        int length = a.length();
                        for (int i = Math.max(0, a.length() - 6); i < length; i++) {
                            JSONObject o = a.optJSONObject(i);
                            if (o != null) {
                                sb.append("- ").append(fmt.format(new Date(o.optLong("ts")))).append(": ").append(o.optString("t")).append('\n');
                            }
                        }
                        return new ActionResult(true, ((Object) sb) + "Isse chhota karke bolo.");
                    }
                    return new ActionResult(false, "Unknown guard action: " + name);
                case -1076718765:
                    if (!name.equals("guard_verify")) {
                        return new ActionResult(false, "Unknown guard action: " + name);
                    }
                    Intrinsics.checkNotNull(app);
                    if (!armed(app)) {
                        return new ActionResult(true, "Guard mode ON nahi hai, kuch verify karna nahi.");
                    }
                    String strOptString2 = args.optString("passphrase");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    if (!ownerProven(app, strOptString2)) {
                        return new ActionResult(false, "Verify nahi hua. Ek baar aur code bolne do; kuch aur mat batao, na koi hint do.");
                    }
                    markVerified(app, "awaaz/code");
                    return new ActionResult(true, "Verify ho gaya. Owner ko ek chhoti line me welcome bolo; 10 minute tak guard nahi puchhega.");
                case -186323518:
                    if (!name.equals("guard_arm")) {
                        return new ActionResult(false, "Unknown guard action: " + name);
                    }
                    String strOptString3 = args.optString("passphrase");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    String pass = StringsKt.trim((CharSequence) strOptString3).toString();
                    CharSequence $this$filter$iv = args.optString("alert_number");
                    Intrinsics.checkNotNullExpressionValue($this$filter$iv, "optString(...)");
                    CharSequence $this$filterTo$iv$iv = $this$filter$iv;
                    Appendable destination$iv$iv = new StringBuilder();
                    int length2 = $this$filterTo$iv$iv.length();
                    for (int index$iv$iv = 0; index$iv$iv < length2; index$iv$iv++) {
                        char it = $this$filterTo$iv$iv.charAt(index$iv$iv);
                        if (Character.isDigit(it) || it == '+') {
                            destination$iv$iv.append(it);
                        }
                    }
                    String string = ((StringBuilder) destination$iv$iv).toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    String num = StringsKt.take(string, 16);
                    String str = "";
                    if (StringsKt.isBlank(pass)) {
                        VoiceLock voiceLock = VoiceLock.INSTANCE;
                        Intrinsics.checkNotNull(app);
                        if (!voiceLock.active(app)) {
                            String string2 = prefs(app).getString("pass", "");
                            if (string2 == null || string2.length() == 0) {
                                return new ActionResult(false, "Guard ke liye ek secret passphrase chahiye (ya Voice Lock ON ho). User se poochho: 'Secret code kya rakhna hai?' (usko dobara bolkar mat dohrao).");
                            }
                        }
                    }
                    Intrinsics.checkNotNull(app);
                    SharedPreferences.Editor e2 = prefs(app).edit().putBoolean("armed", true).putLong("trusted_until", 0L);
                    if (!StringsKt.isBlank(pass)) {
                        e2.putString("pass", sha(pass));
                    }
                    if (num.length() >= 6) {
                        e2.putString("alert_number", num);
                    }
                    e2.apply();
                    register(app);
                    log(app, "Guard ON");
                    String string3 = prefs(app).getString("alert_number", "");
                    if (string3 != null) {
                        str = string3;
                    }
                    String alertNo = str;
                    return new ActionResult(true, "Guard mode ON. Ab har unlock par verify maanga jayega." + (StringsKt.isBlank(alertNo) ? " Alert number set nahi hai: user se bolo ki SMS alert ke liye ek number bataye (guard_arm dobara alert_number ke saath)." : " Alert number set hai.") + " SMS aur location ki permission Candy app kholne par maangi jayegi. Chhota confirm karo, passphrase mat bolo.");
                default:
                    return new ActionResult(false, "Unknown guard action: " + name);
            }
        } catch (Throwable e3) {
            return new ActionResult(false, "Guard me dikkat (" + e3.getClass().getSimpleName() + ").");
        }
    }
}

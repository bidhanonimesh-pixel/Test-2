package com.candy.assistant;

import android.content.ComponentName;
import android.content.Context;
import android.media.AudioManager;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import okhttp3.internal.ws.WebSocketProtocol;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BrainMedia.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001AB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u0010\u001a\u00020\u00112*\u0010\u0012\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u00140\u0013\"\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u0014H\u0002¢\u0006\u0002\u0010\u0015J\u0006\u0010\u0016\u001a\u00020\u0017J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0011J\u0017\u0010\u001e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010 J\u0016\u0010!\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u0006J\u0018\u0010#\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\fJ\u001a\u0010%\u001a\u0004\u0018\u00010\u00062\u0006\u0010&\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\fH\u0002J\u0017\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020*H\u0002¢\u0006\u0002\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u00062\u0006\u0010$\u001a\u00020\fH\u0002J\u0018\u0010-\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u0006H\u0002J\u0012\u0010.\u001a\u0004\u0018\u00010/2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u00100\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u00101\u001a\u00020\u0006H\u0002J\u0010\u00102\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u00103\u001a\u0002042\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u00105\u001a\u00020/H\u0002J\u0018\u00106\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u00107\u001a\u00020\fH\u0002J\u0018\u00108\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\u0006H\u0002J\u0010\u0010:\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010;\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\u0006H\u0002J \u0010<\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010=\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\u0006H\u0002J\u0010\u0010?\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010@\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010=\u001a\u00020\u0006H\u0002R#\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/candy/assistant/BrainMedia;", "", "<init>", "()V", "CATEGORIES", "", "", "", "getCATEGORIES", "()Ljava/util/Map;", "PROMPT", "LOG_MAX", "", "FAVS_MAX", "TASTE_MAX", "DEFAULT_MOOD", "props", "Lorg/json/JSONObject;", "p", "", "Lkotlin/Pair;", "([Lkotlin/Pair;)Lorg/json/JSONObject;", "declarations", "Lorg/json/JSONArray;", "execute", "Lcom/candy/assistant/ActionResult;", "c", "Landroid/content/Context;", "name", "args", "keyCodeFor", "action", "(Ljava/lang/String;)Ljava/lang/Integer;", "sendMediaKey", "", "seekBy", "deltaSec", "seekViaSession", AssistantState.OWNER_APP, "livePositionMs", "", "ctl", "Landroid/media/session/MediaController;", "(Landroid/media/session/MediaController;)Ljava/lang/Long;", "seekViaDoubleTap", "mediaControl", "activeNow", "Lcom/candy/assistant/BrainMedia$Now;", "appLabel", "pkg", "nowPlaying", "logTrack", "", "now", "sessionLog", "countRaw", "favoriteAdd", "songRaw", "favoriteList", "favoriteRemove", "tasteSet", "moodRaw", "prefRaw", "readTaste", "playForMood", "Now", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class BrainMedia {
    private static final int FAVS_MAX = 200;
    private static final int LOG_MAX = 100;
    public static final String PROMPT = "\n\nMUSIC: 'gaana band karo / agla gaana / pichla gaana / pause / resume' -> media_control. 'abhi kya chal raha hai' -> now_playing. 'ye gaana favourite me daal do' -> music_favorite_add (song khali = abhi wala). 'meri favourite list' -> music_favorite_list. 'focus ke liye gaana' ya 'chill mood' -> play_for_mood. 'focus ke liye lofi rakho' -> music_taste_set. 'aaj kaunse gaane sune' -> music_session_log. Gaana play karne ke liye sirf play_music / play_favorite_song (ActionExecutor) use karo, yahan dobara nahi.";
    private static final int TASTE_MAX = 40;
    public static final BrainMedia INSTANCE = new BrainMedia();
    private static final Map<String, Set<String>> CATEGORIES = MapsKt.mapOf(TuplesKt.to("music", SetsKt.setOf((Object[]) new String[]{"media_control", "now_playing", "music_favorite_add", "music_favorite_list", "music_favorite_remove", "music_taste_set", "play_for_mood", "music_session_log"})));
    private static final Map<String, String> DEFAULT_MOOD = MapsKt.mapOf(TuplesKt.to("focus", "lofi instrumental focus music"), TuplesKt.to("study", "lofi study beats"), TuplesKt.to("sleep", "relaxing sleep music"), TuplesKt.to("workout", "workout motivation songs"), TuplesKt.to("party", "party hits"), TuplesKt.to("chill", "chill vibes playlist"), TuplesKt.to("happy", "feel good songs"), TuplesKt.to("sad", "sad songs playlist"), TuplesKt.to(GirlfriendMode.ROMANTIC, "romantic songs"), TuplesKt.to("morning", "morning acoustic songs"));

    private BrainMedia() {
    }

    public final Map<String, Set<String>> getCATEGORIES() {
        return CATEGORIES;
    }

    private final JSONObject props(Pair<String, ? extends JSONObject>... p) throws JSONException {
        JSONObject o = new JSONObject();
        for (Pair<String, ? extends JSONObject> pair : p) {
            String k = pair.component1();
            JSONObject v = pair.component2();
            o.put(k, v);
        }
        return o;
    }

    public final JSONArray declarations() {
        return BrainCore.INSTANCE.declList(BrainCore.INSTANCE.decl("media_control", "Play, pause, skip or stop the music/video playing on the phone.", props(TuplesKt.to("action", BrainCore.INSTANCE.strEnum("What to do", "play", "pause", "toggle", "next", "previous", "stop", "forward", "rewind"))), CollectionsKt.listOf("action")), BrainCore.decl$default(BrainCore.INSTANCE, "now_playing", "Tell which song or video is playing right now (needs Message reading access).", null, null, 12, null), BrainCore.decl$default(BrainCore.INSTANCE, "music_favorite_add", "Add a song to the user's favourites list. Empty song = the one playing now.", props(TuplesKt.to("song", BrainCore.INSTANCE.str("Song name or link; empty = now playing"))), null, 8, null), BrainCore.decl$default(BrainCore.INSTANCE, "music_favorite_list", "List the user's favourite songs.", null, null, 12, null), BrainCore.INSTANCE.decl("music_favorite_remove", "Remove a song from the favourites list.", props(TuplesKt.to("song", BrainCore.INSTANCE.str("Song name to remove"))), CollectionsKt.listOf("song")), BrainCore.INSTANCE.decl("music_taste_set", "Save which music the user likes for a mood (e.g. focus -> lofi).", props(TuplesKt.to("mood", BrainCore.INSTANCE.str("Mood word, e.g. focus, sleep, workout")), TuplesKt.to("preference", BrainCore.INSTANCE.str("Music style, e.g. lofi instrumental; empty clears"))), CollectionsKt.listOf("mood")), BrainCore.INSTANCE.decl("play_for_mood", "Play music for a mood, using the user's saved taste or a default.", props(TuplesKt.to("mood", BrainCore.INSTANCE.str("Mood word, e.g. focus, sleep, chill"))), CollectionsKt.listOf("mood")), BrainCore.decl$default(BrainCore.INSTANCE, "music_session_log", "List the songs observed playing recently (newest first).", props(TuplesKt.to("count", BrainCore.INSTANCE.m46int("How many entries, default 20, max 100"))), null, 8, null));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final ActionResult execute(Context c, String name, JSONObject args) {
        ActionResult actionResultFail;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            switch (name) {
                case "music_favorite_list":
                    actionResultFail = favoriteList(c);
                    break;
                case "music_session_log":
                    actionResultFail = sessionLog(c, args.optInt("count", 20));
                    break;
                case "play_for_mood":
                    String strOptString = args.optString("mood");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    actionResultFail = playForMood(c, StringsKt.trim((CharSequence) strOptString).toString());
                    break;
                case "music_favorite_add":
                    String strOptString2 = args.optString("song");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    actionResultFail = favoriteAdd(c, StringsKt.trim((CharSequence) strOptString2).toString());
                    break;
                case "music_favorite_remove":
                    String strOptString3 = args.optString("song");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    actionResultFail = favoriteRemove(c, StringsKt.trim((CharSequence) strOptString3).toString());
                    break;
                case "media_control":
                    String strOptString4 = args.optString("action");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    String string = StringsKt.trim((CharSequence) strOptString4).toString();
                    Locale US = Locale.US;
                    Intrinsics.checkNotNullExpressionValue(US, "US");
                    String lowerCase = string.toLowerCase(US);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    actionResultFail = mediaControl(c, lowerCase);
                    break;
                case "music_taste_set":
                    String strOptString5 = args.optString("mood");
                    Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                    String string2 = StringsKt.trim((CharSequence) strOptString5).toString();
                    String strOptString6 = args.optString("preference");
                    Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                    actionResultFail = tasteSet(c, string2, StringsKt.trim((CharSequence) strOptString6).toString());
                    break;
                case "now_playing":
                    actionResultFail = nowPlaying(c);
                    break;
                default:
                    actionResultFail = BrainCore.INSTANCE.fail("Unknown music tool: " + name);
                    break;
            }
            return actionResultFail;
        } catch (Throwable t) {
            BrainCore brainCore = BrainCore.INSTANCE;
            String message = t.getMessage();
            if (message == null) {
                message = t.getClass().getSimpleName();
            }
            return brainCore.fail("Music kaam nahi hua: " + message);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
    
        if (r2.equals("prev") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008a, code lost:
    
        if (r2.equals("previous") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:?, code lost:
    
        return 88;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Integer keyCodeFor(String action) {
        switch (action.hashCode()) {
            case -1273775369:
                break;
            case -934318917:
                if (action.equals("rewind")) {
                    return 89;
                }
                return null;
            case -868304044:
                if (action.equals("toggle")) {
                    return 85;
                }
                return null;
            case -677145915:
                if (action.equals("forward")) {
                    return 90;
                }
                return null;
            case 3377907:
                if (action.equals("next")) {
                    return 87;
                }
                return null;
            case 3443508:
                if (action.equals("play")) {
                    return Integer.valueOf(WebSocketProtocol.PAYLOAD_SHORT);
                }
                return null;
            case 3449395:
                break;
            case 3540994:
                if (action.equals("stop")) {
                    return 86;
                }
                return null;
            case 106440182:
                if (action.equals("pause")) {
                    return 127;
                }
                return null;
            default:
                return null;
        }
    }

    public final boolean sendMediaKey(Context c, String action) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(action, "action");
        Integer numKeyCodeFor = keyCodeFor(action);
        if (numKeyCodeFor == null) {
            return false;
        }
        int code = numKeyCodeFor.intValue();
        Object systemService = c.getApplicationContext().getSystemService(BrainRecordService.EXTRA_AUDIO);
        AudioManager am = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        if (am == null) {
            return false;
        }
        am.dispatchMediaKeyEvent(new KeyEvent(0, code));
        am.dispatchMediaKeyEvent(new KeyEvent(1, code));
        return true;
    }

    public final String seekBy(Context c, int deltaSec) {
        Intrinsics.checkNotNullParameter(c, "c");
        if (deltaSec == 0) {
            return null;
        }
        Context app = c.getApplicationContext();
        Intrinsics.checkNotNull(app);
        String it = seekViaSession(app, deltaSec);
        if (it != null) {
            return it;
        }
        return seekViaDoubleTap(deltaSec);
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00d9  */
    private final String seekViaSession(Context app, int deltaSec) {
        MediaController pick;
        MediaController ctl;
        Long lLivePositionMs;
        boolean z;
        try {
            Object systemService = app.getSystemService("media_session");
            MediaSessionManager mediaSessionManager = systemService instanceof MediaSessionManager ? (MediaSessionManager) systemService : null;
            if (mediaSessionManager == null) {
                return null;
            }
            MediaSessionManager mgr = mediaSessionManager;
            List<MediaController> activeSessions = mgr.getActiveSessions(new ComponentName(app, (Class<?>) CandyNotificationListener.class));
            if (activeSessions == null) {
                return null;
            }
            MediaController pick2 = null;
            Iterator<MediaController> it = activeSessions.iterator();
            while (true) {
                if (!it.hasNext()) {
                    pick = pick2;
                    break;
                }
                MediaController s = it.next();
                PlaybackState st = s.getPlaybackState();
                if (st != null && (st.getActions() & 256) != 0) {
                    String packageName = s.getPackageName();
                    if (packageName == null) {
                        packageName = "";
                    }
                    boolean isYt = StringsKt.contains$default((CharSequence) packageName, (CharSequence) "youtube", false, 2, (Object) null);
                    boolean playing = st.getState() == 3;
                    if (pick2 == null || (isYt && playing)) {
                        pick2 = s;
                    }
                    if (isYt && playing) {
                        pick = pick2;
                        break;
                    }
                }
            }
            if (pick == null || (lLivePositionMs = livePositionMs((ctl = pick))) == null) {
                return null;
            }
            long before = lLivePositionMs.longValue();
            long target = (((long) deltaSec) * 1000) + before;
            if (target < 0) {
                target = 0;
            }
            MediaMetadata metadata = ctl.getMetadata();
            long dur = metadata != null ? metadata.getLong("android.media.metadata.DURATION") : 0L;
            if (dur > 0 && target > dur - 500) {
                target = dur - 500;
            }
            ctl.getTransportControls().seekTo(target);
            try {
                Thread.sleep(700L);
            } catch (InterruptedException e) {
            }
            Long lLivePositionMs2 = livePositionMs(ctl);
            if (lLivePositionMs2 == null) {
                return null;
            }
            long after = lLivePositionMs2.longValue();
            long moved = after - before;
            long j = ((long) deltaSec) * 500;
            if (deltaSec > 0) {
                if (moved >= j) {
                    z = true;
                } else {
                    z = false;
                }
            } else if (moved <= j) {
                z = true;
            } else {
                z = false;
            }
            boolean ok = z;
            String dir = deltaSec > 0 ? "aage" : "peeche";
            if (ok) {
                return Math.abs(deltaSec) + " second " + dir + " kiya";
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    private final Long livePositionMs(MediaController ctl) {
        PlaybackState st = ctl.getPlaybackState();
        if (st == null) {
            return null;
        }
        long pos = st.getPosition();
        if (st.getState() == 3) {
            long age = SystemClock.elapsedRealtime() - st.getLastPositionUpdateTime();
            pos += (long) (age * st.getPlaybackSpeed());
        }
        return Long.valueOf(pos);
    }

    private final String seekViaDoubleTap(int deltaSec) {
        CharSequence packageName;
        CandyAccessibilityService svc = CandyAccessibilityService.INSTANCE.getInstance();
        if (svc == null) {
            return null;
        }
        try {
            AccessibilityNodeInfo rootInActiveWindow = svc.getRootInActiveWindow();
            String string = (rootInActiveWindow == null || (packageName = rootInActiveWindow.getPackageName()) == null) ? null : packageName.toString();
            if (string == null) {
                string = "";
            }
            String pkg = string;
            if (!StringsKt.contains$default((CharSequence) pkg, (CharSequence) "youtube", false, 2, (Object) null)) {
                return null;
            }
            DisplayMetrics dm = svc.getResources().getDisplayMetrics();
            float w = dm.widthPixels;
            float h = dm.heightPixels;
            boolean landscape = w > h;
            int rid = svc.getResources().getIdentifier("status_bar_height", "dimen", "android");
            int statusBar = rid > 0 ? svc.getResources().getDimensionPixelSize(rid) : 0;
            float y = landscape ? h / 2.0f : statusBar + ((9.0f * w) / 32.0f);
            float x = deltaSec > 0 ? 0.82f * w : 0.18f * w;
            int taps = Math.max(1, Math.min(6, Math.round(Math.abs(deltaSec) / 10.0f)));
            int done = 0;
            int i = 0;
            while (i < taps && svc.doubleTapAt(x, y)) {
                int done2 = done + 1;
                try {
                    Thread.sleep(180L);
                } catch (InterruptedException e) {
                }
                i++;
                done = done2;
            }
            String dir = deltaSec > 0 ? "aage" : "peeche";
            if (done > 0) {
                return (done * 10) + " second " + dir + " kiya (YouTube double-tap se, 10 second ke steps me)";
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    private final ActionResult mediaControl(Context c, String action) {
        if (keyCodeFor(action) == null) {
            return BrainCore.INSTANCE.fail("action play, pause, toggle, next, previous, stop, forward ya rewind me se chahiye");
        }
        return !sendMediaKey(c, action) ? BrainCore.INSTANCE.fail("Audio service nahi mili, media key nahi bheji") : BrainCore.INSTANCE.ok("Media key bheji: " + action + ". Jo app abhi audio chala raha hai usi par asar hoga. Chhote vakya me user ko batao.");
    }

    /* JADX INFO: compiled from: BrainMedia.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/candy/assistant/BrainMedia$Now;", "", "title", "", "artist", AssistantState.OWNER_APP, "playing", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getTitle", "()Ljava/lang/String;", "getArtist", "getApp", "getPlaying", "()Z", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    private static final class Now {
        private final String app;
        private final String artist;
        private final boolean playing;
        private final String title;

        public Now(String title, String artist, String app, boolean playing) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(artist, "artist");
            Intrinsics.checkNotNullParameter(app, "app");
            this.title = title;
            this.artist = artist;
            this.app = app;
            this.playing = playing;
        }

        public final String getApp() {
            return this.app;
        }

        public final String getArtist() {
            return this.artist;
        }

        public final boolean getPlaying() {
            return this.playing;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    private final Now activeNow(Context c) {
        String string;
        Context app = c.getApplicationContext();
        Object systemService = app.getSystemService("media_session");
        MediaSessionManager mediaSessionManager = systemService instanceof MediaSessionManager ? (MediaSessionManager) systemService : null;
        if (mediaSessionManager == null) {
            return null;
        }
        MediaSessionManager mgr = mediaSessionManager;
        try {
            List<MediaController> activeSessions = mgr.getActiveSessions(new ComponentName(app, (Class<?>) CandyNotificationListener.class));
            if (activeSessions == null) {
                activeSessions = CollectionsKt.emptyList();
            }
            Now best = null;
            Iterator<MediaController> it = activeSessions.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                MediaController s = it.next();
                MediaMetadata md = s.getMetadata();
                String string2 = md != null ? md.getString("android.media.metadata.TITLE") : null;
                if (string2 == null) {
                    string2 = "";
                }
                String title = StringsKt.trim((CharSequence) string2).toString();
                if (md == null || (string = md.getString("android.media.metadata.ARTIST")) == null) {
                    string = md != null ? md.getString("android.media.metadata.ALBUM_ARTIST") : null;
                }
                if (string == null) {
                    string = "";
                }
                String artist = StringsKt.trim((CharSequence) string).toString();
                PlaybackState playbackState = s.getPlaybackState();
                boolean playing = playbackState != null && playbackState.getState() == 3;
                if (!(title.length() == 0) || playing) {
                    String strClean = BrainCore.INSTANCE.clean(title, 160);
                    String strClean2 = BrainCore.INSTANCE.clean(artist, 120);
                    Intrinsics.checkNotNull(app);
                    String packageName = s.getPackageName();
                    Now now = new Now(strClean, strClean2, appLabel(app, packageName != null ? packageName : ""), playing);
                    if (best == null || (now.getPlaying() && !best.getPlaying())) {
                        best = now;
                    }
                }
            }
            return best == null ? new Now("", "", "", false) : best;
        } catch (SecurityException e) {
            return null;
        }
    }

    private final String appLabel(Context c, String pkg) {
        if (pkg.length() == 0) {
            return "";
        }
        try {
            return c.getPackageManager().getApplicationLabel(c.getPackageManager().getApplicationInfo(pkg, 0)).toString();
        } catch (Exception e) {
            return pkg;
        }
    }

    private final ActionResult nowPlaying(Context c) {
        String by;
        if (!CandyNotificationListener.INSTANCE.isEnabled(c)) {
            return BrainCore.INSTANCE.fail("Gaana dekhne ke liye 'Message reading' access ON karni hogi (Candy menu > Message Reading). User ko bolo.");
        }
        Now now = activeNow(c);
        if (now == null) {
            return BrainCore.INSTANCE.fail("Media sessions nahi padh paayi. 'Message reading' access check karo.");
        }
        if (now.getTitle().length() == 0) {
            return BrainCore.INSTANCE.ok("Abhi koi gaana ya video chal nahi raha. Chhote vakya me user ko batao.");
        }
        logTrack(c, now);
        String state = now.getPlaying() ? "chal raha hai" : "pause par hai";
        if (now.getArtist().length() > 0) {
            by = " - " + now.getArtist();
        } else {
            by = "";
        }
        String where = now.getApp().length() > 0 ? " (" + now.getApp() + ")" : "";
        return BrainCore.INSTANCE.ok("Abhi '" + now.getTitle() + "'" + by + " " + state + where + ". Chhote vakya me user ko batao.");
    }

    private final void logTrack(Context c, Now now) {
        JSONArray log = BrainCore.INSTANCE.readArr(c, "music_log");
        JSONObject last = log.length() > 0 ? log.optJSONObject(log.length() - 1) : null;
        if (last == null || !Intrinsics.areEqual(last.optString("title"), now.getTitle())) {
            log.put(new JSONObject().put("t", System.currentTimeMillis()).put("title", now.getTitle()).put("artist", now.getArtist()).put(AssistantState.OWNER_APP, now.getApp()));
            BrainCore.INSTANCE.writeArr(c, "music_log", BrainCore.INSTANCE.tail(log, 100));
        }
    }

    private final ActionResult sessionLog(Context c, int countRaw) {
        JSONArray log = BrainCore.INSTANCE.readArr(c, "music_log");
        if (log.length() == 0) {
            return BrainCore.INSTANCE.ok("Abhi tak koi gaana track nahi hua. now_playing chalane par track yahan save hota hai.");
        }
        int n = RangesKt.coerceIn(countRaw, 1, 100);
        SimpleDateFormat fmt = new SimpleDateFormat("dd MMM HH:mm", Locale.US);
        StringBuilder sb = new StringBuilder();
        int shown = 0;
        for (int i = log.length() - 1; -1 < i && shown < n; i--) {
            JSONObject e = log.optJSONObject(i);
            if (e != null) {
                String it = e.optString("artist");
                Intrinsics.checkNotNull(it);
                sb.append("- ").append(fmt.format(new Date(e.optLong("t")))).append(": ").append(e.optString("title")).append(it.length() > 0 ? " - " + it : "").append(" (").append(e.optString(AssistantState.OWNER_APP)).append(")\n");
                shown++;
            }
        }
        return BrainCore.INSTANCE.ok("Recent gaane (" + shown + ", sabse naya pehle):\n" + ((Object) sb) + "Note: ye sirf woh gaane hain jo now_playing se dekhe gaye. Chhote vakya me batao.");
    }

    private final ActionResult favoriteAdd(Context c, String songRaw) {
        String song = BrainCore.INSTANCE.clean(songRaw, 160);
        if (song.length() == 0) {
            Now now = CandyNotificationListener.INSTANCE.isEnabled(c) ? activeNow(c) : null;
            if (now != null) {
                if (!(now.getTitle().length() == 0)) {
                    song = now.getArtist().length() > 0 ? now.getTitle() + " - " + now.getArtist() : now.getTitle();
                }
            }
            return BrainCore.INSTANCE.fail("Kaunsa gaana add karna hai? Naam bolo, ya pehle gaana chalao (ya 'Message reading' access ON karo).");
        }
        JSONArray list = BrainCore.INSTANCE.readArr(c, "music_favs");
        int length = list.length();
        for (int i = 0; i < length; i++) {
            if (StringsKt.equals(list.optString(i), song, true)) {
                return BrainCore.INSTANCE.ok("'" + song + "' pehle se favourite list me hai.");
            }
        }
        list.put(song);
        BrainCore.INSTANCE.writeArr(c, "music_favs", BrainCore.INSTANCE.tail(list, FAVS_MAX));
        return BrainCore.INSTANCE.ok("'" + song + "' favourite list me add kar diya (total " + Math.min(list.length(), FAVS_MAX) + ").");
    }

    private final ActionResult favoriteList(Context c) {
        JSONArray list = BrainCore.INSTANCE.readArr(c, "music_favs");
        if (list.length() == 0) {
            return BrainCore.INSTANCE.ok("Favourite list khaali hai. 'ye gaana favourite me daal do' bolo.");
        }
        StringBuilder sb = new StringBuilder();
        int length = list.length();
        for (int i = 0; i < length; i++) {
            sb.append(i + 1).append(". ").append(list.optString(i)).append('\n');
        }
        return BrainCore.INSTANCE.ok("Favourite gaane (" + list.length() + "):\n" + ((Object) sb) + "Chhote vakya me user ko batao.");
    }

    private final ActionResult favoriteRemove(Context c, String songRaw) {
        String q = BrainCore.INSTANCE.clean(songRaw, 160);
        if (q.length() == 0) {
            return BrainCore.INSTANCE.fail("Kaunsa gaana hatana hai? naam bolo.");
        }
        JSONArray list = BrainCore.INSTANCE.readArr(c, "music_favs");
        int idx = -1;
        int length = list.length();
        for (int i = 0; i < length; i++) {
            if (StringsKt.equals(list.optString(i), q, true)) {
                idx = i;
                break;
            }
        }
        if (idx < 0) {
            int length2 = list.length();
            for (int i2 = 0; i2 < length2; i2++) {
                String strOptString = list.optString(i2);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                if (StringsKt.contains((CharSequence) strOptString, (CharSequence) q, true)) {
                    idx = i2;
                    break;
                }
            }
        }
        if (idx < 0) {
            return BrainCore.INSTANCE.fail("'" + q + "' favourite list me nahi mila.");
        }
        String removed = list.optString(idx);
        JSONArray out = new JSONArray();
        int length3 = list.length();
        for (int i3 = 0; i3 < length3; i3++) {
            if (i3 != idx) {
                out.put(list.opt(i3));
            }
        }
        BrainCore.INSTANCE.writeArr(c, "music_favs", out);
        return BrainCore.INSTANCE.ok("'" + removed + "' favourite list se hata diya.");
    }

    private final ActionResult tasteSet(Context c, String moodRaw, String prefRaw) throws JSONException {
        String strClean = BrainCore.INSTANCE.clean(moodRaw, 40);
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String mood = strClean.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(mood, "toLowerCase(...)");
        if (mood.length() == 0) {
            return BrainCore.INSTANCE.fail("Mood ka naam chahiye (jaise focus, sleep, workout).");
        }
        JSONObject taste = readTaste(c);
        if (StringsKt.isBlank(prefRaw)) {
            taste.remove(mood);
            BrainCore.INSTANCE.writeObj(c, "music_taste", taste);
            return BrainCore.INSTANCE.ok("'" + mood + "' ki saved pasand hata di. Ab default use hoga.");
        }
        String pref = BrainCore.INSTANCE.clean(prefRaw, 120);
        if (taste.length() >= 30 && !taste.has(mood)) {
            return BrainCore.INSTANCE.fail("Taste list bhar gayi (30). Koi purana mood hatao.");
        }
        taste.put(mood, pref);
        BrainCore.INSTANCE.writeObj(c, "music_taste", taste);
        return BrainCore.INSTANCE.ok("'" + mood + "' ke liye pasand save: " + pref + ".");
    }

    private final JSONObject readTaste(Context c) {
        return BrainCore.INSTANCE.readObj(c, "music_taste");
    }

    private final ActionResult playForMood(final Context c, String moodRaw) throws JSONException {
        String strClean = BrainCore.INSTANCE.clean(moodRaw, 40);
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String mood = strClean.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(mood, "toLowerCase(...)");
        if (mood.length() == 0) {
            return BrainCore.INSTANCE.fail("Mood bolo (jaise focus, sleep, chill).");
        }
        String strOptString = readTaste(c).optString(mood);
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String saved = StringsKt.trim((CharSequence) strOptString).toString();
        String str = saved;
        if (str.length() == 0) {
            String str2 = DEFAULT_MOOD.get(mood);
            if (str2 == null) {
                str2 = mood + " music";
            }
            str = str2;
        }
        String query = str;
        final JSONObject args = new JSONObject().put("query", query).put(AssistantState.OWNER_APP, "");
        ActionResult r = (ActionResult) BrainCore.INSTANCE.asAgent(new Function0() { // from class: com.candy.assistant.BrainMedia$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BrainMedia.playForMood$lambda$3(c, args);
            }
        });
        String source = saved.length() > 0 ? "aapki saved pasand" : "default";
        return new ActionResult(r.getOk(), "'" + mood + "' mood ke liye (" + source + "): '" + query + "'. " + r.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActionResult playForMood$lambda$3(Context $c, JSONObject $args) {
        ActionExecutor actionExecutor = new ActionExecutor($c);
        Intrinsics.checkNotNull($args);
        return actionExecutor.execute("play_music", $args);
    }
}

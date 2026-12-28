package com.candy.assistant;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* JADX INFO: compiled from: LicenseManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u00016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0015\u001a\u00020\u0005H\u0002J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u0012J.\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00050\u001f2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0005H\u0002J&\u0010%\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00050\u001f2\u0006\u0010!\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u0005H\u0002J\u0012\u0010(\u001a\u0004\u0018\u00010\u00052\u0006\u0010)\u001a\u00020\u0005H\u0002J \u0010*\u001a\u00020+2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0005H\u0002J*\u0010.\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010/\u001a\u00020\u00052\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u001c01J0\u00102\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u00103\u001a\u00020\u00192\u0016\b\u0002\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001c\u0018\u000101J\u0010\u00104\u001a\u0004\u0018\u00010\u00052\u0006\u00105\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u001d\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/candy/assistant/LicenseManager;", "", "<init>", "()V", "PREFS", "", "RECHECK_MS", "", "http", "Lokhttp3/OkHttpClient;", "getHttp", "()Lokhttp3/OkHttpClient;", "http$delegate", "Lkotlin/Lazy;", "p", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "ctx", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "deviceId", "apiUrl", "savedKey", "safeNowSec", "isUnlocked", "", "statusLine", "clear", "", "UA", "post", "Lkotlin/Pair;", "", "url", "body", "Lokhttp3/FormBody;", "cookie", "get", "isJson", "t", "solveHostChallenge", "html", "call", "Lcom/candy/assistant/LicenseManager$Result;", "action", "key", "activate", "rawKey", "done", "Lkotlin/Function1;", "refreshAsync", "force", "normalizeKey", "raw", "Result", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class LicenseManager {
    private static final String PREFS = "mira_license";
    private static final long RECHECK_MS = 21600000;
    private static final String UA = "Mozilla/5.0 (Linux; Android 13; Candy) AppleWebKit/537.36 Chrome/120 Mobile Safari/537.36";
    public static final LicenseManager INSTANCE = new LicenseManager();

    /* JADX INFO: renamed from: http$delegate, reason: from kotlin metadata */
    private static final Lazy http = LazyKt.lazy(new Function0() { // from class: com.candy.assistant.LicenseManager$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LicenseManager.http_delegate$lambda$0();
        }
    });

    private LicenseManager() {
    }

    /* JADX INFO: compiled from: LicenseManager.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/candy/assistant/LicenseManager$Result;", "", "ok", "", "code", "", "message", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "getOk", "()Z", "getCode", "()Ljava/lang/String;", "getMessage", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Result {
        private final String code;
        private final String message;
        private final boolean ok;

        public Result(boolean ok, String code, String message) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(message, "message");
            this.ok = ok;
            this.code = code;
            this.message = message;
        }

        public final String getCode() {
            return this.code;
        }

        public final String getMessage() {
            return this.message;
        }

        public final boolean getOk() {
            return this.ok;
        }
    }

    private final OkHttpClient getHttp() {
        return (OkHttpClient) http.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient http_delegate$lambda$0() {
        return new OkHttpClient.Builder().connectTimeout(12L, TimeUnit.SECONDS).readTimeout(15L, TimeUnit.SECONDS).writeTimeout(15L, TimeUnit.SECONDS).build();
    }

    private final SharedPreferences p(Context ctx) {
        return ctx.getApplicationContext().getSharedPreferences(PREFS, 0);
    }

    public final String deviceId(Context ctx) throws NoSuchAlgorithmException {
        String aid;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            aid = Settings.Secure.getString(ctx.getContentResolver(), "android_id");
            if (aid == null) {
                aid = "";
            }
        } catch (Throwable th) {
            aid = "";
        }
        String packageName = ctx.getPackageName();
        String str = aid;
        if (StringsKt.isBlank(str)) {
            str = "noid";
        }
        String raw = "mira|" + packageName + "|" + ((Object) str);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = raw.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] d = messageDigest.digest(bytes);
        Intrinsics.checkNotNull(d);
        return StringsKt.take(ArraysKt.joinToString$default(d, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.candy.assistant.LicenseManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LicenseManager.deviceId$lambda$2(((Byte) obj).byteValue());
            }
        }, 30, (Object) null), 32);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence deviceId$lambda$2(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final String apiUrl() {
        String u = StringsKt.trim((CharSequence) LicenseConfig.API_URL).toString();
        if (!StringsKt.startsWith(u, "http", true)) {
            u = "https://" + u;
        }
        String u2 = new Regex("index\\.php$", RegexOption.IGNORE_CASE).replace(new Regex("^http://", RegexOption.IGNORE_CASE).replace(u, "https://"), "api.php");
        return !StringsKt.endsWith(u2, ".php", true) ? StringsKt.trimEnd(u2, '/') + "/api.php" : u2;
    }

    public final String savedKey(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        String string = p(ctx).getString("key", "");
        return string == null ? "" : string;
    }

    private final long safeNowSec(Context ctx) {
        SharedPreferences sp = p(ctx);
        long now = System.currentTimeMillis() / ((long) 1000);
        long seen = sp.getLong("seen", 0L);
        long eff = Math.max(now, seen);
        if (eff > seen) {
            sp.edit().putLong("seen", eff).apply();
        }
        return eff;
    }

    public final boolean isUnlocked(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return true;
    }

    public final String statusLine(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return "Sab features unlocked";
    }

    public final void clear(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        p(ctx).edit().clear().apply();
    }

    private final Pair<Integer, String> post(String url, FormBody body, String cookie) throws IOException {
        Request.Builder b = new Request.Builder().url(url).header("Accept", "application/json").header("User-Agent", UA);
        if (cookie != null) {
            b.header("Cookie", "__test=" + cookie);
        }
        Response responseExecute = getHttp().newCall(b.post(body).build()).execute();
        try {
            Response it = responseExecute;
            Integer numValueOf = Integer.valueOf(it.code());
            ResponseBody responseBodyBody = it.body();
            String strString = responseBodyBody != null ? responseBodyBody.string() : null;
            if (strString == null) {
                strString = "";
            }
            Pair<Integer, String> pair = new Pair<>(numValueOf, strString);
            CloseableKt.closeFinally(responseExecute, null);
            return pair;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(responseExecute, th);
                throw th2;
            }
        }
    }

    private final Pair<Integer, String> get(String url, String cookie) throws IOException {
        Request.Builder b = new Request.Builder().url(url).header("Accept", "application/json").header("User-Agent", UA);
        if (cookie != null) {
            b.header("Cookie", "__test=" + cookie);
        }
        Response responseExecute = getHttp().newCall(b.get().build()).execute();
        try {
            Response it = responseExecute;
            Integer numValueOf = Integer.valueOf(it.code());
            ResponseBody responseBodyBody = it.body();
            String strString = responseBodyBody != null ? responseBodyBody.string() : null;
            if (strString == null) {
                strString = "";
            }
            Pair<Integer, String> pair = new Pair<>(numValueOf, strString);
            CloseableKt.closeFinally(responseExecute, null);
            return pair;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(responseExecute, th);
                throw th2;
            }
        }
    }

    private final boolean isJson(String t) {
        return StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) t).toString(), "{", false, 2, (Object) null);
    }

    private final String solveHostChallenge(String html) {
        try {
            List v = SequencesKt.toList(SequencesKt.map(Regex.findAll$default(new Regex("toNumbers\\(\"([0-9a-fA-F]+)\"\\)"), html, 0, 2, null), new Function1() { // from class: com.candy.assistant.LicenseManager$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LicenseManager.solveHostChallenge$lambda$5((MatchResult) obj);
                }
            }));
            if (v.size() < 3) {
                return null;
            }
            Cipher c = Cipher.getInstance("AES/CBC/NoPadding");
            c.init(2, new SecretKeySpec(solveHostChallenge$hex((String) v.get(0)), "AES"), new IvParameterSpec(solveHostChallenge$hex((String) v.get(1))));
            byte[] bArrDoFinal = c.doFinal(solveHostChallenge$hex((String) v.get(2)));
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
            return ArraysKt.joinToString$default(bArrDoFinal, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.candy.assistant.LicenseManager$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LicenseManager.solveHostChallenge$lambda$6(((Byte) obj).byteValue());
                }
            }, 30, (Object) null);
        } catch (Exception e) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String solveHostChallenge$lambda$5(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupValues().get(1);
    }

    private static final byte[] solveHostChallenge$hex(String s) {
        int length = s.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            String strSubstring = s.substring(i2, i2 + 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            bArr[i] = (byte) Integer.parseInt(strSubstring, CharsKt.checkRadix(16));
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence solveHostChallenge$lambda$6(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0204  */
    /* JADX WARN: Code duplicated, block: B:56:0x0206  */
    /* JADX WARN: Code duplicated, block: B:60:0x0223 A[Catch: Exception -> 0x0334, TRY_ENTER, TryCatch #3 {Exception -> 0x0334, blocks: (B:10:0x0084, B:12:0x008a, B:14:0x00a7, B:19:0x00dc, B:21:0x00e5, B:26:0x0131, B:28:0x0156, B:32:0x0165, B:36:0x0187, B:40:0x01b1, B:42:0x01bd, B:43:0x01c7, B:49:0x01ea, B:52:0x01f7, B:57:0x0208, B:60:0x0223, B:71:0x02cf, B:61:0x027d, B:63:0x028b, B:64:0x02ac, B:66:0x02b4, B:68:0x02bc, B:70:0x02c4, B:73:0x02dd, B:44:0x01ce, B:46:0x01d7, B:13:0x0098, B:51:0x01ef), top: B:91:0x0084, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x027d A[Catch: Exception -> 0x0334, TryCatch #3 {Exception -> 0x0334, blocks: (B:10:0x0084, B:12:0x008a, B:14:0x00a7, B:19:0x00dc, B:21:0x00e5, B:26:0x0131, B:28:0x0156, B:32:0x0165, B:36:0x0187, B:40:0x01b1, B:42:0x01bd, B:43:0x01c7, B:49:0x01ea, B:52:0x01f7, B:57:0x0208, B:60:0x0223, B:71:0x02cf, B:61:0x027d, B:63:0x028b, B:64:0x02ac, B:66:0x02b4, B:68:0x02bc, B:70:0x02c4, B:73:0x02dd, B:44:0x01ce, B:46:0x01d7, B:13:0x0098, B:51:0x01ef), top: B:91:0x0084, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x028b A[Catch: Exception -> 0x0334, TryCatch #3 {Exception -> 0x0334, blocks: (B:10:0x0084, B:12:0x008a, B:14:0x00a7, B:19:0x00dc, B:21:0x00e5, B:26:0x0131, B:28:0x0156, B:32:0x0165, B:36:0x0187, B:40:0x01b1, B:42:0x01bd, B:43:0x01c7, B:49:0x01ea, B:52:0x01f7, B:57:0x0208, B:60:0x0223, B:71:0x02cf, B:61:0x027d, B:63:0x028b, B:64:0x02ac, B:66:0x02b4, B:68:0x02bc, B:70:0x02c4, B:73:0x02dd, B:44:0x01ce, B:46:0x01d7, B:13:0x0098, B:51:0x01ef), top: B:91:0x0084, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x02ac A[Catch: Exception -> 0x0334, TryCatch #3 {Exception -> 0x0334, blocks: (B:10:0x0084, B:12:0x008a, B:14:0x00a7, B:19:0x00dc, B:21:0x00e5, B:26:0x0131, B:28:0x0156, B:32:0x0165, B:36:0x0187, B:40:0x01b1, B:42:0x01bd, B:43:0x01c7, B:49:0x01ea, B:52:0x01f7, B:57:0x0208, B:60:0x0223, B:71:0x02cf, B:61:0x027d, B:63:0x028b, B:64:0x02ac, B:66:0x02b4, B:68:0x02bc, B:70:0x02c4, B:73:0x02dd, B:44:0x01ce, B:46:0x01d7, B:13:0x0098, B:51:0x01ef), top: B:91:0x0084, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x02b4 A[Catch: Exception -> 0x0334, TryCatch #3 {Exception -> 0x0334, blocks: (B:10:0x0084, B:12:0x008a, B:14:0x00a7, B:19:0x00dc, B:21:0x00e5, B:26:0x0131, B:28:0x0156, B:32:0x0165, B:36:0x0187, B:40:0x01b1, B:42:0x01bd, B:43:0x01c7, B:49:0x01ea, B:52:0x01f7, B:57:0x0208, B:60:0x0223, B:71:0x02cf, B:61:0x027d, B:63:0x028b, B:64:0x02ac, B:66:0x02b4, B:68:0x02bc, B:70:0x02c4, B:73:0x02dd, B:44:0x01ce, B:46:0x01d7, B:13:0x0098, B:51:0x01ef), top: B:91:0x0084, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x02c4 A[Catch: Exception -> 0x0334, TryCatch #3 {Exception -> 0x0334, blocks: (B:10:0x0084, B:12:0x008a, B:14:0x00a7, B:19:0x00dc, B:21:0x00e5, B:26:0x0131, B:28:0x0156, B:32:0x0165, B:36:0x0187, B:40:0x01b1, B:42:0x01bd, B:43:0x01c7, B:49:0x01ea, B:52:0x01f7, B:57:0x0208, B:60:0x0223, B:71:0x02cf, B:61:0x027d, B:63:0x028b, B:64:0x02ac, B:66:0x02b4, B:68:0x02bc, B:70:0x02c4, B:73:0x02dd, B:44:0x01ce, B:46:0x01d7, B:13:0x0098, B:51:0x01ef), top: B:91:0x0084, inners: #0 }] */
    /* JADX WARN: Multi-variable type inference failed */
    private final Result call(Context ctx, String action, String key) {
        String str;
        String str2;
        String strSolveHostChallenge;
        int i;
        LicenseManager licenseManager;
        JSONObject jSONObject;
        boolean zOptBoolean;
        String str3;
        String strOptString;
        SharedPreferences sharedPreferencesP;
        Pair<Integer, String> pair;
        int iIntValue;
        try {
            FormBody formBodyBuild = new FormBody.Builder(null, 1, 0 == true ? 1 : 0).add("action", action).add("key", key).add("device", deviceId(ctx)).build();
            Pair<Integer, String> pairPost = post(apiUrl(), formBodyBuild, null);
            int iIntValue2 = pairPost.component1().intValue();
            String strComponent2 = pairPost.component2();
            if (!isJson(strComponent2)) {
                try {
                    strSolveHostChallenge = solveHostChallenge(strComponent2);
                    if (strSolveHostChallenge != null) {
                        String strApiUrl = apiUrl();
                        str2 = "net";
                        try {
                            Pair<Integer, String> pairPost2 = post((StringsKt.contains$default((CharSequence) strApiUrl, (CharSequence) "?", false, 2, (Object) null) ? new StringBuilder().append(strApiUrl).append("&i=1") : new StringBuilder().append(strApiUrl).append("?i=1")).toString(), formBodyBuild, strSolveHostChallenge);
                            iIntValue2 = pairPost2.getFirst().intValue();
                            strComponent2 = pairPost2.getSecond();
                        } catch (Exception e) {
                            str = str2;
                            return new Result(false, str, "Internet / server se connect nahi ho paya. Net check karke dobara try karo.");
                        }
                    } else {
                        str2 = "net";
                    }
                } catch (Exception e2) {
                    str2 = "net";
                    str = str2;
                    return new Result(false, str, "Internet / server se connect nahi ho paya. Net check karke dobara try karo.");
                }
            } else {
                str2 = "net";
                strSolveHostChallenge = null;
            }
            try {
                if (!isJson(strComponent2)) {
                    String str4 = "action=" + action + "&key=" + key + "&device=" + deviceId(ctx);
                    Pair<Integer, String> pair2 = get(apiUrl() + (StringsKt.contains$default((CharSequence) apiUrl(), (CharSequence) "?", false, 2, (Object) null) ? "&" : "?") + str4, strSolveHostChallenge);
                    if (!isJson(pair2.getSecond())) {
                        String strSolveHostChallenge2 = solveHostChallenge(pair2.getSecond());
                        if (strSolveHostChallenge2 == null) {
                            strSolveHostChallenge2 = strSolveHostChallenge;
                        }
                        if (strSolveHostChallenge2 != null) {
                            pair = get(apiUrl() + (StringsKt.contains$default((CharSequence) apiUrl(), (CharSequence) "?", false, 2, (Object) null) ? "&" : "?") + str4 + "&i=1", strSolveHostChallenge2);
                        }
                        if (!isJson(pair.getSecond()) || StringsKt.isBlank(strComponent2)) {
                            iIntValue = pair.getFirst().intValue();
                            i = iIntValue;
                            strComponent2 = pair.getSecond();
                        }
                        licenseManager = this;
                        jSONObject = new JSONObject(strComponent2);
                        zOptBoolean = jSONObject.optBoolean("ok", false);
                        if (zOptBoolean) {
                            str3 = "active";
                        } else {
                            str3 = "error";
                        }
                        strOptString = jSONObject.optString("code", str3);
                        String strOptString2 = jSONObject.optString("message", "");
                        sharedPreferencesP = licenseManager.p(ctx);
                        if (zOptBoolean) {
                            sharedPreferencesP.edit().putString("key", key).putBoolean("active", true).putString("plan", jSONObject.optString("plan")).putString("plan_label", jSONObject.optString("plan_label", "Premium")).putBoolean("lifetime", jSONObject.optBoolean("lifetime", false)).putLong("expires", jSONObject.optLong("expires", 0L)).putLong("checked", System.currentTimeMillis()).putLong("seen", Math.max(sharedPreferencesP.getLong("seen", 0L), jSONObject.optLong("server_time", 0L))).apply();
                        } else if (Intrinsics.areEqual(strOptString, "expired")) {
                            sharedPreferencesP.edit().putString("key", key).putBoolean("active", false).putString("plan_label", jSONObject.optString("plan_label", "")).putLong("checked", System.currentTimeMillis()).apply();
                        } else if (Intrinsics.areEqual(strOptString, "invalid") || Intrinsics.areEqual(strOptString, "revoked") || Intrinsics.areEqual(strOptString, "other_device")) {
                            sharedPreferencesP.edit().clear().apply();
                        }
                        Intrinsics.checkNotNull(strOptString);
                        Intrinsics.checkNotNull(strOptString2);
                        return new Result(zOptBoolean, strOptString, strOptString2);
                    }
                    pair = pair2;
                    if (!isJson(pair.getSecond())) {
                        iIntValue = pair.getFirst().intValue();
                    }
                    i = iIntValue;
                    strComponent2 = pair.getSecond();
                    licenseManager = this;
                    jSONObject = new JSONObject(strComponent2);
                    zOptBoolean = jSONObject.optBoolean("ok", false);
                    if (zOptBoolean) {
                        str3 = "active";
                    } else {
                        str3 = "error";
                    }
                    strOptString = jSONObject.optString("code", str3);
                    String strOptString3 = jSONObject.optString("message", "");
                    sharedPreferencesP = licenseManager.p(ctx);
                    if (zOptBoolean) {
                        sharedPreferencesP.edit().putString("key", key).putBoolean("active", true).putString("plan", jSONObject.optString("plan")).putString("plan_label", jSONObject.optString("plan_label", "Premium")).putBoolean("lifetime", jSONObject.optBoolean("lifetime", false)).putLong("expires", jSONObject.optLong("expires", 0L)).putLong("checked", System.currentTimeMillis()).putLong("seen", Math.max(sharedPreferencesP.getLong("seen", 0L), jSONObject.optLong("server_time", 0L))).apply();
                    } else if (Intrinsics.areEqual(strOptString, "expired")) {
                        sharedPreferencesP.edit().putString("key", key).putBoolean("active", false).putString("plan_label", jSONObject.optString("plan_label", "")).putLong("checked", System.currentTimeMillis()).apply();
                    } else if (Intrinsics.areEqual(strOptString, "invalid")) {
                        sharedPreferencesP.edit().clear().apply();
                    } else {
                        sharedPreferencesP.edit().clear().apply();
                    }
                    Intrinsics.checkNotNull(strOptString);
                    Intrinsics.checkNotNull(strOptString3);
                    return new Result(zOptBoolean, strOptString, strOptString3);
                }
                jSONObject = new JSONObject(strComponent2);
                zOptBoolean = jSONObject.optBoolean("ok", false);
                if (zOptBoolean) {
                    str3 = "active";
                } else {
                    str3 = "error";
                }
                strOptString = jSONObject.optString("code", str3);
                String strOptString4 = jSONObject.optString("message", "");
                sharedPreferencesP = licenseManager.p(ctx);
                if (zOptBoolean) {
                    sharedPreferencesP.edit().putString("key", key).putBoolean("active", true).putString("plan", jSONObject.optString("plan")).putString("plan_label", jSONObject.optString("plan_label", "Premium")).putBoolean("lifetime", jSONObject.optBoolean("lifetime", false)).putLong("expires", jSONObject.optLong("expires", 0L)).putLong("checked", System.currentTimeMillis()).putLong("seen", Math.max(sharedPreferencesP.getLong("seen", 0L), jSONObject.optLong("server_time", 0L))).apply();
                } else if (Intrinsics.areEqual(strOptString, "expired")) {
                    sharedPreferencesP.edit().putString("key", key).putBoolean("active", false).putString("plan_label", jSONObject.optString("plan_label", "")).putLong("checked", System.currentTimeMillis()).apply();
                } else if (Intrinsics.areEqual(strOptString, "invalid")) {
                    sharedPreferencesP.edit().clear().apply();
                } else {
                    sharedPreferencesP.edit().clear().apply();
                }
                Intrinsics.checkNotNull(strOptString);
                Intrinsics.checkNotNull(strOptString4);
                return new Result(zOptBoolean, strOptString, strOptString4);
            } catch (Exception e3) {
                str = str2;
                try {
                    return new Result(false, str, "Server se sahi jawab nahi mila (HTTP " + i + ") @ " + licenseManager.apiUrl() + " • " + new Regex("\\s+").replace(StringsKt.take(strComponent2, 300), " "));
                } catch (Exception e4) {
                    return new Result(false, str, "Internet / server se connect nahi ho paya. Net check karke dobara try karo.");
                }
            }
            i = iIntValue2;
            licenseManager = this;
        } catch (Exception e5) {
            str = "net";
        }
    }

    public final void activate(Context ctx, String rawKey, final Function1<? super Result, Unit> done) throws IOException {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(rawKey, "rawKey");
        Intrinsics.checkNotNullParameter(done, "done");
        final Context app = ctx.getApplicationContext();
        final String key = normalizeKey(rawKey);
        if (key == null) {
            done.invoke(new Result(false, "invalid", "Key ka format galat hai. Example: CANDY-ABCD-EFGH-JKLM"));
        } else {
            new Thread(new Runnable() { // from class: com.candy.assistant.LicenseManager$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    LicenseManager.activate$lambda$9(done, app, key);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void activate$lambda$9(Function1 $done, Context $app, String $key) {
        LicenseManager licenseManager = INSTANCE;
        Intrinsics.checkNotNull($app);
        $done.invoke(licenseManager.call($app, "activate", $key));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void refreshAsync$default(LicenseManager licenseManager, Context context, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        licenseManager.refreshAsync(context, z, function1);
    }

    public final void refreshAsync(Context ctx, boolean force, Function1<? super Boolean, Unit> done) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (done != null) {
            done.invoke(true);
        }
    }

    public final String normalizeKey(String raw) throws IOException {
        Intrinsics.checkNotNullParameter(raw, "raw");
        CharSequence $this$filter$iv = raw.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue($this$filter$iv, "toUpperCase(...)");
        CharSequence $this$filterTo$iv$iv = $this$filter$iv;
        Appendable destination$iv$iv = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (Character.isLetterOrDigit(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String string = ((StringBuilder) destination$iv$iv).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String k = string;
        if (k.length() == 16 && StringsKt.startsWith$default(k, "CANDY", false, 2, (Object) null)) {
            String strSubstring = k.substring(4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            k = strSubstring;
        }
        if (k.length() != 12) {
            return null;
        }
        String strSubstring2 = k.substring(0, 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String strSubstring3 = k.substring(4, 8);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        String strSubstring4 = k.substring(8, 12);
        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
        return "CANDY-" + strSubstring2 + "-" + strSubstring3 + "-" + strSubstring4;
    }
}

package com.candy.assistant;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http2.Http2;

/* JADX INFO: compiled from: SocialAnalyzer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0007H\u0002J\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007J\u0018\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007J\u0018\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007H\u0002J\u0010\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0002J\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0002J\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007H\u0002J\u0018\u0010 \u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\nH\u0002J\u0010\u0010\"\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H\u0002J\u0012\u0010#\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0018\u001a\u00020\u0007H\u0002J\u0010\u0010$\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H\u0002J\u0010\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006'"}, d2 = {"Lcom/candy/assistant/SocialAnalyzer;", "", "<init>", "()V", "client", "Lokhttp3/OkHttpClient;", "BROWSER_UA", "", "PREVIEW_UA", "MAX_BYTES", "", "PLATFORMS", "", "getPLATFORMS", "()Ljava/util/List;", "savedLink", "context", "Landroid/content/Context;", "platform", "normalize", "rawIn", "analyze", "only", "fetch", "url", "ua", "decode", "s", "stripTags", "meta", "html", "prop", "clip", "n", "ogPreview", "telegramName", "telegram", "youtube", "urlIn", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class SocialAnalyzer {
    private static final String BROWSER_UA = "Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0 Mobile Safari/537.36";
    private static final int MAX_BYTES = 1800000;
    private static final String PREVIEW_UA = "facebookexternalhit/1.1 (+http://www.facebook.com/externalhit_uatext.php)";
    public static final SocialAnalyzer INSTANCE = new SocialAnalyzer();
    private static final OkHttpClient client = new OkHttpClient.Builder().callTimeout(20, TimeUnit.SECONDS).followRedirects(true).build();
    private static final List<String> PLATFORMS = CollectionsKt.listOf(new String[]{"youtube", "telegram", "facebook", "instagram"});

    private SocialAnalyzer() {
    }

    public final List<String> getPLATFORMS() {
        return PLATFORMS;
    }

    private final String savedLink(Context context, String platform) {
        String string = context.getSharedPreferences("mira_settings", 0).getString("social_" + platform, "");
        return StringsKt.trim((CharSequence) (string != null ? string : "")).toString();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String normalize(String platform, String rawIn) {
        boolean z;
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(rawIn, "rawIn");
        String raw = StringsKt.trim((CharSequence) rawIn).toString();
        if (!(raw.length() == 0)) {
            String $this$any$iv = raw;
            int i = 0;
            while (true) {
                if (i >= $this$any$iv.length()) {
                    z = false;
                    break;
                }
                char element$iv = $this$any$iv.charAt(i);
                if (CharsKt.isWhitespace(element$iv)) {
                    z = true;
                    break;
                }
                i++;
            }
            if (!z) {
                if (StringsKt.startsWith(raw, "http://", true) || StringsKt.startsWith(raw, "https://", true)) {
                    return raw;
                }
                if (!KtCompat.startsWith$default(raw, "@", false, 2, (Object) null)) {
                    return "https://" + raw;
                }
                String h = StringsKt.removePrefix(raw, (CharSequence) "@");
                if (h.length() == 0) {
                    return null;
                }
                switch (platform.hashCode()) {
                    case -1360467711:
                        if (platform.equals("telegram")) {
                            return "https://t.me/" + h;
                        }
                        return null;
                    case -991745245:
                        if (platform.equals("youtube")) {
                            return "https://www.youtube.com/@" + h;
                        }
                        return null;
                    case 28903346:
                        if (platform.equals("instagram")) {
                            return "https://www.instagram.com/" + h;
                        }
                        return null;
                    case 497130182:
                        if (platform.equals("facebook")) {
                            return "https://www.facebook.com/" + h;
                        }
                        return null;
                    default:
                        return null;
                }
            }
        }
        return null;
    }

    public final String analyze(Context context, String only) {
        List<String> listListOf;
        String text;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!LicenseManager.INSTANCE.isUnlocked(context)) {
            return LicenseConfig.LOCKED_NOTICE;
        }
        String str = only;
        if ((str == null || StringsKt.isBlank(str)) || StringsKt.equals(only, "all", true)) {
            listListOf = PLATFORMS;
        } else {
            String lowerCase = StringsKt.trim((CharSequence) only).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            listListOf = CollectionsKt.listOf(lowerCase);
        }
        StringBuilder out = new StringBuilder();
        boolean any = false;
        for (String p : listListOf) {
            if (PLATFORMS.contains(p)) {
                String raw = savedLink(context, p);
                if (!(raw.length() == 0)) {
                    any = true;
                    String url = normalize(p, raw);
                    StringBuilder sbAppend = out.append("● ");
                    String upperCase = p.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    sbAppend.append(upperCase).append("  (").append(raw).append(")\n");
                    if (url == null) {
                        out.append("  Link sahi nahi hai (space ya galat format).\n\n");
                    } else {
                        try {
                            if (Intrinsics.areEqual(p, "youtube")) {
                                text = youtube(url);
                            } else {
                                text = Intrinsics.areEqual(p, "telegram") ? telegram(url) : ogPreview(url);
                            }
                        } catch (Exception e) {
                            String message = e.getMessage();
                            if (message == null) {
                                message = e.getClass().getSimpleName();
                            }
                            text = "Page load nahi hua: " + message + ". Internet ya link check karo.";
                        }
                        out.append(StringsKt.prependIndent(StringsKt.trim((CharSequence) text).toString(), "  ")).append("\n\n");
                    }
                }
            } else {
                out.append("• " + p + ": ye platform supported nahi hai\n\n");
            }
        }
        if (!any) {
            return "Koi saved link nahi mila. Creator Hub me YouTube / Telegram / Facebook / Instagram link save karo.";
        }
        out.append("Note: ye sirf public page se padha gaya hai (login ya official API ke bina). Jo number page me nahi dikha wo yahan nahi hai.");
        String string = out.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.trim((CharSequence) string).toString();
    }

    private final String fetch(String url, String ua) throws IOException {
        InputStream stream;
        int n;
        Request req = new Request.Builder().url(url).header("User-Agent", ua).header("Accept-Language", "en-US,en;q=0.9").header("Cookie", "CONSENT=YES+1; SOCS=CAI").build();
        Response responseExecute = client.newCall(req).execute();
        try {
            Response resp = responseExecute;
            if (!resp.isSuccessful()) {
                throw new RuntimeException("HTTP " + resp.code());
            }
            ResponseBody responseBodyBody = resp.body();
            if (responseBodyBody != null && (stream = responseBodyBody.byteStream()) != null) {
                ByteArrayOutputStream buf = new ByteArrayOutputStream();
                byte[] chunk = new byte[Http2.INITIAL_MAX_FRAME_SIZE];
                while (buf.size() < MAX_BYTES && (n = stream.read(chunk)) >= 0) {
                    buf.write(chunk, 0, n);
                }
                String string = buf.toString("UTF-8");
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                CloseableKt.closeFinally(responseExecute, null);
                return string;
            }
            CloseableKt.closeFinally(responseExecute, null);
            return "";
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(responseExecute, th);
                throw th2;
            }
        }
    }

    private final String decode(String s) {
        String t = new Regex("\\\\u([0-9a-fA-F]{4})").replace(s, new Function1() { // from class: com.candy.assistant.SocialAnalyzer$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SocialAnalyzer.decode$lambda$2((MatchResult) obj);
            }
        });
        String t2 = new Regex("&#(\\d+);").replace(KtCompat.replace$default(KtCompat.replace$default(KtCompat.replace$default(KtCompat.replace$default(KtCompat.replace$default(KtCompat.replace$default(KtCompat.replace$default(KtCompat.replace$default(KtCompat.replace$default(KtCompat.replace$default(KtCompat.replace$default(t, "\\n", " ", false, 4, (Object) null), "\\\"", "\"", false, 4, (Object) null), "\\/", "/", false, 4, (Object) null), "\\\\", "\\", false, 4, (Object) null), "&amp;", "&", false, 4, (Object) null), "&quot;", "\"", false, 4, (Object) null), "&#39;", "'", false, 4, (Object) null), "&#x27;", "'", false, 4, (Object) null), "&lt;", "<", false, 4, (Object) null), "&gt;", ">", false, 4, (Object) null), "&nbsp;", " ", false, 4, (Object) null), new Function1() { // from class: com.candy.assistant.SocialAnalyzer$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SocialAnalyzer.decode$lambda$3((MatchResult) obj);
            }
        });
        return StringsKt.trim((CharSequence) new Regex("\\s+").replace(t2, " ")).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence decode$lambda$2(MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return String.valueOf((char) Integer.parseInt(m.getGroupValues().get(1), CharsKt.checkRadix(16)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence decode$lambda$3(MatchResult m) {
        String string;
        Intrinsics.checkNotNullParameter(m, "m");
        Integer intOrNull = StringsKt.toIntOrNull(m.getGroupValues().get(1));
        if (intOrNull == null || (string = Character.valueOf((char) intOrNull.intValue()).toString()) == null) {
            string = "";
        }
        return string;
    }

    private final String stripTags(String s) {
        return decode(new Regex("<[^>]+>").replace(new Regex("<br\\s*/?>", RegexOption.IGNORE_CASE).replace(s, " "), " "));
    }

    private final String meta(String html, String prop) {
        List<String> groupValues;
        String it;
        String it2;
        MatchResult a = KtCompat.find$default(new Regex("<meta[^>]+(?:property|name)=[\"']" + prop + "[\"'][^>]*content=[\"']([^\"']*)[\"']", RegexOption.IGNORE_CASE), html, 0, 2, null);
        MatchResult b = KtCompat.find$default(new Regex("<meta[^>]+content=[\"']([^\"']*)[\"'][^>]*(?:property|name)=[\"']" + prop + "[\"']", RegexOption.IGNORE_CASE), html, 0, 2, null);
        MatchResult matchResult = a == null ? b : a;
        if (matchResult == null || (groupValues = matchResult.getGroupValues()) == null || (it = groupValues.get(1)) == null || (it2 = INSTANCE.decode(it)) == null || StringsKt.isBlank(it2)) {
            return null;
        }
        return it2;
    }

    private final String clip(String s, int n) {
        if (s.length() <= n) {
            return s;
        }
        return StringsKt.take(s, n - 1) + "…";
    }

    private final String ogPreview(String url) throws IOException {
        String html = fetch(url, PREVIEW_UA);
        String title = meta(html, "og:title");
        String desc = meta(html, "og:description");
        if (desc == null) {
            desc = meta(html, "description");
        }
        if (title == null && desc == null) {
            return "Public preview nahi mila (page login maang raha hai ya profile private hai).";
        }
        StringBuilder sb = new StringBuilder();
        if (title != null) {
            sb.append("Naam/Title: ").append(clip(title, 120)).append('\n');
        }
        if (desc != null) {
            sb.append("Description: ").append(clip(desc, WhiteboardState.MAX_OPS)).append('\n');
        }
        if ((title != null && StringsKt.contains((CharSequence) title, (CharSequence) "log in", true)) || (title != null && StringsKt.contains((CharSequence) title, (CharSequence) "login", true))) {
            sb.append("(Ye login page ka title lag raha hai: asli profile data public nahi hai.)\n");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String telegramName(String url) {
        List<String> groupValues;
        String name;
        MatchResult m = KtCompat.find$default(new Regex("(?:t\\.me|telegram\\.me|telegram\\.dog)/(?:s/)?([A-Za-z0-9_]{4,})", RegexOption.IGNORE_CASE), url, 0, 2, null);
        if (m == null || (groupValues = m.getGroupValues()) == null || (name = groupValues.get(1)) == null || StringsKt.equals(name, "joinchat", true) || StringsKt.equals(name, "addstickers", true)) {
            return null;
        }
        return name;
    }

    private final String telegram(String url) throws IOException {
        String name = telegramName(url);
        if (name != null) {
            String html = fetch("https://t.me/s/" + name, BROWSER_UA);
            if (!KtCompat.contains$default((CharSequence) html, (CharSequence) "tgme_channel_info", false, 2, (Object) null) && !KtCompat.contains$default((CharSequence) html, (CharSequence) "tgme_widget_message", false, 2, (Object) null)) {
                String t = meta(html, "og:title");
                String d = meta(html, "og:description");
                StringBuilder $this$telegram_u24lambda_u246 = new StringBuilder();
                $this$telegram_u24lambda_u246.append("Is link ka public channel preview nahi mila (profile/bot ya private channel ho sakta hai).\n");
                if (t != null) {
                    $this$telegram_u24lambda_u246.append("Title: ").append(INSTANCE.clip(t, 100)).append('\n');
                }
                if (d != null) {
                    $this$telegram_u24lambda_u246.append("Description: ").append(INSTANCE.clip(d, 300)).append('\n');
                }
                String string = $this$telegram_u24lambda_u246.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
            StringBuilder sb = new StringBuilder();
            MatchResult it = KtCompat.find$default(new Regex("tgme_channel_info_header_title[^>]*>(.*?)</div>", RegexOption.DOT_MATCHES_ALL), html, 0, 2, null);
            if (it != null) {
                sb.append("Channel: ").append(INSTANCE.clip(INSTANCE.stripTags(it.getGroupValues().get(1)), 100)).append('\n');
            }
            Sequence $this$forEach$iv = KtCompat.findAll$default(new Regex("tgme_channel_info_counter\"?>\\s*<span class=\"counter_value\">(.*?)</span>\\s*<span class=\"counter_type\">(.*?)</span>", RegexOption.DOT_MATCHES_ALL), html, 0, 2, null);
            for (Object element$iv : kotlin.sequences.SequencesKt.asIterable($this$forEach$iv)) {
                MatchResult it2 = (MatchResult) element$iv;
                sb.append(INSTANCE.stripTags(it2.getGroupValues().get(2))).append(": ").append(INSTANCE.stripTags(it2.getGroupValues().get(1))).append('\n');
            }
            MatchResult it3 = KtCompat.find$default(new Regex("tgme_channel_info_description[^>]*>(.*?)</div>", RegexOption.DOT_MATCHES_ALL), html, 0, 2, null);
            if (it3 != null) {
                sb.append("Description: ").append(INSTANCE.clip(INSTANCE.stripTags(it3.getGroupValues().get(1)), 300)).append('\n');
            }
            List posts = CollectionsKt.takeLast(SequencesKt.toList(SequencesKt.filter(SequencesKt.map(KtCompat.findAll$default(new Regex("tgme_widget_message_text[^>]*>(.*?)</div>", RegexOption.DOT_MATCHES_ALL), html, 0, 2, null), new Function1() { // from class: com.candy.assistant.SocialAnalyzer$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SocialAnalyzer.telegram$lambda$10((MatchResult) obj);
                }
            }), new Function1() { // from class: com.candy.assistant.SocialAnalyzer$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SocialAnalyzer.telegram$lambda$11((String) obj));
                }
            })), 5);
            List views = CollectionsKt.takeLast(SequencesKt.toList(SequencesKt.map(KtCompat.findAll$default(new Regex("tgme_widget_message_views\">([^<]+)<"), html, 0, 2, null), new Function1() { // from class: com.candy.assistant.SocialAnalyzer$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SocialAnalyzer.telegram$lambda$12((MatchResult) obj);
                }
            })), 5);
            if (!posts.isEmpty()) {
                sb.append("Recent posts (latest last):\n");
                List $this$forEachIndexed$iv = posts;
                int index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String p = (String) item$iv;
                    String v = (String) CollectionsKt.getOrNull(views, (views.size() - posts.size()) + index$iv);
                    String name2 = name;
                    String html2 = html;
                    sb.append("- ").append(INSTANCE.clip(p, 160)).append(v != null ? "  [views: " + v + "]" : "").append('\n');
                    index$iv = index$iv2;
                    name = name2;
                    html = html2;
                }
            }
            String string2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return string2;
        }
        return "Ye Telegram link public channel/profile ka nahi lag raha (invite link private hota hai, analyse nahi ho sakta).";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String telegram$lambda$10(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.stripTags(it.getGroupValues().get(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean telegram$lambda$11(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !StringsKt.isBlank(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String telegram$lambda$12(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupValues().get(1);
    }

    private final String youtube(String urlIn) throws IOException {
        ArrayList list;
        boolean z;
        List<String> groupValues;
        String it;
        List<String> groupValues2;
        String it2;
        List<String> groupValues3;
        String it3;
        List<String> groupValues4;
        List<String> groupValues5;
        String base = StringsKt.removeSuffix(StringsKt.removeSuffix(StringsKt.removeSuffix(StringsKt.trimEnd(KtCompat.substringBefore$default(urlIn, '?', (String) null, 2, (Object) null), '/'), (CharSequence) "/videos"), (CharSequence) "/featured"), (CharSequence) "/about");
        String home = fetch(base, BROWSER_UA);
        String title = meta(home, "og:title");
        String desc = meta(home, "og:description");
        MatchResult matchResultFind$default = KtCompat.find$default(new Regex("\"([0-9][0-9.,]*\\s?[KMBkmb]?)\\s+subscribers?\""), home, 0, 2, null);
        String subs = (matchResultFind$default == null || (groupValues5 = matchResultFind$default.getGroupValues()) == null) ? null : groupValues5.get(1);
        MatchResult matchResultFind$default2 = KtCompat.find$default(new Regex("\"([0-9][0-9,]*)\\s+videos?\""), home, 0, 2, null);
        String vids = (matchResultFind$default2 == null || (groupValues4 = matchResultFind$default2.getGroupValues()) == null) ? null : groupValues4.get(1);
        if (title == null && subs == null) {
            return "YouTube channel page padha nahi ja saka (link galat ho sakta hai ya YouTube ne page block kiya).";
        }
        StringBuilder sb = new StringBuilder();
        if (title != null) {
            sb.append("Channel: ").append(clip(title, 100)).append('\n');
        }
        if (subs != null) {
            sb.append("Subscribers: ").append(subs).append('\n');
        }
        if (vids != null) {
            sb.append("Total videos: ").append(vids).append('\n');
        }
        if (desc != null) {
            sb.append("Description: ").append(clip(desc, 300)).append('\n');
        }
        try {
            String vp = fetch(base + "/videos", BROWSER_UA);
            ArrayList items = new ArrayList();
            Sequence $this$forEach$iv = KtCompat.findAll$default(new Regex("\"videoRenderer\":\\{\"videoId\":\"([A-Za-z0-9_-]{11})\""), vp, 0, 2, null);
            int $i$f$forEach = 0;
            for (Object element$iv : kotlin.sequences.SequencesKt.asIterable($this$forEach$iv)) {
                MatchResult m = (MatchResult) element$iv;
                if (items.size() < 8) {
                    String chunk = vp.substring(m.getRange().getFirst(), Math.min(vp.length(), m.getRange().getFirst() + 2500));
                    Intrinsics.checkNotNullExpressionValue(chunk, "substring(...)");
                    MatchResult matchResultFind$default3 = KtCompat.find$default(new Regex("\"title\":\\{\"runs\":\\[\\{\"text\":\"(.*?)\"\\}"), chunk, 0, 2, null);
                    String t = (matchResultFind$default3 == null || (groupValues3 = matchResultFind$default3.getGroupValues()) == null || (it3 = groupValues3.get(1)) == null) ? null : INSTANCE.decode(it3);
                    MatchResult matchResultFind$default4 = KtCompat.find$default(new Regex("\"viewCountText\":\\{\"simpleText\":\"(.*?)\""), chunk, 0, 2, null);
                    String v = (matchResultFind$default4 == null || (groupValues2 = matchResultFind$default4.getGroupValues()) == null || (it2 = groupValues2.get(1)) == null) ? null : INSTANCE.decode(it2);
                    MatchResult matchResultFind$default5 = KtCompat.find$default(new Regex("\"publishedTimeText\":\\{\"simpleText\":\"(.*?)\""), chunk, 0, 2, null);
                    String d = (matchResultFind$default5 == null || (groupValues = matchResultFind$default5.getGroupValues()) == null || (it = groupValues.get(1)) == null) ? null : INSTANCE.decode(it);
                    if (t != null) {
                        ArrayList arrayList = items;
                        String strClip = INSTANCE.clip(t, 90);
                        z = false;
                        String it4 = KtCompat.joinToString$default(CollectionsKt.listOfNotNull(new String[]{v, d}), null, " [", "]", 0, null, null, 57, null);
                        if (v == null && d == null) {
                            it4 = "";
                        }
                        arrayList.add("- " + strClip + ((Object) it4));
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                vp = vp;
                $this$forEach$iv = $this$forEach$iv;
                $i$f$forEach = $i$f$forEach;
            }
            list = (List) items;
        } catch (Exception e) {
            list = CollectionsKt.emptyList();
        }
        if (((Collection) list).isEmpty()) {
            sb.append("(Recent videos ki list page se nahi mili.)\n");
        } else {
            sb.append("Recent videos:\n");
            for (Object element$iv2 : list) {
                sb.append((String) element$iv2).append('\n');
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}

package com.candy.assistant;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import okhttp3.FormBody;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PublishTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u0000 62\u00020\u0001:\u000267B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\fH\u0002J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0013H\u0002J\u0010\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\fH\u0002J\u0018\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\fH\u0002J\u001c\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\f0\u001e2\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0016H\u0002J \u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\f2\u0006\u0010'\u001a\u00020\f2\u0006\u0010(\u001a\u00020\fH\u0002J\u0018\u0010)\u001a\u00020\n2\u0006\u0010&\u001a\u00020\f2\u0006\u0010'\u001a\u00020\fH\u0002J\u0018\u0010*\u001a\u00020\n2\u0006\u0010'\u001a\u00020\f2\u0006\u0010+\u001a\u00020\fH\u0002J\u0010\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\fH\u0002J\b\u0010/\u001a\u00020\nH\u0002J\u0016\u00100\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\f0\u001eH\u0002J(\u00101\u001a\u00020\n2\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\f2\u0006\u00104\u001a\u00020\f2\u0006\u00105\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u00068"}, d2 = {"Lcom/candy/assistant/PublishTools;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", AssistantState.OWNER_APP, "getApp", "()Landroid/content/Context;", "ok", "Lcom/candy/assistant/ActionResult;", "m", "", "fail", "execute", "name", "args", "Lorg/json/JSONObject;", "isVideo", "", "t", "pick", "Lcom/candy/assistant/PublishTools$Picked;", "video", "jsonOf", "body", "graphError", "j", "raw", "send", "Lkotlin/Pair;", "", "req", "Lokhttp3/Request;", "fileBody", "Lokhttp3/RequestBody;", "p", "telegramSend", "textRaw", "typeRaw", "chatOverride", "facebookPost", "instagramPost", "captionRaw", "toast", "", "msg", "youtubeConnect", "youtubeAccessToken", "youtubeUpload", "titleRaw", "descRaw", "privacyRaw", "tagsRaw", "Companion", "Picked", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class PublishTools {
    private static final String GRAPH = "https://graph.facebook.com/v21.0";
    private static final String GRAPH_VIDEO = "https://graph-video.facebook.com/v21.0";
    private static volatile boolean ytPolling;
    private final Context context;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> NAMES = SetsKt.setOf(new String[]{"publish_status", "telegram_send", "facebook_post", "instagram_post", "youtube_connect", "youtube_upload"});
    private static final Lazy<OkHttpClient> http$delegate = LazyKt.lazy(new Function0() { // from class: com.candy.assistant.PublishTools$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PublishTools.http_delegate$lambda$13();
        }
    });

    public PublishTools(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final Context getApp() {
        Context applicationContext = this.context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return applicationContext;
    }

    private final ActionResult ok(String m) {
        return new ActionResult(true, m);
    }

    private final ActionResult fail(String m) {
        return new ActionResult(false, m);
    }

    /* JADX INFO: compiled from: PublishTools.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0013\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00142\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010\u0017J4\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00142\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u001dH\u0002J\u0006\u0010\u001e\u001a\u00020\u001fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/candy/assistant/PublishTools$Companion;", "", "<init>", "()V", "NAMES", "", "", "getNAMES", "()Ljava/util/Set;", "GRAPH", "GRAPH_VIDEO", "http", "Lokhttp3/OkHttpClient;", "getHttp", "()Lokhttp3/OkHttpClient;", "http$delegate", "Lkotlin/Lazy;", "ytPolling", "", "str", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "d", "(Ljava/lang/String;)Lorg/json/JSONObject;", "fn", "name", "description", "props", "required", "", "declarations", "Lorg/json/JSONArray;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<String> getNAMES() {
            return PublishTools.NAMES;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final OkHttpClient getHttp() {
            return (OkHttpClient) PublishTools.http$delegate.getValue();
        }

        private final JSONObject str(String d) {
            return new JSONObject().put("type", "STRING").put("description", d);
        }

        /* JADX WARN: Multi-variable type inference failed */
        static /* synthetic */ JSONObject fn$default(Companion companion, String str, String str2, JSONObject jSONObject, List list, int i, Object obj) {
            if ((i & 4) != 0) {
                jSONObject = null;
            }
            if ((i & 8) != 0) {
                list = CollectionsKt.emptyList();
            }
            return companion.fn(str, str2, jSONObject, list);
        }

        private final JSONObject fn(String name, String description, JSONObject props, List<String> required) throws JSONException {
            JSONObject o = new JSONObject().put("name", name).put("description", description);
            if (props != null) {
                JSONObject params = new JSONObject().put("type", "OBJECT").put("properties", props);
                if (!required.isEmpty()) {
                    params.put("required", new JSONArray((Collection) required));
                }
                o.put("parameters", params);
            }
            Intrinsics.checkNotNull(o);
            return o;
        }

        public final JSONArray declarations() {
            JSONArray jSONArrayPut = new JSONArray().put(fn$default(this, "publish_status", "Tell which publishing accounts (Telegram, Facebook Page, Instagram, YouTube) are set up in Settings > Publishing accounts.", null, null, 12, null)).put(fn$default(this, "telegram_send", "Send a message / photo / video to the user's saved Telegram channel or chat through their own Telegram bot. media_type none = text only; photo or video opens the gallery and the USER picks the file.", new JSONObject().put("text", str("Message text, or caption when a photo/video is sent")).put("media_type", str("none (default), photo or video")).put("chat_id", str("Optional: other chat id or @channelname. Empty = the saved default")), null, 8, null)).put(fn$default(this, "facebook_post", "Publish a FEED post (text, photo or video) on the user's saved Facebook PAGE. Not a Story (use facebook_story for stories). Shows a confirm card first because it is public.", new JSONObject().put("text", str("Post text / caption")).put("media_type", str("none (default, text post), photo or video: the USER picks the file in the gallery")), null, 8, null)).put(fn$default(this, "instagram_post", "Publish an Instagram FEED photo post or a REEL (video) to the user's connected Instagram professional account. Not a Story (use instagram_story). Shows a confirm card first because it is public.", new JSONObject().put("media_type", str("photo (default) or video (published as Reel): the USER picks the file in the gallery")).put("caption", str("Caption text, hashtags allowed")), null, 8, null)).put(fn$default(this, "youtube_connect", "One-time YouTube sign-in (device code). Opens google.com/device and copies a code the user must enter there. Call only when youtube_upload says YouTube is not connected.", null, null, 8, null)).put(fn("youtube_upload", "Upload a video from the gallery to the user's YouTube channel (the USER picks the video). Ask the user for title and privacy first if they did not say. Default privacy is private.", new JSONObject().put("title", str("Video title")).put("description", str("Video description (optional)")).put("privacy", str("private (default), unlisted or public")).put("tags", str("Optional comma separated tags")), CollectionsKt.listOf("title")));
            Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
            return jSONArrayPut;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient http_delegate$lambda$13() {
        return new OkHttpClient.Builder().connectTimeout(20L, TimeUnit.SECONDS).readTimeout(10L, TimeUnit.MINUTES).writeTimeout(10L, TimeUnit.MINUTES).callTimeout(0L, TimeUnit.MILLISECONDS).build();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final ActionResult execute(String name, JSONObject args) {
        ActionResult actionResultYoutubeConnect;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            switch (name) {
                case "youtube_connect":
                    actionResultYoutubeConnect = youtubeConnect();
                    break;
                case "youtube_upload":
                    String strOptString = args.optString("title");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String strOptString2 = args.optString("description");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    String strOptString3 = args.optString("privacy", "private");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    String strOptString4 = args.optString("tags");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    actionResultYoutubeConnect = youtubeUpload(strOptString, strOptString2, strOptString3, strOptString4);
                    break;
                case "publish_status":
                    actionResultYoutubeConnect = ok(PublishConfig.INSTANCE.summary(getApp()));
                    break;
                case "telegram_send":
                    String strOptString5 = args.optString("text");
                    Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                    String strOptString6 = args.optString("media_type", "none");
                    Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                    String strOptString7 = args.optString("chat_id");
                    Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                    actionResultYoutubeConnect = telegramSend(strOptString5, strOptString6, strOptString7);
                    break;
                case "instagram_post":
                    String strOptString8 = args.optString("media_type", "photo");
                    Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
                    String strOptString9 = args.optString("caption");
                    Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
                    actionResultYoutubeConnect = instagramPost(strOptString8, strOptString9);
                    break;
                case "facebook_post":
                    String strOptString10 = args.optString("text");
                    Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
                    String strOptString11 = args.optString("media_type", "none");
                    Intrinsics.checkNotNullExpressionValue(strOptString11, "optString(...)");
                    actionResultYoutubeConnect = facebookPost(strOptString10, strOptString11);
                    break;
                default:
                    actionResultYoutubeConnect = null;
                    break;
            }
            return actionResultYoutubeConnect;
        } catch (IOException e) {
            return fail("Internet / network error: " + e.getMessage());
        } catch (Exception e2) {
            return fail("Publish error: " + e2.getClass().getSimpleName() + ": " + e2.getMessage());
        }
    }

    /* JADX INFO: compiled from: PublishTools.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/candy/assistant/PublishTools$Picked;", "", "file", "Ljava/io/File;", "mime", "", "video", "", "<init>", "(Ljava/io/File;Ljava/lang/String;Z)V", "getFile", "()Ljava/io/File;", "getMime", "()Ljava/lang/String;", "getVideo", "()Z", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    private static final class Picked {
        private final File file;
        private final String mime;
        private final boolean video;

        public Picked(File file, String mime, boolean video) {
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(mime, "mime");
            this.file = file;
            this.mime = mime;
            this.video = video;
        }

        public final File getFile() {
            return this.file;
        }

        public final String getMime() {
            return this.mime;
        }

        public final boolean getVideo() {
            return this.video;
        }
    }

    private final boolean isVideo(String t) {
        String lowerCase = t.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!KtCompat.contains$default((CharSequence) lowerCase, (CharSequence) "video", false, 2, (Object) null)) {
            String lowerCase2 = t.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (!KtCompat.contains$default((CharSequence) lowerCase2, (CharSequence) "reel", false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    private final Picked pick(boolean video) throws IOException {
        String ext;
        boolean z;
        CountDownLatch latch = new CountDownLatch(1);
        PickResult.INSTANCE.setUri(null);
        PickResult.INSTANCE.setLatch(latch);
        CandyOverlayService.INSTANCE.hideOrb(getApp());
        Intent i = new Intent(getApp(), (Class<?>) PickMediaActivity.class).putExtra("video", video).addFlags(268435456);
        Intrinsics.checkNotNullExpressionValue(i, "addFlags(...)");
        try {
            CandyAccessibilityService companion = CandyAccessibilityService.INSTANCE.getInstance();
            CandyAccessibilityService starter = companion != null ? companion : getApp();
            starter.startActivity(i);
            try {
                latch.await(120L, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
            }
            PickResult.INSTANCE.setLatch(null);
            Uri uri = PickResult.INSTANCE.getUri();
            if (uri == null) {
                return null;
            }
            PickResult.INSTANCE.setUri(null);
            String type = getApp().getContentResolver().getType(uri);
            if (type == null) {
                type = video ? "video/mp4" : "image/jpeg";
            }
            String mime = type;
            if (KtCompat.startsWith$default(mime, "video", false, 2, (Object) null)) {
                ext = "mp4";
            } else {
                ext = KtCompat.contains$default((CharSequence) mime, (CharSequence) "png", false, 2, (Object) null) ? "png" : "jpg";
            }
            File out = new File(getApp().getCacheDir(), "mira_pub_" + System.currentTimeMillis() + "." + ext);
            InputStream inputStreamOpenInputStream = getApp().getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                InputStream inputStream = inputStreamOpenInputStream;
                try {
                    InputStream ins = inputStream;
                    FileOutputStream fileOutputStream = new FileOutputStream(out);
                    try {
                        FileOutputStream o = fileOutputStream;
                        KtCompat.copyTo$default(ins, o, 0, 2, null);
                        CloseableKt.closeFinally(fileOutputStream, null);
                        CloseableKt.closeFinally(inputStream, null);
                        z = true;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(inputStream, th3);
                        throw th4;
                    }
                }
            } else {
                z = false;
            }
            boolean okCopy = z;
            if (okCopy && out.length() != 0) {
                return new Picked(out, mime, KtCompat.startsWith$default(mime, "video", false, 2, (Object) null));
            }
            out.delete();
            return null;
        } catch (Exception e2) {
            PickResult.INSTANCE.setLatch(null);
            return null;
        }
    }

    private final JSONObject jsonOf(String body) {
        try {
            return new JSONObject(body);
        } catch (Exception e) {
            return new JSONObject();
        }
    }

    private final String graphError(JSONObject j, String raw) {
        String strOptString;
        JSONObject e = j.optJSONObject("error");
        if (e != null && (strOptString = e.optString("message")) != null) {
            String str = strOptString;
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            String str2 = str;
            if (str2 != null) {
                return str2;
            }
        }
        return StringsKt.take(raw, 200);
    }

    private final Pair<Integer, String> send(Request req) throws IOException {
        Response responseExecute = INSTANCE.getHttp().newCall(req).execute();
        try {
            Response r = responseExecute;
            Integer numValueOf = Integer.valueOf(r.code());
            ResponseBody responseBodyBody = r.body();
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

    private final RequestBody fileBody(Picked p) {
        return RequestBody.Companion.create(p.getFile(), MediaType.Companion.get(p.getMime()));
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    private final ActionResult telegramSend(String textRaw, String typeRaw, String chatOverride) throws Throwable {
        ActionResult actionResultFail;
        String token = PublishConfig.INSTANCE.get(getApp(), PublishConfig.TG_TOKEN);
        String string = StringsKt.trim((CharSequence) chatOverride).toString();
        if (string.length() == 0) {
            string = PublishConfig.INSTANCE.get(getApp(), PublishConfig.TG_CHAT);
        }
        String chat = string;
        if (!(token.length() == 0)) {
            if (!(chat.length() == 0)) {
                String text = StringsKt.trim((CharSequence) textRaw).toString();
                String type = typeRaw.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(type, "toLowerCase(...)");
                String base = "https://api.telegram.org/bot" + token;
                if (!KtCompat.contains$default((CharSequence) type, (CharSequence) "photo", false, 2, (Object) null)) {
                    if (!KtCompat.contains$default((CharSequence) type, (CharSequence) "video", false, 2, (Object) null)) {
                        if (text.length() == 0) {
                            return fail("Bhejne ke liye text khali hai");
                        }
                        FormBody form = new FormBody.Builder(null, 1, null).add("chat_id", chat).add("text", text).build();
                        Pair<Integer, String> pairSend = send(new Request.Builder().url(base + "/sendMessage").post(form).build());
                        int code = pairSend.component1().intValue();
                        String body = pairSend.component2();
                        JSONObject j = jsonOf(body);
                        if (j.optBoolean("ok")) {
                            return ok("Telegram par message bhej diya.");
                        }
                        return fail("Telegram error (" + code + "): " + j.optString("description", StringsKt.take(body, 200)));
                    }
                }
                boolean video = isVideo(type);
                Picked m = pick(video);
                if (m == null) {
                    return fail("Gallery se file select nahi hui (ya time khatam). User dobara bole.");
                }
                try {
                    String method = m.getVideo() ? "sendVideo" : "sendPhoto";
                    String field = m.getVideo() ? "video" : "photo";
                    try {
                        MultipartBody.Builder mb = new MultipartBody.Builder(null, 1, null).setType(MultipartBody.FORM).addFormDataPart("chat_id", chat).addFormDataPart(field, m.getFile().getName(), fileBody(m));
                        if (text.length() > 0) {
                            try {
                                mb.addFormDataPart("caption", text);
                            } catch (Throwable th) {
                                th = th;
                                m.getFile().delete();
                                throw th;
                            }
                        }
                        try {
                            Pair<Integer, String> pairSend2 = send(new Request.Builder().url(base + "/" + method).post(mb.build()).build());
                            int code2 = pairSend2.component1().intValue();
                            String body2 = pairSend2.component2();
                            JSONObject j2 = jsonOf(body2);
                            if (j2.optBoolean("ok")) {
                                actionResultFail = ok("Telegram par " + (m.getVideo() ? "video" : "photo") + " bhej di.");
                            } else {
                                actionResultFail = fail("Telegram error (" + code2 + "): " + j2.optString("description", StringsKt.take(body2, 200)));
                            }
                            m.getFile().delete();
                            return actionResultFail;
                        } catch (Throwable th2) {
                            th = th2;
                            m.getFile().delete();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }
        return fail("Telegram set up nahi hai. Settings > Publishing accounts me Bot token aur Chat id / @channel daalo. (Bot ko channel me admin banana padta hai.)");
    }

    private final ActionResult facebookPost(String textRaw, String typeRaw) throws IOException {
        ActionResult actionResultFail;
        String pageId = PublishConfig.INSTANCE.get(getApp(), PublishConfig.FB_PAGE_ID);
        String token = PublishConfig.INSTANCE.get(getApp(), PublishConfig.FB_TOKEN);
        if (!(pageId.length() == 0)) {
            if (!(token.length() == 0)) {
                String text = StringsKt.trim((CharSequence) textRaw).toString();
                String type = typeRaw.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(type, "toLowerCase(...)");
                if (!KtCompat.contains$default((CharSequence) type, (CharSequence) "photo", false, 2, (Object) null)) {
                    boolean z = false;
                    if (!KtCompat.contains$default((CharSequence) type, (CharSequence) "video", false, 2, (Object) null)) {
                        if (text.length() == 0) {
                            return fail("Post ke liye text khali hai");
                        }
                        FormBody form = new FormBody.Builder(null, 1, null).add("message", text).add("access_token", token).build();
                        Pair<Integer, String> pairSend = send(new Request.Builder().url("https://graph.facebook.com/v21.0/" + pageId + "/feed").post(form).build());
                        int code = pairSend.component1().intValue();
                        String body = pairSend.component2();
                        JSONObject j = jsonOf(body);
                        if (200 <= code && code < 300) {
                            z = true;
                        }
                        if (!z || !j.has("id")) {
                            return fail("Facebook error (" + code + "): " + graphError(j, body));
                        }
                        return ok("Facebook Page par post ho gayi (id " + j.optString("id") + ").");
                    }
                }
                Picked m = pick(isVideo(type));
                if (m == null) {
                    return fail("Gallery se file select nahi hui (ya time khatam). User dobara bole.");
                }
                try {
                    String url = (m.getVideo() ? new StringBuilder().append("https://graph-video.facebook.com/v21.0/").append(pageId).append("/videos") : new StringBuilder().append("https://graph.facebook.com/v21.0/").append(pageId).append("/photos")).toString();
                    MultipartBody.Builder mb = new MultipartBody.Builder(null, 1, null).setType(MultipartBody.FORM).addFormDataPart("access_token", token).addFormDataPart(m.getVideo() ? "description" : "caption", text).addFormDataPart("source", m.getFile().getName(), fileBody(m));
                    Pair<Integer, String> pairSend2 = send(new Request.Builder().url(url).post(mb.build()).build());
                    int code2 = pairSend2.component1().intValue();
                    String body2 = pairSend2.component2();
                    JSONObject j2 = jsonOf(body2);
                    if (!(200 <= code2 && code2 < 300) || !j2.has("id")) {
                        actionResultFail = fail("Facebook error (" + code2 + "): " + graphError(j2, body2));
                    } else {
                        actionResultFail = ok("Facebook Page par " + (m.getVideo() ? "video" : "photo") + " post ho gayi (id " + j2.optString("id") + ").");
                    }
                    return actionResultFail;
                } finally {
                    m.getFile().delete();
                }
            }
        }
        return fail("Facebook Page set up nahi hai. Settings > Publishing accounts me Page ID aur Page access token daalo.");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:156:0x0490  */
    /* JADX WARN: Code duplicated, block: B:160:0x049d  */
    /* JADX WARN: Code duplicated, block: B:161:0x049f  */
    /* JADX WARN: Code duplicated, block: B:163:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:167:0x04c7 A[Catch: all -> 0x068f, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x068f, blocks: (B:130:0x0400, B:137:0x0415, B:143:0x0432, B:158:0x0494, B:167:0x04c7), top: B:234:0x0400 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x0543  */
    /* JADX WARN: Code duplicated, block: B:178:0x0546 A[Catch: all -> 0x068d, TryCatch #4 {all -> 0x068d, blocks: (B:185:0x055b, B:192:0x05c2, B:197:0x05cf, B:198:0x05ed, B:208:0x065f, B:171:0x04f6, B:178:0x0546, B:202:0x061d), top: B:231:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x0550  */
    /* JADX WARN: Code duplicated, block: B:181:0x0552  */
    /* JADX WARN: Code duplicated, block: B:183:0x0555  */
    /* JADX WARN: Code duplicated, block: B:184:0x0559  */
    /* JADX WARN: Code duplicated, block: B:187:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:190:0x05be  */
    /* JADX WARN: Code duplicated, block: B:192:0x05c2 A[Catch: all -> 0x068d, TryCatch #4 {all -> 0x068d, blocks: (B:185:0x055b, B:192:0x05c2, B:197:0x05cf, B:198:0x05ed, B:208:0x065f, B:171:0x04f6, B:178:0x0546, B:202:0x061d), top: B:231:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:198:0x05ed A[Catch: all -> 0x068d, TRY_LEAVE, TryCatch #4 {all -> 0x068d, blocks: (B:185:0x055b, B:192:0x05c2, B:197:0x05cf, B:198:0x05ed, B:208:0x065f, B:171:0x04f6, B:178:0x0546, B:202:0x061d), top: B:231:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:201:0x061b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final ActionResult instagramPost(String typeRaw, String captionRaw) throws Throwable {
        String b2;
        String str;
        String token;
        String status;
        String creationId;
        String caption;
        String creationId2;
        String uploadUri;
        String str2;
        int c3;
        String b3;
        JSONObject j3;
        boolean z;
        ActionResult actionResultFail;
        boolean z2;
        String imgUrl;
        boolean z3;
        int c1;
        String creationId3;
        boolean z4;
        boolean z5;
        String igId = PublishConfig.INSTANCE.get(getApp(), PublishConfig.IG_USER_ID);
        String token2 = PublishConfig.INSTANCE.get(getApp(), PublishConfig.FB_TOKEN);
        String pageId = PublishConfig.INSTANCE.get(getApp(), PublishConfig.FB_PAGE_ID);
        if (!(igId.length() == 0)) {
            if (!(token2.length() == 0)) {
                String caption2 = StringsKt.trim((CharSequence) captionRaw).toString();
                boolean video = isVideo(typeRaw);
                if (!video) {
                    if (pageId.length() == 0) {
                        return fail("Photo post ke liye Facebook Page ID bhi chahiye (photo ko temporary public link banane ke liye). Settings > Publishing accounts me daalo.");
                    }
                }
                Picked m = pick(video);
                if (m == null) {
                    return fail("Gallery se file select nahi hui (ya time khatam). User dobara bole.");
                }
                String token3 = "): ";
                try {
                    if (video) {
                        try {
                            try {
                                FormBody form = new FormBody.Builder(null, 1, null).add("media_type", "REELS").add("upload_type", "resumable").add("caption", caption2).add("access_token", token2).build();
                                Pair<Integer, String> pairSend = send(new Request.Builder().url("https://graph.facebook.com/v21.0/" + igId + "/media").post(form).build());
                                int c2 = pairSend.component1().intValue();
                                String b1 = pairSend.component2();
                                JSONObject j1 = jsonOf(b1);
                                String id = j1.optString("id");
                                try {
                                    String strOptString = j1.optString("uri");
                                    if (strOptString.length() == 0) {
                                        try {
                                            try {
                                                strOptString = "https://rupload.facebook.com/ig-api-upload/v21.0/" + id;
                                            } catch (Throwable th) {
                                                th = th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    }
                                    try {
                                        String uploadUri2 = strOptString;
                                        try {
                                            if (200 <= c2 && c2 < 300) {
                                                Intrinsics.checkNotNull(id);
                                                if (!(id.length() == 0)) {
                                                    Request.Builder builder = new Request.Builder();
                                                    Intrinsics.checkNotNull(uploadUri2);
                                                    String str3 = "https://graph.facebook.com/v21.0/";
                                                    Request up = builder.url(uploadUri2).header("Authorization", "OAuth " + token2).header("offset", "0").header("file_size", String.valueOf(m.getFile().length())).post(fileBody(m)).build();
                                                    Pair<Integer, String> pairSend2 = send(up);
                                                    int c4 = pairSend2.component1().intValue();
                                                    String status2 = pairSend2.component2();
                                                    if (200 <= c4 && c4 < 300) {
                                                        String token4 = token2;
                                                        String status3 = "";
                                                        int i = 0;
                                                        while (true) {
                                                            String status4 = status3;
                                                            if (i < 40) {
                                                                try {
                                                                    str = token3;
                                                                    b2 = status2;
                                                                    String b4 = str3;
                                                                    str3 = b4;
                                                                    token = token4;
                                                                    String bs = send(new Request.Builder().url(b4 + id + "?fields=status_code&access_token=" + token).get().build()).component2();
                                                                    status = jsonOf(bs).optString("status_code");
                                                                    switch (status.hashCode()) {
                                                                        case -591252731:
                                                                            if (!status.equals("EXPIRED")) {
                                                                                Thread.sleep(AssistantStateMachine.QUIET_MS);
                                                                                i++;
                                                                                status3 = status;
                                                                                token4 = token;
                                                                                status2 = b2;
                                                                                token3 = str;
                                                                            }
                                                                            break;
                                                                        case 66247144:
                                                                            if (!status.equals("ERROR")) {
                                                                                Thread.sleep(AssistantStateMachine.QUIET_MS);
                                                                                i++;
                                                                                status3 = status;
                                                                                token4 = token;
                                                                                status2 = b2;
                                                                                token3 = str;
                                                                            }
                                                                            break;
                                                                        case 108966002:
                                                                            if (!status.equals("FINISHED")) {
                                                                                Thread.sleep(AssistantStateMachine.QUIET_MS);
                                                                                i++;
                                                                                status3 = status;
                                                                                token4 = token;
                                                                                status2 = b2;
                                                                                token3 = str;
                                                                            }
                                                                            break;
                                                                        default:
                                                                            Thread.sleep(AssistantStateMachine.QUIET_MS);
                                                                            i++;
                                                                            status3 = status;
                                                                            token4 = token;
                                                                            status2 = b2;
                                                                            token3 = str;
                                                                            break;
                                                                    }
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                }
                                                            } else {
                                                                b2 = status2;
                                                                str = token3;
                                                                token = token4;
                                                                status = status4;
                                                            }
                                                        }
                                                        if (!Intrinsics.areEqual(status, "FINISHED")) {
                                                            String str4 = status;
                                                            if (str4.length() == 0) {
                                                                str4 = "timeout";
                                                            }
                                                            ActionResult actionResultFail2 = fail("Instagram ne video process nahi ki (status: " + ((Object) str4) + "). Video 9:16, mp4/H.264, 3 sec se 15 min ke beech honi chahiye.");
                                                            m.getFile().delete();
                                                            return actionResultFail2;
                                                        }
                                                        creationId = id;
                                                        caption = igId;
                                                        creationId2 = "id";
                                                        uploadUri = "access_token";
                                                        str2 = str3;
                                                        FormBody pub = new FormBody.Builder(null, 1, null).add("creation_id", creationId).add(uploadUri, token).build();
                                                        Pair<Integer, String> pairSend3 = send(new Request.Builder().url(str2 + caption + "/media_publish").post(pub).build());
                                                        c3 = pairSend3.component1().intValue();
                                                        b3 = pairSend3.component2();
                                                        j3 = jsonOf(b3);
                                                        if (200 <= c3 || c3 >= 300) {
                                                            z = false;
                                                        } else {
                                                            z = true;
                                                        }
                                                        if (z || !j3.has(creationId2)) {
                                                            actionResultFail = fail("Instagram publish error (" + c3 + str + graphError(j3, b3));
                                                        } else {
                                                            actionResultFail = ok("Instagram par " + (video ? "Reel" : "photo post") + " publish ho gayi.");
                                                        }
                                                        m.getFile().delete();
                                                        return actionResultFail;
                                                    }
                                                    try {
                                                        try {
                                                            ActionResult actionResultFail3 = fail("Instagram video upload error (" + c4 + "): " + StringsKt.take(status2, 200));
                                                            m.getFile().delete();
                                                            return actionResultFail3;
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                    }
                                                }
                                                m.getFile().delete();
                                                throw th;
                                            }
                                            ActionResult actionResultFail4 = fail("Instagram error (" + c2 + "): " + graphError(j1, b1));
                                            m.getFile().delete();
                                            return actionResultFail4;
                                        } catch (Throwable th6) {
                                            th = th6;
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                        }
                    } else {
                        token = token2;
                        try {
                            uploadUri = "access_token";
                            MultipartBody.Builder mb = new MultipartBody.Builder(null, 1, null).setType(MultipartBody.FORM).addFormDataPart(uploadUri, token).addFormDataPart("published", "false").addFormDataPart("source", m.getFile().getName(), fileBody(m));
                            str2 = "https://graph.facebook.com/v21.0/";
                            try {
                                Pair<Integer, String> pairSend4 = send(new Request.Builder().url(str2 + pageId + "/photos").post(mb.build()).build());
                                int c0 = pairSend4.component1().intValue();
                                String b0 = pairSend4.component2();
                                JSONObject j0 = jsonOf(b0);
                                try {
                                    String photoId = j0.optString("id");
                                    if (200 <= c0 && c0 < 300) {
                                        Intrinsics.checkNotNull(photoId);
                                        if (!(photoId.length() == 0)) {
                                            str = "): ";
                                            String bi = send(new Request.Builder().url(str2 + photoId + "?fields=images&access_token=" + token).get().build()).component2();
                                            JSONArray jSONArrayOptJSONArray = jsonOf(bi).optJSONArray("images");
                                            if (jSONArrayOptJSONArray != null) {
                                                z2 = false;
                                                try {
                                                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0);
                                                    String strOptString2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("source") : null;
                                                    imgUrl = strOptString2 != null ? strOptString2 : "";
                                                    if (imgUrl.length() == 0) {
                                                        z3 = true;
                                                    } else {
                                                        z3 = z2;
                                                    }
                                                    if (z3) {
                                                        ActionResult actionResultFail5 = fail("Photo ka public link nahi mila: " + StringsKt.take(bi, 200));
                                                        m.getFile().delete();
                                                        return actionResultFail5;
                                                    }
                                                    try {
                                                        FormBody form2 = new FormBody.Builder(null, 1, null).add("image_url", imgUrl).add("caption", caption2).add(uploadUri, token).build();
                                                        caption = igId;
                                                        Pair<Integer, String> pairSend5 = send(new Request.Builder().url(str2 + caption + "/media").post(form2).build());
                                                        c1 = pairSend5.component1().intValue();
                                                        String b5 = pairSend5.component2();
                                                        JSONObject j2 = jsonOf(b5);
                                                        creationId2 = "id";
                                                        creationId3 = j2.optString(creationId2);
                                                        if (200 <= c1 || c1 >= 300) {
                                                            z4 = false;
                                                        } else {
                                                            z4 = true;
                                                        }
                                                        if (!z4) {
                                                            if (creationId3.length() == 0) {
                                                                z5 = true;
                                                            } else {
                                                                z5 = false;
                                                            }
                                                            if (z5) {
                                                                creationId = creationId3;
                                                                FormBody pub2 = new FormBody.Builder(null, 1, null).add("creation_id", creationId).add(uploadUri, token).build();
                                                                Pair<Integer, String> pairSend6 = send(new Request.Builder().url(str2 + caption + "/media_publish").post(pub2).build());
                                                                c3 = pairSend6.component1().intValue();
                                                                b3 = pairSend6.component2();
                                                                j3 = jsonOf(b3);
                                                                if (200 <= c3) {
                                                                    z = false;
                                                                } else {
                                                                    z = false;
                                                                }
                                                                if (z) {
                                                                    actionResultFail = fail("Instagram publish error (" + c3 + str + graphError(j3, b3));
                                                                } else {
                                                                    actionResultFail = fail("Instagram publish error (" + c3 + str + graphError(j3, b3));
                                                                }
                                                                m.getFile().delete();
                                                                return actionResultFail;
                                                            }
                                                        }
                                                        ActionResult actionResultFail6 = fail("Instagram error (" + c1 + str + graphError(j2, b5));
                                                        m.getFile().delete();
                                                        return actionResultFail6;
                                                    } catch (Throwable th11) {
                                                        th = th11;
                                                    }
                                                } catch (Throwable th12) {
                                                    th = th12;
                                                }
                                            } else {
                                                z2 = false;
                                            }
                                            imgUrl = strOptString2 != null ? strOptString2 : "";
                                            if (imgUrl.length() == 0) {
                                                z3 = true;
                                            } else {
                                                z3 = z2;
                                            }
                                            if (z3) {
                                                ActionResult actionResultFail7 = fail("Photo ka public link nahi mila: " + StringsKt.take(bi, 200));
                                                m.getFile().delete();
                                                return actionResultFail7;
                                            }
                                            FormBody form3 = new FormBody.Builder(null, 1, null).add("image_url", imgUrl).add("caption", caption2).add(uploadUri, token).build();
                                            caption = igId;
                                            Pair<Integer, String> pairSend7 = send(new Request.Builder().url(str2 + caption + "/media").post(form3).build());
                                            c1 = pairSend7.component1().intValue();
                                            String b6 = pairSend7.component2();
                                            JSONObject j4 = jsonOf(b6);
                                            creationId2 = "id";
                                            creationId3 = j4.optString(creationId2);
                                            if (200 <= c1) {
                                                z4 = false;
                                            } else {
                                                z4 = false;
                                            }
                                            if (!z4) {
                                                if (creationId3.length() == 0) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                if (z5) {
                                                    creationId = creationId3;
                                                    FormBody pub3 = new FormBody.Builder(null, 1, null).add("creation_id", creationId).add(uploadUri, token).build();
                                                    Pair<Integer, String> pairSend8 = send(new Request.Builder().url(str2 + caption + "/media_publish").post(pub3).build());
                                                    c3 = pairSend8.component1().intValue();
                                                    b3 = pairSend8.component2();
                                                    j3 = jsonOf(b3);
                                                    if (200 <= c3) {
                                                        z = false;
                                                    } else {
                                                        z = false;
                                                    }
                                                    if (z) {
                                                        actionResultFail = fail("Instagram publish error (" + c3 + str + graphError(j3, b3));
                                                    } else {
                                                        actionResultFail = fail("Instagram publish error (" + c3 + str + graphError(j3, b3));
                                                    }
                                                    m.getFile().delete();
                                                    return actionResultFail;
                                                }
                                            }
                                            ActionResult actionResultFail8 = fail("Instagram error (" + c1 + str + graphError(j4, b6));
                                            m.getFile().delete();
                                            return actionResultFail8;
                                        }
                                        m.getFile().delete();
                                        throw th;
                                    }
                                    ActionResult actionResultFail9 = fail("Photo upload error (" + c0 + "): " + graphError(j0, b0));
                                    m.getFile().delete();
                                    return actionResultFail9;
                                } catch (Throwable th13) {
                                    th = th13;
                                }
                            } catch (Throwable th14) {
                                th = th14;
                            }
                        } catch (Throwable th15) {
                            th = th15;
                        }
                    }
                } catch (Throwable th16) {
                    th = th16;
                }
            }
        }
        return fail("Instagram set up nahi hai. Settings > Publishing accounts me Instagram Business account ID aur access token daalo (Instagram professional account Facebook Page se linked hona chahiye).");
    }

    private final void toast(final String msg) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.candy.assistant.PublishTools$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                PublishTools.toast$lambda$7(PublishTools.this, msg);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toast$lambda$7(PublishTools this$0, String $msg) {
        Toast.makeText(this$0.getApp(), $msg, 1).show();
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0163  */
    private final ActionResult youtubeConnect() throws IOException {
        final String cid = PublishConfig.INSTANCE.get(getApp(), PublishConfig.YT_CLIENT_ID);
        final String secret = PublishConfig.INSTANCE.get(getApp(), PublishConfig.YT_CLIENT_SECRET);
        if (!(cid.length() == 0)) {
            if (!(secret.length() == 0)) {
                if (ytPolling) {
                    return fail("YouTube sign-in pehle se chal raha hai. User google.com/device par code daal de.");
                }
                FormBody form = new FormBody.Builder(null, 1, null).add("client_id", cid).add("scope", "https://www.googleapis.com/auth/youtube.upload").build();
                Pair<Integer, String> pairSend = send(new Request.Builder().url("https://oauth2.googleapis.com/device/code").post(form).build());
                int code = pairSend.component1().intValue();
                String body = pairSend.component2();
                JSONObject j = jsonOf(body);
                final String userCode = j.optString("user_code");
                final String deviceCode = j.optString("device_code");
                if (200 <= code && code < 300) {
                    Intrinsics.checkNotNull(userCode);
                    if (!(userCode.length() == 0)) {
                        Intrinsics.checkNotNull(deviceCode);
                        if (!(deviceCode.length() == 0)) {
                            String verifyUrl = j.optString("verification_url", "https://www.google.com/device");
                            final int interval = RangesKt.coerceAtLeast(j.optInt("interval", 5), 3);
                            final int expires = j.optInt("expires_in", 1800);
                            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.candy.assistant.PublishTools$$ExternalSyntheticLambda0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    PublishTools.youtubeConnect$lambda$8(PublishTools.this, userCode);
                                }
                            });
                            try {
                                CandyOverlayService.INSTANCE.hideOrb(getApp());
                                CandyAccessibilityService companion = CandyAccessibilityService.INSTANCE.getInstance();
                                CandyAccessibilityService starter = companion != null ? companion : getApp();
                                starter.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(verifyUrl)).addFlags(268435456));
                            } catch (Exception e) {
                            }
                            ytPolling = true;
                            new Thread(new Runnable() { // from class: com.candy.assistant.PublishTools$$ExternalSyntheticLambda1
                                @Override // java.lang.Runnable
                                public final void run() {
                try {
                                    PublishTools.youtubeConnect$lambda$9(expires, interval, cid, secret, deviceCode, PublishTools.this);
                                                } catch (Exception _e) {
                    throw (_e instanceof RuntimeException) ? (RuntimeException) _e : new RuntimeException(_e);
                }
            }
                            }).start();
                            return ok("YouTube sign-in shuru. User ko bolo: browser me google.com/device khul gaya hai, code '" + userCode + "' wahan daale (code clipboard me copy hai), apna YouTube account chune aur Allow kare. Phir yahan 'ho gaya' bole, tab youtube_upload chalao.");
                        }
                    }
                }
                return fail("YouTube sign-in start nahi hua (" + code + "): " + j.optString("error_description", StringsKt.take(body, 200)));
            }
        }
        return fail("YouTube Client ID / Secret save nahi hai. Settings > Publishing accounts me daalo (Google Cloud > OAuth client type 'TVs and Limited Input devices', YouTube Data API v3 ON).");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void youtubeConnect$lambda$8(PublishTools this$0, String $userCode) {
        try {
            Object systemService = this$0.getApp().getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("YouTube code", $userCode));
        } catch (Exception e) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void youtubeConnect$lambda$9(int $expires, int $interval, String $cid, String $secret, String $deviceCode, PublishTools this$0) throws Exception {
        try {
            long j = 1000;
            long deadline = System.currentTimeMillis() + (((long) $expires) * 1000);
            while (System.currentTimeMillis() < deadline) {
                try {
                    try {
                        Thread.sleep(((long) $interval) * j);
                        boolean z = true;
                        try {
                            try {
                                FormBody.Builder builderAdd = new FormBody.Builder(null, 1, null).add("client_id", $cid).add("client_secret", $secret);
                                Intrinsics.checkNotNull($deviceCode);
                                try {
                                    try {
                                        FormBody f = builderAdd.add("device_code", $deviceCode).add("grant_type", "urn:ietf:params:oauth:grant-type:device_code").build();
                                        try {
                                            String b = this$0.send(new Request.Builder().url("https://oauth2.googleapis.com/token").post(f).build()).component2();
                                            JSONObject t = this$0.jsonOf(b);
                                            String refresh = t.optString("refresh_token");
                                            Intrinsics.checkNotNull(refresh);
                                            if (refresh.length() > 0) {
                                                PublishConfig.INSTANCE.put(this$0.getApp(), PublishConfig.YT_REFRESH, refresh);
                                                this$0.toast("YouTube connect ho gaya ✓");
                                                ytPolling = false;
                                                return;
                                            }
                                            String err = t.optString("error");
                                            if (!Intrinsics.areEqual(err, "authorization_pending") && !Intrinsics.areEqual(err, "slow_down")) {
                                                Intrinsics.checkNotNull(err);
                                                if (err.length() != 0) {
                                                    z = false;
                                                }
                                                if (!z) {
                                                    this$0.toast("YouTube sign-in fail: " + err);
                                                    ytPolling = false;
                                                    return;
                                                }
                                            }
                                            j = 1000;
                                        } catch (Exception e) {
                                            j = 1000;
                                        }
                                    } catch (Exception e2) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    ytPolling = false;
                                    throw th;
                                }
                            } catch (Exception e3) {
                            } catch (Throwable th2) {
                                th = th2;
                                ytPolling = false;
                                throw th;
                            }
                        } catch (Exception e4) {
                            ytPolling = false;
                        } catch (Throwable th3) {
                            th = th3;
                            ytPolling = false;
                            throw th;
                        }
                    } catch (Exception e5) {
                        ytPolling = false;
                    } catch (Throwable th4) {
                        th = th4;
                        ytPolling = false;
                        throw th;
                    }
                } catch (Exception e6) {
                    ytPolling = false;
                } catch (Throwable th5) {
                    th = th5;
                    ytPolling = false;
                    throw th;
                }
            }
            this$0.toast("YouTube sign-in ka time khatam ho gaya");
        } catch (Exception e7) {
        } catch (Throwable th6) {
            th = th6;
        }
        ytPolling = false;
    }

    private final Pair<String, String> youtubeAccessToken() throws IOException {
        String cid = PublishConfig.INSTANCE.get(getApp(), PublishConfig.YT_CLIENT_ID);
        String secret = PublishConfig.INSTANCE.get(getApp(), PublishConfig.YT_CLIENT_SECRET);
        String refresh = PublishConfig.INSTANCE.get(getApp(), PublishConfig.YT_REFRESH);
        if (!(cid.length() == 0)) {
            if (!(secret.length() == 0)) {
                if (refresh.length() == 0) {
                    return new Pair<>(null, "YouTube connect nahi hai. youtube_connect chalao.");
                }
                FormBody f = new FormBody.Builder(null, 1, null).add("client_id", cid).add("client_secret", secret).add("refresh_token", refresh).add("grant_type", "refresh_token").build();
                Pair<Integer, String> pairSend = send(new Request.Builder().url("https://oauth2.googleapis.com/token").post(f).build());
                int code = pairSend.component1().intValue();
                String b = pairSend.component2();
                JSONObject j = jsonOf(b);
                String at = j.optString("access_token");
                Intrinsics.checkNotNull(at);
                if (at.length() == 0) {
                    if (Intrinsics.areEqual(j.optString("error"), "invalid_grant")) {
                        PublishConfig.INSTANCE.remove(getApp(), PublishConfig.YT_REFRESH);
                    }
                    return new Pair<>(null, "YouTube token nahi mila (" + code + "): " + j.optString("error_description", j.optString("error", StringsKt.take(b, 160))) + ". youtube_connect dobara chalao.");
                }
                return new Pair<>(at, "");
            }
        }
        return new Pair<>(null, "YouTube Client ID / Secret save nahi hai (Settings > Publishing accounts).");
    }

    /* JADX WARN: Code duplicated, block: B:114:0x035a A[Catch: all -> 0x03ab, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x03ab, blocks: (B:60:0x01f0, B:89:0x029a, B:99:0x02c3, B:114:0x035a, B:120:0x0370, B:119:0x036c), top: B:151:0x01f0 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x036a  */
    /* JADX WARN: Multi-variable type inference failed */
    private final ActionResult youtubeUpload(String titleRaw, String descRaw, String privacyRaw, String tagsRaw) throws Throwable {
        Throwable th;
        JSONObject jSONObjectOptJSONObject;
        ActionResult actionResultFail;
        String string = StringsKt.trim((CharSequence) titleRaw).toString();
        if (string.length() == 0) {
            return fail("Video ka title chahiye");
        }
        Pair<String, String> pairYoutubeAccessToken = youtubeAccessToken();
        String strComponent1 = pairYoutubeAccessToken.component1();
        String strComponent2 = pairYoutubeAccessToken.component2();
        if (strComponent1 == null) {
            return fail(strComponent2);
        }
        String lowerCase = privacyRaw.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String string2 = StringsKt.trim((CharSequence) lowerCase).toString();
        String str = "public";
        if (!Intrinsics.areEqual(string2, "public")) {
            str = "unlisted";
            if (!Intrinsics.areEqual(string2, "unlisted")) {
                str = "private";
            }
        }
        String str2 = str;
        Picked pickedPick = pick(true);
        if (pickedPick == null) {
            return fail("Gallery se video select nahi hui (ya time khatam). User dobara bole.");
        }
        try {
            try {
                if (!pickedPick.getVideo()) {
                    ActionResult actionResultFail2 = fail("Ye video file nahi hai");
                    pickedPick.getFile().delete();
                    return actionResultFail2;
                }
                JSONObject jSONObjectPut = new JSONObject().put("title", StringsKt.take(string, 100)).put("description", StringsKt.trim((CharSequence) descRaw).toString()).put("categoryId", "22");
                List listSplit$default = KtCompat.split$default((CharSequence) tagsRaw, new String[]{","}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    try {
                        String str3 = string;
                        try {
                            if (((String) obj).length() > 0) {
                                arrayList2.add(obj);
                            }
                            string = str3;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                try {
                    ArrayList arrayList3 = arrayList2;
                    if (!arrayList3.isEmpty()) {
                        jSONObjectPut.put("tags", new JSONArray((Collection) arrayList3));
                    }
                    JSONObject jSONObjectPut2 = new JSONObject().put("snippet", jSONObjectPut).put("status", new JSONObject().put("privacyStatus", str2).put("selfDeclaredMadeForKids", false));
                    Request.Builder builderHeader = new Request.Builder().url("https://www.googleapis.com/upload/youtube/v3/videos?uploadType=resumable&part=snippet,status").header("Authorization", "Bearer " + strComponent1).header("X-Upload-Content-Length", String.valueOf(pickedPick.getFile().length())).header("X-Upload-Content-Type", pickedPick.getMime());
                    RequestBody.Companion companion = RequestBody.Companion;
                    String string3 = jSONObjectPut2.toString();
                    Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                    try {
                        try {
                            Request requestBuild = builderHeader.post(companion.create(string3, MediaType.Companion.get("application/json; charset=UTF-8"))).build();
                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            objectRef.element = "";
                            Response responseExecute = INSTANCE.getHttp().newCall(requestBuild).execute();
                            try {
                                Response response = responseExecute;
                                int iCode = response.code();
                                try {
                                    if (200 <= iCode && iCode < 300) {
                                        String strHeader$default = KtCompat.header$default(response, "Location", null, 2, null);
                                        T t = strHeader$default;
                                        if (strHeader$default == null) {
                                            t = "";
                                        }
                                        objectRef.element = t;
                                        Unit unit = Unit.INSTANCE;
                                        CloseableKt.closeFinally(responseExecute, null);
                                        if (((CharSequence) objectRef.element).length() == 0) {
                                            ActionResult actionResultFail3 = fail("YouTube ne upload link nahi diya");
                                            pickedPick.getFile().delete();
                                            return actionResultFail3;
                                        }
                                        Pair<Integer, String> pairSend = send(new Request.Builder().url((String) objectRef.element).header("Authorization", "Bearer " + strComponent1).put(fileBody(pickedPick)).build());
                                        int iIntValue = pairSend.component1().intValue();
                                        String strComponent3 = pairSend.component2();
                                        JSONObject jSONObjectJsonOf = jsonOf(strComponent3);
                                        String strOptString = jSONObjectJsonOf.optString("id");
                                        if (200 <= iIntValue && iIntValue < 300) {
                                            Intrinsics.checkNotNull(strOptString);
                                            if (strOptString.length() > 0) {
                                                actionResultFail = ok("YouTube par upload ho gayi (" + str2 + "): https://youtu.be/" + strOptString + " . Note: bina audit wale Google project ki uploads YouTube kabhi kabhi private hi rakhta hai.");
                                            } else {
                                                jSONObjectOptJSONObject = jSONObjectJsonOf.optJSONObject("error");
                                                if (jSONObjectOptJSONObject != null || (strTake = jSONObjectOptJSONObject.optString("message")) == null) {
                                                }
                                                actionResultFail = fail("YouTube upload error (" + iIntValue + "): " + strTake);
                                            }
                                        } else {
                                            jSONObjectOptJSONObject = jSONObjectJsonOf.optJSONObject("error");
                                            String strTake = jSONObjectOptJSONObject != null ? StringsKt.take(strComponent3, 220) : StringsKt.take(strComponent3, 220);
                                            actionResultFail = fail("YouTube upload error (" + iIntValue + "): " + strTake);
                                        }
                                        pickedPick.getFile().delete();
                                        return actionResultFail;
                                    }
                                    try {
                                        int iCode2 = response.code();
                                        ResponseBody responseBodyBody = response.body();
                                        String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                                        ActionResult actionResultFail4 = fail("YouTube upload start error (" + iCode2 + "): " + StringsKt.take(strString == null ? "" : strString, 220));
                                        CloseableKt.closeFinally(responseExecute, null);
                                        pickedPick.getFile().delete();
                                        return actionResultFail4;
                                    } catch (Throwable th4) {
                                        th = th4;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                            }
                            try {
                                throw th;
                            } catch (Throwable th7) {
                                CloseableKt.closeFinally(responseExecute, th);
                                throw th7;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                        }
                    } catch (Throwable th9) {
                        th = th9;
                    }
                } catch (Throwable th10) {
                    th = th10;
                }
            } catch (Throwable th11) {
                th = th11;
            }
        } catch (Throwable th12) {
            th = th12;
        }
        pickedPick.getFile().delete();
        throw th;
    }
}

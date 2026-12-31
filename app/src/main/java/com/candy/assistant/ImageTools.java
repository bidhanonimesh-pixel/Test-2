package com.candy.assistant;

import android.app.Activity;
import android.content.ClipData;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.accessibility.AccessibilityNodeInfo;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.KotlinVersion;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ImageTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 k2\u00020\u0001:\u0004hijkB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000fH\u0002J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J*\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0018H\u0002J\u0010\u0010 \u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010!\u001a\u00020\rH\u0002J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u0010&\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u000fH\u0002J\b\u0010'\u001a\u00020#H\u0002J*\u0010)\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010,\u001a\u00020-2\b\b\u0002\u0010.\u001a\u00020/H\u0002J\u0012\u00100\u001a\u0004\u0018\u00010*2\u0006\u00101\u001a\u000202H\u0002J\u0012\u00103\u001a\u0004\u0018\u0001042\u0006\u0010\u000e\u001a\u00020*H\u0002J\u001a\u00105\u001a\u0004\u0018\u00010*2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u000fH\u0002J\u0018\u00109\u001a\u00020\r2\u0006\u0010:\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020\u000fH\u0002J\b\u0010<\u001a\u00020\u000fH\u0002J\u0010\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\u000fH\u0002J(\u0010F\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010G\u001a\u00020\u000f2\u0006\u0010E\u001a\u00020\u000f2\u0006\u0010H\u001a\u00020/H\u0002J\u0016\u0010I\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u001a\u0010J\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000fH\u0002J\"\u0010K\u001a\u0004\u0018\u00010*2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010H\u001a\u00020/H\u0002J\u001a\u0010L\u001a\u0004\u0018\u00010*2\u0006\u0010H\u001a\u00020/2\u0006\u0010M\u001a\u00020/H\u0002J\"\u0010N\u001a\u0004\u0018\u00010*2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010H\u001a\u00020/H\u0002J\u0010\u0010O\u001a\u00020#2\u0006\u0010P\u001a\u00020\u001aH\u0002J6\u0010Q\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010*\u0012\u0004\u0012\u00020\u000f0R2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010S\u001a\u00020\u000f2\u0006\u0010H\u001a\u00020/H\u0002J\n\u0010T\u001a\u0004\u0018\u00010*H\u0002J&\u0010U\u001a\u0004\u0018\u00010V2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010W\u001a\u00020#H\u0002J&\u0010X\u001a\u0004\u0018\u00010Y2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010W\u001a\u00020#H\u0002J\n\u0010Z\u001a\u0004\u0018\u000104H\u0002J\u001e\u0010[\u001a\u0004\u0018\u00010*2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000fH\u0002J\b\u0010\\\u001a\u00020\rH\u0002J(\u0010]\u001a\u00020\r2\u0006\u0010^\u001a\u00020\u000f2\u0006\u0010_\u001a\u00020\u000f2\u0006\u0010`\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020-H\u0002J0\u0010a\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010S\u001a\u00020\u000f2\u0006\u0010b\u001a\u00020*2\u0006\u0010c\u001a\u00020\u000fH\u0002J\u001e\u0010d\u001a\u00020#2\u0006\u0010e\u001a\u00020/2\f\u0010f\u001a\b\u0012\u0004\u0012\u00020#0gH\u0002R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u000e\u0010(\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u001b\u0010=\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b?\u0010@¨\u0006l"}, d2 = {"Lcom/candy/assistant/ImageTools;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", AssistantState.OWNER_APP, "context0", "pm", "Landroid/content/pm/PackageManager;", "getPm", "()Landroid/content/pm/PackageManager;", "ok", "Lcom/candy/assistant/ActionResult;", "m", "", "fail", "execute", "name", "args", "Lorg/json/JSONObject;", "norm", "s", "labelsOf", "", "n", "Landroid/view/accessibility/AccessibilityNodeInfo;", "findAny", "svc", "Lcom/candy/assistant/CandyAccessibilityService;", "pkg", "labels", "brief", "needAccessibility", "launch", "", "intent", "Landroid/content/Intent;", "isInstalled", "hasMediaPermission", "permMsg", "queryImage", "Lcom/candy/assistant/ImageTools$Img;", "bucketLike", "nth", "", "sinceSec", "", "imageFor", "uri", "Landroid/net/Uri;", "thumbnail", "Landroid/graphics/Bitmap;", "saveToGallery", "bytes", "", "mime", "generateImage", "sourceRaw", "promptRaw", "geminiKey", "http", "Lokhttp3/OkHttpClient;", "getHttp", "()Lokhttp3/OkHttpClient;", "http$delegate", "Lkotlin/Lazy;", "geminiApiImage", "Lcom/candy/assistant/ImageTools$ApiResult;", "prompt", "generateViaApp", "source", "startSec", "lower", "findSaveButton", "pressDownload", "waitNewImage", "ms", "pressDownloadViaMenu", "longPress", "node", "saveLadder", "Lkotlin/Pair;", "label", "cropViewerToGallery", "bigImage", "Landroid/graphics/Rect;", "loose", "bigImageNode", "Lcom/candy/assistant/ImageTools$Big;", "screenshot", "cropImageToGallery", "saveScreenImage", "sendMedia", "appRaw", "contactRaw", "whichRaw", "shareToDirect", "media", "contact", "waitUntil", "timeoutMs", "cond", "Lkotlin/Function0;", "Img", "ApiResult", "Big", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class ImageTools {
    public static final String CHATGPT_PKG = "com.openai.chatgpt";
    public static final String GEMINI_PKG = "com.google.android.apps.bard";
    public static final String INSTAGRAM_PKG = "com.instagram.android";
    public static final String MESSENGER_PKG = "com.facebook.orca";
    public static final String PROMPT = "\n\nAI PICTURES: You CAN make pictures. When the user asks for a picture / photo / image to be made with ChatGPT or Gemini (or just 'pic banao'), call generate_image right away: source='chatgpt' if they said ChatGPT, otherwise 'gemini'; prompt = a clear, detailed English description of what they want. If they ask for YOUR OWN picture ('apni pic banao'), invent the description yourself: a cute, sweet young Indian girl with long dark hair and a warm smile, soft anime-style portrait. Never say you cannot make a picture or cannot use ChatGPT/Gemini; call the tool and report its real result. The tool saves the picture to the gallery by itself (Pictures/Candy). If the user is already looking at a picture in ChatGPT/Gemini and says 'save kar do', call save_screen_image_to_gallery. To SEND a picture: WhatsApp -> whatsapp_send_media(contact_name, media_type='photo', which='latest'); Instagram or Facebook -> send_media_to_contact(app='instagram' or 'facebook', contact_name, which='latest'). For 'abhi wali pic bhejo' after generating, the newest gallery picture is that one, so which='latest' is right. Ask for the person's name only if the user did not say it. Generating takes up to about 2 minutes: say one short line first (like 'ruko na, bana rahi hoon'), then call the tool. Only say it worked if the result says so; if it failed, tell the real reason in one short line.";
    private static volatile Uri lastImageUri;
    private final Context app;
    private final Context context0;

    /* JADX INFO: renamed from: http$delegate, reason: from kotlin metadata */
    private final Lazy http;
    private final String permMsg;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> IMAGE_MODELS = CollectionsKt.listOf(new String[]{"gemini-2.5-flash-image", "gemini-2.0-flash-preview-image-generation"});
    private static final List<String> SEND_LABELS = CollectionsKt.listOf(new String[]{"send", "send message", "send prompt", "submit", "भेजें"});
    private static final List<String> STOP_LABELS = CollectionsKt.listOf(new String[]{"stop", "stop generating", "stop response", "stop streaming", "stop creating", "stop image"});
    private static final List<String> DOWNLOAD_LABELS = CollectionsKt.listOf(new String[]{"download", "download image", "save", "save image", "save to gallery", "save to device", "save to photos", "download photo", "डाउनलोड", "सेव करें", "सहेजें"});
    private static final List<String> SAVE_WORDS = CollectionsKt.listOf(new String[]{"download", "save", "डाउनलोड", "सेव", "सहेज"});
    private static final List<String> SAVE_EXCLUDE = CollectionsKt.listOf(new String[]{"saved", "memory", "memories", "chat", "history", "draft", "later", "share", "bookmark", "favorite", "favourite"});
    private static final List<String> MORE_LABELS = CollectionsKt.listOf(new String[]{"more options", "more", "options", "menu", "actions", "image options", "more actions", "अधिक विकल्प"});
    private static final List<String> SEARCH_LABELS = CollectionsKt.listOf(new String[]{"search", "खोजें"});
    private static final List<String> DIRECT_LABELS = CollectionsKt.listOf(new String[]{"send in direct", "send as message", "direct", "message", "messages", "send message"});
    private static final List<String> SENT_LABELS = CollectionsKt.listOf(new String[]{"sent", "undo", "sent!"});
    private static final Set<String> NAMES = SetsKt.setOf(new String[]{"generate_image", "save_screen_image_to_gallery", "send_media_to_contact"});

    public ImageTools(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.app = applicationContext;
        this.context0 = context;
        this.permMsg = "Photos/media permission chahiye. Candy app me permission popup dikha diya hai (ya Settings > Apps > Candy > Permissions > Photos). User Allow kare aur dobara bole.";
        this.http = LazyKt.lazy(new Function0() { // from class: com.candy.assistant.ImageTools$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ImageTools.http_delegate$lambda$23();
            }
        });
    }

    private final PackageManager getPm() {
        PackageManager packageManager = this.app.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        return packageManager;
    }

    private final ActionResult ok(String m) {
        return new ActionResult(true, m);
    }

    private final ActionResult fail(String m) {
        return new ActionResult(false, m);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ActionResult execute(String name, JSONObject args) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
        switch (name.hashCode()) {
            case -1777043951:
                if (name.equals("generate_image")) {
                    String strOptString = args.optString("source");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String strOptString2 = args.optString("prompt");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    return generateImage(strOptString, strOptString2);
                }
                return null;
            case -1690267282:
                if (name.equals("send_media_to_contact")) {
                    String strOptString3 = args.optString(AssistantState.OWNER_APP);
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    String strOptString4 = args.optString("contact_name");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    String strOptString5 = args.optString("which", "latest");
                    Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                    return sendMedia(strOptString3, strOptString4, strOptString5, args.optInt("nth", 1));
                }
                return null;
            case 1729674659:
                if (name.equals("save_screen_image_to_gallery")) {
                    return saveScreenImage();
                }
                return null;
            default:
                return null;
        }
        } catch (InterruptedException | IOException _e) {
            return fail("Image action failed: " + _e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ImageTools.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/candy/assistant/ImageTools$Img;", "", "uri", "Landroid/net/Uri;", "name", "", "mime", "addedSec", "", "<init>", "(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;J)V", "getUri", "()Landroid/net/Uri;", "getName", "()Ljava/lang/String;", "getMime", "getAddedSec", "()J", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    static final class Img {
        private final long addedSec;
        private final String mime;
        private final String name;
        private final Uri uri;

        public Img(Uri uri, String name, String mime, long addedSec) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(mime, "mime");
            this.uri = uri;
            this.name = name;
            this.mime = mime;
            this.addedSec = addedSec;
        }

        public final long getAddedSec() {
            return this.addedSec;
        }

        public final String getMime() {
            return this.mime;
        }

        public final String getName() {
            return this.name;
        }

        public final Uri getUri() {
            return this.uri;
        }
    }

    private final String norm(String s) {
        CharSequence $this$filter$iv = s.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue($this$filter$iv, "toLowerCase(...)");
        CharSequence $this$filterTo$iv$iv = $this$filter$iv;
        StringBuilder destination$iv$iv = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (Character.isLetterOrDigit(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String string = ((StringBuilder) destination$iv$iv).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final List<String> labelsOf(AccessibilityNodeInfo n) {
        String string;
        String it;
        String string2;
        String it2;
        ArrayList out = new ArrayList(2);
        CharSequence text = n.getText();
        if (text != null && (string2 = text.toString()) != null && (it2 = StringsKt.trim((CharSequence) string2).toString()) != null) {
            if (!(it2.length() > 0)) {
                it2 = null;
            }
            if (it2 != null) {
                out.add(it2);
            }
        }
        CharSequence contentDescription = n.getContentDescription();
        if (contentDescription != null && (string = contentDescription.toString()) != null && (it = StringsKt.trim((CharSequence) string).toString()) != null) {
            String it3 = it.length() > 0 ? it : null;
            if (it3 != null) {
                out.add(it3);
            }
        }
        return out;
    }

    private final AccessibilityNodeInfo findAny(CandyAccessibilityService svc, String pkg, List<String> labels) {
        Object element$iv;
        AccessibilityNodeInfo it;
        List<String> $this$map$iv = labels;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it2 = (String) item$iv$iv;
            String lowerCase = StringsKt.trim((CharSequence) it2).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            destination$iv$iv.add(lowerCase);
        }
        final List wanted = (List) destination$iv$iv;
        List<AccessibilityNodeInfo> listFindNodes = svc.findNodes(pkg, new Function1() { // from class: com.candy.assistant.ImageTools$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ImageTools.findAny$lambda$7(ImageTools.this, wanted, (AccessibilityNodeInfo) obj));
            }
        });
        List<AccessibilityNodeInfo> $this$firstOrNull$iv = listFindNodes;
        Iterator it3 = $this$firstOrNull$iv.iterator();
        do {
            if (!it3.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it3.next();
            it = (AccessibilityNodeInfo) element$iv;
        } while (!it.isVisibleToUser());
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) element$iv;
        return accessibilityNodeInfo == null ? (AccessibilityNodeInfo) CollectionsKt.firstOrNull((List) listFindNodes) : accessibilityNodeInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean findAny$lambda$7(ImageTools this$0, List $wanted, AccessibilityNodeInfo n) {
        Intrinsics.checkNotNullParameter(n, "n");
        Iterable $this$any$iv = this$0.labelsOf(n);
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String l = (String) element$iv;
            String lowerCase = l.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if ($wanted.contains(lowerCase)) {
                return true;
            }
        }
        return false;
    }

    private final String brief(CandyAccessibilityService svc) {
        String strCurrentPackage = svc.currentPackage();
        if (strCurrentPackage == null) {
            strCurrentPackage = "?";
        }
        return "app=" + strCurrentPackage + " | " + svc.readScreen(300);
    }

    private final ActionResult needAccessibility() {
        boolean opened = AccessibilityHealth.INSTANCE.openSettingsIfOff(this.app);
        return fail(CandyAccessibilityService.INSTANCE.explain(this.app) + (opened ? " Accessibility settings khol di hain. User ko yehi bolo." : " User ko bolo Candy menu > Phone control me status dekhe."));
    }

    private final boolean launch(Intent intent) {
        CandyOverlayService.INSTANCE.hideOrb(this.app);
        intent.addFlags(268435456);
        try {
            CandyAccessibilityService companion = CandyAccessibilityService.INSTANCE.getInstance();
            Context starter = companion != null ? companion : this.app;
            starter.startActivity(intent);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private final boolean isInstalled(String pkg) {
        try {
            getPm().getPackageInfo(pkg, 0);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        } catch (Exception e2) {
            return false;
        }
    }

    private final boolean hasMediaPermission() {
        final String perm = Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_IMAGES" : "android.permission.READ_EXTERNAL_STORAGE";
        if (this.app.checkSelfPermission(perm) == 0) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 34 && this.app.checkSelfPermission("android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0) {
            return true;
        }
        Context context = this.context0;
        final Activity act = context instanceof Activity ? (Activity) context : null;
        if (act != null) {
            act.runOnUiThread(new Runnable() { // from class: com.candy.assistant.ImageTools$$ExternalSyntheticLambda12
                @Override // java.lang.Runnable
                public final void run() {
                    ImageTools.hasMediaPermission$lambda$10$lambda$9(act, perm);
                }
            });
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hasMediaPermission$lambda$10$lambda$9(Activity $act, String $perm) {
        try {
            $act.requestPermissions(new String[]{$perm}, 93);
        } catch (Exception e) {
        }
    }

    static /* synthetic */ Img queryImage$default(ImageTools imageTools, String str, int i, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        if ((i2 & 2) != 0) {
            i = 1;
        }
        if ((i2 & 4) != 0) {
            j = 0;
        }
        return imageTools.queryImage(str, i, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Img queryImage(String bucketLike, int nth, long sinceSec) {
        Uri uri;
        String[] strArr;
        Throwable th;
        Uri base = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        char c = 3;
        String[] cols = {"_id", "_display_name", "mime_type", "date_added"};
        ArrayList sel = new ArrayList();
        ArrayList sa = new ArrayList();
        if (bucketLike != null) {
            sel.add("bucket_display_name LIKE ?");
            sa.add(bucketLike);
        }
        if (sinceSec > 0) {
            sel.add("date_added >= ?");
            sa.add(String.valueOf(sinceSec));
        }
        try {
            ContentResolver contentResolver = this.app.getContentResolver();
            String strJoinToString$default = sel.isEmpty() ? null : KtCompat.joinToString$default(sel, " AND ", null, null, 0, null, null, 62, null);
            if (sa.isEmpty()) {
                strArr = null;
            } else {
                ArrayList $this$toTypedArray$iv = sa;
                strArr = (String[]) $this$toTypedArray$iv.toArray(new String[0]);
            }
            uri = base;
            Cursor cursorQuery = contentResolver.query(uri, cols, strJoinToString$default, strArr, "date_added DESC");
            if (cursorQuery == null) {
                return null;
            }
            try {
                Cursor cursor = cursorQuery;
                try {
                    Cursor c2 = cursor;
                    int i = 0;
                    Img found = null;
                    while (found == null) {
                        try {
                            if (!c2.moveToNext()) {
                                break;
                            }
                            i++;
                            try {
                                if (i == RangesKt.coerceAtLeast(nth, 1)) {
                                    ArrayList sel2 = sel;
                                    try {
                                        Uri uriWithAppendedId = ContentUris.withAppendedId(base, c2.getLong(0));
                                        Intrinsics.checkNotNullExpressionValue(uriWithAppendedId, "withAppendedId(...)");
                                        String string = c2.getString(1);
                                        String str = "";
                                        String str2 = string == null ? "" : string;
                                        String string2 = c2.getString(2);
                                        if (string2 != null) {
                                            str = string2;
                                        }
                                        String str3 = str;
                                        if (StringsKt.isBlank(str3)) {
                                            str3 = "image/jpeg";
                                        }
                                        found = new Img(uriWithAppendedId, str2, str3, c2.getLong(3));
                                        c = 3;
                                        sel = sel2;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        uri = null;
                                        try {
                                            throw th;
                                        } catch (Throwable th3) {
                                            CloseableKt.closeFinally(cursor, th);
                                            throw th3;
                                        }
                                    }
                                } else {
                                    sel = sel;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                th = th;
                                uri = null;
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    }
                    CloseableKt.closeFinally(cursor, null);
                    return found;
                } catch (Throwable th6) {
                    uri = null;
                    th = th6;
                }
            } catch (Exception e) {
            }
        } catch (Exception e2) {
            return null;
        }
        return null;
    }

    private final Img imageFor(Uri uri) {
        Img img = null;
        try {
            Cursor cursorQuery = this.app.getContentResolver().query(uri, new String[]{"_display_name", "mime_type", "date_added"}, null, null, null);
            if (cursorQuery == null) {
                return null;
            }
            Cursor cursor = cursorQuery;
            try {
                Cursor c = cursor;
                if (c.moveToFirst()) {
                    String string = c.getString(0);
                    String str = "";
                    String str2 = string == null ? "" : string;
                    String string2 = c.getString(1);
                    if (string2 != null) {
                        str = string2;
                    }
                    String str3 = str;
                    if (StringsKt.isBlank(str3)) {
                        str3 = "image/jpeg";
                    }
                    img = new Img(uri, str2, str3, c.getLong(2));
                } else {
                    img = null;
                }
                CloseableKt.closeFinally(cursor, null);
                return img;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            return null;
        }
    }

    private final Bitmap thumbnail(Img m) {
        try {
            BitmapFactory.Options o = new BitmapFactory.Options();
            o.inJustDecodeBounds = true;
            InputStream inputStreamOpenInputStream = this.app.getContentResolver().openInputStream(m.getUri());
            if (inputStreamOpenInputStream != null) {
                InputStream inputStream = inputStreamOpenInputStream;
                try {
                    InputStream it = inputStream;
                    BitmapFactory.decodeStream(it, null, o);
                    CloseableKt.closeFinally(inputStream, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(inputStream, th);
                        throw th2;
                    }
                }
            }
            int s = 1;
            while (true) {
                if (o.outWidth / s <= 800 && o.outHeight / s <= 800) {
                    break;
                }
                s *= 2;
            }
            BitmapFactory.Options o2 = new BitmapFactory.Options();
            o2.inSampleSize = s;
            InputStream inputStreamOpenInputStream2 = this.app.getContentResolver().openInputStream(m.getUri());
            if (inputStreamOpenInputStream2 == null) {
                return null;
            }
            InputStream inputStream2 = inputStreamOpenInputStream2;
            try {
                InputStream it2 = inputStream2;
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(it2, null, o2);
                CloseableKt.closeFinally(inputStream2, null);
                return bitmapDecodeStream;
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(inputStream2, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            return null;
        }
    }

    private final Img saveToGallery(byte[] bytes, String mime) {
        Uri uriInsert;
        String str = "png";
        if (!KtCompat.contains$default((CharSequence) mime, (CharSequence) "png", false, 2, (Object) null)) {
            str = "webp";
            if (!KtCompat.contains$default((CharSequence) mime, (CharSequence) "webp", false, 2, (Object) null)) {
                str = "jpg";
            }
        }
        String ext = str;
        String name = "candy_ai_" + System.currentTimeMillis() + "." + ext;
        ContentValues $this$saveToGallery_u24lambda_u2419 = new ContentValues();
        $this$saveToGallery_u24lambda_u2419.put("_display_name", name);
        $this$saveToGallery_u24lambda_u2419.put("mime_type", mime);
        boolean z = true;
        if (Build.VERSION.SDK_INT >= 29) {
            $this$saveToGallery_u24lambda_u2419.put("relative_path", "Pictures/Candy");
            $this$saveToGallery_u24lambda_u2419.put("is_pending", (Integer) 1);
        }
        ContentResolver cr = this.app.getContentResolver();
        try {
            uriInsert = cr.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, $this$saveToGallery_u24lambda_u2419);
        } catch (Exception e) {
            uriInsert = null;
        }
        if (uriInsert == null) {
            return null;
        }
        Uri uri = uriInsert;
        try {
            OutputStream outputStreamOpenOutputStream = cr.openOutputStream(uri);
            if (outputStreamOpenOutputStream != null) {
                try {
                    OutputStream outputStream = outputStreamOpenOutputStream;
                    try {
                        OutputStream it = outputStream;
                        try {
                            it.write(bytes);
                            CloseableKt.closeFinally(outputStream, null);
                        } catch (Throwable th) {
                            Throwable th2 = null;
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                CloseableKt.closeFinally(outputStream, th2);
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        z = false;
                    }
                } catch (Exception e2) {
                    z = false;
                }
            } else {
                z = false;
            }
        } catch (Exception e3) {
        }
        boolean wrote = z;
        if (!wrote) {
            try {
                cr.delete(uri, null, null);
            } catch (Exception e4) {
            }
            return null;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                ContentValues $this$saveToGallery_u24lambda_u2421 = new ContentValues();
                $this$saveToGallery_u24lambda_u2421.put("is_pending", (Integer) 0);
                Unit unit = Unit.INSTANCE;
                cr.update(uri, $this$saveToGallery_u24lambda_u2421, null, null);
            } catch (Exception e5) {
            }
        }
        Img imgImageFor = imageFor(uri);
        return imgImageFor == null ? new Img(uri, name, mime, System.currentTimeMillis() / ((long) 1000)) : imgImageFor;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0054  */
    private final ActionResult generateImage(String sourceRaw, String promptRaw) throws InterruptedException, IOException {
        String str;
        String apiNote;
        String prompt = StringsKt.trim((CharSequence) promptRaw).toString();
        if (prompt.length() == 0) {
            return fail("prompt khali hai: user se poochho ki kaisi picture chahiye.");
        }
        String lowerCase = sourceRaw.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (KtCompat.contains$default((CharSequence) lowerCase, (CharSequence) "chat", false, 2, (Object) null)) {
            str = "chatgpt";
        } else {
            String lowerCase2 = sourceRaw.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (KtCompat.contains$default((CharSequence) lowerCase2, (CharSequence) "gpt", false, 2, (Object) null)) {
                str = "chatgpt";
            } else {
                str = "gemini";
            }
        }
        String source = str;
        if (!hasMediaPermission()) {
            return fail(this.permMsg);
        }
        long startSec = (System.currentTimeMillis() / ((long) 1000)) - ((long) 2);
        if (!Intrinsics.areEqual(source, "gemini")) {
            apiNote = "";
        } else {
            ApiResult r = geminiApiImage(prompt);
            if (r.getImg() != null) {
                lastImageUri = r.getImg().getUri();
                return ok("Gemini se picture ban gayi aur gallery me (Pictures/Candy) save ho gayi: " + r.getImg().getName() + ". Ab user ko ek chhoti khush si line me batao. Bhejni ho to whatsapp_send_media (which='latest') ya send_media_to_contact use karo.");
            }
            String apiNote2 = "Gemini API se nahi bani (" + r.getError() + "), isliye Gemini app se try kiya. ";
            apiNote = apiNote2;
        }
        CandyAccessibilityService svc = CandyAccessibilityService.INSTANCE.awaitInstance(AssistantStateMachine.STOP_TIMEOUT_MS);
        if (svc == null) {
            return needAccessibility();
        }
        ActionResult r2 = generateViaApp(svc, source, prompt, startSec);
        if (r2.getOk()) {
            return r2;
        }
        return new ActionResult(false, apiNote + r2.getMessage());
    }

    /* JADX INFO: compiled from: ImageTools.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/candy/assistant/ImageTools$ApiResult;", "", "img", "Lcom/candy/assistant/ImageTools$Img;", "error", "", "<init>", "(Lcom/candy/assistant/ImageTools$Img;Ljava/lang/String;)V", "getImg", "()Lcom/candy/assistant/ImageTools$Img;", "getError", "()Ljava/lang/String;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    private static final class ApiResult {
        private final String error;
        private final Img img;

        public ApiResult(Img img, String error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.img = img;
            this.error = error;
        }

        public final String getError() {
            return this.error;
        }

        public final Img getImg() {
            return this.img;
        }
    }

    private final String geminiKey() {
        String saved = this.app.getSharedPreferences("mira_settings", 0).getString("gemini_api_key", "");
        if (saved == null) {
            saved = "";
        }
        String $this$filter$iv = StringsKt.isBlank(saved) ? "" : saved;
        String $this$filterTo$iv$iv = $this$filter$iv;
        StringBuilder destination$iv$iv = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if ((CharsKt.isWhitespace(element$iv$iv) || element$iv$iv == '\"' || element$iv$iv == '\'') ? false : true) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String string = ((StringBuilder) destination$iv$iv).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final OkHttpClient getHttp() {
        return (OkHttpClient) this.http.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient http_delegate$lambda$23() {
        return new OkHttpClient.Builder().connectTimeout(15L, TimeUnit.SECONDS).readTimeout(90L, TimeUnit.SECONDS).callTimeout(100L, TimeUnit.SECONDS).build();
    }

    /* JADX WARN: Code duplicated, block: B:137:0x0373  */
    private final ApiResult geminiApiImage(String prompt) throws IOException {
        String block;
        String message;
        Throwable th;
        String strString;
        String msg;
        String block2;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        String str = "parts";
        String key = geminiKey();
        if (!StringsKt.isBlank(key)) {
            String str2 = null;
            if (!KtCompat.startsWith$default(key, "PASTE_", false, 2, (Object) null)) {
                String str3 = "unknown";
                for (String model : IMAGE_MODELS) {
                    try {
                        try {
                            try {
                                JSONObject body = new JSONObject().put("contents", new JSONArray().put(new JSONObject().put(str, new JSONArray().put(new JSONObject().put("text", "Generate an image: " + prompt))))).put("generationConfig", new JSONObject().put("responseModalities", new JSONArray().put("TEXT").put("IMAGE")));
                                Request.Builder builderHeader = new Request.Builder().url("https://generativelanguage.googleapis.com/v1beta/models/" + model + ":generateContent").header("x-goog-api-key", key);
                                RequestBody.Companion companion = RequestBody.Companion;
                                String string = body.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                Request req = builderHeader.post(companion.create(string, MediaType.Companion.get("application/json"))).build();
                                Response responseExecute = getHttp().newCall(req).execute();
                                try {
                                    Response resp = responseExecute;
                                    ResponseBody responseBodyBody = resp.body();
                                    if (responseBodyBody != null) {
                                        try {
                                            strString = responseBodyBody.string();
                                        } catch (Throwable th2) {
                                            str = str;
                                            key = key;
                                            block = null;
                                            th = th2;
                                            try {
                                                throw th;
                                            } catch (Throwable th3) {
                                                CloseableKt.closeFinally(responseExecute, th);
                                                throw th3;
                                            }
                                        }
                                    } else {
                                        strString = null;
                                    }
                                    if (strString == null) {
                                        strString = "";
                                    }
                                    String text = strString;
                                    if (resp.isSuccessful()) {
                                        key = key;
                                        JSONObject root = new JSONObject(text);
                                        JSONObject jSONObjectOptJSONObject3 = root.optJSONObject("promptFeedback");
                                        String block3 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("blockReason") : null;
                                        if (block3 == null) {
                                            block3 = "";
                                        }
                                        if (StringsKt.isBlank(block3)) {
                                            JSONArray jSONArrayOptJSONArray = root.optJSONArray("candidates");
                                            JSONArray parts = (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("content")) == null) ? null : jSONObjectOptJSONObject2.optJSONArray(str);
                                            if (parts == null) {
                                                block = null;
                                                str3 = model + ": khali jawab";
                                                str = str;
                                            } else {
                                                int i = 0;
                                                int length = parts.length();
                                                while (true) {
                                                    if (i >= length) {
                                                        str = str;
                                                        block = null;
                                                        str3 = model + ": jawab me picture nahi thi";
                                                        break;
                                                    }
                                                    JSONObject p = parts.optJSONObject(i);
                                                    if (p == null) {
                                                        str = str;
                                                        block2 = block3;
                                                    } else {
                                                        str = str;
                                                        try {
                                                            block2 = block3;
                                                            JSONObject inline = p.optJSONObject("inlineData");
                                                            if (inline != null || (inline = p.optJSONObject("inline_data")) != null) {
                                                                String data = inline.optString("data");
                                                                Intrinsics.checkNotNull(data);
                                                                if (!StringsKt.isBlank(data)) {
                                                                    try {
                                                                        String strOptString = inline.optString("mimeType");
                                                                        if (StringsKt.isBlank(strOptString)) {
                                                                            String strOptString2 = inline.optString("mime_type");
                                                                            if (StringsKt.isBlank(strOptString2)) {
                                                                                strOptString2 = "image/png";
                                                                            }
                                                                            strOptString = strOptString2;
                                                                        }
                                                                        String mime = strOptString;
                                                                        byte[] bytes = Base64.decode(data, 0);
                                                                        Intrinsics.checkNotNull(bytes);
                                                                        Intrinsics.checkNotNull(mime);
                                                                        try {
                                                                            Img saved = saveToGallery(bytes, mime);
                                                                            if (saved == null) {
                                                                                str3 = model + ": gallery me save nahi ho payi";
                                                                                block = null;
                                                                                break;
                                                                            }
                                                                            ApiResult apiResult = new ApiResult(saved, "");
                                                                            try {
                                                                                CloseableKt.closeFinally(responseExecute, null);
                                                                                return apiResult;
                                                                            } catch (Exception e) {
                                                                                e = e;
                                                                                block = null;
                                                                                String simpleName = e.getClass().getSimpleName();
                                                                                message = e.getMessage();
                                                                                if (message == null) {
                                                                                    message = "";
                                                                                }
                                                                                str3 = model + ": " + simpleName + " " + StringsKt.take(message, 80);
                                                                                str2 = block;
                                                                                key = key;
                                                                                str = str;
                                                                            }
                                                                        } catch (Throwable th4) {
                                                                            th = th4;
                                                                            th = th;
                                                                            block = null;
                                                                            throw th;
                                                                        }
                                                                    } catch (Throwable th5) {
                                                                        th = th5;
                                                                    }
                                                                }
                                                            }
                                                        } catch (Throwable th6) {
                                                            block = null;
                                                            th = th6;
                                                        }
                                                    }
                                                    i++;
                                                    length = length;
                                                    str = str;
                                                    parts = parts;
                                                }
                                            }
                                        } else {
                                            String str4 = model + ": prompt blocked (" + block3 + ")";
                                            block = null;
                                            str = str;
                                            str3 = str4;
                                        }
                                        Object lastErr = Unit.INSTANCE;
                                        CloseableKt.closeFinally(responseExecute, null);
                                        str2 = block;
                                        key = key;
                                        str = str;
                                    } else {
                                        try {
                                            JSONObject jSONObjectOptJSONObject4 = new JSONObject(text).optJSONObject("error");
                                            msg = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("message") : null;
                                            if (msg == null) {
                                                msg = "";
                                            }
                                        } catch (Exception e2) {
                                            msg = "";
                                        }
                                        try {
                                            key = key;
                                            try {
                                                try {
                                                    block = null;
                                                    str3 = model + ": HTTP " + resp.code() + " " + StringsKt.take(msg, 100);
                                                    str = str;
                                                    try {
                                                        Object lastErr2 = Unit.INSTANCE;
                                                        try {
                                                            CloseableKt.closeFinally(responseExecute, null);
                                                            str2 = block;
                                                            key = key;
                                                            str = str;
                                                        } catch (Exception e3) {
                                                            Exception e = e3;
                                                            String simpleName2 = e.getClass().getSimpleName();
                                                            message = e.getMessage();
                                                            if (message == null) {
                                                                message = "";
                                                            }
                                                            str3 = model + ": " + simpleName2 + " " + StringsKt.take(message, 80);
                                                            str2 = block;
                                                            key = key;
                                                            str = str;
                                                        }
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        throw th;
                                                    }
                                                } catch (Throwable th8) {
                                                    block = null;
                                                    str = str;
                                                    th = th8;
                                                    throw th;
                                                }
                                            } catch (Throwable th9) {
                                                block = null;
                                                str = str;
                                                th = th9;
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            block = null;
                                            th = th;
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                    block = null;
                                }
                            } catch (Exception e4) {
                                Exception e = e4;
                                str = str;
                                key = key;
                                block = null;
                                String simpleName3 = e.getClass().getSimpleName();
                                message = e.getMessage();
                                if (message == null) {
                                    message = "";
                                }
                                str3 = model + ": " + simpleName3 + " " + StringsKt.take(message, 80);
                                str2 = block;
                                key = key;
                                str = str;
                            }
                        } catch (Exception e5) {
                            Exception e = e5;
                        }
                    } catch (Exception e6) {
                        Exception e = e6;
                        str = str;
                        key = key;
                        block = str2;
                    }
                }
                return new ApiResult(null, str3);
            }
        }
        return new ApiResult(null, "API key set nahi hai");
    }

    private final ActionResult generateViaApp(final CandyAccessibilityService svc, String source, String prompt, long startSec) throws InterruptedException {
        int stable;
        Rect r;
        final String pkg = Intrinsics.areEqual(source, "chatgpt") ? CHATGPT_PKG : GEMINI_PKG;
        String label = Intrinsics.areEqual(source, "chatgpt") ? "ChatGPT" : "Gemini";
        Intent li = getPm().getLaunchIntentForPackage(pkg);
        if (li == null) {
            return fail(label + " app is phone me install nahi hai.");
        }
        if (!launch(li)) {
            return fail(label + " app khul nahi payi.");
        }
        if (!svc.waitForPackage(pkg, 14000L)) {
            return fail(label + " app screen par nahi aayi.");
        }
        Thread.sleep(1800L);
        long j = 9000;
        AccessibilityNodeInfo field = svc.waitFor(9000L, new Function0() { // from class: com.candy.assistant.ImageTools$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return svc.findEditable(pkg);
            }
        });
        if (field == null) {
            return fail(label + " me message box nahi mila (login / koi popup ho sakta hai). Screen: " + brief(svc));
        }
        if (!svc.setTextRobust(field, "Generate an image: " + prompt)) {
            return fail(label + " ke message box me prompt type nahi ho paya.");
        }
        Thread.sleep(700L);
        AccessibilityNodeInfo send = svc.waitFor(6000L, new Function0() { // from class: com.candy.assistant.ImageTools$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ImageTools.generateViaApp$lambda$28(ImageTools.this, svc, pkg);
            }
        });
        if (send == null) {
            return fail(label + " me Send button nahi mila, isliye kuch bheja nahi gaya. Screen: " + brief(svc));
        }
        if (!svc.press(send)) {
            return fail(label + " ka Send button dab nahi paya.");
        }
        long sentAt = System.currentTimeMillis();
        long deadline = sentAt + 170000;
        int stable2 = 0;
        Rect lastRect = null;
        while (true) {
            if (System.currentTimeMillis() >= deadline) {
                stable = stable2;
                break;
            }
            Thread.sleep(ToolScheduler.DUPLICATE_WINDOW_MS);
            if (System.currentTimeMillis() - sentAt >= j) {
                boolean generating = findAny(svc, pkg, STOP_LABELS) != null;
                if (generating) {
                    r = null;
                } else {
                    r = bigImage(svc, pkg, System.currentTimeMillis() - sentAt > 70000);
                }
                if (r == null || lastRect == null || !Intrinsics.areEqual(r, lastRect)) {
                    stable2 = r != null ? 1 : 0;
                } else {
                    stable2++;
                }
                lastRect = r;
                if (stable2 >= 3) {
                    stable = stable2;
                    break;
                }
                j = 9000;
            } else {
                j = 9000;
            }
        }
        if (stable < 3) {
            return fail(label + " se picture 2-3 minute me ready nahi dikhi (ya app me image generation limit / login ka masla ho sakta hai). Screen: " + brief(svc));
        }
        Pair<Img, String> pairSaveLadder = saveLadder(svc, pkg, label, startSec);
        Img saved = pairSaveLadder.component1();
        String how = pairSaveLadder.component2();
        if (saved == null) {
            return fail(label + " me picture ban gayi par gallery me save nahi ho payi: app ka Download button nahi mila aur screen se crop bhi nahi hua. Picture ChatGPT/Gemini me khuli hui hai, user use khud save kar sakta hai. Screen: " + brief(svc));
        }
        lastImageUri = saved.getUri();
        return ok(label + " se picture ban gayi aur gallery me save ho gayi (" + how + "): " + saved.getName() + " (gallery se verify). Ab user ko ek chhoti khush si line me batao. Bhejni ho to whatsapp_send_media (which='latest') ya send_media_to_contact use karo.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AccessibilityNodeInfo generateViaApp$lambda$28(ImageTools this$0, CandyAccessibilityService $svc, String $pkg) {
        return this$0.findAny($svc, $pkg, SEND_LABELS);
    }

    private final List<String> lower(AccessibilityNodeInfo n) {
        Iterable $this$map$iv = labelsOf(n);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            String lowerCase = it.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            destination$iv$iv.add(lowerCase);
        }
        return (List) destination$iv$iv;
    }

    private final AccessibilityNodeInfo findSaveButton(CandyAccessibilityService svc, String pkg) {
        Object obj;
        Object element$iv;
        AccessibilityNodeInfo it;
        Iterable iterableFindNodes = svc.findNodes(pkg, new Function1() { // from class: com.candy.assistant.ImageTools$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(ImageTools.findSaveButton$lambda$33(ImageTools.this, (AccessibilityNodeInfo) obj2));
            }
        });
        Iterable $this$firstOrNull$iv = iterableFindNodes;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            obj = null;
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (AccessibilityNodeInfo) element$iv;
        } while (!(it.isVisibleToUser() && !it.isEditable()));
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) element$iv;
        if (accessibilityNodeInfo != null) {
            return accessibilityNodeInfo;
        }
        Iterable $this$firstOrNull$iv2 = iterableFindNodes;
        for (Object element$iv2 : $this$firstOrNull$iv2) {
            if (!((AccessibilityNodeInfo) element$iv2).isEditable()) {
                obj = element$iv2;
                break;
            }
        }
        return (AccessibilityNodeInfo) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:45:0x00c2 A[LOOP:0: B:8:0x0022->B:45:0x00c2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c0 A[SYNTHETIC] */
    public static final boolean findSaveButton$lambda$33(ImageTools this$0, AccessibilityNodeInfo n) {
        Iterable $this$any$iv;
        boolean z = false;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(n, "n");
        Iterable $this$any$iv2 = this$0.lower(n);
        if (($this$any$iv2 instanceof Collection) && ((Collection) $this$any$iv2).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv2) {
            String l = (String) element$iv;
            if (l.length() <= 32) {
                Iterable $this$any$iv3 = SAVE_WORDS;
                if (($this$any$iv3 instanceof Collection) && ((Collection) $this$any$iv3).isEmpty()) {
                    $this$any$iv = $this$any$iv2;
                    z2 = false;
                } else {
                    Iterator it = $this$any$iv3.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            $this$any$iv = $this$any$iv2;
                            z2 = false;
                            break;
                        }
                        Object element$iv2 = it.next();
                        String it2 = (String) element$iv2;
                        $this$any$iv = $this$any$iv2;
                        if (KtCompat.contains$default((CharSequence) l, (CharSequence) it2, false, 2, (Object) null)) {
                            z2 = true;
                            break;
                        }
                        $this$any$iv2 = $this$any$iv;
                    }
                }
                if (z2) {
                    Iterable $this$none$iv = SAVE_EXCLUDE;
                    if (($this$none$iv instanceof Collection) && ((Collection) $this$none$iv).isEmpty()) {
                        z3 = true;
                    } else {
                        Iterator it3 = $this$none$iv.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                z3 = true;
                                break;
                            }
                            Object element$iv3 = it3.next();
                            String it4 = (String) element$iv3;
                            Iterable $this$none$iv2 = $this$none$iv;
                            if (KtCompat.contains$default((CharSequence) l, (CharSequence) it4, false, 2, (Object) null)) {
                                z3 = false;
                                break;
                            }
                            $this$none$iv = $this$none$iv2;
                        }
                    }
                    z = z3;
                }
                if (z) {
                    return true;
                }
                $this$any$iv2 = $this$any$iv;
            } else {
                $this$any$iv = $this$any$iv2;
            }
            if (z) {
                return true;
            }
            $this$any$iv2 = $this$any$iv;
        }
        return false;
    }

    private final Img pressDownload(CandyAccessibilityService svc, String pkg, long startSec) {
        try {
            AccessibilityNodeInfo btn = findSaveButton(svc, pkg);
            if (!(btn == null && (btn = findAny(svc, pkg, DOWNLOAD_LABELS)) == null) && svc.press(btn)) {
                return waitNewImage(startSec, 9000L);
            }
        } catch (InterruptedException _e) {
            Thread.currentThread().interrupt();
        }
        return null;
    }

    private final Img waitNewImage(long startSec, long ms) throws InterruptedException {
        long end = System.currentTimeMillis() + ms;
        while (System.currentTimeMillis() < end) {
            Thread.sleep(500L);
            Img it = queryImage$default(this, null, 0, startSec, 3, null);
            if (it != null) {
                return it;
            }
        }
        return null;
    }

    private final Img pressDownloadViaMenu(CandyAccessibilityService svc, String pkg, long startSec) throws InterruptedException {
        AccessibilityNodeInfo more = findAny(svc, pkg, MORE_LABELS);
        if (more == null || !svc.press(more)) {
            return null;
        }
        Thread.sleep(1200L);
        Img r = pressDownload(svc, pkg, startSec);
        if (r == null) {
            svc.performGlobal("back");
        }
        return r;
    }

    private final boolean longPress(AccessibilityNodeInfo node) {
        AccessibilityNodeInfo cur = node;
        for (int d = 0; cur != null && d < 6; d++) {
            if (cur.isLongClickable() && cur.performAction(32)) {
                return true;
            }
            cur = cur.getParent();
        }
        return false;
    }

    /* JADX INFO: compiled from: ImageTools.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/candy/assistant/ImageTools$Big;", "", "rect", "Landroid/graphics/Rect;", "node", "Landroid/view/accessibility/AccessibilityNodeInfo;", "<init>", "(Landroid/graphics/Rect;Landroid/view/accessibility/AccessibilityNodeInfo;)V", "getRect", "()Landroid/graphics/Rect;", "getNode", "()Landroid/view/accessibility/AccessibilityNodeInfo;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    private static final class Big {
        private final AccessibilityNodeInfo node;
        private final Rect rect;

        public Big(Rect rect, AccessibilityNodeInfo node) {
            Intrinsics.checkNotNullParameter(rect, "rect");
            Intrinsics.checkNotNullParameter(node, "node");
            this.rect = rect;
            this.node = node;
        }

        public final AccessibilityNodeInfo getNode() {
            return this.node;
        }

        public final Rect getRect() {
            return this.rect;
        }
    }

    private final Pair<Img, String> saveLadder(CandyAccessibilityService svc, String pkg, String label, long startSec) throws InterruptedException {
        Rect opened;
        Img it = pressDownload(svc, pkg, startSec);
        if (it != null) {
            return TuplesKt.to(it, label + " ke apne Download/Save button se");
        }
        Big big = bigImageNode$default(this, svc, pkg, false, 4, null);
        if (big != null && longPress(big.getNode())) {
            Thread.sleep(1200L);
            Img it2 = pressDownload(svc, pkg, startSec);
            if (it2 != null) {
                return TuplesKt.to(it2, "picture ko long-press karke Save dabane se");
            }
            svc.performGlobal("back");
            Thread.sleep(500L);
        }
        Rect rect = big != null ? big.getRect() : null;
        Big bigBigImageNode$default = bigImageNode$default(this, svc, pkg, false, 4, null);
        if (bigBigImageNode$default == null || (opened = bigBigImageNode$default.getRect()) == null) {
            opened = rect;
        }
        if (opened != null) {
            svc.tapAt(opened.exactCenterX(), opened.exactCenterY());
            Thread.sleep(2000L);
            Img it3 = pressDownload(svc, pkg, startSec);
            if (it3 != null) {
                return TuplesKt.to(it3, "picture kholkar " + label + " ke Download button se");
            }
            Img it4 = pressDownloadViaMenu(svc, pkg, startSec);
            if (it4 != null) {
                return TuplesKt.to(it4, "picture kholkar menu se Save dabane se");
            }
            Img it5 = cropViewerToGallery();
            if (it5 != null) {
                return TuplesKt.to(it5, "full-screen picture ka screenshot crop karke (app ka Save button nahi mila)");
            }
            svc.performGlobal("back");
            Thread.sleep(1200L);
        }
        Img it6 = cropImageToGallery(svc, pkg);
        return it6 != null ? TuplesKt.to(it6, "chat me dikhti picture ko screen se crop karke (app ka Save button nahi mila)") : TuplesKt.to(null, "");
    }

    private final Img cropViewerToGallery() {
        Img img;
        int i;
        boolean wasActive = ScreenCaptureService.INSTANCE.getActive();
        Bitmap shot = screenshot();
        if (shot == null) {
            return null;
        }
        try {
            int w = shot.getWidth();
            int h = shot.getHeight();
            int bg = shot.getPixel(2, h / 2);
            int top = (int) (h * 0.12f);
            int bottom = (int) (h * 0.9f);
            int step = Math.max(2, Math.min(w, h) / 220);
            int maxY = -1;
            int minY = h;
            int maxX = -1;
            int minX = w;
            for (int y = top; y < bottom; y += step) {
                for (int x = 0; x < w; x += step) {
                    try {
                        if (cropViewerToGallery$far(bg, shot.getPixel(x, y))) {
                            if (x < minX) {
                                minX = x;
                            }
                            if (x > maxX) {
                                maxX = x;
                            }
                            if (y < minY) {
                                minY = y;
                            }
                            if (y > maxY) {
                                maxY = y;
                            }
                        }
                    } catch (Throwable th) {
                        img = null;
                        try {
                            shot.recycle();
                        } catch (Throwable th2) {
                        }
                        if (!wasActive && !GameCommentary.INSTANCE.getActive()) {
                            ScreenGrabber.INSTANCE.releaseSoon(this.app);
                        }
                        return img;
                    }
                }
            }
            int bw = maxX - minX;
            int bg2 = maxY - minY;
            boolean fullScreen = ((float) bw) >= ((float) w) * 0.98f && ((float) bg2) >= ((float) (bottom - top)) * 0.97f;
            if (maxX >= 0) {
                i = bottom;
                if (bw >= w * 0.4f && bg2 >= h * 0.15f && !fullScreen) {
                    Bitmap crop = Bitmap.createBitmap(shot, minX, minY, RangesKt.coerceAtMost(bw, w - minX), RangesKt.coerceAtMost(bg2, h - minY));
                    Intrinsics.checkNotNullExpressionValue(crop, "createBitmap(...)");
                    ByteArrayOutputStream bos = new ByteArrayOutputStream();
                    crop.compress(Bitmap.CompressFormat.JPEG, 95, bos);
                    if (crop != shot) {
                        crop.recycle();
                    }
                    byte[] byteArray = bos.toByteArray();
                    Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                    Img imgSaveToGallery = saveToGallery(byteArray, "image/jpeg");
                    try {
                        shot.recycle();
                    } catch (Throwable th3) {
                    }
                    if (!wasActive && !GameCommentary.INSTANCE.getActive()) {
                        ScreenGrabber.INSTANCE.releaseSoon(this.app);
                    }
                    return imgSaveToGallery;
                }
            } else {
                i = bottom;
            }
            try {
                shot.recycle();
            } catch (Throwable th4) {
            }
            if (!wasActive && !GameCommentary.INSTANCE.getActive()) {
                ScreenGrabber.INSTANCE.releaseSoon(this.app);
            }
            return null;
        } catch (Throwable th5) {
            img = null;
            if (!wasActive && !GameCommentary.INSTANCE.getActive()) {
                ScreenGrabber.INSTANCE.releaseSoon(this.app);
            }
            return img;
        }
    }

    private static final boolean cropViewerToGallery$far(int bg, int p) {
        int dr = Math.abs(((p >> 16) & KotlinVersion.MAX_COMPONENT_VALUE) - ((bg >> 16) & KotlinVersion.MAX_COMPONENT_VALUE));
        int dg = Math.abs(((p >> 8) & KotlinVersion.MAX_COMPONENT_VALUE) - ((bg >> 8) & KotlinVersion.MAX_COMPONENT_VALUE));
        int db = Math.abs((p & KotlinVersion.MAX_COMPONENT_VALUE) - (bg & KotlinVersion.MAX_COMPONENT_VALUE));
        return (dr + dg) + db > 45;
    }

    private final Rect bigImage(CandyAccessibilityService svc, String pkg, boolean loose) {
        Big bigBigImageNode = bigImageNode(svc, pkg, loose);
        if (bigBigImageNode != null) {
            return bigBigImageNode.getRect();
        }
        return null;
    }

    static /* synthetic */ Rect bigImage$default(ImageTools imageTools, CandyAccessibilityService candyAccessibilityService, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return imageTools.bigImage(candyAccessibilityService, str, z);
    }

    static /* synthetic */ Big bigImageNode$default(ImageTools imageTools, CandyAccessibilityService candyAccessibilityService, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return imageTools.bigImageNode(candyAccessibilityService, str, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Big bigImageNode(CandyAccessibilityService svc, String pkg, boolean loose) {
        final DisplayMetrics dm = this.app.getResources().getDisplayMetrics();
        final float minW = dm.widthPixels * 0.35f;
        final float minH = dm.heightPixels * 0.15f;
        final Ref.ObjectRef best = new Ref.ObjectRef();
        int i = loose ? 2 : 1;
        if (1 <= i) {
            int pass = 1;
            while (true) {
                final int i2 = pass;
                svc.forEachNode(pkg, new Function1() { // from class: com.candy.assistant.ImageTools$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(ImageTools.bigImageNode$lambda$43(i2, dm, minW, minH, best, (AccessibilityNodeInfo) obj));
                    }
                });
                if (best.element != null || pass == i) {
                    break;
                }
                pass++;
            }
        }
        return (Big) best.element;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:50:0x00ca  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3, types: [T, com.candy.assistant.ImageTools$Big] */
    public static final boolean bigImageNode$lambda$43(int $pass, DisplayMetrics $dm, float $minW, float $minH, Ref.ObjectRef $best, AccessibilityNodeInfo n) {
        boolean ok2;
        Big b;
        Intrinsics.checkNotNullParameter(n, "n");
        if (n.isVisibleToUser() && !n.isEditable()) {
            CharSequence className = n.getClassName();
            String cls = className != null ? className.toString() : null;
            if (cls == null) {
                cls = "";
            }
            CharSequence contentDescription = n.getContentDescription();
            String string = contentDescription != null ? contentDescription.toString() : null;
            String d = (string != null ? string : "").toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(d, "toLowerCase(...)");
            boolean ok1 = KtCompat.contains$default((CharSequence) cls, (CharSequence) "ImageView", false, 2, (Object) null) || KtCompat.endsWith$default(cls, "Image", false, 2, (Object) null) || KtCompat.contains$default((CharSequence) d, (CharSequence) "image", false, 2, (Object) null) || KtCompat.contains$default((CharSequence) d, (CharSequence) "photo", false, 2, (Object) null) || KtCompat.contains$default((CharSequence) d, (CharSequence) "picture", false, 2, (Object) null) || KtCompat.contains$default((CharSequence) d, (CharSequence) "generated", false, 2, (Object) null);
            if (n.getChildCount() != 0) {
                ok2 = false;
            } else {
                CharSequence text = n.getText();
                if (!(text == null || StringsKt.isBlank(text)) || KtCompat.contains$default((CharSequence) cls, (CharSequence) "Button", false, 2, (Object) null) || KtCompat.contains$default((CharSequence) cls, (CharSequence) "EditText", false, 2, (Object) null)) {
                    ok2 = false;
                } else {
                    ok2 = true;
                }
            }
            if (($pass == 1 && ok1) || ($pass == 2 && ok2)) {
                Rect r = new Rect();
                n.getBoundsInScreen(r);
                boolean notWholeScreen = ((float) r.width()) < ((float) $dm.widthPixels) * 0.98f || ((float) r.height()) < ((float) $dm.heightPixels) * 0.9f;
                if (r.width() >= $minW && r.height() >= $minH && (($pass == 1 || notWholeScreen) && ((b = (Big) $best.element) == null || r.bottom > b.getRect().bottom || (r.bottom == b.getRect().bottom && r.width() * r.height() > b.getRect().width() * b.getRect().height())))) {
                    $best.element = new Big(new Rect(r), n);
                }
            }
        }
        return true;
    }

    private final Bitmap screenshot() {
        Bitmap it = ScreenGrabber.INSTANCE.bitmap(this.app);
        if (it != null) {
            return it;
        }
        if (ScreenGrabber.ensureReady$default(ScreenGrabber.INSTANCE, this.app, 0L, true, 2, null) != null) {
            return null;
        }
        for (int i = 0; i < 8; i++) {
            Bitmap it2 = ScreenGrabber.INSTANCE.bitmap(this.app);
            if (it2 != null) {
                return it2;
            }
            try {
                Thread.sleep(400L);
            } catch (InterruptedException e) {
                return null;
            }
        }
        return null;
    }

    private final Img cropImageToGallery(CandyAccessibilityService svc, String pkg) {
        Img img;
        float fx;
        Rect rectBigImage$default = svc != null ? bigImage$default(this, svc, pkg, false, 4, null) : null;
        if (rectBigImage$default == null) {
            return null;
        }
        Rect r = rectBigImage$default;
        boolean wasActive = ScreenCaptureService.INSTANCE.getActive();
        Bitmap shot = screenshot();
        if (shot == null) {
            return null;
        }
        try {
            Pair<Integer, Integer> pairRealSize = ScreenGrabber.INSTANCE.realSize(this.app);
            int sw = pairRealSize.component1().intValue();
            int sh = pairRealSize.component2().intValue();
            if (sw <= 0) {
                fx = 1.0f;
            } else {
                try {
                    fx = shot.getWidth() / sw;
                } catch (Throwable th) {
                    img = null;
                    try {
                        shot.recycle();
                    } catch (Throwable th2) {
                    }
                    if (!wasActive && !GameCommentary.INSTANCE.getActive()) {
                        ScreenGrabber.INSTANCE.releaseSoon(this.app);
                    }
                    return img;
                }
            }
            float fy = sh > 0 ? shot.getHeight() / sh : 1.0f;
            int x = RangesKt.coerceIn((int) (r.left * fx), 0, shot.getWidth() - 1);
            int y = RangesKt.coerceIn((int) (r.top * fy), 0, shot.getHeight() - 1);
            int w = RangesKt.coerceAtLeast(RangesKt.coerceAtMost((int) (r.right * fx), shot.getWidth()) - x, 1);
            int h = RangesKt.coerceAtLeast(RangesKt.coerceAtMost((int) (r.bottom * fy), shot.getHeight()) - y, 1);
            if (w >= 64 && h >= 64) {
                try {
                    Bitmap crop = Bitmap.createBitmap(shot, x, y, w, h);
                    Intrinsics.checkNotNullExpressionValue(crop, "createBitmap(...)");
                    ByteArrayOutputStream bos = new ByteArrayOutputStream();
                    try {
                        crop.compress(Bitmap.CompressFormat.JPEG, 95, bos);
                        if (crop != shot) {
                            crop.recycle();
                        }
                        byte[] byteArray = bos.toByteArray();
                        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                        Img imgSaveToGallery = saveToGallery(byteArray, "image/jpeg");
                        try {
                            shot.recycle();
                        } catch (Throwable th3) {
                        }
                        if (!wasActive && !GameCommentary.INSTANCE.getActive()) {
                            ScreenGrabber.INSTANCE.releaseSoon(this.app);
                            return imgSaveToGallery;
                        }
                        return imgSaveToGallery;
                    } catch (Throwable th4) {
                        img = null;
                        shot.recycle();
                        if (!wasActive) {
                            ScreenGrabber.INSTANCE.releaseSoon(this.app);
                        }
                        return img;
                    }
                } catch (Throwable th5) {
                    img = null;
                    if (!wasActive && !GameCommentary.INSTANCE.getActive()) {
                        ScreenGrabber.INSTANCE.releaseSoon(this.app);
                    }
                    return img;
                }
            } else {
                try {
                    shot.recycle();
                } catch (Throwable th6) {
                }
                if (!wasActive && !GameCommentary.INSTANCE.getActive()) {
                    ScreenGrabber.INSTANCE.releaseSoon(this.app);
                }
                return null;
            }
        } catch (Throwable th7) {
            img = null;
            if (!wasActive && !GameCommentary.INSTANCE.getActive()) {
                ScreenGrabber.INSTANCE.releaseSoon(this.app);
            }
            return img;
        }
    }

    private final ActionResult saveScreenImage() {
        if (!hasMediaPermission()) {
            return fail(this.permMsg);
        }
        CandyAccessibilityService svc = CandyAccessibilityService.INSTANCE.awaitInstance(AssistantStateMachine.STOP_TIMEOUT_MS);
        if (svc == null) {
            return needAccessibility();
        }
        String pkg = svc.currentPackage();
        long startSec = (System.currentTimeMillis() / ((long) 1000)) - ((long) 2);
        Img viaButton = pkg != null ? pressDownload(svc, pkg, startSec) : null;
        if (viaButton != null) {
            lastImageUri = viaButton.getUri();
            return ok("Picture app ke Download button se gallery me save ho gayi: " + viaButton.getName() + " (gallery se verify).");
        }
        Img c = cropImageToGallery(svc, pkg);
        if (c == null) {
            return fail("Screen par saaf badi picture nahi mili ya screenshot nahi ho paya (secure screen, ya screen-share popup allow nahi hua). Screen: " + brief(svc));
        }
        lastImageUri = c.getUri();
        return ok("Screen ki picture crop karke gallery me save kar di: " + c.getName() + " (gallery se verify).");
    }

    private final ActionResult sendMedia(String appRaw, String contactRaw, String whichRaw, int nth) {
        Pair pair;
        Img media;
        String a = appRaw.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(a, "toLowerCase(...)");
        final String contact = StringsKt.trim((CharSequence) contactRaw).toString();
        if (contact.length() == 0) {
            return fail("contact_name khali hai");
        }
        if (KtCompat.contains$default((CharSequence) a, (CharSequence) "whatsapp", false, 2, (Object) null)) {
            return fail("WhatsApp ke liye whatsapp_send_media tool use karo (contact_name, media_type='photo', which='latest').");
        }
        if (KtCompat.contains$default((CharSequence) a, (CharSequence) "insta", false, 2, (Object) null)) {
            pair = TuplesKt.to(INSTAGRAM_PKG, "Instagram");
        } else {
            if (!KtCompat.contains$default((CharSequence) a, (CharSequence) "messenger", false, 2, (Object) null) && !KtCompat.contains$default((CharSequence) a, (CharSequence) "facebook", false, 2, (Object) null) && !KtCompat.contains$default((CharSequence) a, (CharSequence) "fb", false, 2, (Object) null)) {
                return fail("app 'instagram' ya 'facebook' hona chahiye");
            }
            pair = TuplesKt.to(MESSENGER_PKG, "Facebook Messenger");
        }
        final String pkg = (String) pair.component1();
        final String label = (String) pair.component2();
        if (!isInstalled(pkg)) {
            return fail(label + " is phone me install nahi hai" + (Intrinsics.areEqual(pkg, MESSENGER_PKG) ? " (Facebook par message Messenger app se jata hai)." : "."));
        }
        final CandyAccessibilityService svc = CandyAccessibilityService.INSTANCE.awaitInstance(AssistantStateMachine.STOP_TIMEOUT_MS);
        if (svc == null) {
            return needAccessibility();
        }
        if (!hasMediaPermission()) {
            return fail(this.permMsg);
        }
        String w = whichRaw.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(w, "toLowerCase(...)");
        if ((KtCompat.contains$default((CharSequence) w, (CharSequence) "generated", false, 2, (Object) null) || KtCompat.contains$default((CharSequence) w, (CharSequence) "ai", false, 2, (Object) null) || KtCompat.contains$default((CharSequence) w, (CharSequence) "last", false, 2, (Object) null)) && lastImageUri != null) {
            Uri uri = lastImageUri;
            Intrinsics.checkNotNull(uri);
            media = imageFor(uri);
        } else if (KtCompat.contains$default((CharSequence) w, (CharSequence) "screenshot", false, 2, (Object) null)) {
            media = queryImage$default(this, "%screenshot%", nth, 0L, 4, null);
        } else if (KtCompat.contains$default((CharSequence) w, (CharSequence) AssistantState.OWNER_CAMERA, false, 2, (Object) null)) {
            media = queryImage$default(this, "%camera%", nth, 0L, 4, null);
        } else {
            media = KtCompat.contains$default((CharSequence) w, (CharSequence) "download", false, 2, (Object) null) ? queryImage$default(this, "%download%", nth, 0L, 4, null) : queryImage$default(this, null, nth, 0L, 4, null);
        }
        if (media == null) {
            return fail("Gallery me aisi photo nahi mili (which='" + whichRaw + "', nth=" + nth + ")");
        }
        final Img img = media;
        return ConfirmationGate.guard$default(ConfirmationGate.INSTANCE, this.app, label + " par '" + contact + "' ko ye photo bhejun?\n" + media.getName(), thumbnail(media), false, new Function0() { // from class: com.candy.assistant.ImageTools$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                try {
                    return ImageTools.this.shareToDirect(svc, pkg, label, img, contact);
                } catch (InterruptedException | IOException _e) {
                    throw new RuntimeException(_e);
                }
            }
        }, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v12, types: [T, android.view.accessibility.AccessibilityNodeInfo] */
    /* JADX WARN: Type inference failed for: r5v10, types: [T, android.view.accessibility.AccessibilityNodeInfo] */
    public final ActionResult shareToDirect(final CandyAccessibilityService svc, final String pkg, String label, Img media, String contact) throws InterruptedException, IOException {
        AccessibilityNodeInfo field;
        Object obj;
        int $i$f$firstOrNull;
        boolean z;
        AccessibilityNodeInfo s;
        AccessibilityNodeInfo direct;
        Intent $this$shareToDirect_u24lambda_u2448 = new Intent("android.intent.action.SEND");
        $this$shareToDirect_u24lambda_u2448.setType(media.getMime());
        $this$shareToDirect_u24lambda_u2448.putExtra("android.intent.extra.STREAM", media.getUri());
        $this$shareToDirect_u24lambda_u2448.setClipData(ClipData.newRawUri("image", media.getUri()));
        $this$shareToDirect_u24lambda_u2448.addFlags(1);
        $this$shareToDirect_u24lambda_u2448.setPackage(pkg);
        if (!launch($this$shareToDirect_u24lambda_u2448)) {
            return fail(label + " ki share screen khul nahi payi");
        }
        if (!svc.waitForPackage(pkg, 11000L)) {
            return fail(label + " share screen par nahi aaya");
        }
        Thread.sleep(AssistantStateMachine.QUIET_SLEEP_MS);
        AccessibilityNodeInfo field2 = svc.waitFor(5000L, new Function0() { // from class: com.candy.assistant.ImageTools$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return svc.findEditable(pkg);
            }
        });
        if (field2 == null && (direct = findAny(svc, pkg, DIRECT_LABELS)) != null && svc.press(direct)) {
            Thread.sleep(1400L);
            field2 = svc.waitFor(6000L, new Function0() { // from class: com.candy.assistant.ImageTools$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return svc.findEditable(pkg);
                }
            });
        }
        if (field2 != null || (s = findAny(svc, pkg, SEARCH_LABELS)) == null) {
            field = field2;
        } else {
            svc.press(s);
            field = svc.waitFor(AssistantStateMachine.QUIET_MS, new Function0() { // from class: com.candy.assistant.ImageTools$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return svc.findEditable(pkg);
                }
            });
        }
        if (field == null) {
            return fail(label + " share screen me search box nahi mila (app ka layout alag hai). Photo share screen par khuli hai. Screen: " + brief(svc));
        }
        if (!svc.setTextRobust(field, contact)) {
            return fail(label + " me naam type nahi ho paya");
        }
        Thread.sleep(1600L);
        final String want = norm(contact);
        final Ref.ObjectRef rows = new Ref.ObjectRef();
        rows.element = CollectionsKt.emptyList();
        if (svc.waitFor(6000L, new Function0() { // from class: com.candy.assistant.ImageTools$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ImageTools.shareToDirect$lambda$55(rows, svc, pkg, ImageTools.this, want);
            }
        }) == null) {
            return fail(label + " me '" + contact + "' naam ka koi person/chat nahi mila");
        }
        Iterable list$iv$iv = (Iterable) rows.element;
        int $i$f$flatMap = 0;
        Collection destination$iv$iv = new ArrayList();
        Iterable $this$flatMapTo$iv$iv = list$iv$iv;
        int $i$f$flatMapTo = 0;
        Iterator it = $this$flatMapTo$iv$iv.iterator();
        while (it.hasNext()) {
            Object element$iv$iv = it.next();
            AccessibilityNodeInfo r = (AccessibilityNodeInfo) element$iv$iv;
            Iterable $this$filter$iv = labelsOf(r);
            Iterable $this$flatMap$iv = list$iv$iv;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv) {
                int $i$f$flatMap2 = $i$f$flatMap;
                Iterable $this$flatMapTo$iv$iv2 = $this$flatMapTo$iv$iv;
                String it2 = (String) element$iv$iv2;
                int $i$f$flatMapTo2 = $i$f$flatMapTo;
                Iterator it3 = it;
                Object element$iv$iv3 = element$iv$iv;
                AccessibilityNodeInfo r2 = r;
                if (KtCompat.contains$default((CharSequence) norm(it2), (CharSequence) want, false, 2, (Object) null)) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
                r = r2;
                $i$f$flatMap = $i$f$flatMap2;
                $this$flatMapTo$iv$iv = $this$flatMapTo$iv$iv2;
                $i$f$flatMapTo = $i$f$flatMapTo2;
                it = it3;
                element$iv$iv = element$iv$iv3;
            }
            CollectionsKt.addAll(destination$iv$iv, (List) destination$iv$iv2);
            list$iv$iv = $this$flatMap$iv;
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it4 = (String) item$iv$iv;
            destination$iv$iv3.add(StringsKt.trim((CharSequence) it4).toString());
        }
        List names = CollectionsKt.distinct((List) destination$iv$iv3);
        Iterable $this$firstOrNull$iv = (Iterable) rows.element;
        int $i$f$firstOrNull2 = 0;
        Iterator it5 = $this$firstOrNull$iv.iterator();
        while (true) {
            if (!it5.hasNext()) {
                obj = null;
                break;
            }
            Object element$iv = it5.next();
            Iterable $this$any$iv = labelsOf((AccessibilityNodeInfo) element$iv);
            Iterable $this$firstOrNull$iv2 = $this$firstOrNull$iv;
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                $i$f$firstOrNull = $i$f$firstOrNull2;
                z = false;
            } else {
                Iterator it6 = $this$any$iv.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        $i$f$firstOrNull = $i$f$firstOrNull2;
                        z = false;
                        break;
                    }
                    Iterator it7 = it6;
                    String it8 = (String) it6.next();
                    $i$f$firstOrNull = $i$f$firstOrNull2;
                    if (Intrinsics.areEqual(norm(it8), want)) {
                        z = true;
                        break;
                    }
                    it6 = it7;
                    $i$f$firstOrNull2 = $i$f$firstOrNull;
                }
            }
            if (z) {
                obj = element$iv;
                break;
            }
            $this$firstOrNull$iv = $this$firstOrNull$iv2;
            $i$f$firstOrNull2 = $i$f$firstOrNull;
        }
        AccessibilityNodeInfo exact = (AccessibilityNodeInfo) obj;
        if (exact == null && names.size() > 1) {
            return fail("Kai log match hue: " + KtCompat.joinToString$default(CollectionsKt.take(names, 5), ", ", null, null, 0, null, null, 62, null) + ". User se poochho kaun sa, phir poora naam bolkar dobara try karo.");
        }
        AccessibilityNodeInfo target = exact == null ? (AccessibilityNodeInfo) CollectionsKt.first((List) rows.element) : exact;
        final Rect tr = new Rect();
        target.getBoundsInScreen(tr);
        var r5 = (AccessibilityNodeInfo) CollectionsKt.firstOrNull((List) svc.findNodes(pkg, new Function1() { // from class: com.candy.assistant.ImageTools$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(ImageTools.shareToDirect$lambda$63(ImageTools.this, tr, (AccessibilityNodeInfo) obj2));
            }
        }));
        final Ref.ObjectRef clicked = new Ref.ObjectRef();
        clicked.element = r5;
        if (r5 != null) {
            if (!svc.press(r5)) {
                return fail(label + " me '" + contact + "' ke saamne Send dab nahi paya");
            }
        } else {
            if (!svc.click(target)) {
                return fail(label + " me '" + contact + "' select nahi ho paya");
            }
            Thread.sleep(900L);
            var WaitFor = svc.waitFor(5000L, new Function0() { // from class: com.candy.assistant.ImageTools$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ImageTools.shareToDirect$lambda$64(ImageTools.this, svc, pkg);
                }
            });
            if (WaitFor == null) {
                return fail(label + " me '" + contact + "' select hua par Send button nahi mila, isliye photo bheji nahi gayi. Screen: " + brief(svc));
            }
            if (!svc.press(WaitFor)) {
                return fail(label + " ka Send button dab nahi paya");
            }
            clicked.element = WaitFor;
        }
        boolean verified = waitUntil(8000L, new Function0() { // from class: com.candy.assistant.ImageTools$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ImageTools.shareToDirect$lambda$65(ImageTools.this, svc, pkg, clicked));
            }
        });
        return verified ? ok(label + " par '" + contact + "' ko photo bhej di (Send dabane ke baad screen ne badlav dikhaya).") : ok("Send dabaya par " + label + " ne bhejne ka saaf nishaan nahi dikhaya. User se kehlo ek baar chat me check kar le.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.util.List] */
    public static final AccessibilityNodeInfo shareToDirect$lambda$55(Ref.ObjectRef $rows, CandyAccessibilityService $svc, String $pkg, final ImageTools this$0, final String $want) {
        $rows.element = $svc.findNodes($pkg, new Function1() { // from class: com.candy.assistant.ImageTools$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ImageTools.shareToDirect$lambda$55$lambda$54(this$0, $want, (AccessibilityNodeInfo) obj));
            }
        });
        return (AccessibilityNodeInfo) CollectionsKt.firstOrNull((List) $rows.element);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean shareToDirect$lambda$55$lambda$54(ImageTools this$0, String $want, AccessibilityNodeInfo n) {
        boolean z;
        Intrinsics.checkNotNullParameter(n, "n");
        if (n.isEditable()) {
            return false;
        }
        Iterable $this$any$iv = this$0.labelsOf(n);
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            z = false;
        } else {
            for (Object element$iv : $this$any$iv) {
                String l = (String) element$iv;
                String x = this$0.norm(l);
                if ((x.length() > 0) && KtCompat.contains$default((CharSequence) x, (CharSequence) $want, false, 2, (Object) null)) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean shareToDirect$lambda$63(ImageTools this$0, Rect $tr, AccessibilityNodeInfo n) {
        boolean z;
        Intrinsics.checkNotNullParameter(n, "n");
        Iterable $this$any$iv = this$0.labelsOf(n);
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv = it.next();
                if (StringsKt.equals((String) element$iv, "send", true)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            int i = $tr.top;
            int i2 = $tr.bottom;
            Rect it2 = new Rect();
            n.getBoundsInScreen(it2);
            int iCenterY = it2.centerY();
            if (i <= iCenterY && iCenterY <= i2) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AccessibilityNodeInfo shareToDirect$lambda$64(ImageTools this$0, CandyAccessibilityService $svc, String $pkg) {
        return this$0.findAny($svc, $pkg, SEND_LABELS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean shareToDirect$lambda$65(ImageTools this$0, CandyAccessibilityService $svc, String $pkg, Ref.ObjectRef $clicked) {
        return (this$0.findAny($svc, $pkg, SENT_LABELS) == null && Intrinsics.areEqual($svc.currentPackage(), $pkg) && ($clicked.element == null || this$0.findAny($svc, $pkg, SEND_LABELS) != null)) ? false : true;
    }

    private final boolean waitUntil(long timeoutMs, Function0<Boolean> cond) throws InterruptedException {
        long end = System.currentTimeMillis() + timeoutMs;
        while (System.currentTimeMillis() < end) {
            if (cond.invoke().booleanValue()) {
                return true;
            }
            Thread.sleep(350L);
        }
        return cond.invoke().booleanValue();
    }

    /* JADX INFO: compiled from: ImageTools.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J4\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001c2\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\nH\u0002J\u0006\u0010#\u001a\u00020$R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/candy/assistant/ImageTools$Companion;", "", "<init>", "()V", "CHATGPT_PKG", "", "GEMINI_PKG", "INSTAGRAM_PKG", "MESSENGER_PKG", "IMAGE_MODELS", "", "SEND_LABELS", "STOP_LABELS", "DOWNLOAD_LABELS", "SAVE_WORDS", "SAVE_EXCLUDE", "MORE_LABELS", "SEARCH_LABELS", "DIRECT_LABELS", "SENT_LABELS", "lastImageUri", "Landroid/net/Uri;", "NAMES", "", "getNAMES", "()Ljava/util/Set;", "PROMPT", "str", "Lorg/json/JSONObject;", "desc", "fn", "name", "description", "props", "required", "declarations", "Lorg/json/JSONArray;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<String> getNAMES() {
            return ImageTools.NAMES;
        }

        private final JSONObject str(String desc) throws JSONException {
            JSONObject jSONObjectPut = new JSONObject().put("type", "STRING").put("description", desc);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return jSONObjectPut;
        }

        /* JADX WARN: Multi-variable type inference failed */
        static /* synthetic */ JSONObject fn$default(Companion companion, String str, String str2, JSONObject jSONObject, List list, int i, Object obj) throws JSONException {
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
                o.put("parameters", new JSONObject().put("type", "OBJECT").put("properties", props).put("required", new JSONArray((Collection) required)));
            }
            Intrinsics.checkNotNull(o);
            return o;
        }

        public final JSONArray declarations() {
            try {
            JSONArray jSONArrayPut = new JSONArray().put(fn("generate_image", "Make a picture with Gemini or ChatGPT and save it to the phone gallery (Pictures/Candy). Takes up to ~2 minutes. Call it whenever the user wants a picture/photo/image created.", new JSONObject().put("source", str("'gemini' or 'chatgpt' (default gemini)")).put("prompt", str("Clear, detailed English description of the picture")), CollectionsKt.listOf("prompt"))).put(fn$default(this, "save_screen_image_to_gallery", "Save ONLY the big picture/photo shown on screen (for example inside ChatGPT or Gemini) to the gallery. NEVER use it when the user asks to take a screenshot: for that call take_screenshot.", null, null, 12, null)).put(fn("send_media_to_contact", "Send a gallery photo to a person on Instagram (Direct message) or Facebook (Messenger). For WhatsApp use whatsapp_send_media instead.", new JSONObject().put(AssistantState.OWNER_APP, str("'instagram' or 'facebook'")).put("contact_name", str("Name of the person as saved / shown in that app")).put("which", str("latest (default), generated (the picture just made), screenshot, camera or download")), CollectionsKt.listOf(new String[]{AssistantState.OWNER_APP, "contact_name"})));
            Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
            return jSONArrayPut;
            } catch (JSONException _e) {
                throw new RuntimeException(_e);
            }
        }
    }
}

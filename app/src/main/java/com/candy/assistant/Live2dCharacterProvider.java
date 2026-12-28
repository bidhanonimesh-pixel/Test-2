package com.candy.assistant;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import org.vosk.BuildConfig;

/* JADX INFO: compiled from: Live2dCharacterProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000w\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u001a\u0018\u0000 32\u00020\u0001:\u000234B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020 H\u0017J\u0010\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\tH\u0002J\u0012\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020&H\u0002J\u0010\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\tH\u0002J\b\u0010)\u001a\u00020\nH\u0002J\u0010\u0010*\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010+\u001a\u00020\n2\u0006\u0010,\u001a\u00020-H\u0016J\u0010\u0010.\u001a\u00020\n2\u0006\u0010/\u001a\u00020\tH\u0016J\b\u00100\u001a\u00020\nH\u0016J\b\u00101\u001a\u00020\nH\u0016J\b\u00102\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/candy/assistant/Live2dCharacterProvider;", "Lcom/candy/assistant/CharacterProvider;", "ctx", "Landroid/content/Context;", "speechLevel", "Lkotlin/Function0;", "", "onFail", "Lkotlin/Function1;", "", "", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "web", "Landroid/webkit/WebView;", "placeholder", "Landroid/widget/ImageView;", "handler", "Landroid/os/Handler;", "pageReady", "", "failed", "paused", "state", "Lcom/candy/assistant/VoiceState;", "pump", "com/candy/assistant/Live2dCharacterProvider$pump$1", "Lcom/candy/assistant/Live2dCharacterProvider$pump$1;", "timeout", "Ljava/lang/Runnable;", "attach", "host", "Landroid/widget/FrameLayout;", "mimeFor", "path", "serve", "Landroid/webkit/WebResourceResponse;", "uri", "Landroid/net/Uri;", "fail", "msg", "pushState", "setState", "setTheme", "theme", "Lcom/candy/assistant/CandyTheme;", "onCandyText", "text", "onPause", "onResume", BuildConfig.BUILD_TYPE, "Companion", "Bridge", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class Live2dCharacterProvider implements CharacterProvider {
    private static final String ASSET_ROOT = "live2d";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String HOST = "candy.local";
    private static final String MODEL_DIR = "live2d/mao_pro/runtime";
    private static final String MODEL_JSON = "live2d/mao_pro/runtime/mao_pro.model3.json";
    private static final String TAG = "CandyLive2d";
    private static volatile boolean warmed;
    private final Context ctx;
    private boolean failed;
    private final Handler handler;
    private final Function1<String, Unit> onFail;
    private boolean pageReady;
    private boolean paused;
    private ImageView placeholder;
    private final Runnable pump;
    private final Function0<Float> speechLevel;
    private VoiceState state;
    private final Runnable timeout;
    private WebView web;

    /* JADX INFO: compiled from: Live2dCharacterProvider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VoiceState.values().length];
            try {
                iArr[VoiceState.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[VoiceState.LISTENING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[VoiceState.THINKING.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[VoiceState.SPEAKING.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.candy.assistant.Live2dCharacterProvider$pump$1] */
    public Live2dCharacterProvider(Context ctx, Function0<Float> speechLevel, Function1<? super String, Unit> onFail) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(speechLevel, "speechLevel");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        this.ctx = ctx;
        this.speechLevel = speechLevel;
        this.onFail = (Function1<String, Unit>) onFail;
        this.handler = new Handler(Looper.getMainLooper());
        this.state = VoiceState.IDLE;
        this.pump = new Runnable() { // from class: com.candy.assistant.Live2dCharacterProvider$pump$1
            @Override // java.lang.Runnable
            public void run() {
                float lvl;
                WebView w = Live2dCharacterProvider.this.web;
                if (w == null) {
                    return;
                }
                if (Live2dCharacterProvider.this.pageReady && !Live2dCharacterProvider.this.paused) {
                    try {
                        lvl = ((Number) Live2dCharacterProvider.this.speechLevel.invoke()).floatValue();
                    } catch (Throwable th) {
                        lvl = 0.0f;
                    }
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str = String.format(Locale.US, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(lvl)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    w.evaluateJavascript("window.candySpeech&&candySpeech(" + str + ")", null);
                }
                Live2dCharacterProvider.this.handler.postDelayed(this, 40L);
            }
        };
        this.timeout = new Runnable() { // from class: com.candy.assistant.Live2dCharacterProvider$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Live2dCharacterProvider.timeout$lambda$0(Live2dCharacterProvider.this);
            }
        };
    }

    public static final /* synthetic */ void access$fail(Live2dCharacterProvider $this, String msg) {
        $this.fail(msg);
    }

    @Override // com.candy.assistant.CharacterProvider
    public void onCandyCue(String cue) {
        CharacterProvider.DefaultImpls.onCandyCue(this, cue);
    }

    @Override // com.candy.assistant.CharacterProvider
    public void onUserText(String text) {
        CharacterProvider.DefaultImpls.onUserText(this, text);
    }

    /* JADX INFO: compiled from: Live2dCharacterProvider.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/candy/assistant/Live2dCharacterProvider$Companion;", "", "<init>", "()V", "TAG", "", "HOST", "ASSET_ROOT", "MODEL_DIR", "MODEL_JSON", "warmed", "", "warmUp", "", "ctx", "Landroid/content/Context;", "isAvailable", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void warmUp(Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            if (Live2dCharacterProvider.warmed) {
                return;
            }
            Live2dCharacterProvider.warmed = true;
            final Context app = ctx.getApplicationContext();
            Thread $this$warmUp_u24lambda_u242 = new Thread(new Runnable() { // from class: com.candy.assistant.Live2dCharacterProvider$Companion$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Live2dCharacterProvider.Companion.warmUp$lambda$1(app);
                }
            });
            $this$warmUp_u24lambda_u242.setPriority(1);
            $this$warmUp_u24lambda_u242.setDaemon(true);
            $this$warmUp_u24lambda_u242.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void warmUp$lambda$1(Context $app) {
            byte[] buf = new byte[65536];
            List<String> files = CollectionsKt.listOf(new String[]{"live2d/lib/live2dcubismcore.min.js", "live2d/lib/pixi.min.js", "live2d/lib/cubism4.min.js", "live2d/mao_pro/runtime/mao_pro.moc3", "live2d/mao_pro/runtime/mao_pro.4096/texture_00.png"});
            for (String f : files) {
                InputStream inputStreamOpen = $app.getAssets().open(f);
                try {
                    InputStream it = inputStreamOpen;
                    while (it.read(buf) > 0) {
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(inputStreamOpen, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(inputStreamOpen, th);
                        throw th2;
                    }
                }
            }
        }

        public final boolean isAvailable(Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            try {
                ctx.getAssets().open(Live2dCharacterProvider.MODEL_JSON).close();
                return true;
            } catch (Exception e) {
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void timeout$lambda$0(Live2dCharacterProvider this$0) {
        if (!this$0.pageReady) {
            this$0.fail("2D avatar load nahi hua. Model ya scripts load nahi hui, app dobara kholo");
        }
    }

    @Override // com.candy.assistant.CharacterProvider
    public void attach(FrameLayout host) {
        Intrinsics.checkNotNullParameter(host, "host");
        host.removeAllViews();
        if (!INSTANCE.isAvailable(this.ctx)) {
            fail("Live2D model file app me nahi mili");
            return;
        }
        WebView w = new WebView(this.ctx);
        w.setBackgroundColor(0);
        w.setOverScrollMode(2);
        w.setVerticalScrollBarEnabled(false);
        w.setHorizontalScrollBarEnabled(false);
        WebSettings $this$attach_u24lambda_u241 = w.getSettings();
        $this$attach_u24lambda_u241.setJavaScriptEnabled(true);
        $this$attach_u24lambda_u241.setDomStorageEnabled(true);
        $this$attach_u24lambda_u241.setAllowFileAccess(false);
        $this$attach_u24lambda_u241.setAllowContentAccess(false);
        $this$attach_u24lambda_u241.setMediaPlaybackRequiresUserGesture(false);
        $this$attach_u24lambda_u241.setCacheMode(-1);
        w.addJavascriptInterface(new Bridge(), "CandyBridge");
        w.setWebViewClient(new AnonymousClass2());
        w.setWebChromeClient(new WebChromeClient() { // from class: com.candy.assistant.Live2dCharacterProvider.attach.3
            @Override // android.webkit.WebChromeClient
            public boolean onConsoleMessage(ConsoleMessage m) {
                Intrinsics.checkNotNullParameter(m, "m");
                Log.d(Live2dCharacterProvider.TAG, m.message() + " (" + m.sourceId() + ":" + m.lineNumber() + ")");
                return true;
            }
        });
        INSTANCE.warmUp(this.ctx);
        int phId = this.ctx.getResources().getIdentifier("candy_character", "drawable", this.ctx.getPackageName());
        if (phId != 0) {
            ImageView iv = new ImageView(this.ctx);
            iv.setScaleType(ImageView.ScaleType.FIT_CENTER);
            try {
                iv.setImageResource(phId);
            } catch (Throwable th) {
            }
            host.addView(iv, new FrameLayout.LayoutParams(-1, -1));
            this.placeholder = iv;
        }
        w.setAlpha(0.0f);
        host.addView(w, new FrameLayout.LayoutParams(-1, -1));
        this.web = w;
        this.pageReady = false;
        this.failed = false;
        w.loadUrl("https://candy.local/index.html");
        this.handler.removeCallbacks(this.timeout);
        this.handler.postDelayed(this.timeout, 40000L);
        this.handler.removeCallbacks(this.pump);
        this.handler.post(this.pump);
    }

    /* JADX INFO: renamed from: com.candy.assistant.Live2dCharacterProvider$attach$2, reason: invalid class name */
    /* JADX INFO: compiled from: Live2dCharacterProvider.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"com/candy/assistant/Live2dCharacterProvider$attach$2", "Landroid/webkit/WebViewClient;", "shouldInterceptRequest", "Landroid/webkit/WebResourceResponse;", "view", "Landroid/webkit/WebView;", "request", "Landroid/webkit/WebResourceRequest;", "onRenderProcessGone", "", "detail", "Landroid/webkit/RenderProcessGoneDetail;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public final class AnonymousClass2 extends WebViewClient {
        AnonymousClass2() {
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(request, "request");
            Live2dCharacterProvider live2dCharacterProvider = Live2dCharacterProvider.this;
            Uri url = request.getUrl();
            Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
            return live2dCharacterProvider.serve(url);
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(detail, "detail");
            Handler handler = Live2dCharacterProvider.this.handler;
            final Live2dCharacterProvider live2dCharacterProvider = Live2dCharacterProvider.this;
            handler.post(new Runnable() { // from class: com.candy.assistant.Live2dCharacterProvider$attach$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Live2dCharacterProvider.access$fail(live2dCharacterProvider, "WebView band ho gaya (memory kam?)");
                }
            });
            return true;
        }
    }

    private final String mimeFor(String path) {
        if (KtCompat.endsWith$default(path, ".json", false, 2, (Object) null)) {
            return "application/json";
        }
        if (KtCompat.endsWith$default(path, ".png", false, 2, (Object) null)) {
            return "image/png";
        }
        return KtCompat.endsWith$default(path, ".html", false, 2, (Object) null) ? "text/html" : "application/octet-stream";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WebResourceResponse serve(Uri uri) {
        if (!Intrinsics.areEqual(uri.getHost(), HOST)) {
            return null;
        }
        Map h = MapsKt.mapOf(TuplesKt.to("Access-Control-Allow-Origin", "*"), TuplesKt.to("Cache-Control", "no-cache"));
        String path = uri.getPath();
        if (path == null) {
            path = "/";
        }
        try {
            if (!Intrinsics.areEqual(path, "/") && !Intrinsics.areEqual(path, "/index.html")) {
                if (KtCompat.startsWith$default(path, "/lib/", false, 2, (Object) null) && !KtCompat.contains$default((CharSequence) path, (CharSequence) "..", false, 2, (Object) null)) {
                    return new WebResourceResponse("application/javascript", "utf-8", 200, "OK", h, this.ctx.getAssets().open("live2d/lib/" + StringsKt.removePrefix(path, (CharSequence) "/lib/")));
                }
                if (KtCompat.startsWith$default(path, "/model/", false, 2, (Object) null) && !KtCompat.contains$default((CharSequence) path, (CharSequence) "..", false, 2, (Object) null)) {
                    String rel = StringsKt.removePrefix(path, (CharSequence) "/model/");
                    return new WebResourceResponse(mimeFor(rel), null, 200, "OK", h, this.ctx.getAssets().open("live2d/mao_pro/runtime/" + rel));
                }
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", h, new ByteArrayInputStream(new byte[0]));
            }
            return new WebResourceResponse("text/html", "utf-8", 200, "OK", h, this.ctx.getAssets().open("live2d/index.html"));
        } catch (Exception e) {
            Log.w(TAG, "serve failed for " + path + ": " + e.getMessage());
            return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", h, new ByteArrayInputStream(new byte[0]));
        }
    }

    /* JADX INFO: compiled from: Live2dCharacterProvider.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Lcom/candy/assistant/Live2dCharacterProvider$Bridge;", "", "<init>", "(Lcom/candy/assistant/Live2dCharacterProvider;)V", "ready", "", "fail", "msg", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public final class Bridge {
        public Bridge() {
        }

        @JavascriptInterface
        public final void ready() {
            Handler handler = Live2dCharacterProvider.this.handler;
            final Live2dCharacterProvider live2dCharacterProvider = Live2dCharacterProvider.this;
            handler.post(new Runnable() { // from class: com.candy.assistant.Live2dCharacterProvider$Bridge$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Live2dCharacterProvider.Bridge.ready$lambda$1(live2dCharacterProvider);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void ready$lambda$1(Live2dCharacterProvider this$0) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate;
            ViewPropertyAnimator viewPropertyAnimatorAlpha;
            ViewPropertyAnimator duration;
            ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
            ViewPropertyAnimator viewPropertyAnimatorAnimate2;
            ViewPropertyAnimator viewPropertyAnimatorAlpha2;
            ViewPropertyAnimator duration2;
            if (this$0.web == null) {
                return;
            }
            this$0.pageReady = true;
            this$0.handler.removeCallbacks(this$0.timeout);
            this$0.pushState();
            WebView webView = this$0.web;
            if (webView != null && (viewPropertyAnimatorAnimate2 = webView.animate()) != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate2.alpha(1.0f)) != null && (duration2 = viewPropertyAnimatorAlpha2.setDuration(350L)) != null) {
                duration2.start();
            }
            final ImageView ph = this$0.placeholder;
            this$0.placeholder = null;
            if (ph == null || (viewPropertyAnimatorAnimate = ph.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) == null || (duration = viewPropertyAnimatorAlpha.setDuration(350L)) == null || (viewPropertyAnimatorWithEndAction = duration.withEndAction(new Runnable() { // from class: com.candy.assistant.Live2dCharacterProvider$Bridge$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    Live2dCharacterProvider.Bridge.ready$lambda$1$lambda$0(ph);
                }
            })) == null) {
                return;
            }
            viewPropertyAnimatorWithEndAction.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void ready$lambda$1$lambda$0(ImageView $ph) {
            try {
                ViewParent parent = $ph.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView($ph);
                }
            } catch (Throwable th) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void fail$lambda$2(Live2dCharacterProvider this$0, String $msg) {
            if (this$0.web != null) {
                this$0.fail($msg);
            }
        }

        @JavascriptInterface
        public final void fail(final String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            Handler handler = Live2dCharacterProvider.this.handler;
            final Live2dCharacterProvider live2dCharacterProvider = Live2dCharacterProvider.this;
            handler.post(new Runnable() { // from class: com.candy.assistant.Live2dCharacterProvider$Bridge$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    Live2dCharacterProvider.Bridge.fail$lambda$2(live2dCharacterProvider, msg);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fail(String msg) {
        if (this.failed) {
            return;
        }
        this.failed = true;
        this.handler.removeCallbacks(this.timeout);
        Log.w(TAG, "fail: " + msg);
        this.onFail.invoke(msg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pushState() {
        String s;
        if (this.pageReady) {
            switch (WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()]) {
                case 1:
                    s = "idle";
                    break;
                case 2:
                    s = "listening";
                    break;
                case 3:
                    s = "thinking";
                    break;
                case 4:
                    s = "speaking";
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            WebView webView = this.web;
            if (webView != null) {
                webView.evaluateJavascript("window.candyState&&candyState('" + s + "')", null);
            }
        }
    }

    @Override // com.candy.assistant.CharacterProvider
    public void setState(VoiceState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.state = state;
        pushState();
    }

    @Override // com.candy.assistant.CharacterProvider
    public void setTheme(CandyTheme theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
    }

    @Override // com.candy.assistant.CharacterProvider
    public void onCandyText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (!this.pageReady || StringsKt.isBlank(text)) {
            return;
        }
        String safeText = JSONObject.quote(StringsKt.takeLast(text, 160));
        WebView webView = this.web;
        if (webView != null) {
            webView.evaluateJavascript("window.candyEmotion&&candyEmotion(" + safeText + ")", null);
        }
    }

    @Override // com.candy.assistant.CharacterProvider
    public void onPause() {
        this.paused = true;
        WebView webView = this.web;
        if (webView != null) {
            webView.evaluateJavascript("window.candyPause&&candyPause(true)", null);
        }
        WebView webView2 = this.web;
        if (webView2 != null) {
            webView2.onPause();
        }
    }

    @Override // com.candy.assistant.CharacterProvider
    public void onResume() {
        this.paused = false;
        WebView webView = this.web;
        if (webView != null) {
            webView.onResume();
        }
        WebView webView2 = this.web;
        if (webView2 != null) {
            webView2.evaluateJavascript("window.candyPause&&candyPause(false)", null);
        }
    }

    @Override // com.candy.assistant.CharacterProvider
    public void release() {
        this.handler.removeCallbacks(this.pump);
        this.handler.removeCallbacks(this.timeout);
        WebView w = this.web;
        this.web = null;
        this.pageReady = false;
        ImageView it = this.placeholder;
        if (it != null) {
            try {
                ViewParent parent = it.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(it);
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                Unit unit2 = Unit.INSTANCE;
            }
        }
        this.placeholder = null;
        if (w != null) {
            try {
                ViewParent parent2 = w.getParent();
                ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                if (viewGroup2 != null) {
                    viewGroup2.removeView(w);
                }
                w.stopLoading();
                w.removeJavascriptInterface("CandyBridge");
                w.destroy();
            } catch (Throwable th2) {
            }
        }
    }
}

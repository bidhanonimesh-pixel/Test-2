package com.candy.assistant;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.speech.tts.TextToSpeech;
import android.speech.tts.Voice;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Set;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: IntroActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u007f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015*\u0001.\u0018\u0000 C2\u00020\u0001:\u0005CDEFGB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002J\u0010\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u000eH\u0002J\u0012\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103H\u0014J\b\u00104\u001a\u000201H\u0002J\b\u00105\u001a\u000201H\u0002J\b\u00106\u001a\u000201H\u0002J\b\u00107\u001a\u000201H\u0002J\b\u00108\u001a\u000201H\u0002J\b\u00109\u001a\u000201H\u0002J\u0010\u0010:\u001a\u0002012\u0006\u0010;\u001a\u00020\nH\u0002J\b\u0010<\u001a\u000201H\u0002J\b\u0010=\u001a\u000201H\u0002J\b\u0010>\u001a\u000201H\u0002J\b\u0010?\u001a\u000201H\u0016J\b\u0010@\u001a\u000201H\u0014J\b\u0010A\u001a\u000201H\u0014J\b\u0010B\u001a\u000201H\u0014R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0004\n\u0002\u0010/¨\u0006H"}, d2 = {"Lcom/candy/assistant/IntroActivity;", "Landroid/app/Activity;", "<init>", "()V", "pages", "", "Lcom/candy/assistant/IntroActivity$Page;", "handler", "Landroid/os/Handler;", "index", "", "busy", "", "downX", "", "resumed", "started", "soundOn", "tts", "Landroid/speech/tts/TextToSpeech;", "ttsChecked", "ttsReady", "token", "currentId", "", "bg", "Lcom/candy/assistant/IntroActivity$BgView;", "iconView", "Lcom/candy/assistant/IntroActivity$IconView;", "titleTv", "Landroid/widget/TextView;", "bodyTv", "segs", "Lcom/candy/assistant/IntroActivity$SegView;", "nextBtn", "skipBtn", "soundBtn", "card", "Landroid/widget/LinearLayout;", "dp", "v", "dpi", "advance", "Ljava/lang/Runnable;", "typeIdx", "typer", "com/candy/assistant/IntroActivity$typer$1", "Lcom/candy/assistant/IntroActivity$typer$1;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initTts", "maybeStart", "speakPage", "stopSpeech", "toggleSound", "bind", "swap", "dir", "goNext", "goPrev", "finishIntro", "onBackPressed", "onResume", "onPause", "onDestroy", "Companion", "Page", "BgView", "SegView", "IconView", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class IntroActivity extends Activity {
    private static final String FLAG = "mira_intro_done";
    private BgView bg;
    private TextView bodyTv;
    private boolean busy;
    private LinearLayout card;
    private float downX;
    private IconView iconView;
    private int index;
    private TextView nextBtn;
    private boolean resumed;
    private SegView segs;
    private TextView skipBtn;
    private TextView soundBtn;
    private boolean started;
    private TextView titleTv;
    private int token;
    private TextToSpeech tts;
    private boolean ttsChecked;
    private boolean ttsReady;
    private int typeIdx;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int CYAN = -14490113;
    private static final int BLUE = -12747777;
    private static final int PURPLE = -6595329;
    private static final int PINK = -45096;
    private final List<Page> pages = CollectionsKt.listOf(new Page[]{new Page(0, PURPLE, "नमस्ते, मैं Candy हूँ", "मैं आपकी अपनी AI असिस्टेंट हूँ। मैं आपसे हिंदी में बात करती हूँ, आपकी बात समझती हूँ और हर काम में आपका साथ देती हूँ।", "नमस्ते! मैं कैंडी हूँ। आपकी अपनी ए आई असिस्टेंट। मैं आपसे हिंदी में बात करती हूँ, आपकी बात समझती हूँ, और हर काम में आपका साथ देती हूँ।"), new Page(1, CYAN, "बोलिए, काम हो जाएगा", "बस \"Hey Candy\" बोलिए और WhatsApp, YouTube, Chrome या Settings जैसे काम अपनी आवाज़ से करवाइए। फ़ोन मैं चलाती हूँ।", "बस, हे कैंडी, बोलिए। और व्हाट्सऐप, यूट्यूब, क्रोम या सेटिंग्स के काम, अपनी आवाज़ से करवाइए। फ़ोन मैं चलाती हूँ।"), new Page(2, BLUE, "देखती भी हूँ, बनाती भी हूँ", "कैमरे से मैं आपके सामने की चीज़ें देखकर समझ सकती हूँ। रिज़्यूमे, बायोडाटा और वेबसाइट भी आपके कहने पर बना देती हूँ।", "कैमरे से मैं आपके सामने की चीज़ें देखकर समझ सकती हूँ। रिज़्यूमे, बायोडाटा और वेबसाइट भी, आपके कहने पर बना देती हूँ।"), new Page(3, PINK, "आपकी सुरक्षा, सबसे पहले", "भेजने, इंस्टॉल या डिलीट करने जैसे काम से पहले मैं आपसे पूछती हूँ। वॉइस लॉक से सिर्फ़ आपकी आवाज़ की बात मानी जाती है।", "आपकी सुरक्षा मेरे लिए सबसे पहले है। कुछ भी भेजने, इंस्टॉल या डिलीट करने से पहले मैं आपसे पूछती हूँ। और वॉइस लॉक से, सिर्फ़ आपकी आवाज़ मानी जाती है। चलिए, शुरू करते हैं!")});
    private final Handler handler = new Handler(Looper.getMainLooper());
    private boolean soundOn = true;
    private String currentId = "";
    private final Runnable advance = new Runnable() { // from class: com.candy.assistant.IntroActivity$$ExternalSyntheticLambda9
        @Override // java.lang.Runnable
        public final void run() {
            IntroActivity.advance$lambda$0(IntroActivity.this);
        }
    };
    private final Runnable typer = new Runnable() { // from class: com.candy.assistant.IntroActivity$typer$1
        @Override // java.lang.Runnable
        public void run() {
            String full = ((IntroActivity.Page) IntroActivity.this.pages.get(IntroActivity.this.index)).getBody();
            IntroActivity.this.typeIdx = RangesKt.coerceAtMost(IntroActivity.this.typeIdx + 2, full.length());
            TextView textView = IntroActivity.this.bodyTv;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bodyTv");
                textView = null;
            }
            String strSubstring = full.substring(0, IntroActivity.this.typeIdx);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            textView.setText(strSubstring);
            if (IntroActivity.this.typeIdx < full.length()) {
                IntroActivity.this.handler.postDelayed(this, 38L);
            }
        }
    };

    /* JADX INFO: compiled from: IntroActivity.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/candy/assistant/IntroActivity$Companion;", "", "<init>", "()V", "FLAG", "", "alreadySeen", "", "ctx", "Landroid/content/Context;", "markSeen", "", "CYAN", "", "BLUE", "PURPLE", "PINK", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean alreadySeen(Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            try {
                return new File(ctx.getNoBackupFilesDir(), IntroActivity.FLAG).exists();
            } catch (Exception e) {
                return false;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void markSeen(Context ctx) {
            try {
                new File(ctx.getNoBackupFilesDir(), IntroActivity.FLAG).createNewFile();
            } catch (Exception e) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: IntroActivity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/candy/assistant/IntroActivity$Page;", "", "icon", "", "accent", "title", "", "body", "say", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIcon", "()I", "getAccent", "getTitle", "()Ljava/lang/String;", "getBody", "getSay", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    static final class Page {
        private final int accent;
        private final String body;
        private final int icon;
        private final String say;
        private final String title;

        public Page(int icon, int accent, String title, String body, String say) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(say, "say");
            this.icon = icon;
            this.accent = accent;
            this.title = title;
            this.body = body;
            this.say = say;
        }

        public final int getAccent() {
            return this.accent;
        }

        public final String getBody() {
            return this.body;
        }

        public final int getIcon() {
            return this.icon;
        }

        public final String getSay() {
            return this.say;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    private final float dp(float v) {
        return getResources().getDisplayMetrics().density * v;
    }

    private final int dpi(float v) {
        return (int) dp(v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void advance$lambda$0(IntroActivity this$0) {
        if (this$0.isFinishing() || this$0.busy || this$0.index >= CollectionsKt.getLastIndex(this$0.pages)) {
            return;
        }
        this$0.goNext();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        IconView iconView;
        super.onCreate(savedInstanceState);
        FrameLayout root = new FrameLayout(this);
        this.bg = new BgView(this);
        BgView bgView = this.bg;
        if (bgView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bg");
            bgView = null;
        }
        root.addView(bgView, new ViewGroup.LayoutParams(-1, -1));
        this.iconView = new IconView(this);
        IconView iconView2 = this.iconView;
        if (iconView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconView");
            iconView2 = null;
        }
        FrameLayout.LayoutParams $this$onCreate_u24lambda_u241 = new FrameLayout.LayoutParams(dpi(240.0f), dpi(240.0f), 49);
        $this$onCreate_u24lambda_u241.topMargin = dpi(105.0f);
        Unit unit = Unit.INSTANCE;
        root.addView(iconView2, $this$onCreate_u24lambda_u241);
        LinearLayout $this$onCreate_u24lambda_u243 = new LinearLayout(this);
        $this$onCreate_u24lambda_u243.setOrientation(1);
        $this$onCreate_u24lambda_u243.setGravity(1);
        $this$onCreate_u24lambda_u243.setPadding(dpi(24.0f), dpi(24.0f), dpi(24.0f), dpi(26.0f));
        GradientDrawable $this$onCreate_u24lambda_u243_u24lambda_u242 = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{872415231, 318767103});
        $this$onCreate_u24lambda_u243_u24lambda_u242.setCornerRadius(dp(30.0f));
        $this$onCreate_u24lambda_u243_u24lambda_u242.setStroke(dpi(1.2f), 1442840575);
        $this$onCreate_u24lambda_u243.setBackground($this$onCreate_u24lambda_u243_u24lambda_u242);
        this.card = $this$onCreate_u24lambda_u243;
        TextView $this$onCreate_u24lambda_u244 = new TextView(this);
        $this$onCreate_u24lambda_u244.setTextSize(24.0f);
        $this$onCreate_u24lambda_u244.setTextColor(-1);
        $this$onCreate_u24lambda_u244.setGravity(17);
        $this$onCreate_u24lambda_u244.setTypeface(Typeface.create("sans-serif-medium", 1));
        $this$onCreate_u24lambda_u244.setShadowLayer(dp(16.0f), 0.0f, 0.0f, -1438811137);
        this.titleTv = $this$onCreate_u24lambda_u244;
        LinearLayout linearLayout = this.card;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("card");
            linearLayout = null;
        }
        TextView textView = this.titleTv;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTv");
            textView = null;
        }
        LinearLayout.LayoutParams $this$onCreate_u24lambda_u245 = new LinearLayout.LayoutParams(-1, -2);
        $this$onCreate_u24lambda_u245.bottomMargin = dpi(12.0f);
        Unit unit2 = Unit.INSTANCE;
        linearLayout.addView(textView, $this$onCreate_u24lambda_u245);
        TextView $this$onCreate_u24lambda_u246 = new TextView(this);
        $this$onCreate_u24lambda_u246.setTextSize(15.5f);
        $this$onCreate_u24lambda_u246.setTextColor(-570425345);
        $this$onCreate_u24lambda_u246.setGravity(17);
        $this$onCreate_u24lambda_u246.setLineSpacing(dp(5.0f), 1.0f);
        $this$onCreate_u24lambda_u246.setMinLines(5);
        this.bodyTv = $this$onCreate_u24lambda_u246;
        LinearLayout linearLayout2 = this.card;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("card");
            linearLayout2 = null;
        }
        TextView textView2 = this.bodyTv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bodyTv");
            textView2 = null;
        }
        linearLayout2.addView(textView2, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout3 = this.card;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("card");
            linearLayout3 = null;
        }
        FrameLayout.LayoutParams $this$onCreate_u24lambda_u247 = new FrameLayout.LayoutParams(-1, -2, 80);
        $this$onCreate_u24lambda_u247.leftMargin = dpi(22.0f);
        $this$onCreate_u24lambda_u247.rightMargin = dpi(22.0f);
        $this$onCreate_u24lambda_u247.bottomMargin = dpi(118.0f);
        Unit unit3 = Unit.INSTANCE;
        root.addView(linearLayout3, $this$onCreate_u24lambda_u247);
        SegView $this$onCreate_u24lambda_u248 = new SegView(this);
        $this$onCreate_u24lambda_u248.setCount(this.pages.size());
        this.segs = $this$onCreate_u24lambda_u248;
        SegView segView = this.segs;
        if (segView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("segs");
            segView = null;
        }
        FrameLayout.LayoutParams $this$onCreate_u24lambda_u249 = new FrameLayout.LayoutParams(-1, dpi(5.0f), 48);
        $this$onCreate_u24lambda_u249.topMargin = dpi(44.0f);
        $this$onCreate_u24lambda_u249.leftMargin = dpi(22.0f);
        $this$onCreate_u24lambda_u249.rightMargin = dpi(22.0f);
        Unit unit4 = Unit.INSTANCE;
        root.addView(segView, $this$onCreate_u24lambda_u249);
        TextView $this$onCreate_u24lambda_u2412 = new TextView(this);
        $this$onCreate_u24lambda_u2412.setText("🔊");
        $this$onCreate_u24lambda_u2412.setTextSize(16.0f);
        $this$onCreate_u24lambda_u2412.setGravity(17);
        GradientDrawable $this$onCreate_u24lambda_u2412_u24lambda_u2410 = new GradientDrawable();
        $this$onCreate_u24lambda_u2412_u24lambda_u2410.setShape(1);
        $this$onCreate_u24lambda_u2412_u24lambda_u2410.setColor(587202559);
        $this$onCreate_u24lambda_u2412_u24lambda_u2410.setStroke(dpi(1.0f), 1442840575);
        $this$onCreate_u24lambda_u2412.setBackground($this$onCreate_u24lambda_u2412_u24lambda_u2410);
        $this$onCreate_u24lambda_u2412.setOnClickListener(new View.OnClickListener() { // from class: com.candy.assistant.IntroActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IntroActivity.this.toggleSound();
            }
        });
        this.soundBtn = $this$onCreate_u24lambda_u2412;
        TextView textView3 = this.soundBtn;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("soundBtn");
            textView3 = null;
        }
        FrameLayout.LayoutParams $this$onCreate_u24lambda_u2413 = new FrameLayout.LayoutParams(dpi(40.0f), dpi(40.0f), 8388659);
        $this$onCreate_u24lambda_u2413.topMargin = dpi(60.0f);
        $this$onCreate_u24lambda_u2413.leftMargin = dpi(22.0f);
        Unit unit5 = Unit.INSTANCE;
        root.addView(textView3, $this$onCreate_u24lambda_u2413);
        TextView $this$onCreate_u24lambda_u2416 = new TextView(this);
        $this$onCreate_u24lambda_u2416.setText("स्किप करें");
        $this$onCreate_u24lambda_u2416.setTextSize(14.0f);
        $this$onCreate_u24lambda_u2416.setTextColor(-1);
        $this$onCreate_u24lambda_u2416.setGravity(17);
        $this$onCreate_u24lambda_u2416.setPadding(dpi(18.0f), dpi(9.0f), dpi(18.0f), dpi(9.0f));
        GradientDrawable $this$onCreate_u24lambda_u2416_u24lambda_u2414 = new GradientDrawable();
        $this$onCreate_u24lambda_u2416_u24lambda_u2414.setCornerRadius(dp(22.0f));
        $this$onCreate_u24lambda_u2416_u24lambda_u2414.setColor(587202559);
        $this$onCreate_u24lambda_u2416_u24lambda_u2414.setStroke(dpi(1.0f), 1442840575);
        $this$onCreate_u24lambda_u2416.setBackground($this$onCreate_u24lambda_u2416_u24lambda_u2414);
        $this$onCreate_u24lambda_u2416.setOnClickListener(new View.OnClickListener() { // from class: com.candy.assistant.IntroActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IntroActivity.this.finishIntro();
            }
        });
        this.skipBtn = $this$onCreate_u24lambda_u2416;
        TextView textView4 = this.skipBtn;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("skipBtn");
            textView4 = null;
        }
        FrameLayout.LayoutParams $this$onCreate_u24lambda_u2417 = new FrameLayout.LayoutParams(-2, -2, 8388661);
        $this$onCreate_u24lambda_u2417.topMargin = dpi(62.0f);
        $this$onCreate_u24lambda_u2417.rightMargin = dpi(22.0f);
        Unit unit6 = Unit.INSTANCE;
        root.addView(textView4, $this$onCreate_u24lambda_u2417);
        TextView $this$onCreate_u24lambda_u2420 = new TextView(this);
        $this$onCreate_u24lambda_u2420.setTextSize(17.0f);
        $this$onCreate_u24lambda_u2420.setTextColor(-1);
        $this$onCreate_u24lambda_u2420.setGravity(17);
        $this$onCreate_u24lambda_u2420.setTypeface(Typeface.create("sans-serif-medium", 1));
        GradientDrawable $this$onCreate_u24lambda_u2420_u24lambda_u2418 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{CYAN, BLUE, PURPLE});
        $this$onCreate_u24lambda_u2420_u24lambda_u2418.setCornerRadius(dp(28.0f));
        $this$onCreate_u24lambda_u2420.setBackground($this$onCreate_u24lambda_u2420_u24lambda_u2418);
        $this$onCreate_u24lambda_u2420.setElevation(dp(10.0f));
        $this$onCreate_u24lambda_u2420.setOnClickListener(new View.OnClickListener() { // from class: com.candy.assistant.IntroActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IntroActivity.this.goNext();
            }
        });
        this.nextBtn = $this$onCreate_u24lambda_u2420;
        TextView textView5 = this.nextBtn;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextBtn");
            textView5 = null;
        }
        FrameLayout.LayoutParams $this$onCreate_u24lambda_u2421 = new FrameLayout.LayoutParams(-1, dpi(56.0f), 80);
        $this$onCreate_u24lambda_u2421.leftMargin = dpi(32.0f);
        $this$onCreate_u24lambda_u2421.rightMargin = dpi(32.0f);
        $this$onCreate_u24lambda_u2421.bottomMargin = dpi(40.0f);
        Unit unit7 = Unit.INSTANCE;
        root.addView(textView5, $this$onCreate_u24lambda_u2421);
        root.setOnTouchListener(new View.OnTouchListener() { // from class: com.candy.assistant.IntroActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return IntroActivity.onCreate$lambda$22(IntroActivity.this, view, motionEvent);
            }
        });
        setContentView(root);
        bind();
        LinearLayout linearLayout4 = this.card;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("card");
            linearLayout4 = null;
        }
        linearLayout4.setAlpha(0.0f);
        LinearLayout linearLayout5 = this.card;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("card");
            linearLayout5 = null;
        }
        linearLayout5.setTranslationY(dp(30.0f));
        LinearLayout linearLayout6 = this.card;
        if (linearLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("card");
            linearLayout6 = null;
        }
        linearLayout6.animate().alpha(1.0f).translationY(0.0f).setDuration(600L).start();
        IconView iconView3 = this.iconView;
        if (iconView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconView");
            iconView3 = null;
        }
        iconView3.setScaleX(0.6f);
        IconView iconView4 = this.iconView;
        if (iconView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconView");
            iconView4 = null;
        }
        iconView4.setScaleY(0.6f);
        IconView iconView5 = this.iconView;
        if (iconView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconView");
            iconView5 = null;
        }
        iconView5.setAlpha(0.0f);
        IconView iconView6 = this.iconView;
        if (iconView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconView");
            iconView = null;
        } else {
            iconView = iconView6;
        }
        iconView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(700L).setInterpolator(new OvershootInterpolator(1.4f)).start();
        initTts();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreate$lambda$22(IntroActivity this$0, View view, MotionEvent e) {
        switch (e.getActionMasked()) {
            case 0:
                this$0.downX = e.getX();
                break;
            case 1:
                float dx = e.getX() - this$0.downX;
                if (Math.abs(dx) > this$0.dp(70.0f)) {
                    if (dx >= 0.0f) {
                        this$0.goPrev();
                    } else {
                        this$0.goNext();
                    }
                }
                break;
        }
        return true;
    }

    private final void initTts() {
        try {
            this.tts = new TextToSpeech(getApplicationContext(), new TextToSpeech.OnInitListener() { // from class: com.candy.assistant.IntroActivity$$ExternalSyntheticLambda2
                @Override // android.speech.tts.TextToSpeech.OnInitListener
                public final void onInit(int i) {
                    IntroActivity.initTts$lambda$26(IntroActivity.this, i);
                }
            });
        } catch (Exception e) {
            this.ttsChecked = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initTts$lambda$26(final IntroActivity this$0, final int status) {
        this$0.runOnUiThread(new Runnable() { // from class: com.candy.assistant.IntroActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                IntroActivity.initTts$lambda$26$lambda$25(this$0, status);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initTts$lambda$26$lambda$25(IntroActivity this$0, int $status) {
        Iterable iterable;
        TextToSpeech textToSpeech = this$0.tts;
        if ($status == 0 && textToSpeech != null) {
            int r = textToSpeech.setLanguage(new Locale("hi", "IN"));
            this$0.ttsReady = (r == -1 || r == -2) ? false : true;
            if (this$0.ttsReady) {
                textToSpeech.setPitch(1.12f);
                textToSpeech.setSpeechRate(0.93f);
                try {
                    Set<Voice> voices = textToSpeech.getVoices();
                    Object obj = null;
                    if (voices == null) {
                        iterable = null;
                    } else {
                        Set<Voice> $this$filter$iv = voices;
                        Collection destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv : $this$filter$iv) {
                            Voice it = (Voice) element$iv$iv;
                            if (Intrinsics.areEqual(it.getLocale().getLanguage(), "hi") && !it.isNetworkConnectionRequired()) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        iterable = (List) destination$iv$iv;
                    }
                    Iterable v = iterable;
                    if (v != null) {
                        Iterable $this$firstOrNull$iv = v;
                        for (Object element$iv : $this$firstOrNull$iv) {
                            String name = ((Voice) element$iv).getName();
                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                            if (StringsKt.contains((CharSequence) name, (CharSequence) "female", true)) {
                                obj = element$iv;
                                break;
                            }
                        }
                        obj = (Voice) obj;
                    }
                    Voice voice = obj;
                    if (voice != 0) {
                        textToSpeech.setVoice(voice);
                    }
                } catch (Exception e) {
                }
                textToSpeech.setOnUtteranceProgressListener(new IntroActivity$initTts$1$1$1(this$0));
            }
        }
        this$0.ttsChecked = true;
        this$0.maybeStart();
    }

    private final void maybeStart() {
        if (!this.resumed || this.started || !this.ttsChecked) {
            return;
        }
        this.started = true;
        this.handler.postDelayed(new Runnable() { // from class: com.candy.assistant.IntroActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                IntroActivity.maybeStart$lambda$27(IntroActivity.this);
            }
        }, 600L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void maybeStart$lambda$27(IntroActivity this$0) {
        if (!this$0.resumed || this$0.isFinishing()) {
            return;
        }
        this$0.speakPage();
    }

    private final void speakPage() {
        this.handler.removeCallbacks(this.advance);
        TextToSpeech t = this.tts;
        if (!this.ttsReady || !this.soundOn || t == null) {
            this.handler.postDelayed(this.advance, 7500L);
            return;
        }
        this.token++;
        this.currentId = "p" + this.index + "-" + this.token;
        t.speak(this.pages.get(this.index).getSay(), 0, null, this.currentId);
    }

    private final void stopSpeech() {
        this.handler.removeCallbacks(this.advance);
        this.currentId = "";
        IconView iconView = this.iconView;
        if (iconView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconView");
            iconView = null;
        }
        iconView.setSpeaking(false);
        try {
            TextToSpeech textToSpeech = this.tts;
            if (textToSpeech != null) {
                textToSpeech.stop();
            }
        } catch (Exception e) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toggleSound() {
        this.soundOn = !this.soundOn;
        TextView textView = this.soundBtn;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("soundBtn");
            textView = null;
        }
        textView.setText(this.soundOn ? "🔊" : "🔇");
        if (this.soundOn) {
            speakPage();
        } else {
            stopSpeech();
            this.handler.postDelayed(this.advance, 7500L);
        }
    }

    private final void bind() {
        Page pg = this.pages.get(this.index);
        IconView iconView = this.iconView;
        TextView textView = null;
        if (iconView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconView");
            iconView = null;
        }
        iconView.setKind(pg.getIcon());
        IconView iconView2 = this.iconView;
        if (iconView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconView");
            iconView2 = null;
        }
        iconView2.setAccent(pg.getAccent());
        BgView bgView = this.bg;
        if (bgView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bg");
            bgView = null;
        }
        bgView.setAccent(pg.getAccent());
        TextView textView2 = this.titleTv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTv");
            textView2 = null;
        }
        textView2.setText(pg.getTitle());
        TextView textView3 = this.nextBtn;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextBtn");
            textView3 = null;
        }
        textView3.setText(this.index == CollectionsKt.getLastIndex(this.pages) ? "शुरू करें" : "आगे बढ़ें");
        TextView textView4 = this.skipBtn;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("skipBtn");
            textView4 = null;
        }
        textView4.setVisibility(this.index == CollectionsKt.getLastIndex(this.pages) ? 4 : 0);
        SegView segView = this.segs;
        if (segView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("segs");
            segView = null;
        }
        segView.setCurrent(this.index);
        SegView segView2 = this.segs;
        if (segView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("segs");
            segView2 = null;
        }
        segView2.invalidate();
        this.typeIdx = 0;
        TextView textView5 = this.bodyTv;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bodyTv");
        } else {
            textView = textView5;
        }
        textView.setText("");
        this.handler.removeCallbacks(this.typer);
        this.handler.postDelayed(this.typer, 250L);
    }

    private final void swap(final int dir) {
        if (this.busy) {
            return;
        }
        this.busy = true;
        stopSpeech();
        LinearLayout linearLayout = this.card;
        IconView iconView = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("card");
            linearLayout = null;
        }
        linearLayout.animate().alpha(0.0f).translationX((-dir) * dp(50.0f)).setDuration(170L).withEndAction(new Runnable() { // from class: com.candy.assistant.IntroActivity$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                IntroActivity.swap$lambda$29(IntroActivity.this, dir);
            }
        }).start();
        IconView iconView2 = this.iconView;
        if (iconView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconView");
            iconView2 = null;
        }
        iconView2.setScaleX(0.82f);
        IconView iconView3 = this.iconView;
        if (iconView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconView");
            iconView3 = null;
        }
        iconView3.setScaleY(0.82f);
        IconView iconView4 = this.iconView;
        if (iconView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconView");
        } else {
            iconView = iconView4;
        }
        iconView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(450L).setInterpolator(new OvershootInterpolator(2.0f)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void swap$lambda$29(final IntroActivity this$0, int $dir) {
        this$0.bind();
        LinearLayout linearLayout = this$0.card;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("card");
            linearLayout = null;
        }
        linearLayout.setTranslationX($dir * this$0.dp(50.0f));
        LinearLayout linearLayout3 = this$0.card;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("card");
        } else {
            linearLayout2 = linearLayout3;
        }
        linearLayout2.animate().alpha(1.0f).translationX(0.0f).setDuration(260L).withEndAction(new Runnable() { // from class: com.candy.assistant.IntroActivity$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                IntroActivity.swap$lambda$29$lambda$28(this$0);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void swap$lambda$29$lambda$28(IntroActivity this$0) {
        this$0.busy = false;
        this$0.speakPage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void goNext() {
        if (this.busy) {
            return;
        }
        if (this.index >= CollectionsKt.getLastIndex(this.pages)) {
            finishIntro();
        } else {
            this.index++;
            swap(1);
        }
    }

    private final void goPrev() {
        if (this.busy || this.index == 0) {
            return;
        }
        this.index--;
        swap(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishIntro() {
        Bundle it;
        if (isFinishing()) {
            return;
        }
        stopSpeech();
        INSTANCE.markSeen(this);
        Intent next = new Intent(this, (Class<?>) MainActivity.class);
        Intent intent = getIntent();
        if (intent != null && (it = intent.getExtras()) != null) {
            next.putExtras(it);
        }
        startActivity(next);
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        finish();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.index > 0) {
            goPrev();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.resumed = true;
        maybeStart();
    }

    @Override // android.app.Activity
    protected void onPause() {
        this.resumed = false;
        this.started = false;
        stopSpeech();
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        this.handler.removeCallbacksAndMessages(null);
        try {
            TextToSpeech textToSpeech = this.tts;
            if (textToSpeech != null) {
                textToSpeech.stop();
            }
            TextToSpeech textToSpeech2 = this.tts;
            if (textToSpeech2 != null) {
                textToSpeech2.shutdown();
            }
        } catch (Exception e) {
        }
        this.tts = null;
        super.onDestroy();
    }

    /* JADX INFO: compiled from: IntroActivity.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/candy/assistant/IntroActivity$BgView;", "Landroid/view/View;", "ctx", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "accent", "", "getAccent", "()I", "setAccent", "(I)V", "cur", "p", "Landroid/graphics/Paint;", "sx", "", "sy", "sr", "sp", "t0", "", "lerp", "a", "b", "f", "", "onDraw", "", "c", "Landroid/graphics/Canvas;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    private static final class BgView extends View {
        private int accent;
        private int cur;
        private final Paint p;
        private final float[] sp;
        private final float[] sr;
        private final float[] sx;
        private final float[] sy;
        private final long t0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BgView(Context ctx) {
            super(ctx);
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            this.accent = IntroActivity.PURPLE;
            this.cur = IntroActivity.PURPLE;
            this.p = new Paint(1);
            this.sx = new float[55];
            this.sy = new float[55];
            this.sr = new float[55];
            this.sp = new float[55];
            this.t0 = SystemClock.uptimeMillis();
            Random r = new Random(5L);
            for (int i = 0; i < 55; i++) {
                this.sx[i] = r.nextFloat();
                this.sy[i] = r.nextFloat();
                this.sr[i] = (r.nextFloat() * 1.5f) + 0.6f;
                this.sp[i] = r.nextFloat() * 6.28f;
            }
        }

        public final int getAccent() {
            return this.accent;
        }

        public final void setAccent(int i) {
            this.accent = i;
        }

        private static final int lerp$ch(float $f, int x, int y) {
            return (int) (x + ((y - x) * $f));
        }

        private final int lerp(int a, int b, float f) {
            return Color.rgb(lerp$ch(f, Color.red(a), Color.red(b)), lerp$ch(f, Color.green(a), Color.green(b)), lerp$ch(f, Color.blue(a), Color.blue(b)));
        }

        @Override // android.view.View
        protected void onDraw(Canvas c) {
            Intrinsics.checkNotNullParameter(c, "c");
            float w = getWidth();
            float h = getHeight();
            float t = (SystemClock.uptimeMillis() - this.t0) / 1000.0f;
            this.cur = lerp(this.cur, this.accent, 0.06f);
            this.p.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, h, new int[]{-16446677, -16578784, -16710897}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP));
            c.drawRect(0.0f, 0.0f, w, h, this.p);
            float a1 = t * 0.5f;
            int tint = Color.argb(102, Color.red(this.cur), Color.green(this.cur), Color.blue(this.cur));
            this.p.setShader(new RadialGradient(w * ((((float) Math.cos(a1)) * 0.22f) + 0.5f), h * ((((float) Math.sin(a1)) * 0.04f) + 0.22f), w * 0.9f, tint, 0, Shader.TileMode.CLAMP));
            c.drawRect(0.0f, 0.0f, w, h, this.p);
            this.p.setShader(new RadialGradient(w * (0.5f - (((float) Math.cos(a1 * 0.8f)) * 0.25f)), h * ((((float) Math.cos(a1)) * 0.04f) + 0.8f), w * 0.8f, 857925119, 0, Shader.TileMode.CLAMP));
            c.drawRect(0.0f, 0.0f, w, h, this.p);
            this.p.setShader(null);
            this.p.setColor(-1);
            float d = getResources().getDisplayMetrics().density;
            for (int i = 0; i < 55; i++) {
                this.p.setAlpha((int) (40 + (120 * ((((float) Math.sin((1.6f * t) + this.sp[i])) * 0.5f) + 0.5f))));
                c.drawCircle(this.sx[i] * w, ((this.sy[i] * h) + ((6.0f * t) * this.sr[i])) % h, this.sr[i] * d, this.p);
            }
            postInvalidateOnAnimation();
        }
    }

    /* JADX INFO: compiled from: IntroActivity.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/candy/assistant/IntroActivity$SegView;", "Landroid/view/View;", "ctx", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "count", "", "getCount", "()I", "setCount", "(I)V", "current", "getCurrent", "setCurrent", "p", "Landroid/graphics/Paint;", "r", "Landroid/graphics/RectF;", "onDraw", "", "c", "Landroid/graphics/Canvas;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    private static final class SegView extends View {
        private int count;
        private int current;
        private final Paint p;
        private final RectF r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SegView(Context ctx) {
            super(ctx);
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            this.p = new Paint(1);
            this.r = new RectF();
        }

        public final int getCount() {
            return this.count;
        }

        public final void setCount(int i) {
            this.count = i;
        }

        public final int getCurrent() {
            return this.current;
        }

        public final void setCurrent(int i) {
            this.current = i;
        }

        @Override // android.view.View
        protected void onDraw(Canvas c) {
            Intrinsics.checkNotNullParameter(c, "c");
            float gap = getResources().getDisplayMetrics().density * 6.0f;
            float sw = (getWidth() - ((this.count - 1) * gap)) / this.count;
            int i = this.count;
            for (int i2 = 0; i2 < i; i2++) {
                float x = i2 * (sw + gap);
                this.r.set(x, 0.0f, x + sw, getHeight());
                if (i2 <= this.current) {
                    this.p.setShader(new LinearGradient(x, 0.0f, x + sw, 0.0f, new int[]{IntroActivity.CYAN, IntroActivity.PURPLE}, (float[]) null, Shader.TileMode.CLAMP));
                    this.p.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
                } else {
                    this.p.setShader(null);
                    this.p.setColor(1157627903);
                }
                c.drawRoundRect(this.r, getHeight() / 2.0f, getHeight() / 2.0f, this.p);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: IntroActivity.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/candy/assistant/IntroActivity$IconView;", "Landroid/view/View;", "ctx", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "kind", "", "getKind", "()I", "setKind", "(I)V", "accent", "getAccent", "setAccent", "speaking", "", "getSpeaking", "()Z", "setSpeaking", "(Z)V", "amp", "", "p", "Landroid/graphics/Paint;", "stroke", "rect", "Landroid/graphics/RectF;", "path", "Landroid/graphics/Path;", "t0", "", "orbitPh", "", "onDraw", "", "c", "Landroid/graphics/Canvas;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    static final class IconView extends View {
        private int accent;
        private float amp;
        private int kind;
        private final float[] orbitPh;
        private final Paint p;
        private final Path path;
        private final RectF rect;
        private boolean speaking;
        private final Paint stroke;
        private final long t0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IconView(Context ctx) {
            super(ctx);
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            this.accent = IntroActivity.PURPLE;
            this.p = new Paint(1);
            Paint $this$stroke_u24lambda_u240 = new Paint(1);
            $this$stroke_u24lambda_u240.setStyle(Paint.Style.STROKE);
            $this$stroke_u24lambda_u240.setStrokeCap(Paint.Cap.ROUND);
            $this$stroke_u24lambda_u240.setStrokeJoin(Paint.Join.ROUND);
            this.stroke = $this$stroke_u24lambda_u240;
            this.rect = new RectF();
            this.path = new Path();
            this.t0 = SystemClock.uptimeMillis();
            float[] fArr = new float[14];
            for (int i = 0; i < 14; i++) {
                fArr[i] = i * 0.449f;
            }
            this.orbitPh = fArr;
        }

        public final int getKind() {
            return this.kind;
        }

        public final void setKind(int i) {
            this.kind = i;
        }

        public final int getAccent() {
            return this.accent;
        }

        public final void setAccent(int i) {
            this.accent = i;
        }

        public final boolean getSpeaking() {
            return this.speaking;
        }

        public final void setSpeaking(boolean z) {
            this.speaking = z;
        }

        @Override // android.view.View
        protected void onDraw(Canvas c) {
            Intrinsics.checkNotNullParameter(c, "c");
            float cy = getResources().getDisplayMetrics().density;
            float cx = (SystemClock.uptimeMillis() - this.t0) / 1000.0f;
            float cx2 = getWidth() / 2.0f;
            float cy2 = getHeight() / 2.0f;
            this.amp += ((this.speaking ? 1.0f : 0.12f) - this.amp) * 0.12f;
            float r = getWidth() * 0.25f * ((((this.amp * 0.03f) + 0.025f) * ((float) Math.sin(((this.amp * 3.0f) + 2.4f) * cx))) + 1.0f);
            this.p.setShader(new RadialGradient(cx2, cy2, r * 2.4f, Color.argb(153, Color.red(this.accent), Color.green(this.accent), Color.blue(this.accent)), 0, Shader.TileMode.CLAMP));
            c.drawCircle(cx2, cy2, r * 2.4f, this.p);
            this.p.setShader(new RadialGradient(cx2 - (r * 0.3f), cy2 - (r * 0.35f), r * 1.3f, new int[]{-223809281, Color.argb(224, Color.red(this.accent), Color.green(this.accent), Color.blue(this.accent)), -232781227}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
            c.drawCircle(cx2, cy2, r, this.p);
            this.p.setShader(null);
            this.p.setColor(-1);
            this.p.setAlpha(60);
            this.rect.set(cx2 - (0.62f * r), cy2 - (0.86f * r), (r * 0.1f) + cx2, cy2 - (0.42f * r));
            c.drawOval(this.rect, this.p);
            this.stroke.setShader(null);
            this.stroke.setStrokeWidth(2.2f * cy);
            int i = 0;
            while (i < 56) {
                float ang = (i * 6.2832f) / 56;
                float hgt = cy * ((this.amp * ((Math.abs(((float) Math.sin((7.0f * cx) + (i * 0.8f))) * ((float) Math.cos((3.1f * cx) + (i * 0.35f)))) * 14.0f) + 4.0f)) + 2.0f);
                float r0 = r * 1.62f;
                this.stroke.setColor(this.accent);
                this.stroke.setAlpha(RangesKt.coerceAtMost((int) (110 + (140 * this.amp)), KotlinVersion.MAX_COMPONENT_VALUE));
                c.drawLine(cx2 + (((float) Math.cos(ang)) * r0), cy2 + (((float) Math.sin(ang)) * r0), cx2 + (((float) Math.cos(ang)) * (r0 + hgt)), cy2 + (((float) Math.sin(ang)) * (r0 + hgt)), this.stroke);
                i++;
                cy2 = cy2;
                cx2 = cx2;
                r = r;
                cy = cy;
                cx = cx;
            }
            float r2 = r;
            float d = cy;
            float t = cx;
            float d2 = cy2;
            float t2 = cx2;
            SweepGradient sweep = new SweepGradient(0.0f, 0.0f, new int[]{IntroActivity.CYAN, IntroActivity.BLUE, IntroActivity.PURPLE, IntroActivity.PINK, IntroActivity.PURPLE, IntroActivity.BLUE, IntroActivity.CYAN}, (float[]) null);
            int i2 = 0;
            while (i2 < 2) {
                float rad = r2 * ((i2 * 0.17f) + 1.25f);
                c.save();
                c.translate(t2, d2);
                c.rotate((((i2 * 50.0f) + 100.0f + (this.amp * 80.0f)) * t * (i2 == 0 ? 1.0f : -1.0f)) + (i2 * 90.0f));
                this.stroke.setShader(sweep);
                this.stroke.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
                this.stroke.setStrokeWidth((2.4f - (i2 * 0.7f)) * d);
                this.rect.set(-rad, -rad, rad, rad);
                c.drawArc(this.rect, 0.0f, 240.0f - (i2 * 50.0f), false, this.stroke);
                this.stroke.setShader(null);
                this.p.setColor(-1);
                this.p.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
                c.drawCircle(rad, 0.0f, (3.4f - i2) * d, this.p);
                c.restore();
                i2++;
            }
            int i3 = 0;
            for (int length = this.orbitPh.length; i3 < length; length = length) {
                float ang2 = (this.orbitPh[i3] * 3.0f) + ((((i3 % 3) * 0.25f) + 0.5f) * t * (i3 % 2 == 0 ? 1.0f : -1.0f));
                float rad2 = (((i3 % 4) * 0.08f) + 1.9f) * r2;
                this.p.setColor(i3 % 2 == 0 ? IntroActivity.CYAN : IntroActivity.PINK);
                this.p.setAlpha((int) (110 + (120 * ((((float) Math.sin((t * 3.0f) + i3)) * 0.5f) + 0.5f))));
                c.drawCircle((((float) Math.cos(ang2)) * rad2) + t2, (((float) Math.sin(ang2)) * rad2 * 0.92f) + d2, (((i3 % 3) * 0.5f) + 1.3f) * d, this.p);
                i3++;
            }
            this.stroke.setShader(null);
            this.stroke.setColor(-1);
            this.stroke.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
            this.stroke.setStrokeWidth(0.11f * r2);
            this.p.setColor(-1);
            this.p.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
            float u = r2 * 0.5f;
            c.save();
            c.translate(t2, d2);
            switch (this.kind) {
                case 0:
                    this.path.reset();
                    this.path.moveTo(0.0f, (-u) * 1.15f);
                    this.path.quadTo(u * 0.12f, (-u) * 0.12f, u * 1.15f, 0.0f);
                    this.path.quadTo(u * 0.12f, u * 0.12f, 0.0f, u * 1.15f);
                    this.path.quadTo((-u) * 0.12f, u * 0.12f, (-u) * 1.15f, 0.0f);
                    this.path.quadTo((-u) * 0.12f, (-u) * 0.12f, 0.0f, (-u) * 1.15f);
                    this.path.close();
                    c.drawPath(this.path, this.p);
                    c.drawCircle(0.95f * u, (-u) * 0.85f, 0.14f * u, this.p);
                    break;
                case 1:
                    this.rect.set((-u) * 0.38f, (-u) * 1.0f, u * 0.38f, u * 0.3f);
                    c.drawRoundRect(this.rect, u * 0.38f, 0.38f * u, this.p);
                    this.rect.set((-u) * 0.7f, (-u) * 0.45f, 0.7f * u, 0.75f * u);
                    c.drawArc(this.rect, 20.0f, 140.0f, false, this.stroke);
                    c.drawLine(0.0f, u * 0.75f, 0.0f, u * 1.05f, this.stroke);
                    c.drawLine((-u) * 0.35f, u * 1.05f, u * 0.35f, u * 1.05f, this.stroke);
                    break;
                case 2:
                    this.path.reset();
                    this.path.moveTo((-u) * 1.15f, 0.0f);
                    this.path.quadTo(0.0f, (-u) * 1.2f, u * 1.15f, 0.0f);
                    this.path.quadTo(0.0f, 1.2f * u, (-u) * 1.15f, 0.0f);
                    this.path.close();
                    c.drawPath(this.path, this.stroke);
                    c.drawCircle(0.0f, 0.0f, 0.38f * u * ((((float) Math.sin(t * 3.0f)) * 0.08f) + 1.0f), this.p);
                    break;
                default:
                    this.path.reset();
                    this.path.moveTo(0.0f, (-u) * 1.1f);
                    this.path.lineTo(u * 0.95f, (-u) * 0.7f);
                    this.path.lineTo(u * 0.95f, u * 0.1f);
                    this.path.quadTo(u * 0.95f, u * 0.85f, 0.0f, 1.15f * u);
                    this.path.quadTo((-u) * 0.95f, u * 0.85f, (-u) * 0.95f, 0.1f * u);
                    this.path.lineTo((-u) * 0.95f, (-u) * 0.7f);
                    this.path.close();
                    c.drawPath(this.path, this.stroke);
                    this.path.reset();
                    this.path.moveTo((-u) * 0.38f, 0.05f * u);
                    this.path.lineTo((-u) * 0.08f, 0.36f * u);
                    this.path.lineTo(0.45f * u, (-u) * 0.3f);
                    c.drawPath(this.path, this.stroke);
                    break;
            }
            c.restore();
            postInvalidateOnAnimation();
        }
    }
}

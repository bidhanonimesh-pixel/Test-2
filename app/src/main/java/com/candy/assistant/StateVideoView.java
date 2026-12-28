package com.candy.assistant;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.vosk.BuildConfig;

/* JADX INFO: compiled from: StateVideoView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 82\u00020\u0001:\u000289B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\f2\u0006\u0010,\u001a\u00020\fH\u0014J\u0016\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000e0.2\u0006\u0010/\u001a\u00020\u0019H\u0002J\u0012\u00100\u001a\u0004\u0018\u0001012\u0006\u0010/\u001a\u00020\u0019H\u0002J\b\u00102\u001a\u00020(H\u0002J\u000e\u00103\u001a\u00020(2\u0006\u00104\u001a\u00020\u0011J\u0006\u00105\u001a\u00020(J\u0006\u00106\u001a\u00020(J\u0006\u00107\u001a\u00020(R\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u0019@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\u0018R$\u0010\"\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006:"}, d2 = {"Lcom/candy/assistant/StateVideoView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "holder", "a", "Lcom/candy/assistant/TextureVideoView;", "b", "front", "gen", "", "curKey", "", "clipPos", "shown", "", "paused", "v", "active", "getActive", "()Z", "setActive", "(Z)V", "Lcom/candy/assistant/VoiceState;", "voiceState", "getVoiceState", "()Lcom/candy/assistant/VoiceState;", "setVoiceState", "(Lcom/candy/assistant/VoiceState;)V", "compact", "getCompact", "setCompact", "variant", "getVariant", "()I", "setVariant", "(I)V", "onSizeChanged", "", "w", "h", "ow", "oh", "listFor", "", "s", "srcFor", "Lcom/candy/assistant/StateVideoView$Src;", "refreshState", "setShown", "on", "onPause", "onResume", BuildConfig.BUILD_TYPE, "Companion", "Src", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class StateVideoView extends FrameLayout {
    public static final int VARIANTS = 5;
    private final TextureVideoView a;
    private boolean active;
    private final TextureVideoView b;
    private int clipPos;
    private boolean compact;
    private String curKey;
    private TextureVideoView front;
    private int gen;
    private final FrameLayout holder;
    private boolean paused;
    private boolean shown;
    private int variant;
    private VoiceState voiceState;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> AARYAN_IDLE = CollectionsKt.listOf((Object[]) new String[]{"aaryan_idle1", "aaryan_idle2", "aaryan_idle4"});
    private static final List<Map<VoiceState, List<String>>> CLIPS = CollectionsKt.listOf((Object[]) new Map[]{MapsKt.mapOf(TuplesKt.to(VoiceState.IDLE, CollectionsKt.listOf("candy_live_idle")), TuplesKt.to(VoiceState.LISTENING, CollectionsKt.listOf("candy_live_listening")), TuplesKt.to(VoiceState.THINKING, CollectionsKt.listOf("candy_live_listening")), TuplesKt.to(VoiceState.SPEAKING, CollectionsKt.listOf("candy_live_speaking"))), MapsKt.mapOf(TuplesKt.to(VoiceState.IDLE, CollectionsKt.listOf("candy_live2_idle")), TuplesKt.to(VoiceState.LISTENING, CollectionsKt.listOf("candy_live2_listening")), TuplesKt.to(VoiceState.THINKING, CollectionsKt.listOf("candy_live2_listening")), TuplesKt.to(VoiceState.SPEAKING, CollectionsKt.listOf("candy_live2_speaking"))), MapsKt.mapOf(TuplesKt.to(VoiceState.IDLE, CollectionsKt.listOf("candy_live3_idle")), TuplesKt.to(VoiceState.LISTENING, CollectionsKt.listOf("candy_live3_idle")), TuplesKt.to(VoiceState.THINKING, CollectionsKt.listOf("candy_live3_idle")), TuplesKt.to(VoiceState.SPEAKING, CollectionsKt.listOf("candy_live3_speaking"))), MapsKt.mapOf(TuplesKt.to(VoiceState.IDLE, CollectionsKt.listOf("candy_live4_idle")), TuplesKt.to(VoiceState.LISTENING, CollectionsKt.listOf("candy_live4_idle")), TuplesKt.to(VoiceState.THINKING, CollectionsKt.listOf("candy_live4_idle")), TuplesKt.to(VoiceState.SPEAKING, CollectionsKt.listOf("candy_live4_speaking"))), MapsKt.mapOf(TuplesKt.to(VoiceState.IDLE, AARYAN_IDLE), TuplesKt.to(VoiceState.LISTENING, AARYAN_IDLE), TuplesKt.to(VoiceState.THINKING, AARYAN_IDLE), TuplesKt.to(VoiceState.SPEAKING, CollectionsKt.listOf("aaryan_speaking")))});

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StateVideoView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.holder = new FrameLayout(context);
        TextureVideoView $this$a_u24lambda_u240 = new TextureVideoView(context);
        $this$a_u24lambda_u240.setCenterCrop(false);
        $this$a_u24lambda_u240.setAlpha(0.0f);
        this.a = $this$a_u24lambda_u240;
        TextureVideoView $this$b_u24lambda_u241 = new TextureVideoView(context);
        $this$b_u24lambda_u241.setCenterCrop(false);
        $this$b_u24lambda_u241.setAlpha(0.0f);
        this.b = $this$b_u24lambda_u241;
        this.curKey = "";
        this.voiceState = VoiceState.IDLE;
        TextureVideoView.enableChromaKey$default(this.a, false, 1, null);
        TextureVideoView.enableChromaKey$default(this.b, false, 1, null);
        setImportantForAccessibility(2);
        setClickable(false);
        this.holder.addView(this.a, new FrameLayout.LayoutParams(-1, -1));
        this.holder.addView(this.b, new FrameLayout.LayoutParams(-1, -1));
        addView(this.holder, new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: compiled from: StateVideoView.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/candy/assistant/StateVideoView$Companion;", "", "<init>", "()V", "AARYAN_IDLE", "", "", "CLIPS", "", "Lcom/candy/assistant/VoiceState;", "VARIANTS", "", "isAvailable", "", "ctx", "Landroid/content/Context;", "variant", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ boolean isAvailable$default(Companion companion, Context context, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return companion.isAvailable(context, i);
        }

        public final boolean isAvailable(Context ctx, int variant) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Iterable $this$all$iv = CollectionsKt.flatten(((Map) StateVideoView.CLIPS.get(RangesKt.coerceIn(variant, 0, StateVideoView.CLIPS.size() - 1))).values());
            if (($this$all$iv instanceof Collection) && ((Collection) $this$all$iv).isEmpty()) {
                return true;
            }
            for (Object element$iv : $this$all$iv) {
                String it = (String) element$iv;
                if (!(ctx.getResources().getIdentifier(it, "raw", ctx.getPackageName()) != 0)) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: StateVideoView.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/candy/assistant/StateVideoView$Src;", "", "key", "", "res", "", "path", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getRes", "()I", "getPath", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    private static final class Src {
        private final String key;
        private final String path;
        private final int res;

        public Src(String key, int res, String path) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.key = key;
            this.res = res;
            this.path = path;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getPath() {
            return this.path;
        }

        public final int getRes() {
            return this.res;
        }
    }

    public final boolean getActive() {
        return this.active;
    }

    public final void setActive(boolean v) {
        this.active = v;
        refreshState();
    }

    public final VoiceState getVoiceState() {
        return this.voiceState;
    }

    public final void setVoiceState(VoiceState v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.voiceState = v;
        refreshState();
    }

    public final boolean getCompact() {
        return this.compact;
    }

    public final void setCompact(boolean z) {
        this.compact = z;
    }

    public final int getVariant() {
        return this.variant;
    }

    public final void setVariant(int v) {
        int n = RangesKt.coerceIn(v, 0, CLIPS.size() - 1);
        if (n != this.variant) {
            this.variant = n;
            this.curKey = "";
            this.clipPos = 0;
            refreshState();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int ow, int oh) {
        super.onSizeChanged(w, h, ow, oh);
        ViewGroup.LayoutParams layoutParams = this.holder.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams lp = (FrameLayout.LayoutParams) layoutParams;
        lp.topMargin = this.compact ? 0 : (int) (h * 0.11f);
        lp.bottomMargin = this.compact ? 0 : (int) (h * 0.14f);
        this.holder.setLayoutParams(lp);
    }

    private final List<String> listFor(VoiceState s) {
        Map<VoiceState, List<String>> map = CLIPS.get(this.variant);
        List<String> list = map.get(s);
        return list == null ? (List) MapsKt.getValue(map, VoiceState.IDLE) : list;
    }

    private final Src srcFor(VoiceState s) {
        List<String> listListFor = listFor(s);
        String name = listListFor.get(this.clipPos % listListFor.size());
        int id = getContext().getResources().getIdentifier(name, "raw", getContext().getPackageName());
        if (id == 0) {
            return null;
        }
        return new Src("raw:" + id, id, null);
    }

    private final void refreshState() {
        Function0<Unit> onFirstFrame;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        if (this.shown) {
            VoiceState s = this.active ? this.voiceState : VoiceState.IDLE;
            Src src = srcFor(s);
            if (src == null || Intrinsics.areEqual(src.getKey(), this.curKey)) {
                return;
            }
            this.curKey = src.getKey();
            boolean multi = listFor(s).size() > 1;
            final TextureVideoView old = this.front;
            final TextureVideoView next = old == this.a ? this.b : this.a;
            this.gen++;
            final int my = this.gen;
            next.animate().cancel();
            if (old != null && (viewPropertyAnimatorAnimate = old.animate()) != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
            next.setOnFirstFrame(new Function0() { // from class: com.candy.assistant.StateVideoView$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return StateVideoView.refreshState$lambda$5(next, StateVideoView.this, my, old);
                }
            });
            next.setAlpha(0.0f);
            next.setLoop(multi ? false : true);
            next.setOnCompleted(multi ? new Function0() { // from class: com.candy.assistant.StateVideoView$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return StateVideoView.refreshState$lambda$7(this.f$0, my, next);
                }
            } : null);
            boolean already = src.getPath() != null ? next.hasPath(src.getPath()) : next.hasRes(src.getRes());
            if (src.getPath() != null) {
                next.playFile(src.getPath());
            } else {
                next.play(src.getRes());
            }
            if (!this.paused) {
                next.resumePlayback();
            }
            if (!already || (onFirstFrame = next.getOnFirstFrame()) == null) {
                return;
            }
            onFirstFrame.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit refreshState$lambda$5(final TextureVideoView $next, final StateVideoView this$0, final int $my, final TextureVideoView $old) {
        $next.setOnFirstFrame(null);
        this$0.post(new Runnable() { // from class: com.candy.assistant.StateVideoView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                StateVideoView.refreshState$lambda$5$lambda$4($my, this$0, $next, $old);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshState$lambda$5$lambda$4(final int $my, final StateVideoView this$0, TextureVideoView $next, final TextureVideoView $old) {
        if ($my == this$0.gen) {
            $next.bringToFront();
            $next.animate().alpha(1.0f).setDuration(320L).start();
            if ($old != null) {
                $old.animate().alpha(0.0f).setDuration(320L).withEndAction(new Runnable() { // from class: com.candy.assistant.StateVideoView$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        StateVideoView.refreshState$lambda$5$lambda$4$lambda$3($my, this$0, $old);
                    }
                }).start();
            }
            this$0.front = $next;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshState$lambda$5$lambda$4$lambda$3(int $my, StateVideoView this$0, TextureVideoView $old) {
        if ($my == this$0.gen) {
            $old.pausePlayback();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit refreshState$lambda$7(final StateVideoView this$0, final int $my, final TextureVideoView $next) {
        this$0.post(new Runnable() { // from class: com.candy.assistant.StateVideoView$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                StateVideoView.refreshState$lambda$7$lambda$6($my, this$0, $next);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshState$lambda$7$lambda$6(int $my, StateVideoView this$0, TextureVideoView $next) {
        if ($my == this$0.gen && this$0.front == $next) {
            this$0.clipPos++;
            this$0.curKey = "";
            this$0.refreshState();
        }
    }

    public final void setShown(boolean on) {
        TextureVideoView textureVideoView;
        if (on == this.shown) {
            if (getVisibility() == (on ? 0 : 8)) {
                return;
            }
        }
        this.shown = on;
        if (on) {
            setVisibility(0);
            refreshState();
            if (this.paused || (textureVideoView = this.front) == null) {
                return;
            }
            textureVideoView.resumePlayback();
            return;
        }
        setVisibility(8);
        this.a.pausePlayback();
        this.b.pausePlayback();
    }

    public final void onPause() {
        this.paused = true;
        this.a.pausePlayback();
        this.b.pausePlayback();
    }

    public final void onResume() {
        TextureVideoView textureVideoView;
        this.paused = false;
        if (!this.shown || (textureVideoView = this.front) == null) {
            return;
        }
        textureVideoView.resumePlayback();
    }

    public final void release() {
        this.gen++;
        try {
            this.a.release();
        } catch (Throwable th) {
        }
        try {
            this.b.release();
        } catch (Throwable th2) {
        }
    }
}

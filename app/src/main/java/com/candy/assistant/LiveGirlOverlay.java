package com.candy.assistant;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.FrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: LiveGirlOverlay.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/candy/assistant/LiveGirlOverlay;", "", "<init>", "()V", "variantFor", "", "avatarId", "PREF", "", "DEFAULT_W_DP", "MIN_W_DP", "MAX_W_DP", "view", "Lcom/candy/assistant/LiveGirlOverlay$Holder;", "wm", "Landroid/view/WindowManager;", "chosenVariant", "c", "Landroid/content/Context;", "wanted", "", "show", "", "setState", "s", "Lcom/candy/assistant/VoiceState;", "hide", "Holder", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class LiveGirlOverlay {
    private static final int DEFAULT_W_DP = 120;
    public static final LiveGirlOverlay INSTANCE = new LiveGirlOverlay();
    private static final int MAX_W_DP = 280;
    private static final int MIN_W_DP = 70;
    private static final String PREF = "live_girl4_overlay";
    private static Holder view;
    private static WindowManager wm;

    private LiveGirlOverlay() {
    }

    private final int variantFor(int avatarId) {
        switch (avatarId) {
            case 51:
                return 0;
            case 52:
                return 1;
            case 53:
                return 2;
            case 54:
                return 3;
            case 55:
                return 4;
            default:
                return -1;
        }
    }

    private final int chosenVariant(Context c) {
        try {
            return variantFor(c.getApplicationContext().getSharedPreferences("mira_settings", 0).getInt("home_avatar_circle", -1));
        } catch (Throwable th) {
            return -1;
        }
    }

    public final boolean wanted(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        try {
            Context app = c.getApplicationContext();
            Intrinsics.checkNotNull(app);
            int v = chosenVariant(app);
            return v >= 0 && StateVideoView.INSTANCE.isAvailable(app, v) && Settings.canDrawOverlays(app);
        } catch (Throwable th) {
            return false;
        }
    }

    public final void show(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        if (view != null || !wanted(c)) {
            return;
        }
        Context app = c.getApplicationContext();
        try {
            DisplayMetrics d = app.getResources().getDisplayMetrics();
            SharedPreferences prefs = app.getSharedPreferences(PREF, 0);
            int w = RangesKt.coerceIn(prefs.getInt("w", (int) (DEFAULT_W_DP * d.density)), (int) (MIN_W_DP * d.density), (int) (MAX_W_DP * d.density));
            int h = (w * 16) / 9;
            Object systemService = app.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            WindowManager manager = (WindowManager) systemService;
            Intrinsics.checkNotNull(app);
            Intrinsics.checkNotNull(prefs);
            Holder v = new Holder(app, manager, prefs);
            WindowManager.LayoutParams $this$show_u24lambda_u240 = new WindowManager.LayoutParams(w, h, 2038, android.R.drawable.ic_dialog_dialer, -3);
            $this$show_u24lambda_u240.gravity = 8388659;
            $this$show_u24lambda_u240.x = prefs.getInt("x", (d.widthPixels - w) - ((int) (8 * d.density)));
            $this$show_u24lambda_u240.y = prefs.getInt("y", (int) (d.heightPixels * 0.45f));
            v.setLp($this$show_u24lambda_u240);
            manager.addView(v, $this$show_u24lambda_u240);
            wm = manager;
            view = v;
            v.getVideo().setVariant(chosenVariant(app));
            v.getVideo().setShown(true);
            v.getVideo().setActive(true);
            v.getVideo().setVoiceState(VoiceState.THINKING);
        } catch (Throwable th) {
            view = null;
        }
    }

    public final void setState(VoiceState s) {
        StateVideoView video;
        Intrinsics.checkNotNullParameter(s, "s");
        Holder holder = view;
        if (holder == null || (video = holder.getVideo()) == null) {
            return;
        }
        video.setVoiceState(s);
    }

    public final void hide() {
        Holder v = view;
        if (v == null) {
            return;
        }
        view = null;
        try {
            v.getVideo().setShown(false);
            v.getVideo().release();
        } catch (Throwable th) {
        }
        try {
            WindowManager windowManager = wm;
            if (windowManager != null) {
                windowManager.removeView(v);
            }
        } catch (Throwable th2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LiveGirlOverlay.kt */
    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u000fH\u0002J\u0010\u0010(\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020*H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\n \u0016*\u0004\u0018\u00010\u00150\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/candy/assistant/LiveGirlOverlay$Holder;", "Landroid/widget/FrameLayout;", "ctx", "Landroid/content/Context;", "manager", "Landroid/view/WindowManager;", "prefs", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/Context;Landroid/view/WindowManager;Landroid/content/SharedPreferences;)V", "video", "Lcom/candy/assistant/StateVideoView;", "getVideo", "()Lcom/candy/assistant/StateVideoView;", "lp", "Landroid/view/WindowManager$LayoutParams;", "getLp", "()Landroid/view/WindowManager$LayoutParams;", "setLp", "(Landroid/view/WindowManager$LayoutParams;)V", "dm", "Landroid/util/DisplayMetrics;", "kotlin.jvm.PlatformType", "Landroid/util/DisplayMetrics;", "downX", "", "downY", "startX", "", "startY", "moved", "", "longPressed", "longPress", "Ljava/lang/Runnable;", "scale", "Landroid/view/ScaleGestureDetector;", "clamp", "", "p", "onTouchEvent", "e", "Landroid/view/MotionEvent;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    static final class Holder extends FrameLayout {
        private final DisplayMetrics dm;
        private float downX;
        private float downY;
        private final Runnable longPress;
        private boolean longPressed;
        private WindowManager.LayoutParams lp;
        private final WindowManager manager;
        private boolean moved;
        private final SharedPreferences prefs;
        private final ScaleGestureDetector scale;
        private int startX;
        private int startY;
        private final StateVideoView video;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Holder(Context ctx, WindowManager manager, SharedPreferences prefs) {
            super(ctx);
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(manager, "manager");
            Intrinsics.checkNotNullParameter(prefs, "prefs");
            this.manager = manager;
            this.prefs = prefs;
            StateVideoView $this$video_u24lambda_u240 = new StateVideoView(ctx);
            $this$video_u24lambda_u240.setCompact(true);
            this.video = $this$video_u24lambda_u240;
            this.dm = ctx.getResources().getDisplayMetrics();
            this.longPress = new Runnable() { // from class: com.candy.assistant.LiveGirlOverlay$Holder$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    LiveGirlOverlay.Holder.longPress$lambda$1(LiveGirlOverlay.this);
                }
            };
            this.scale = new ScaleGestureDetector(ctx, new ScaleGestureDetector.SimpleOnScaleGestureListener() { // from class: com.candy.assistant.LiveGirlOverlay$Holder$scale$1
                @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
                public boolean onScale(ScaleGestureDetector d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    WindowManager.LayoutParams p = LiveGirlOverlay.this.getLp();
                    if (p == null) {
                        return true;
                    }
                    int w = RangesKt.coerceIn((int) (p.width * d.getScaleFactor()), (int) (70 * LiveGirlOverlay.this.dm.density), (int) (280 * LiveGirlOverlay.this.dm.density));
                    p.x += (p.width - w) / 2;
                    p.width = w;
                    p.height = (w * 16) / 9;
                    LiveGirlOverlay.this.clamp(p);
                    try {
                        LiveGirlOverlay.this.manager.updateViewLayout(LiveGirlOverlay.this, p);
                    } catch (Throwable th) {
                    }
                    LiveGirlOverlay.this.moved = true;
                    return true;
                }
            });
            addView(this.video, new FrameLayout.LayoutParams(-1, -1));
            setImportantForAccessibility(2);
        }

        public final StateVideoView getVideo() {
            return this.video;
        }

        public final WindowManager.LayoutParams getLp() {
            return this.lp;
        }

        public final void setLp(WindowManager.LayoutParams layoutParams) {
            this.lp = layoutParams;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void longPress$lambda$1(Holder this$0) {
            if (this$0.moved) {
                return;
            }
            this$0.longPressed = true;
            LiveGirlOverlay.INSTANCE.hide();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void clamp(WindowManager.LayoutParams p) {
            p.x = RangesKt.coerceIn(p.x, (-p.width) / 3, this.dm.widthPixels - ((p.width * 2) / 3));
            p.y = RangesKt.coerceIn(p.y, 0, this.dm.heightPixels - (p.height / 3));
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            WindowManager.LayoutParams p = this.lp;
            if (p == null) {
                return false;
            }
            this.scale.onTouchEvent(e);
            if (this.scale.isInProgress()) {
                removeCallbacks(this.longPress);
                return true;
            }
            switch (e.getActionMasked()) {
                case 0:
                    this.downX = e.getRawX();
                    this.downY = e.getRawY();
                    this.startX = p.x;
                    this.startY = p.y;
                    this.moved = false;
                    this.longPressed = false;
                    postDelayed(this.longPress, 900L);
                    return true;
                case 1:
                case 3:
                    removeCallbacks(this.longPress);
                    if (!this.longPressed) {
                        this.prefs.edit().putInt("x", p.x).putInt("y", p.y).putInt("w", p.width).apply();
                    }
                    return true;
                case 2:
                    float dx = e.getRawX() - this.downX;
                    float dy = e.getRawY() - this.downY;
                    if (!this.moved && Math.abs(dx) + Math.abs(dy) > 12 * this.dm.density) {
                        this.moved = true;
                        removeCallbacks(this.longPress);
                    }
                    if (this.moved) {
                        p.x = this.startX + ((int) dx);
                        p.y = this.startY + ((int) dy);
                        clamp(p);
                        try {
                            this.manager.updateViewLayout(this, p);
                            break;
                        } catch (Throwable th) {
                        }
                    }
                    return true;
                default:
                    return true;
            }
        }
    }
}

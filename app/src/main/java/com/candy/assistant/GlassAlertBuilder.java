package com.candy.assistant;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CandyDesign.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0006H\u0002J \u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0017H\u0002J \u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u001c\u001a\u00020\u0017H\u0016J\b\u0010\u001d\u001a\u00020\u0017H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/candy/assistant/GlassAlertBuilder;", "Landroid/app/AlertDialog$Builder;", "ctx", "Landroid/content/Context;", "theme", "Lkotlin/Function0;", "Lcom/candy/assistant/CandyTheme;", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "lum", "", "c", "", "recolor", "", "v", "Landroid/view/View;", "t", "pillify", "dn", "", "styled", "Ljava/util/WeakHashMap;", "Landroid/app/AlertDialog;", "", "style", "d", "stylePage", "create", "show", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class GlassAlertBuilder extends AlertDialog.Builder {
    private final Context ctx;
    private final WeakHashMap<AlertDialog, Boolean> styled;
    private final Function0<CandyTheme> theme;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlassAlertBuilder(Context ctx, Function0<CandyTheme> theme) {
        super(ctx, theme.invoke().isLight() ? android.R.style.Theme_DeviceDefault_Light_Dialog_Alert : android.R.style.Theme_DeviceDefault_Dialog_Alert);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.ctx = ctx;
        this.theme = theme;
        this.styled = new WeakHashMap<>();
    }

    private final double lum(int c) {
        return (((((double) Color.red(c)) * 0.299d) + (((double) Color.green(c)) * 0.587d)) + (((double) Color.blue(c)) * 0.114d)) / 255.0d;
    }

    private final void recolor(View v, CandyTheme t) {
        if (v instanceof TextView) {
            boolean isBtn = v instanceof Button;
            if (!isBtn) {
                int c = ((TextView) v).getCurrentTextColor();
                if (t.isLight() && lum(c) > 0.78d) {
                    ((TextView) v).setTextColor(t.getText());
                } else if (!t.isLight() && lum(c) < 0.25d) {
                    ((TextView) v).setTextColor(t.getText());
                }
                int h = ((TextView) v).getCurrentHintTextColor();
                if (((TextView) v).getHint() != null && ((t.isLight() && lum(h) > 0.7d) || (!t.isLight() && lum(h) < 0.3d))) {
                    ((TextView) v).setHintTextColor(t.getMuted());
                }
            }
            if (v instanceof EditText) {
                ((EditText) v).setBackgroundTintList(ColorStateList.valueOf(t.getMuted()));
            }
            if ((v instanceof CompoundButton) && !(v instanceof Switch)) {
                ((CompoundButton) v).setButtonTintList(new ColorStateList(new int[][]{new int[]{android.R.attr.state_checked}, new int[0]}, new int[]{t.getAccent(), t.getMuted()}));
            }
        }
        boolean isBtn2 = v instanceof ViewGroup;
        if (isBtn2) {
            int childCount = ((ViewGroup) v).getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = ((ViewGroup) v).getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                recolor(childAt, t);
            }
        }
    }

    private final void pillify(View v, CandyTheme t, float dn) {
        if ((v instanceof EditText) && !Intrinsics.areEqual(((EditText) v).getTag(), "pill")) {
            ((EditText) v).setTag("pill");
            GlassBubbleDrawable $this$pillify_u24lambda_u240 = new GlassBubbleDrawable(dn, false, 14.0f);
            $this$pillify_u24lambda_u240.setClear(true);
            $this$pillify_u24lambda_u240.setStrong(0.5f);
            $this$pillify_u24lambda_u240.setOnLight(t.isLight());
            $this$pillify_u24lambda_u240.setThemeTint(t.getAccent());
            $this$pillify_u24lambda_u240.setSurfaceColor(t.getSurface());
            ((EditText) v).setBackground($this$pillify_u24lambda_u240);
            float f = 14;
            float f2 = 10;
            ((EditText) v).setPadding((int) (f * dn), (int) (f2 * dn), (int) (f * dn), (int) (f2 * dn));
        }
        if (v instanceof ViewGroup) {
            int childCount = ((ViewGroup) v).getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = ((ViewGroup) v).getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                pillify(childAt, t, dn);
            }
        }
    }

    private final void style(final AlertDialog d) {
        ViewTreeObserver viewTreeObserver;
        boolean z = true;
        if (this.styled.put(d, true) != null) {
            return;
        }
        try {
            final CandyTheme t = this.theme.invoke();
            final float dn = this.ctx.getResources().getDisplayMetrics().density;
            GradientDrawable $this$style_u24lambda_u241 = new GradientDrawable();
            $this$style_u24lambda_u241.setCornerRadius(dn * 28.0f);
            $this$style_u24lambda_u241.setColor(Color.argb(215, Color.red(t.getSurface()), Color.green(t.getSurface()), Color.blue(t.getSurface())));
            boolean z2 = false;
            GlassBubbleDrawable $this$style_u24lambda_u242 = new GlassBubbleDrawable(dn, false, 28.0f);
            $this$style_u24lambda_u242.setClear(true);
            $this$style_u24lambda_u242.setStrong(0.8f);
            $this$style_u24lambda_u242.setOnLight(t.isLight());
            $this$style_u24lambda_u242.setThemeTint(t.getAccent());
            $this$style_u24lambda_u242.setSurfaceColor(t.getSurface());
            InsetDrawable inset = new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{$this$style_u24lambda_u241, $this$style_u24lambda_u242}), (int) (6 * dn));
            int customId = this.ctx.getResources().getIdentifier("customPanel", "id", "android");
            try {
                if (d.getListView() == null) {
                    View viewFindViewById = d.findViewById(customId);
                    if (!(viewFindViewById != null && viewFindViewById.getVisibility() == 0)) {
                        z = false;
                    }
                }
                z2 = z;
            } catch (Throwable th) {
            }
            boolean isPage = z2;
            if (isPage) {
                stylePage(d, t, dn);
            } else {
                Window window = d.getWindow();
                if (window != null) {
                    window.setBackgroundDrawable(inset);
                }
            }
            final int titleId = this.ctx.getResources().getIdentifier("alertTitle", "id", "android");
            Window window2 = d.getWindow();
            View decorView = window2 != null ? window2.getDecorView() : null;
            final View decor = decorView;
            style$apply(decorView, this, t, dn, d, titleId);
            ViewTreeObserver.OnGlobalLayoutListener l = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.candy.assistant.GlassAlertBuilder$$ExternalSyntheticLambda0
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    GlassAlertBuilder.style$lambda$3(decor, GlassAlertBuilder.this, t, dn, d, titleId);
                }
            };
            if (decor == null || (viewTreeObserver = decor.getViewTreeObserver()) == null) {
                return;
            }
            viewTreeObserver.addOnGlobalLayoutListener(l);
        } catch (Throwable th2) {
        }
    }

    private static final void style$apply(View decor, GlassAlertBuilder this$0, CandyTheme t, float dn, AlertDialog $d, int titleId) {
        if (decor != null) {
            this$0.pillify(decor, t, dn);
            this$0.recolor(decor, t);
        }
        TextView textView = (TextView) $d.findViewById(titleId);
        if (textView != null) {
            textView.setTextColor(t.getText());
        }
        TextView textView2 = (TextView) $d.findViewById(android.R.id.message);
        if (textView2 != null) {
            textView2.setTextColor(t.getText());
        }
        int[] iArr = {-1, -2, -3};
        for (int i = 0; i < 3; i++) {
            int b = iArr[i];
            Button button = $d.getButton(b);
            if (button != null) {
                button.setTextColor(t.getAccent());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void style$lambda$3(View $decor, GlassAlertBuilder this$0, CandyTheme $t, float $dn, AlertDialog $d, int $titleId) {
        try {
            style$apply($decor, this$0, $t, $dn, $d, $titleId);
        } catch (Throwable th) {
        }
    }

    private final void stylePage(AlertDialog d, CandyTheme t, float dn) {
        Resources res = this.ctx.getResources();
        int sb = stylePage$sysDim(res, dn, "status_bar_height", 24);
        int nb = stylePage$sysDim(res, dn, "navigation_bar_height", 0);
        Window w = d.getWindow();
        if (w == null) {
            return;
        }
        w.setLayout(-1, -1);
        w.setGravity(48);
        w.setSoftInputMode(16);
        GradientDrawable bg = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{t.getBgTop(), t.getBgBottom()});
        GradientDrawable $this$stylePage_u24lambda_u244 = new GradientDrawable();
        $this$stylePage_u24lambda_u244.setCornerRadius(dn * 28.0f);
        $this$stylePage_u24lambda_u244.setColor(Color.argb(250, Color.red(t.getSurface()), Color.green(t.getSurface()), Color.blue(t.getSurface())));
        GlassBubbleDrawable glass = new GlassBubbleDrawable(dn, false, 28.0f);
        glass.setClear(true);
        glass.setStrong(0.8f);
        glass.setOnLight(t.isLight());
        glass.setThemeTint(t.getAccent());
        glass.setSurfaceColor(t.getSurface());
        LayerDrawable card = new LayerDrawable(new Drawable[]{$this$stylePage_u24lambda_u244, glass});
        LayerDrawable layers = new LayerDrawable(new Drawable[]{bg, card});
        int side = (int) (14 * dn);
        float f = 10;
        layers.setLayerInset(1, side, sb + ((int) (f * dn)), side, nb + ((int) (f * dn)));
        w.setBackgroundDrawable(layers);
        int padX = ((int) (12 * dn)) + side;
        float f2 = 22;
        w.getDecorView().setPadding(padX, ((int) (f2 * dn)) + sb, padX, ((int) (f2 * dn)) + nb);
        int panelId = res.getIdentifier("parentPanel", "id", "android");
        View it = d.findViewById(panelId);
        if (it != null) {
            ViewGroup.LayoutParams $this$stylePage_u24lambda_u247_u24lambda_u246 = it.getLayoutParams();
            $this$stylePage_u24lambda_u247_u24lambda_u246.height = -1;
            it.setLayoutParams($this$stylePage_u24lambda_u247_u24lambda_u246);
            it.requestLayout();
        }
        int titleId = res.getIdentifier("alertTitle", "id", "android");
        TextView $this$stylePage_u24lambda_u248 = (TextView) d.findViewById(titleId);
        if ($this$stylePage_u24lambda_u248 != null) {
            $this$stylePage_u24lambda_u248.setTextSize(24.0f);
            $this$stylePage_u24lambda_u248.setTypeface(Typeface.DEFAULT_BOLD);
            $this$stylePage_u24lambda_u248.setTextColor(t.getAccent());
        }
    }

    private static final int stylePage$sysDim(Resources res, float $dn, String name, int fallbackDp) {
        int id = res.getIdentifier(name, "dimen", "android");
        return id > 0 ? res.getDimensionPixelSize(id) : (int) (fallbackDp * $dn);
    }

    @Override // android.app.AlertDialog.Builder
    public AlertDialog create() {
        final AlertDialog d = super.create();
        d.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.candy.assistant.GlassAlertBuilder$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                GlassAlertBuilder.create$lambda$9(GlassAlertBuilder.this, d, dialogInterface);
            }
        });
        Intrinsics.checkNotNull(d);
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void create$lambda$9(GlassAlertBuilder this$0, AlertDialog $d, DialogInterface it) {
        Intrinsics.checkNotNull($d);
        this$0.style($d);
    }

    @Override // android.app.AlertDialog.Builder
    public AlertDialog show() {
        AlertDialog d = create();
        d.show();
        style(d);
        return d;
    }
}

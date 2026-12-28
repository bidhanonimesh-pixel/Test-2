package com.candy.assistant;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: BrainWhiteboard.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\b\u0010\u000e\u001a\u00020\u000bH\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/candy/assistant/WhiteboardActivity;", "Landroid/app/Activity;", "<init>", "()V", "board", "Lcom/candy/assistant/WhiteboardView;", "titleView", "Landroid/widget/TextView;", "refresh", "Ljava/lang/Runnable;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class WhiteboardActivity extends Activity {
    private WhiteboardView board;
    private final Runnable refresh = new Runnable() { // from class: com.candy.assistant.WhiteboardActivity$$ExternalSyntheticLambda0
        @Override // java.lang.Runnable
        public final void run() {
            WhiteboardActivity.refresh$lambda$0(WhiteboardActivity.this);
        }
    };
    private TextView titleView;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refresh$lambda$0(WhiteboardActivity this$0) {
        WhiteboardView whiteboardView = this$0.board;
        if (whiteboardView != null) {
            whiteboardView.invalidate();
        }
        TextView textView = this$0.titleView;
        if (textView != null) {
            textView.setText(WhiteboardState.INSTANCE.getTitle());
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FrameLayout root = new FrameLayout(this);
        WhiteboardView v = new WhiteboardView(this);
        this.board = v;
        root.addView(v, new FrameLayout.LayoutParams(-1, -1));
        float density = getResources().getDisplayMetrics().density;
        TextView title = new TextView(this);
        title.setTextColor(Color.rgb(34, 229, KotlinVersion.MAX_COMPONENT_VALUE));
        title.setTextSize(2, 16.0f);
        title.setText(WhiteboardState.INSTANCE.getTitle());
        this.titleView = title;
        FrameLayout.LayoutParams $this$onCreate_u24lambda_u242 = new FrameLayout.LayoutParams(-2, -2, 8388659);
        float f = 16;
        $this$onCreate_u24lambda_u242.leftMargin = (int) (f * density);
        $this$onCreate_u24lambda_u242.topMargin = (int) (f * density);
        Unit unit = Unit.INSTANCE;
        root.addView(title, $this$onCreate_u24lambda_u242);
        TextView $this$onCreate_u24lambda_u244 = new TextView(this);
        $this$onCreate_u24lambda_u244.setText("X");
        $this$onCreate_u24lambda_u244.setTextColor(-1);
        $this$onCreate_u24lambda_u244.setTextSize(2, 18.0f);
        $this$onCreate_u24lambda_u244.setGravity(17);
        $this$onCreate_u24lambda_u244.setBackgroundColor(Color.argb(90, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE));
        $this$onCreate_u24lambda_u244.setOnClickListener(new View.OnClickListener() { // from class: com.candy.assistant.WhiteboardActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WhiteboardActivity.this.finish();
            }
        });
        int size = (int) (40 * density);
        FrameLayout.LayoutParams $this$onCreate_u24lambda_u245 = new FrameLayout.LayoutParams(size, size, 8388661);
        float f2 = 12;
        $this$onCreate_u24lambda_u245.rightMargin = (int) (f2 * density);
        $this$onCreate_u24lambda_u245.topMargin = (int) (f2 * density);
        Unit unit2 = Unit.INSTANCE;
        root.addView($this$onCreate_u24lambda_u244, $this$onCreate_u24lambda_u245);
        setContentView(root);
        WhiteboardState.INSTANCE.setAttached(this);
        WhiteboardState.INSTANCE.setListener(new Function0() { // from class: com.candy.assistant.WhiteboardActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WhiteboardActivity.onCreate$lambda$6(WhiteboardActivity.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$6(WhiteboardActivity this$0) {
        this$0.refresh.run();
        return Unit.INSTANCE;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        WhiteboardState.INSTANCE.setListener(null);
        if (WhiteboardState.INSTANCE.getAttached() == this) {
            WhiteboardState.INSTANCE.setAttached(null);
        }
        this.board = null;
        this.titleView = null;
        super.onDestroy();
    }
}

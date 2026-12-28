package com.candy.assistant;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Editable;
import android.text.Layout;
import android.widget.EditText;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CodingKit.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u001c\u001a\u00020\rJ\b\u0010\u001d\u001a\u00020\bH\u0002J\u0018\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bH\u0014J\u0010\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#H\u0014RL\u0010\u0006\u001a4\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/candy/assistant/CodeEditText;", "Landroid/widget/EditText;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "onCursor", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "line", "col", "", "getOnCursor", "()Lkotlin/jvm/functions/Function2;", "setOnCursor", "(Lkotlin/jvm/functions/Function2;)V", "density", "", "numPaint", "Landroid/graphics/Paint;", "numActivePaint", "gutterPaint", "linePaint", "dividerPaint", "gutterPx", "basePadRight", "refreshGutter", "lineCountLogical", "onSelectionChanged", "selStart", "selEnd", "onDraw", "canvas", "Landroid/graphics/Canvas;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CodeEditText extends EditText {
    private int basePadRight;
    private final float density;
    private final Paint dividerPaint;
    private final Paint gutterPaint;
    private int gutterPx;
    private final Paint linePaint;
    private final Paint numActivePaint;
    private final Paint numPaint;
    private Function2<? super Integer, ? super Integer, Unit> onCursor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CodeEditText(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.density = context.getResources().getDisplayMetrics().density;
        this.numPaint = new Paint(1);
        this.numActivePaint = new Paint(1);
        this.gutterPaint = new Paint();
        this.linePaint = new Paint();
        this.dividerPaint = new Paint();
        setTypeface(Typeface.MONOSPACE);
        this.numPaint.setTypeface(Typeface.MONOSPACE);
        this.numActivePaint.setTypeface(Typeface.MONOSPACE);
        this.numPaint.setTextAlign(Paint.Align.RIGHT);
        this.numActivePaint.setTextAlign(Paint.Align.RIGHT);
        this.numPaint.setColor(Color.parseColor("#6E7681"));
        this.numActivePaint.setColor(Color.parseColor("#C6C6C6"));
        this.gutterPaint.setColor(Color.parseColor("#1E1E1E"));
        this.linePaint.setColor(Color.parseColor("#14FFFFFF"));
        this.dividerPaint.setColor(Color.parseColor("#22FFFFFF"));
        setBackground(null);
        refreshGutter();
    }

    public final Function2<Integer, Integer, Unit> getOnCursor() {
        return (Function2<Integer, Integer, Unit>) this.onCursor;
    }

    public final void setOnCursor(Function2<? super Integer, ? super Integer, Unit> function2) {
        this.onCursor = (Function2<Integer, Integer, Unit>) function2;
    }

    public final void refreshGutter() {
        int digits = Math.max(2, String.valueOf(lineCountLogical()).length());
        this.numPaint.setTextSize(getTextSize() * 0.92f);
        this.numActivePaint.setTextSize(getTextSize() * 0.92f);
        int w = (int) ((this.numPaint.measureText("0") * digits) + (22 * this.density));
        if (w != this.gutterPx || this.basePadRight == 0) {
            this.gutterPx = w;
            if (this.basePadRight == 0) {
                this.basePadRight = (int) (12 * this.density);
            }
            float f = 8;
            setPadding(this.gutterPx + ((int) (10 * this.density)), (int) (this.density * f), this.basePadRight, (int) (f * this.density));
        }
    }

    private final int lineCountLogical() {
        Editable t = getText();
        if (t == null) {
            return 1;
        }
        int n = 1;
        int length = t.length();
        for (int i = 0; i < length; i++) {
            if (t.charAt(i) == '\n') {
                n++;
            }
        }
        return n;
    }

    @Override // android.widget.TextView
    protected void onSelectionChanged(int selStart, int selEnd) {
        Editable t;
        super.onSelectionChanged(selStart, selEnd);
        Function2<? super Integer, ? super Integer, Unit> function2 = this.onCursor;
        if (function2 == null || (t = getText()) == null) {
            return;
        }
        int pos = RangesKt.coerceIn(selStart, 0, t.length());
        int line = 1;
        int last = -1;
        for (int i = 0; i < pos; i++) {
            if (t.charAt(i) == '\n') {
                line++;
                last = i;
            }
        }
        function2.invoke(Integer.valueOf(line), Integer.valueOf(pos - last));
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        char c;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Layout l = getLayout();
        Editable t = getText();
        if (l != null && t != null) {
            int top = getScrollY();
            int bottom = getScrollY() + getHeight();
            int sel = RangesKt.coerceIn(getSelectionStart(), 0, t.length());
            int curLine = l.getLineForOffset(sel);
            canvas.drawRect(this.gutterPx, l.getLineTop(curLine) + getExtendedPaddingTop(), getWidth(), l.getLineBottom(curLine) + getExtendedPaddingTop(), this.linePaint);
            super.onDraw(canvas);
            canvas.drawRect(0.0f, top, this.gutterPx, bottom, this.gutterPaint);
            canvas.drawRect(this.gutterPx - 1.0f, top, this.gutterPx, bottom, this.dividerPaint);
            int curNumber = 0;
            int i = 0;
            char c2 = '\n';
            if (0 <= curLine) {
                while (true) {
                    int st = l.getLineStart(i);
                    if (i == 0 || t.charAt(st - 1) == '\n') {
                        curNumber++;
                    }
                    if (i == curLine) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            int number = 0;
            float right = this.gutterPx - (10 * this.density);
            int i2 = 0;
            int lineCount = l.getLineCount();
            while (i2 < lineCount) {
                int start = l.getLineStart(i2);
                if (i2 == 0 || t.charAt(start - 1) == c2) {
                    number++;
                }
                int y = l.getLineBaseline(i2) + getExtendedPaddingTop();
                int i3 = lineCount;
                int top2 = top;
                int sel2 = sel;
                if (y < top - (4 * this.density)) {
                    c = '\n';
                } else if (l.getLineTop(i2) + getExtendedPaddingTop() <= bottom) {
                    if (i2 != 0) {
                        c = '\n';
                        if (t.charAt(start - 1) == '\n') {
                        }
                    } else {
                        c = '\n';
                    }
                    canvas.drawText(String.valueOf(number), right, y, number == curNumber ? this.numActivePaint : this.numPaint);
                } else {
                    return;
                }
                i2++;
                c2 = c;
                lineCount = i3;
                top = top2;
                sel = sel2;
            }
            return;
        }
        super.onDraw(canvas);
    }
}

package com.candy.assistant;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.pdf.PdfDocument;
import android.net.Uri;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DocumentPdf.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001DB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0018J,\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u001fH\u0002J\u0010\u0010!\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\u0018\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u0005H\u0002J&\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00130&2\u0006\u0010'\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001dH\u0002J\u001c\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010,\u001a\u0004\u0018\u00010\u0016H\u0002J0\u0010-\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020+2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u001f2\u0006\u00104\u001a\u00020\u001dH\u0002J\u0010\u00105\u001a\u00020\u00132\u0006\u00106\u001a\u00020\u0013H\u0002J8\u00107\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020/2\u0006\u00108\u001a\u00020\u001d2\u0006\u00109\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020\u001d2\u0006\u0010;\u001a\u00020\u001d2\u0006\u00104\u001a\u00020\u001dH\u0002J.\u0010<\u001a \u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130&\u0012\n\u0012\b\u0012\u0004\u0012\u00020>0&0=2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\"\u0010?\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020A2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010B\u001a\u0004\u0018\u00010+H\u0002J\"\u0010C\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020A2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010B\u001a\u0004\u0018\u00010+H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/candy/assistant/DocumentPdf;", "", "<init>", "()V", "W", "", "H", "NAVY", "NAVY_2", "CYAN", "PINK", "INK", "MUTED", "SOFT", "render", "", "ctx", "Landroid/content/Context;", "type", "", "content", "photoUri", "Landroid/net/Uri;", "out", "Ljava/io/OutputStream;", "paint", "Landroid/graphics/Paint;", "color", "size", "", "bold", "", "medium", "fill", "isHeading", "line", "index", "wrap", "", "text", "p", "maxWidth", "loadPhoto", "Landroid/graphics/Bitmap;", "uri", "drawPhoto", "c", "Landroid/graphics/Canvas;", "bmp", "dst", "Landroid/graphics/RectF;", "circle", "radius", "initials", "name", "gradientBar", "l", "t", "r", "b", "parseResume", "Lkotlin/Triple;", "Lcom/candy/assistant/DocumentPdf$Section;", "renderResume", "pdf", "Landroid/graphics/pdf/PdfDocument;", "photo", "renderBiodata", "Section", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class DocumentPdf {
    private static final int H = 842;
    private static final int W = 595;
    public static final DocumentPdf INSTANCE = new DocumentPdf();
    private static final int NAVY = Color.rgb(22, 30, 66);
    private static final int NAVY_2 = Color.rgb(44, 58, 125);
    private static final int CYAN = Color.rgb(64, 201, 245);
    private static final int PINK = Color.rgb(236, 112, 208);
    private static final int INK = Color.rgb(32, 38, 56);
    private static final int MUTED = Color.rgb(104, 112, 138);
    private static final int SOFT = Color.rgb(241, 244, 252);

    private DocumentPdf() {
    }

    public final void render(Context ctx, String type, String content, Uri photoUri, OutputStream out) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(out, "out");
        Bitmap photo = loadPhoto(ctx, photoUri);
        PdfDocument pdf = new PdfDocument();
        try {
            if (Intrinsics.areEqual(type, "Resume")) {
                renderResume(pdf, content, photo);
            } else {
                renderBiodata(pdf, content, photo);
            }
            pdf.writeTo(out);
        } finally {
            pdf.close();
            if (photo != null) {
                photo.recycle();
            }
        }
    }

    static /* synthetic */ Paint paint$default(DocumentPdf documentPdf, int i, float f, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        return documentPdf.paint(i, f, z, z2);
    }

    private final Paint paint(int color, float size, boolean bold, boolean medium) {
        Typeface typefaceCreate;
        Paint $this$paint_u24lambda_u240 = new Paint(1);
        $this$paint_u24lambda_u240.setColor(color);
        $this$paint_u24lambda_u240.setTextSize(size);
        if (bold) {
            typefaceCreate = Typeface.create("sans-serif", 1);
        } else if (medium) {
            typefaceCreate = Typeface.create("sans-serif-medium", 0);
        } else {
            typefaceCreate = Typeface.create("sans-serif", 0);
        }
        $this$paint_u24lambda_u240.setTypeface(typefaceCreate);
        return $this$paint_u24lambda_u240;
    }

    private final Paint fill(int color) {
        Paint $this$fill_u24lambda_u241 = new Paint(1);
        $this$fill_u24lambda_u241.setColor(color);
        $this$fill_u24lambda_u241.setStyle(Paint.Style.FILL);
        return $this$fill_u24lambda_u241;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    private final boolean isHeading(String line, int index) {
        boolean z;
        if (index <= 0 || StringsKt.isBlank(line) || line.length() >= 42) {
            return false;
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String upperCase = line.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (!Intrinsics.areEqual(line, upperCase)) {
            return false;
        }
        String $this$any$iv = line;
        for (int i = 0; i < $this$any$iv.length(); i++) {
            char element$iv = $this$any$iv.charAt(i);
            if (Character.isLetter(element$iv)) {
                z = true;
                if (z) {
                    return true;
                }
                return false;
            }
        }
        z = false;
        if (z) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0132  */
    private final List<String> wrap(String text, Paint p, float maxWidth) {
        Iterable $this$forEach$iv;
        int $i$f$forEach;
        Iterator it;
        int i;
        Iterable $this$forEach$iv2;
        int i2;
        String str;
        int $i$f$forEach2;
        Iterator it2;
        ArrayList result = new ArrayList();
        int i3 = 1;
        int i4 = 0;
        Iterable $this$forEach$iv3 = KtCompat.split$default((CharSequence) text, new String[]{"\n"}, false, 0, 6, (Object) null);
        int $i$f$forEach3 = 0;
        Iterator it3 = $this$forEach$iv3.iterator();
        while (it3.hasNext()) {
            Object element$iv = it3.next();
            String raw = (String) element$iv;
            if (StringsKt.isBlank(raw)) {
                result.add("");
                $this$forEach$iv = $this$forEach$iv3;
                $i$f$forEach = $i$f$forEach3;
                it = it3;
                i = i4;
            } else {
                String str2 = "";
                for (Object element$iv2 : new Regex("\\s+").split(StringsKt.trim((CharSequence) raw).toString(), i4)) {
                    String word = (String) element$iv2;
                    String w = word;
                    while (true) {
                        if (p.measureText(w) <= maxWidth) {
                            $this$forEach$iv2 = $this$forEach$iv3;
                            i2 = 0;
                            break;
                        }
                        $this$forEach$iv2 = $this$forEach$iv3;
                        if (w.length() <= i3) {
                            i2 = 0;
                            break;
                        }
                        int cut = w.length() - i3;
                        while (true) {
                            $i$f$forEach2 = $i$f$forEach3;
                            if (cut <= i3) {
                                it2 = it3;
                                break;
                            }
                            it2 = it3;
                            String strSubstring = w.substring(0, cut);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            if (p.measureText(strSubstring) <= maxWidth) {
                                break;
                            }
                            cut--;
                            $i$f$forEach3 = $i$f$forEach2;
                            it3 = it2;
                            i3 = 1;
                        }
                        if (str2.length() > 0) {
                            result.add(str2);
                            str2 = "";
                        }
                        String strSubstring2 = w.substring(0, cut);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        result.add(strSubstring2);
                        String strSubstring3 = w.substring(cut);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        w = strSubstring3;
                        $this$forEach$iv3 = $this$forEach$iv2;
                        $i$f$forEach3 = $i$f$forEach2;
                        it3 = it2;
                        i3 = 1;
                    }
                    String candidate = (str2.length() == 0 ? 1 : i2) != 0 ? w : ((Object) str2) + " " + w;
                    if (p.measureText(candidate) <= maxWidth) {
                        str = candidate;
                    } else if ((str2.length() > 0 ? 1 : i2) != 0) {
                        result.add(str2);
                        str = w;
                    } else {
                        str = candidate;
                    }
                    str2 = str;
                    i4 = i2;
                    $this$forEach$iv3 = $this$forEach$iv2;
                    $i$f$forEach3 = $i$f$forEach3;
                    it3 = it3;
                    i3 = 1;
                }
                $this$forEach$iv = $this$forEach$iv3;
                $i$f$forEach = $i$f$forEach3;
                it = it3;
                i = i4;
                if ((str2.length() > 0 ? 1 : i) != 0) {
                    result.add(str2);
                }
            }
            i4 = i;
            $this$forEach$iv3 = $this$forEach$iv;
            $i$f$forEach3 = $i$f$forEach;
            it3 = it;
            i3 = 1;
        }
        return result;
    }

    private final Bitmap loadPhoto(Context ctx, Uri uri) {
        if (uri == null) {
            return null;
        }
        try {
            BitmapFactory.Options bounds = new BitmapFactory.Options();
            bounds.inJustDecodeBounds = true;
            InputStream inputStreamOpenInputStream = ctx.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                InputStream inputStream = inputStreamOpenInputStream;
                try {
                    InputStream it = inputStream;
                    BitmapFactory.decodeStream(it, null, bounds);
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
            int sample = 1;
            while (true) {
                if (bounds.outWidth / sample <= 900 && bounds.outHeight / sample <= 900) {
                    break;
                }
                sample *= 2;
            }
            BitmapFactory.Options opts = new BitmapFactory.Options();
            opts.inSampleSize = sample;
            InputStream inputStreamOpenInputStream2 = ctx.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream2 == null) {
                return null;
            }
            InputStream inputStream2 = inputStreamOpenInputStream2;
            try {
                InputStream it2 = inputStream2;
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(it2, null, opts);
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

    private final void drawPhoto(Canvas c, Bitmap bmp, RectF dst, boolean circle, float radius) {
        Rect rect;
        if (bmp.getWidth() / bmp.getHeight() > dst.width() / dst.height()) {
            int w = RangesKt.coerceIn((int) ((bmp.getHeight() * dst.width()) / dst.height()), 1, bmp.getWidth());
            rect = new Rect((bmp.getWidth() - w) / 2, 0, (bmp.getWidth() + w) / 2, bmp.getHeight());
        } else {
            int h = RangesKt.coerceIn((int) ((bmp.getWidth() * dst.height()) / dst.width()), 1, bmp.getHeight());
            rect = new Rect(0, (bmp.getHeight() - h) / 2, bmp.getWidth(), (bmp.getHeight() + h) / 2);
        }
        Rect src = rect;
        c.save();
        Path path = new Path();
        Path.Direction direction = Path.Direction.CW;
        if (circle) {
            path.addOval(dst, direction);
        } else {
            path.addRoundRect(dst, radius, radius, direction);
        }
        c.clipPath(path);
        c.drawBitmap(bmp, src, dst, new Paint(3));
        c.restore();
    }

    private final String initials(String name) {
        Iterable $this$filter$iv = new Regex("\\s+").split(StringsKt.trim((CharSequence) name).toString(), 0);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!StringsKt.isBlank(it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        String strJoinToString$default = KtCompat.joinToString$default(CollectionsKt.take((List) destination$iv$iv, 2), "", null, null, 0, null, new Function1() { // from class: com.candy.assistant.DocumentPdf$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DocumentPdf.initials$lambda$10((String) obj);
            }
        }, 30, null);
        if (StringsKt.isBlank(strJoinToString$default)) {
            strJoinToString$default = "M";
        }
        return strJoinToString$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence initials$lambda$10(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String strValueOf = String.valueOf(StringsKt.first(it));
        Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    private final void gradientBar(Canvas c, float l, float t, float r, float b, float radius) {
        Paint p = new Paint(1);
        p.setShader(new LinearGradient(l, t, r, b, CYAN, PINK, Shader.TileMode.CLAMP));
        c.drawRoundRect(l, t, r, b, radius, radius, p);
    }

    /* JADX INFO: compiled from: DocumentPdf.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/candy/assistant/DocumentPdf$Section;", "", "title", "", "body", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getBody", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    private static final class Section {
        private final String body;
        private final String title;

        public Section(String title, String body) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(body, "body");
            this.title = title;
            this.body = body;
        }

        public final String getBody() {
            return this.body;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v3, types: [T, java.lang.String] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final Triple<String, List<String>, List<Section>> parseResume(String content) {
        List<String> list;
        List<String> listLines = StringsKt.lines(content);
        String str = (String) CollectionsKt.firstOrNull((List) listLines);
        if (str == null) {
            str = "";
        }
        String string = StringsKt.trim((CharSequence) str).toString();
        if (StringsKt.isBlank(string)) {
            string = "Your Name";
        }
        String name = string;
        ArrayList contact = new ArrayList();
        ArrayList sections = new ArrayList();
        Ref.ObjectRef title = new Ref.ObjectRef();
        StringBuilder buf = new StringBuilder();
        List<String> $this$forEachIndexed$iv = listLines;
        int i = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String raw = (String) item$iv;
            if (i != 0) {
                var string2 = StringsKt.trim((CharSequence) raw).toString();
                if (INSTANCE.isHeading(string2, i)) {
                    parseResume$flush(title, buf, sections);
                    title.element = string2;
                    list = listLines;
                } else {
                    list = listLines;
                    if (title.element != null) {
                        buf.append(raw).append('\n');
                    } else if (!StringsKt.isBlank((CharSequence) string2)) {
                        Iterable $this$map$iv = KtCompat.split$default((CharSequence) string2, new String[]{"|"}, false, 0, 6, (Object) null);
                        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        Iterable $this$mapTo$iv$iv = $this$map$iv;
                        for (Object item$iv$iv : $this$mapTo$iv$iv) {
                            String it = (String) item$iv$iv;
                            destination$iv$iv.add(StringsKt.trim((CharSequence) it).toString());
                            $this$mapTo$iv$iv = $this$mapTo$iv$iv;
                        }
                        Iterable $this$filter$iv = (List) destination$iv$iv;
                        Collection destination$iv$iv2 = new ArrayList();
                        for (Object element$iv$iv : $this$filter$iv) {
                            Iterable $this$filter$iv2 = $this$filter$iv;
                            String it2 = (String) element$iv$iv;
                            if (!StringsKt.isBlank(it2)) {
                                destination$iv$iv2.add(element$iv$iv);
                            }
                            $this$filter$iv = $this$filter$iv2;
                        }
                        Iterable $this$forEach$iv = (List) destination$iv$iv2;
                        for (Object element$iv : $this$forEach$iv) {
                            Iterable $this$forEach$iv2 = $this$forEach$iv;
                            String it3 = (String) element$iv;
                            contact.add(it3);
                            $this$forEach$iv = $this$forEach$iv2;
                        }
                    }
                }
            } else {
                list = listLines;
            }
            i = index$iv;
            listLines = list;
            $this$forEachIndexed$iv = $this$forEachIndexed$iv;
        }
        parseResume$flush(title, buf, sections);
        return new Triple<>(name, contact, sections);
    }

    private static final void parseResume$flush(Ref.ObjectRef<String> objectRef, StringBuilder buf, ArrayList<Section> arrayList) {
        String it = objectRef.element;
        if (it != null) {
            String string = buf.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            arrayList.add(new Section(it, StringsKt.trim((CharSequence) string).toString()));
        }
        buf.setLength(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, android.graphics.pdf.PdfDocument$Page] */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, android.graphics.Canvas] */
    private final void renderResume(PdfDocument pdf, String content, Bitmap photo) {
        Ref.ObjectRef c;
        RectF circle;
        char c2;
        float cx;
        Triple<String, List<String>, List<Section>> resume = parseResume(content);
        String name = resume.component1();
        List<String> listComponent2 = resume.component2();
        Iterable iterable = (List) resume.component3();
        Set sideKeys = SetsKt.setOf(new String[]{"SKILLS", "LANGUAGES"});
        Iterable $this$filter$iv = iterable;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Section it = (Section) element$iv$iv;
            if (sideKeys.contains(it.getTitle())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable side = (List) destination$iv$iv;
        Iterable $this$filter$iv2 = iterable;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            Section it2 = (Section) element$iv$iv2;
            if (!sideKeys.contains(it2.getTitle())) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        Iterable main = (List) destination$iv$iv2;
        float mainX = 188.0f + 28.0f;
        float mainW = (W - mainX) - 34.0f;
        Paint titleP = paint$default(this, NAVY, 27.0f, true, false, 8, null);
        Paint $this$renderResume_u24lambda_u2421 = paint$default(this, NAVY_2, 12.5f, true, false, 8, null);
        $this$renderResume_u24lambda_u2421.setLetterSpacing(0.12f);
        Paint headP = $this$renderResume_u24lambda_u2421;
        Paint bodyP = paint$default(this, INK, 10.8f, false, false, 12, null);
        Paint bodyP2 = bodyP;
        Paint $this$renderResume_u24lambda_u2422 = paint$default(this, CYAN, 11.0f, true, false, 8, null);
        $this$renderResume_u24lambda_u2422.setLetterSpacing(0.14f);
        Paint sideBodyP = paint$default(this, Color.rgb(225, 231, 250), 10.2f, false, false, 12, null);
        Ref.IntRef pageNum = new Ref.IntRef();
        pageNum.element = 1;
        Ref.ObjectRef page = new Ref.ObjectRef();
        page.element = pdf.startPage(new PdfDocument.PageInfo.Builder(W, H, pageNum.element).create());
        Ref.ObjectRef c3 = new Ref.ObjectRef();
        c3.element = ((PdfDocument.Page) page.element).getCanvas();
        renderResume$drawSidebarBase(c3, 188.0f);
        float cx2 = 188.0f / 2.0f;
        Paint $this$renderResume_u24lambda_u2424 = new Paint(1);
        $this$renderResume_u24lambda_u2424.setStyle(Paint.Style.STROKE);
        $this$renderResume_u24lambda_u2424.setStrokeWidth(3.5f);
        float f = 2;
        $this$renderResume_u24lambda_u2424.setShader(new LinearGradient(cx2 - 52.0f, 40.0f, cx2 + 52.0f, (52.0f * f) + 40.0f, CYAN, PINK, Shader.TileMode.CLAMP));
        RectF circle2 = new RectF(cx2 - 52.0f, 44.0f, cx2 + 52.0f, (f * 52.0f) + 44.0f);
        if (photo != null) {
            Canvas element = (Canvas) c3.element;
            Intrinsics.checkNotNullExpressionValue(element, "element");
            c = c3;
            drawPhoto(element, photo, circle2, true, 0.0f);
            circle = circle2;
            cx = cx2;
            c2 = 2;
        } else {
            c = c3;
            ((Canvas) c.element).drawOval(circle2, fill(NAVY_2));
            circle = circle2;
            c2 = 2;
            Paint ip = paint$default(this, -1, 34.0f, true, false, 8, null);
            ip.setTextAlign(Paint.Align.CENTER);
            cx = cx2;
            ((Canvas) c.element).drawText(initials(name), cx, circle.centerY() + 12.0f, ip);
        }
        RectF circle3 = circle;
        ((Canvas) c.element).drawOval(new RectF(circle3.left - 5.0f, circle3.top - 5.0f, circle3.right + 5.0f, circle3.bottom + 5.0f), $this$renderResume_u24lambda_u2424);
        Ref.FloatRef sy = new Ref.FloatRef();
        sy.element = circle3.bottom + 40.0f;
        renderResume$sideSection(sy, c, 22.0f, $this$renderResume_u24lambda_u2422, sideBodyP, 188.0f, "CONTACT", listComponent2, false);
        Iterable $this$forEach$iv = side;
        int $i$f$forEach = 0;
        for (Object element$iv : $this$forEach$iv) {
            Section sec = (Section) element$iv;
            Iterable $this$forEach$iv2 = $this$forEach$iv;
            Iterable $this$map$iv = new Regex("[\\n,;•]").split(sec.getBody(), 0);
            int $i$f$map = 0;
            int $i$f$forEach2 = $i$f$forEach;
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterable $this$mapTo$iv$iv = $this$map$iv;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                String it3 = (String) item$iv$iv;
                destination$iv$iv3.add(StringsKt.trim((CharSequence) StringsKt.trimStart(StringsKt.trim((CharSequence) it3).toString(), '-', '*')).toString());
                $i$f$map = $i$f$map;
                $this$map$iv = $this$map$iv;
                $this$mapTo$iv$iv = $this$mapTo$iv$iv;
            }
            Iterable $this$filter$iv3 = (List) destination$iv$iv3;
            Collection destination$iv$iv4 = new ArrayList();
            for (Object element$iv$iv3 : $this$filter$iv3) {
                String it4 = (String) element$iv$iv3;
                if (!StringsKt.isBlank(it4)) {
                    destination$iv$iv4.add(element$iv$iv3);
                }
            }
            List items = (List) destination$iv$iv4;
            renderResume$sideSection(sy, c, 22.0f, $this$renderResume_u24lambda_u2422, sideBodyP, 188.0f, sec.getTitle(), items, true);
            $this$forEach$iv = $this$forEach$iv2;
            $i$f$forEach = $i$f$forEach2;
        }
        Ref.FloatRef y = new Ref.FloatRef();
        y.element = 70.0f;
        Iterable $this$forEach$iv3 = wrap(name, titleP, mainW);
        int $i$f$forEach3 = 0;
        for (Object element$iv2 : $this$forEach$iv3) {
            String ln = (String) element$iv2;
            ((Canvas) c.element).drawText(ln, mainX, y.element, titleP);
            y.element += 32.0f;
            $this$forEach$iv3 = $this$forEach$iv3;
            $i$f$forEach3 = $i$f$forEach3;
        }
        Canvas element2 = (Canvas) c.element;
        Intrinsics.checkNotNullExpressionValue(element2, "element");
        float mainX2 = mainX;
        gradientBar((Canvas) element2, mainX, y.element - 18.0f, mainX + 64.0f, y.element - 14.5f, 2.0f);
        y.element += 14.0f;
        for (Object element$iv3 : main) {
            Section sec2 = (Section) element$iv3;
            if (y.element + 60.0f > 798.0f) {
                renderResume$newPage(pdf, page, pageNum, c, y, 188.0f);
            }
            String title = sec2.getTitle();
            String heading = Intrinsics.areEqual(title, "CAREER OBJECTIVE") ? "PROFILE" : Intrinsics.areEqual(title, "PROJECTS & ACHIEVEMENTS") ? "PROJECTS" : sec2.getTitle();
            float mainX3 = mainX2;
            ((Canvas) c.element).drawRoundRect(mainX3, y.element - 11.0f, mainX3 + 4.0f, y.element + 3.0f, 2.0f, 2.0f, INSTANCE.fill(CYAN));
            Paint headP2 = headP;
            ((Canvas) c.element).drawText(heading, mainX3 + 12.0f, y.element, headP2);
            ((Canvas) c.element).drawRect(mainX3 + 12.0f + headP2.measureText(heading) + 10.0f, y.element - 4.0f, mainX3 + mainW, y.element - 3.4f, INSTANCE.fill(Color.rgb(222, 227, 242)));
            y.element += 22.0f;
            Paint bodyP3 = bodyP2;
            for (Object element$iv4 : INSTANCE.wrap(sec2.getBody(), bodyP3, mainW)) {
                String str = (String) element$iv4;
                if (y.element > 798.0f) {
                    renderResume$newPage(pdf, page, pageNum, c, y, 188.0f);
                }
                if (str.length() > 0) {
                    ((Canvas) c.element).drawText(str, mainX3, y.element, bodyP3);
                }
                y.element += str.length() == 0 ? 7.0f : 16.2f;
                bodyP3 = bodyP3;
                mainX3 = mainX3;
                name = name;
                heading = heading;
                headP2 = headP2;
            }
            headP = headP2;
            y.element += 14.0f;
            bodyP2 = bodyP3;
            mainX2 = mainX3;
            name = name;
        }
        pdf.finishPage((PdfDocument.Page) page.element);
    }

    private static final void renderResume$drawSidebarBase(Ref.ObjectRef<Canvas> objectRef, float sideW) {
        objectRef.element.drawRect(0.0f, 0.0f, sideW, 842.0f, INSTANCE.fill(NAVY));
        Paint glow = new Paint(1);
        glow.setShader(new LinearGradient(0.0f, 622.0f, 0.0f, 842.0f, Color.argb(0, 64, 201, 245), Color.argb(70, 236, 112, 208), Shader.TileMode.CLAMP));
        objectRef.element.drawRect(0.0f, 622.0f, sideW, 842.0f, glow);
        DocumentPdf documentPdf = INSTANCE;
        Canvas element = objectRef.element;
        Intrinsics.checkNotNullExpressionValue(element, "element");
        documentPdf.gradientBar(element, sideW - 3.0f, 0.0f, sideW, 842.0f, 0.0f);
    }

    private static final void renderResume$sideSection(Ref.FloatRef sy, Ref.ObjectRef<Canvas> objectRef, float padSide, Paint sideHeadP, Paint sideBodyP, float sideW, String title, List<String> list, boolean bullets) {
        if (!list.isEmpty() && sy.element <= 802.0f) {
            objectRef.element.drawText(title, padSide, sy.element, sideHeadP);
            DocumentPdf documentPdf = INSTANCE;
            Canvas element = objectRef.element;
            Intrinsics.checkNotNullExpressionValue(element, "element");
            float f = 6.0f;
            documentPdf.gradientBar(element, padSide, sy.element + 6.0f, padSide + 30.0f, 8.5f + sy.element, 1.2f);
            sy.element += 26.0f;
            List<String> $this$forEach$iv = list;
            int $i$f$forEach = 0;
            Iterator it = $this$forEach$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    sy.element += 12.0f;
                    return;
                }
                Object element$iv = it.next();
                String item = (String) element$iv;
                float indent = bullets ? 12.0f : 0.0f;
                Iterable $this$forEachIndexed$iv = INSTANCE.wrap(item, sideBodyP, ((sideW - (2 * padSide)) - indent) - f);
                int li = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv = li + 1;
                    if (li < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String ln = (String) item$iv;
                    ArrayList $this$forEach$iv2 = $this$forEach$iv;
                    if (sy.element > 808.0f) {
                        $i$f$forEach = $i$f$forEach;
                        it = it;
                        element$iv = element$iv;
                        item = item;
                    } else {
                        if (bullets && li == 0) {
                            objectRef.element.drawCircle(padSide + 3.0f, sy.element - 3.4f, 2.2f, INSTANCE.fill(CYAN));
                        }
                        objectRef.element.drawText(ln, padSide + indent, sy.element, sideBodyP);
                        sy.element += 15.5f;
                    }
                    li = index$iv;
                    $this$forEach$iv = $this$forEach$iv2;
                    $i$f$forEach = $i$f$forEach;
                    it = it;
                    element$iv = element$iv;
                    item = item;
                }
                sy.element += 3.0f;
                $this$forEach$iv = $this$forEach$iv;
                f = 6.0f;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, android.graphics.pdf.PdfDocument$Page] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, android.graphics.Canvas] */
    private static final void renderResume$newPage(PdfDocument $pdf, Ref.ObjectRef<PdfDocument.Page> objectRef, Ref.IntRef pageNum, Ref.ObjectRef<Canvas> objectRef2, Ref.FloatRef y, float sideW) {
        $pdf.finishPage(objectRef.element);
        pageNum.element++;
        objectRef.element = $pdf.startPage(new PdfDocument.PageInfo.Builder(W, H, pageNum.element).create());
        objectRef2.element = objectRef.element.getCanvas();
        renderResume$drawSidebarBase(objectRef2, sideW);
        y.element = 56.0f;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00bf  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, android.graphics.Canvas] */
    /* JADX WARN: Type inference failed for: r6v25, types: [T, android.graphics.Canvas] */
    private final void renderBiodata(PdfDocument pdf, String content, Bitmap photo) {
        PdfDocument.Page page;
        int rowIndex;
        float y;
        Iterable $this$forEachIndexed$iv;
        int $i$f$forEachIndexed;
        Iterable iterableLines = StringsKt.lines(content);
        String str = "";
        ArrayList rows = new ArrayList();
        StringBuilder extra = new StringBuilder();
        Iterable $this$forEachIndexed$iv2 = iterableLines;
        int $i$f$forEachIndexed2 = 0;
        int i = 0;
        for (Object item$iv : $this$forEachIndexed$iv2) {
            int index$iv = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String raw = (String) item$iv;
            String line = StringsKt.trim((CharSequence) raw).toString();
            if (i == 0) {
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                $i$f$forEachIndexed = $i$f$forEachIndexed2;
            } else if (StringsKt.isBlank(line)) {
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                $i$f$forEachIndexed = $i$f$forEachIndexed2;
            } else {
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                int idx = KtCompat.indexOf$default((CharSequence) line, ':', 0, false, 6, (Object) null);
                if (1 <= idx && idx < 31) {
                    $i$f$forEachIndexed = $i$f$forEachIndexed2;
                    String strSubstring = line.substring(0, idx);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String label = StringsKt.trim((CharSequence) strSubstring).toString();
                    int i2 = idx + 1;
                    String strSubstring2 = line.substring(i2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    String value = StringsKt.trim((CharSequence) strSubstring2).toString();
                    if (!StringsKt.equals(label, "Name", true)) {
                        rows.add(TuplesKt.to(label, value));
                    } else if (str.length() == 0) {
                        str = value;
                    } else {
                        rows.add(TuplesKt.to(label, value));
                    }
                } else {
                    $i$f$forEachIndexed = $i$f$forEachIndexed2;
                    extra.append(line).append('\n');
                }
            }
            i = index$iv;
            $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
            $i$f$forEachIndexed2 = $i$f$forEachIndexed;
        }
        if (!StringsKt.isBlank(extra)) {
            String string = extra.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            rows.add(TuplesKt.to("Notes", StringsKt.trim((CharSequence) string).toString()));
        }
        if (StringsKt.isBlank(str)) {
            str = "Biodata";
        }
        String str2 = str;
        Paint $this$renderBiodata_u24lambda_u2435 = paint$default(this, NAVY_2, 10.5f, true, false, 8, null);
        $this$renderBiodata_u24lambda_u2435.setLetterSpacing(0.04f);
        Paint valueP = paint$default(this, INK, 11.2f, false, false, 12, null);
        float f = W;
        float f2 = 2;
        float valueW = ((f - (40.0f * f2)) - 128.0f) - 28.0f;
        PdfDocument.Page pageStartPage = pdf.startPage(new PdfDocument.PageInfo.Builder(W, H, 1).create());
        Ref.ObjectRef c = new Ref.ObjectRef();
        c.element = pageStartPage.getCanvas();
        Paint $this$renderBiodata_u24lambda_u2436 = new Paint(1);
        $this$renderBiodata_u24lambda_u2436.setShader(new LinearGradient(0.0f, 0.0f, 595.0f, 190.0f, NAVY, NAVY_2, Shader.TileMode.CLAMP));
        Path $this$renderBiodata_u24lambda_u2437 = new Path();
        $this$renderBiodata_u24lambda_u2437.addRoundRect(new RectF(0.0f, -30.0f, 595.0f, 190.0f), 0.0f, 0.0f, Path.Direction.CW);
        ((Canvas) c.element).drawPath($this$renderBiodata_u24lambda_u2437, $this$renderBiodata_u24lambda_u2436);
        ((Canvas) c.element).drawCircle(555.0f, 24.0f, 90.0f, fill(Color.argb(28, 64, 201, 245)));
        ((Canvas) c.element).drawCircle(60.0f, 190.0f, 70.0f, fill(Color.argb(24, 236, 112, 208)));
        Canvas element = (Canvas) c.element;
        String str3 = "element";
        Intrinsics.checkNotNullExpressionValue(element, "element");
        gradientBar((Canvas) element, 0.0f, 186.0f, 595.0f, 190.0f, 0.0f);
        Canvas canvas = (Canvas) c.element;
        Paint labelP = $this$renderBiodata_u24lambda_u2435;
        Paint $this$renderBiodata_u24lambda_u2438 = paint$default(this, CYAN, 11.0f, true, false, 8, null);
        $this$renderBiodata_u24lambda_u2438.setLetterSpacing(0.2f);
        Unit unit = Unit.INSTANCE;
        canvas.drawText("B I O D A T A", 40.0f, 62.0f, $this$renderBiodata_u24lambda_u2438);
        Paint nameP = paint$default(this, -1, 30.0f, true, false, 8, null);
        float ny = 108.0f;
        for (Object element$iv : CollectionsKt.take(wrap(str2, nameP, (f - (40.0f * f2)) - 140.0f), 2)) {
            String ln = (String) element$iv;
            Object element$iv2 = c.element;
            ((Canvas) element$iv2).drawText(ln, 40.0f, ny, nameP);
            ny += 36.0f;
        }
        Canvas element2 = (Canvas) c.element;
        Intrinsics.checkNotNullExpressionValue(element2, "element");
        gradientBar((Canvas) element2, 40.0f, ny - 12.0f, 40.0f + 56.0f, ny - 8.5f, 2.0f);
        RectF pc = new RectF((f - 40.0f) - (54.0f * f2), 40.0f, f - 40.0f, (54.0f * f2) + 40.0f);
        if (photo != null) {
            Canvas element3 = (Canvas) c.element;
            Intrinsics.checkNotNullExpressionValue(element3, "element");
            drawPhoto((Canvas) element3, photo, pc, true, 0.0f);
        } else {
            ((Canvas) c.element).drawOval(pc, fill(Color.argb(60, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE)));
            Canvas canvas2 = (Canvas) c.element;
            String strInitials = initials(str2);
            float fCenterX = pc.centerX();
            float fCenterY = pc.centerY() + 12.0f;
            Paint $this$renderBiodata_u24lambda_u2440 = paint$default(this, -1, 34.0f, true, false, 8, null);
            $this$renderBiodata_u24lambda_u2440.setTextAlign(Paint.Align.CENTER);
            Unit unit2 = Unit.INSTANCE;
            canvas2.drawText(strInitials, fCenterX, fCenterY, $this$renderBiodata_u24lambda_u2440);
        }
        Canvas canvas3 = (Canvas) c.element;
        RectF rectF = new RectF(pc.left - 4.0f, pc.top - 4.0f, pc.right + 4.0f, pc.bottom + 4.0f);
        Paint $this$renderBiodata_u24lambda_u2441 = new Paint(1);
        $this$renderBiodata_u24lambda_u2441.setStyle(Paint.Style.STROKE);
        $this$renderBiodata_u24lambda_u2441.setStrokeWidth(3.2f);
        $this$renderBiodata_u24lambda_u2441.setShader(new LinearGradient(pc.left, pc.top, pc.right, pc.bottom, CYAN, PINK, Shader.TileMode.CLAMP));
        Unit unit3 = Unit.INSTANCE;
        canvas3.drawOval(rectF, $this$renderBiodata_u24lambda_u2441);
        float y2 = 222.0f;
        renderBiodata$footer(c, 40.0f);
        ArrayList $this$forEach$iv = rows;
        int $i$f$forEach = 0;
        Iterator it = $this$forEach$iv.iterator();
        int rowIndex2 = 0;
        PdfDocument.Page page2 = pageStartPage;
        int pageNum = 1;
        while (it.hasNext()) {
            Object element$iv3 = it.next();
            Pair pair = (Pair) element$iv3;
            ArrayList $this$forEach$iv2 = $this$forEach$iv;
            String label2 = (String) pair.component1();
            int $i$f$forEach2 = $i$f$forEach;
            Iterator it2 = it;
            List<String> listWrap = INSTANCE.wrap((String) pair.component2(), valueP, valueW);
            int rowIndex3 = rowIndex2;
            float rowH = RangesKt.coerceAtLeast((listWrap.size() * 16.0f) + 20.0f, 38.0f);
            if (y2 + rowH > 790.0f) {
                pdf.finishPage(page2);
                pageNum++;
                PdfDocument.Page pageStartPage2 = pdf.startPage(new PdfDocument.PageInfo.Builder(W, H, pageNum).create());
                c.element = pageStartPage2.getCanvas();
                DocumentPdf documentPdf = INSTANCE;
                Canvas t = (Canvas) c.element;
                Intrinsics.checkNotNullExpressionValue(t, str3);
                documentPdf.gradientBar((Canvas) t, 0.0f, 0.0f, 595.0f, 5.0f, 0.0f);
                renderBiodata$footer(c, 40.0f);
                y = 40.0f;
                page = pageStartPage2;
                rowIndex = 0;
            } else {
                page = page2;
                rowIndex = rowIndex3;
                y = y2;
            }
            int pageNum2 = pageNum;
            RectF box = new RectF(40.0f, y, f - 40.0f, (y + rowH) - 6.0f);
            String str4 = str3;
            ((Canvas) c.element).drawRoundRect(box, 10.0f, 10.0f, INSTANCE.fill(rowIndex % 2 == 0 ? SOFT : -1));
            ((Canvas) c.element).drawRoundRect(box.left, box.top + 8.0f, box.left + 3.5f, box.bottom - 8.0f, 2.0f, 2.0f, INSTANCE.fill(CYAN));
            Canvas canvas4 = (Canvas) c.element;
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String upperCase = label2.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            ArrayList rows2 = rows;
            Paint labelP2 = labelP;
            canvas4.drawText(upperCase, box.left + 16.0f, y + 22.0f, labelP2);
            float vy = y + 22.0f;
            List<String> $this$forEach$iv3 = listWrap;
            int $i$f$forEach3 = 0;
            float vy2 = vy;
            for (Object element$iv4 : $this$forEach$iv3) {
                List<String> $this$forEach$iv4 = $this$forEach$iv3;
                String ln2 = (String) element$iv4;
                if (ln2.length() > 0) {
                    ((Canvas) c.element).drawText(ln2, box.left + 128.0f + 16.0f, vy2, valueP);
                }
                vy2 += 16.0f;
                $this$forEach$iv3 = $this$forEach$iv4;
                $i$f$forEach3 = $i$f$forEach3;
                listWrap = listWrap;
            }
            rowIndex2 = rowIndex + 1;
            y2 = y + rowH;
            labelP = labelP2;
            $i$f$forEach = $i$f$forEach2;
            $this$forEach$iv = $this$forEach$iv2;
            pc = pc;
            it = it2;
            page2 = page;
            pageNum = pageNum2;
            str3 = str4;
            rows = rows2;
        }
        pdf.finishPage(page2);
    }

    private static final void renderBiodata$footer(Ref.ObjectRef<Canvas> objectRef, float margin) {
        Paint fp = paint$default(INSTANCE, MUTED, 8.5f, false, false, 12, null);
        String stamp = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(new Date());
        objectRef.element.drawRect(margin, 806.0f, W - margin, 806.6f, INSTANCE.fill(Color.rgb(222, 227, 242)));
        objectRef.element.drawText("Created with Candy  •  " + stamp, margin, 822.0f, fp);
    }
}

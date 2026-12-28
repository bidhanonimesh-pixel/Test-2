package com.candy.assistant;

/* JADX INFO: compiled from: AnimeAvatar.kt */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b?\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u001e\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010 \u001a\u00020\u0012H\u0002J\b\u0010!\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0007H\u0002J\u000e\u0010r\u001a\u00020\"2\u0006\u0010s\u001a\u00020IJ\u000e\u0010t\u001a\u00020\"2\u0006\u0010u\u001a\u00020\u0012J\u000e\u0010v\u001a\u00020\"2\u0006\u0010u\u001a\u00020\u0012J\u000e\u0010w\u001a\u00020\"2\u0006\u0010x\u001a\u00020\u0012J\u0006\u0010y\u001a\u00020\"J\u0006\u0010z\u001a\u00020\"J\u0006\u0010{\u001a\u00020\"J\b\u0010|\u001a\u00020\"H\u0014J\b\u0010}\u001a\u00020\"H\u0014J\b\u0010~\u001a\u00020KH\u0002J\u0011\u0010\u007f\u001a\u00020;2\u0007\u0010\u0080\u0001\u001a\u00020KH\u0002J\u0012\u0010\u0081\u0001\u001a\u00020;2\u0007\u0010\u0080\u0001\u001a\u00020KH\u0002J$\u0010\u0082\u0001\u001a\u00020&2\u0007\u0010\u0083\u0001\u001a\u00020&2\u0007\u0010\u0084\u0001\u001a\u00020&2\u0007\u0010\u0085\u0001\u001a\u00020&H\u0002J\u0012\u0010\u0086\u0001\u001a\u00020&2\u0007\u0010\u0087\u0001\u001a\u00020&H\u0002J\u0012\u0010\u0088\u0001\u001a\u00020\"2\u0007\u0010\u0089\u0001\u001a\u00020&H\u0002J\t\u0010\u008a\u0001\u001a\u00020&H\u0002J\u0013\u0010\u008b\u0001\u001a\u00020\"2\b\u0010\u008c\u0001\u001a\u00030\u008d\u0001H\u0014J\u0012\u0010\u0096\u0001\u001a\u00020&2\u0007\u0010\u0097\u0001\u001a\u000207H\u0002J#\u0010\u0098\u0001\u001a\u0002072\u0007\u0010\u0099\u0001\u001a\u00020&2\u0006\u0010s\u001a\u00020&2\u0007\u0010\u009a\u0001\u001a\u00020&H\u0002J$\u0010\u009b\u0001\u001a\u00020&2\u0007\u0010\u0084\u0001\u001a\u00020&2\u0007\u0010\u0085\u0001\u001a\u00020&2\u0007\u0010\u0080\u0001\u001a\u00020&H\u0002J\u001c\u0010\u009c\u0001\u001a\u00030\u0093\u00012\u0007\u0010\u009d\u0001\u001a\u0002072\u0007\u0010\u009e\u0001\u001a\u000207H\u0002J\u0013\u0010\u009f\u0001\u001a\u00030\u0093\u00012\u0007\u0010\u0097\u0001\u001a\u000207H\u0002J\t\u0010 \u0001\u001a\u00020\"H\u0002J\u0013\u0010¡\u0001\u001a\u00020\"2\b\u0010\u0097\u0001\u001a\u00030\u008d\u0001H\u0002J,\u0010¢\u0001\u001a\u00020\"2\b\u0010\u0097\u0001\u001a\u00030\u008d\u00012\u0007\u0010\u0087\u0001\u001a\u00020&2\u000e\u0010£\u0001\u001a\t\u0012\u0004\u0012\u00020\"0¤\u0001H\u0002J\t\u0010¥\u0001\u001a\u00020\"H\u0002JH\u0010¦\u0001\u001a\u00020&2\u0007\u0010\u0083\u0001\u001a\u00020&2\u0007\u0010\u0087\u0001\u001a\u00020&2\u0007\u0010§\u0001\u001a\u00020&2\u0007\u0010¨\u0001\u001a\u00020&2\u0007\u0010©\u0001\u001a\u00020&2\u0007\u0010ª\u0001\u001a\u00020&2\u0007\u0010«\u0001\u001a\u00020&H\u0002J\u0013\u0010¬\u0001\u001a\u00020\"2\b\u0010\u0097\u0001\u001a\u00030\u008d\u0001H\u0002JI\u0010\u00ad\u0001\u001a\u00020\"2\b\u0010\u0097\u0001\u001a\u00030\u008d\u00012\u0007\u0010®\u0001\u001a\u00020\u000e2\u0007\u0010§\u0001\u001a\u00020&2\u0007\u0010¨\u0001\u001a\u00020&2\u0007\u0010¯\u0001\u001a\u00020&2\u0007\u0010°\u0001\u001a\u00020&2\u0007\u0010±\u0001\u001a\u00020\u001bH\u0002J\u0012\u0010º\u0001\u001a\u00020&2\u0007\u0010\u0083\u0001\u001a\u00020&H\u0002J\u0013\u0010»\u0001\u001a\u00020\"2\b\u0010\u0097\u0001\u001a\u00030\u008d\u0001H\u0002J\u0013\u0010¼\u0001\u001a\u00020\"2\b\u0010\u0097\u0001\u001a\u00030\u008d\u0001H\u0002J\u0013\u0010½\u0001\u001a\u00020\"2\b\u0010\u0097\u0001\u001a\u00030\u008d\u0001H\u0002J@\u0010¾\u0001\u001a\u00020\"2\b\u0010\u0097\u0001\u001a\u00030\u008d\u00012\u0007\u0010\u0083\u0001\u001a\u00020&2\u0007\u0010\u0087\u0001\u001a\u00020&2\u0007\u0010¿\u0001\u001a\u00020&2\u0007\u0010\u0084\u0001\u001a\u00020&2\u0007\u0010À\u0001\u001a\u000207H\u0002J?\u0010Á\u0001\u001a\u00020\"2\b\u0010\u0097\u0001\u001a\u00030\u008d\u00012\u0007\u0010\u0083\u0001\u001a\u00020&2\u0007\u0010\u0087\u0001\u001a\u00020&2\u0006\u0010s\u001a\u00020&2\u0007\u0010\u0084\u0001\u001a\u00020&2\u0007\u0010À\u0001\u001a\u000207H\u0002R$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u001c\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020DX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020DX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020GX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020IX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010J\u001a\u0004\u0018\u00010KX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020MX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010O\u001a\u0004\u0018\u00010KX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020MX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Q\u001a\u0004\u0018\u00010KX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020MX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u000207X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020KX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020MX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u008e\u0001\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u008f\u0001\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0090\u0001\u001a\u000207X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0091\u0001\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0093\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0093\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010²\u0001\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000f\u0010³\u0001\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000f\u0010´\u0001\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010µ\u0001\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010¶\u0001\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010·\u0001\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010¸\u0001\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010¹\u0001\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Â\u0001"}, d2 = {"Lcom/candy/assistant/AnimeAvatarView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "value", "Lcom/candy/assistant/CandyTheme;", "theme", "getTheme", "()Lcom/candy/assistant/CandyTheme;", "setTheme", "(Lcom/candy/assistant/CandyTheme;)V", "base", "Landroid/graphics/Bitmap;", "defaultBase", "outfitBase", "outfitKey", "", "eyeL", "eyeR", "mouthArt", "cleanBase", "garment", "neonA", "neonB", "themedReady", "", "usable", "getUsable", "()Z", "load", "name", "loadThemeLayers", "", "applyOutfitFor", "t", "bw", "", "bh", "elx", "ely", "elh", "elAng", "erx", "ery", "erh", "erAng", "mox", "moy", "moh", "moAng", "pivotX", "pivotY", "lashColor", "", "cols", "rows", "gridX", "", "gridY", "verts", "bmpPaint", "Landroid/graphics/Paint;", "fill", "stroke", "textPaint", "path", "Landroid/graphics/Path;", "path2", "rect", "Landroid/graphics/RectF;", "voice", "Lcom/candy/assistant/VoiceState;", "userFace", "Lcom/candy/assistant/Face;", "userUntil", "", "userConf", "candyFace", "candyUntil", "previewFace", "previewUntil", "previewIndex", "curFace", "released", "BROW_L", "BROW_R", "INNER", "OPEN", "ARC", "TILT", "GX", "GY", "MOPEN", "MWIDE", "MCURVE", "BLUSH", "TEARS", "HTILT", "HDOWN", "FLUSH", "cur", "fx", "last", "running", "lvlSmooth", "nextBlink", "blinkT", "blinkSlow", "blinkF", "headRot", "headTx", "headTy", "setVoiceState", "s", "onUserText", "text", "onCandyText", "onCandyCue", "cue", "pause", "resume", "release", "onAttachedToWindow", "onDetachedFromWindow", "resolveFace", "poseFor", "f", "fxTargets", "sm", "x", "a", "b", "headWeight", "y", "update", "dt", "mouthOpenNow", "onDraw", "canvas", "Landroid/graphics/Canvas;", "layerPaint", "hsvTmp", "layerKey", "layerKeyValid", "garmentFilter", "Landroid/graphics/ColorMatrixColorFilter;", "neonAFilter", "neonBFilter", "lumOf", "c", "fromHsv", "h", "v", "lerpF", "grayToColor", "lo", "hi", "neonFilter", "updateLayerFilters", "drawThemeLayers", "withHead", "block", "Lkotlin/Function0;", "buildMesh", "browShift", "cx", "cy", "raise", "inner", "innerSide", "drawBlush", "drawEye", "bmp", "half", "ang", "left", "mCols", "mRows", "mVerts", "seamXs", "seamYs", "colSeam", "colLens", "mouthShade", "seamAt", "drawMouth", "drawTears", "drawFx", "star", "r", "color", "heart", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AnimeAvatarView extends android.view.View {
    private final int ARC;
    private final int BLUSH;
    private final int BROW_L;
    private final int BROW_R;
    private final int FLUSH;
    private final int GX;
    private final int GY;
    private final int HDOWN;
    private final int HTILT;
    private final int INNER;
    private final int MCURVE;
    private final int MOPEN;
    private final int MWIDE;
    private final int OPEN;
    private final int TEARS;
    private final int TILT;
    private android.graphics.Bitmap base;
    private final float bh;
    private float blinkF;
    private boolean blinkSlow;
    private float blinkT;
    private final android.graphics.Paint bmpPaint;
    private final float bw;
    private com.candy.assistant.Face candyFace;
    private long candyUntil;
    private android.graphics.Bitmap cleanBase;
    private final float[] colLens;
    private final float[] colSeam;
    private final int cols;
    private final float[] cur;
    private com.candy.assistant.Face curFace;
    private final android.graphics.Bitmap defaultBase;
    private final float elAng;
    private final float elh;
    private final float elx;
    private final float ely;
    private final float erAng;
    private final float erh;
    private final float erx;
    private final float ery;
    private final android.graphics.Bitmap eyeL;
    private final android.graphics.Bitmap eyeR;
    private final android.graphics.Paint fill;
    private final float[] fx;
    private android.graphics.Bitmap garment;
    private android.graphics.ColorMatrixColorFilter garmentFilter;
    private final float[] gridX;
    private final float[] gridY;
    private float headRot;
    private float headTx;
    private float headTy;
    private final float[] hsvTmp;
    private final int lashColor;
    private long last;
    private int layerKey;
    private boolean layerKeyValid;
    private final android.graphics.Paint layerPaint;
    private float lvlSmooth;
    private final int mCols;
    private final int mRows;
    private final float[] mVerts;
    private final float moAng;
    private final float moh;
    private final android.graphics.Bitmap mouthArt;
    private final android.graphics.Paint mouthShade;
    private final float mox;
    private final float moy;
    private android.graphics.Bitmap neonA;
    private android.graphics.ColorMatrixColorFilter neonAFilter;
    private android.graphics.Bitmap neonB;
    private android.graphics.ColorMatrixColorFilter neonBFilter;
    private float nextBlink;
    private android.graphics.Bitmap outfitBase;
    private java.lang.String outfitKey;
    private final android.graphics.Path path;
    private final android.graphics.Path path2;
    private final float pivotX;
    private final float pivotY;
    private com.candy.assistant.Face previewFace;
    private int previewIndex;
    private long previewUntil;
    private final android.graphics.RectF rect;
    private boolean released;
    private final int rows;
    private boolean running;
    private final float[] seamXs;
    private final float[] seamYs;
    private final android.graphics.Paint stroke;
    private float t;
    private final android.graphics.Paint textPaint;
    private com.candy.assistant.CandyTheme theme;
    private boolean themedReady;
    private final boolean usable;
    private float userConf;
    private com.candy.assistant.Face userFace;
    private long userUntil;
    private final float[] verts;
    private com.candy.assistant.VoiceState voice;

    /* JADX INFO: compiled from: AnimeAvatar.kt */
    @kotlin.Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1 = null;

        static {
                com.candy.assistant.Face[] r0 = com.candy.assistant.Face.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.candy.assistant.Face r2 = com.candy.assistant.Face.ANGRY     // Catch: java.lang.NoSuchFieldError -> L11
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L11
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L11
                goto L12
            L11:
                r2 = move-exception
            L12:
                r2 = 2
                com.candy.assistant.Face r3 = com.candy.assistant.Face.SAD     // Catch: java.lang.NoSuchFieldError -> L1c
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1c
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L1c
                goto L1d
            L1c:
                r3 = move-exception
            L1d:
                r3 = 3
                com.candy.assistant.Face r4 = com.candy.assistant.Face.CRYING     // Catch: java.lang.NoSuchFieldError -> L27
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L27
                r0[r4] = r3     // Catch: java.lang.NoSuchFieldError -> L27
                goto L28
            L27:
                r4 = move-exception
            L28:
                r4 = 4
                com.candy.assistant.Face r5 = com.candy.assistant.Face.NEUTRAL     // Catch: java.lang.NoSuchFieldError -> L32
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L32
                r0[r5] = r4     // Catch: java.lang.NoSuchFieldError -> L32
                goto L33
            L32:
                r5 = move-exception
            L33:
                com.candy.assistant.Face r5 = com.candy.assistant.Face.HAPPY     // Catch: java.lang.NoSuchFieldError -> L3d
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r6 = 5
                r0[r5] = r6     // Catch: java.lang.NoSuchFieldError -> L3d
                goto L3e
            L3d:
                r5 = move-exception
            L3e:
                com.candy.assistant.Face r5 = com.candy.assistant.Face.EXCITED     // Catch: java.lang.NoSuchFieldError -> L48
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L48
                r6 = 6
                r0[r5] = r6     // Catch: java.lang.NoSuchFieldError -> L48
                goto L49
            L48:
                r5 = move-exception
            L49:
                com.candy.assistant.Face r5 = com.candy.assistant.Face.LAUGHING     // Catch: java.lang.NoSuchFieldError -> L53
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L53
                r6 = 7
                r0[r5] = r6     // Catch: java.lang.NoSuchFieldError -> L53
                goto L54
            L53:
                r5 = move-exception
            L54:
                com.candy.assistant.Face r5 = com.candy.assistant.Face.SURPRISED     // Catch: java.lang.NoSuchFieldError -> L5f
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5f
                r6 = 8
                r0[r5] = r6     // Catch: java.lang.NoSuchFieldError -> L5f
                goto L60
            L5f:
                r5 = move-exception
            L60:
                com.candy.assistant.Face r5 = com.candy.assistant.Face.CONFUSED     // Catch: java.lang.NoSuchFieldError -> L6b
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6b
                r6 = 9
                r0[r5] = r6     // Catch: java.lang.NoSuchFieldError -> L6b
                goto L6c
            L6b:
                r5 = move-exception
            L6c:
                com.candy.assistant.Face r5 = com.candy.assistant.Face.CURIOUS     // Catch: java.lang.NoSuchFieldError -> L77
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L77
                r6 = 10
                r0[r5] = r6     // Catch: java.lang.NoSuchFieldError -> L77
                goto L78
            L77:
                r5 = move-exception
            L78:
                com.candy.assistant.Face r5 = com.candy.assistant.Face.SHY     // Catch: java.lang.NoSuchFieldError -> L83
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L83
                r6 = 11
                r0[r5] = r6     // Catch: java.lang.NoSuchFieldError -> L83
                goto L84
            L83:
                r5 = move-exception
            L84:
                com.candy.assistant.Face r5 = com.candy.assistant.Face.EMPATHETIC     // Catch: java.lang.NoSuchFieldError -> L8f
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L8f
                r6 = 12
                r0[r5] = r6     // Catch: java.lang.NoSuchFieldError -> L8f
                goto L90
            L8f:
                r5 = move-exception
            L90:
                com.candy.assistant.Face r5 = com.candy.assistant.Face.CARING     // Catch: java.lang.NoSuchFieldError -> L9b
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L9b
                r6 = 13
                r0[r5] = r6     // Catch: java.lang.NoSuchFieldError -> L9b
                goto L9c
            L9b:
                r5 = move-exception
            L9c:
                com.candy.assistant.Face r5 = com.candy.assistant.Face.THINKING     // Catch: java.lang.NoSuchFieldError -> La7
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> La7
                r6 = 14
                r0[r5] = r6     // Catch: java.lang.NoSuchFieldError -> La7
                goto La8
            La7:
                r5 = move-exception
            La8:
                com.candy.assistant.Face r5 = com.candy.assistant.Face.LISTENING     // Catch: java.lang.NoSuchFieldError -> Lb3
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lb3
                r6 = 15
                r0[r5] = r6     // Catch: java.lang.NoSuchFieldError -> Lb3
                goto Lb4
            Lb3:
                r5 = move-exception
            Lb4:
                com.candy.assistant.Face r5 = com.candy.assistant.Face.SPEAKING     // Catch: java.lang.NoSuchFieldError -> Lbf
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lbf
                r6 = 16
                r0[r5] = r6     // Catch: java.lang.NoSuchFieldError -> Lbf
                goto Lc0
            Lbf:
                r5 = move-exception
            Lc0:
                com.candy.assistant.Face r5 = com.candy.assistant.Face.REASSURING     // Catch: java.lang.NoSuchFieldError -> Lcb
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lcb
                r6 = 17
                r0[r5] = r6     // Catch: java.lang.NoSuchFieldError -> Lcb
                goto Lcc
            Lcb:
                r5 = move-exception
            Lcc:
                com.candy.assistant.Face r5 = com.candy.assistant.Face.SLEEPY     // Catch: java.lang.NoSuchFieldError -> Ld7
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> Ld7
                r6 = 18
                r0[r5] = r6     // Catch: java.lang.NoSuchFieldError -> Ld7
                goto Ld8
            Ld7:
                r5 = move-exception
            Ld8:
                com.candy.assistant.AnimeAvatarView.WhenMappings.$EnumSwitchMapping$0 = r0
                com.candy.assistant.VoiceState[] r0 = com.candy.assistant.VoiceState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.candy.assistant.VoiceState r5 = com.candy.assistant.VoiceState.SPEAKING     // Catch: java.lang.NoSuchFieldError -> Lea
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lea
                r0[r5] = r1     // Catch: java.lang.NoSuchFieldError -> Lea
                goto Leb
            Lea:
                r1 = move-exception
            Leb:
                com.candy.assistant.VoiceState r1 = com.candy.assistant.VoiceState.THINKING     // Catch: java.lang.NoSuchFieldError -> Lf4
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lf4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lf4
                goto Lf5
            Lf4:
                r1 = move-exception
            Lf5:
                com.candy.assistant.VoiceState r1 = com.candy.assistant.VoiceState.LISTENING     // Catch: java.lang.NoSuchFieldError -> Lfe
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lfe
                r0[r1] = r3     // Catch: java.lang.NoSuchFieldError -> Lfe
                goto Lff
            Lfe:
                r1 = move-exception
            Lff:
                com.candy.assistant.VoiceState r1 = com.candy.assistant.VoiceState.IDLE     // Catch: java.lang.NoSuchFieldError -> L108
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L108
                r0[r1] = r4     // Catch: java.lang.NoSuchFieldError -> L108
                goto L109
            L108:
                r1 = move-exception
            L109:
                com.candy.assistant.AnimeAvatarView.WhenMappings.$EnumSwitchMapping$1 = r0
                return
        }
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$0onkcnm9ClgJhgl0h1ZW3OpkTwg(com.candy.assistant.AnimeAvatarView r0, android.graphics.Canvas r1) {
            kotlin.Unit r0 = onDraw$lambda$11(r0, r1)
            return r0
    }

    /* JADX INFO: renamed from: $r8$lambda$622MAm8-UZ7z5gtiT3wO_UyB8cw, reason: not valid java name */
    public static /* synthetic */ kotlin.Unit m17$r8$lambda$622MAm8UZ7z5gtiT3wO_UyB8cw(com.candy.assistant.AnimeAvatarView r0, float r1, int r2, int r3, int r4, android.graphics.Canvas r5) {
            kotlin.Unit r0 = drawBlush$lambda$12(r0, r1, r2, r3, r4, r5)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$UqrnA27QY49pvWIqk0IGfxumCRs(com.candy.assistant.AnimeAvatarView r0, android.graphics.Canvas r1) {
            kotlin.Unit r0 = onDraw$lambda$10(r0, r1)
            return r0
    }

    public static /* synthetic */ boolean $r8$lambda$WkpRgnY8TtMAXAgE4TxaUzhGT2I(com.candy.assistant.AnimeAvatarView r0, android.view.View r1) {
            boolean r0 = _init_$lambda$6(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$qAMOt4XHmjr7wuP4vb42RmAk_NY(com.candy.assistant.AnimeAvatarView r0, android.graphics.Canvas r1) {
            kotlin.Unit r0 = onDraw$lambda$8(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$xOevVmrAVRycx8oorSr4kEqG8H8(com.candy.assistant.AnimeAvatarView r0, android.graphics.Canvas r1) {
            kotlin.Unit r0 = onDraw$lambda$9(r0, r1)
            return r0
    }

    public AnimeAvatarView(android.content.Context r13) {
            r12 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            r12.<init>(r13)
            com.candy.assistant.CandyThemes r0 = com.candy.assistant.CandyThemes.INSTANCE
            com.candy.assistant.CandyTheme r0 = r0.getAurora()
            r12.theme = r0
            java.lang.String r0 = "avatar_base"
            android.graphics.Bitmap r0 = r12.load(r0)
            r12.defaultBase = r0
            android.graphics.Bitmap r0 = r12.defaultBase
            r12.base = r0
            java.lang.String r0 = "avatar_eye_l"
            android.graphics.Bitmap r0 = r12.load(r0)
            r12.eyeL = r0
            java.lang.String r0 = "avatar_eye_r"
            android.graphics.Bitmap r0 = r12.load(r0)
            r12.eyeR = r0
            java.lang.String r0 = "avatar_mouth"
            android.graphics.Bitmap r0 = r12.load(r0)
            r12.mouthArt = r0
            android.graphics.Bitmap r0 = r12.base
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L49
            android.graphics.Bitmap r0 = r12.eyeL
            if (r0 == 0) goto L49
            android.graphics.Bitmap r0 = r12.eyeR
            if (r0 == 0) goto L49
            android.graphics.Bitmap r0 = r12.mouthArt
            if (r0 == 0) goto L49
            r0 = r2
            goto L4a
        L49:
            r0 = r1
        L4a:
            r12.usable = r0
            r12.loadThemeLayers()
            android.graphics.Bitmap r0 = r12.base
            if (r0 == 0) goto L5a
            int r0 = r0.getWidth()
            float r0 = (float) r0
            goto L5d
        L5a:
            r0 = 1145733120(0x444a8000, float:810.0)
        L5d:
            r12.bw = r0
            android.graphics.Bitmap r0 = r12.base
            if (r0 == 0) goto L69
            int r0 = r0.getHeight()
            float r0 = (float) r0
            goto L6b
        L69:
            r0 = 1145044992(0x44400000, float:768.0)
        L6b:
            r12.bh = r0
            r0 = 1136918528(0x43c40000, float:392.0)
            r12.elx = r0
            r0 = 1133838336(0x43950000, float:298.0)
            r12.ely = r0
            r0 = 1115815936(0x42820000, float:65.0)
            r12.elh = r0
            r0 = 1101004800(0x41a00000, float:20.0)
            r12.elAng = r0
            r0 = 1140948992(0x44018000, float:518.0)
            r12.erx = r0
            r0 = 1135247360(0x43aa8000, float:341.0)
            r12.ery = r0
            r0 = 1115422720(0x427c0000, float:63.0)
            r12.erh = r0
            r0 = 1092616192(0x41200000, float:10.0)
            r12.erAng = r0
            r0 = 1137868800(0x43d28000, float:421.0)
            r12.mox = r0
            r0 = 1137770496(0x43d10000, float:418.0)
            r12.moy = r0
            r0 = 1116209152(0x42880000, float:68.0)
            r12.moh = r0
            r3 = 1098907648(0x41800000, float:16.0)
            r12.moAng = r3
            r3 = 1137508352(0x43cd0000, float:410.0)
            r12.pivotX = r3
            r3 = 1141637120(0x440c0000, float:560.0)
            r12.pivotY = r3
            r3 = 52
            r4 = 58
            r5 = 24
            int r3 = android.graphics.Color.rgb(r3, r5, r4)
            r12.lashColor = r3
            r3 = 26
            r12.cols = r3
            r12.rows = r5
            int r3 = r12.cols
            int r3 = r3 + r2
            int r4 = r12.rows
            int r4 = r4 + r2
            int r3 = r3 * r4
            float[] r3 = new float[r3]
            r12.gridX = r3
            int r3 = r12.cols
            int r3 = r3 + r2
            int r4 = r12.rows
            int r4 = r4 + r2
            int r3 = r3 * r4
            float[] r3 = new float[r3]
            r12.gridY = r3
            int r3 = r12.cols
            int r3 = r3 + r2
            int r4 = r12.rows
            int r4 = r4 + r2
            int r3 = r3 * r4
            r4 = 2
            int r3 = r3 * r4
            float[] r3 = new float[r3]
            r12.verts = r3
            r3 = 0
            r5 = 0
            int r6 = r12.rows
            if (r5 > r6) goto L10c
        Le4:
            r7 = 0
            int r8 = r12.cols
            if (r7 > r8) goto L107
        Le9:
            float[] r9 = r12.gridX
            float r10 = r12.bw
            float r11 = (float) r7
            float r10 = r10 * r11
            int r11 = r12.cols
            float r11 = (float) r11
            float r10 = r10 / r11
            r9[r3] = r10
            float[] r9 = r12.gridY
            float r10 = r12.bh
            float r11 = (float) r5
            float r10 = r10 * r11
            int r11 = r12.rows
            float r11 = (float) r11
            float r10 = r10 / r11
            r9[r3] = r10
            int r3 = r3 + r2
            if (r7 == r8) goto L107
            int r7 = r7 + 1
            goto Le9
        L107:
            if (r5 == r6) goto L10c
            int r5 = r5 + 1
            goto Le4
        L10c:
            android.graphics.Paint r3 = new android.graphics.Paint
            r5 = 3
            r3.<init>(r5)
            r12.bmpPaint = r3
            android.graphics.Paint r3 = new android.graphics.Paint
            r3.<init>(r2)
            r6 = r3
            r7 = 0
            android.graphics.Paint$Style r8 = android.graphics.Paint.Style.FILL
            r6.setStyle(r8)
            r12.fill = r3
            android.graphics.Paint r3 = new android.graphics.Paint
            r3.<init>(r2)
            r6 = r3
            r7 = 0
            android.graphics.Paint$Style r8 = android.graphics.Paint.Style.STROKE
            r6.setStyle(r8)
            android.graphics.Paint$Cap r8 = android.graphics.Paint.Cap.ROUND
            r6.setStrokeCap(r8)
            android.graphics.Paint$Join r8 = android.graphics.Paint.Join.ROUND
            r6.setStrokeJoin(r8)
            r12.stroke = r3
            android.graphics.Paint r3 = new android.graphics.Paint
            r3.<init>(r2)
            r6 = r3
            r7 = 0
            java.lang.String r8 = "sans-serif-medium"
            android.graphics.Typeface r8 = android.graphics.Typeface.create(r8, r2)
            r6.setTypeface(r8)
            android.graphics.Paint$Align r8 = android.graphics.Paint.Align.CENTER
            r6.setTextAlign(r8)
            r12.textPaint = r3
            android.graphics.Path r3 = new android.graphics.Path
            r3.<init>()
            r12.path = r3
            android.graphics.Path r3 = new android.graphics.Path
            r3.<init>()
            r12.path2 = r3
            android.graphics.RectF r3 = new android.graphics.RectF
            r3.<init>()
            r12.rect = r3
            com.candy.assistant.VoiceState r3 = com.candy.assistant.VoiceState.IDLE
            r12.voice = r3
            r3 = -1
            r12.previewIndex = r3
            com.candy.assistant.Face r3 = com.candy.assistant.Face.NEUTRAL
            r12.curFace = r3
            r12.setLongClickable(r2)
            com.candy.assistant.AnimeAvatarView$$ExternalSyntheticLambda0 r3 = new com.candy.assistant.AnimeAvatarView$$ExternalSyntheticLambda0
            r3.<init>(r12)
            r12.setOnLongClickListener(r3)
            r12.BROW_R = r2
            r12.INNER = r4
            r12.OPEN = r5
            r3 = 4
            r12.ARC = r3
            r3 = 5
            r12.TILT = r3
            r3 = 6
            r12.GX = r3
            r6 = 7
            r12.GY = r6
            r6 = 8
            r12.MOPEN = r6
            r6 = 9
            r12.MWIDE = r6
            r6 = 10
            r12.MCURVE = r6
            r6 = 11
            r12.BLUSH = r6
            r7 = 12
            r12.TEARS = r7
            r7 = 13
            r12.HTILT = r7
            r7 = 14
            r12.HDOWN = r7
            r7 = 15
            r12.FLUSH = r7
            r7 = 16
            float[] r8 = new float[r7]
            r9 = r8
            r10 = 0
            com.candy.assistant.Face r11 = com.candy.assistant.Face.NEUTRAL
            float[] r11 = r12.poseFor(r11)
            java.lang.System.arraycopy(r11, r1, r9, r1, r7)
            r12.cur = r8
            float[] r1 = new float[r3]
            r12.fx = r1
            r1 = 1070386381(0x3fcccccd, float:1.6)
            r12.nextBlink = r1
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r12.blinkT = r1
            r1 = 1065353216(0x3f800000, float:1.0)
            r12.blinkF = r1
            android.graphics.Paint r3 = new android.graphics.Paint
            r3.<init>(r5)
            r12.layerPaint = r3
            float[] r3 = new float[r5]
            r12.hsvTmp = r3
            r3 = 68
            r12.mCols = r3
            r3 = 136(0x88, float:1.9E-43)
            r12.mRows = r3
            int r3 = r12.mCols
            int r3 = r3 + r2
            int r5 = r12.mRows
            int r5 = r5 + r2
            int r3 = r3 * r5
            int r3 = r3 * r4
            float[] r3 = new float[r3]
            r12.mVerts = r3
            float[] r3 = new float[r6]
            r3 = {x025e: FILL_ARRAY_DATA , data: [1105199104, 1108344832, 1110441984, 1112539136, 1114636288, 1116209152, 1117257728, 1118306304, 1119354880, 1120403456, 1121452032} // fill-array
            r12.seamXs = r3
            float[] r3 = new float[r6]
            r3 = {x0278: FILL_ARRAY_DATA , data: [1112539136, 1113587712, 1114898432, 1115815936, 1116471296, 1116864512, 1117126656, 1117126656, 1117257728, 1117519872, 1117388800} // fill-array
            r12.seamYs = r3
            int r3 = r12.mCols
            int r3 = r3 + r2
            float[] r3 = new float[r3]
            r12.colSeam = r3
            int r3 = r12.mCols
            int r3 = r3 + r2
            float[] r3 = new float[r3]
            r12.colLens = r3
            android.graphics.Paint r3 = new android.graphics.Paint
            r3.<init>(r2)
            r12.mouthShade = r3
            r2 = 0
            int r3 = r12.mCols
            if (r2 > r3) goto L25b
        L21b:
            r4 = 1124597760(0x43080000, float:136.0)
            float r5 = (float) r2
            float r5 = r5 * r4
            int r4 = r12.mCols
            float r4 = (float) r4
            float r5 = r5 / r4
            float[] r4 = r12.colSeam
            float r6 = r12.seamAt(r5)
            r4[r2] = r6
            float r4 = r5 - r0
            float r4 = java.lang.Math.abs(r4)
            r6 = 1110441984(0x42300000, float:44.0)
            float r4 = r4 / r6
            float[] r6 = r12.colLens
            int r7 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r7 < 0) goto L23c
            r7 = 0
            goto L254
        L23c:
            double r7 = (double) r4
            r9 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r7 = r7 * r9
            r9 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r7 = r7 / r9
            double r7 = java.lang.Math.cos(r7)
            r9 = 4608533498688228557(0x3ff4cccccccccccd, double:1.3)
            double r7 = java.lang.Math.pow(r7, r9)
            float r7 = (float) r7
        L254:
            r6[r2] = r7
            if (r2 == r3) goto L25b
            int r2 = r2 + 1
            goto L21b
        L25b:
            return
    }

    private static final boolean _init_$lambda$6(com.candy.assistant.AnimeAvatarView r7, android.view.View r8) {
            com.candy.assistant.Face[] r0 = com.candy.assistant.Face.values()
            int r1 = r7.previewIndex
            r2 = 1
            int r1 = r1 + r2
            int r3 = r0.length
            int r1 = r1 % r3
            r7.previewIndex = r1
            int r1 = r7.previewIndex
            r1 = r0[r1]
            r7.previewFace = r1
            long r3 = android.os.SystemClock.uptimeMillis()
            r5 = 3500(0xdac, double:1.729E-320)
            long r3 = r3 + r5
            r7.previewUntil = r3
            return r2
    }

    private final void applyOutfitFor(com.candy.assistant.CandyTheme r9) {
            r8 = this;
            com.candy.assistant.CandyThemes r0 = com.candy.assistant.CandyThemes.INSTANCE
            java.lang.String r0 = r0.outfitResName(r9)
            java.lang.String r1 = r8.outfitKey
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto Lf
            return
        Lf:
            r8.outfitKey = r0
            android.graphics.Bitmap r1 = r8.outfitBase
            android.graphics.Bitmap r2 = r8.defaultBase
            if (r0 == 0) goto L1c
            android.graphics.Bitmap r3 = r8.load(r0)
            goto L1d
        L1c:
            r3 = 0
        L1d:
            if (r3 == 0) goto L6d
            if (r2 == 0) goto L35
            int r4 = r3.getWidth()
            int r5 = r2.getWidth()
            if (r4 != r5) goto L35
            int r4 = r3.getHeight()
            int r5 = r2.getHeight()
            if (r4 == r5) goto L6d
        L35:
            int r4 = r3.getWidth()
            int r5 = r3.getHeight()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.StringBuilder r6 = r6.append(r0)
            java.lang.String r7 = " ignored: size "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r4 = r6.append(r4)
            java.lang.String r6 = "x"
            java.lang.StringBuilder r4 = r4.append(r6)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = " != base"
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "CandyAvatar"
            android.util.Log.w(r5, r4)
            r3.recycle()
            r3 = 0
        L6d:
            r8.outfitBase = r3
            if (r3 != 0) goto L74
            android.graphics.Bitmap r4 = r8.defaultBase
            goto L75
        L74:
            r4 = r3
        L75:
            r8.base = r4
            if (r1 == 0) goto L82
            if (r1 == r3) goto L82
            android.graphics.Bitmap r4 = r8.defaultBase
            if (r1 == r4) goto L82
            r1.recycle()
        L82:
            r8.postInvalidateOnAnimation()
            return
    }

    private final float browShift(float r7, float r8, float r9, float r10, float r11, float r12, float r13) {
            r6 = this;
            float r0 = r7 - r9
            float r1 = r8 - r10
            float r2 = r0 * r0
            float r3 = r1 * r1
            r4 = 1070386381(0x3fcccccd, float:1.6)
            float r3 = r3 * r4
            float r2 = r2 + r3
            float r2 = -r2
            r3 = 1151926272(0x44a90000, float:1352.0)
            float r2 = r2 / r3
            double r2 = (double) r2
            double r2 = java.lang.Math.exp(r2)
            float r2 = (float) r2
            r3 = 1008981770(0x3c23d70a, float:0.01)
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 >= 0) goto L20
            r3 = 0
            return r3
        L20:
            r3 = 1109393408(0x42200000, float:40.0)
            float r3 = r0 / r3
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            r5 = 1065353216(0x3f800000, float:1.0)
            float r3 = kotlin.ranges.RangesKt.coerceIn(r3, r4, r5)
            float r3 = r3 * r13
            r4 = 1091567616(0x41100000, float:9.0)
            float r4 = r4 * r11
            r5 = 1090519040(0x41000000, float:8.0)
            float r5 = r5 * r12
            float r5 = r5 * r3
            float r4 = r4 + r5
            float r4 = -r4
            float r4 = r4 * r2
            return r4
    }

    private final void buildMesh() {
            r20 = this;
            r8 = r20
            float r0 = r8.t
            r1 = 1071225242(0x3fd9999a, float:1.7)
            float r0 = r0 * r1
            double r0 = (double) r0
            double r0 = java.lang.Math.sin(r0)
            float r9 = (float) r0
            float[] r0 = r8.gridX
            int r10 = r0.length
            r11 = 1016003125(0x3c8efa35, float:0.017453292)
            r0 = 0
            r12 = r0
        L16:
            if (r12 >= r10) goto L101
            float[] r0 = r8.gridX
            r13 = r0[r12]
            float[] r0 = r8.gridY
            r14 = r0[r12]
            float r15 = r8.headWeight(r14)
            r0 = r13
            r1 = r14
            r2 = 0
            int r3 = (r15 > r2 ? 1 : (r15 == r2 ? 0 : -1))
            if (r3 <= 0) goto L67
            float r3 = r8.headRot
            float r3 = r3 * r15
            float r3 = r3 * r11
            float r4 = r8.pivotX
            float r4 = r13 - r4
            float r5 = r8.pivotY
            float r5 = r14 - r5
            float r6 = r8.pivotX
            r7 = r0
            r16 = r1
            double r0 = (double) r3
            double r0 = java.lang.Math.cos(r0)
            float r0 = (float) r0
            float r0 = r0 * r4
            float r6 = r6 + r0
            double r0 = (double) r3
            double r0 = java.lang.Math.sin(r0)
            float r0 = (float) r0
            float r0 = r0 * r5
            float r6 = r6 - r0
            float r0 = r8.headTx
            float r0 = r0 * r15
            float r0 = r0 + r6
            float r1 = r8.pivotY
            double r6 = (double) r3
            double r6 = java.lang.Math.sin(r6)
            float r6 = (float) r6
            float r6 = r6 * r4
            float r1 = r1 + r6
            double r6 = (double) r3
            double r6 = java.lang.Math.cos(r6)
            float r6 = (float) r6
            float r6 = r6 * r5
            float r1 = r1 + r6
            float r6 = r8.headTy
            float r6 = r6 * r15
            float r1 = r1 + r6
            goto L6a
        L67:
            r7 = r0
            r16 = r1
        L6a:
            r3 = 1137508352(0x43cd0000, float:410.0)
            float r3 = r13 - r3
            float r3 = java.lang.Math.abs(r3)
            r4 = 1124204544(0x43020000, float:130.0)
            float r3 = r3 - r4
            r4 = 1132593152(0x43820000, float:260.0)
            float r3 = r3 / r4
            r4 = 1065353216(0x3f800000, float:1.0)
            float r16 = kotlin.ranges.RangesKt.coerceIn(r3, r2, r4)
            r3 = 1130758144(0x43660000, float:230.0)
            float r3 = r14 - r3
            r5 = 1128792064(0x43480000, float:200.0)
            float r3 = r3 / r5
            float r17 = kotlin.ranges.RangesKt.coerceIn(r3, r2, r4)
            float r2 = r8.t
            r3 = 1065772646(0x3f866666, float:1.05)
            float r2 = r2 * r3
            r3 = 1011129254(0x3c449ba6, float:0.012)
            float r3 = r3 * r14
            float r2 = r2 + r3
            double r2 = (double) r2
            double r2 = java.lang.Math.sin(r2)
            float r2 = (float) r2
            r3 = 1078774989(0x404ccccd, float:3.2)
            float r2 = r2 * r3
            float r2 = r2 * r16
            float r2 = r2 * r17
            float r18 = r0 + r2
            r0 = 1139474432(0x43eb0000, float:470.0)
            int r2 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r2 <= 0) goto Lb3
            float r3 = r3 * r9
            float r2 = r14 - r0
            float r4 = r8.bh
            float r4 = r4 - r0
            float r2 = r2 / r4
            float r3 = r3 * r2
            float r1 = r1 + r3
        Lb3:
            r19 = r1
            float[] r0 = r8.cur
            int r1 = r8.BROW_L
            r5 = r0[r1]
            float[] r0 = r8.cur
            int r1 = r8.INNER
            r6 = r0[r1]
            r7 = 1065353216(0x3f800000, float:1.0)
            r3 = 1137508352(0x43cd0000, float:410.0)
            r4 = 1132756992(0x43848000, float:265.0)
            r0 = r20
            r1 = r13
            r2 = r14
            float r0 = r0.browShift(r1, r2, r3, r4, r5, r6, r7)
            float r19 = r19 + r0
            float[] r0 = r8.cur
            int r1 = r8.BROW_R
            r5 = r0[r1]
            float[] r0 = r8.cur
            int r1 = r8.INNER
            r6 = r0[r1]
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            r3 = 1141227520(0x4405c000, float:535.0)
            r4 = 1134002176(0x43978000, float:303.0)
            r0 = r20
            r1 = r13
            float r0 = r0.browShift(r1, r2, r3, r4, r5, r6, r7)
            float r19 = r19 + r0
            float[] r0 = r8.verts
            int r1 = r12 * 2
            r0[r1] = r18
            float[] r0 = r8.verts
            int r1 = r12 * 2
            int r1 = r1 + 1
            r0[r1] = r19
            int r12 = r12 + 1
            goto L16
        L101:
            return
    }

    private final void drawBlush(android.graphics.Canvas r14) {
            r13 = this;
            float[] r0 = r13.cur
            int r1 = r13.BLUSH
            r0 = r0[r1]
            r1 = 1017370378(0x3ca3d70a, float:0.02)
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 >= 0) goto Le
            return
        Le:
            float[] r1 = r13.cur
            int r2 = r13.FLUSH
            r1 = r1[r2]
            r2 = 55
            float r2 = (float) r2
            float r2 = r2 * r1
            int r2 = (int) r2
            int r9 = r2 + 200
            r2 = 60
            float r2 = (float) r2
            float r2 = r2 * r1
            int r2 = (int) r2
            int r10 = 110 - r2
            r2 = 70
            float r2 = (float) r2
            float r2 = r2 * r1
            int r2 = (int) r2
            int r11 = 140 - r2
            com.candy.assistant.AnimeAvatarView$$ExternalSyntheticLambda5 r12 = new com.candy.assistant.AnimeAvatarView$$ExternalSyntheticLambda5
            r2 = r12
            r3 = r13
            r4 = r0
            r5 = r9
            r6 = r10
            r7 = r11
            r8 = r14
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r2 = 1136525312(0x43be0000, float:380.0)
            r13.withHead(r14, r2, r12)
            return
    }

    private static final kotlin.Unit drawBlush$lambda$12(com.candy.assistant.AnimeAvatarView r18, float r19, int r20, int r21, int r22, android.graphics.Canvas r23) {
            r0 = r18
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r23
            r5 = 0
        Lb:
            r6 = 2
            if (r5 >= r6) goto L65
            if (r5 != 0) goto L14
            r6 = 1135378432(0x43ac8000, float:345.0)
            goto L16
        L14:
            r6 = 1140457472(0x43fa0000, float:500.0)
        L16:
            if (r5 != 0) goto L1b
            r7 = 1136263168(0x43ba0000, float:372.0)
            goto L1d
        L1b:
            r7 = 1136918528(0x43c40000, float:392.0)
        L1d:
            r14 = r7
            r15 = 1113063424(0x42580000, float:54.0)
            android.graphics.Paint r13 = r0.fill
            android.graphics.RadialGradient r16 = new android.graphics.RadialGradient
            r7 = 120(0x78, float:1.68E-43)
            float r7 = (float) r7
            float r7 = r7 * r19
            int r7 = (int) r7
            r8 = 255(0xff, float:3.57E-43)
            r9 = 0
            int r7 = kotlin.ranges.RangesKt.coerceIn(r7, r9, r8)
            int r11 = android.graphics.Color.argb(r7, r1, r2, r3)
            int r12 = android.graphics.Color.argb(r9, r1, r2, r3)
            android.graphics.Shader$TileMode r17 = android.graphics.Shader.TileMode.CLAMP
            r7 = r16
            r8 = r6
            r9 = r14
            r10 = r15
            r1 = r13
            r13 = r17
            r7.<init>(r8, r9, r10, r11, r12, r13)
            r7 = r16
            android.graphics.Shader r7 = (android.graphics.Shader) r7
            r1.setShader(r7)
            r23.save()
            r1 = 1065353216(0x3f800000, float:1.0)
            r7 = 1057803469(0x3f0ccccd, float:0.55)
            r4.scale(r1, r7, r6, r14)
            android.graphics.Paint r1 = r0.fill
            r4.drawCircle(r6, r14, r15, r1)
            r23.restore()
            int r5 = r5 + 1
            r1 = r20
            goto Lb
        L65:
            android.graphics.Paint r1 = r0.fill
            r5 = 0
            r1.setShader(r5)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }

    private final void drawEye(android.graphics.Canvas r17, android.graphics.Bitmap r18, float r19, float r20, float r21, float r22, boolean r23) {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r19
            r3 = r20
            r4 = r22
            float[] r5 = r0.cur
            int r6 = r0.OPEN
            r5 = r5[r6]
            float r6 = r0.blinkF
            float r5 = r5 * r6
            r6 = 1022739087(0x3cf5c28f, float:0.03)
            r7 = 1068708659(0x3fb33333, float:1.4)
            float r5 = kotlin.ranges.RangesKt.coerceIn(r5, r6, r7)
            float[] r6 = r0.cur
            int r7 = r0.ARC
            r6 = r6[r7]
            r7 = 1051931443(0x3eb33333, float:0.35)
            r8 = 1061158912(0x3f400000, float:0.75)
            float r9 = r0.sm(r6, r7, r8)
            r10 = 1065353216(0x3f800000, float:1.0)
            float r9 = r10 - r9
            r11 = 1008981770(0x3c23d70a, float:0.01)
            int r11 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            r12 = 1077936128(0x40400000, float:3.0)
            r13 = 0
            r14 = 255(0xff, float:3.57E-43)
            if (r11 <= 0) goto L97
            r17.save()
            float[] r11 = r0.cur
            int r15 = r0.GX
            r11 = r11[r15]
            r15 = 1082130432(0x40800000, float:4.0)
            float r11 = r11 * r15
            float[] r15 = r0.cur
            int r7 = r0.GY
            r7 = r15[r7]
            float r7 = r7 * r12
            r1.translate(r11, r7)
            float[] r7 = r0.cur
            int r11 = r0.TILT
            if (r23 == 0) goto L5c
            r7 = r7[r11]
            float r7 = -r7
            goto L5e
        L5c:
            r7 = r7[r11]
        L5e:
            r1.rotate(r7, r2, r3)
            int r7 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r7 <= 0) goto L6d
            float r7 = r5 - r10
            r11 = 1063675494(0x3f666666, float:0.9)
            float r7 = r7 * r11
            float r7 = r7 + r10
            goto L6e
        L6d:
            r7 = r10
        L6e:
            r11 = 1043878380(0x3e3851ec, float:0.18)
            float r11 = r11 * r21
            float r11 = r11 + r3
            r1.scale(r7, r5, r2, r11)
            android.graphics.Paint r11 = r0.bmpPaint
            float r15 = (float) r14
            float r15 = r15 * r9
            int r15 = (int) r15
            int r15 = kotlin.ranges.RangesKt.coerceIn(r15, r13, r14)
            r11.setAlpha(r15)
            float r11 = r2 - r21
            float r15 = r3 - r21
            android.graphics.Paint r12 = r0.bmpPaint
            r8 = r18
            r1.drawBitmap(r8, r11, r15, r12)
            android.graphics.Paint r11 = r0.bmpPaint
            r11.setAlpha(r14)
            r17.restore()
            goto L99
        L97:
            r8 = r18
        L99:
            r7 = 1036831949(0x3dcccccd, float:0.1)
            r11 = 1055286886(0x3ee66666, float:0.45)
            float r7 = r0.sm(r5, r7, r11)
            float r7 = r10 - r7
            float r7 = r7 * r9
            r11 = 1017370378(0x3ca3d70a, float:0.02)
            int r12 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            r15 = 1094713344(0x41400000, float:12.0)
            if (r12 <= 0) goto Lf4
            r17.save()
            r1.rotate(r4, r2, r3)
            android.graphics.Paint r12 = r0.stroke
            int r11 = r0.lashColor
            r12.setColor(r11)
            android.graphics.Paint r11 = r0.stroke
            float r12 = (float) r14
            float r12 = r12 * r7
            int r12 = (int) r12
            int r12 = kotlin.ranges.RangesKt.coerceIn(r12, r13, r14)
            r11.setAlpha(r12)
            android.graphics.Paint r11 = r0.stroke
            r12 = 1080452710(0x40666666, float:3.6)
            r11.setStrokeWidth(r12)
            android.graphics.Path r11 = r0.path
            r11.reset()
            android.graphics.Path r11 = r0.path
            r12 = 1108344832(0x42100000, float:36.0)
            float r13 = r2 - r12
            float r14 = r3 + r10
            r11.moveTo(r13, r14)
            android.graphics.Path r11 = r0.path
            float r13 = r3 + r15
            float r12 = r12 + r2
            float r14 = r3 + r10
            r11.quadTo(r2, r13, r12, r14)
            android.graphics.Path r11 = r0.path
            android.graphics.Paint r12 = r0.stroke
            r1.drawPath(r11, r12)
            r17.restore()
        Lf4:
            r11 = 1051931443(0x3eb33333, float:0.35)
            r12 = 1061158912(0x3f400000, float:0.75)
            float r11 = r0.sm(r6, r11, r12)
            r12 = 1017370378(0x3ca3d70a, float:0.02)
            int r12 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
            r13 = 1091567616(0x41100000, float:9.0)
            if (r12 <= 0) goto L150
            r17.save()
            r1.rotate(r4, r2, r3)
            android.graphics.Paint r12 = r0.stroke
            int r14 = r0.lashColor
            r12.setColor(r14)
            android.graphics.Paint r12 = r0.stroke
            r14 = 255(0xff, float:3.57E-43)
            float r15 = (float) r14
            float r15 = r15 * r11
            int r15 = (int) r15
            r10 = 0
            int r10 = kotlin.ranges.RangesKt.coerceIn(r15, r10, r14)
            r12.setAlpha(r10)
            android.graphics.Paint r10 = r0.stroke
            r12 = 1083388723(0x40933333, float:4.6)
            r10.setStrokeWidth(r12)
            android.graphics.Path r10 = r0.path
            r10.reset()
            android.graphics.Path r10 = r0.path
            r12 = 1107820544(0x42080000, float:34.0)
            float r14 = r2 - r12
            float r15 = r3 + r13
            r10.moveTo(r14, r15)
            android.graphics.Path r10 = r0.path
            r14 = 1098907648(0x41800000, float:16.0)
            float r14 = r3 - r14
            float r12 = r12 + r2
            float r15 = r3 + r13
            r10.quadTo(r2, r14, r12, r15)
            android.graphics.Path r10 = r0.path
            android.graphics.Paint r12 = r0.stroke
            r1.drawPath(r10, r12)
            r17.restore()
        L150:
            float[] r10 = r0.cur
            int r12 = r0.TEARS
            r10 = r10[r12]
            r12 = 1028443341(0x3d4ccccd, float:0.05)
            int r12 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r12 <= 0) goto L1b8
            r12 = 1050253722(0x3e99999a, float:0.3)
            int r12 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r12 <= 0) goto L1b8
            r12 = 1053609165(0x3ecccccd, float:0.4)
            int r12 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r12 <= 0) goto L1b8
            android.graphics.Paint r12 = r0.fill
            r14 = -1
            r12.setColor(r14)
            android.graphics.Paint r12 = r0.fill
            r14 = 200(0xc8, float:2.8E-43)
            float r14 = (float) r14
            r15 = 1065353216(0x3f800000, float:1.0)
            float r15 = kotlin.ranges.RangesKt.coerceAtMost(r10, r15)
            float r14 = r14 * r15
            int r14 = (int) r14
            r12.setAlpha(r14)
            android.graphics.RectF r12 = r0.rect
            r14 = 1094713344(0x41400000, float:12.0)
            float r14 = r2 - r14
            float r13 = r3 - r13
            r15 = 1073741824(0x40000000, float:2.0)
            float r4 = r2 - r15
            float r15 = r3 - r15
            r12.set(r14, r13, r4, r15)
            android.graphics.RectF r4 = r0.rect
            android.graphics.Paint r12 = r0.fill
            r1.drawOval(r4, r12)
            android.graphics.RectF r4 = r0.rect
            r12 = 1086324736(0x40c00000, float:6.0)
            float r12 = r12 + r2
            r13 = 1077936128(0x40400000, float:3.0)
            float r13 = r13 + r3
            r14 = 1093664768(0x41300000, float:11.0)
            float r14 = r14 + r2
            r15 = 1088421888(0x40e00000, float:7.0)
            float r15 = r15 + r3
            r4.set(r12, r13, r14, r15)
            android.graphics.RectF r4 = r0.rect
            android.graphics.Paint r12 = r0.fill
            r1.drawOval(r4, r12)
            android.graphics.Paint r4 = r0.fill
            r12 = 255(0xff, float:3.57E-43)
            r4.setAlpha(r12)
        L1b8:
            return
    }

    private final void drawFx(android.graphics.Canvas r31) {
            r30 = this;
            r7 = r30
            r8 = r31
            float[] r0 = r7.fx
            r9 = 0
            r0 = r0[r9]
            r10 = 1022739087(0x3cf5c28f, float:0.03)
            int r0 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            r11 = 1059481190(0x3f266666, float:0.65)
            r12 = 1051931443(0x3eb33333, float:0.35)
            r13 = 1091567616(0x41100000, float:9.0)
            r14 = 1133903872(0x43960000, float:300.0)
            r15 = 1099956224(0x41900000, float:18.0)
            r16 = 1128136704(0x433e0000, float:190.0)
            r6 = 5
            r5 = 1088421888(0x40e00000, float:7.0)
            r17 = 1082130432(0x40800000, float:4.0)
            if (r0 <= 0) goto La4
            r0 = 0
            r4 = r0
        L25:
            if (r4 >= r6) goto L9e
            float r0 = (float) r4
            r1 = 1068457001(0x3faf5c29, float:1.37)
            float r0 = r0 * r1
            float r1 = r7.t
            r2 = 1053609165(0x3ecccccd, float:0.4)
            float r1 = r1 * r2
            float r3 = r0 + r1
            double r0 = (double) r3
            double r0 = java.lang.Math.cos(r0)
            float r0 = (float) r0
            float r1 = (float) r4
            float r1 = r1 * r15
            float r1 = r1 + r14
            float r0 = r0 * r1
            r1 = 1137508352(0x43cd0000, float:410.0)
            float r18 = r0 + r1
            double r0 = (double) r3
            double r0 = java.lang.Math.sin(r0)
            float r0 = (float) r0
            r1 = 1092616192(0x41200000, float:10.0)
            float r2 = (float) r4
            float r2 = r2 * r1
            float r2 = r2 + r16
            float r0 = r0 * r2
            r1 = 1132068864(0x437a0000, float:250.0)
            float r0 = r0 + r1
            r1 = 1101004800(0x41a00000, float:20.0)
            float r19 = r0 - r1
            float r0 = r7.t
            float r0 = r0 * r17
            float r1 = (float) r4
            r2 = 1072902963(0x3ff33333, float:1.9)
            float r1 = r1 * r2
            float r0 = r0 + r1
            double r0 = (double) r0
            double r0 = java.lang.Math.sin(r0)
            float r0 = (float) r0
            r1 = 1056964608(0x3f000000, float:0.5)
            float r0 = r0 * r1
            float r20 = r0 + r1
            float r0 = r20 * r13
            float r21 = r0 + r5
            float[] r0 = r7.fx
            r0 = r0[r9]
            float r1 = r20 * r11
            float r1 = r1 + r12
            float r22 = r0 * r1
            com.candy.assistant.CandyTheme r0 = r7.theme
            int r23 = r0.getAccent()
            r0 = r30
            r1 = r31
            r2 = r18
            r24 = r3
            r3 = r19
            r25 = r4
            r4 = r21
            r15 = r5
            r5 = r22
            r22 = r6
            r6 = r23
            r0.star(r1, r2, r3, r4, r5, r6)
            int r4 = r25 + 1
            r5 = r15
            r6 = r22
            r15 = 1099956224(0x41900000, float:18.0)
            goto L25
        L9e:
            r25 = r4
            r15 = r5
            r22 = r6
            goto La7
        La4:
            r15 = r5
            r22 = r6
        La7:
            float[] r0 = r7.fx
            r18 = 1
            r0 = r0[r18]
            int r0 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            r19 = 1065353216(0x3f800000, float:1.0)
            r20 = 1086324736(0x40c00000, float:6.0)
            r6 = 1102053376(0x41b00000, float:22.0)
            r5 = 3
            if (r0 <= 0) goto L112
            r0 = 0
            r4 = r0
        Lba:
            if (r4 >= r5) goto L10e
            float r0 = r7.t
            r1 = 1050924810(0x3ea3d70a, float:0.32)
            float r0 = r0 * r1
            float r1 = (float) r4
            r2 = 1051260355(0x3ea8f5c3, float:0.33)
            float r1 = r1 * r2
            float r0 = r0 + r1
            float r23 = r0 % r19
            float r0 = r23 * r20
            float r1 = (float) r4
            float r0 = r0 + r1
            double r0 = (double) r0
            double r0 = java.lang.Math.sin(r0)
            float r0 = (float) r0
            float r0 = r0 * r6
            r1 = 1142620160(0x441b0000, float:620.0)
            float r24 = r0 + r1
            float r0 = r23 * r16
            float r25 = r14 - r0
            float r0 = (float) r4
            float r0 = r0 * r17
            r1 = 1095761920(0x41500000, float:13.0)
            float r26 = r0 + r1
            float[] r0 = r7.fx
            r0 = r0[r18]
            float r1 = r19 - r23
            float r27 = r0 * r1
            com.candy.assistant.CandyTheme r0 = r7.theme
            int r28 = r0.getAccent3()
            r0 = r30
            r1 = r31
            r2 = r24
            r3 = r25
            r29 = r4
            r4 = r26
            r14 = r5
            r5 = r27
            r6 = r28
            r0.heart(r1, r2, r3, r4, r5, r6)
            int r4 = r29 + 1
            r5 = r14
            r6 = 1102053376(0x41b00000, float:22.0)
            r14 = 1133903872(0x43960000, float:300.0)
            goto Lba
        L10e:
            r29 = r4
            r14 = r5
            goto L113
        L112:
            r14 = r5
        L113:
            float[] r0 = r7.fx
            r1 = 2
            r0 = r0[r1]
            int r0 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            r2 = 235(0xeb, float:3.3E-43)
            r3 = 255(0xff, float:3.57E-43)
            if (r0 <= 0) goto L173
            float r0 = r7.t
            r4 = 1074580685(0x400ccccd, float:2.2)
            float r0 = r0 * r4
            double r4 = (double) r0
            double r4 = java.lang.Math.sin(r4)
            float r0 = (float) r4
            float r0 = r0 * r20
            android.graphics.Paint r4 = r7.textPaint
            r5 = 1117519872(0x429c0000, float:78.0)
            r4.setTextSize(r5)
            android.graphics.Paint r4 = r7.textPaint
            float r5 = (float) r2
            float[] r6 = r7.fx
            r1 = r6[r1]
            float r5 = r5 * r1
            int r1 = (int) r5
            int r1 = kotlin.ranges.RangesKt.coerceIn(r1, r9, r3)
            com.candy.assistant.CandyTheme r5 = r7.theme
            int r5 = r5.getAccent()
            int r5 = android.graphics.Color.red(r5)
            com.candy.assistant.CandyTheme r6 = r7.theme
            int r6 = r6.getAccent()
            int r6 = android.graphics.Color.green(r6)
            com.candy.assistant.CandyTheme r15 = r7.theme
            int r15 = r15.getAccent()
            int r15 = android.graphics.Color.blue(r15)
            int r1 = android.graphics.Color.argb(r1, r5, r6, r15)
            r4.setColor(r1)
            float r1 = r0 + r16
            android.graphics.Paint r4 = r7.textPaint
            java.lang.String r5 = "?"
            r6 = 1143111680(0x44228000, float:650.0)
            r8.drawText(r5, r6, r1, r4)
        L173:
            float[] r0 = r7.fx
            r0 = r0[r14]
            int r0 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r0 <= 0) goto L1ec
            r0 = 0
        L17c:
            if (r0 >= r14) goto L1ec
            float r1 = r7.t
            r4 = 1078774989(0x404ccccd, float:3.2)
            float r1 = r1 * r4
            float r4 = (float) r0
            r5 = 1063675494(0x3f666666, float:0.9)
            float r4 = r4 * r5
            float r1 = r1 - r4
            double r4 = (double) r1
            double r4 = java.lang.Math.sin(r4)
            float r1 = (float) r4
            r4 = 0
            float r1 = java.lang.Math.max(r4, r1)
            float r1 = r1 * r11
            float r1 = r1 + r12
            android.graphics.Paint r4 = r7.fill
            r5 = 230(0xe6, float:3.22E-43)
            float r5 = (float) r5
            float[] r6 = r7.fx
            r6 = r6[r14]
            float r5 = r5 * r6
            float r5 = r5 * r1
            int r5 = (int) r5
            int r5 = kotlin.ranges.RangesKt.coerceIn(r5, r9, r3)
            com.candy.assistant.CandyTheme r6 = r7.theme
            int r6 = r6.getAccent2()
            int r6 = android.graphics.Color.red(r6)
            com.candy.assistant.CandyTheme r15 = r7.theme
            int r15 = r15.getAccent2()
            int r15 = android.graphics.Color.green(r15)
            com.candy.assistant.CandyTheme r11 = r7.theme
            int r11 = r11.getAccent2()
            int r11 = android.graphics.Color.blue(r11)
            int r5 = android.graphics.Color.argb(r5, r6, r15, r11)
            r4.setColor(r5)
            float r4 = (float) r0
            r5 = 1107296256(0x42000000, float:32.0)
            float r4 = r4 * r5
            r5 = 1142292480(0x44160000, float:600.0)
            float r4 = r4 + r5
            float r5 = (float) r0
            r6 = 1094713344(0x41400000, float:12.0)
            float r5 = r5 * r6
            r6 = 1129775104(0x43570000, float:215.0)
            float r6 = r6 - r5
            float r5 = (float) r0
            r11 = 1069547520(0x3fc00000, float:1.5)
            float r5 = r5 * r11
            r11 = 1090519040(0x41000000, float:8.0)
            float r5 = r5 + r11
            android.graphics.Paint r11 = r7.fill
            r8.drawCircle(r4, r6, r5, r11)
            int r0 = r0 + 1
            r11 = 1059481190(0x3f266666, float:0.65)
            goto L17c
        L1ec:
            float[] r0 = r7.fx
            r1 = 4
            r0 = r0[r1]
            int r0 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r0 <= 0) goto L263
            float r0 = r7.t
            float r0 = r0 * r13
            double r4 = (double) r0
            double r4 = java.lang.Math.sin(r4)
            float r0 = (float) r4
            r4 = 1039516303(0x3df5c28f, float:0.12)
            float r0 = r0 * r4
            float r0 = r0 + r19
            android.graphics.Paint r4 = r7.stroke
            float r2 = (float) r2
            float[] r5 = r7.fx
            r5 = r5[r1]
            float r2 = r2 * r5
            int r2 = (int) r2
            int r2 = kotlin.ranges.RangesKt.coerceIn(r2, r9, r3)
            r5 = 60
            r6 = 70
            r11 = 240(0xf0, float:3.36E-43)
            int r2 = android.graphics.Color.argb(r2, r11, r5, r6)
            r4.setColor(r2)
            android.graphics.Paint r2 = r7.stroke
            r4 = 1084227584(0x40a00000, float:5.0)
            r2.setStrokeWidth(r4)
            r31.save()
            r2 = 1142456320(0x44188000, float:610.0)
            r4 = 1128792064(0x43480000, float:200.0)
            r8.translate(r2, r4)
            r8.scale(r0, r0)
            r2 = 0
        L234:
            if (r2 >= r1) goto L260
            r31.save()
            float r4 = (float) r2
            r5 = 1119092736(0x42b40000, float:90.0)
            float r4 = r4 * r5
            r8.rotate(r4)
            android.graphics.Path r4 = r7.path
            r4.reset()
            android.graphics.Path r4 = r7.path
            r5 = 1088421888(0x40e00000, float:7.0)
            r4.moveTo(r5, r5)
            android.graphics.Path r4 = r7.path
            r6 = 1102053376(0x41b00000, float:22.0)
            r4.quadTo(r5, r6, r6, r6)
            android.graphics.Path r4 = r7.path
            android.graphics.Paint r11 = r7.stroke
            r8.drawPath(r4, r11)
            r31.restore()
            int r2 = r2 + 1
            goto L234
        L260:
            r31.restore()
        L263:
            float[] r0 = r7.fx
            r0 = r0[r22]
            int r0 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r0 <= 0) goto L2c8
            float r0 = r7.t
            r1 = 1070386381(0x3fcccccd, float:1.6)
            float r0 = r0 * r1
            double r0 = (double) r0
            double r0 = java.lang.Math.sin(r0)
            float r0 = (float) r0
            float r0 = r0 * r20
            r1 = 1132396544(0x437f0000, float:255.0)
            float r0 = r0 + r1
            android.graphics.Path r1 = r7.path
            r1.reset()
            android.graphics.Path r1 = r7.path
            r2 = 1099956224(0x41900000, float:18.0)
            float r4 = r0 - r2
            r2 = 1142489088(0x44190000, float:612.0)
            r1.moveTo(r2, r4)
            android.graphics.Path r1 = r7.path
            float r4 = r0 + r17
            r5 = 1090519040(0x41000000, float:8.0)
            float r5 = r5 + r0
            r6 = 1142718464(0x441c8000, float:626.0)
            r1.quadTo(r6, r4, r2, r5)
            android.graphics.Path r1 = r7.path
            float r4 = r0 + r17
            r5 = 1099956224(0x41900000, float:18.0)
            float r5 = r0 - r5
            r6 = 1142259712(0x44158000, float:598.0)
            r1.quadTo(r6, r4, r2, r5)
            android.graphics.Paint r1 = r7.fill
            r2 = 190(0xbe, float:2.66E-43)
            float r2 = (float) r2
            float[] r4 = r7.fx
            r4 = r4[r22]
            float r2 = r2 * r4
            int r2 = (int) r2
            int r2 = kotlin.ranges.RangesKt.coerceIn(r2, r9, r3)
            r4 = 160(0xa0, float:2.24E-43)
            r5 = 215(0xd7, float:3.01E-43)
            int r2 = android.graphics.Color.argb(r2, r4, r5, r3)
            r1.setColor(r2)
            android.graphics.Path r1 = r7.path
            android.graphics.Paint r2 = r7.fill
            r8.drawPath(r1, r2)
        L2c8:
            return
    }

    private final void drawMouth(android.graphics.Canvas r31) {
            r30 = this;
            r0 = r30
            r10 = r31
            android.graphics.Bitmap r2 = r0.mouthArt
            if (r2 != 0) goto L9
            return
        L9:
            float r11 = r30.mouthOpenNow()
            float[] r1 = r0.cur
            int r3 = r0.MCURVE
            r1 = r1[r3]
            r3 = 1050253722(0x3e99999a, float:0.3)
            float r12 = r1 - r3
            float[] r1 = r0.cur
            int r3 = r0.MWIDE
            r1 = r1[r3]
            float r3 = r0.t
            r4 = 1095761920(0x41500000, float:13.0)
            float r3 = r3 * r4
            double r3 = (double) r3
            double r3 = java.lang.Math.sin(r3)
            float r3 = (float) r3
            r4 = 1034147594(0x3da3d70a, float:0.08)
            float r3 = r3 * r4
            float r3 = r3 * r11
            r4 = 1065353216(0x3f800000, float:1.0)
            float r3 = r3 + r4
            float r13 = r1 * r3
            r1 = 1091567616(0x41100000, float:9.0)
            float r14 = r11 * r1
            int r1 = r2.getWidth()
            float r1 = (float) r1
            r15 = 1124597760(0x43080000, float:136.0)
            float r16 = r1 / r15
            r31.save()
            float r1 = r0.mox
            float r3 = r0.moh
            float r1 = r1 - r3
            float r3 = r0.moy
            float r5 = r0.moh
            float r3 = r3 - r5
            r10.translate(r1, r3)
            float r1 = r0.moh
            r3 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 * r3
            int r5 = r2.getWidth()
            float r5 = (float) r5
            float r1 = r1 / r5
            float r5 = r0.moh
            float r5 = r5 * r3
            int r3 = r2.getHeight()
            float r3 = (float) r3
            float r5 = r5 / r3
            r10.scale(r1, r5)
            r1 = 0
            r3 = 0
            int r5 = r0.mRows
            r17 = 1061997773(0x3f4ccccd, float:0.8)
            r18 = 1094713344(0x41400000, float:12.0)
            r6 = 1116209152(0x42880000, float:68.0)
            if (r3 > r5) goto Lf3
        L74:
            float r7 = (float) r3
            float r7 = r7 * r15
            int r8 = r0.mRows
            float r8 = (float) r8
            float r7 = r7 / r8
            r8 = 0
            int r4 = r0.mCols
            if (r8 > r4) goto Lde
        L7f:
            float r9 = (float) r8
            float r9 = r9 * r15
            int r15 = r0.mCols
            float r15 = (float) r15
            float r9 = r9 / r15
            float r15 = r9 - r6
            float[] r6 = r0.colSeam
            r6 = r6[r8]
            float r6 = r7 - r6
            float r6 = r6 / r17
            r23 = 1056964608(0x3f000000, float:0.5)
            float r6 = r6 + r23
            r23 = r9
            r21 = r11
            r9 = 0
            r11 = 1065353216(0x3f800000, float:1.0)
            float r6 = kotlin.ranges.RangesKt.coerceIn(r6, r9, r11)
            float r9 = java.lang.Math.abs(r15)
            r10 = 1098907648(0x41800000, float:16.0)
            r11 = 1110441984(0x42300000, float:44.0)
            float r9 = r0.sm(r9, r10, r11)
            float r19 = r15 * r13
            r20 = 1116209152(0x42880000, float:68.0)
            float r19 = r19 + r20
            float r22 = r12 * r18
            float r22 = r22 * r9
            float r22 = r7 - r22
            float[] r10 = r0.colLens
            r10 = r10[r8]
            float r10 = r10 * r14
            float r10 = r10 * r6
            float r22 = r22 + r10
            float[] r10 = r0.mVerts
            int r26 = r1 + 1
            float r27 = r19 * r16
            r10[r1] = r27
            float[] r1 = r0.mVerts
            int r10 = r26 + 1
            float r27 = r22 * r16
            r1[r26] = r27
            if (r8 == r4) goto Ldc
            int r8 = r8 + 1
            r1 = r10
            r6 = r20
            r11 = r21
            r15 = 1124597760(0x43080000, float:136.0)
            r10 = r31
            goto L7f
        Ldc:
            r1 = r10
            goto Le4
        Lde:
            r20 = r6
            r21 = r11
            r11 = 1110441984(0x42300000, float:44.0)
        Le4:
            if (r3 == r5) goto Lf9
            int r3 = r3 + 1
            r10 = r31
            r6 = r20
            r11 = r21
            r4 = 1065353216(0x3f800000, float:1.0)
            r15 = 1124597760(0x43080000, float:136.0)
            goto L74
        Lf3:
            r20 = r6
            r21 = r11
            r11 = 1110441984(0x42300000, float:44.0)
        Lf9:
            r10 = r1
            int r3 = r0.mCols
            int r4 = r0.mRows
            float[] r5 = r0.mVerts
            r8 = 0
            android.graphics.Paint r9 = r0.bmpPaint
            r6 = 0
            r7 = 0
            r1 = r31
            r15 = r20
            r11 = 1098907648(0x41800000, float:16.0)
            r19 = 0
            r1.drawBitmapMesh(r2, r3, r4, r5, r6, r7, r8, r9)
            int r1 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            if (r1 <= 0) goto L23d
            android.graphics.Path r1 = r0.path
            r1.reset()
            r1 = 1
            r3 = 0
            int r4 = r0.mCols
            r5 = 1053609165(0x3ecccccd, float:0.4)
            r6 = 1017370378(0x3ca3d70a, float:0.02)
            if (r3 > r4) goto L16b
        L125:
            float[] r7 = r0.colLens
            r7 = r7[r3]
            int r7 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r7 < 0) goto L15f
            float r7 = (float) r3
            r8 = 1124597760(0x43080000, float:136.0)
            float r7 = r7 * r8
            int r8 = r0.mCols
            float r8 = (float) r8
            float r7 = r7 / r8
            float r7 = r7 - r15
            float r8 = r7 * r13
            float r8 = r8 + r15
            float r8 = r8 * r16
            float[] r9 = r0.colSeam
            r9 = r9[r3]
            float r17 = r12 * r18
            float r15 = java.lang.Math.abs(r7)
            r6 = 1110441984(0x42300000, float:44.0)
            float r15 = r0.sm(r15, r11, r6)
            float r17 = r17 * r15
            float r9 = r9 - r17
            float r9 = r9 - r5
            float r9 = r9 * r16
            android.graphics.Path r15 = r0.path
            if (r1 == 0) goto L15b
            r15.moveTo(r8, r9)
            r1 = 0
            goto L161
        L15b:
            r15.lineTo(r8, r9)
            goto L161
        L15f:
            r6 = 1110441984(0x42300000, float:44.0)
        L161:
            if (r3 == r4) goto L16d
            int r3 = r3 + 1
            r6 = 1017370378(0x3ca3d70a, float:0.02)
            r15 = 1116209152(0x42880000, float:68.0)
            goto L125
        L16b:
            r6 = 1110441984(0x42300000, float:44.0)
        L16d:
            int r3 = r0.mCols
        L16f:
            r4 = -1
            if (r4 >= r3) goto L1ae
            float[] r4 = r0.colLens
            r4 = r4[r3]
            r7 = 1017370378(0x3ca3d70a, float:0.02)
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r4 < 0) goto L1ab
            float r4 = (float) r3
            r8 = 1124597760(0x43080000, float:136.0)
            float r4 = r4 * r8
            int r8 = r0.mCols
            float r8 = (float) r8
            float r4 = r4 / r8
            r8 = 1116209152(0x42880000, float:68.0)
            float r4 = r4 - r8
            float r9 = r4 * r13
            float r9 = r9 + r8
            float r9 = r9 * r16
            float[] r8 = r0.colSeam
            r8 = r8[r3]
            float r15 = r12 * r18
            float r7 = java.lang.Math.abs(r4)
            float r7 = r0.sm(r7, r11, r6)
            float r15 = r15 * r7
            float r8 = r8 - r15
            float[] r7 = r0.colLens
            r7 = r7[r3]
            float r7 = r7 * r14
            float r8 = r8 + r7
            float r8 = r8 + r5
            float r8 = r8 * r16
            android.graphics.Path r7 = r0.path
            r7.lineTo(r9, r8)
        L1ab:
            int r3 = r3 + (-1)
            goto L16f
        L1ae:
            android.graphics.Path r3 = r0.path
            r3.close()
            android.graphics.Paint r3 = r0.fill
            r9 = 0
            r3.setShader(r9)
            android.graphics.Paint r3 = r0.fill
            r4 = 10
            r5 = 36
            r6 = 74
            int r4 = android.graphics.Color.rgb(r6, r4, r5)
            r3.setColor(r4)
            android.graphics.Path r3 = r0.path
            android.graphics.Paint r4 = r0.fill
            r11 = r31
            r11.drawPath(r3, r4)
            r31.save()
            android.graphics.Path r3 = r0.path
            r11.clipPath(r3)
            r3 = 1116209152(0x42880000, float:68.0)
            float r3 = r0.seamAt(r3)
            float r18 = r18 * r12
            float r18 = r18 * r19
            float r3 = r3 - r18
            float r15 = r3 * r16
            android.graphics.Paint r3 = r0.mouthShade
            android.graphics.LinearGradient r4 = new android.graphics.LinearGradient
            r5 = 1082130432(0x40800000, float:4.0)
            float r5 = r5 * r16
            float r24 = r15 - r5
            r5 = 1057803469(0x3f0ccccd, float:0.55)
            float r5 = r5 * r14
            float r5 = r5 * r16
            float r26 = r15 + r5
            r5 = 190(0xbe, float:2.66E-43)
            r6 = 40
            r7 = 4
            r8 = 20
            int r27 = android.graphics.Color.argb(r5, r6, r7, r8)
            r5 = 0
            int r28 = android.graphics.Color.argb(r5, r6, r7, r8)
            android.graphics.Shader$TileMode r29 = android.graphics.Shader.TileMode.CLAMP
            r23 = 0
            r25 = 0
            r22 = r4
            r22.<init>(r23, r24, r25, r26, r27, r28, r29)
            android.graphics.Shader r4 = (android.graphics.Shader) r4
            r3.setShader(r4)
            r3 = 1086324736(0x40c00000, float:6.0)
            float r3 = r3 * r16
            float r5 = r15 - r3
            r3 = 1124597760(0x43080000, float:136.0)
            float r6 = r16 * r3
            float r3 = r14 * r16
            float r3 = r3 + r15
            r4 = 1090519040(0x41000000, float:8.0)
            float r4 = r4 * r16
            float r7 = r3 + r4
            android.graphics.Paint r8 = r0.mouthShade
            r4 = 0
            r3 = r31
            r3.drawRect(r4, r5, r6, r7, r8)
            android.graphics.Paint r3 = r0.mouthShade
            r3.setShader(r9)
            r31.restore()
            goto L23f
        L23d:
            r11 = r31
        L23f:
            r31.restore()
            return
    }

    private final void drawTears(android.graphics.Canvas r19) {
            r18 = this;
            r0 = r18
            float[] r1 = r0.cur
            int r2 = r0.TEARS
            r1 = r1[r2]
            r2 = 1053609165(0x3ecccccd, float:0.4)
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 >= 0) goto L10
            return
        L10:
            float r2 = r1 - r2
            r3 = 1058642330(0x3f19999a, float:0.6)
            float r2 = r2 / r3
            r3 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            float r2 = kotlin.ranges.RangesKt.coerceIn(r2, r3, r4)
            r3 = 0
        L1e:
            r5 = 2
            if (r3 >= r5) goto Ld9
            if (r3 != 0) goto L29
            float r5 = r0.elx
            r6 = 1090519040(0x41000000, float:8.0)
            float r5 = r5 - r6
            goto L2e
        L29:
            float r5 = r0.erx
            r6 = 1096810496(0x41600000, float:14.0)
            float r5 = r5 + r6
        L2e:
            if (r3 != 0) goto L35
            float r6 = r0.ely
            r7 = 1102053376(0x41b00000, float:22.0)
            goto L39
        L35:
            float r6 = r0.ery
            r7 = 1104150528(0x41d00000, float:26.0)
        L39:
            float r6 = r6 + r7
            r12 = r6
            if (r3 != 0) goto L40
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto L41
        L40:
            r6 = r4
        L41:
            r13 = r6
            r6 = 0
        L43:
            r7 = 3
            r9 = 205(0xcd, float:2.87E-43)
            r10 = 255(0xff, float:3.57E-43)
            if (r6 >= r7) goto La4
            float r7 = r0.t
            r11 = 1062836634(0x3f59999a, float:0.85)
            float r7 = r7 * r11
            float r11 = (float) r6
            r14 = 1051595899(0x3eae147b, float:0.34)
            float r11 = r11 * r14
            float r7 = r7 + r11
            float r11 = (float) r3
            r14 = 1043207291(0x3e2e147b, float:0.17)
            float r11 = r11 * r14
            float r7 = r7 + r11
            float r7 = r7 % r4
            float r11 = r13 * r7
            r14 = 1094713344(0x41400000, float:12.0)
            float r11 = r11 * r14
            float r11 = r11 + r5
            r14 = 1116733440(0x42900000, float:72.0)
            float r14 = r14 * r7
            float r14 = r14 + r12
            float r15 = r4 - r7
            float r15 = r15 * r2
            r16 = 1063675494(0x3f666666, float:0.9)
            float r15 = r15 * r16
            android.graphics.Paint r4 = r0.fill
            r8 = 210(0xd2, float:2.94E-43)
            float r8 = (float) r8
            float r8 = r8 * r15
            int r8 = (int) r8
            r17 = r1
            r1 = 0
            int r1 = kotlin.ranges.RangesKt.coerceIn(r8, r1, r10)
            r8 = 232(0xe8, float:3.25E-43)
            int r1 = android.graphics.Color.argb(r1, r9, r8, r10)
            r4.setColor(r1)
            android.graphics.RectF r1 = new android.graphics.RectF
            r4 = 1079613850(0x4059999a, float:3.4)
            float r8 = r11 - r4
            r9 = 1084227584(0x40a00000, float:5.0)
            float r10 = r14 - r9
            float r4 = r4 + r11
            float r9 = r9 + r14
            r1.<init>(r8, r10, r4, r9)
            android.graphics.Paint r4 = r0.fill
            r8 = r19
            r8.drawOval(r1, r4)
            int r6 = r6 + 1
            r1 = r17
            r4 = 1065353216(0x3f800000, float:1.0)
            goto L43
        La4:
            r8 = r19
            r17 = r1
            android.graphics.Paint r1 = r0.stroke
            r4 = 90
            float r4 = (float) r4
            float r4 = r4 * r2
            int r4 = (int) r4
            r6 = 232(0xe8, float:3.25E-43)
            int r4 = android.graphics.Color.argb(r4, r9, r6, r10)
            r1.setColor(r4)
            android.graphics.Paint r1 = r0.stroke
            r4 = 1077936128(0x40400000, float:3.0)
            r1.setStrokeWidth(r4)
            r1 = 1092616192(0x41200000, float:10.0)
            float r1 = r1 * r13
            float r9 = r5 + r1
            r1 = 1114636288(0x42700000, float:60.0)
            float r10 = r12 + r1
            android.graphics.Paint r11 = r0.stroke
            r6 = r19
            r7 = r5
            r8 = r12
            r6.drawLine(r7, r8, r9, r10, r11)
            int r3 = r3 + 1
            r1 = r17
            r4 = 1065353216(0x3f800000, float:1.0)
            goto L1e
        Ld9:
            return
    }

    private final void drawThemeLayers(android.graphics.Canvas r13) {
            r12 = this;
            android.graphics.Bitmap r9 = r12.garment
            android.graphics.Bitmap r10 = r12.neonA
            android.graphics.Bitmap r11 = r12.neonB
            if (r9 == 0) goto L6e
            if (r10 == 0) goto L6e
            if (r11 == 0) goto L6e
            boolean r0 = r9.isRecycled()
            if (r0 != 0) goto L6e
            boolean r0 = r10.isRecycled()
            if (r0 != 0) goto L6e
            boolean r0 = r11.isRecycled()
            if (r0 == 0) goto L1f
            goto L6e
        L1f:
            r12.updateLayerFilters()
            android.graphics.Paint r0 = r12.layerPaint
            android.graphics.ColorMatrixColorFilter r1 = r12.garmentFilter
            android.graphics.ColorFilter r1 = (android.graphics.ColorFilter) r1
            r0.setColorFilter(r1)
            int r2 = r12.cols
            int r3 = r12.rows
            float[] r4 = r12.verts
            r7 = 0
            android.graphics.Paint r8 = r12.layerPaint
            r5 = 0
            r6 = 0
            r0 = r13
            r1 = r9
            r0.drawBitmapMesh(r1, r2, r3, r4, r5, r6, r7, r8)
            android.graphics.Paint r0 = r12.layerPaint
            android.graphics.ColorMatrixColorFilter r1 = r12.neonAFilter
            android.graphics.ColorFilter r1 = (android.graphics.ColorFilter) r1
            r0.setColorFilter(r1)
            int r2 = r12.cols
            int r3 = r12.rows
            float[] r4 = r12.verts
            android.graphics.Paint r8 = r12.layerPaint
            r0 = r13
            r1 = r10
            r0.drawBitmapMesh(r1, r2, r3, r4, r5, r6, r7, r8)
            android.graphics.Paint r0 = r12.layerPaint
            android.graphics.ColorMatrixColorFilter r1 = r12.neonBFilter
            android.graphics.ColorFilter r1 = (android.graphics.ColorFilter) r1
            r0.setColorFilter(r1)
            int r2 = r12.cols
            int r3 = r12.rows
            float[] r4 = r12.verts
            android.graphics.Paint r8 = r12.layerPaint
            r0 = r13
            r1 = r11
            r0.drawBitmapMesh(r1, r2, r3, r4, r5, r6, r7, r8)
            android.graphics.Paint r0 = r12.layerPaint
            r1 = 0
            r0.setColorFilter(r1)
            return
        L6e:
            return
    }

    private final int fromHsv(float r6, float r7, float r8) {
            r5 = this;
            r0 = 1135869952(0x43b40000, float:360.0)
            float r1 = r6 % r0
            float r1 = r1 + r0
            float r1 = r1 % r0
            r0 = 0
            r2 = 1065353216(0x3f800000, float:1.0)
            float r3 = kotlin.ranges.RangesKt.coerceIn(r7, r0, r2)
            float r0 = kotlin.ranges.RangesKt.coerceIn(r8, r0, r2)
            r2 = 3
            float[] r2 = new float[r2]
            r4 = 0
            r2[r4] = r1
            r1 = 1
            r2[r1] = r3
            r1 = 2
            r2[r1] = r0
            int r0 = android.graphics.Color.HSVToColor(r2)
            return r0
    }

    private final float[] fxTargets(com.candy.assistant.Face r7) {
            r6 = this;
            r0 = 6
            float[] r0 = new float[r0]
            int[] r1 = com.candy.assistant.AnimeAvatarView.WhenMappings.$EnumSwitchMapping$0
            int r2 = r7.ordinal()
            r1 = r1[r2]
            r2 = 1
            r3 = 2
            r4 = 0
            r5 = 1065353216(0x3f800000, float:1.0)
            switch(r1) {
                case 1: goto L36;
                case 2: goto L13;
                case 3: goto L13;
                case 4: goto L13;
                case 5: goto L30;
                case 6: goto L2d;
                case 7: goto L2d;
                case 8: goto L13;
                case 9: goto L27;
                case 10: goto L21;
                case 11: goto L1b;
                case 12: goto L13;
                case 13: goto L18;
                case 14: goto L14;
                default: goto L13;
            }
        L13:
            goto L39
        L14:
            r1 = 3
            r0[r1] = r5
            goto L39
        L18:
            r0[r2] = r5
            goto L39
        L1b:
            r1 = 1057803469(0x3f0ccccd, float:0.55)
            r0[r2] = r1
            goto L39
        L21:
            r1 = 1061997773(0x3f4ccccd, float:0.8)
            r0[r3] = r1
            goto L39
        L27:
            r0[r3] = r5
            r1 = 5
            r0[r1] = r5
            goto L39
        L2d:
            r0[r4] = r5
            goto L39
        L30:
            r1 = 1055286886(0x3ee66666, float:0.45)
            r0[r4] = r1
            goto L39
        L36:
            r1 = 4
            r0[r1] = r5
        L39:
            return r0
    }

    private final android.graphics.ColorMatrixColorFilter grayToColor(int r26, int r27) {
            r25 = this;
            int r0 = android.graphics.Color.red(r26)
            int r1 = android.graphics.Color.red(r27)
            float[] r0 = grayToColor$row(r0, r1)
            int r1 = android.graphics.Color.green(r26)
            int r2 = android.graphics.Color.green(r27)
            float[] r1 = grayToColor$row(r1, r2)
            int r2 = android.graphics.Color.blue(r26)
            int r3 = android.graphics.Color.blue(r27)
            float[] r2 = grayToColor$row(r2, r3)
            android.graphics.ColorMatrixColorFilter r3 = new android.graphics.ColorMatrixColorFilter
            android.graphics.ColorMatrix r4 = new android.graphics.ColorMatrix
            r5 = 0
            r6 = r0[r5]
            r7 = 1
            r8 = r0[r7]
            r9 = 2
            r10 = r0[r9]
            r11 = 3
            r12 = r0[r11]
            r13 = 4
            r14 = r0[r13]
            r15 = r1[r5]
            r16 = r1[r7]
            r17 = r1[r9]
            r18 = r1[r11]
            r19 = r1[r13]
            r20 = r2[r5]
            r21 = r2[r7]
            r22 = r2[r9]
            r23 = r2[r11]
            r24 = r2[r13]
            r13 = 20
            float[] r13 = new float[r13]
            r13[r5] = r6
            r13[r7] = r8
            r13[r9] = r10
            r13[r11] = r12
            r5 = 4
            r13[r5] = r14
            r5 = 5
            r13[r5] = r15
            r5 = 6
            r13[r5] = r16
            r5 = 7
            r13[r5] = r17
            r5 = 8
            r13[r5] = r18
            r5 = 9
            r13[r5] = r19
            r5 = 10
            r13[r5] = r20
            r5 = 11
            r13[r5] = r21
            r5 = 12
            r13[r5] = r22
            r5 = 13
            r13[r5] = r23
            r5 = 14
            r13[r5] = r24
            r5 = 15
            r6 = 0
            r13[r5] = r6
            r5 = 16
            r13[r5] = r6
            r5 = 17
            r13[r5] = r6
            r5 = 1065353216(0x3f800000, float:1.0)
            r7 = 18
            r13[r7] = r5
            r5 = 19
            r13[r5] = r6
            r4.<init>(r13)
            r3.<init>(r4)
            return r3
    }

    private static final float[] grayToColor$row(int r4, int r5) {
            int r0 = r5 - r4
            float r0 = (float) r0
            r1 = 1132396544(0x437f0000, float:255.0)
            float r0 = r0 / r1
            float r1 = (float) r4
            r2 = 5
            float[] r2 = new float[r2]
            r3 = 0
            r2[r3] = r0
            r0 = 1
            r3 = 0
            r2[r0] = r3
            r0 = 2
            r2[r0] = r3
            r0 = 3
            r2[r0] = r3
            r0 = 4
            r2[r0] = r1
            return r2
    }

    private final float headWeight(float r4) {
            r3 = this;
            r0 = 1141637120(0x440c0000, float:560.0)
            float r0 = r0 - r4
            r1 = 0
            r2 = 1126170624(0x43200000, float:160.0)
            float r0 = r3.sm(r0, r1, r2)
            return r0
    }

    private final void heart(android.graphics.Canvas r15, float r16, float r17, float r18, float r19, int r20) {
            r14 = this;
            r0 = r14
            r8 = r16
            android.graphics.Path r1 = r0.path
            r1.reset()
            android.graphics.Path r1 = r0.path
            r9 = 1063675494(0x3f666666, float:0.9)
            float r2 = r18 * r9
            float r2 = r17 + r2
            r1.moveTo(r8, r2)
            android.graphics.Path r1 = r0.path
            r10 = 1070386381(0x3fcccccd, float:1.6)
            float r2 = r18 * r10
            float r2 = r8 - r2
            r11 = 1045220557(0x3e4ccccd, float:0.2)
            float r3 = r18 * r11
            float r3 = r17 - r3
            r12 = 1060320051(0x3f333333, float:0.7)
            float r4 = r18 * r12
            float r4 = r8 - r4
            r13 = 1067869798(0x3fa66666, float:1.3)
            float r5 = r18 * r13
            float r5 = r17 - r5
            r6 = 1053609165(0x3ecccccd, float:0.4)
            float r6 = r6 * r18
            float r7 = r17 - r6
            r6 = r16
            r1.cubicTo(r2, r3, r4, r5, r6, r7)
            android.graphics.Path r1 = r0.path
            float r2 = r18 * r12
            float r2 = r2 + r8
            float r3 = r18 * r13
            float r3 = r17 - r3
            float r4 = r18 * r10
            float r4 = r4 + r8
            float r5 = r18 * r11
            float r5 = r17 - r5
            float r6 = r18 * r9
            float r7 = r17 + r6
            r6 = r16
            r1.cubicTo(r2, r3, r4, r5, r6, r7)
            android.graphics.Paint r1 = r0.fill
            r2 = 235(0xeb, float:3.3E-43)
            float r2 = (float) r2
            float r2 = r2 * r19
            int r2 = (int) r2
            r3 = 0
            r4 = 255(0xff, float:3.57E-43)
            int r2 = kotlin.ranges.RangesKt.coerceIn(r2, r3, r4)
            int r3 = android.graphics.Color.red(r20)
            int r4 = android.graphics.Color.green(r20)
            int r5 = android.graphics.Color.blue(r20)
            int r2 = android.graphics.Color.argb(r2, r3, r4, r5)
            r1.setColor(r2)
            android.graphics.Path r1 = r0.path
            android.graphics.Paint r2 = r0.fill
            r3 = r15
            r15.drawPath(r1, r2)
            return
    }

    private final float lerpF(float r2, float r3, float r4) {
            r1 = this;
            float r0 = r3 - r2
            float r0 = r0 * r4
            float r0 = r0 + r2
            return r0
    }

    private final android.graphics.Bitmap load(java.lang.String r8) {
            r7 = this;
            android.content.res.Resources r0 = r7.getResources()
            android.content.Context r1 = r7.getContext()
            java.lang.String r1 = r1.getPackageName()
            java.lang.String r2 = "drawable"
            int r0 = r0.getIdentifier(r8, r2, r1)
            r1 = 0
            if (r0 != 0) goto L16
            return r1
        L16:
            android.content.res.Resources r2 = r7.getResources()     // Catch: java.lang.Throwable -> L2c
            android.graphics.BitmapFactory$Options r3 = new android.graphics.BitmapFactory$Options     // Catch: java.lang.Throwable -> L2c
            r3.<init>()     // Catch: java.lang.Throwable -> L2c
            r4 = r3
            r5 = 0
            r6 = 0
            r4.inScaled = r6     // Catch: java.lang.Throwable -> L2c
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2c
            android.graphics.Bitmap r1 = android.graphics.BitmapFactory.decodeResource(r2, r0, r3)     // Catch: java.lang.Throwable -> L2c
            goto L2e
        L2c:
            r2 = move-exception
        L2e:
            return r1
    }

    private final void loadThemeLayers() {
            r16 = this;
            r0 = r16
            android.graphics.Bitmap r1 = r0.defaultBase
            if (r1 != 0) goto L7
            return
        L7:
            java.lang.String r2 = "avatar_base_clean"
            android.graphics.Bitmap r2 = r0.load(r2)
            java.lang.String r3 = "avatar_garment"
            android.graphics.Bitmap r3 = r0.load(r3)
            java.lang.String r4 = "avatar_neon_a"
            android.graphics.Bitmap r4 = r0.load(r4)
            java.lang.String r5 = "avatar_neon_b"
            android.graphics.Bitmap r5 = r0.load(r5)
            r6 = 4
            android.graphics.Bitmap[] r6 = new android.graphics.Bitmap[r6]
            r7 = 0
            r6[r7] = r2
            r8 = 1
            r6[r8] = r3
            r9 = 2
            r6[r9] = r4
            r9 = 3
            r6[r9] = r5
            java.util.List r6 = kotlin.collections.CollectionsKt.listOf(r6)
            r9 = r6
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            r10 = 0
            boolean r11 = r9 instanceof java.util.Collection
            if (r11 == 0) goto L44
            r11 = r9
            java.util.Collection r11 = (java.util.Collection) r11
            boolean r11 = r11.isEmpty()
            if (r11 == 0) goto L44
            goto L77
        L44:
            java.util.Iterator r11 = r9.iterator()
        L48:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L76
            java.lang.Object r12 = r11.next()
            r13 = r12
            android.graphics.Bitmap r13 = (android.graphics.Bitmap) r13
            r14 = 0
            if (r13 == 0) goto L6f
            int r15 = r13.getWidth()
            int r7 = r1.getWidth()
            if (r15 != r7) goto L6f
            int r7 = r13.getHeight()
            int r15 = r1.getHeight()
            if (r7 == r15) goto L6d
            goto L6f
        L6d:
            r7 = 0
            goto L70
        L6f:
            r7 = r8
        L70:
            if (r7 == 0) goto L74
            r7 = r8
            goto L77
        L74:
            r7 = 0
            goto L48
        L76:
            r7 = 0
        L77:
            if (r7 == 0) goto L98
            r7 = r6
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            r8 = 0
            java.util.Iterator r9 = r7.iterator()
        L81:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L96
            java.lang.Object r10 = r9.next()
            r11 = r10
            android.graphics.Bitmap r11 = (android.graphics.Bitmap) r11
            r12 = 0
            if (r11 == 0) goto L94
            r11.recycle()
        L94:
            goto L81
        L96:
            return
        L98:
            r0.cleanBase = r2
            r0.garment = r3
            r0.neonA = r4
            r0.neonB = r5
            r0.themedReady = r8
            return
    }

    private final float lumOf(int r4) {
            r3 = this;
            int r0 = android.graphics.Color.red(r4)
            float r0 = (float) r0
            r1 = 1050220167(0x3e991687, float:0.299)
            float r0 = r0 * r1
            int r1 = android.graphics.Color.green(r4)
            float r1 = (float) r1
            r2 = 1058424226(0x3f1645a2, float:0.587)
            float r1 = r1 * r2
            float r0 = r0 + r1
            int r1 = android.graphics.Color.blue(r4)
            float r1 = (float) r1
            r2 = 1038710997(0x3de978d5, float:0.114)
            float r1 = r1 * r2
            float r0 = r0 + r1
            r1 = 1132396544(0x437f0000, float:255.0)
            float r0 = r0 / r1
            return r0
    }

    private final float mouthOpenNow() {
            r12 = this;
            com.candy.assistant.VoiceState r0 = r12.voice
            com.candy.assistant.VoiceState r1 = com.candy.assistant.VoiceState.SPEAKING
            r2 = 0
            r3 = 1031127695(0x3d75c28f, float:0.06)
            r4 = 1
            if (r0 == r1) goto L14
            float r0 = r12.lvlSmooth
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L12
            goto L14
        L12:
            r0 = r2
            goto L15
        L14:
            r0 = r4
        L15:
            if (r0 != 0) goto L25
            float[] r1 = r12.cur
            int r2 = r12.MOPEN
            r1 = r1[r2]
            r2 = 1017370378(0x3ca3d70a, float:0.02)
            float r1 = java.lang.Math.min(r1, r2)
            return r1
        L25:
            float[] r1 = r12.cur
            int r5 = r12.MOPEN
            r1 = r1[r5]
            com.candy.assistant.CandyLiveClient$Companion r5 = com.candy.assistant.CandyLiveClient.Companion
            com.candy.assistant.CandyLiveClient r5 = r5.getShared()
            if (r5 == 0) goto L34
            r2 = r4
        L34:
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            if (r2 == 0) goto L44
            float r6 = r12.lvlSmooth
            r7 = 1075000115(0x40133333, float:2.3)
            float r6 = r6 * r7
            float r6 = kotlin.ranges.RangesKt.coerceIn(r6, r5, r4)
            goto L57
        L44:
            float r6 = r12.t
            r7 = 1094713344(0x41400000, float:12.0)
            float r6 = r6 * r7
            double r6 = (double) r6
            double r6 = java.lang.Math.sin(r6)
            float r6 = (float) r6
            r7 = 1050253722(0x3e99999a, float:0.3)
            float r6 = r6 * r7
            r7 = 1051931443(0x3eb33333, float:0.35)
            float r6 = r6 + r7
        L57:
            float r7 = r12.t
            r8 = 1101529088(0x41a80000, float:21.0)
            float r7 = r7 * r8
            double r7 = (double) r7
            double r7 = java.lang.Math.sin(r7)
            float r7 = (float) r7
            r8 = 1056964608(0x3f000000, float:0.5)
            float r7 = r7 * r8
            float r7 = r7 + r8
            r9 = 1052938076(0x3ec28f5c, float:0.38)
            float r7 = r7 * r9
            r9 = 1058977874(0x3f1eb852, float:0.62)
            float r7 = r7 + r9
            float r9 = r12.lvlSmooth
            r10 = 1025758986(0x3d23d70a, float:0.04)
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 <= 0) goto L7b
            r9 = 1046562734(0x3e6147ae, float:0.22)
            goto L7c
        L7b:
            r9 = r5
        L7c:
            float r10 = r6 * r7
            float r10 = java.lang.Math.max(r10, r9)
            float r1 = java.lang.Math.max(r1, r10)
            com.candy.assistant.Face r10 = r12.curFace
            com.candy.assistant.Face r11 = com.candy.assistant.Face.LAUGHING
            if (r10 != r11) goto La6
            float r10 = r12.t
            r11 = 1090519040(0x41000000, float:8.0)
            float r10 = r10 * r11
            double r10 = (double) r10
            double r10 = java.lang.Math.sin(r10)
            float r10 = (float) r10
            float r10 = java.lang.Math.abs(r10)
            r11 = 1057803469(0x3f0ccccd, float:0.55)
            float r10 = r10 * r11
            r11 = 1048576000(0x3e800000, float:0.25)
            float r10 = r10 + r11
            float r1 = java.lang.Math.max(r1, r10)
        La6:
            com.candy.assistant.Face r10 = r12.curFace
            com.candy.assistant.Face r11 = com.candy.assistant.Face.CRYING
            if (r10 != r11) goto Lbb
            float r10 = r12.t
            r11 = 1096810496(0x41600000, float:14.0)
            float r10 = r10 * r11
            double r10 = (double) r10
            double r10 = java.lang.Math.sin(r10)
            float r10 = (float) r10
            float r10 = r10 * r8
            float r10 = r10 + r8
            float r10 = r10 * r3
            float r1 = r1 + r10
        Lbb:
            float r3 = kotlin.ranges.RangesKt.coerceIn(r1, r5, r4)
            return r3
    }

    private final android.graphics.ColorMatrixColorFilter neonFilter(int r5) {
            r4 = this;
            float[] r0 = r4.hsvTmp
            android.graphics.Color.colorToHSV(r5, r0)
            float[] r0 = r4.hsvTmp
            r1 = 0
            r0 = r0[r1]
            float[] r1 = r4.hsvTmp
            r2 = 1
            r1 = r1[r2]
            r2 = 1057803469(0x3f0ccccd, float:0.55)
            float r1 = java.lang.Math.max(r1, r2)
            r2 = 1065353216(0x3f800000, float:1.0)
            int r0 = r4.fromHsv(r0, r1, r2)
            int r1 = android.graphics.Color.red(r0)
            int r1 = neonFilter$hot(r1)
            int r2 = android.graphics.Color.green(r0)
            int r2 = neonFilter$hot(r2)
            int r3 = android.graphics.Color.blue(r0)
            int r3 = neonFilter$hot(r3)
            int r1 = android.graphics.Color.rgb(r1, r2, r3)
            android.graphics.ColorMatrixColorFilter r1 = r4.grayToColor(r0, r1)
            return r1
    }

    private static final int neonFilter$hot(int r2) {
            int r0 = 255 - r2
            float r0 = (float) r0
            r1 = 1062836634(0x3f59999a, float:0.85)
            float r0 = r0 * r1
            int r0 = (int) r0
            int r0 = r0 + r2
            return r0
    }

    private static final kotlin.Unit onDraw$lambda$10(com.candy.assistant.AnimeAvatarView r1, android.graphics.Canvas r2) {
            r1.drawMouth(r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    private static final kotlin.Unit onDraw$lambda$11(com.candy.assistant.AnimeAvatarView r1, android.graphics.Canvas r2) {
            r1.drawTears(r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    private static final kotlin.Unit onDraw$lambda$8(com.candy.assistant.AnimeAvatarView r8, android.graphics.Canvas r9) {
            android.graphics.Bitmap r2 = r8.eyeL
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            float r3 = r8.elx
            float r4 = r8.ely
            float r5 = r8.elh
            float r6 = r8.elAng
            r7 = 1
            r0 = r8
            r1 = r9
            r0.drawEye(r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    private static final kotlin.Unit onDraw$lambda$9(com.candy.assistant.AnimeAvatarView r8, android.graphics.Canvas r9) {
            android.graphics.Bitmap r2 = r8.eyeR
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            float r3 = r8.erx
            float r4 = r8.ery
            float r5 = r8.erh
            float r6 = r8.erAng
            r7 = 0
            r0 = r8
            r1 = r9
            r0.drawEye(r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    private final float[] poseFor(com.candy.assistant.Face r23) {
            r22 = this;
            int[] r0 = com.candy.assistant.AnimeAvatarView.WhenMappings.$EnumSwitchMapping$0
            int r1 = r23.ordinal()
            r0 = r0[r1]
            r1 = 1045220557(0x3e4ccccd, float:0.2)
            r3 = 1028443341(0x3d4ccccd, float:0.05)
            r4 = 15
            r5 = 14
            r6 = 13
            r7 = 12
            r8 = 11
            r9 = 10
            r10 = 9
            r11 = 8
            r12 = 7
            r13 = 6
            r14 = 5
            r15 = 4
            r16 = 3
            r17 = 2
            r18 = 1
            r19 = 0
            r2 = 16
            r20 = 1065353216(0x3f800000, float:1.0)
            r21 = 0
            switch(r0) {
                case 1: goto L3e7;
                case 2: goto L3aa;
                case 3: goto L373;
                case 4: goto L349;
                case 5: goto L314;
                case 6: goto L2df;
                case 7: goto L2ad;
                case 8: goto L277;
                case 9: goto L235;
                case 10: goto L1f9;
                case 11: goto L1ba;
                case 12: goto L181;
                case 13: goto L14a;
                case 14: goto L10f;
                case 15: goto Ld8;
                case 16: goto Lab;
                case 17: goto L71;
                case 18: goto L39;
                default: goto L33;
            }
        L33:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L39:
            float[] r0 = new float[r2]
            r2 = -1110651699(0xffffffffbdcccccd, float:-0.1)
            r0[r19] = r2
            r0[r18] = r2
            r0[r17] = r1
            r1 = 1052938076(0x3ec28f5c, float:0.38)
            r0[r16] = r1
            r0[r15] = r21
            r0[r14] = r20
            r0[r13] = r21
            r1 = 1051931443(0x3eb33333, float:0.35)
            r0[r12] = r1
            r1 = 1017370378(0x3ca3d70a, float:0.02)
            r0[r11] = r1
            r1 = 1063675494(0x3f666666, float:0.9)
            r0[r10] = r1
            r1 = 1041865114(0x3e19999a, float:0.15)
            r0[r9] = r1
            r0[r8] = r1
            r0[r7] = r21
            r1 = 1082130432(0x40800000, float:4.0)
            r0[r6] = r1
            r0[r5] = r1
            r0[r4] = r21
            goto L41e
        L71:
            float[] r0 = new float[r2]
            r1 = 1041865114(0x3e19999a, float:0.15)
            r0[r19] = r1
            r0[r18] = r1
            r1 = 1051931443(0x3eb33333, float:0.35)
            r0[r17] = r1
            r1 = 1063004406(0x3f5c28f6, float:0.86)
            r0[r16] = r1
            r0[r15] = r21
            r1 = 1073741824(0x40000000, float:2.0)
            r0[r14] = r1
            r0[r13] = r21
            r0[r12] = r3
            r0[r11] = r3
            r1 = 1065772646(0x3f866666, float:1.05)
            r0[r10] = r1
            r1 = 1060320051(0x3f333333, float:0.7)
            r0[r9] = r1
            r1 = 1046562734(0x3e6147ae, float:0.22)
            r0[r8] = r1
            r0[r7] = r21
            r1 = 1077936128(0x40400000, float:3.0)
            r0[r6] = r1
            r0[r5] = r21
            r0[r4] = r21
            goto L41e
        Lab:
            float[] r0 = new float[r2]
            r1 = 1036831949(0x3dcccccd, float:0.1)
            r0[r19] = r1
            r0[r18] = r1
            r0[r17] = r21
            r0[r16] = r20
            r0[r15] = r21
            r0[r14] = r21
            r0[r13] = r21
            r0[r12] = r21
            r0[r11] = r21
            r0[r10] = r20
            r1 = 1053609165(0x3ecccccd, float:0.4)
            r0[r9] = r1
            r1 = 1039516303(0x3df5c28f, float:0.12)
            r0[r8] = r1
            r0[r7] = r21
            r0[r6] = r21
            r0[r5] = r21
            r0[r4] = r21
            goto L41e
        Ld8:
            float[] r0 = new float[r2]
            r1 = 1048576000(0x3e800000, float:0.25)
            r0[r19] = r1
            r0[r18] = r1
            r0[r17] = r3
            r1 = 1066024305(0x3f8a3d71, float:1.08)
            r0[r16] = r1
            r0[r15] = r21
            r0[r14] = r21
            r0[r13] = r21
            r0[r12] = r21
            r1 = 1017370378(0x3ca3d70a, float:0.02)
            r0[r11] = r1
            r1 = 1064514355(0x3f733333, float:0.95)
            r0[r10] = r1
            r1 = 1051931443(0x3eb33333, float:0.35)
            r0[r9] = r1
            r1 = 1036831949(0x3dcccccd, float:0.1)
            r0[r8] = r1
            r0[r7] = r21
            r1 = -1069547520(0xffffffffc0400000, float:-3.0)
            r0[r6] = r1
            r0[r5] = r21
            r0[r4] = r21
            goto L41e
        L10f:
            float[] r0 = new float[r2]
            r1 = -1119040307(0xffffffffbd4ccccd, float:-0.05)
            r0[r19] = r1
            r1 = 1057803469(0x3f0ccccd, float:0.55)
            r0[r18] = r1
            r0[r17] = r21
            r1 = 1063675494(0x3f666666, float:0.9)
            r0[r16] = r1
            r0[r15] = r21
            r0[r14] = r21
            r1 = 1061997773(0x3f4ccccd, float:0.8)
            r0[r13] = r1
            r1 = -1088002458(0xffffffffbf266666, float:-0.65)
            r0[r12] = r1
            r1 = 1022739087(0x3cf5c28f, float:0.03)
            r0[r11] = r1
            r1 = 1061997773(0x3f4ccccd, float:0.8)
            r0[r10] = r1
            r0[r9] = r3
            r0[r8] = r21
            r0[r7] = r21
            r1 = 1084227584(0x40a00000, float:5.0)
            r0[r6] = r1
            r0[r5] = r21
            r0[r4] = r21
            goto L41e
        L14a:
            float[] r0 = new float[r2]
            r0[r19] = r1
            r0[r18] = r1
            r1 = 1050253722(0x3e99999a, float:0.3)
            r0[r17] = r1
            r1 = 1063339950(0x3f6147ae, float:0.88)
            r0[r16] = r1
            r0[r15] = r21
            r1 = 1073741824(0x40000000, float:2.0)
            r0[r14] = r1
            r0[r13] = r21
            r1 = 1034147594(0x3da3d70a, float:0.08)
            r0[r12] = r1
            r0[r11] = r3
            r0[r10] = r20
            r1 = 1060320051(0x3f333333, float:0.7)
            r0[r9] = r1
            r1 = 1051931443(0x3eb33333, float:0.35)
            r0[r8] = r1
            r0[r7] = r21
            r1 = 1084227584(0x40a00000, float:5.0)
            r0[r6] = r1
            r0[r5] = r21
            r0[r4] = r21
            goto L41e
        L181:
            float[] r0 = new float[r2]
            r0[r19] = r3
            r0[r18] = r3
            r1 = 1061158912(0x3f400000, float:0.75)
            r0[r17] = r1
            r1 = 1063675494(0x3f666666, float:0.9)
            r0[r16] = r1
            r0[r15] = r21
            r1 = 1077936128(0x40400000, float:3.0)
            r0[r14] = r1
            r0[r13] = r21
            r1 = 1036831949(0x3dcccccd, float:0.1)
            r0[r12] = r1
            r1 = 1022739087(0x3cf5c28f, float:0.03)
            r0[r11] = r1
            r1 = 1064514355(0x3f733333, float:0.95)
            r0[r10] = r1
            r1 = 1039516303(0x3df5c28f, float:0.12)
            r0[r9] = r1
            r0[r8] = r3
            r0[r7] = r3
            r1 = 1082130432(0x40800000, float:4.0)
            r0[r6] = r1
            r0[r5] = r20
            r0[r4] = r21
            goto L41e
        L1ba:
            float[] r0 = new float[r2]
            r1 = 1036831949(0x3dcccccd, float:0.1)
            r0[r19] = r1
            r0[r18] = r1
            r1 = 1051931443(0x3eb33333, float:0.35)
            r0[r17] = r1
            r1 = 1061997773(0x3f4ccccd, float:0.8)
            r0[r16] = r1
            r0[r15] = r21
            r0[r14] = r20
            r1 = -1089680179(0xffffffffbf0ccccd, float:-0.55)
            r0[r13] = r1
            r1 = 1059481190(0x3f266666, float:0.65)
            r0[r12] = r1
            r1 = 1022739087(0x3cf5c28f, float:0.03)
            r0[r11] = r1
            r1 = 1062836634(0x3f59999a, float:0.85)
            r0[r10] = r1
            r1 = 1056964608(0x3f000000, float:0.5)
            r0[r9] = r1
            r0[r8] = r20
            r0[r7] = r21
            r1 = 1084227584(0x40a00000, float:5.0)
            r0[r6] = r1
            r1 = 1077936128(0x40400000, float:3.0)
            r0[r5] = r1
            r0[r4] = r21
            goto L41e
        L1f9:
            float[] r0 = new float[r2]
            r1 = 1041865114(0x3e19999a, float:0.15)
            r0[r19] = r1
            r1 = 1061158912(0x3f400000, float:0.75)
            r0[r18] = r1
            r0[r17] = r21
            r1 = 1066192077(0x3f8ccccd, float:1.1)
            r0[r16] = r1
            r0[r15] = r21
            r0[r14] = r21
            r1 = 1051931443(0x3eb33333, float:0.35)
            r0[r13] = r1
            r1 = -1110651699(0xffffffffbdcccccd, float:-0.1)
            r0[r12] = r1
            r1 = 1031127695(0x3d75c28f, float:0.06)
            r0[r11] = r1
            r1 = 1062836634(0x3f59999a, float:0.85)
            r0[r10] = r1
            r1 = 1048576000(0x3e800000, float:0.25)
            r0[r9] = r1
            r0[r8] = r3
            r0[r7] = r21
            r1 = -1061158912(0xffffffffc0c00000, float:-6.0)
            r0[r6] = r1
            r0[r5] = r21
            r0[r4] = r21
            goto L41e
        L235:
            float[] r0 = new float[r2]
            r1 = 1055286886(0x3ee66666, float:0.45)
            r0[r19] = r1
            r1 = -1095552205(0xffffffffbeb33333, float:-0.35)
            r0[r18] = r1
            r1 = 1050253722(0x3e99999a, float:0.3)
            r0[r17] = r1
            r1 = 1064514355(0x3f733333, float:0.95)
            r0[r16] = r1
            r0[r15] = r21
            r1 = 1077936128(0x40400000, float:3.0)
            r0[r14] = r1
            r1 = 1056964608(0x3f000000, float:0.5)
            r0[r13] = r1
            r1 = 1036831949(0x3dcccccd, float:0.1)
            r0[r12] = r1
            r1 = 1034147594(0x3da3d70a, float:0.08)
            r0[r11] = r1
            r1 = 1061997773(0x3f4ccccd, float:0.8)
            r0[r10] = r1
            r1 = -1105618534(0xffffffffbe19999a, float:-0.15)
            r0[r9] = r1
            r0[r8] = r21
            r0[r7] = r21
            r1 = 1086324736(0x40c00000, float:6.0)
            r0[r6] = r1
            r0[r5] = r21
            r0[r4] = r21
            goto L41e
        L277:
            float[] r0 = new float[r2]
            r0[r19] = r20
            r0[r18] = r20
            r1 = 1036831949(0x3dcccccd, float:0.1)
            r0[r17] = r1
            r1 = 1067869798(0x3fa66666, float:1.3)
            r0[r16] = r1
            r0[r15] = r21
            r0[r14] = r21
            r0[r13] = r21
            r0[r12] = r21
            r1 = 1062836634(0x3f59999a, float:0.85)
            r0[r11] = r1
            r1 = 1061158912(0x3f400000, float:0.75)
            r0[r10] = r1
            r0[r9] = r21
            r1 = 1036831949(0x3dcccccd, float:0.1)
            r0[r8] = r1
            r0[r7] = r21
            r1 = -1073741824(0xffffffffc0000000, float:-2.0)
            r0[r6] = r1
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0[r5] = r1
            r0[r4] = r21
            goto L41e
        L2ad:
            float[] r0 = new float[r2]
            r1 = 1050253722(0x3e99999a, float:0.3)
            r0[r19] = r1
            r0[r18] = r1
            r0[r17] = r21
            r0[r16] = r20
            r0[r15] = r20
            r0[r14] = r21
            r0[r13] = r21
            r0[r12] = r21
            r1 = 1058642330(0x3f19999a, float:0.6)
            r0[r11] = r1
            r1 = 1067030938(0x3f99999a, float:1.2)
            r0[r10] = r1
            r0[r9] = r20
            r1 = 1053609165(0x3ecccccd, float:0.4)
            r0[r8] = r1
            r0[r7] = r21
            r1 = -1069547520(0xffffffffc0400000, float:-3.0)
            r0[r6] = r1
            r0[r5] = r21
            r0[r4] = r21
            goto L41e
        L2df:
            float[] r0 = new float[r2]
            r1 = 1057803469(0x3f0ccccd, float:0.55)
            r0[r19] = r1
            r0[r18] = r1
            r0[r17] = r21
            r1 = 1066863165(0x3f970a3d, float:1.18)
            r0[r16] = r1
            r0[r15] = r21
            r0[r14] = r21
            r0[r13] = r21
            r1 = -1110651699(0xffffffffbdcccccd, float:-0.1)
            r0[r12] = r1
            r1 = 1056964608(0x3f000000, float:0.5)
            r0[r11] = r1
            r1 = 1066611507(0x3f933333, float:1.15)
            r0[r10] = r1
            r0[r9] = r20
            r1 = 1051931443(0x3eb33333, float:0.35)
            r0[r8] = r1
            r0[r7] = r21
            r0[r6] = r21
            r0[r5] = r21
            r0[r4] = r21
            goto L41e
        L314:
            float[] r0 = new float[r2]
            r0[r19] = r1
            r0[r18] = r1
            r0[r17] = r21
            r1 = 1064011039(0x3f6b851f, float:0.92)
            r0[r16] = r1
            r0[r15] = r21
            r0[r14] = r21
            r0[r13] = r21
            r0[r12] = r21
            r1 = 1039516303(0x3df5c28f, float:0.12)
            r0[r11] = r1
            r1 = 1065772646(0x3f866666, float:1.05)
            r0[r10] = r1
            r1 = 1062836634(0x3f59999a, float:0.85)
            r0[r9] = r1
            r1 = 1050253722(0x3e99999a, float:0.3)
            r0[r8] = r1
            r0[r7] = r21
            r1 = 1075838976(0x40200000, float:2.5)
            r0[r6] = r1
            r0[r5] = r21
            r0[r4] = r21
            goto L41e
        L349:
            float[] r0 = new float[r2]
            r0[r19] = r3
            r0[r18] = r3
            r0[r17] = r21
            r0[r16] = r20
            r0[r15] = r21
            r0[r14] = r21
            r0[r13] = r21
            r0[r12] = r21
            r0[r11] = r21
            r0[r10] = r20
            r1 = 1050253722(0x3e99999a, float:0.3)
            r0[r9] = r1
            r1 = 1039516303(0x3df5c28f, float:0.12)
            r0[r8] = r1
            r0[r7] = r21
            r0[r6] = r21
            r0[r5] = r21
            r0[r4] = r21
            goto L41e
        L373:
            float[] r0 = new float[r2]
            r0[r19] = r21
            r0[r18] = r21
            r0[r17] = r20
            r2 = 1058642330(0x3f19999a, float:0.6)
            r0[r16] = r2
            r0[r15] = r21
            r2 = 1086324736(0x40c00000, float:6.0)
            r0[r14] = r2
            r0[r13] = r21
            r2 = 1056964608(0x3f000000, float:0.5)
            r0[r12] = r2
            r2 = 1043878380(0x3e3851ec, float:0.18)
            r0[r11] = r2
            r2 = 1064514355(0x3f733333, float:0.95)
            r0[r10] = r2
            r2 = -1082969293(0xffffffffbf733333, float:-0.95)
            r0[r9] = r2
            r0[r8] = r1
            r0[r7] = r20
            r1 = 1073741824(0x40000000, float:2.0)
            r0[r6] = r1
            r1 = 1084227584(0x40a00000, float:5.0)
            r0[r5] = r1
            r0[r4] = r21
            goto L41e
        L3aa:
            float[] r0 = new float[r2]
            r0[r19] = r3
            r0[r18] = r3
            r1 = 1063675494(0x3f666666, float:0.9)
            r0[r17] = r1
            r1 = 1061997773(0x3f4ccccd, float:0.8)
            r0[r16] = r1
            r0[r15] = r21
            r1 = 1084227584(0x40a00000, float:5.0)
            r0[r14] = r1
            r0[r13] = r21
            r1 = 1055286886(0x3ee66666, float:0.45)
            r0[r12] = r1
            r1 = 1022739087(0x3cf5c28f, float:0.03)
            r0[r11] = r1
            r1 = 1063675494(0x3f666666, float:0.9)
            r0[r10] = r1
            r1 = -1086324736(0xffffffffbf400000, float:-0.75)
            r0[r9] = r1
            r0[r8] = r21
            r1 = 1041865114(0x3e19999a, float:0.15)
            r0[r7] = r1
            r1 = 1077936128(0x40400000, float:3.0)
            r0[r6] = r1
            r1 = 1082130432(0x40800000, float:4.0)
            r0[r5] = r1
            r0[r4] = r21
            goto L41e
        L3e7:
            float[] r0 = new float[r2]
            r2 = -1097229926(0xffffffffbe99999a, float:-0.3)
            r0[r19] = r2
            r0[r18] = r2
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0[r17] = r2
            r2 = 1061997773(0x3f4ccccd, float:0.8)
            r0[r16] = r2
            r0[r15] = r21
            r2 = -1059061760(0xffffffffc0e00000, float:-7.0)
            r0[r14] = r2
            r0[r13] = r21
            r0[r12] = r21
            r2 = 1036831949(0x3dcccccd, float:0.1)
            r0[r11] = r2
            r2 = 1064514355(0x3f733333, float:0.95)
            r0[r10] = r2
            r2 = -1088002458(0xffffffffbf266666, float:-0.65)
            r0[r9] = r2
            r0[r8] = r1
            r0[r7] = r21
            r1 = -1073741824(0xffffffffc0000000, float:-2.0)
            r0[r6] = r1
            r0[r5] = r20
            r0[r4] = r20
        L41e:
            return r0
    }

    private final com.candy.assistant.Face resolveFace() {
            r6 = this;
            long r0 = android.os.SystemClock.uptimeMillis()
            com.candy.assistant.Face r2 = r6.previewFace
            if (r2 == 0) goto L14
            long r2 = r6.previewUntil
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 >= 0) goto L14
            com.candy.assistant.Face r2 = r6.previewFace
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            return r2
        L14:
            long r2 = r6.userUntil
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r3 = 0
            if (r2 >= 0) goto L1e
            com.candy.assistant.Face r2 = r6.userFace
            goto L1f
        L1e:
            r2 = r3
        L1f:
            long r4 = r6.candyUntil
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 >= 0) goto L27
            com.candy.assistant.Face r3 = r6.candyFace
        L27:
            com.candy.assistant.VoiceState r4 = r6.voice
            int[] r5 = com.candy.assistant.AnimeAvatarView.WhenMappings.$EnumSwitchMapping$1
            int r4 = r4.ordinal()
            r4 = r5[r4]
            switch(r4) {
                case 1: goto L47;
                case 2: goto L44;
                case 3: goto L3d;
                case 4: goto L3a;
                default: goto L34;
            }
        L34:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L3a:
            com.candy.assistant.Face r4 = com.candy.assistant.Face.LISTENING
            goto L4d
        L3d:
            if (r2 != 0) goto L42
            com.candy.assistant.Face r4 = com.candy.assistant.Face.LISTENING
            goto L4d
        L42:
            r4 = r2
            goto L4d
        L44:
            com.candy.assistant.Face r4 = com.candy.assistant.Face.THINKING
            goto L4d
        L47:
            if (r3 != 0) goto L4c
            com.candy.assistant.Face r4 = com.candy.assistant.Face.SPEAKING
            goto L4d
        L4c:
            r4 = r3
        L4d:
            return r4
    }

    private final float seamAt(float r7) {
            r6 = this;
            float[] r0 = r6.seamXs
            r1 = 0
            r0 = r0[r1]
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 > 0) goto Le
            float[] r0 = r6.seamYs
            r0 = r0[r1]
            return r0
        Le:
            r0 = 1
            float[] r1 = r6.seamXs
            int r1 = r1.length
        L12:
            if (r0 >= r1) goto L47
            float[] r2 = r6.seamXs
            r2 = r2[r0]
            int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r2 > 0) goto L44
            float[] r1 = r6.seamXs
            int r2 = r0 + (-1)
            r1 = r1[r2]
            float r1 = r7 - r1
            float[] r2 = r6.seamXs
            r2 = r2[r0]
            float[] r3 = r6.seamXs
            int r4 = r0 + (-1)
            r3 = r3[r4]
            float r2 = r2 - r3
            float r1 = r1 / r2
            float[] r2 = r6.seamYs
            int r3 = r0 + (-1)
            r2 = r2[r3]
            float[] r3 = r6.seamYs
            r3 = r3[r0]
            float[] r4 = r6.seamYs
            int r5 = r0 + (-1)
            r4 = r4[r5]
            float r3 = r3 - r4
            float r3 = r3 * r1
            float r2 = r2 + r3
            return r2
        L44:
            int r0 = r0 + 1
            goto L12
        L47:
            float[] r0 = r6.seamYs
            float[] r1 = r6.seamYs
            int r1 = r1.length
            int r1 = r1 + (-1)
            r0 = r0[r1]
            return r0
    }

    private final float sm(float r5, float r6, float r7) {
            r4 = this;
            float r0 = r5 - r6
            float r1 = r7 - r6
            float r0 = r0 / r1
            r1 = 0
            r2 = 1065353216(0x3f800000, float:1.0)
            float r0 = kotlin.ranges.RangesKt.coerceIn(r0, r1, r2)
            float r1 = r0 * r0
            r2 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 * r0
            r3 = 1077936128(0x40400000, float:3.0)
            float r3 = r3 - r2
            float r1 = r1 * r3
            return r1
    }

    private final void star(android.graphics.Canvas r6, float r7, float r8, float r9, float r10, int r11) {
            r5 = this;
            android.graphics.Path r0 = r5.path
            r0.reset()
            android.graphics.Path r0 = r5.path
            float r1 = r8 - r9
            r0.moveTo(r7, r1)
            android.graphics.Path r0 = r5.path
            r1 = 1039516303(0x3df5c28f, float:0.12)
            float r2 = r9 * r1
            float r2 = r2 + r7
            float r3 = r9 * r1
            float r3 = r8 - r3
            float r4 = r7 + r9
            r0.quadTo(r2, r3, r4, r8)
            android.graphics.Path r0 = r5.path
            float r2 = r9 * r1
            float r2 = r2 + r7
            float r3 = r9 * r1
            float r3 = r3 + r8
            float r4 = r8 + r9
            r0.quadTo(r2, r3, r7, r4)
            android.graphics.Path r0 = r5.path
            float r2 = r9 * r1
            float r2 = r7 - r2
            float r3 = r9 * r1
            float r3 = r3 + r8
            float r4 = r7 - r9
            r0.quadTo(r2, r3, r4, r8)
            android.graphics.Path r0 = r5.path
            float r2 = r9 * r1
            float r2 = r7 - r2
            float r1 = r1 * r9
            float r1 = r8 - r1
            float r3 = r8 - r9
            r0.quadTo(r2, r1, r7, r3)
            android.graphics.Paint r0 = r5.fill
            r1 = 230(0xe6, float:3.22E-43)
            float r1 = (float) r1
            float r1 = r1 * r10
            int r1 = (int) r1
            r2 = 0
            r3 = 255(0xff, float:3.57E-43)
            int r1 = kotlin.ranges.RangesKt.coerceIn(r1, r2, r3)
            int r2 = android.graphics.Color.red(r11)
            int r3 = android.graphics.Color.green(r11)
            int r4 = android.graphics.Color.blue(r11)
            int r1 = android.graphics.Color.argb(r1, r2, r3, r4)
            r0.setColor(r1)
            android.graphics.Path r0 = r5.path
            android.graphics.Paint r1 = r5.fill
            r6.drawPath(r0, r1)
            return
    }

    private final void update(float r18) {
            r17 = this;
            r0 = r17
            float r1 = r0.t
            float r1 = r1 + r18
            r0.t = r1
            com.candy.assistant.Face r1 = r17.resolveFace()
            r0.curFace = r1
            float[] r2 = r0.poseFor(r1)
            r3 = 0
        L13:
            r4 = 16
            r5 = 1087373312(0x40d00000, float:6.5)
            r6 = 1065353216(0x3f800000, float:1.0)
            if (r3 >= r4) goto L42
            int r4 = r0.MOPEN
            if (r3 == r4) goto L23
            int r4 = r0.MWIDE
            if (r3 != r4) goto L25
        L23:
            r5 = 1098907648(0x41800000, float:16.0)
        L25:
            r4 = r5
            float[] r5 = r0.cur
            r7 = r5[r3]
            r8 = r2[r3]
            float[] r9 = r0.cur
            r9 = r9[r3]
            float r8 = r8 - r9
            float r9 = -r4
            float r9 = r9 * r18
            double r9 = (double) r9
            double r9 = java.lang.Math.exp(r9)
            float r9 = (float) r9
            float r6 = r6 - r9
            float r8 = r8 * r6
            float r7 = r7 + r8
            r5[r3] = r7
            int r3 = r3 + 1
            goto L13
        L42:
            float[] r3 = r0.fxTargets(r1)
            r4 = 0
        L47:
            r7 = 6
            if (r4 >= r7) goto L68
            float[] r7 = r0.fx
            r8 = r7[r4]
            r9 = r3[r4]
            float[] r10 = r0.fx
            r10 = r10[r4]
            float r9 = r9 - r10
            r10 = -1063256064(0xffffffffc0a00000, float:-5.0)
            float r10 = r10 * r18
            double r10 = (double) r10
            double r10 = java.lang.Math.exp(r10)
            float r10 = (float) r10
            float r10 = r6 - r10
            float r9 = r9 * r10
            float r8 = r8 + r9
            r7[r4] = r8
            int r4 = r4 + 1
            goto L47
        L68:
            com.candy.assistant.CandyLiveClient$Companion r4 = com.candy.assistant.CandyLiveClient.Companion
            com.candy.assistant.CandyLiveClient r4 = r4.getShared()
            r7 = 0
            if (r4 == 0) goto L76
            float r8 = r4.speechLevel()
            goto L77
        L76:
            r8 = r7
        L77:
            float r9 = r0.lvlSmooth
            float r10 = r0.lvlSmooth
            float r10 = r8 - r10
            r11 = -1045430272(0xffffffffc1b00000, float:-22.0)
            float r11 = r11 * r18
            double r11 = (double) r11
            double r11 = java.lang.Math.exp(r11)
            float r11 = (float) r11
            float r11 = r6 - r11
            float r10 = r10 * r11
            float r9 = r9 + r10
            r0.lvlSmooth = r9
            float r9 = r0.blinkT
            int r9 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r9 >= 0) goto Laf
            float r9 = r0.t
            float r10 = r0.nextBlink
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 < 0) goto Laf
            r0.blinkT = r7
            com.candy.assistant.Face r9 = com.candy.assistant.Face.REASSURING
            if (r1 == r9) goto Lac
            com.candy.assistant.Face r9 = com.candy.assistant.Face.CARING
            if (r1 == r9) goto Lac
            com.candy.assistant.Face r9 = com.candy.assistant.Face.SLEEPY
            if (r1 != r9) goto Laa
            goto Lac
        Laa:
            r9 = 0
            goto Lad
        Lac:
            r9 = 1
        Lad:
            r0.blinkSlow = r9
        Laf:
            float r9 = r0.blinkT
            int r7 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            r9 = 1072064102(0x3fe66666, float:1.8)
            if (r7 < 0) goto L108
            float r7 = r0.blinkT
            float r7 = r7 + r18
            r0.blinkT = r7
            boolean r7 = r0.blinkSlow
            if (r7 == 0) goto Lc6
            r7 = 1055622431(0x3eeb851f, float:0.46)
            goto Lc9
        Lc6:
            r7 = 1043207291(0x3e2e147b, float:0.17)
        Lc9:
            float r10 = r0.blinkT
            float r10 = r10 / r7
            int r11 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r11 < 0) goto Lf9
            r11 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.blinkT = r11
            r0.blinkF = r6
            float r11 = r0.t
            double r12 = java.lang.Math.random()
            r14 = 4597094355634707497(0x3fcc28f5c28f5c29, double:0.22)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 >= 0) goto Le9
            r12 = 1045220557(0x3e4ccccd, float:0.2)
            goto Lf5
        Le9:
            double r12 = java.lang.Math.random()
            r14 = 4613037098315599053(0x4004cccccccccccd, double:2.6)
            double r12 = r12 * r14
            float r12 = (float) r12
            float r12 = r12 + r9
        Lf5:
            float r11 = r11 + r12
            r0.nextBlink = r11
            goto L10a
        Lf9:
            r11 = 1078530011(0x40490fdb, float:3.1415927)
            float r11 = r11 * r10
            double r11 = (double) r11
            double r11 = java.lang.Math.sin(r11)
            float r11 = (float) r11
            float r11 = r6 - r11
            r0.blinkF = r11
            goto L10a
        L108:
            r0.blinkF = r6
        L10a:
            float[] r7 = r0.cur
            int r10 = r0.HTILT
            r7 = r7[r10]
            float r10 = r0.t
            r11 = 1057803469(0x3f0ccccd, float:0.55)
            float r10 = r10 * r11
            double r10 = (double) r10
            double r10 = java.lang.Math.sin(r10)
            float r10 = (float) r10
            r11 = 1068708659(0x3fb33333, float:1.4)
            float r10 = r10 * r11
            float r7 = r7 + r10
            float r10 = r0.t
            r11 = 1064178811(0x3f6e147b, float:0.93)
            float r10 = r10 * r11
            float r10 = r10 + r6
            double r10 = (double) r10
            double r10 = java.lang.Math.sin(r10)
            float r6 = (float) r10
            r10 = 1061997773(0x3f4ccccd, float:0.8)
            float r6 = r6 * r10
            float r7 = r7 + r6
            float r6 = r0.t
            r10 = 1053609165(0x3ecccccd, float:0.4)
            float r6 = r6 * r10
            double r11 = (double) r6
            double r11 = java.lang.Math.sin(r11)
            float r6 = (float) r11
            r11 = 1075838976(0x40200000, float:2.5)
            float r6 = r6 * r11
            float r12 = r0.t
            r13 = 1069547520(0x3fc00000, float:1.5)
            float r12 = r12 * r13
            double r14 = (double) r12
            double r14 = java.lang.Math.sin(r14)
            float r12 = (float) r14
            float r12 = r12 * r9
            float[] r9 = r0.cur
            int r14 = r0.HDOWN
            r9 = r9[r14]
            r14 = 1067030938(0x3f99999a, float:1.2)
            float r9 = r9 * r14
            float r12 = r12 + r9
            int[] r9 = com.candy.assistant.AnimeAvatarView.WhenMappings.$EnumSwitchMapping$0
            int r15 = r1.ordinal()
            r9 = r9[r15]
            r15 = 1078355558(0x40466666, float:3.1)
            r16 = 1063675494(0x3f666666, float:0.9)
            switch(r9) {
                case 1: goto L1d3;
                case 3: goto L1c4;
                case 6: goto L1a1;
                case 7: goto L1a1;
                case 15: goto L18f;
                case 16: goto L17c;
                case 17: goto L18f;
                case 18: goto L16c;
                default: goto L16a;
            }
        L16a:
            goto L202
        L16c:
            float r5 = r0.t
            r9 = 1060320051(0x3f333333, float:0.7)
            float r5 = r5 * r9
            double r10 = (double) r5
            double r10 = java.lang.Math.sin(r10)
            float r5 = (float) r10
            float r5 = r5 * r13
            float r12 = r12 + r5
            goto L202
        L17c:
            float r5 = r0.t
            float r5 = r5 * r15
            double r10 = (double) r5
            double r10 = java.lang.Math.sin(r10)
            float r5 = (float) r10
            float r5 = r5 * r14
            float r10 = r0.lvlSmooth
            r9 = 1053609165(0x3ecccccd, float:0.4)
            float r10 = r10 + r9
            float r5 = r5 * r10
            float r7 = r7 + r5
            goto L202
        L18f:
            float r5 = r0.t
            r10 = 1074161254(0x40066666, float:2.1)
            float r5 = r5 * r10
            double r10 = (double) r5
            double r10 = java.lang.Math.sin(r10)
            float r5 = (float) r10
            r10 = 1070386381(0x3fcccccd, float:1.6)
            float r5 = r5 * r10
            float r7 = r7 + r5
            goto L202
        L1a1:
            float r5 = r0.t
            r10 = 1091567616(0x41100000, float:9.0)
            float r5 = r5 * r10
            double r10 = (double) r5
            double r10 = java.lang.Math.sin(r10)
            float r5 = (float) r10
            float r5 = java.lang.Math.abs(r5)
            r10 = 1084227584(0x40a00000, float:5.0)
            float r5 = r5 * r10
            float r12 = r12 - r5
            float r5 = r0.t
            r10 = 1083179008(0x40900000, float:4.5)
            float r5 = r5 * r10
            double r10 = (double) r5
            double r10 = java.lang.Math.sin(r10)
            float r5 = (float) r10
            r10 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 * r10
            float r7 = r7 + r5
            goto L202
        L1c4:
            float r5 = r0.t
            r10 = 1108869120(0x42180000, float:38.0)
            float r5 = r5 * r10
            double r10 = (double) r5
            double r10 = java.lang.Math.sin(r10)
            float r5 = (float) r10
            float r5 = r5 * r16
            float r6 = r6 + r5
            goto L202
        L1d3:
            float r10 = r0.t
            r13 = 1102053376(0x41b00000, float:22.0)
            float r10 = r10 * r13
            double r13 = (double) r10
            double r13 = java.lang.Math.sin(r13)
            float r10 = (float) r13
            r13 = 1074580685(0x400ccccd, float:2.2)
            float r10 = r10 * r13
            float r6 = r6 + r10
            float r10 = r0.t
            r13 = 1096810496(0x41600000, float:14.0)
            float r10 = r10 * r13
            double r13 = (double) r10
            double r13 = java.lang.Math.sin(r13)
            float r10 = (float) r13
            r13 = 1075419546(0x4019999a, float:2.4)
            float r10 = r10 * r13
            float r7 = r7 + r10
            float r10 = r0.t
            float r10 = r10 * r5
            double r13 = (double) r10
            double r13 = java.lang.Math.sin(r13)
            float r5 = (float) r13
            float r5 = java.lang.Math.abs(r5)
            float r5 = r5 * r11
            float r12 = r12 + r5
        L202:
            com.candy.assistant.VoiceState r5 = r0.voice
            com.candy.assistant.VoiceState r10 = com.candy.assistant.VoiceState.SPEAKING
            if (r5 != r10) goto L21f
            com.candy.assistant.Face r5 = com.candy.assistant.Face.SPEAKING
            if (r1 == r5) goto L21f
            float r5 = r0.t
            float r5 = r5 * r15
            double r10 = (double) r5
            double r10 = java.lang.Math.sin(r10)
            float r5 = (float) r10
            float r5 = r5 * r16
            float r10 = r0.lvlSmooth
            r9 = 1053609165(0x3ecccccd, float:0.4)
            float r10 = r10 + r9
            float r5 = r5 * r10
            float r7 = r7 + r5
        L21f:
            r0.headRot = r7
            r0.headTx = r6
            r0.headTy = r12
            return
    }

    private final void updateLayerFilters() {
            r10 = this;
            com.candy.assistant.CandyTheme r0 = r10.theme
            int r1 = r0.getBgTop()
            int r2 = r1 * 31
            int r3 = r0.getBgBottom()
            int r2 = r2 + r3
            int r1 = r2 * 31
            int r3 = r0.getAccent()
            int r1 = r1 + r3
            int r2 = r1 * 31
            int r3 = r0.getAccent3()
            int r2 = r2 + r3
            int r1 = r2 * 31
            int r3 = r0.getAccentSoft()
            int r1 = r1 + r3
            boolean r2 = r10.layerKeyValid
            if (r2 == 0) goto L2b
            int r2 = r10.layerKey
            if (r1 != r2) goto L2b
            return
        L2b:
            r10.layerKey = r1
            r2 = 1
            r10.layerKeyValid = r2
            int r3 = r0.getBgTop()
            float r3 = r10.lumOf(r3)
            int r4 = r0.getBgBottom()
            float r4 = r10.lumOf(r4)
            float r3 = r3 + r4
            r4 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r4
            r4 = 1041194025(0x3e0f5c29, float:0.14)
            r5 = 1048911544(0x3e851eb8, float:0.26)
            float r4 = r10.sm(r3, r4, r5)
            r5 = 1065353216(0x3f800000, float:1.0)
            float r5 = r5 - r4
            int r4 = r0.getAccentSoft()
            float[] r6 = r10.hsvTmp
            android.graphics.Color.colorToHSV(r4, r6)
            float[] r4 = r10.hsvTmp
            r4 = r4[r2]
            r6 = 1045220557(0x3e4ccccd, float:0.2)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 >= 0) goto L6e
            int r4 = r0.getAccent()
            float[] r6 = r10.hsvTmp
            android.graphics.Color.colorToHSV(r4, r6)
        L6e:
            float[] r4 = r10.hsvTmp
            r6 = 0
            r4 = r4[r6]
            float[] r6 = r10.hsvTmp
            r2 = r6[r2]
            r6 = 1055286886(0x3ee66666, float:0.45)
            r7 = 1063675494(0x3f666666, float:0.9)
            float r2 = kotlin.ranges.RangesKt.coerceIn(r2, r6, r7)
            r6 = 1032805417(0x3d8f5c29, float:0.07)
            r7 = 1036831949(0x3dcccccd, float:0.1)
            float r6 = r10.lerpF(r6, r7, r5)
            int r6 = r10.fromHsv(r4, r2, r6)
            r7 = 1061997773(0x3f4ccccd, float:0.8)
            r8 = 1061158912(0x3f400000, float:0.75)
            float r7 = r10.lerpF(r7, r8, r5)
            float r7 = r7 * r2
            r8 = 1058977874(0x3f1eb852, float:0.62)
            r9 = 1063339950(0x3f6147ae, float:0.88)
            float r8 = r10.lerpF(r8, r9, r5)
            int r7 = r10.fromHsv(r4, r7, r8)
            android.graphics.ColorMatrixColorFilter r8 = r10.grayToColor(r6, r7)
            r10.garmentFilter = r8
            int r8 = r0.getAccent()
            android.graphics.ColorMatrixColorFilter r8 = r10.neonFilter(r8)
            r10.neonAFilter = r8
            int r8 = r0.getAccent3()
            android.graphics.ColorMatrixColorFilter r8 = r10.neonFilter(r8)
            r10.neonBFilter = r8
            return
    }

    private final void withHead(android.graphics.Canvas r5, float r6, kotlin.jvm.functions.Function0<kotlin.Unit> r7) {
            r4 = this;
            float r0 = r4.headWeight(r6)
            r5.save()
            float r1 = r4.headTx
            float r1 = r1 * r0
            float r2 = r4.headTy
            float r2 = r2 * r0
            r5.translate(r1, r2)
            float r1 = r4.headRot
            float r1 = r1 * r0
            float r2 = r4.pivotX
            float r3 = r4.pivotY
            r5.rotate(r1, r2, r3)
            r7.invoke()
            r5.restore()
            return
    }

    public final com.candy.assistant.CandyTheme getTheme() {
            r1 = this;
            com.candy.assistant.CandyTheme r0 = r1.theme
            return r0
    }

    public final boolean getUsable() {
            r1 = this;
            boolean r0 = r1.usable
            return r0
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
            r0 = this;
            super.onAttachedToWindow()
            r0.resume()
            return
    }

    public final void onCandyCue(java.lang.String r6) {
            r5 = this;
            java.lang.String r0 = "cue"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.candy.assistant.EmotionReader r0 = com.candy.assistant.EmotionReader.INSTANCE
            com.candy.assistant.Face r0 = r0.fromCue(r6)
            if (r0 != 0) goto Le
            return
        Le:
            r5.candyFace = r0
            int[] r1 = com.candy.assistant.AnimeAvatarView.WhenMappings.$EnumSwitchMapping$0
            int r2 = r0.ordinal()
            r1 = r1[r2]
            switch(r1) {
                case 1: goto L21;
                case 2: goto L1e;
                case 3: goto L1e;
                default: goto L1b;
            }
        L1b:
            r1 = 7500(0x1d4c, double:3.7055E-320)
            goto L23
        L1e:
            r1 = 10000(0x2710, double:4.9407E-320)
            goto L23
        L21:
            r1 = 14000(0x36b0, double:6.917E-320)
        L23:
            long r3 = android.os.SystemClock.uptimeMillis()
            long r3 = r3 + r1
            r5.candyUntil = r3
            return
    }

    public final void onCandyText(java.lang.String r6) {
            r5 = this;
            java.lang.String r0 = "text"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.candy.assistant.EmotionReader r0 = com.candy.assistant.EmotionReader.INSTANCE
            com.candy.assistant.EmotionGuess r0 = r0.fromCandy(r6)
            if (r0 == 0) goto L1c
            com.candy.assistant.Face r1 = r0.getFace()
            r5.candyFace = r1
            long r1 = android.os.SystemClock.uptimeMillis()
            r3 = 6500(0x1964, double:3.2114E-320)
            long r1 = r1 + r3
            r5.candyUntil = r1
        L1c:
            return
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
            r1 = this;
            r0 = 0
            r1.running = r0
            super.onDetachedFromWindow()
            return
    }

    @Override // android.view.View
    protected void onDraw(android.graphics.Canvas r24) {
            r23 = this;
            r0 = r23
            r15 = r24
            java.lang.String r1 = "canvas"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r1)
            super.onDraw(r24)
            android.graphics.Bitmap r11 = r0.base
            if (r11 != 0) goto L11
            return
        L11:
            boolean r1 = r0.released
            if (r1 != 0) goto L118
            boolean r1 = r11.isRecycled()
            if (r1 == 0) goto L1e
            r1 = r15
            goto L119
        L1e:
            long r13 = java.lang.System.nanoTime()
            long r1 = r0.last
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L2e
            r1 = 1015222895(0x3c83126f, float:0.016)
            goto L41
        L2e:
            long r1 = r0.last
            long r1 = r13 - r1
            float r1 = (float) r1
            r2 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r1 = r1 / r2
            r2 = 981668463(0x3a83126f, float:0.001)
            r3 = 1028443341(0x3d4ccccd, float:0.05)
            float r1 = kotlin.ranges.RangesKt.coerceIn(r1, r2, r3)
        L41:
            r12 = r1
            r0.last = r13
            r0.update(r12)
            int r1 = r23.getWidth()
            float r1 = (float) r1
            float r2 = r0.bw
            float r1 = r1 / r2
            int r2 = r23.getHeight()
            float r2 = (float) r2
            float r3 = r0.bh
            float r2 = r2 / r3
            float r10 = java.lang.Math.min(r1, r2)
            int r1 = r23.getWidth()
            float r1 = (float) r1
            float r2 = r0.bw
            float r2 = r2 * r10
            float r1 = r1 - r2
            r2 = 1073741824(0x40000000, float:2.0)
            float r9 = r1 / r2
            int r1 = r23.getHeight()
            float r1 = (float) r1
            float r3 = r0.bh
            float r3 = r3 * r10
            float r1 = r1 - r3
            float r8 = r1 / r2
            r24.save()
            r15.translate(r9, r8)
            r15.scale(r10, r10)
            r23.buildMesh()
            android.graphics.Bitmap r7 = r0.cleanBase
            android.graphics.Bitmap r1 = r0.outfitBase
            if (r1 != 0) goto Lbd
            boolean r1 = r0.themedReady
            if (r1 == 0) goto Lbd
            if (r7 == 0) goto Lbd
            boolean r1 = r7.isRecycled()
            if (r1 != 0) goto Lbd
            int r3 = r0.cols
            int r4 = r0.rows
            float[] r5 = r0.verts
            r16 = 0
            android.graphics.Paint r6 = r0.bmpPaint
            r17 = 0
            r18 = 0
            r1 = r24
            r2 = r7
            r19 = r6
            r6 = r17
            r20 = r7
            r7 = r18
            r21 = r8
            r8 = r16
            r22 = r9
            r9 = r19
            r1.drawBitmapMesh(r2, r3, r4, r5, r6, r7, r8, r9)
            r23.drawThemeLayers(r24)
            r6 = r10
            r7 = r12
            r8 = r13
            r1 = r15
            goto Ldf
        Lbd:
            r20 = r7
            r21 = r8
            r22 = r9
            int r1 = r0.cols
            int r2 = r0.rows
            float[] r3 = r0.verts
            r17 = 0
            android.graphics.Paint r4 = r0.bmpPaint
            r5 = 0
            r16 = 0
            r6 = r10
            r10 = r24
            r7 = r12
            r12 = r1
            r8 = r13
            r13 = r2
            r14 = r3
            r1 = r15
            r15 = r5
            r18 = r4
            r10.drawBitmapMesh(r11, r12, r13, r14, r15, r16, r17, r18)
        Ldf:
            r23.drawBlush(r24)
            float r2 = r0.ely
            com.candy.assistant.AnimeAvatarView$$ExternalSyntheticLambda1 r3 = new com.candy.assistant.AnimeAvatarView$$ExternalSyntheticLambda1
            r3.<init>(r0, r1)
            r0.withHead(r1, r2, r3)
            float r2 = r0.ery
            com.candy.assistant.AnimeAvatarView$$ExternalSyntheticLambda2 r3 = new com.candy.assistant.AnimeAvatarView$$ExternalSyntheticLambda2
            r3.<init>(r0, r1)
            r0.withHead(r1, r2, r3)
            float r2 = r0.moy
            com.candy.assistant.AnimeAvatarView$$ExternalSyntheticLambda3 r3 = new com.candy.assistant.AnimeAvatarView$$ExternalSyntheticLambda3
            r3.<init>(r0, r1)
            r0.withHead(r1, r2, r3)
            com.candy.assistant.AnimeAvatarView$$ExternalSyntheticLambda4 r2 = new com.candy.assistant.AnimeAvatarView$$ExternalSyntheticLambda4
            r2.<init>(r0, r1)
            r3 = 1134886912(0x43a50000, float:330.0)
            r0.withHead(r1, r3, r2)
            r23.drawFx(r24)
            r24.restore()
            boolean r2 = r0.running
            if (r2 == 0) goto L117
            r23.postInvalidateOnAnimation()
        L117:
            return
        L118:
            r1 = r15
        L119:
            return
    }

    public final void onUserText(java.lang.String r6) {
            r5 = this;
            java.lang.String r0 = "text"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.candy.assistant.EmotionReader r0 = com.candy.assistant.EmotionReader.INSTANCE
            com.candy.assistant.EmotionGuess r0 = r0.fromUser(r6)
            if (r0 == 0) goto L22
            com.candy.assistant.Face r1 = r0.getFace()
            r5.userFace = r1
            float r1 = r0.getConfidence()
            r5.userConf = r1
            long r1 = android.os.SystemClock.uptimeMillis()
            r3 = 7000(0x1b58, double:3.4585E-320)
            long r1 = r1 + r3
            r5.userUntil = r1
        L22:
            return
    }

    public final void pause() {
            r1 = this;
            r0 = 0
            r1.running = r0
            return
    }

    public final void release() {
            r2 = this;
            r0 = 0
            r2.running = r0
            r1 = 1
            r2.released = r1
            android.graphics.Bitmap r1 = r2.defaultBase
            if (r1 == 0) goto Ld
            r1.recycle()
        Ld:
            android.graphics.Bitmap r1 = r2.outfitBase
            if (r1 == 0) goto L14
            r1.recycle()
        L14:
            android.graphics.Bitmap r1 = r2.eyeL
            if (r1 == 0) goto L1b
            r1.recycle()
        L1b:
            android.graphics.Bitmap r1 = r2.eyeR
            if (r1 == 0) goto L22
            r1.recycle()
        L22:
            android.graphics.Bitmap r1 = r2.mouthArt
            if (r1 == 0) goto L29
            r1.recycle()
        L29:
            android.graphics.Bitmap r1 = r2.cleanBase
            if (r1 == 0) goto L30
            r1.recycle()
        L30:
            android.graphics.Bitmap r1 = r2.garment
            if (r1 == 0) goto L37
            r1.recycle()
        L37:
            android.graphics.Bitmap r1 = r2.neonA
            if (r1 == 0) goto L3e
            r1.recycle()
        L3e:
            android.graphics.Bitmap r1 = r2.neonB
            if (r1 == 0) goto L45
            r1.recycle()
        L45:
            r1 = 0
            r2.cleanBase = r1
            r2.garment = r1
            r2.neonA = r1
            r2.neonB = r1
            r2.themedReady = r0
            return
    }

    public final void resume() {
            r2 = this;
            r0 = 1
            r2.running = r0
            r0 = 0
            r2.last = r0
            r2.postInvalidateOnAnimation()
            return
    }

    public final void setTheme(com.candy.assistant.CandyTheme r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1.theme = r2
            r1.applyOutfitFor(r2)
            return
    }

    public final void setVoiceState(com.candy.assistant.VoiceState r2) {
            r1 = this;
            java.lang.String r0 = "s"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1.voice = r2
            return
    }
}

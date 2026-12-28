package com.candy.assistant;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import java.util.Collection;
import java.util.Iterator;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.vosk.BuildConfig;

/* JADX INFO: compiled from: AnimeAvatar.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b?\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u001e\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010 \u001a\u00020\u0012H\u0002J\b\u0010!\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0007H\u0002J\u000e\u0010r\u001a\u00020\"2\u0006\u0010s\u001a\u00020IJ\u000e\u0010t\u001a\u00020\"2\u0006\u0010u\u001a\u00020\u0012J\u000e\u0010v\u001a\u00020\"2\u0006\u0010u\u001a\u00020\u0012J\u000e\u0010w\u001a\u00020\"2\u0006\u0010x\u001a\u00020\u0012J\u0006\u0010y\u001a\u00020\"J\u0006\u0010z\u001a\u00020\"J\u0006\u0010{\u001a\u00020\"J\b\u0010|\u001a\u00020\"H\u0014J\b\u0010}\u001a\u00020\"H\u0014J\b\u0010~\u001a\u00020KH\u0002J\u0011\u0010\u007f\u001a\u00020;2\u0007\u0010\u0080\u0001\u001a\u00020KH\u0002J\u0012\u0010\u0081\u0001\u001a\u00020;2\u0007\u0010\u0080\u0001\u001a\u00020KH\u0002J$\u0010\u0082\u0001\u001a\u00020&2\u0007\u0010\u0083\u0001\u001a\u00020&2\u0007\u0010\u0084\u0001\u001a\u00020&2\u0007\u0010\u0085\u0001\u001a\u00020&H\u0002J\u0012\u0010\u0086\u0001\u001a\u00020&2\u0007\u0010\u0087\u0001\u001a\u00020&H\u0002J\u0012\u0010\u0088\u0001\u001a\u00020\"2\u0007\u0010\u0089\u0001\u001a\u00020&H\u0002J\t\u0010\u008a\u0001\u001a\u00020&H\u0002J\u0013\u0010\u008b\u0001\u001a\u00020\"2\b\u0010\u008c\u0001\u001a\u00030\u008d\u0001H\u0014J\u0012\u0010\u0096\u0001\u001a\u00020&2\u0007\u0010\u0097\u0001\u001a\u000207H\u0002J#\u0010\u0098\u0001\u001a\u0002072\u0007\u0010\u0099\u0001\u001a\u00020&2\u0006\u0010s\u001a\u00020&2\u0007\u0010\u009a\u0001\u001a\u00020&H\u0002J$\u0010\u009b\u0001\u001a\u00020&2\u0007\u0010\u0084\u0001\u001a\u00020&2\u0007\u0010\u0085\u0001\u001a\u00020&2\u0007\u0010\u0080\u0001\u001a\u00020&H\u0002J\u001c\u0010\u009c\u0001\u001a\u00030\u0093\u00012\u0007\u0010\u009d\u0001\u001a\u0002072\u0007\u0010\u009e\u0001\u001a\u000207H\u0002J\u0013\u0010\u009f\u0001\u001a\u00030\u0093\u00012\u0007\u0010\u0097\u0001\u001a\u000207H\u0002J\t\u0010 \u0001\u001a\u00020\"H\u0002J\u0013\u0010¡\u0001\u001a\u00020\"2\b\u0010\u0097\u0001\u001a\u00030\u008d\u0001H\u0002J,\u0010¢\u0001\u001a\u00020\"2\b\u0010\u0097\u0001\u001a\u00030\u008d\u00012\u0007\u0010\u0087\u0001\u001a\u00020&2\u000e\u0010£\u0001\u001a\t\u0012\u0004\u0012\u00020\"0¤\u0001H\u0002J\t\u0010¥\u0001\u001a\u00020\"H\u0002JH\u0010¦\u0001\u001a\u00020&2\u0007\u0010\u0083\u0001\u001a\u00020&2\u0007\u0010\u0087\u0001\u001a\u00020&2\u0007\u0010§\u0001\u001a\u00020&2\u0007\u0010¨\u0001\u001a\u00020&2\u0007\u0010©\u0001\u001a\u00020&2\u0007\u0010ª\u0001\u001a\u00020&2\u0007\u0010«\u0001\u001a\u00020&H\u0002J\u0013\u0010¬\u0001\u001a\u00020\"2\b\u0010\u0097\u0001\u001a\u00030\u008d\u0001H\u0002JI\u0010\u00ad\u0001\u001a\u00020\"2\b\u0010\u0097\u0001\u001a\u00030\u008d\u00012\u0007\u0010®\u0001\u001a\u00020\u000e2\u0007\u0010§\u0001\u001a\u00020&2\u0007\u0010¨\u0001\u001a\u00020&2\u0007\u0010¯\u0001\u001a\u00020&2\u0007\u0010°\u0001\u001a\u00020&2\u0007\u0010±\u0001\u001a\u00020\u001bH\u0002J\u0012\u0010º\u0001\u001a\u00020&2\u0007\u0010\u0083\u0001\u001a\u00020&H\u0002J\u0013\u0010»\u0001\u001a\u00020\"2\b\u0010\u0097\u0001\u001a\u00030\u008d\u0001H\u0002J\u0013\u0010¼\u0001\u001a\u00020\"2\b\u0010\u0097\u0001\u001a\u00030\u008d\u0001H\u0002J\u0013\u0010½\u0001\u001a\u00020\"2\b\u0010\u0097\u0001\u001a\u00030\u008d\u0001H\u0002J@\u0010¾\u0001\u001a\u00020\"2\b\u0010\u0097\u0001\u001a\u00030\u008d\u00012\u0007\u0010\u0083\u0001\u001a\u00020&2\u0007\u0010\u0087\u0001\u001a\u00020&2\u0007\u0010¿\u0001\u001a\u00020&2\u0007\u0010\u0084\u0001\u001a\u00020&2\u0007\u0010À\u0001\u001a\u000207H\u0002J?\u0010Á\u0001\u001a\u00020\"2\b\u0010\u0097\u0001\u001a\u00030\u008d\u00012\u0007\u0010\u0083\u0001\u001a\u00020&2\u0007\u0010\u0087\u0001\u001a\u00020&2\u0006\u0010s\u001a\u00020&2\u0007\u0010\u0084\u0001\u001a\u00020&2\u0007\u0010À\u0001\u001a\u000207H\u0002R$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u001c\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020DX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020DX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020GX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020IX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010J\u001a\u0004\u0018\u00010KX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020MX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010O\u001a\u0004\u0018\u00010KX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020MX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Q\u001a\u0004\u0018\u00010KX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020MX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u000207X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020KX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020MX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u008e\u0001\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u008f\u0001\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0090\u0001\u001a\u000207X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0091\u0001\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0093\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0093\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010²\u0001\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000f\u0010³\u0001\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000f\u0010´\u0001\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010µ\u0001\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010¶\u0001\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010·\u0001\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010¸\u0001\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010¹\u0001\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Â\u0001"}, d2 = {"Lcom/candy/assistant/AnimeAvatarView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "value", "Lcom/candy/assistant/CandyTheme;", "theme", "getTheme", "()Lcom/candy/assistant/CandyTheme;", "setTheme", "(Lcom/candy/assistant/CandyTheme;)V", "base", "Landroid/graphics/Bitmap;", "defaultBase", "outfitBase", "outfitKey", "", "eyeL", "eyeR", "mouthArt", "cleanBase", "garment", "neonA", "neonB", "themedReady", "", "usable", "getUsable", "()Z", "load", "name", "loadThemeLayers", "", "applyOutfitFor", "t", "bw", "", "bh", "elx", "ely", "elh", "elAng", "erx", "ery", "erh", "erAng", "mox", "moy", "moh", "moAng", "pivotX", "pivotY", "lashColor", "", "cols", "rows", "gridX", "", "gridY", "verts", "bmpPaint", "Landroid/graphics/Paint;", "fill", "stroke", "textPaint", "path", "Landroid/graphics/Path;", "path2", "rect", "Landroid/graphics/RectF;", "voice", "Lcom/candy/assistant/VoiceState;", "userFace", "Lcom/candy/assistant/Face;", "userUntil", "", "userConf", "candyFace", "candyUntil", "previewFace", "previewUntil", "previewIndex", "curFace", "released", "BROW_L", "BROW_R", "INNER", "OPEN", "ARC", "TILT", "GX", "GY", "MOPEN", "MWIDE", "MCURVE", "BLUSH", "TEARS", "HTILT", "HDOWN", "FLUSH", "cur", "fx", "last", "running", "lvlSmooth", "nextBlink", "blinkT", "blinkSlow", "blinkF", "headRot", "headTx", "headTy", "setVoiceState", "s", "onUserText", "text", "onCandyText", "onCandyCue", "cue", "pause", "resume", BuildConfig.BUILD_TYPE, "onAttachedToWindow", "onDetachedFromWindow", "resolveFace", "poseFor", "f", "fxTargets", "sm", "x", "a", "b", "headWeight", "y", "update", "dt", "mouthOpenNow", "onDraw", "canvas", "Landroid/graphics/Canvas;", "layerPaint", "hsvTmp", "layerKey", "layerKeyValid", "garmentFilter", "Landroid/graphics/ColorMatrixColorFilter;", "neonAFilter", "neonBFilter", "lumOf", "c", "fromHsv", "h", "v", "lerpF", "grayToColor", "lo", "hi", "neonFilter", "updateLayerFilters", "drawThemeLayers", "withHead", "block", "Lkotlin/Function0;", "buildMesh", "browShift", "cx", "cy", "raise", "inner", "innerSide", "drawBlush", "drawEye", "bmp", "half", "ang", "left", "mCols", "mRows", "mVerts", "seamXs", "seamYs", "colSeam", "colLens", "mouthShade", "seamAt", "drawMouth", "drawTears", "drawFx", "star", "r", "color", "heart", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class AnimeAvatarView extends View {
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
    private Bitmap base;
    private final float bh;
    private float blinkF;
    private boolean blinkSlow;
    private float blinkT;
    private final Paint bmpPaint;
    private final float bw;
    private Face candyFace;
    private long candyUntil;
    private Bitmap cleanBase;
    private final float[] colLens;
    private final float[] colSeam;
    private final int cols;
    private final float[] cur;
    private Face curFace;
    private final Bitmap defaultBase;
    private final float elAng;
    private final float elh;
    private final float elx;
    private final float ely;
    private final float erAng;
    private final float erh;
    private final float erx;
    private final float ery;
    private final Bitmap eyeL;
    private final Bitmap eyeR;
    private final Paint fill;
    private final float[] fx;
    private Bitmap garment;
    private ColorMatrixColorFilter garmentFilter;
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
    private final Paint layerPaint;
    private float lvlSmooth;
    private final int mCols;
    private final int mRows;
    private final float[] mVerts;
    private final float moAng;
    private final float moh;
    private final Bitmap mouthArt;
    private final Paint mouthShade;
    private final float mox;
    private final float moy;
    private Bitmap neonA;
    private ColorMatrixColorFilter neonAFilter;
    private Bitmap neonB;
    private ColorMatrixColorFilter neonBFilter;
    private float nextBlink;
    private Bitmap outfitBase;
    private String outfitKey;
    private final Path path;
    private final Path path2;
    private final float pivotX;
    private final float pivotY;
    private Face previewFace;
    private int previewIndex;
    private long previewUntil;
    private final RectF rect;
    private boolean released;
    private final int rows;
    private boolean running;
    private final float[] seamXs;
    private final float[] seamYs;
    private final Paint stroke;
    private float t;
    private final Paint textPaint;
    private CandyTheme theme;
    private boolean themedReady;
    private final boolean usable;
    private float userConf;
    private Face userFace;
    private long userUntil;
    private final float[] verts;
    private VoiceState voice;

    /* JADX INFO: compiled from: AnimeAvatar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Face.values().length];
            try {
                iArr[Face.ANGRY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Face.SAD.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Face.CRYING.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[Face.NEUTRAL.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[Face.HAPPY.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[Face.EXCITED.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[Face.LAUGHING.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[Face.SURPRISED.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[Face.CONFUSED.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr[Face.CURIOUS.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr[Face.SHY.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            try {
                iArr[Face.EMPATHETIC.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
            }
            try {
                iArr[Face.CARING.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
            }
            try {
                iArr[Face.THINKING.ordinal()] = 14;
            } catch (NoSuchFieldError e14) {
            }
            try {
                iArr[Face.LISTENING.ordinal()] = 15;
            } catch (NoSuchFieldError e15) {
            }
            try {
                iArr[Face.SPEAKING.ordinal()] = 16;
            } catch (NoSuchFieldError e16) {
            }
            try {
                iArr[Face.REASSURING.ordinal()] = 17;
            } catch (NoSuchFieldError e17) {
            }
            try {
                iArr[Face.SLEEPY.ordinal()] = 18;
            } catch (NoSuchFieldError e18) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[VoiceState.values().length];
            try {
                iArr2[VoiceState.SPEAKING.ordinal()] = 1;
            } catch (NoSuchFieldError e19) {
            }
            try {
                iArr2[VoiceState.THINKING.ordinal()] = 2;
            } catch (NoSuchFieldError e20) {
            }
            try {
                iArr2[VoiceState.LISTENING.ordinal()] = 3;
            } catch (NoSuchFieldError e21) {
            }
            try {
                iArr2[VoiceState.IDLE.ordinal()] = 4;
            } catch (NoSuchFieldError e22) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimeAvatarView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.theme = CandyThemes.INSTANCE.getAurora();
        this.defaultBase = load("avatar_base");
        this.base = this.defaultBase;
        this.eyeL = load("avatar_eye_l");
        this.eyeR = load("avatar_eye_r");
        this.mouthArt = load("avatar_mouth");
        this.usable = (this.base == null || this.eyeL == null || this.eyeR == null || this.mouthArt == null) ? false : true;
        loadThemeLayers();
        Bitmap bitmap = this.base;
        this.bw = bitmap != null ? bitmap.getWidth() : 810.0f;
        Bitmap bitmap2 = this.base;
        this.bh = bitmap2 != null ? bitmap2.getHeight() : 768.0f;
        this.elx = 392.0f;
        this.ely = 298.0f;
        this.elh = 65.0f;
        this.elAng = 20.0f;
        this.erx = 518.0f;
        this.ery = 341.0f;
        this.erh = 63.0f;
        this.erAng = 10.0f;
        this.mox = 421.0f;
        this.moy = 418.0f;
        this.moh = 68.0f;
        this.moAng = 16.0f;
        this.pivotX = 410.0f;
        this.pivotY = 560.0f;
        this.lashColor = Color.rgb(52, 24, 58);
        this.cols = 26;
        this.rows = 24;
        this.gridX = new float[(this.cols + 1) * (this.rows + 1)];
        this.gridY = new float[(this.cols + 1) * (this.rows + 1)];
        this.verts = new float[(this.cols + 1) * (this.rows + 1) * 2];
        int i = 0;
        int r = 0;
        int i2 = this.rows;
        if (0 <= i2) {
            while (true) {
                int c = 0;
                int i3 = this.cols;
                if (0 <= i3) {
                    while (true) {
                        this.gridX[i] = (this.bw * c) / this.cols;
                        this.gridY[i] = (this.bh * r) / this.rows;
                        i++;
                        if (c == i3) {
                            break;
                        } else {
                            c++;
                        }
                    }
                }
                if (r == i2) {
                    break;
                } else {
                    r++;
                }
            }
        }
        this.bmpPaint = new Paint(3);
        Paint $this$fill_u24lambda_u243 = new Paint(1);
        $this$fill_u24lambda_u243.setStyle(Paint.Style.FILL);
        this.fill = $this$fill_u24lambda_u243;
        Paint $this$stroke_u24lambda_u244 = new Paint(1);
        $this$stroke_u24lambda_u244.setStyle(Paint.Style.STROKE);
        $this$stroke_u24lambda_u244.setStrokeCap(Paint.Cap.ROUND);
        $this$stroke_u24lambda_u244.setStrokeJoin(Paint.Join.ROUND);
        this.stroke = $this$stroke_u24lambda_u244;
        Paint $this$textPaint_u24lambda_u245 = new Paint(1);
        $this$textPaint_u24lambda_u245.setTypeface(Typeface.create("sans-serif-medium", 1));
        $this$textPaint_u24lambda_u245.setTextAlign(Paint.Align.CENTER);
        this.textPaint = $this$textPaint_u24lambda_u245;
        this.path = new Path();
        this.path2 = new Path();
        this.rect = new RectF();
        this.voice = VoiceState.IDLE;
        this.previewIndex = -1;
        this.curFace = Face.NEUTRAL;
        setLongClickable(true);
        setOnLongClickListener(new View.OnLongClickListener() { // from class: com.candy.assistant.AnimeAvatarView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return AnimeAvatarView._init_$lambda$6(AnimeAvatarView.this, view);
            }
        });
        this.BROW_L = 0;
        this.BROW_R = 1;
        this.INNER = 2;
        this.OPEN = 3;
        this.ARC = 4;
        this.TILT = 5;
        this.GX = 6;
        this.GY = 7;
        this.MOPEN = 8;
        this.MWIDE = 9;
        this.MCURVE = 10;
        this.BLUSH = 11;
        this.TEARS = 12;
        this.HTILT = 13;
        this.HDOWN = 14;
        this.FLUSH = 15;
        float[] it = new float[16];
        System.arraycopy(poseFor(Face.NEUTRAL), 0, it, 0, 16);
        this.cur = it;
        this.fx = new float[6];
        this.nextBlink = 1.6f;
        this.blinkT = -1.0f;
        this.blinkF = 1.0f;
        this.layerPaint = new Paint(3);
        this.hsvTmp = new float[3];
        this.mCols = 68;
        this.mRows = 136;
        this.mVerts = new float[(this.mCols + 1) * (this.mRows + 1) * 2];
        this.seamXs = new float[]{28.0f, 36.0f, 44.0f, 52.0f, 60.0f, 68.0f, 76.0f, 84.0f, 92.0f, 100.0f, 108.0f};
        this.seamYs = new float[]{52.0f, 56.0f, 61.0f, 65.0f, 70.0f, 73.0f, 75.0f, 75.0f, 76.0f, 78.0f, 77.0f};
        this.colSeam = new float[this.mCols + 1];
        this.colLens = new float[this.mCols + 1];
        this.mouthShade = new Paint(1);
        int cc = 0;
        int i4 = this.mCols;
        if (0 > i4) {
            return;
        }
        while (true) {
            float x = (cc * 136.0f) / this.mCols;
            this.colSeam[cc] = seamAt(x);
            float d = Math.abs(x - 68.0f) / 44.0f;
            this.colLens[cc] = d >= 1.0f ? 0.0f : (float) Math.pow(Math.cos((((double) d) * 3.141592653589793d) / 2.0d), 1.3d);
            if (cc == i4) {
                return;
            } else {
                cc++;
            }
        }
    }

    public final CandyTheme getTheme() {
        return this.theme;
    }

    public final void setTheme(CandyTheme value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.theme = value;
        applyOutfitFor(value);
    }

    public final boolean getUsable() {
        return this.usable;
    }

    private final Bitmap load(String name) {
        int id = getResources().getIdentifier(name, "drawable", getContext().getPackageName());
        if (id == 0) {
            return null;
        }
        try {
            Resources resources = getResources();
            BitmapFactory.Options $this$load_u24lambda_u240 = new BitmapFactory.Options();
            $this$load_u24lambda_u240.inScaled = false;
            Unit unit = Unit.INSTANCE;
            return BitmapFactory.decodeResource(resources, id, $this$load_u24lambda_u240);
        } catch (Throwable th) {
            return null;
        }
    }

    private final void loadThemeLayers() {
        Bitmap ref = this.defaultBase;
        if (ref == null) {
            return;
        }
        Bitmap a = load("avatar_base_clean");
        Bitmap g = load("avatar_garment");
        Bitmap na = load("avatar_neon_a");
        Bitmap nb = load("avatar_neon_b");
        boolean z = false;
        Iterable all = CollectionsKt.listOf(new Bitmap[]{a, g, na, nb});
        Iterable $this$any$iv = all;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    Bitmap it2 = (Bitmap) element$iv;
                    if ((it2 != null && it2.getWidth() == ref.getWidth() && it2.getHeight() == ref.getHeight()) ? false : true) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        }
        if (z) {
            Iterable $this$forEach$iv = all;
            for (Object element$iv2 : $this$forEach$iv) {
                Bitmap it3 = (Bitmap) element$iv2;
                if (it3 != null) {
                    it3.recycle();
                }
            }
            return;
        }
        this.cleanBase = a;
        this.garment = g;
        this.neonA = na;
        this.neonB = nb;
        this.themedReady = true;
    }

    private final void applyOutfitFor(CandyTheme t) {
        String key = CandyThemes.INSTANCE.outfitResName(t);
        if (Intrinsics.areEqual(key, this.outfitKey)) {
            return;
        }
        this.outfitKey = key;
        Bitmap old = this.outfitBase;
        Bitmap ref = this.defaultBase;
        Bitmap next = key != null ? load(key) : null;
        if (next != null && (ref == null || next.getWidth() != ref.getWidth() || next.getHeight() != ref.getHeight())) {
            Log.w("CandyAvatar", key + " ignored: size " + next.getWidth() + "x" + next.getHeight() + " != base");
            next.recycle();
            next = null;
        }
        this.outfitBase = next;
        this.base = next == null ? this.defaultBase : next;
        if (old != null && old != next && old != this.defaultBase) {
            old.recycle();
        }
        postInvalidateOnAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$6(AnimeAvatarView this$0, View it) {
        Face[] all = Face.values();
        this$0.previewIndex = (this$0.previewIndex + 1) % all.length;
        this$0.previewFace = all[this$0.previewIndex];
        this$0.previewUntil = SystemClock.uptimeMillis() + EnergyCoreView.ERROR_MS;
        return true;
    }

    public final void setVoiceState(VoiceState s) {
        Intrinsics.checkNotNullParameter(s, "s");
        this.voice = s;
    }

    public final void onUserText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        EmotionGuess g = EmotionReader.INSTANCE.fromUser(text);
        if (g != null) {
            this.userFace = g.getFace();
            this.userConf = g.getConfidence();
            this.userUntil = SystemClock.uptimeMillis() + 7000;
        }
    }

    public final void onCandyText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        EmotionGuess g = EmotionReader.INSTANCE.fromCandy(text);
        if (g != null) {
            this.candyFace = g.getFace();
            this.candyUntil = SystemClock.uptimeMillis() + 6500;
        }
    }

    public final void onCandyCue(String cue) {
        long hold;
        Intrinsics.checkNotNullParameter(cue, "cue");
        Face f = EmotionReader.INSTANCE.fromCue(cue);
        if (f == null) {
            return;
        }
        this.candyFace = f;
        switch (WhenMappings.$EnumSwitchMapping$0[f.ordinal()]) {
            case 1:
                hold = 14000;
                break;
            case 2:
            case 3:
                hold = 10000;
                break;
            default:
                hold = 7500;
                break;
        }
        this.candyUntil = SystemClock.uptimeMillis() + hold;
    }

    public final void pause() {
        this.running = false;
    }

    public final void resume() {
        this.running = true;
        this.last = 0L;
        postInvalidateOnAnimation();
    }

    public final void release() {
        this.running = false;
        this.released = true;
        Bitmap bitmap = this.defaultBase;
        if (bitmap != null) {
            bitmap.recycle();
        }
        Bitmap bitmap2 = this.outfitBase;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        Bitmap bitmap3 = this.eyeL;
        if (bitmap3 != null) {
            bitmap3.recycle();
        }
        Bitmap bitmap4 = this.eyeR;
        if (bitmap4 != null) {
            bitmap4.recycle();
        }
        Bitmap bitmap5 = this.mouthArt;
        if (bitmap5 != null) {
            bitmap5.recycle();
        }
        Bitmap bitmap6 = this.cleanBase;
        if (bitmap6 != null) {
            bitmap6.recycle();
        }
        Bitmap bitmap7 = this.garment;
        if (bitmap7 != null) {
            bitmap7.recycle();
        }
        Bitmap bitmap8 = this.neonA;
        if (bitmap8 != null) {
            bitmap8.recycle();
        }
        Bitmap bitmap9 = this.neonB;
        if (bitmap9 != null) {
            bitmap9.recycle();
        }
        this.cleanBase = null;
        this.garment = null;
        this.neonA = null;
        this.neonB = null;
        this.themedReady = false;
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        resume();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        this.running = false;
        super.onDetachedFromWindow();
    }

    private final Face resolveFace() {
        long now = SystemClock.uptimeMillis();
        if (this.previewFace != null && now < this.previewUntil) {
            Face face = this.previewFace;
            Intrinsics.checkNotNull(face);
            return face;
        }
        Face user = now < this.userUntil ? this.userFace : null;
        Face mira = now < this.candyUntil ? this.candyFace : null;
        switch (WhenMappings.$EnumSwitchMapping$1[this.voice.ordinal()]) {
            case 1:
                return mira == null ? Face.SPEAKING : mira;
            case 2:
                return Face.THINKING;
            case 3:
                return user == null ? Face.LISTENING : user;
            case 4:
                return Face.LISTENING;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final float[] poseFor(Face f) {
        switch (WhenMappings.$EnumSwitchMapping$0[f.ordinal()]) {
            case 1:
                return new float[]{-0.3f, -0.3f, -1.0f, 0.8f, 0.0f, -7.0f, 0.0f, 0.0f, 0.1f, 0.95f, -0.65f, 0.2f, 0.0f, -2.0f, 1.0f, 1.0f};
            case 2:
                return new float[]{0.05f, 0.05f, 0.9f, 0.8f, 0.0f, 5.0f, 0.0f, 0.45f, 0.03f, 0.9f, -0.75f, 0.0f, 0.15f, 3.0f, 4.0f, 0.0f};
            case 3:
                return new float[]{0.0f, 0.0f, 1.0f, 0.6f, 0.0f, 6.0f, 0.0f, 0.5f, 0.18f, 0.95f, -0.95f, 0.2f, 1.0f, 2.0f, 5.0f, 0.0f};
            case 4:
                return new float[]{0.05f, 0.05f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.3f, 0.12f, 0.0f, 0.0f, 0.0f, 0.0f};
            case 5:
                return new float[]{0.2f, 0.2f, 0.0f, 0.92f, 0.0f, 0.0f, 0.0f, 0.0f, 0.12f, 1.05f, 0.85f, 0.3f, 0.0f, 2.5f, 0.0f, 0.0f};
            case 6:
                return new float[]{0.55f, 0.55f, 0.0f, 1.18f, 0.0f, 0.0f, 0.0f, -0.1f, 0.5f, 1.15f, 1.0f, 0.35f, 0.0f, 0.0f, 0.0f, 0.0f};
            case 7:
                return new float[]{0.3f, 0.3f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.6f, 1.2f, 1.0f, 0.4f, 0.0f, -3.0f, 0.0f, 0.0f};
            case 8:
                return new float[]{1.0f, 1.0f, 0.1f, 1.3f, 0.0f, 0.0f, 0.0f, 0.0f, 0.85f, 0.75f, 0.0f, 0.1f, 0.0f, -2.0f, -1.0f, 0.0f};
            case 9:
                return new float[]{0.45f, -0.35f, 0.3f, 0.95f, 0.0f, 3.0f, 0.5f, 0.1f, 0.08f, 0.8f, -0.15f, 0.0f, 0.0f, 6.0f, 0.0f, 0.0f};
            case 10:
                return new float[]{0.15f, 0.75f, 0.0f, 1.1f, 0.0f, 0.0f, 0.35f, -0.1f, 0.06f, 0.85f, 0.25f, 0.05f, 0.0f, -6.0f, 0.0f, 0.0f};
            case 11:
                return new float[]{0.1f, 0.1f, 0.35f, 0.8f, 0.0f, 1.0f, -0.55f, 0.65f, 0.03f, 0.85f, 0.5f, 1.0f, 0.0f, 5.0f, 3.0f, 0.0f};
            case 12:
                return new float[]{0.05f, 0.05f, 0.75f, 0.9f, 0.0f, 3.0f, 0.0f, 0.1f, 0.03f, 0.95f, 0.12f, 0.05f, 0.05f, 4.0f, 1.0f, 0.0f};
            case Icons.SPARK /* 13 */:
                return new float[]{0.2f, 0.2f, 0.3f, 0.88f, 0.0f, 2.0f, 0.0f, 0.08f, 0.05f, 1.0f, 0.7f, 0.35f, 0.0f, 5.0f, 0.0f, 0.0f};
            case Icons.MUSIC /* 14 */:
                return new float[]{-0.05f, 0.55f, 0.0f, 0.9f, 0.0f, 0.0f, 0.8f, -0.65f, 0.03f, 0.8f, 0.05f, 0.0f, 0.0f, 5.0f, 0.0f, 0.0f};
            case 15:
                return new float[]{0.25f, 0.25f, 0.05f, 1.08f, 0.0f, 0.0f, 0.0f, 0.0f, 0.02f, 0.95f, 0.35f, 0.1f, 0.0f, -3.0f, 0.0f, 0.0f};
            case 16:
                return new float[]{0.1f, 0.1f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.4f, 0.12f, 0.0f, 0.0f, 0.0f, 0.0f};
            case Icons.CLOUD /* 17 */:
                return new float[]{0.15f, 0.15f, 0.35f, 0.86f, 0.0f, 2.0f, 0.0f, 0.05f, 0.05f, 1.05f, 0.7f, 0.22f, 0.0f, 3.0f, 0.0f, 0.0f};
            case Icons.CAL /* 18 */:
                return new float[]{-0.1f, -0.1f, 0.2f, 0.38f, 0.0f, 1.0f, 0.0f, 0.35f, 0.02f, 0.9f, 0.15f, 0.15f, 0.0f, 4.0f, 4.0f, 0.0f};
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final float[] fxTargets(Face f) {
        float[] a = new float[6];
        switch (WhenMappings.$EnumSwitchMapping$0[f.ordinal()]) {
            case 1:
                a[4] = 1.0f;
                return a;
            case 2:
            case 3:
            case 4:
            case 8:
            case 12:
            default:
                return a;
            case 5:
                a[0] = 0.45f;
                return a;
            case 6:
            case 7:
                a[0] = 1.0f;
                return a;
            case 9:
                a[2] = 1.0f;
                a[5] = 1.0f;
                return a;
            case 10:
                a[2] = 0.8f;
                return a;
            case 11:
                a[1] = 0.55f;
                return a;
            case Icons.SPARK /* 13 */:
                a[1] = 1.0f;
                return a;
            case Icons.MUSIC /* 14 */:
                a[3] = 1.0f;
                return a;
        }
    }

    private final float sm(float x, float a, float b) {
        float u = RangesKt.coerceIn((x - a) / (b - a), 0.0f, 1.0f);
        return u * u * (3.0f - (2.0f * u));
    }

    private final float headWeight(float y) {
        return sm(560.0f - y, 0.0f, 160.0f);
    }

    private final void update(float dt) {
        this.t += dt;
        Face face = resolveFace();
        this.curFace = face;
        float[] tgt = poseFor(face);
        int i = 0;
        while (true) {
            float f = 6.5f;
            if (i >= 16) {
                break;
            }
            if (i == this.MOPEN || i == this.MWIDE) {
                f = 16.0f;
            }
            float k = f;
            float[] fArr = this.cur;
            fArr[i] = fArr[i] + ((tgt[i] - this.cur[i]) * (1.0f - ((float) Math.exp((-k) * dt))));
            i++;
        }
        float[] ft = fxTargets(face);
        for (int i2 = 0; i2 < 6; i2++) {
            float[] fArr2 = this.fx;
            fArr2[i2] = fArr2[i2] + ((ft[i2] - this.fx[i2]) * (1.0f - ((float) Math.exp((-5.0f) * dt))));
        }
        CandyLiveClient client = CandyLiveClient.INSTANCE.getShared();
        float lvl = client != null ? client.speechLevel() : 0.0f;
        this.lvlSmooth += (lvl - this.lvlSmooth) * (1.0f - ((float) Math.exp((-22.0f) * dt)));
        if (this.blinkT < 0.0f && this.t >= this.nextBlink) {
            this.blinkT = 0.0f;
            this.blinkSlow = face == Face.REASSURING || face == Face.CARING || face == Face.SLEEPY;
        }
        if (this.blinkT >= 0.0f) {
            this.blinkT += dt;
            float dur = this.blinkSlow ? 0.46f : 0.17f;
            float p = this.blinkT / dur;
            if (p >= 1.0f) {
                this.blinkT = -1.0f;
                this.blinkF = 1.0f;
                this.nextBlink = this.t + (Math.random() < 0.22d ? 0.2f : ((float) (Math.random() * 2.6d)) + 1.8f);
            } else {
                this.blinkF = 1.0f - ((float) Math.sin(3.1415927f * p));
            }
        } else {
            this.blinkF = 1.0f;
        }
        float rot = this.cur[this.HTILT] + (((float) Math.sin(this.t * 0.55f)) * 1.4f) + (((float) Math.sin((this.t * 0.93f) + 1.0f)) * 0.8f);
        float tx = ((float) Math.sin(this.t * 0.4f)) * 2.5f;
        float ty = (((float) Math.sin(this.t * 1.5f)) * 1.8f) + (this.cur[this.HDOWN] * 1.2f);
        switch (WhenMappings.$EnumSwitchMapping$0[face.ordinal()]) {
            case 1:
                tx += ((float) Math.sin(this.t * 22.0f)) * 2.2f;
                rot += ((float) Math.sin(this.t * 14.0f)) * 2.4f;
                ty += Math.abs((float) Math.sin(this.t * 6.5f)) * 2.5f;
                break;
            case 3:
                tx += ((float) Math.sin(this.t * 38.0f)) * 0.9f;
                break;
            case 6:
            case 7:
                ty -= Math.abs((float) Math.sin(this.t * 9.0f)) * 5.0f;
                rot += ((float) Math.sin(this.t * 4.5f)) * 2.0f;
                break;
            case 15:
            case Icons.CLOUD /* 17 */:
                rot += ((float) Math.sin(this.t * 2.1f)) * 1.6f;
                break;
            case 16:
                rot += ((float) Math.sin(this.t * 3.1f)) * 1.2f * (this.lvlSmooth + 0.4f);
                break;
            case Icons.CAL /* 18 */:
                ty += ((float) Math.sin(this.t * 0.7f)) * 1.5f;
                break;
        }
        if (this.voice == VoiceState.SPEAKING && face != Face.SPEAKING) {
            rot += ((float) Math.sin(this.t * 3.1f)) * 0.9f * (this.lvlSmooth + 0.4f);
        }
        this.headRot = rot;
        this.headTx = tx;
        this.headTy = ty;
    }

    private final float mouthOpenNow() {
        boolean talking = this.voice == VoiceState.SPEAKING || this.lvlSmooth > 0.06f;
        if (!talking) {
            return Math.min(this.cur[this.MOPEN], 0.02f);
        }
        float mo = this.cur[this.MOPEN];
        boolean hasLevel = CandyLiveClient.INSTANCE.getShared() != null;
        float drive = hasLevel ? RangesKt.coerceIn(this.lvlSmooth * 2.3f, 0.0f, 1.0f) : (((float) Math.sin(this.t * 12.0f)) * 0.3f) + 0.35f;
        float vowel = (((((float) Math.sin(this.t * 21.0f)) * 0.5f) + 0.5f) * 0.38f) + 0.62f;
        float floor = this.lvlSmooth > 0.04f ? 0.22f : 0.0f;
        float mo2 = Math.max(mo, Math.max(drive * vowel, floor));
        if (this.curFace == Face.LAUGHING) {
            mo2 = Math.max(mo2, (Math.abs((float) Math.sin(this.t * 8.0f)) * 0.55f) + 0.25f);
        }
        if (this.curFace == Face.CRYING) {
            mo2 += ((((float) Math.sin(this.t * 14.0f)) * 0.5f) + 0.5f) * 0.06f;
        }
        return RangesKt.coerceIn(mo2, 0.0f, 1.0f);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r15v0 android.graphics.Canvas
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.released || this.bw <= 0.0f || this.bh <= 0.0f) return;
        Bitmap source = this.outfitBase != null && !this.outfitBase.isRecycled()
                ? this.outfitBase
                : (this.cleanBase != null && !this.cleanBase.isRecycled() ? this.cleanBase : this.base);
        if (source == null || source.isRecycled()) return;

        long now = System.nanoTime();
        float dt = this.last == 0L ? 0.016f : (float) (now - this.last) / 1.0E9f;
        this.last = now;
        update(RangesKt.coerceIn(dt, 0.001f, 0.05f));

        float scale = Math.min(getWidth() / this.bw, getHeight() / this.bh);
        if (scale <= 0.0f || Float.isNaN(scale) || Float.isInfinite(scale)) return;
        float left = (getWidth() - (this.bw * scale)) * 0.5f;
        float top = (getHeight() - (this.bh * scale)) * 0.5f;
        int save = canvas.save();
        try {
            canvas.translate(left, top);
            canvas.scale(scale, scale);
            canvas.drawBitmap(source, 0.0f, 0.0f, this.bmpPaint);
            if (this.themedReady) {
                buildMesh();
                drawThemeLayers(canvas);
            }
            if (this.eyeL != null && !this.eyeL.isRecycled())
                drawEye(canvas, this.eyeL, this.elx, this.ely, this.elh, this.elAng, true);
            if (this.eyeR != null && !this.eyeR.isRecycled())
                drawEye(canvas, this.eyeR, this.erx, this.ery, this.erh, this.erAng, false);
            drawBlush(canvas);
            drawMouth(canvas);
            drawTears(canvas);
            drawFx(canvas);
        } finally {
            canvas.restoreToCount(save);
        }
        if (this.running && getWindowToken() != null) postInvalidateOnAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDraw$lambda$8(AnimeAvatarView this$0, Canvas $canvas) {
        Bitmap bitmap = this$0.eyeL;
        Intrinsics.checkNotNull(bitmap);
        this$0.drawEye($canvas, bitmap, this$0.elx, this$0.ely, this$0.elh, this$0.elAng, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDraw$lambda$9(AnimeAvatarView this$0, Canvas $canvas) {
        Bitmap bitmap = this$0.eyeR;
        Intrinsics.checkNotNull(bitmap);
        this$0.drawEye($canvas, bitmap, this$0.erx, this$0.ery, this$0.erh, this$0.erAng, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDraw$lambda$10(AnimeAvatarView this$0, Canvas $canvas) {
        this$0.drawMouth($canvas);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDraw$lambda$11(AnimeAvatarView this$0, Canvas $canvas) {
        this$0.drawTears($canvas);
        return Unit.INSTANCE;
    }

    private final float lumOf(int c) {
        return (((Color.red(c) * 0.299f) + (Color.green(c) * 0.587f)) + (Color.blue(c) * 0.114f)) / 255.0f;
    }

    private final int fromHsv(float h, float s, float v) {
        return Color.HSVToColor(new float[]{((h % 360.0f) + 360.0f) % 360.0f, RangesKt.coerceIn(s, 0.0f, 1.0f), RangesKt.coerceIn(v, 0.0f, 1.0f)});
    }

    private final float lerpF(float a, float b, float f) {
        return ((b - a) * f) + a;
    }

    private static final float[] grayToColor$row(int a, int b) {
        return new float[]{(b - a) / 255.0f, 0.0f, 0.0f, 0.0f, a};
    }

    private final ColorMatrixColorFilter grayToColor(int lo, int hi) {
        float[] r = grayToColor$row(Color.red(lo), Color.red(hi));
        float[] g = grayToColor$row(Color.green(lo), Color.green(hi));
        float[] b = grayToColor$row(Color.blue(lo), Color.blue(hi));
        return new ColorMatrixColorFilter(new ColorMatrix(new float[]{r[0], r[1], r[2], r[3], r[4], g[0], g[1], g[2], g[3], g[4], b[0], b[1], b[2], b[3], b[4], 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
    }

    private final ColorMatrixColorFilter neonFilter(int c) {
        Color.colorToHSV(c, this.hsvTmp);
        int col = fromHsv(this.hsvTmp[0], Math.max(this.hsvTmp[1], 0.55f), 1.0f);
        return grayToColor(col, Color.rgb(neonFilter$hot(Color.red(col)), neonFilter$hot(Color.green(col)), neonFilter$hot(Color.blue(col))));
    }

    private static final int neonFilter$hot(int x) {
        return ((int) ((255 - x) * 0.85f)) + x;
    }

    private final void updateLayerFilters() {
        CandyTheme t = this.theme;
        int key = t.getBgTop();
        int key2 = (((((((key * 31) + t.getBgBottom()) * 31) + t.getAccent()) * 31) + t.getAccent3()) * 31) + t.getAccentSoft();
        if (this.layerKeyValid && key2 == this.layerKey) {
            return;
        }
        this.layerKey = key2;
        this.layerKeyValid = true;
        float bgLum = (lumOf(t.getBgTop()) + lumOf(t.getBgBottom())) / 2.0f;
        float dark = 1.0f - sm(bgLum, 0.14f, 0.26f);
        Color.colorToHSV(t.getAccentSoft(), this.hsvTmp);
        if (this.hsvTmp[1] < 0.2f) {
            Color.colorToHSV(t.getAccent(), this.hsvTmp);
        }
        float h = this.hsvTmp[0];
        float s = RangesKt.coerceIn(this.hsvTmp[1], 0.45f, 0.9f);
        int shadow = fromHsv(h, s, lerpF(0.07f, 0.1f, dark));
        int light = fromHsv(h, lerpF(0.8f, 0.75f, dark) * s, lerpF(0.62f, 0.88f, dark));
        this.garmentFilter = grayToColor(shadow, light);
        this.neonAFilter = neonFilter(t.getAccent());
        this.neonBFilter = neonFilter(t.getAccent3());
    }

    private final void drawThemeLayers(Canvas c) {
        Bitmap g = this.garment;
        Bitmap a = this.neonA;
        Bitmap b = this.neonB;
        if (g == null || a == null || b == null || g.isRecycled() || a.isRecycled() || b.isRecycled()) {
            return;
        }
        updateLayerFilters();
        this.layerPaint.setColorFilter(this.garmentFilter);
        c.drawBitmapMesh(g, this.cols, this.rows, this.verts, 0, null, 0, this.layerPaint);
        this.layerPaint.setColorFilter(this.neonAFilter);
        c.drawBitmapMesh(a, this.cols, this.rows, this.verts, 0, null, 0, this.layerPaint);
        this.layerPaint.setColorFilter(this.neonBFilter);
        c.drawBitmapMesh(b, this.cols, this.rows, this.verts, 0, null, 0, this.layerPaint);
        this.layerPaint.setColorFilter(null);
    }

    private final void withHead(Canvas c, float y, Function0<Unit> block) {
        float w = headWeight(y);
        c.save();
        c.translate(this.headTx * w, this.headTy * w);
        c.rotate(this.headRot * w, this.pivotX, this.pivotY);
        block.invoke();
        c.restore();
    }

    private final void buildMesh() {
        float breath = (float) Math.sin(this.t * 1.7f);
        int n = this.gridX.length;
        for (int i = 0; i < n; i++) {
            float x = this.gridX[i];
            float y = this.gridY[i];
            float w = headWeight(y);
            float px = x;
            float py = y;
            if (w > 0.0f) {
                float a = this.headRot * w * 0.017453292f;
                float dx = x - this.pivotX;
                float dy = y - this.pivotY;
                px = (this.headTx * w) + ((this.pivotX + (((float) Math.cos(a)) * dx)) - (((float) Math.sin(a)) * dy));
                py = this.pivotY + (((float) Math.sin(a)) * dx) + (((float) Math.cos(a)) * dy) + (this.headTy * w);
            }
            float side = RangesKt.coerceIn((Math.abs(x - 410.0f) - 130.0f) / 260.0f, 0.0f, 1.0f);
            float low = RangesKt.coerceIn((y - 230.0f) / 200.0f, 0.0f, 1.0f);
            float px2 = px + (((float) Math.sin((this.t * 1.05f) + (0.012f * y))) * 3.2f * side * low);
            if (y > 470.0f) {
                py += 3.2f * breath * ((y - 470.0f) / (this.bh - 470.0f));
            }
            float py2 = py + browShift(x, y, 410.0f, 265.0f, this.cur[this.BROW_L], this.cur[this.INNER], 1.0f) + browShift(x, y, 535.0f, 303.0f, this.cur[this.BROW_R], this.cur[this.INNER], -1.0f);
            this.verts[i * 2] = px2;
            this.verts[(i * 2) + 1] = py2;
        }
    }

    private final float browShift(float x, float y, float cx, float cy, float raise, float inner, float innerSide) {
        float dx = x - cx;
        float dy = y - cy;
        float g = (float) Math.exp((-((dx * dx) + ((dy * dy) * 1.6f))) / 1352.0f);
        if (g < 0.01f) {
            return 0.0f;
        }
        float sideCoord = RangesKt.coerceIn(dx / 40.0f, -1.0f, 1.0f) * innerSide;
        return (-((9.0f * raise) + (8.0f * inner * sideCoord))) * g;
    }

    private final void drawBlush(final Canvas c) {
        final float b = this.cur[this.BLUSH];
        if (b < 0.02f) {
            return;
        }
        float flush = this.cur[this.FLUSH];
        final int r = ((int) (55 * flush)) + 200;
        final int g = 110 - ((int) (60 * flush));
        final int bl = 140 - ((int) (70 * flush));
        withHead(c, 380.0f, new Function0() { // from class: com.candy.assistant.AnimeAvatarView$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AnimeAvatarView.drawBlush$lambda$12(AnimeAvatarView.this, b, r, g, bl, c);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit drawBlush$lambda$12(AnimeAvatarView this$0, float $b, int $r, int $g, int $bl, Canvas $c) {
        int k = 0;
        while (k < 2) {
            float cx = k == 0 ? 345.0f : 500.0f;
            float cy = k == 0 ? 372.0f : 392.0f;
            this$0.fill.setShader(new RadialGradient(cx, cy, 54.0f, Color.argb(RangesKt.coerceIn((int) (120 * $b), 0, KotlinVersion.MAX_COMPONENT_VALUE), $r, $g, $bl), Color.argb(0, $r, $g, $bl), Shader.TileMode.CLAMP));
            $c.save();
            $c.scale(1.0f, 0.55f, cx, cy);
            $c.drawCircle(cx, cy, 54.0f, this$0.fill);
            $c.restore();
            k++;
        }
        this$0.fill.setShader(null);
        return Unit.INSTANCE;
    }

    private final void drawEye(Canvas c, Bitmap bmp, float cx, float cy, float half, float ang, boolean left) {
        float open = RangesKt.coerceIn(this.cur[this.OPEN] * this.blinkF, 0.03f, 1.4f);
        float arc = this.cur[this.ARC];
        float patchA = 1.0f - sm(arc, 0.35f, 0.75f);
        if (patchA > 0.01f) {
            c.save();
            c.translate(this.cur[this.GX] * 4.0f, this.cur[this.GY] * 3.0f);
            float[] fArr = this.cur;
            int i = this.TILT;
            c.rotate(left ? -fArr[i] : fArr[i], cx, cy);
            float sx = open > 1.0f ? ((open - 1.0f) * 0.9f) + 1.0f : 1.0f;
            c.scale(sx, open, cx, (0.18f * half) + cy);
            this.bmpPaint.setAlpha(RangesKt.coerceIn((int) (KotlinVersion.MAX_COMPONENT_VALUE * patchA), 0, KotlinVersion.MAX_COMPONENT_VALUE));
            c.drawBitmap(bmp, cx - half, cy - half, this.bmpPaint);
            this.bmpPaint.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
            c.restore();
        }
        float closed = (1.0f - sm(open, 0.1f, 0.45f)) * patchA;
        if (closed > 0.02f) {
            c.save();
            c.rotate(ang, cx, cy);
            this.stroke.setColor(this.lashColor);
            this.stroke.setAlpha(RangesKt.coerceIn((int) (KotlinVersion.MAX_COMPONENT_VALUE * closed), 0, KotlinVersion.MAX_COMPONENT_VALUE));
            this.stroke.setStrokeWidth(3.6f);
            this.path.reset();
            this.path.moveTo(cx - 36.0f, cy + 1.0f);
            this.path.quadTo(cx, cy + 12.0f, 36.0f + cx, cy + 1.0f);
            c.drawPath(this.path, this.stroke);
            c.restore();
        }
        float arcA = sm(arc, 0.35f, 0.75f);
        if (arcA > 0.02f) {
            c.save();
            c.rotate(ang, cx, cy);
            this.stroke.setColor(this.lashColor);
            this.stroke.setAlpha(RangesKt.coerceIn((int) (KotlinVersion.MAX_COMPONENT_VALUE * arcA), 0, KotlinVersion.MAX_COMPONENT_VALUE));
            this.stroke.setStrokeWidth(4.6f);
            this.path.reset();
            this.path.moveTo(cx - 34.0f, cy + 9.0f);
            this.path.quadTo(cx, cy - 16.0f, 34.0f + cx, cy + 9.0f);
            c.drawPath(this.path, this.stroke);
            c.restore();
        }
        float wet = this.cur[this.TEARS];
        if (wet > 0.05f && patchA > 0.3f && open > 0.4f) {
            this.fill.setColor(-1);
            this.fill.setAlpha((int) (200 * RangesKt.coerceAtMost(wet, 1.0f)));
            this.rect.set(cx - 12.0f, cy - 9.0f, cx - 2.0f, cy - 2.0f);
            c.drawOval(this.rect, this.fill);
            this.rect.set(6.0f + cx, 3.0f + cy, 11.0f + cx, 7.0f + cy);
            c.drawOval(this.rect, this.fill);
            this.fill.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
        }
    }

    private final float seamAt(float x) {
        if (x <= this.seamXs[0]) {
            return this.seamYs[0];
        }
        int length = this.seamXs.length;
        for (int i = 1; i < length; i++) {
            if (x <= this.seamXs[i]) {
                float f = (x - this.seamXs[i - 1]) / (this.seamXs[i] - this.seamXs[i - 1]);
                return this.seamYs[i - 1] + ((this.seamYs[i] - this.seamYs[i - 1]) * f);
            }
        }
        return this.seamYs[this.seamYs.length - 1];
    }

    private final void drawMouth(Canvas c) {
        float f;
        float f2;
        float open;
        int i;
        Bitmap art = this.mouthArt;
        if (art == null) {
            return;
        }
        float open2 = mouthOpenNow();
        float dCurve = this.cur[this.MCURVE] - 0.3f;
        float wide = this.cur[this.MWIDE] * ((((float) Math.sin(this.t * 13.0f)) * 0.08f * open2) + 1.0f);
        float gap = open2 * 9.0f;
        float f3 = 136.0f;
        float k = art.getWidth() / 136.0f;
        c.save();
        c.translate(this.mox - this.moh, this.moy - this.moh);
        c.scale((this.moh * 2.0f) / art.getWidth(), (this.moh * 2.0f) / art.getHeight());
        int i2 = 0;
        int r = 0;
        int i3 = this.mRows;
        float f4 = 68.0f;
        if (0 <= i3) {
            while (true) {
                float ty = (r * f3) / this.mRows;
                int cc = 0;
                int i4 = this.mCols;
                if (0 <= i4) {
                    while (true) {
                        float tx = (cc * f3) / this.mCols;
                        float dx = tx - f4;
                        open = open2;
                        float below = RangesKt.coerceIn(((ty - this.colSeam[cc]) / 0.8f) + 0.5f, 0.0f, 1.0f);
                        float corner = sm(Math.abs(dx), 16.0f, 44.0f);
                        f = 68.0f;
                        float px = (dx * wide) + 68.0f;
                        float py = (ty - ((dCurve * 12.0f) * corner)) + (this.colLens[cc] * gap * below);
                        int i5 = i2 + 1;
                        this.mVerts[i2] = px * k;
                        i = i5 + 1;
                        this.mVerts[i5] = py * k;
                        if (cc == i4) {
                            break;
                        }
                        cc++;
                        i2 = i;
                        f4 = 68.0f;
                        open2 = open;
                        f3 = 136.0f;
                    }
                    i2 = i;
                } else {
                    f = f4;
                    open = open2;
                }
                if (r == i3) {
                    break;
                }
                r++;
                f4 = f;
                open2 = open;
                f3 = 136.0f;
            }
        } else {
            f = 68.0f;
        }
        int r2 = this.mCols;
        float f5 = f;
        c.drawBitmapMesh(art, r2, this.mRows, this.mVerts, 0, null, 0, this.bmpPaint);
        if (gap > 0.8f) {
            this.path.reset();
            boolean first = true;
            int cc2 = 0;
            int i6 = this.mCols;
            float f6 = 0.02f;
            if (0 <= i6) {
                while (true) {
                    if (this.colLens[cc2] >= f6) {
                        float dx2 = ((cc2 * 136.0f) / this.mCols) - f5;
                        float x = ((dx2 * wide) + f5) * k;
                        f2 = 44.0f;
                        float y = ((this.colSeam[cc2] - ((dCurve * 12.0f) * sm(Math.abs(dx2), 16.0f, 44.0f))) - 0.4f) * k;
                        Path path = this.path;
                        if (first) {
                            path.moveTo(x, y);
                            first = false;
                        } else {
                            path.lineTo(x, y);
                        }
                    } else {
                        f2 = 44.0f;
                    }
                    if (cc2 == i6) {
                        break;
                    }
                    cc2++;
                    f6 = 0.02f;
                    f5 = 68.0f;
                }
            } else {
                f2 = 44.0f;
            }
            for (int cc3 = this.mCols; -1 < cc3; cc3--) {
                if (this.colLens[cc3] >= 0.02f) {
                    float dx3 = ((cc3 * 136.0f) / this.mCols) - 68.0f;
                    this.path.lineTo(((dx3 * wide) + 68.0f) * k, ((this.colSeam[cc3] - ((dCurve * 12.0f) * sm(Math.abs(dx3), 16.0f, f2))) + (this.colLens[cc3] * gap) + 0.4f) * k);
                }
            }
            this.path.close();
            this.fill.setShader(null);
            this.fill.setColor(Color.rgb(74, 10, 36));
            c.drawPath(this.path, this.fill);
            c.save();
            c.clipPath(this.path);
            float midY = (seamAt(68.0f) - ((12.0f * dCurve) * 0.0f)) * k;
            this.mouthShade.setShader(new LinearGradient(0.0f, midY - (4.0f * k), 0.0f, midY + (0.55f * gap * k), Color.argb(190, 40, 4, 20), Color.argb(0, 40, 4, 20), Shader.TileMode.CLAMP));
            c.drawRect(0.0f, midY - (6.0f * k), k * 136.0f, (gap * k) + midY + (8.0f * k), this.mouthShade);
            this.mouthShade.setShader(null);
            c.restore();
        }
        c.restore();
    }

    private final void drawTears(Canvas c) {
        float f;
        float f2;
        float a = this.cur[this.TEARS];
        if (a < 0.4f) {
            return;
        }
        float f3 = 1.0f;
        float k = RangesKt.coerceIn((a - 0.4f) / 0.6f, 0.0f, 1.0f);
        int e = 0;
        while (e < 2) {
            float ex = e == 0 ? this.elx - 8.0f : this.erx + 14.0f;
            if (e == 0) {
                f = this.ely;
                f2 = 22.0f;
            } else {
                f = this.ery;
                f2 = 26.0f;
            }
            float ey = f + f2;
            float dir = e == 0 ? -1.0f : f3;
            int i = 0;
            while (i < 3) {
                float ph = (((this.t * 0.85f) + (i * 0.34f)) + (e * 0.17f)) % f3;
                float x = (dir * ph * 12.0f) + ex;
                float y = (72.0f * ph) + ey;
                float al = (f3 - ph) * k * 0.9f;
                this.fill.setColor(Color.argb(RangesKt.coerceIn((int) (210 * al), 0, KotlinVersion.MAX_COMPONENT_VALUE), 205, 232, KotlinVersion.MAX_COMPONENT_VALUE));
                c.drawOval(new RectF(x - 3.4f, y - 5.0f, 3.4f + x, 5.0f + y), this.fill);
                i++;
                a = a;
                f3 = 1.0f;
            }
            this.stroke.setColor(Color.argb((int) (90 * k), 205, 232, KotlinVersion.MAX_COMPONENT_VALUE));
            this.stroke.setStrokeWidth(3.0f);
            c.drawLine(ex, ey, ex + (10.0f * dir), ey + 60.0f, this.stroke);
            e++;
            a = a;
            f3 = 1.0f;
        }
    }

    private final void drawFx(Canvas c) {
        int i;
        int i2;
        float f = 0.65f;
        float f2 = 300.0f;
        float f3 = 18.0f;
        int i3 = 5;
        float f4 = 7.0f;
        if (this.fx[0] > 0.03f) {
            int i4 = 0;
            while (i4 < i3) {
                float ang = (i4 * 1.37f) + (this.t * 0.4f);
                float px = (((float) Math.cos(ang)) * ((i4 * f3) + 300.0f)) + 410.0f;
                float py = ((((float) Math.sin(ang)) * ((i4 * 10.0f) + 190.0f)) + 250.0f) - 20.0f;
                float tw = (((float) Math.sin((this.t * 4.0f) + (i4 * 1.9f))) * 0.5f) + 0.5f;
                star(c, px, py, (tw * 9.0f) + f4, this.fx[0] * ((tw * 0.65f) + 0.35f), this.theme.getAccent());
                i4++;
                f4 = f4;
                i3 = i3;
                f3 = 18.0f;
            }
            i = i3;
        } else {
            i = 5;
        }
        float f5 = 22.0f;
        int i5 = 3;
        if (this.fx[1] <= 0.03f) {
            i2 = 3;
        } else {
            int i6 = 0;
            while (i6 < i5) {
                float ph = ((this.t * 0.32f) + (i6 * 0.33f)) % 1.0f;
                float x = (((float) Math.sin((ph * 6.0f) + i6)) * f5) + 620.0f;
                heart(c, x, f2 - (ph * 190.0f), (i6 * 4.0f) + 13.0f, this.fx[1] * (1.0f - ph), this.theme.getAccent3());
                i6++;
                i5 = i5;
                f5 = 22.0f;
                f2 = 300.0f;
            }
            i2 = i5;
        }
        if (this.fx[2] > 0.03f) {
            float bob = ((float) Math.sin(this.t * 2.2f)) * 6.0f;
            this.textPaint.setTextSize(78.0f);
            this.textPaint.setColor(Color.argb(RangesKt.coerceIn((int) (235 * this.fx[2]), 0, KotlinVersion.MAX_COMPONENT_VALUE), Color.red(this.theme.getAccent()), Color.green(this.theme.getAccent()), Color.blue(this.theme.getAccent())));
            c.drawText("?", 650.0f, bob + 190.0f, this.textPaint);
        }
        if (this.fx[i2] > 0.03f) {
            int i7 = 0;
            while (i7 < i2) {
                float on = (Math.max(0.0f, (float) Math.sin((this.t * 3.2f) - (i7 * 0.9f))) * f) + 0.35f;
                this.fill.setColor(Color.argb(RangesKt.coerceIn((int) (230 * this.fx[i2] * on), 0, KotlinVersion.MAX_COMPONENT_VALUE), Color.red(this.theme.getAccent2()), Color.green(this.theme.getAccent2()), Color.blue(this.theme.getAccent2())));
                c.drawCircle((i7 * 32.0f) + 600.0f, 215.0f - (i7 * 12.0f), (i7 * 1.5f) + 8.0f, this.fill);
                i7++;
                f = 0.65f;
            }
        }
        if (this.fx[4] > 0.03f) {
            float pulse = (((float) Math.sin(this.t * 9.0f)) * 0.12f) + 1.0f;
            this.stroke.setColor(Color.argb(RangesKt.coerceIn((int) (235 * this.fx[4]), 0, KotlinVersion.MAX_COMPONENT_VALUE), 240, 60, 70));
            this.stroke.setStrokeWidth(5.0f);
            c.save();
            c.translate(610.0f, 200.0f);
            c.scale(pulse, pulse);
            for (int q = 0; q < 4; q++) {
                c.save();
                c.rotate(q * 90.0f);
                this.path.reset();
                this.path.moveTo(7.0f, 7.0f);
                this.path.quadTo(7.0f, 22.0f, 22.0f, 22.0f);
                c.drawPath(this.path, this.stroke);
                c.restore();
            }
            c.restore();
        }
        if (this.fx[i] > 0.03f) {
            float y = (((float) Math.sin(this.t * 1.6f)) * 6.0f) + 255.0f;
            this.path.reset();
            this.path.moveTo(612.0f, y - 18.0f);
            this.path.quadTo(626.0f, y + 4.0f, 612.0f, 8.0f + y);
            this.path.quadTo(598.0f, y + 4.0f, 612.0f, y - 18.0f);
            this.fill.setColor(Color.argb(RangesKt.coerceIn((int) (190 * this.fx[i]), 0, KotlinVersion.MAX_COMPONENT_VALUE), 160, 215, KotlinVersion.MAX_COMPONENT_VALUE));
            c.drawPath(this.path, this.fill);
        }
    }

    private final void star(Canvas c, float x, float y, float r, float a, int color) {
        this.path.reset();
        this.path.moveTo(x, y - r);
        this.path.quadTo((r * 0.12f) + x, y - (r * 0.12f), x + r, y);
        this.path.quadTo((r * 0.12f) + x, (r * 0.12f) + y, x, y + r);
        this.path.quadTo(x - (r * 0.12f), (r * 0.12f) + y, x - r, y);
        this.path.quadTo(x - (r * 0.12f), y - (0.12f * r), x, y - r);
        this.fill.setColor(Color.argb(RangesKt.coerceIn((int) (230 * a), 0, KotlinVersion.MAX_COMPONENT_VALUE), Color.red(color), Color.green(color), Color.blue(color)));
        c.drawPath(this.path, this.fill);
    }

    private final void heart(Canvas c, float x, float y, float s, float a, int color) {
        this.path.reset();
        this.path.moveTo(x, y + (s * 0.9f));
        this.path.cubicTo(x - (s * 1.6f), y - (s * 0.2f), x - (s * 0.7f), y - (s * 1.3f), x, y - (0.4f * s));
        this.path.cubicTo((s * 0.7f) + x, y - (s * 1.3f), (s * 1.6f) + x, y - (s * 0.2f), x, y + (s * 0.9f));
        this.fill.setColor(Color.argb(RangesKt.coerceIn((int) (235 * a), 0, KotlinVersion.MAX_COMPONENT_VALUE), Color.red(color), Color.green(color), Color.blue(color)));
        c.drawPath(this.path, this.fill);
    }
}

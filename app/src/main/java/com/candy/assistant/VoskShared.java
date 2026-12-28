package com.candy.assistant;

import android.content.Context;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.vosk.Model;
import org.vosk.SpeakerModel;

/* JADX INFO: compiled from: VoskShared.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001)B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u001eJ\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u000e\u0010!\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\"\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0010\u0010#\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u001cJ2\u0010$\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020 2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001e0(R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006*"}, d2 = {"Lcom/candy/assistant/VoskShared;", "", "<init>", "()V", "SPEAKER_URL", "", "model", "Lorg/vosk/Model;", "spk", "Lorg/vosk/SpeakerModel;", "speakerPct", "", "getSpeakerPct", "()I", "setSpeakerPct", "(I)V", "speakerBusy", "", "getSpeakerBusy", "()Z", "setSpeakerBusy", "(Z)V", "speakerError", "getSpeakerError", "()Ljava/lang/String;", "setSpeakerError", "(Ljava/lang/String;)V", "ctx", "Landroid/content/Context;", "reset", "", "speakerRoot", "Ljava/io/File;", "speakerReady", "speaker", "downloadSpeaker", "downloadZip", "url", "dest", "onPct", "Lkotlin/Function1;", "CountingStream", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class VoskShared {
    public static final String SPEAKER_URL = "https://alphacephei.com/vosk/models/vosk-model-spk-0.4.zip";
    private static Model model;
    private static volatile boolean speakerBusy;
    private static SpeakerModel spk;
    public static final VoskShared INSTANCE = new VoskShared();
    private static volatile int speakerPct = -1;
    private static volatile String speakerError = "";

    private VoskShared() {
    }

    public final int getSpeakerPct() {
        return speakerPct;
    }

    public final void setSpeakerPct(int i) {
        speakerPct = i;
    }

    public final boolean getSpeakerBusy() {
        return speakerBusy;
    }

    public final void setSpeakerBusy(boolean z) {
        speakerBusy = z;
    }

    public final String getSpeakerError() {
        return speakerError;
    }

    public final void setSpeakerError(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        speakerError = str;
    }

    public final synchronized Model model(Context ctx) {
        File dir;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Model it = model;
        if (it != null) {
            return it;
        }
        File[] fileArrListFiles = new File(ctx.getApplicationContext().getFilesDir(), "vosk-model").listFiles(new FileFilter() { // from class: com.candy.assistant.VoskShared$$ExternalSyntheticLambda1
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return file.isDirectory();
            }
        });
        if (fileArrListFiles == null || (dir = (File) ArraysKt.firstOrNull(fileArrListFiles)) == null) {
            throw new IllegalStateException("model missing");
        }
        Model it2 = new Model(dir.getAbsolutePath());
        model = it2;
        return it2;
    }

    public final synchronized void reset() {
        try {
            Model model2 = model;
            if (model2 != null) {
                model2.close();
            }
        } catch (Throwable th) {
        }
        model = null;
    }

    private final File speakerRoot(Context ctx) {
        return new File(ctx.getApplicationContext().getFilesDir(), "vosk-spk");
    }

    public final boolean speakerReady(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return new File(speakerRoot(ctx), ".ok").exists();
    }

    public final synchronized SpeakerModel speaker(Context ctx) {
        File dir;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        SpeakerModel it = spk;
        if (it != null) {
            return it;
        }
        File[] fileArrListFiles = speakerRoot(ctx).listFiles(new FileFilter() { // from class: com.candy.assistant.VoskShared$$ExternalSyntheticLambda2
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return file.isDirectory();
            }
        });
        if (fileArrListFiles == null || (dir = (File) ArraysKt.firstOrNull(fileArrListFiles)) == null) {
            throw new IllegalStateException("speaker model missing");
        }
        SpeakerModel it2 = new SpeakerModel(dir.getAbsolutePath());
        spk = it2;
        return it2;
    }

    public final String downloadSpeaker(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (speakerReady(ctx)) {
            return null;
        }
        if (speakerBusy) {
            return "Voice model pehle se download ho raha hai";
        }
        speakerBusy = true;
        speakerPct = 0;
        speakerError = "";
        try {
            downloadZip(ctx, SPEAKER_URL, speakerRoot(ctx), new Function1() { // from class: com.candy.assistant.VoskShared$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VoskShared.downloadSpeaker$lambda$6(((Integer) obj).intValue());
                }
            });
            speakerPct = 100;
            speakerBusy = false;
            return null;
        } catch (Throwable e) {
            try {
                String message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getSimpleName();
                }
                Intrinsics.checkNotNull(message);
                String m = "Voice model download fail: " + StringsKt.take(message, 60) + " - internet check karo";
                speakerError = m;
                return m;
            } finally {
                speakerBusy = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit downloadSpeaker$lambda$6(int it) {
        speakerPct = it;
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: VoskShared.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\bH\u0002J\b\u0010\u0010\u001a\u00020\bH\u0016J \u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/candy/assistant/VoskShared$CountingStream;", "Ljava/io/FilterInputStream;", "src", "Ljava/io/InputStream;", "total", "", "onPct", "Lkotlin/Function1;", "", "", "<init>", "(Ljava/io/InputStream;JLkotlin/jvm/functions/Function1;)V", "n", "lastPct", "bump", "k", "read", "b", "", "off", "len", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    private static final class CountingStream extends FilterInputStream {
        private int lastPct;
        private long n;
        private final Function1<Integer, Unit> onPct;
        private final long total;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public CountingStream(InputStream src, long total, Function1<? super Integer, Unit> onPct) {
            super(src);
            Intrinsics.checkNotNullParameter(src, "src");
            Intrinsics.checkNotNullParameter(onPct, "onPct");
            this.total = total;
            this.onPct = (Function1<Integer, Unit>) onPct;
            this.lastPct = -1;
        }

        private final void bump(int k) {
            if (k <= 0 || this.total <= 0) {
                return;
            }
            this.n += (long) k;
            int p = RangesKt.coerceIn((int) ((this.n * ((long) 100)) / this.total), 0, 99);
            if (p != this.lastPct) {
                this.lastPct = p;
                this.onPct.invoke(Integer.valueOf(p));
            }
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int r = super.read();
            if (r >= 0) {
                bump(1);
            }
            return r;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] b, int off, int len) throws IOException {
            Intrinsics.checkNotNullParameter(b, "b");
            int r = super.read(b, off, len);
            if (r > 0) {
                bump(r);
            }
            return r;
        }
    }

    public final void downloadZip(Context ctx, String url, File dest, Function1<? super Integer, Unit> onPct) throws IOException {
        Throwable th;
        Throwable th2;
        String str = "getCanonicalPath(...)";
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(dest, "dest");
        Intrinsics.checkNotNullParameter(onPct, "onPct");
        if (new File(dest, ".ok").exists()) {
            return;
        }
        File $this$downloadZip_u24lambda_u247 = new File(ctx.getApplicationContext().getFilesDir(), dest.getName() + ".tmp");
        FilesKt.deleteRecursively($this$downloadZip_u24lambda_u247);
        $this$downloadZip_u24lambda_u247.mkdirs();
        OkHttpClient client = new OkHttpClient.Builder().callTimeout(0L, TimeUnit.SECONDS).readTimeout(60L, TimeUnit.SECONDS).build();
        Response responseExecute = client.newCall(new Request.Builder().url(url).build()).execute();
        try {
            Response resp = responseExecute;
            if (!resp.isSuccessful()) {
                throw new IllegalStateException("HTTP " + resp.code());
            }
            ResponseBody body = resp.body();
            if (body == null) {
                throw new IllegalStateException("empty response");
            }
            ZipInputStream zipInputStream = new ZipInputStream(new CountingStream(body.byteStream(), body.contentLength(), onPct));
            try {
                ZipInputStream zin = zipInputStream;
                int i = 0;
                ZipEntry e = zin.getNextEntry();
                while (true) {
                    ResponseBody body2 = body;
                    if (e == null) {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(zipInputStream, null);
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(responseExecute, null);
                        FilesKt.deleteRecursively(dest);
                        if (!$this$downloadZip_u24lambda_u247.renameTo(dest)) {
                            KtCompat.copyRecursively$default($this$downloadZip_u24lambda_u247, dest, true, null, 4, null);
                            FilesKt.deleteRecursively($this$downloadZip_u24lambda_u247);
                        }
                        KtCompat.writeText$default(new File(dest, ".ok"), "ok", null, 2, null);
                        return;
                    }
                    try {
                        File out = new File($this$downloadZip_u24lambda_u247, e.getName());
                        String canonicalPath = out.getCanonicalPath();
                        Intrinsics.checkNotNullExpressionValue(canonicalPath, str);
                        String canonicalPath2 = $this$downloadZip_u24lambda_u247.getCanonicalPath();
                        Intrinsics.checkNotNullExpressionValue(canonicalPath2, str);
                        String str2 = str;
                        int i2 = i;
                        if (!KtCompat.startsWith$default(canonicalPath, canonicalPath2, false, 2, (Object) null)) {
                            throw new SecurityException("bad zip entry");
                        }
                        if (e.isDirectory()) {
                            out.mkdirs();
                        } else {
                            File parentFile = out.getParentFile();
                            if (parentFile != null) {
                                parentFile.mkdirs();
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream(out);
                            try {
                                FileOutputStream it = fileOutputStream;
                                try {
                                    Long.valueOf(KtCompat.copyTo$default(zin, it, 0, 2, null));
                                    CloseableKt.closeFinally(fileOutputStream, null);
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    try {
                                        throw th2;
                                    } catch (Throwable th4) {
                                        CloseableKt.closeFinally(fileOutputStream, th2);
                                        throw th4;
                                    }
                                }
                            } catch (Throwable th5) {
                                th2 = th5;
                            }
                        }
                        e = zin.getNextEntry();
                        body = body2;
                        str = str2;
                        i = i2;
                    } catch (Throwable th6) {
                        th = th6;
                        try {
                            throw th;
                        } catch (Throwable th7) {
                            CloseableKt.closeFinally(zipInputStream, th);
                            throw th7;
                        }
                    }
                }
            } catch (Throwable th8) {
                th = th8;
            }
        } catch (Throwable th9) {
            try {
                throw th9;
            } catch (Throwable th10) {
                CloseableKt.closeFinally(responseExecute, th9);
                throw th10;
            }
        }
    }
}

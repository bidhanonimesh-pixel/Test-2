package com.candy.assistant;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BrainShare.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nJ\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\nJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0002J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nJ*\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005J\u0016\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/candy/assistant/BrainShare;", "", "<init>", "()V", "AUTHORITY", "", "MAX_COPY", "", "roots", "", "Ljava/io/File;", "c", "Landroid/content/Context;", "isServable", "", "f", "mimeOf", "servable", "uriFor", "Landroid/net/Uri;", "shareFile", "title", "targetPackage", "viewFile", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class BrainShare {
    public static final String AUTHORITY = "com.candy.assistant.brainfiles";
    public static final BrainShare INSTANCE = new BrainShare();
    private static final long MAX_COPY = 52428800;

    private BrainShare() {
    }

    private final List<File> roots(Context c) {
        Context app = c.getApplicationContext();
        ArrayList out = new ArrayList();
        try {
            out.add(app.getFilesDir().getCanonicalFile());
        } catch (Exception e) {
        }
        try {
            out.add(app.getCacheDir().getCanonicalFile());
        } catch (Exception e2) {
        }
        try {
            Iterator it = ArrayIteratorKt.iterator(app.getExternalFilesDirs(null));
            while (it.hasNext()) {
                File d = (File) it.next();
                if (d != null) {
                    out.add(d.getCanonicalFile());
                }
            }
        } catch (Exception e3) {
        }
        try {
            Iterator it2 = ArrayIteratorKt.iterator(app.getExternalCacheDirs());
            while (it2.hasNext()) {
                File d2 = (File) it2.next();
                if (d2 != null) {
                    out.add(d2.getCanonicalFile());
                }
            }
        } catch (Exception e4) {
        }
        return out;
    }

    public final boolean isServable(Context c, File f) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(f, "f");
        try {
            String p = f.getCanonicalPath();
            for (File r : roots(c)) {
                String rp = r.getPath();
                if (Intrinsics.areEqual(p, rp)) {
                    return true;
                }
                Intrinsics.checkNotNull(p);
                if (KtCompat.startsWith$default(p, rp + File.separator, false, 2, (Object) null)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:72:0x00fa A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0107 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x013b A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x013e A[ORIG_RETURN, RETURN] */
    public final String mimeOf(File f) {
        Intrinsics.checkNotNullParameter(f, "f");
        String lowerCase = FilesKt.getExtension(f).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase) {
            case "md":
                return "text/plain";
            case "apk":
                return "application/vnd.android.package-archive";
            case "csv":
                return "text/csv";
            case "gif":
                return "image/gif";
            case "htm":
                return "text/html";
            case "jpg":
                return "image/jpeg";
            case "m4a":
                return "audio/mp4";
            case "log":
                return "text/plain";
            case "mkv":
                return "video/x-matroska";
            case "mp3":
                return "audio/mpeg";
            case "mp4":
                return "video/mp4";
            case "pdf":
                return "application/pdf";
            case "png":
                return "image/png";
            case "txt":
                return "text/plain";
            case "wav":
                return "audio/wav";
            case "zip":
                return "application/zip";
            case "docx":
                return "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
            case "html":
                return "text/html";
            case "jpeg":
                return "image/jpeg";
            case "json":
                return "application/json";
            case "pptx":
                return "application/vnd.openxmlformats-officedocument.presentationml.presentation";
            case "webp":
                return "image/webp";
            case "xlsx":
                return "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
            default:
                return "application/octet-stream";
        }
    }

    private final File servable(Context c, File f) {
        try {
            File cf = f.getCanonicalFile();
            if (!cf.isFile()) {
                return null;
            }
            Intrinsics.checkNotNull(cf);
            if (isServable(c, cf)) {
                return cf;
            }
            if (cf.length() > MAX_COPY) {
                return null;
            }
            File dir = BrainCore.INSTANCE.dir(c, "share");
            File[] kids = dir.listFiles();
            if (kids != null && kids.length > 30) {
                Iterable $this$forEach$iv = CollectionsKt.take(ArraysKt.sortedWith(kids, new Comparator() { // from class: com.candy.assistant.BrainShare$servable$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(Object t, Object t2) {
                        File it = (File) t;
                        File it2 = (File) t2;
                        return ComparisonsKt.compareValues(Long.valueOf(it.lastModified()), Long.valueOf(it2.lastModified()));
                    }
                }), kids.length - 20);
                for (Object element$iv : $this$forEach$iv) {
                    File it = (File) element$iv;
                    try {
                        it.delete();
                    } catch (Exception e) {
                    }
                }
            }
            File dst = new File(dir, cf.getName());
            KtCompat.copyTo$default(cf, dst, true, 0, 4, null);
            return dst;
        } catch (Exception e2) {
            return null;
        }
    }

    public final Uri uriFor(Context c, File f) {
        String path;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(f, "f");
        try {
            path = f.getCanonicalPath();
        } catch (Exception e) {
            path = f.getAbsolutePath();
        }
        Uri uriBuild = new Uri.Builder().scheme("content").authority(AUTHORITY).encodedPath(Uri.encode(path, "/")).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public static /* synthetic */ boolean shareFile$default(BrainShare brainShare, Context context, File file, String str, String str2, int i, Object obj) {
        if ((i & 8) != 0) {
            str2 = null;
        }
        return brainShare.shareFile(context, file, str, str2);
    }

    public final boolean shareFile(Context c, File f, String title, String targetPackage) {
        boolean z;
        boolean z2;
        Intent chooser;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(f, "f");
        Intrinsics.checkNotNullParameter(title, "title");
        try {
            File s = servable(c, f);
            if (s == null) {
                return false;
            }
            Uri uri = uriFor(c, s);
            String mime = mimeOf(s);
            Intent i = new Intent("android.intent.action.SEND");
            i.setType(mime);
            i.putExtra("android.intent.extra.STREAM", uri);
            i.putExtra("android.intent.extra.SUBJECT", title);
            i.setClipData(ClipData.newRawUri(s.getName(), uri));
            i.addFlags(1);
            String str = targetPackage;
            if (str != null && !StringsKt.isBlank(str)) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                i.setPackage(targetPackage);
            }
            String str2 = targetPackage;
            if (str2 != null && !StringsKt.isBlank(str2)) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                String str3 = title;
                if (StringsKt.isBlank(str3)) {
                    str3 = "Share";
                }
                chooser = Intent.createChooser(i, str3);
            } else {
                chooser = i;
            }
            chooser.addFlags(268435457);
            c.getApplicationContext().startActivity(chooser);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public final boolean viewFile(Context c, File f) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(f, "f");
        try {
            File s = servable(c, f);
            if (s == null) {
                return false;
            }
            Uri uri = uriFor(c, s);
            Intent i = new Intent("android.intent.action.VIEW");
            i.setDataAndType(uri, INSTANCE.mimeOf(s));
            i.setClipData(ClipData.newRawUri(s.getName(), uri));
            i.addFlags(268435457);
            c.getApplicationContext().startActivity(i);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}

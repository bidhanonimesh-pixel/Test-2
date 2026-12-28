package com.candy.assistant;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import okio.Segment;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: BrainFiles.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u001a\u001a\u00020\u001bJ\u001e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\"J\b\u0010#\u001a\u00020\u0006H\u0002J\u0010\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020&H\u0002J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060\u00182\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0018\u0010(\u001a\u00020)2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\u0006H\u0002J\u0010\u0010+\u001a\u00020)2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\"\u0010,\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020&2\u0006\u0010-\u001a\u00020)H\u0002J\u0018\u0010.\u001a\u00020&2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010/\u001a\u00020\u0006H\u0002J\u0010\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0006H\u0002J\u0018\u00102\u001a\u00020\r2\u0006\u00103\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u0006H\u0002J\u0018\u00105\u001a\u00020)2\u0006\u00103\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u0006H\u0002J\u0010\u00106\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u000fH\u0002J\u0018\u00108\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"H\u0002J\u0018\u00109\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"H\u0002J\u0018\u0010:\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"H\u0002J\u0018\u0010;\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"H\u0002J\u0018\u0010<\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"H\u0002J\u0018\u0010=\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"H\u0002J\u0018\u0010>\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"H\u0002J(\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020&2\u0016\u0010B\u001a\u0012\u0012\u0004\u0012\u00020&0Cj\b\u0012\u0004\u0012\u00020&`DH\u0002J\u0018\u0010E\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"H\u0002J\u0018\u0010F\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010G\u001a\u00020\u00062\u0006\u0010H\u001a\u00020\u0006H\u0002J\u0018\u0010I\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"H\u0002J\u0018\u0010J\u001a\u00020)2\u0006\u0010K\u001a\u00020&2\u0006\u0010L\u001a\u00020&H\u0002J\u0018\u0010M\u001a\u00020&2\u0006\u0010N\u001a\u00020&2\u0006\u0010 \u001a\u00020\u0006H\u0002R#\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0017\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006O"}, d2 = {"Lcom/candy/assistant/BrainFiles;", "", "<init>", "()V", "CATEGORIES", "", "", "", "getCATEGORIES", "()Ljava/util/Map;", "PROMPT", "ACCESS_MSG", "MAX_VISITS", "", "SCAN_MS", "", "MAX_DEPTH", "MAX_RENAME", "MAX_SORT", "MAX_ZIP_ENTRIES", "MAX_BYTES", "MAX_READ", "FRIENDLY", "CATEGORY_EXTS", "", "Lkotlin/Pair;", "declarations", "Lorg/json/JSONArray;", "execute", "Lcom/candy/assistant/ActionResult;", "c", "Landroid/content/Context;", "name", "args", "Lorg/json/JSONObject;", "storageRoot", "canon", "f", "Ljava/io/File;", "ownRoots", "isOwn", "", "p", "hasStorageAccess", "checkPath", "destructive", "resolvePath", "raw", "normalize", "s", "matchScore", "q", "n", "isSubsequence", "fmtSize", "b", "findFile", "listFolder", "openFile", "readFile", "fileInfo", "renameFiles", "zipFiles", "collectFiles", "", "root", "out", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "unzipFile", "sortFolder", "categoryOf", "ext", "trashFile", "moveAny", "src", "dst", "uniqueFile", "dir", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class BrainFiles {
    private static final String ACCESS_MSG = "Shared storage ki files ke liye All files access chahiye. Settings > Apps > Candy > All files access ON karo, phir bolo.";
    private static final long MAX_BYTES = 524288000;
    private static final int MAX_DEPTH = 6;
    private static final long MAX_READ = 2097152;
    private static final int MAX_RENAME = 500;
    private static final int MAX_SORT = 2000;
    private static final int MAX_VISITS = 20000;
    private static final int MAX_ZIP_ENTRIES = 3000;
    public static final String PROMPT = "\n\nFILES: 'meri file dhoondo' -> find_file (naam ka hissa kaafi). Folder dekhna -> list_folder (downloads, documents, dcim, pictures, music, movies, root). Kholna -> open_file. Naam badalna -> rename_files: pehle confirm=false preview, user haan kahe to confirm=true. zip_files / unzip_file: compress ya extract. sort_folder: Images, Videos, Audio, Documents, Archives me sort. trash_file sirf user ke kehne par, pehle confirm; trash me jaati hai. read_file text, file_info size/date. Shared storage ke liye All files access chahiye.";
    private static final long SCAN_MS = 8000;
    public static final BrainFiles INSTANCE = new BrainFiles();
    private static final Map<String, Set<String>> CATEGORIES = MapsKt.mapOf(TuplesKt.to("files", SetsKt.setOf((Object[]) new String[]{"find_file", "list_folder", "open_file", "rename_files", "zip_files", "unzip_file", "sort_folder", "trash_file", "read_file", "file_info"})));
    private static final Map<String, String> FRIENDLY = MapsKt.mapOf(TuplesKt.to("downloads", "Download"), TuplesKt.to("documents", "Documents"), TuplesKt.to("dcim", "DCIM"), TuplesKt.to("pictures", "Pictures"), TuplesKt.to("music", "Music"), TuplesKt.to("movies", "Movies"), TuplesKt.to("root", ""), TuplesKt.to("internal", ""));
    private static final List<Pair<String, Set<String>>> CATEGORY_EXTS = CollectionsKt.listOf((Object[]) new Pair[]{new Pair("Images", SetsKt.setOf((Object[]) new String[]{"jpg", "jpeg", "png", "gif", "webp", "heic", "bmp"})), new Pair("Videos", SetsKt.setOf((Object[]) new String[]{"mp4", "mkv", "3gp", "mov", "avi", "webm"})), new Pair("Audio", SetsKt.setOf((Object[]) new String[]{"mp3", "m4a", "wav", "ogg", "aac", "flac", "opus"})), new Pair("Documents", SetsKt.setOf((Object[]) new String[]{"pdf", "doc", "docx", "txt", "md", "xls", "xlsx", "csv", "ppt", "pptx", "odt", "rtf"})), new Pair("Archives", SetsKt.setOf((Object[]) new String[]{"zip", "rar", "7z", "tar", "gz"})), new Pair("Apps", SetsKt.setOf("apk"))});

    private BrainFiles() {
    }

    public final Map<String, Set<String>> getCATEGORIES() {
        return CATEGORIES;
    }

    public final JSONArray declarations() {
        return BrainCore.INSTANCE.declList(BrainCore.INSTANCE.decl("find_file", "Find files by a part of their name (fuzzy) in shared storage or a folder.", new JSONObject().put("query", BrainCore.INSTANCE.str("Part of the file name")).put("folder", BrainCore.INSTANCE.str("Folder to search, may be empty for all storage")), CollectionsKt.listOf("query")), BrainCore.INSTANCE.decl("list_folder", "List the files and folders in a phone folder.", new JSONObject().put("path", BrainCore.INSTANCE.str("Folder name (downloads, dcim, root ...) or path")), CollectionsKt.listOf("path")), BrainCore.INSTANCE.decl("open_file", "Open a file in the phone's app for it.", new JSONObject().put("path", BrainCore.INSTANCE.str("File path or friendly folder + name")), CollectionsKt.listOf("path")), BrainCore.INSTANCE.decl("rename_files", "Batch rename files in a folder to prefix_001 style. Preview first, then confirm.", new JSONObject().put("folder", BrainCore.INSTANCE.str("Folder path")).put("prefix", BrainCore.INSTANCE.str("New name prefix, for example photo")).put("start", BrainCore.INSTANCE.m46int("First number, default 1")).put("confirm", BrainCore.INSTANCE.bool("false = preview only, true = rename")), CollectionsKt.listOf((Object[]) new String[]{"folder", "prefix"})), BrainCore.INSTANCE.decl("zip_files", "Zip a file or folder into a .zip next to it.", new JSONObject().put("path", BrainCore.INSTANCE.str("File or folder path")).put("name", BrainCore.INSTANCE.str("Zip file name, may be empty")), CollectionsKt.listOf("path")), BrainCore.INSTANCE.decl("unzip_file", "Extract a .zip file into a folder.", new JSONObject().put("path", BrainCore.INSTANCE.str("Zip file path")).put("dest", BrainCore.INSTANCE.str("Destination folder, may be empty")), CollectionsKt.listOf("path")), BrainCore.INSTANCE.decl("sort_folder", "Move files in a folder into Images, Videos, Audio, Documents, Archives, Apps, Other.", new JSONObject().put("path", BrainCore.INSTANCE.str("Folder path")), CollectionsKt.listOf("path")), BrainCore.INSTANCE.decl("trash_file", "Move a file or folder to the trash. Only when the user clearly asks.", new JSONObject().put("path", BrainCore.INSTANCE.str("File or folder path")), CollectionsKt.listOf("path")), BrainCore.INSTANCE.decl("read_file", "Read the text of a plain text file (txt, md, csv, json, html, code).", new JSONObject().put("path", BrainCore.INSTANCE.str("File path")).put("max_chars", BrainCore.INSTANCE.m46int("Max characters, default 6000")), CollectionsKt.listOf("path")), BrainCore.INSTANCE.decl("file_info", "Show a file's or folder's size, type, date and location.", new JSONObject().put("path", BrainCore.INSTANCE.str("File or folder path")), CollectionsKt.listOf("path")));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ActionResult execute(Context c, String name, JSONObject args) {
        ActionResult actionResultFileInfo;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            switch (name.hashCode()) {
                case -1906180573:
                    actionResultFileInfo = !name.equals("trash_file") ? BrainCore.INSTANCE.fail("Unknown files action: " + name) : trashFile(c, args);
                    break;
                case -1316604527:
                    if (name.equals("file_info")) {
                        actionResultFileInfo = fileInfo(c, args);
                    }
                    break;
                case -1113857403:
                    if (name.equals("read_file")) {
                        actionResultFileInfo = readFile(c, args);
                    }
                    break;
                case 86907695:
                    if (name.equals("list_folder")) {
                        actionResultFileInfo = listFolder(c, args);
                    }
                    break;
                case 278747097:
                    if (name.equals("zip_files")) {
                        actionResultFileInfo = zipFiles(c, args);
                    }
                    break;
                case 309554742:
                    if (name.equals("rename_files")) {
                        actionResultFileInfo = renameFiles(c, args);
                    }
                    break;
                case 429679682:
                    if (name.equals("find_file")) {
                        actionResultFileInfo = findFile(c, args);
                    }
                    break;
                case 1021523503:
                    if (name.equals("sort_folder")) {
                        actionResultFileInfo = sortFolder(c, args);
                    }
                    break;
                case 1396672883:
                    if (name.equals("unzip_file")) {
                        actionResultFileInfo = unzipFile(c, args);
                    }
                    break;
                case 1545922129:
                    if (name.equals("open_file")) {
                        actionResultFileInfo = openFile(c, args);
                    }
                    break;
                default:
                    break;
            }
            return actionResultFileInfo;
        } catch (Throwable e) {
            BrainCore brainCore = BrainCore.INSTANCE;
            String simpleName = e.getClass().getSimpleName();
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            return brainCore.fail("Kaam nahi hua (" + simpleName + ": " + StringsKt.take(message, 120) + "). User ko batao.");
        }
    }

    private final String storageRoot() {
        try {
            return Environment.getExternalStorageDirectory().getCanonicalPath();
        } catch (Exception e) {
            return "/storage/emulated/0";
        }
    }

    private final String canon(File f) {
        try {
            return f.getCanonicalPath();
        } catch (Exception e) {
            return f.getAbsolutePath();
        }
    }

    private final List<String> ownRoots(Context c) {
        Context app = c.getApplicationContext();
        ArrayList out = new ArrayList();
        File filesDir = app.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        out.add(canon(filesDir));
        File cacheDir = app.getCacheDir();
        Intrinsics.checkNotNullExpressionValue(cacheDir, "getCacheDir(...)");
        out.add(canon(cacheDir));
        out.add(canon(BrainCore.INSTANCE.docsDir(c)));
        try {
            Iterator it = ArrayIteratorKt.iterator(app.getExternalFilesDirs(null));
            while (it.hasNext()) {
                File d = (File) it.next();
                if (d != null) {
                    out.add(canon(d));
                }
            }
        } catch (Exception e) {
        }
        return out;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d  */
    private final boolean isOwn(Context c, String p) {
        boolean z;
        Iterable $this$any$iv = ownRoots(c);
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            if (Intrinsics.areEqual(p, it)) {
                z = true;
            } else {
                if (StringsKt.startsWith$default(p, it + File.separator, false, 2, (Object) null)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    private final boolean hasStorageAccess(Context c) {
        if (Build.VERSION.SDK_INT >= 30) {
            return Environment.isExternalStorageManager();
        }
        return c.getApplicationContext().checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0;
    }

    private final String checkPath(Context c, File f, boolean destructive) {
        String p = canon(f);
        if (isOwn(c, p)) {
            return null;
        }
        String root = storageRoot();
        boolean inShared = Intrinsics.areEqual(p, root) || StringsKt.startsWith$default(p, new StringBuilder().append(root).append("/").toString(), false, 2, (Object) null);
        if (!inShared) {
            return "Ye jagah Candy ki allowed list me nahi hai (system ya kisi app ka private folder): " + p;
        }
        if (Intrinsics.areEqual(p, root + "/Android") || StringsKt.startsWith$default(p, root + "/Android/", false, 2, (Object) null)) {
            return "Android folder (app data) ko Candy nahi chhedta.";
        }
        if (destructive && Intrinsics.areEqual(p, root)) {
            return "Ye poora phone storage hai, ise nahi chhedunga. Kisi folder ka naam bolo.";
        }
        if (hasStorageAccess(c)) {
            return null;
        }
        return ACCESS_MSG;
    }

    private final File resolvePath(Context c, String raw) {
        String strSubstring;
        String strSubstring2;
        String s = StringsKt.trim(StringsKt.trim((CharSequence) raw).toString(), Typography.quote);
        int slash = StringsKt.indexOf$default((CharSequence) s, '/', 0, false, 6, (Object) null);
        if (slash >= 0) {
            strSubstring = s.substring(0, slash);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = s;
        }
        String first = strSubstring.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(first, "toLowerCase(...)");
        String mapped = FRIENDLY.get(first);
        if (mapped != null && !StringsKt.startsWith$default(s, "/", false, 2, (Object) null)) {
            if (slash >= 0) {
                strSubstring2 = s.substring(slash + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            } else {
                strSubstring2 = "";
            }
            String rest = strSubstring2;
            File base = mapped.length() == 0 ? new File(storageRoot()) : new File(storageRoot(), mapped);
            return rest.length() == 0 ? base : new File(base, rest);
        }
        File f = new File(s);
        return f.isAbsolute() ? f : new File(BrainCore.INSTANCE.docsDir(c), s);
    }

    private final String normalize(String s) {
        String lowerCase = s.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.trim((CharSequence) new Regex("[^\\p{L}\\p{N}]+").replace(lowerCase, " ")).toString();
    }

    private final int matchScore(String q, String n) {
        boolean z = true;
        if (!(q.length() == 0)) {
            if (!(n.length() == 0)) {
                if (Intrinsics.areEqual(n, q)) {
                    return 100;
                }
                if (StringsKt.contains$default((CharSequence) n, (CharSequence) q, false, 2, (Object) null)) {
                    return 70;
                }
                Iterable $this$filter$iv = StringsKt.split$default((CharSequence) q, new String[]{" "}, false, 0, 6, (Object) null);
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    String it = (String) element$iv$iv;
                    if (it.length() > 0) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                Iterable toks = (List) destination$iv$iv;
                if (!((Collection) toks).isEmpty()) {
                    Iterable $this$all$iv = toks;
                    if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
                        for (Object element$iv : $this$all$iv) {
                            String it2 = (String) element$iv;
                            if (!StringsKt.contains$default((CharSequence) n, (CharSequence) it2, false, 2, (Object) null)) {
                                z = false;
                                break;
                            }
                        }
                    }
                    if (z) {
                        return 50;
                    }
                }
                String squeezed = StringsKt.replace$default(q, " ", "", false, 4, (Object) null);
                return (squeezed.length() < 4 || !isSubsequence(squeezed, StringsKt.replace$default(n, " ", "", false, 4, (Object) null))) ? 0 : 25;
            }
        }
        return 0;
    }

    private final boolean isSubsequence(String q, String n) {
        int i = 0;
        int length = n.length();
        for (int i2 = 0; i2 < length; i2++) {
            char ch = n.charAt(i2);
            if (i < q.length() && ch == q.charAt(i)) {
                i++;
            }
        }
        return i == q.length();
    }

    private final String fmtSize(long b) {
        if (b < 1048576) {
            return (b / ((long) Segment.SHARE_MINIMUM)) + " KB";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(b / 1048576.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final ActionResult findFile(Context c, JSONObject args) {
        String q = normalize(BrainCore.INSTANCE.clean(args.optString("query"), 120));
        int i = 0;
        if (q.length() == 0) {
            return BrainCore.INSTANCE.fail("File ka naam ya uska koi hissa bolo.");
        }
        String strOptString = args.optString("folder");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String folderArg = StringsKt.trim((CharSequence) strOptString).toString();
        List<File> roots = StringsKt.isBlank(folderArg) ? CollectionsKt.listOf((Object[]) new File[]{new File(storageRoot()), BrainCore.INSTANCE.docsDir(c)}) : CollectionsKt.listOf(resolvePath(c, folderArg));
        for (File r : roots) {
            if (!r.isDirectory()) {
                return BrainCore.INSTANCE.fail("Folder nahi mila: " + r.getPath());
            }
            String problem = checkPath(c, r, false);
            if (problem != null) {
                return BrainCore.INSTANCE.fail(problem);
            }
        }
        long deadline = System.currentTimeMillis() + SCAN_MS;
        ArrayList hits = new ArrayList();
        int visited = 0;
        for (File root : roots) {
            ArrayList stack = new ArrayList();
            stack.add(new Pair(root, Integer.valueOf(i)));
            while (!stack.isEmpty() && visited < MAX_VISITS && System.currentTimeMillis() < deadline) {
                Object objRemove = stack.remove(stack.size() - 1);
                Intrinsics.checkNotNullExpressionValue(objRemove, "removeAt(...)");
                Pair top = (Pair) objRemove;
                File[] kids = ((File) top.getFirst()).listFiles();
                if (kids != null) {
                    int length = kids.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            i = 0;
                            deadline = deadline;
                            break;
                        }
                        File k = kids[i2];
                        visited++;
                        String folderArg2 = folderArg;
                        if (visited >= MAX_VISITS) {
                            i = 0;
                            folderArg = folderArg2;
                            deadline = deadline;
                            break;
                        }
                        String name = k.getName();
                        int i3 = length;
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        List roots2 = roots;
                        File[] kids2 = kids;
                        long deadline2 = deadline;
                        if (!StringsKt.startsWith$default(name, ".", false, 2, (Object) null) && !Intrinsics.areEqual(k.getName(), "Android")) {
                            String name2 = k.getName();
                            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                            int score = matchScore(q, normalize(name2));
                            if (score > 0) {
                                hits.add(new Pair(Integer.valueOf(score), k));
                            }
                            if (k.isDirectory() && ((Number) top.getSecond()).intValue() < 6) {
                                stack.add(new Pair(k, Integer.valueOf(((Number) top.getSecond()).intValue() + 1)));
                            }
                        }
                        i2++;
                        folderArg = folderArg2;
                        length = i3;
                        roots = roots2;
                        kids = kids2;
                        deadline = deadline2;
                    }
                } else {
                    i = 0;
                }
            }
            i = i;
            folderArg = folderArg;
            roots = roots;
            deadline = deadline;
        }
        int i4 = i;
        if (hits.isEmpty()) {
            return BrainCore.INSTANCE.fail("Is naam se koi file nahi mili. Dusra naam ya folder bolo.");
        }
        final Comparator comparator = new Comparator() { // from class: com.candy.assistant.BrainFiles$findFile$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Pair it = (Pair) t2;
                Comparable comparable = (Comparable) it.getFirst();
                Pair it2 = (Pair) t;
                return ComparisonsKt.compareValues(comparable, (Comparable) it2.getFirst());
            }
        };
        CollectionsKt.sortWith(hits, new Comparator() { // from class: com.candy.assistant.BrainFiles$findFile$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                Pair it = (Pair) t2;
                Long lValueOf = Long.valueOf(((File) it.getSecond()).lastModified());
                Pair it2 = (Pair) t;
                return ComparisonsKt.compareValues(lValueOf, Long.valueOf(((File) it2.getSecond()).lastModified()));
            }
        });
        StringBuilder sb = new StringBuilder();
        List<Pair> shown = CollectionsKt.take(hits, 8);
        int i5 = i4;
        for (Pair h : shown) {
            int i6 = i5;
            i5++;
            sb.append(i6 + 1).append(". ").append(BrainCore.INSTANCE.clean(((File) h.getSecond()).getName(), 100)).append(" -> ").append(((File) h.getSecond()).getPath());
            sb.append(((File) h.getSecond()).isFile() ? " (" + (((File) h.getSecond()).length() / ((long) Segment.SHARE_MINIMUM)) + " KB)" : " (folder)").append('\n');
        }
        BrainCore brainCore = BrainCore.INSTANCE;
        int size = hits.size();
        int size2 = shown.size();
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return brainCore.ok(size + " mili, top " + size2 + ":\n" + StringsKt.trim((CharSequence) string).toString() + "\nUser ko batao; kholne ke liye open_file.");
    }

    private final ActionResult listFolder(Context c, JSONObject args) {
        String raw = args.optString("path");
        Intrinsics.checkNotNull(raw);
        File dir = resolvePath(c, raw);
        if (!dir.isDirectory()) {
            return BrainCore.INSTANCE.fail("Folder nahi mila: " + raw + ". Naam bolo jaise downloads, documents, dcim, pictures.");
        }
        String problem = checkPath(c, dir, false);
        if (problem != null) {
            return BrainCore.INSTANCE.fail(problem);
        }
        File[] fileArrListFiles = dir.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        Collection destination$iv$iv = new ArrayList();
        File[] fileArr = fileArrListFiles;
        int length = fileArr.length;
        int i = 0;
        while (i < length) {
            File file = fileArr[i];
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            String raw2 = raw;
            if (!StringsKt.startsWith$default(name, ".", false, 2, (Object) null)) {
                destination$iv$iv.add(file);
            }
            i++;
            raw = raw2;
        }
        final Comparator comparator = new Comparator() { // from class: com.candy.assistant.BrainFiles$listFolder$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                File it = (File) t;
                Boolean boolValueOf = Boolean.valueOf(!it.isDirectory());
                File it2 = (File) t2;
                return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(!it2.isDirectory()));
            }
        };
        List kids = CollectionsKt.sortedWith((List) destination$iv$iv, new Comparator() { // from class: com.candy.assistant.BrainFiles$listFolder$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                File it = (File) t;
                String name2 = it.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                String lowerCase = name2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                File it2 = (File) t2;
                String name3 = it2.getName();
                Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                String lowerCase2 = name3.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return ComparisonsKt.compareValues(lowerCase, lowerCase2);
            }
        });
        if (kids.isEmpty()) {
            return BrainCore.INSTANCE.ok(dir.getName() + " folder khaali hai.");
        }
        StringBuilder sb = new StringBuilder();
        for (File k : CollectionsKt.take(kids, 80)) {
            if (k.isDirectory()) {
                sb.append("[folder] ").append(BrainCore.INSTANCE.clean(k.getName(), 80)).append('\n');
            } else {
                sb.append(BrainCore.INSTANCE.clean(k.getName(), 80)).append(" (").append(k.length() / ((long) Segment.SHARE_MINIMUM)).append(" KB)\n");
            }
        }
        String more = kids.size() > 80 ? " (pehle 80 dikha rahe hain)" : "";
        BrainCore brainCore = BrainCore.INSTANCE;
        String name2 = dir.getName();
        int size = kids.size();
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return brainCore.ok(name2 + ": " + size + " items" + more + "\n" + StringsKt.trim((CharSequence) string).toString());
    }

    private final ActionResult openFile(Context c, JSONObject args) {
        String strOptString = args.optString("path");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        File f = resolvePath(c, strOptString);
        if (!f.exists()) {
            return BrainCore.INSTANCE.fail("File nahi mili: " + args.optString("path") + ". Naam ya folder dobara bolo.");
        }
        String problem = checkPath(c, f, false);
        if (problem != null) {
            return BrainCore.INSTANCE.fail(problem);
        }
        if (BrainShare.INSTANCE.viewFile(c, f)) {
            return BrainCore.INSTANCE.ok(f.getName() + " khul raha hai.");
        }
        return BrainCore.INSTANCE.fail(f.getName() + " ke liye phone me app nahi mila.");
    }

    private final ActionResult readFile(Context c, JSONObject args) throws IOException {
        byte[] bArrCopyOf;
        byte it;
        String strOptString = args.optString("path");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        File f = resolvePath(c, strOptString);
        if (!f.isFile()) {
            return BrainCore.INSTANCE.fail("File nahi mili: " + args.optString("path") + ".");
        }
        boolean z = false;
        String problem = checkPath(c, f, false);
        if (problem != null) {
            return BrainCore.INSTANCE.fail(problem);
        }
        int max = RangesKt.coerceIn(args.optInt("max_chars", 6000), MAX_RENAME, 12000);
        FileInputStream fileInputStream = new FileInputStream(f);
        try {
            FileInputStream ins = fileInputStream;
            byte[] buf = new byte[(int) Math.min(f.length(), MAX_READ)];
            int n = ins.read(buf);
            if (n <= 0) {
                bArrCopyOf = new byte[0];
            } else {
                bArrCopyOf = Arrays.copyOf(buf, n);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            }
            CloseableKt.closeFinally(fileInputStream, null);
            byte[] bytes = bArrCopyOf;
            Iterable $this$any$iv = ArraysKt.take(bytes, 1000);
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                for (Object element$iv : $this$any$iv) {
                    byte it2 = ((Number) element$iv).byteValue();
                    if (it2 != 0) {
                        it = 0;
                    } else {
                        it = 1;
                    }
                    if (it != 0) {
                        z = true;
                        break;
                    }
                }
            }
            if (z) {
                return BrainCore.INSTANCE.fail("Ye binary file hai (photo, video, PDF ...). PDF ya Word ke liye read_document use karo.");
            }
            BrainCore brainCore = BrainCore.INSTANCE;
            BrainCore brainCore2 = BrainCore.INSTANCE;
            String name = f.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return brainCore.ok(brainCore2.untrusted(name, new String(bytes, Charsets.UTF_8), max));
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }

    private final ActionResult fileInfo(Context c, JSONObject args) {
        String strOptString = args.optString("path");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        File f = resolvePath(c, strOptString);
        if (!f.exists()) {
            return BrainCore.INSTANCE.fail("File ya folder nahi mila: " + args.optString("path") + ".");
        }
        String problem = checkPath(c, f, false);
        if (problem != null) {
            return BrainCore.INSTANCE.fail(problem);
        }
        SimpleDateFormat fmt = new SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.ENGLISH);
        StringBuilder sb = new StringBuilder();
        sb.append("Naam: ").append(BrainCore.INSTANCE.clean(f.getName(), 120)).append('\n');
        sb.append("Path: ").append(f.getPath()).append('\n');
        if (f.isDirectory()) {
            StringBuilder sbAppend = sb.append("Type: folder, ");
            File[] fileArrListFiles = f.listFiles();
            sbAppend.append(fileArrListFiles != null ? fileArrListFiles.length : 0).append(" items\n");
        } else {
            sb.append("Type: ").append(BrainShare.INSTANCE.mimeOf(f)).append('\n');
            sb.append("Size: ").append(fmtSize(f.length())).append('\n');
        }
        sb.append("Akhri badlav: ").append(fmt.format(new Date(f.lastModified())));
        BrainCore brainCore = BrainCore.INSTANCE;
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return brainCore.ok(string);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0084  */
    private final ActionResult renameFiles(Context c, JSONObject args) {
        String prefix;
        boolean z;
        boolean z2;
        String strOptString = args.optString("folder");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        File dir = resolvePath(c, strOptString);
        if (!dir.isDirectory()) {
            return BrainCore.INSTANCE.fail("Folder nahi mila: " + args.optString("folder") + ".");
        }
        String problem = checkPath(c, dir, true);
        if (problem != null) {
            return BrainCore.INSTANCE.fail(problem);
        }
        File[] fileArrListFiles = dir.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        Collection destination$iv$iv = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.isFile()) {
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (StringsKt.startsWith$default(name, ".", false, 2, (Object) null)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            } else {
                z2 = false;
            }
            if (z2) {
                destination$iv$iv.add(file);
            }
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv;
        List<File> files = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.candy.assistant.BrainFiles$renameFiles$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                File it = (File) t;
                String name2 = it.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                String lowerCase = name2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                File it2 = (File) t2;
                String name3 = it2.getName();
                Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                String lowerCase2 = name3.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return ComparisonsKt.compareValues(lowerCase, lowerCase2);
            }
        });
        if (files.isEmpty()) {
            return BrainCore.INSTANCE.fail("Is folder me rename karne layak file nahi hai.");
        }
        if (files.size() > MAX_RENAME) {
            return BrainCore.INSTANCE.fail("Ek baar me 500 file tak hi, is folder me " + files.size() + " hain. Chhota folder chuno.");
        }
        String strReplace = new Regex("[\\\\/:*?\"<>|]").replace(BrainCore.INSTANCE.clean(args.optString("prefix"), 40), "_");
        if (StringsKt.isBlank(strReplace)) {
            strReplace = "file";
        }
        String prefix2 = strReplace;
        int start = RangesKt.coerceAtLeast(args.optInt("start", 1), 0);
        int width = Math.max(2, String.valueOf((files.size() + start) - 1).length());
        ArrayList<Pair> plan = new ArrayList();
        int i = 0;
        for (File f : files) {
            int i2 = i;
            i++;
            Intrinsics.checkNotNull(f);
            String ext = FilesKt.getExtension(f).length() == 0 ? "" : "." + FilesKt.getExtension(f);
            int start2 = start;
            String num = StringsKt.padStart(String.valueOf(start + i2), width, '0');
            plan.add(new Pair(f, prefix2 + "_" + num + ext));
            start = start2;
            problem = problem;
        }
        Iterator it = plan.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Pair p = (Pair) next;
            if (!Intrinsics.areEqual(p.getSecond(), ((File) p.getFirst()).getName()) && new File(dir, (String) p.getSecond()).exists()) {
                List $this$none$iv = files;
                if (($this$none$iv instanceof Collection) && $this$none$iv.isEmpty()) {
                    prefix = prefix2;
                    z = true;
                } else {
                    Iterator it2 = $this$none$iv.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            prefix = prefix2;
                            z = true;
                            break;
                        }
                        Object element$iv = it2.next();
                        File it3 = (File) element$iv;
                        prefix = prefix2;
                        if (Intrinsics.areEqual(it3.getName(), p.getSecond())) {
                            z = false;
                            break;
                        }
                        prefix2 = prefix;
                    }
                }
                if (z) {
                    return BrainCore.INSTANCE.fail(p.getSecond() + " naam ki file pehle se hai. Dusra prefix ya start number bolo.");
                }
                prefix2 = prefix;
            }
        }
        int i3 = 0;
        if (!args.optBoolean("confirm", false)) {
            return BrainCore.INSTANCE.ok("Preview: " + files.size() + " file ka naam badlega. Jaise '" + ((File) ((Pair) plan.get(0)).getFirst()).getName() + "' -> '" + ((Pair) plan.get(0)).getSecond() + "'. Abhi kuch nahi badla. User haan kahe to confirm=true ke saath phir call karo.");
        }
        ArrayList temps = new ArrayList();
        for (Pair p2 : plan) {
            int i4 = i3;
            i3++;
            File tmp = new File(dir, "__candy_tmp_" + i4);
            if (!((File) p2.getFirst()).renameTo(tmp)) {
                return BrainCore.INSTANCE.fail("Rename ruk gaya: " + ((File) p2.getFirst()).getName() + " badal nahi paya. Folder check karo.");
            }
            temps.add(new Pair(tmp, new File(dir, (String) p2.getSecond())));
        }
        int done = 0;
        Iterator it4 = temps.iterator();
        Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
        while (it4.hasNext()) {
            Object next2 = it4.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            Pair t = (Pair) next2;
            if (((File) t.getFirst()).renameTo((File) t.getSecond())) {
                done++;
            }
        }
        return BrainCore.INSTANCE.ok(done + " file ka naam badal gaya in folder me. Chhote vakya me batao.");
    }

    private final ActionResult zipFiles(Context c, JSONObject args) throws Exception {
        Throwable th;
        Throwable th2;
        String strOptString = args.optString("path");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        File src = resolvePath(c, strOptString);
        if (!src.exists()) {
            return BrainCore.INSTANCE.fail("File ya folder nahi mila: " + args.optString("path") + ".");
        }
        String problem = checkPath(c, src, false);
        if (problem != null) {
            return BrainCore.INSTANCE.fail(problem);
        }
        File parent = src.getAbsoluteFile().getParentFile();
        if (parent == null) {
            return BrainCore.INSTANCE.fail("Ye file ka folder nahi pata chal raha.");
        }
        String given = new Regex("[\\\\/:*?\"<>|]").replace(BrainCore.INSTANCE.clean(args.optString("name"), 80), "_");
        String base = StringsKt.isBlank(given) ? src.getName() : given;
        Intrinsics.checkNotNull(base);
        String lowerCase = base.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String zipName = StringsKt.endsWith$default(lowerCase, ".zip", false, 2, (Object) null) ? base : base + ".zip";
        ArrayList<File> arrayList = new ArrayList<>();
        if (src.isDirectory()) {
            collectFiles(src, arrayList);
        } else {
            arrayList.add(src);
        }
        if (arrayList.isEmpty()) {
            return BrainCore.INSTANCE.fail("Zip karne ke liye file nahi mili.");
        }
        if (arrayList.size() >= MAX_ZIP_ENTRIES) {
            return BrainCore.INSTANCE.fail("Itni saari files (3000 tak) ek zip me nahi ho sakti. Chhota folder chuno.");
        }
        long total = 0;
        Iterator<File> it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            File f = it.next();
            Intrinsics.checkNotNullExpressionValue(f, "next(...)");
            total += f.length();
        }
        if (total > MAX_BYTES) {
            return BrainCore.INSTANCE.fail("Itna bada hai (" + fmtSize(total) + "). 500 MB se chhota folder ya file chuno.");
        }
        Intrinsics.checkNotNull(zipName);
        File out = uniqueFile(parent, zipName);
        try {
            try {
                ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(out));
                try {
                    ZipOutputStream zos = zipOutputStream;
                    Iterator<File> it2 = arrayList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        File next = it2.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        File f2 = next;
                        Iterator<File> it3 = it2;
                        String rel = FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo(f2, parent));
                        File src2 = src;
                        try {
                            zos.putNextEntry(new ZipEntry(rel));
                            FileInputStream fileInputStream = new FileInputStream(f2);
                            try {
                                FileInputStream ins = fileInputStream;
                                try {
                                    String problem2 = problem;
                                    String given2 = given;
                                    String base2 = base;
                                    try {
                                        ByteStreamsKt.copyTo$default(ins, zos, 0, 2, null);
                                        try {
                                            CloseableKt.closeFinally(fileInputStream, null);
                                            zos.closeEntry();
                                            given = given2;
                                            base = base2;
                                            it2 = it3;
                                            src = src2;
                                            problem = problem2;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            try {
                                                throw th;
                                            } catch (Throwable th4) {
                                                CloseableKt.closeFinally(zipOutputStream, th);
                                                throw th4;
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        th2 = th5;
                                        try {
                                            throw th2;
                                        } catch (Throwable th6) {
                                            CloseableKt.closeFinally(fileInputStream, th2);
                                            throw th6;
                                        }
                                    }
                                } catch (Throwable th7) {
                                    th2 = th7;
                                }
                            } catch (Throwable th8) {
                                th2 = th8;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(zipOutputStream, null);
                    return BrainCore.INSTANCE.ok("Zip ban gaya: " + out.getName() + ", " + arrayList.size() + " file, " + fmtSize(out.length()) + ". Folder: " + parent.getPath());
                } catch (Throwable th10) {
                    th = th10;
                }
            } catch (Exception e) {
                e = e;
                out.delete();
                throw e;
            }
        } catch (Exception e2) {
            e = e2;
            out.delete();
            throw e;
        }
    }

    private final void collectFiles(File root, ArrayList<File> out) {
        ArrayList stack = new ArrayList();
        stack.add(root);
        while (!stack.isEmpty() && out.size() < MAX_ZIP_ENTRIES) {
            Object objRemove = stack.remove(stack.size() - 1);
            Intrinsics.checkNotNullExpressionValue(objRemove, "removeAt(...)");
            File d = (File) objRemove;
            File[] kids = d.listFiles();
            if (kids != null) {
                for (File k : kids) {
                    String name = k.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (!StringsKt.startsWith$default(name, ".", false, 2, (Object) null)) {
                        if (k.isDirectory()) {
                            stack.add(k);
                        } else if (k.isFile()) {
                            out.add(k);
                        }
                    }
                }
            }
        }
    }

    private final ActionResult unzipFile(Context c, JSONObject args) throws IOException {
        Throwable th;
        Throwable th2;
        Throwable th3;
        String strOptString = args.optString("path");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        File zip = resolvePath(c, strOptString);
        if (!zip.isFile()) {
            return BrainCore.INSTANCE.fail("Zip file nahi mili: " + args.optString("path") + ".");
        }
        String problem = checkPath(c, zip, false);
        if (problem != null) {
            return BrainCore.INSTANCE.fail(problem);
        }
        String strOptString2 = args.optString("dest");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String destArg = StringsKt.trim((CharSequence) strOptString2).toString();
        File dest = StringsKt.isBlank(destArg) ? new File(zip.getAbsoluteFile().getParentFile(), FilesKt.getNameWithoutExtension(zip)) : resolvePath(c, destArg);
        String destProblem = checkPath(c, dest, true);
        if (destProblem != null) {
            return BrainCore.INSTANCE.fail(destProblem);
        }
        dest.mkdirs();
        String destCanon = canon(dest);
        int count = 0;
        long bytes = 0;
        try {
            try {
                ZipFile zipFile = new ZipFile(zip);
                try {
                    ZipFile zf = zipFile;
                    Enumeration<? extends ZipEntry> enumerationEntries = zf.entries();
                    while (enumerationEntries.hasMoreElements()) {
                        ZipEntry e = enumerationEntries.nextElement();
                        File out = new File(dest, e.getName());
                        String oc = INSTANCE.canon(out);
                        if (!Intrinsics.areEqual(oc, destCanon)) {
                            try {
                                try {
                                    if (!StringsKt.startsWith$default(oc, destCanon + File.separator, false, 2, (Object) null)) {
                                        throw new SecurityException("zip-slip");
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                            }
                            try {
                                throw th;
                            } catch (Throwable th6) {
                                CloseableKt.closeFinally(zipFile, th);
                                throw th6;
                            }
                        }
                        try {
                            if (!e.isDirectory()) {
                                count++;
                                if (count > MAX_ZIP_ENTRIES) {
                                    throw new IllegalStateException("limit");
                                }
                                File parentFile = out.getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                }
                                ZipEntry e2 = e;
                                InputStream inputStream = zf.getInputStream(e2);
                                try {
                                    InputStream ins = inputStream;
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(out);
                                        try {
                                            FileOutputStream fos = fileOutputStream;
                                            try {
                                                byte[] buf = new byte[65536];
                                                while (true) {
                                                    ZipEntry e3 = e2;
                                                    InputStream ins2 = ins;
                                                    try {
                                                        int n = ins2.read(buf);
                                                        ins = ins2;
                                                        if (n >= 0) {
                                                            String destProblem2 = destProblem;
                                                            String destCanon2 = destCanon;
                                                            bytes += (long) n;
                                                            if (bytes > MAX_BYTES) {
                                                                throw new IllegalStateException("limit");
                                                            }
                                                            try {
                                                                fos.write(buf, 0, n);
                                                                e2 = e3;
                                                                destProblem = destProblem2;
                                                                destCanon = destCanon2;
                                                            } catch (Throwable th7) {
                                                                th3 = th7;
                                                            }
                                                            th3 = th7;
                                                            try {
                                                                throw th3;
                                                            } catch (Throwable th8) {
                                                                CloseableKt.closeFinally(fileOutputStream, th3);
                                                                throw th8;
                                                            }
                                                        }
                                                        String destProblem3 = destProblem;
                                                        String destCanon3 = destCanon;
                                                        Unit unit = Unit.INSTANCE;
                                                        try {
                                                            CloseableKt.closeFinally(fileOutputStream, null);
                                                            Unit unit2 = Unit.INSTANCE;
                                                            try {
                                                                CloseableKt.closeFinally(inputStream, null);
                                                                destProblem = destProblem3;
                                                                destCanon = destCanon3;
                                                                break;
                                                            } catch (Throwable th9) {
                                                                th = th9;
                                                            }
                                                        } catch (Throwable th10) {
                                                            th2 = th10;
                                                            try {
                                                                throw th2;
                                                            } catch (Throwable th11) {
                                                                CloseableKt.closeFinally(inputStream, th2);
                                                                throw th11;
                                                            }
                                                        }
                                                    } catch (Throwable th12) {
                                                        th3 = th12;
                                                    }
                                                }
                                            } catch (Throwable th13) {
                                                th3 = th13;
                                            }
                                        } catch (Throwable th14) {
                                            th3 = th14;
                                        }
                                    } catch (Throwable th15) {
                                        th2 = th15;
                                    }
                                } catch (Throwable th16) {
                                    th2 = th16;
                                }
                                throw th;
                            }
                            out.mkdirs();
                        } catch (Throwable th17) {
                            th = th17;
                        }
                    }
                    Unit unit3 = Unit.INSTANCE;
                    CloseableKt.closeFinally(zipFile, null);
                    return BrainCore.INSTANCE.ok("Unzip ho gaya: " + count + " file " + dest.getPath() + " me. User ko batao.");
                } catch (Throwable th18) {
                    th = th18;
                }
            } catch (IllegalStateException e4) {
                return BrainCore.INSTANCE.fail("Zip bahut badi ya bahut file wali hai (limit 500 MB, 3000 file). Roka gaya.");
            } catch (SecurityException e5) {
                return BrainCore.INSTANCE.fail("Zip me khatarnaak path mila (folder se bahar nikalne wali file), isliye roka. Ye zip safe nahi lagti.");
            }
        } catch (IllegalStateException e6) {
            return BrainCore.INSTANCE.fail("Zip bahut badi ya bahut file wali hai (limit 500 MB, 3000 file). Roka gaya.");
        } catch (SecurityException e7) {
            return BrainCore.INSTANCE.fail("Zip me khatarnaak path mila (folder se bahar nikalne wali file), isliye roka. Ye zip safe nahi lagti.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0088  */
    /* JADX WARN: Code duplicated, block: B:49:0x008b A[SYNTHETIC] */
    private final ActionResult sortFolder(Context c, JSONObject args) {
        int i;
        int i2;
        String strOptString = args.optString("path");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        File dir = resolvePath(c, strOptString);
        if (!dir.isDirectory()) {
            return BrainCore.INSTANCE.fail("Folder nahi mila: " + args.optString("path") + ".");
        }
        String problem = checkPath(c, dir, true);
        if (problem != null) {
            return BrainCore.INSTANCE.fail(problem);
        }
        File[] fileArrListFiles = dir.listFiles();
        int i3 = 0;
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        Collection destination$iv$iv = new ArrayList();
        File[] fileArr = fileArrListFiles;
        int length = fileArr.length;
        int i4 = 0;
        while (i4 < length) {
            File file = fileArr[i4];
            if (file.isFile()) {
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                i = 0;
                if (!StringsKt.startsWith$default(name, ".", false, 2, (Object) null)) {
                    i2 = 1;
                }
                if (i2 != 0) {
                    destination$iv$iv.add(file);
                }
                i4++;
                i3 = i;
            } else {
                i = i3;
            }
            i2 = i;
            if (i2 != 0) {
                destination$iv$iv.add(file);
            }
            i4++;
            i3 = i;
        }
        int i5 = i3;
        List<File> files = CollectionsKt.take((List) destination$iv$iv, MAX_SORT);
        if (files.isEmpty()) {
            return BrainCore.INSTANCE.fail("Is folder me sort karne layak file nahi hai.");
        }
        LinkedHashMap counts = new LinkedHashMap();
        int moved = 0;
        int failed = 0;
        for (File f : files) {
            Intrinsics.checkNotNull(f);
            String lowerCase = FilesKt.getExtension(f).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String cat = categoryOf(lowerCase);
            File sub = new File(dir, cat);
            sub.mkdirs();
            String name2 = f.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            File target = uniqueFile(sub, name2);
            if (moveAny(f, target)) {
                moved++;
                LinkedHashMap linkedHashMap = counts;
                Integer num = (Integer) counts.get(cat);
                linkedHashMap.put(cat, Integer.valueOf((num != null ? num.intValue() : i5) + 1));
                i5 = 0;
            } else {
                failed++;
                i5 = 0;
            }
        }
        Set setEntrySet = counts.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        String summary = CollectionsKt.joinToString$default(setEntrySet, ", ", null, null, 0, null, new Function1() { // from class: com.candy.assistant.BrainFiles$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BrainFiles.sortFolder$lambda$20((Map.Entry) obj);
            }
        }, 30, null);
        String fails = failed > 0 ? " " + failed + " file nahi ho payi." : "";
        return BrainCore.INSTANCE.ok(moved + " file sort ho gayi: " + summary + "." + fails + " Chhote vakya me batao.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence sortFolder$lambda$20(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey() + " " + it.getValue();
    }

    private final String categoryOf(String ext) {
        for (Pair<String, Set<String>> pair : CATEGORY_EXTS) {
            if (pair.getSecond().contains(ext)) {
                return pair.getFirst();
            }
        }
        return "Other";
    }

    private final ActionResult trashFile(Context c, JSONObject args) {
        if (BrainCore.INSTANCE.isAgentThread()) {
            return BrainCore.INSTANCE.fail("Background agent file delete nahi kar sakta. User khud bole.");
        }
        String strOptString = args.optString("path");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        File f = resolvePath(c, strOptString);
        if (!f.exists()) {
            return BrainCore.INSTANCE.fail("File ya folder nahi mila: " + args.optString("path") + ".");
        }
        String problem = checkPath(c, f, true);
        if (problem != null) {
            return BrainCore.INSTANCE.fail(problem);
        }
        if (!AuthGate.INSTANCE.require(c, "File delete karna")) {
            return BrainCore.INSTANCE.fail("Verification nahi hua, delete nahi kiya.");
        }
        File fileDir = BrainCore.INSTANCE.dir(c, "trash");
        String name = f.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        File target = uniqueFile(fileDir, name);
        if (moveAny(f, target)) {
            return BrainCore.INSTANCE.ok(f.getName() + " trash me chala gaya. Wapas chahiye to bolo.");
        }
        return BrainCore.INSTANCE.fail(f.getName() + " trash me move nahi ho paya.");
    }

    private final boolean moveAny(File src, File dst) {
        boolean zDelete;
        if (src.renameTo(dst)) {
            return true;
        }
        try {
            if (src.isDirectory()) {
                FilesKt.copyRecursively$default(src, dst, false, null, 4, null);
                zDelete = FilesKt.deleteRecursively(src);
            } else {
                FilesKt.copyTo$default(src, dst, false, 0, 4, null);
                zDelete = src.delete();
            }
            return zDelete;
        } catch (Exception e) {
            return false;
        }
    }

    private final File uniqueFile(File dir, String name) {
        String stem;
        String strSubstring;
        int dot = StringsKt.lastIndexOf$default((CharSequence) name, '.', 0, false, 6, (Object) null);
        if (dot > 0) {
            stem = name.substring(0, dot);
            Intrinsics.checkNotNullExpressionValue(stem, "substring(...)");
        } else {
            stem = name;
        }
        if (dot > 0) {
            strSubstring = name.substring(dot);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = "";
        }
        String ext = strSubstring;
        File f = new File(dir, name);
        int i = 2;
        while (f.exists()) {
            f = new File(dir, stem + "_" + i + ext);
            i++;
        }
        return f;
    }
}

package com.candy.assistant;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.Call;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CodingEngine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001:\n\u0088\u0001\u0089\u0001\u008a\u0001\u008b\u0001\u008c\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010J\u001a\u00020.H\u0002J\u001e\u0010K\u001a\u00020E2\u0006\u0010L\u001a\u00020-2\u0006\u0010M\u001a\u00020\u00052\u0006\u0010N\u001a\u00020EJ\u0006\u0010O\u001a\u000206J\u0006\u0010P\u001a\u00020\u0005J\u0006\u0010Q\u001a\u00020EJ\u000e\u0010R\u001a\u0002062\u0006\u0010L\u001a\u00020-J\u000e\u0010S\u001a\u0002062\u0006\u0010L\u001a\u00020-J6\u0010T\u001a\u0002062\u0006\u0010U\u001a\u00020-2\u0006\u0010M\u001a\u00020\u00052\u0014\u0010V\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010W2\u0006\u0010X\u001a\u00020\u0007H\u0002J\u0010\u0010Y\u001a\u00020E2\u0006\u0010X\u001a\u00020\u0007H\u0002J\u0018\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020\u00052\u0006\u0010]\u001a\u00020\u0005H\u0002J\u001e\u0010^\u001a\u00020_2\f\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00050a2\u0006\u0010b\u001a\u00020cH\u0002J\u0018\u0010d\u001a\u0002062\u0006\u0010e\u001a\u00020\u00072\u0006\u0010f\u001a\u00020\u0005H\u0002J\u0010\u0010g\u001a\u0002062\u0006\u0010h\u001a\u00020\u0005H\u0002J\u0010\u0010i\u001a\u00020_2\u0006\u0010j\u001a\u00020kH\u0002J\u001c\u0010l\u001a\u0002062\n\u0010m\u001a\u00060nj\u0002`o2\u0006\u0010p\u001a\u00020EH\u0002J\u0010\u0010q\u001a\u00020_2\u0006\u0010r\u001a\u00020\u0005H\u0002J\u0018\u0010s\u001a\u00020\u00052\u0006\u0010t\u001a\u00020\u00072\u0006\u0010h\u001a\u00020\u0005H\u0002J\u0010\u0010u\u001a\u00020\u00052\u0006\u0010L\u001a\u00020-H\u0002J\u001e\u0010v\u001a\u00020\u00052\u0006\u0010w\u001a\u00020\u00052\f\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00050aH\u0002J\u0018\u0010v\u001a\u00020\u00052\u0006\u0010w\u001a\u00020\u00052\u0006\u0010x\u001a\u00020\u0005H\u0002J&\u0010y\u001a\u00020\u00052\u0006\u0010M\u001a\u00020\u00052\u0014\u0010V\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010WH\u0002J\u0010\u0010~\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u007f\u001a\u00020\u0005J\u0011\u0010\u0080\u0001\u001a\u00020\u00052\u0006\u0010]\u001a\u00020\u0005H\u0002J\u0011\u0010\u0081\u0001\u001a\u00030\u0082\u00012\u0007\u0010\u0083\u0001\u001a\u00020\u0005J\u001d\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00052\u0007\u0010\u007f\u001a\u00030\u0082\u00012\u0007\u0010\u0085\u0001\u001a\u00020\u0005H\u0002J\u001a\u0010\u0086\u0001\u001a\u0002062\u0006\u0010w\u001a\u00020\u00182\u0007\u0010\u0087\u0001\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0018@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010 \u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u001f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001e\u0010#\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001e\u0010&\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u001a\u0010(\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010%\"\u0004\b*\u0010+R\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010/\u001a\u00020.2\u0006\u0010\u0017\u001a\u00020.@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\"\u00102\u001a\u0004\u0018\u00010.2\b\u0010\u0017\u001a\u0004\u0018\u00010.@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b3\u00101R\"\u00104\u001a\n\u0012\u0004\u0012\u000206\u0018\u000105X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001e\u0010;\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\u001eR\"\u0010=\u001a\n\u0012\u0004\u0012\u000206\u0018\u000105X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u00108\"\u0004\b?\u0010:R\u000e\u0010@\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010B\u001a\u0004\u0018\u00010CX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020EX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020EX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010H\u001a\u00020E8F¢\u0006\u0006\u001a\u0004\bH\u0010IR\u000e\u0010z\u001a\u00020{X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010}\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u008d\u0001"}, d2 = {"Lcom/candy/assistant/CodingEngine;", "", "<init>", "()V", "ENDPOINT", "", "MAX_OUTPUT_TOKENS", "", "MAX_CONTINUATIONS", "MAX_RETRIES", "MAX_FILES", "MAX_PATH", "ALLOWED_EXT", "", "STORE_FILE", "ui", "Landroid/os/Handler;", "executor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/ExecutorService;", "http", "Lokhttp3/OkHttpClient;", "value", "Lcom/candy/assistant/CodingEngine$Stage;", "stage", "getStage", "()Lcom/candy/assistant/CodingEngine$Stage;", "detail", "getDetail", "()Ljava/lang/String;", "", "startedMs", "getStartedMs", "()J", "runId", "getRunId", "()I", "projectVersion", "getProjectVersion", "autoPreviewRun", "getAutoPreviewRun", "setAutoPreviewRun", "(I)V", "appCtx", "Landroid/content/Context;", "Lcom/candy/assistant/CodingEngine$Project;", "project", "getProject", "()Lcom/candy/assistant/CodingEngine$Project;", "partial", "getPartial", "listener", "Lkotlin/Function0;", "", "getListener", "()Lkotlin/jvm/functions/Function0;", "setListener", "(Lkotlin/jvm/functions/Function0;)V", "liveCode", "getLiveCode", "liveListener", "getLiveListener", "setLiveListener", "liveBase", "lastLiveTick", "activeCall", "Lokhttp3/Call;", "cancelled", "", "loaded", "lastRequest", "isBusy", "()Z", "starterProject", "start", "ctx", "request", "update", "cancel", "zipName", "adoptPartial", "load", "save", "runGeneration", AssistantState.OWNER_APP, "base", "", "myRun", "isStale", "turn", "Lorg/json/JSONObject;", "role", "text", "callGemini", "Lcom/candy/assistant/CodingEngine$GeminiResult;", "keys", "", "contents", "Lorg/json/JSONArray;", "waitWithCountdown", "sec", "label", "note", "msg", "readStream", "r", "Lokhttp3/Response;", "publishLive", "sb", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "force", "parseResponse", "body", GirlfriendMode.FRIENDLY, "code", "apiKey", "redact", "s", "key", "buildPrompt", "FILE_START", "Lkotlin/text/Regex;", "FILE_END", "PROJECT_END", "safePath", "p", "stripFences", "parse", "Lcom/candy/assistant/CodingEngine$Parsed;", "raw", "verify", "finish", "setStage", "d", "Stage", "Project", "GeminiResult", "GenFailure", "Parsed", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CodingEngine {
    private static final String ENDPOINT = "https://generativelanguage.googleapis.com/v1beta/models/";
    private static final String FILE_END = "<<<END FILE>>>";
    private static final int MAX_CONTINUATIONS = 3;
    private static final int MAX_FILES = 12;
    private static final int MAX_OUTPUT_TOKENS = 65536;
    private static final int MAX_PATH = 80;
    private static final int MAX_RETRIES = 5;
    private static final String PROJECT_END = "<<<END PROJECT>>>";
    private static final String STORE_FILE = "mira_coding_project.json";
    private static volatile Call activeCall;
    private static volatile Context appCtx;
    private static volatile boolean cancelled;
    private static volatile long lastLiveTick;
    private static Function0<Unit> listener;
    private static Function0<Unit> liveListener;
    private static boolean loaded;
    private static Project partial;
    private static volatile int projectVersion;
    private static volatile int runId;
    private static volatile long startedMs;
    public static final CodingEngine INSTANCE = new CodingEngine();
    private static final Set<String> ALLOWED_EXT = SetsKt.setOf(new String[]{"html", "css", "js", "json", "svg", "txt", "md"});
    private static final Handler ui = new Handler(Looper.getMainLooper());
    private static final ExecutorService executor = Executors.newSingleThreadExecutor();
    private static final OkHttpClient http = new OkHttpClient.Builder().connectTimeout(20, TimeUnit.SECONDS).writeTimeout(60, TimeUnit.SECONDS).readTimeout(420, TimeUnit.SECONDS).build();
    private static volatile Stage stage = Stage.IDLE;
    private static volatile String detail = "";
    private static volatile int autoPreviewRun = -1;
    private static Project project = INSTANCE.starterProject();
    private static volatile String liveCode = "";
    private static volatile String liveBase = "";
    private static String lastRequest = "";
    private static final Regex FILE_START = new Regex("<<<FILE:\\s*([^\\n>]+?)\\s*>>>[ \\t]*\\r?\\n?");

    private CodingEngine() {
    }

    /* JADX INFO: compiled from: CodingEngine.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/candy/assistant/CodingEngine$Stage;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "PLANNING", "GENERATING", "CONTINUING", "PREPARING", "COMPLETED", "FAILED", "CANCELLED", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public enum Stage {
        IDLE,
        PLANNING,
        GENERATING,
        CONTINUING,
        PREPARING,
        COMPLETED,
        FAILED,
        CANCELLED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Stage> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: CodingEngine.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\u00020\u0001BA\u0012$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nR-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/candy/assistant/CodingEngine$Project;", "", "files", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "complete", "", "title", "<init>", "(Ljava/util/LinkedHashMap;ZLjava/lang/String;)V", "getFiles", "()Ljava/util/LinkedHashMap;", "getComplete", "()Z", "setComplete", "(Z)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Project {
        private boolean complete;
        private final LinkedHashMap<String, String> files;
        private String title;

        public Project() {
            this(null, false, null, 7, null);
        }

        public Project(LinkedHashMap<String, String> files, boolean complete, String title) {
            Intrinsics.checkNotNullParameter(files, "files");
            Intrinsics.checkNotNullParameter(title, "title");
            this.files = files;
            this.complete = complete;
            this.title = title;
        }

        public /* synthetic */ Project(LinkedHashMap linkedHashMap, boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new LinkedHashMap() : linkedHashMap, (i & 2) != 0 ? false : z, (i & 4) != 0 ? "" : str);
        }

        public final LinkedHashMap<String, String> getFiles() {
            return this.files;
        }

        public final boolean getComplete() {
            return this.complete;
        }

        public final void setComplete(boolean z) {
            this.complete = z;
        }

        public final String getTitle() {
            return this.title;
        }

        public final void setTitle(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.title = str;
        }
    }

    public final Stage getStage() {
        return stage;
    }

    public final String getDetail() {
        return detail;
    }

    public final long getStartedMs() {
        return startedMs;
    }

    public final int getRunId() {
        return runId;
    }

    public final int getProjectVersion() {
        return projectVersion;
    }

    public final int getAutoPreviewRun() {
        return autoPreviewRun;
    }

    public final void setAutoPreviewRun(int i) {
        autoPreviewRun = i;
    }

    public final Project getProject() {
        return project;
    }

    public final Project getPartial() {
        return partial;
    }

    public final Function0<Unit> getListener() {
        return listener;
    }

    public final void setListener(Function0<Unit> function0) {
        listener = function0;
    }

    public final String getLiveCode() {
        return liveCode;
    }

    public final Function0<Unit> getLiveListener() {
        return liveListener;
    }

    public final void setLiveListener(Function0<Unit> function0) {
        liveListener = function0;
    }

    public final boolean isBusy() {
        return stage == Stage.PLANNING || stage == Stage.GENERATING || stage == Stage.CONTINUING || stage == Stage.PREPARING;
    }

    private final Project starterProject() {
        Project p = new Project(null, false, null, 7, null);
        p.getFiles().put("index.html", "<!doctype html>\n<html lang=\"en\">\n<head>\n<meta charset=\"utf-8\">\n<meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\n<title>Candy Coding</title>\n<link rel=\"stylesheet\" href=\"style.css\">\n</head>\n<body>\n<h1>Hello from Candy</h1>\n<p>Apna prompt likho aur Generate dabao.</p>\n<script src=\"script.js\"></script>\n</body>\n</html>\n");
        p.getFiles().put("style.css", "body {\n  font-family: system-ui, sans-serif;\n  padding: 24px;\n  background: #07122a;\n  color: #e6f3ff;\n}\n");
        p.getFiles().put("script.js", "console.log('Candy Coding ready');\n");
        p.setComplete(false);
        return p;
    }

    public final synchronized boolean start(Context ctx, final String request, boolean update) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(request, "request");
        if (!isBusy() && !StringsKt.isBlank(request)) {
            final Context app = ctx.getApplicationContext();
            LicenseManager licenseManager = LicenseManager.INSTANCE;
            Intrinsics.checkNotNull(app);
            if (!licenseManager.isUnlocked(app)) {
                return false;
            }
            appCtx = app;
            final Map base = update ? new LinkedHashMap(project.getFiles()) : null;
            cancelled = false;
            runId++;
            final int myRun = runId;
            startedMs = System.currentTimeMillis();
            lastRequest = StringsKt.trim((CharSequence) request).toString();
            partial = null;
            setStage(Stage.PLANNING, "Preparing your request");
            executor.execute(new Runnable() { // from class: com.candy.assistant.CodingEngine$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                try {
                    CodingEngine.start$lambda$0(app, request, base, myRun);
                                } catch (Throwable _e) {
                    throw (_e instanceof RuntimeException) ? (RuntimeException) _e : new RuntimeException(_e);
                }
            }
            });
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$0(Context $app, String $request, Map $base, int $myRun) throws Throwable {
        CodingEngine codingEngine = INSTANCE;
        Intrinsics.checkNotNull($app);
        codingEngine.runGeneration($app, StringsKt.trim((CharSequence) $request).toString(), $base, $myRun);
    }

    public final void cancel() {
        if (isBusy()) {
            cancelled = true;
            Call call = activeCall;
            if (call != null) {
                call.cancel();
            }
            setStage(Stage.CANCELLED, "Generation stopped. Your previous code is untouched.");
        }
    }

    public final String zipName() {
        List<String> groupValues;
        Regex regex = new Regex("(?is)<title[^>]*>(.*?)</title>");
        String str = project.getFiles().get("index.html");
        if (str == null) {
            str = "";
        }
        String str2 = null;
        MatchResult matchResultFind$default = KtCompat.find$default(regex, str, 0, 2, null);
        if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null) {
            str2 = groupValues.get(1);
        }
        String titleRaw = str2 != null ? str2 : "";
        String base = titleRaw;
        if (StringsKt.isBlank(base)) {
            String title = project.getTitle();
            if (StringsKt.isBlank(title)) {
                title = lastRequest;
            }
            base = title;
        }
        String lowerCase = base.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String base2 = StringsKt.trim(new Regex("[^a-z0-9]+").replace(lowerCase, "-"), '-');
        if (base2.length() > 40) {
            base2 = StringsKt.trim(StringsKt.take(base2, 40), '-');
        }
        if (StringsKt.isBlank(base2)) {
            base2 = "candy-project";
        }
        return base2 + ".zip";
    }

    public final boolean adoptPartial() {
        Project p = partial;
        if (p == null) {
            return false;
        }
        project = new Project(new LinkedHashMap(p.getFiles()), false, p.getTitle());
        partial = null;
        projectVersion++;
        return true;
    }

    public final void load(Context ctx) {
        JSONObject o;
        JSONObject fo;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (loaded) {
            return;
        }
        loaded = true;
        try {
            File f = new File(ctx.getApplicationContext().getFilesDir(), STORE_FILE);
            if (f.exists() && (fo = (o = new JSONObject(FilesKt.readText(f, Charsets.UTF_8))).optJSONObject("files")) != null) {
                LinkedHashMap files = new LinkedHashMap();
                Iterator<String> itKeys = fo.keys();
                while (itKeys.hasNext()) {
                    String k = itKeys.next();
                    Intrinsics.checkNotNull(k);
                    if (safePath(k) != null) {
                        files.put(k, fo.optString(k, ""));
                    }
                }
                if (files.isEmpty()) {
                    return;
                }
                boolean zOptBoolean = o.optBoolean("complete", false);
                String strOptString = o.optString("title", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                project = new Project(files, zOptBoolean, strOptString);
            }
        } catch (Exception e) {
        }
    }

    public final void save(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            JSONObject files = new JSONObject();
            for (Map.Entry<String, String> entry : project.getFiles().entrySet()) {
                String k = entry.getKey();
                String v = entry.getValue();
                files.put(k, v);
            }
            JSONObject o = new JSONObject().put("files", files).put("complete", project.getComplete()).put("title", project.getTitle());
            File dest = new File(ctx.getApplicationContext().getFilesDir(), STORE_FILE);
            File tmp = new File(ctx.getApplicationContext().getFilesDir(), "mira_coding_project.json.tmp");
            String string = o.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            FilesKt.writeText(tmp, string, Charsets.UTF_8);
            if (!tmp.renameTo(dest)) {
                String string2 = o.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                FilesKt.writeText(dest, string2, Charsets.UTF_8);
                tmp.delete();
            }
        } catch (Exception e) {
        }
    }

    /* JADX INFO: compiled from: CodingEngine.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/candy/assistant/CodingEngine$GeminiResult;", "", "text", "", "finishReason", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getFinishReason", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    private static final class GeminiResult {
        private final String finishReason;
        private final String text;

        public GeminiResult(String text, String finishReason) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(finishReason, "finishReason");
            this.text = text;
            this.finishReason = finishReason;
        }

        public final String getFinishReason() {
            return this.finishReason;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CodingEngine.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/candy/assistant/CodingEngine$GenFailure;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "userMessage", "", "<init>", "(Ljava/lang/String;)V", "getUserMessage", "()Ljava/lang/String;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    static final class GenFailure extends Exception {
        private final String userMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GenFailure(String userMessage) {
            super(userMessage);
            Intrinsics.checkNotNullParameter(userMessage, "userMessage");
            this.userMessage = userMessage;
        }

        public final String getUserMessage() {
            return this.userMessage;
        }
    }

    private final void runGeneration(final Context app, String request, Map<String, String> base, final int myRun) throws Throwable {
        String str;
        try {
            List<String> listAll = GeminiKeys.INSTANCE.all(app);
            if (listAll.isEmpty()) {
                throw new GenFailure("Gemini API key set nahi hai. ☰ Menu > Gemini API Key me apni key save karo.");
            }
            String prompt = buildPrompt(request, base);
            StringBuilder raw = new StringBuilder();
            liveBase = "";
            liveCode = "";
            int rounds = 0;
            while (!isStale(myRun)) {
                Stage stage2 = rounds == 0 ? Stage.GENERATING : Stage.CONTINUING;
                if (rounds == 0) {
                    str = "Gemini is writing your files";
                } else {
                    str = "Output was long, continuing (part " + (rounds + 1) + ")";
                }
                setStage(stage2, str);
                JSONArray contents = new JSONArray().put(turn("user", prompt));
                if (rounds > 0) {
                    String string = raw.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    contents.put(turn("model", string));
                    contents.put(turn("user", "Continue EXACTLY where your previous output stopped. Do not repeat anything already written, do not restart a file, do not add commentary. Keep the same <<<FILE: ...>>> format and finish with <<<END PROJECT>>>."));
                }
                liveBase = raw.toString();
                Intrinsics.checkNotNull(contents);
                GeminiResult res = callGemini(listAll, contents);
                if (isStale(myRun)) {
                    return;
                }
                raw.append(res.getText());
                String finish = res.getFinishReason();
                if (!Intrinsics.areEqual(finish, "MAX_TOKENS") || rounds >= 3) {
                    if (isStale(myRun)) {
                        return;
                    }
                    setStage(Stage.PREPARING, "Checking files and preparing preview");
                    String string2 = raw.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    final Parsed parsed = parse(string2);
                    final String verdict = verify(parsed, finish);
                    if (isStale(myRun)) {
                        return;
                    }
                    ui.post(new Runnable() { // from class: com.candy.assistant.CodingEngine$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            CodingEngine.runGeneration$lambda$3(myRun, verdict, parsed, app);
                        }
                    });
                    return;
                }
                rounds++;
            }
        } catch (GenFailure e) {
            if (!isStale(myRun)) {
                ui.post(new Runnable() { // from class: com.candy.assistant.CodingEngine$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        CodingEngine.runGeneration$lambda$4(myRun, e);
                    }
                });
            }
        } catch (IOException e2) {
            if (!isStale(myRun)) {
                ui.post(new Runnable() { // from class: com.candy.assistant.CodingEngine$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        CodingEngine.runGeneration$lambda$5(myRun, e2, app);
                    }
                });
            }
        } catch (Exception e3) {
            if (!isStale(myRun)) {
                ui.post(new Runnable() { // from class: com.candy.assistant.CodingEngine$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        CodingEngine.runGeneration$lambda$6(myRun, e3, app);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runGeneration$lambda$3(int $myRun, String $verdict, Parsed $parsed, Context $app) {
        if (runId != $myRun || cancelled) {
            return;
        }
        if ($verdict == null) {
            project = new Project(new LinkedHashMap($parsed.getFiles()), true, "");
            projectVersion++;
            INSTANCE.save($app);
            INSTANCE.setStage(Stage.COMPLETED, $parsed.getFiles().size() + " file(s) ready. Edit, Preview or Download.");
            return;
        }
        partial = !$parsed.getFiles().isEmpty() ? new Project(new LinkedHashMap($parsed.getFiles()), false, "") : null;
        INSTANCE.setStage(Stage.FAILED, $verdict);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runGeneration$lambda$4(int $myRun, GenFailure $e) {
        if (runId != $myRun || cancelled) {
            return;
        }
        INSTANCE.setStage(Stage.FAILED, $e.getUserMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runGeneration$lambda$5(int $myRun, IOException $e, Context $app) {
        if (runId != $myRun || cancelled) {
            return;
        }
        CodingEngine codingEngine = INSTANCE;
        Stage stage2 = Stage.FAILED;
        CodingEngine codingEngine2 = INSTANCE;
        String message = $e.getMessage();
        if (message == null) {
            message = $e.getClass().getSimpleName();
        }
        Intrinsics.checkNotNull(message);
        codingEngine.setStage(stage2, "Network problem: " + codingEngine2.redact(message, INSTANCE.apiKey($app)) + ". Internet check karke dobara try karo.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runGeneration$lambda$6(int $myRun, Exception $e, Context $app) {
        if (runId != $myRun || cancelled) {
            return;
        }
        CodingEngine codingEngine = INSTANCE;
        Stage stage2 = Stage.FAILED;
        CodingEngine codingEngine2 = INSTANCE;
        String message = $e.getMessage();
        if (message == null) {
            message = $e.getClass().getSimpleName();
        }
        Intrinsics.checkNotNull(message);
        codingEngine.setStage(stage2, "Unexpected error: " + codingEngine2.redact(message, INSTANCE.apiKey($app)));
    }

    private final boolean isStale(int myRun) {
        return cancelled || runId != myRun;
    }

    private final JSONObject turn(String role, String text) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("role", role).put("parts", new JSONArray().put(new JSONObject().put("text", text)));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0378  */
    /* JADX WARN: Code duplicated, block: B:145:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x02d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x026f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x0205 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x02aa A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x01f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x0370 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x036d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x0376 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x0300 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x03cd A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0176  */
    /* JADX WARN: Code duplicated, block: B:46:0x01af A[PHI: r12
      0x01af: PHI (r12v13 int) = (r12v11 int), (r12v12 int) binds: [B:45:0x01ad, B:48:0x01b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:75:0x0273  */
    /* JADX WARN: Code duplicated, block: B:80:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:81:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:86:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:94:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:97:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:99:0x02f6  */
    private final GeminiResult callGemini(List<String> keys, JSONArray contents) throws Throwable {
        Throwable th;
        Pair pair;
        String str;
        int code;
        String text;
        String msg;
        boolean moveOn;
        Ref.IntRef maxTok;
        boolean withConfig;
        String str2;
        boolean withConfig2;
        boolean z;
        List<String> list;
        int quotaRounds;
        int retries;
        int i;
        int quotaRounds2;
        List<String> list2 = keys;
        List<String> listCodingCandidates = GeminiModels.INSTANCE.codingCandidates((String) CollectionsKt.first((List) keys));
        Ref.IntRef maxTok2 = new Ref.IntRef();
        maxTok2.element = MAX_OUTPUT_TOKENS;
        int quotaRounds3 = 0;
        int retries2 = 0;
        boolean withConfig3 = true;
        int pi = 0;
        List<Pair<String, String>> listCallGemini$buildPairs = callGemini$buildPairs(listCodingCandidates, list2);
        while (true) {
            Pair<String, String> pair2 = listCallGemini$buildPairs.get(pi);
            String model = pair2.component1();
            String key = pair2.component2();
            int keyNo = list2.indexOf(key) + 1;
            note("Gemini se connect: " + GeminiKeys.INSTANCE.m130short(model) + " (key " + keyNo + "/" + keys.size() + ")");
            int retries3 = retries2;
            List<String> list3 = listCodingCandidates;
            Request req = new Request.Builder().url(ENDPOINT + model + ":streamGenerateContent?alt=sse").header("x-goog-api-key", key).post(RequestBody.Companion.create(callGemini$body(contents, maxTok2, withConfig3), MediaType.Companion.get("application/json"))).build();
            Call call = http.newCall(req);
            activeCall = call;
            GeminiResult geminiResult = null;
            try {
                Response responseExecute = call.execute();
                try {
                    Response r = responseExecute;
                    if (r.isSuccessful()) {
                        try {
                            GeminiResult stream = INSTANCE.readStream(r);
                            try {
                                try {
                                    Object streamed = Integer.valueOf(r.code());
                                    pair = new Pair(streamed, "");
                                    geminiResult = stream;
                                    str = "";
                                    try {
                                        CloseableKt.closeFinally(responseExecute, null);
                                        activeCall = null;
                                        code = ((Number) pair.component1()).intValue();
                                        text = (String) pair.component2();
                                        if (geminiResult != null) {
                                            GeminiResult it = geminiResult;
                                            GeminiModels.INSTANCE.setGoodCoding(model);
                                            return it;
                                        }
                                        msg = redact(CandyLiveClient.INSTANCE.extractErrorMessage(text), list2);
                                        if (code == 400 || !withConfig3) {
                                            if (code != 429 || code == 404 || code == 401 || code == 403 || (code == 400 && new Regex("(?i)model|not found|not supported|unsupported|api key").containsMatchIn(msg))) {
                                                moveOn = true;
                                            } else {
                                                moveOn = false;
                                            }
                                            maxTok = maxTok2;
                                            if (moveOn) {
                                                GeminiKeys.INSTANCE.noteError(key, model, code, msg);
                                                withConfig = withConfig3;
                                                if (pi + 1 < listCallGemini$buildPairs.size()) {
                                                    int pi2 = pi + 1;
                                                    note("HTTP " + code + " " + GeminiKeys.INSTANCE.m130short(model) + " -> agla model/key try kar raha hoon");
                                                    setStage(Stage.GENERATING, "HTTP " + code + ": agla model/key try ho raha hai (" + (pi2 + 1) + "/" + listCallGemini$buildPairs.size() + ")");
                                                    pi = pi2;
                                                    retries2 = retries3;
                                                    listCodingCandidates = list3;
                                                    maxTok2 = maxTok;
                                                    withConfig3 = withConfig;
                                                } else {
                                                    if (code == 429 || quotaRounds3 >= 3) {
                                                        String strFriendly = friendly(code, msg);
                                                        if (keys.size() == 1) {
                                                            str2 = "\nTip: ☰ > Gemini API Key me doosri key bhi comma (,) laga ke add karo.";
                                                        } else {
                                                            str2 = str;
                                                        }
                                                        throw new GenFailure(strFriendly + str2);
                                                    }
                                                    quotaRounds3++;
                                                    waitWithCountdown(20, "Sab key ka quota abhi full hai. Dobara try " + quotaRounds3 + "/3");
                                                    GeminiKeys.INSTANCE.clearBlocks();
                                                    listCodingCandidates = list3;
                                                    listCallGemini$buildPairs = callGemini$buildPairs(listCodingCandidates, list2);
                                                    pi = 0;
                                                    retries2 = retries3;
                                                    maxTok2 = maxTok;
                                                    withConfig3 = withConfig;
                                                }
                                            } else {
                                                withConfig2 = withConfig3;
                                                if (code != 503 || code == 500 || code == 502 || code == 504) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                if (z) {
                                                    list = list3;
                                                    retries = retries3;
                                                    if (retries >= 2) {
                                                        i = pi + 1;
                                                        quotaRounds = quotaRounds3;
                                                        quotaRounds2 = listCallGemini$buildPairs.size();
                                                        if (i < quotaRounds2) {
                                                            pi++;
                                                            note("HTTP " + code + " " + GeminiKeys.INSTANCE.m130short(model) + " busy -> agla model try kar raha hoon");
                                                            setStage(Stage.GENERATING, "HTTP " + code + ": agla model try ho raha hai (" + (pi + 1) + "/" + listCallGemini$buildPairs.size() + ")");
                                                            list2 = keys;
                                                            retries2 = 0;
                                                            listCodingCandidates = list;
                                                            quotaRounds3 = quotaRounds;
                                                            maxTok2 = maxTok;
                                                            withConfig3 = withConfig2;
                                                        }
                                                    } else {
                                                        quotaRounds = quotaRounds3;
                                                    }
                                                } else {
                                                    list = list3;
                                                    quotaRounds = quotaRounds3;
                                                    retries = retries3;
                                                }
                                                if (z || retries >= 5) {
                                                    throw new GenFailure(friendly(code, msg));
                                                }
                                                int retries4 = retries + 1;
                                                int waitSec = Math.min(30, (1 << (retries4 - 1)) * 3) + RangesKt.random(new IntRange(0, 2), Random.Default);
                                                waitWithCountdown(waitSec, "Gemini busy hai (HTTP " + code + "). Auto-retry " + retries4 + "/5");
                                                retries2 = retries4;
                                                listCodingCandidates = list;
                                                quotaRounds3 = quotaRounds;
                                                maxTok2 = maxTok;
                                                withConfig3 = withConfig2;
                                                list2 = keys;
                                            }
                                        } else if (!new Regex("(?i)token|output|generation|max").containsMatchIn(msg) || new Regex("(?i)model|not found|not supported").containsMatchIn(msg)) {
                                            if (code != 429) {
                                                moveOn = true;
                                            } else {
                                                moveOn = true;
                                            }
                                            maxTok = maxTok2;
                                            if (moveOn) {
                                                withConfig2 = withConfig3;
                                                if (code != 503) {
                                                    z = true;
                                                } else {
                                                    z = true;
                                                }
                                                if (z) {
                                                    list = list3;
                                                    retries = retries3;
                                                    if (retries >= 2) {
                                                        i = pi + 1;
                                                        quotaRounds = quotaRounds3;
                                                        quotaRounds2 = listCallGemini$buildPairs.size();
                                                        if (i < quotaRounds2) {
                                                            pi++;
                                                            note("HTTP " + code + " " + GeminiKeys.INSTANCE.m130short(model) + " busy -> agla model try kar raha hoon");
                                                            setStage(Stage.GENERATING, "HTTP " + code + ": agla model try ho raha hai (" + (pi + 1) + "/" + listCallGemini$buildPairs.size() + ")");
                                                            list2 = keys;
                                                            retries2 = 0;
                                                            listCodingCandidates = list;
                                                            quotaRounds3 = quotaRounds;
                                                            maxTok2 = maxTok;
                                                            withConfig3 = withConfig2;
                                                        }
                                                    } else {
                                                        quotaRounds = quotaRounds3;
                                                    }
                                                } else {
                                                    list = list3;
                                                    quotaRounds = quotaRounds3;
                                                    retries = retries3;
                                                }
                                                if (z) {
                                                }
                                                throw new GenFailure(friendly(code, msg));
                                            }
                                            GeminiKeys.INSTANCE.noteError(key, model, code, msg);
                                            withConfig = withConfig3;
                                            if (pi + 1 < listCallGemini$buildPairs.size()) {
                                                if (code == 429) {
                                                }
                                                String strFriendly2 = friendly(code, msg);
                                                if (keys.size() == 1) {
                                                    str2 = "\nTip: ☰ > Gemini API Key me doosri key bhi comma (,) laga ke add karo.";
                                                } else {
                                                    str2 = str;
                                                }
                                                throw new GenFailure(strFriendly2 + str2);
                                            }
                                            int pi3 = pi + 1;
                                            note("HTTP " + code + " " + GeminiKeys.INSTANCE.m130short(model) + " -> agla model/key try kar raha hoon");
                                            setStage(Stage.GENERATING, "HTTP " + code + ": agla model/key try ho raha hai (" + (pi3 + 1) + "/" + listCallGemini$buildPairs.size() + ")");
                                            pi = pi3;
                                            retries2 = retries3;
                                            listCodingCandidates = list3;
                                            maxTok2 = maxTok;
                                            withConfig3 = withConfig;
                                        } else {
                                            int i2 = 32768;
                                            if (maxTok2.element > 32768) {
                                                maxTok2.element = i2;
                                            } else {
                                                i2 = 8192;
                                                if (maxTok2.element > 8192) {
                                                    maxTok2.element = i2;
                                                } else {
                                                    withConfig3 = false;
                                                }
                                            }
                                            retries2 = retries3;
                                            listCodingCandidates = list3;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        throw th;
                                    } catch (Throwable th4) {
                                        try {
                                            CloseableKt.closeFinally(responseExecute, th);
                                            throw th4;
                                        } catch (Throwable th5) {
                                            th = th5;
                                        }
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                        }
                    } else {
                        try {
                            str = "";
                            Integer numValueOf = Integer.valueOf(r.code());
                            ResponseBody responseBodyBody = r.body();
                            String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                            pair = new Pair(numValueOf, strString == null ? str : strString);
                            CloseableKt.closeFinally(responseExecute, null);
                            activeCall = null;
                            code = ((Number) pair.component1()).intValue();
                            text = (String) pair.component2();
                            if (geminiResult != null) {
                                GeminiResult it2 = geminiResult;
                                GeminiModels.INSTANCE.setGoodCoding(model);
                                return it2;
                            }
                            msg = redact(CandyLiveClient.INSTANCE.extractErrorMessage(text), list2);
                            if (code == 400) {
                            }
                            if (code != 429) {
                                moveOn = true;
                            } else {
                                moveOn = true;
                            }
                            maxTok = maxTok2;
                            if (moveOn) {
                                withConfig2 = withConfig3;
                                if (code != 503) {
                                    z = true;
                                } else {
                                    z = true;
                                }
                                if (z) {
                                    list = list3;
                                    retries = retries3;
                                    if (retries >= 2) {
                                        i = pi + 1;
                                        quotaRounds = quotaRounds3;
                                        quotaRounds2 = listCallGemini$buildPairs.size();
                                        if (i < quotaRounds2) {
                                            pi++;
                                            note("HTTP " + code + " " + GeminiKeys.INSTANCE.m130short(model) + " busy -> agla model try kar raha hoon");
                                            setStage(Stage.GENERATING, "HTTP " + code + ": agla model try ho raha hai (" + (pi + 1) + "/" + listCallGemini$buildPairs.size() + ")");
                                            list2 = keys;
                                            retries2 = 0;
                                            listCodingCandidates = list;
                                            quotaRounds3 = quotaRounds;
                                            maxTok2 = maxTok;
                                            withConfig3 = withConfig2;
                                        }
                                    } else {
                                        quotaRounds = quotaRounds3;
                                    }
                                } else {
                                    list = list3;
                                    quotaRounds = quotaRounds3;
                                    retries = retries3;
                                }
                                if (z) {
                                }
                                throw new GenFailure(friendly(code, msg));
                            }
                            GeminiKeys.INSTANCE.noteError(key, model, code, msg);
                            withConfig = withConfig3;
                            if (pi + 1 < listCallGemini$buildPairs.size()) {
                                if (code == 429) {
                                }
                                String strFriendly3 = friendly(code, msg);
                                if (keys.size() == 1) {
                                    str2 = "\nTip: ☰ > Gemini API Key me doosri key bhi comma (,) laga ke add karo.";
                                } else {
                                    str2 = str;
                                }
                                throw new GenFailure(strFriendly3 + str2);
                            }
                            int pi4 = pi + 1;
                            note("HTTP " + code + " " + GeminiKeys.INSTANCE.m130short(model) + " -> agla model/key try kar raha hoon");
                            setStage(Stage.GENERATING, "HTTP " + code + ": agla model/key try ho raha hai (" + (pi4 + 1) + "/" + listCallGemini$buildPairs.size() + ")");
                            pi = pi4;
                            retries2 = retries3;
                            listCodingCandidates = list3;
                            maxTok2 = maxTok;
                            withConfig3 = withConfig;
                        } catch (Throwable th8) {
                            th = th8;
                            throw th;
                        }
                    }
                } catch (Throwable th9) {
                    th = th9;
                }
            } catch (Throwable th10) {
                th = th10;
            }
            activeCall = null;
            throw th;
        }
    }

    private static final String callGemini$body(JSONArray $contents, Ref.IntRef maxTok, boolean withConfig) throws JSONException {
        JSONObject o = new JSONObject().put("contents", $contents);
        if (withConfig) {
            o.put("generationConfig", new JSONObject().put("maxOutputTokens", maxTok.element));
        }
        String string = o.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private static final List<Pair<String, String>> callGemini$buildPairs(List<String> list, List<String> list2) {
        List<String> $this$flatMap$iv = list;
        Collection destination$iv$iv = new ArrayList();
        for (String m : $this$flatMap$iv) {
            List<String> $this$map$iv = list2;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Iterable $this$flatMap$iv2 = $this$flatMap$iv;
                String k = (String) item$iv$iv;
                destination$iv$iv2.add(TuplesKt.to(m, k));
            }
            Iterable $this$flatMap$iv3 = $this$flatMap$iv;
            Iterable list$iv$iv = (List) destination$iv$iv2;
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        List all = (List) destination$iv$iv;
        List $this$filterNot$iv = all;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            Pair it = (Pair) element$iv$iv;
            if (!GeminiKeys.INSTANCE.isBlocked((String) it.getSecond(), (String) it.getFirst())) {
                destination$iv$iv3.add(element$iv$iv);
            }
        }
        Collection collection = (List) destination$iv$iv3;
        if (collection.isEmpty()) {
            collection = all;
        }
        return (List<Pair<String, String>>) collection;
    }

    private final void waitWithCountdown(int sec, String label) throws InterruptedException, GenFailure {
        for (int left = sec; left > 0 && !cancelled; left--) {
            setStage(Stage.GENERATING, label + " • " + left + "s");
            note(label + " • " + left + "s");
            for (int t = 0; t < 10 && !cancelled; t++) {
                Thread.sleep(100L);
            }
        }
        if (cancelled) {
            throw new GenFailure("Generation stopped.");
        }
    }

    private final void note(String msg) {
        String line = "// " + msg;
        liveCode = StringsKt.takeLast(liveBase + line, 2400);
        ui.post(new Runnable() { // from class: com.candy.assistant.CodingEngine$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                CodingEngine.note$lambda$14();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void note$lambda$14() {
        Function0<Unit> function0 = liveListener;
        if (function0 != null) {
            function0.invoke();
        }
        Context it = appCtx;
        if (it != null) {
            LiveCodeOverlay.INSTANCE.update(it, liveCode);
        }
    }

    private final GeminiResult readStream(Response r) throws JSONException, GenFailure, IOException {
        BufferedSource src;
        String str;
        JSONObject c;
        ResponseBody responseBodyBody = r.body();
        if (responseBodyBody == null || (src = responseBodyBody.source()) == null) {
            throw new GenFailure("Gemini ne khaali response diya. Dobara try karo.");
        }
        StringBuilder sb = new StringBuilder();
        String block = "";
        String finish = "";
        while (true) {
            String line = src.readUtf8Line();
            if (line == null) {
                break;
            }
            if (KtCompat.startsWith$default(line, "data:", false, 2, (Object) null)) {
                String strSubstring = line.substring(5);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String json = StringsKt.trim((CharSequence) strSubstring).toString();
                if (!(json.length() == 0)) {
                    try {
                        JSONObject o = new JSONObject(json);
                        JSONObject jSONObjectOptJSONObject = o.optJSONObject("promptFeedback");
                        String b = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("blockReason") : null;
                        if (b == null) {
                            b = "";
                        }
                        if (!StringsKt.isBlank(b)) {
                            block = b;
                        }
                        JSONArray jSONArrayOptJSONArray = o.optJSONArray("candidates");
                        if (jSONArrayOptJSONArray != null && (c = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
                            JSONObject jSONObjectOptJSONObject2 = c.optJSONObject("content");
                            JSONArray parts = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONArray("parts") : null;
                            if (parts != null) {
                                int i = 0;
                                int length = parts.length();
                                while (i < length) {
                                    JSONObject p = parts.getJSONObject(i);
                                    JSONObject o2 = o;
                                    if (!p.optBoolean("thought", false)) {
                                        sb.append(p.optString("text", ""));
                                    }
                                    i++;
                                    o = o2;
                                }
                            }
                            String f = c.optString("finishReason", "");
                            Intrinsics.checkNotNull(f);
                            if (!StringsKt.isBlank(f)) {
                                finish = f;
                            }
                            publishLive(sb, false);
                        }
                    } catch (Exception e) {
                    }
                }
            }
        }
        publishLive(sb, true);
        if (StringsKt.isBlank(sb)) {
            if (!StringsKt.isBlank(block)) {
                str = "Gemini ne request block ki (" + block + "). Prompt thoda badal ke try karo.";
            } else if (Intrinsics.areEqual(finish, "SAFETY") || Intrinsics.areEqual(finish, "PROHIBITED_CONTENT") || Intrinsics.areEqual(finish, "BLOCKLIST")) {
                str = "Gemini ne safety ki wajah se jawab nahi diya. Prompt badal ke try karo.";
            } else if (Intrinsics.areEqual(finish, "MAX_TOKENS")) {
                str = "Gemini ka output limit mein khatam ho gaya aur koi code nahi mila. Prompt chhota karke try karo.";
            } else {
                String str2 = finish;
                if (StringsKt.isBlank(str2)) {
                    str2 = "no reason";
                }
                str = "Gemini ne khaali response diya (" + ((Object) str2) + "). Dobara try karo.";
            }
            throw new GenFailure(str);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new GeminiResult(string, finish);
    }

    private final void publishLive(StringBuilder sb, boolean force) {
        long now = System.currentTimeMillis();
        if (force || now - lastLiveTick >= 150) {
            lastLiveTick = now;
            liveCode = StringsKt.takeLast(liveBase + ((Object) sb), 2400);
            ui.post(new Runnable() { // from class: com.candy.assistant.CodingEngine$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    CodingEngine.publishLive$lambda$17();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void publishLive$lambda$17() {
        Function0<Unit> function0 = liveListener;
        if (function0 != null) {
            function0.invoke();
        }
        Context it = appCtx;
        if (it != null) {
            LiveCodeOverlay.INSTANCE.update(it, liveCode);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x0091  */
    /* JADX WARN: Code duplicated, block: B:39:0x0094  */
    /* JADX WARN: Code duplicated, block: B:41:0x009d  */
    private final GeminiResult parseResponse(String body) throws JSONException, GenFailure {
        String str;
        String str2;
        try {
            JSONObject jSONObject = new JSONObject(body);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("candidates");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("promptFeedback");
                String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("blockReason") : null;
                String str3 = strOptString != null ? strOptString : "";
                throw new GenFailure(!StringsKt.isBlank(str3) ? "Gemini ne request block ki (" + str3 + "). Prompt thoda badal ke try karo." : "Gemini ne khaali response diya. Dobara try karo.");
            }
            JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(0);
            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("content");
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONArray("parts") : null;
            StringBuilder sb = new StringBuilder();
            if (jSONArrayOptJSONArray2 != null) {
                int length = jSONArrayOptJSONArray2.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i);
                    if (!jSONObject3.optBoolean("thought", false)) {
                        sb.append(jSONObject3.optString("text", ""));
                    }
                }
            }
            String strOptString2 = jSONObject2.optString("finishReason", "");
            if (StringsKt.isBlank(sb)) {
                if (strOptString2 != null) {
                    switch (strOptString2) {
                        case "SAFETY":
                        case "BLOCKLIST":
                            str2 = "Gemini ne safety ki wajah se jawab nahi diya. Prompt badal ke try karo.";
                            break;
                        case "MAX_TOKENS":
                            str2 = "Gemini ka output limit mein khatam ho gaya aur koi code nahi mila. Prompt chhota karke try karo.";
                            break;
                        case "PROHIBITED_CONTENT":
                            str2 = "Gemini ne safety ki wajah se jawab nahi diya. Prompt badal ke try karo.";
                            break;
                        default:
                            str = strOptString2;
                            if (StringsKt.isBlank(str)) {
                                str = "no reason";
                            }
                            str2 = "Gemini ne khaali response diya (" + ((Object) str) + "). Dobara try karo.";
                            break;
                    }
                } else {
                    str = strOptString2;
                    if (StringsKt.isBlank(str)) {
                        str = "no reason";
                    }
                    str2 = "Gemini ne khaali response diya (" + ((Object) str) + "). Dobara try karo.";
                }
                throw new GenFailure(str2);
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Intrinsics.checkNotNull(strOptString2);
            return new GeminiResult(string, strOptString2);
        } catch (Exception e) {
            throw new GenFailure("Gemini ka response samajh nahi aaya (invalid JSON).");
        }
    }

    private final String friendly(int code, String msg) {
        if (code != 401 && code != 403) {
            if (!StringsKt.contains((CharSequence) msg, (CharSequence) "api key", true)) {
                if (code == 404) {
                    return "Coding model 'gemini-3.8-flash' is key/project pe available nahi hai: " + msg + "\nApiConfig.CODING_MODEL me available text model likho.";
                }
                if (code == 429) {
                    return "Gemini quota khatam: " + msg + "\nNayi API key add karo (comma se alag), ya thodi der / kal try karo.";
                }
                return 500 <= code && code < 600 ? "Gemini server abhi busy hai (HTTP " + code + "). Thodi der baad dobara try karo." : "Gemini error (HTTP " + code + "): " + msg;
            }
        }
        return "API key reject ho gayi: " + msg + "\nAI Studio (aistudio.google.com/apikey) se nayi key banao aur ☰ > Gemini API Key me save karo.";
    }

    private final String apiKey(Context ctx) {
        SharedPreferences p = ctx.getSharedPreferences("mira_settings", 0);
        String saved = p.getString("gemini_api_key", "");
        if (saved == null) {
            saved = "";
        }
        String raw = StringsKt.isBlank(CandyLiveClient.INSTANCE.sanitizeKey(saved)) ? "" : saved;
        return CandyLiveClient.INSTANCE.sanitizeKey(raw);
    }

    private final String redact(String s, List<String> keys) {
        String out = s;
        for (String k : keys) {
            if (k.length() >= 8) {
                out = KtCompat.replace$default(out, k, "***", false, 4, (Object) null);
            }
        }
        return StringsKt.take(out, WhiteboardState.MAX_OPS);
    }

    private final String redact(String s, String key) {
        String out = s;
        if (key.length() >= 8) {
            out = KtCompat.replace$default(out, key, "***", false, 4, (Object) null);
        }
        return StringsKt.take(out, WhiteboardState.MAX_OPS);
    }

    private final String buildPrompt(String request, Map<String, String> base) {
        StringBuilder sb = new StringBuilder();
        sb.append("You are Candy Coding, an expert front-end engineer and UI designer. Build exactly what the user asks as a complete, WORKING web project using only HTML, CSS and JavaScript.\n");
        sb.append("The request may be in English, Hindi or Hinglish. Understand it, but write code, identifiers and on-screen text in clear English unless the user asks for another language.\n\n");
        sb.append("OUTPUT FORMAT (strict, parsed by a program):\n");
        sb.append("- Output ONLY files. No explanations, no markdown, no code fences.\n");
        sb.append("- Each file: a line `<<<FILE: path>>>`, then the complete file content, then a line `<<<END FILE>>>`.\n");
        sb.append("- After the last file output a line `<<<END PROJECT>>>`.\n");
        sb.append("- Always include index.html. Use style.css and script.js for most projects and link them with relative paths (`<link rel=\"stylesheet\" href=\"style.css\">`, `<script src=\"script.js\"></script>` at the end of body). Add extra .html/.css/.js/.json/.svg files only when really needed (max 8 files, no subfolders unless essential). No binary files.\n\n");
        sb.append("QUALITY RULES:\n");
        sb.append("- Every file must be COMPLETE. Never write placeholders such as \"...\", \"rest of code\" or \"TODO\". Never leave a file half-written.\n");
        sb.append("- No external dependencies: no CDN libraries, no web fonts, no remote images. Use a system font stack, inline SVG, CSS gradients and emoji instead.\n");
        sb.append("- Responsive, mobile-first layout with the viewport meta tag. Use CSS variables for a consistent palette, a clear type scale and spacing scale, subtle smooth animations, and respect prefers-reduced-motion.\n");
        sb.append("- Everything visible must work: buttons, menus, forms (with validation and a success state), tabs, filters, carts, modals. No dead links or decorative-only buttons.\n");
        sb.append("- Websites: modern, professional, polished design with real-looking content (no lorem ipsum).\n");
        sb.append("- Browser games: real gameplay with a requestAnimationFrame loop, keyboard AND touch controls (on-screen buttons or swipe), scoring, game over and restart, canvas that fits the screen.\n");
        sb.append("- Wrap any localStorage use in try/catch. Keep code readable and commented only where useful.\n\n");
        if (base != null && !base.isEmpty()) {
            sb.append("CURRENT PROJECT FILES:\n");
            for (Map.Entry<String, String> entry : base.entrySet()) {
                String path = entry.getKey();
                String content = entry.getValue();
                sb.append("<<<FILE: ").append(path).append(">>>\n").append(StringsKt.trimEnd(content, '\n')).append("\n<<<END FILE>>>\n");
            }
            sb.append("<<<END PROJECT>>>\n\n");
            sb.append("CHANGE REQUEST: ").append(request).append("\n\n");
            sb.append("Apply the change request to the project above. Output EVERY file of the updated project in full (unchanged files too), in the strict format.\n");
        } else {
            sb.append("USER REQUEST: ").append(request).append("\n");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: compiled from: CodingEngine.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001BO\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/candy/assistant/CodingEngine$Parsed;", "", "files", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "unclosed", "", "skipped", "sawEndProject", "", "<init>", "(Ljava/util/LinkedHashMap;Ljava/util/List;Ljava/util/List;Z)V", "getFiles", "()Ljava/util/LinkedHashMap;", "getUnclosed", "()Ljava/util/List;", "getSkipped", "getSawEndProject", "()Z", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Parsed {
        private final LinkedHashMap<String, String> files;
        private final boolean sawEndProject;
        private final List<String> skipped;
        private final List<String> unclosed;

        public Parsed(LinkedHashMap<String, String> files, List<String> unclosed, List<String> skipped, boolean sawEndProject) {
            Intrinsics.checkNotNullParameter(files, "files");
            Intrinsics.checkNotNullParameter(unclosed, "unclosed");
            Intrinsics.checkNotNullParameter(skipped, "skipped");
            this.files = files;
            this.unclosed = unclosed;
            this.skipped = skipped;
            this.sawEndProject = sawEndProject;
        }

        public final LinkedHashMap<String, String> getFiles() {
            return this.files;
        }

        public final boolean getSawEndProject() {
            return this.sawEndProject;
        }

        public final List<String> getSkipped() {
            return this.skipped;
        }

        public final List<String> getUnclosed() {
            return this.unclosed;
        }
    }

    public final String safePath(String p) {
        Intrinsics.checkNotNullParameter(p, "p");
        String s = StringsKt.trimStart(StringsKt.removePrefix(KtCompat.replace$default(StringsKt.trim((CharSequence) p).toString(), '\\', '/', false, 4, (Object) null), (CharSequence) "./"), '/');
        if ((s.length() == 0) || s.length() > MAX_PATH || KtCompat.contains$default((CharSequence) s, (CharSequence) "..", false, 2, (Object) null) || KtCompat.contains$default((CharSequence) s, (CharSequence) "//", false, 2, (Object) null) || !new Regex("^[A-Za-z0-9._/-]+$").matches(s)) {
            return null;
        }
        String ext = StringsKt.substringAfterLast(s, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
        if (!ALLOWED_EXT.contains(ext)) {
            return null;
        }
        String $this$count$iv = s;
        int count$iv = 0;
        for (int i = 0; i < $this$count$iv.length(); i++) {
            char element$iv = $this$count$iv.charAt(i);
            char it = element$iv == '/' ? (char) 1 : (char) 0;
            if (it != 0) {
                count$iv++;
            }
        }
        if (count$iv > 2) {
            return null;
        }
        return s;
    }

    private final String stripFences(String text) {
        String t = StringsKt.trim(text, '\r', '\n');
        List lines = CollectionsKt.toMutableList((Collection) KtCompat.split$default((CharSequence) t, new String[]{"\n"}, false, 0, 6, (Object) null));
        if (!lines.isEmpty() && KtCompat.startsWith$default(StringsKt.trim((CharSequence) CollectionsKt.first(lines)).toString(), "```", false, 2, (Object) null)) {
            lines.remove(0);
        }
        if (!lines.isEmpty() && Intrinsics.areEqual(StringsKt.trim((CharSequence) CollectionsKt.last(lines)).toString(), "```")) {
            lines.remove(CollectionsKt.getLastIndex(lines));
        }
        String t2 = KtCompat.joinToString$default(lines, "\n", null, null, 0, null, null, 62, null);
        return StringsKt.trimEnd((CharSequence) t2).toString() + "\n";
    }

    public final Parsed parse(String raw) {
        String str;
        List<String> groupValues;
        String str2;
        Intrinsics.checkNotNullParameter(raw, "raw");
        LinkedHashMap files = new LinkedHashMap();
        ArrayList unclosed = new ArrayList();
        ArrayList skipped = new ArrayList();
        String str3 = PROJECT_END;
        boolean endProject = KtCompat.contains$default((CharSequence) raw, (CharSequence) PROJECT_END, false, 2, (Object) null);
        List starts = SequencesKt.toList(KtCompat.findAll$default(FILE_START, raw, 0, 2, null));
        Iterator it = starts.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i;
            i++;
            MatchResult m = (MatchResult) it.next();
            String rawPath = m.getGroupValues().get(1);
            int contentStart = m.getRange().getLast() + 1;
            int nextStart = i2 + 1 < starts.size() ? ((MatchResult) starts.get(i2 + 1)).getRange().getFirst() : raw.length();
            int endIdx = KtCompat.indexOf$default((CharSequence) raw, FILE_END, contentStart, false, 4, (Object) null);
            boolean closed = endIdx >= 0 && endIdx < nextStart;
            List starts2 = starts;
            String strSubstring = closed ? raw.substring(contentStart, endIdx) : raw.substring(contentStart, nextStart);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String body = strSubstring;
            if (!closed) {
                body = KtCompat.substringBefore$default(body, str3, (String) null, 2, (Object) null);
            }
            String path = safePath(rawPath);
            if (path != null) {
                str2 = str3;
                if (files.size() < 12) {
                    files.put(path, stripFences(body));
                    if (!closed) {
                        unclosed.add(path);
                    }
                }
                starts = starts2;
                it = it;
                str3 = str2;
            } else {
                str2 = str3;
            }
            skipped.add(rawPath);
            starts = starts2;
            it = it;
            str3 = str2;
        }
        if (files.isEmpty()) {
            MatchResult fence = KtCompat.find$default(new Regex("(?s)```(?:html|HTML)?\\s*\\n(.*?)(?:```|$)"), raw, 0, 2, null);
            if (fence == null || (groupValues = fence.getGroupValues()) == null || (str = groupValues.get(1)) == null) {
                str = raw;
            }
            String doc = StringsKt.trim((CharSequence) str).toString();
            if (StringsKt.contains((CharSequence) doc, (CharSequence) "<html", true) || StringsKt.contains((CharSequence) doc, (CharSequence) "<!doctype", true)) {
                files.put("index.html", doc + "\n");
                if (!StringsKt.contains((CharSequence) doc, (CharSequence) "</html>", true)) {
                    unclosed.add("index.html");
                }
            }
        }
        return new Parsed(files, unclosed, skipped, endProject);
    }

    private final String verify(Parsed p, String finish) {
        if (p.getFiles().isEmpty()) {
            return "Gemini ke response mein koi usable code file nahi mili. Prompt thoda specific karke dobara try karo.";
        }
        String index = p.getFiles().get("index.html");
        if (index == null) {
            return "index.html generate nahi hui. Partial output save hai (status par tap karke dekho).";
        }
        if (!p.getUnclosed().isEmpty()) {
            return "Output adhoora reh gaya (incomplete: " + KtCompat.joinToString$default(p.getUnclosed(), ", ", null, null, 0, null, null, 62, null) + "). Partial output save hai, status par tap karke editor mein dekho; fir Update se complete karwao.";
        }
        if (!StringsKt.contains((CharSequence) index, (CharSequence) "</html>", true)) {
            return "index.html adhoori hai (</html> missing). Partial output save hai, dobara Generate karo.";
        }
        if (Intrinsics.areEqual(finish, "MAX_TOKENS")) {
            return "Output limit tak pahunch gaya, isliye project complete nahi maana gaya. Prompt chhota karo ya Update se continue karo.";
        }
        if (Intrinsics.areEqual(finish, "SAFETY") || Intrinsics.areEqual(finish, "RECITATION")) {
            return "Gemini ne output beech mein rok diya (" + finish + "). Project complete nahi hai.";
        }
        return null;
    }

    private final void setStage(final Stage s, final String d) {
        Runnable apply = new Runnable() { // from class: com.candy.assistant.CodingEngine$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CodingEngine.setStage$lambda$21(s, d);
            }
        };
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            apply.run();
        } else {
            ui.post(apply);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setStage$lambda$21(Stage $s, String $d) {
        Context it;
        stage = $s;
        detail = $d;
        if (!INSTANCE.isBusy() && (it = appCtx) != null) {
            LiveCodeOverlay.INSTANCE.hide(it);
        }
        Function0<Unit> function0 = listener;
        if (function0 != null) {
            function0.invoke();
        }
    }
}

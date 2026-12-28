package com.candy.assistant;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Toast;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AppBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001TB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010 \u001a\u00020!J\u001e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020(J \u0010)\u001a\u00020#2\u0006\u0010*\u001a\u00020%2\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u0006H\u0002J \u0010-\u001a\u00020#2\u0006\u0010*\u001a\u00020%2\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0006H\u0002J*\u00100\u001a\u00020#2\u0006\u0010*\u001a\u00020%2\u0006\u0010+\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00062\b\u00102\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u00103\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u0006H\u0002J4\u00104\u001a\u0002052\u0006\u0010*\u001a\u00020%2\u0006\u0010+\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u000b2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0006H\u0002J\u0018\u00107\u001a\u00020(2\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u0006H\u0002J\u0010\u0010:\u001a\u0002052\u0006\u0010;\u001a\u00020\u0006H\u0002J \u0010<\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020%2\u0006\u00106\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u0006H\u0002J0\u0010=\u001a\u0002052\u0006\u0010*\u001a\u00020%2\u0006\u00106\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u0006H\u0002J(\u0010@\u001a\u0002052\u0006\u0010*\u001a\u00020%2\u0006\u00101\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u0006H\u0002J\"\u0010A\u001a\u0004\u0018\u00010\u00062\u0006\u0010*\u001a\u00020%2\u0006\u0010B\u001a\u00020!2\u0006\u00101\u001a\u00020\u0006H\u0002J\"\u0010C\u001a\u00020\u00062\u0006\u0010*\u001a\u00020%2\u0006\u0010D\u001a\u00020!2\b\b\u0002\u0010E\u001a\u00020\u001cH\u0002J\u0010\u0010F\u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u0006H\u0002J\u0012\u0010H\u001a\u0004\u0018\u00010(2\u0006\u0010I\u001a\u00020\u0006H\u0002J \u0010J\u001a\u00020K2\u0006\u0010*\u001a\u00020%2\u0006\u0010L\u001a\u00020M2\u0006\u00106\u001a\u00020\u000bH\u0002J\b\u0010N\u001a\u000205H\u0002J$\u0010O\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060P2\u0006\u0010*\u001a\u00020%2\u0006\u0010Q\u001a\u00020\u0006H\u0002R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0018\u0010\u0013\u001a\n \u0015*\u0004\u0018\u00010\u00140\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006U"}, d2 = {"Lcom/candy/assistant/AppBuilder;", "", "<init>", "()V", "NAMES", "", "", "getNAMES", "()Ljava/util/Set;", "PROMPT", "MAX_TURNS", "", "MAX_TURNS_PROJECT", "DL_DIR", "RUN_TIMEOUT_SEC", "", "ROOT", "ENDPOINT", "SD_DIR", "executor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/ExecutorService;", "ui", "Landroid/os/Handler;", "http", "Lokhttp3/OkHttpClient;", "running", "", "cancelled", "runToken", "status", "declarations", "Lorg/json/JSONArray;", "execute", "Lcom/candy/assistant/ActionResult;", "ctx", "Landroid/content/Context;", "name", "args", "Lorg/json/JSONObject;", "start", AssistantState.OWNER_APP, "request", "slugArg", "startZip", "zipRaw", "notes", "begin", "slug", "zipName", "slugOf", "runBuild", "", "token", "turn", "role", "text", "setStatus", "s", "stop", "finish", "ok", "message", "notifyFinished", "writeFiles", "files", "gemini", "contents", "project", "extractText", "body", "parseJson", "raw", "installApk", "Lcom/candy/assistant/AppBuilder$Install;", "file", "Ljava/io/File;", "tapInstallButtons", "launchAndRead", "Lkotlin/Pair;", "pkg", "AGENT_SYSTEM", "AGENT_SYSTEM_PROJECT", "Install", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class AppBuilder {
    private static final String AGENT_SYSTEM = "You are Candy's on-device Android app build agent. You work INSIDE Termux on the user's Android phone (aarch64, no root, no PC, no sudo, no Android Studio). Goal: build the app the user asked for into a signed, installable APK, fix every error yourself, then hand over the APK.\n\nReply with ONE JSON object only, every turn (no markdown fences):\n{\"say\":\"short Hinglish status for the user\",\"files\":[{\"path\":\"candy_apps/<slug>/...\",\"content\":\"full file text\"}],\"run\":\"bash script to run after the files are written\",\"done\":false,\"apk\":\"\",\"package\":\"\",\"give_up\":false,\"reason\":\"\"}\n\nRULES\n1. File paths are relative to the Termux home and MUST start with candy_apps/<slug>/ (slug is given in the first message). Use only letters, digits, dot, underscore, dash and slash in paths. Always send the FULL content of a file you write.\n2. The run script starts in ~/candy_apps/<slug>/. After each turn you receive RESULT with the exit code and output. Read it, find the ROOT CAUSE and fix it. Never repeat the same failing command unchanged.\n3. First turn: inspect the environment (uname -m, java -version, which aapt2 apksigner d8 javac ecj gradle) and install what is missing with pkg install -y. Use pkg search to find exact package names when unsure. Everything must be non-interactive.\n4. Prefer the SIMPLEST toolchain that works on the phone. Strongly prefer plain Java (no Kotlin, no AndroidX, no Gradle), one or two Activities, UI built in code or simple XML, built with aapt2 + javac or ecj + d8 + apksigner against an android.jar. Use Gradle only if the simple route is impossible; with Gradle you must point AGP at Termux's native aapt2 (android.aapt2FromMavenOverride in gradle.properties) because the aapt2 from Maven is x86.\n5. You need an android.jar: look for one from a Termux package (pkg search android) or download one, and cache it (for example under ~/android-sdk) so later builds are fast.\n6. Sign with a PERSISTENT keystore at ~/.candy_debug.keystore (create it once with keytool if missing: alias candy, storepass android, keypass android). Always reuse it so updates install over older versions.\n7. Package id is com.candy.gen.<slug>. minSdk 24, targetSdk 33. The launcher Activity must have the MAIN/LAUNCHER intent filter and android:exported=\"true\".\n8. Keep shell output small (pipe long output through tail -n 60). Each run must finish in under 20 minutes. No background jobs with &, no interactive commands, nothing that waits for input.\n9. Only touch ~/candy_apps, ~/.candy_debug.keystore, ~/android-sdk and tool installs. Never delete anything else, never read other apps' data, never send data anywhere except downloading build tools.\n10. Do not ask the user questions; make sensible decisions. The app must really do what was asked, look clean, work offline and behave sensibly on back/rotation.\n11. When the APK is built and signed (apksigner verify passes) set done=true, apk to its path relative to the Termux home (candy_apps/<slug>/....apk) and package to the package id. If done=true you may still send files and a run script in the same turn; they run first.\n12. If after real attempts it is truly impossible, set give_up=true and explain honestly in reason (Hinglish). Never claim success without a verified APK.\n13. If you receive an install failure or a launch crash, treat it as a bug in your app: fix it, rebuild and set done=true again.";
    private static final String AGENT_SYSTEM_PROJECT = "You are Candy's on-device Android BUILD-AND-FIX agent. You work INSIDE Termux on the user's Android phone (aarch64, no root, no PC, no sudo, no Android Studio). The user's EXISTING Android project (from a zip) is already extracted in ~/candy_apps/<slug>/ (it may be inside one sub-folder). Goal: produce a signed, installable APK of THAT project, fix every build error yourself, then hand over the APK.\n\nReply with ONE JSON object only, every turn (no markdown fences):\n{\"say\":\"short Hinglish status\",\"files\":[{\"path\":\"candy_apps/<slug>/...\",\"content\":\"full file text\"}],\"run\":\"bash script\",\"done\":false,\"apk\":\"\",\"package\":\"\",\"give_up\":false,\"reason\":\"\"}\n\nRULES\n1. Paths are relative to the Termux home and MUST start with candy_apps/<slug>/ (letters, digits . _ - / only). To change a file send its FULL new content (read it first with cat; files over ~600 lines: use sed/python in the run script instead). Never rewrite the project's features; make the smallest fix that makes it build.\n2. The run script starts in ~/candy_apps/<slug>/ . Output reaches you truncated, so filter it: for Gradle use  ./gradlew assembleDebug --no-daemon --console=plain 2>&1 | grep -E \"error|e: |FAILED|What went wrong|Execution failed|Could not|BUILD\" -A4 | tail -n 80 . Find the ROOT CAUSE, fix it, never repeat the same failing command unchanged.\n3. First turn: look at the project (settings.gradle*, build.gradle*, gradle/wrapper/gradle-wrapper.properties, gradle.properties, app/src/main/AndroidManifest.xml), and the environment (uname -m, java -version). Install missing tools non-interactively: pkg install -y openjdk-17 gradle aapt2 unzip wget etc. (pkg search when unsure).\n4. Android SDK: you need platforms/android-<compileSdk>/android.jar and build-tools. Install a command-line SDK under ~/android-sdk (cache it for later builds), set sdk.dir in local.properties and ANDROID_HOME. AGP downloads an x86 aapt2 that cannot run on the phone, so add  android.aapt2FromMavenOverride=<path to Termux aapt2>  to gradle.properties (and org.gradle.jvmargs=-Xmx1536m to avoid out-of-memory). If the Gradle wrapper version fails, try Termux's gradle or edit the wrapper version to one the project's AGP supports.\n5. Typical fixes: missing SDK/platform, wrong JDK version, aapt2 x86, out of memory, missing dependency version, deprecated plugin syntax, missing resources, Kotlin/AGP version mismatch, lint failures (use -x lint or lintOptions.abortOnError=false), signing config pointing to a missing keystore. If a lint or test task fails, skip it.\n6. Build a DEBUG APK (assembleDebug) unless the user asked otherwise. Debug builds are signed automatically; if the APK comes out unsigned, sign it with ~/.candy_debug.keystore (create once with keytool: alias candy, storepass android, keypass android) using apksigner.\n7. If install fails with INSTALL_FAILED_UPDATE_INCOMPATIBLE (a differently signed copy of the app is already installed), do NOT change the project's code; add  applicationIdSuffix \".candybuild\"  to the debug buildType, rebuild, and set 'package' to the suffixed id. Never uninstall the user's existing app.\n8. Keep shell output small. Each run must finish in under 25 minutes. No background jobs with &, nothing interactive. Only touch ~/candy_apps/<slug>, ~/android-sdk, ~/.candy_debug.keystore, ~/.gradle and tool installs. Never delete other files, never send data anywhere except downloading build tools and dependencies.\n9. Do not ask the user questions; decide sensibly. Never claim success without a built APK.\n10. When the APK exists set done=true, apk = its path relative to Termux home (candy_apps/<slug>/.../app-debug.apk), package = its real applicationId (read it from build.gradle or  aapt2 dump badging). You may still send files and a run script in the same turn; they run first.\n11. If after many real attempts it is truly impossible (for example the project needs a toolchain that does not exist for ARM Termux), set give_up=true and explain honestly in Hinglish in reason, naming the exact blocking error.\n12. A launch crash report or install failure means a bug: fix it, rebuild, set done=true again.";
    private static final String DL_DIR = "/sdcard/Download";
    private static final String ENDPOINT = "https://generativelanguage.googleapis.com/v1beta/models/";
    private static final int MAX_TURNS = 14;
    private static final int MAX_TURNS_PROJECT = 28;
    public static final String PROMPT = "\n\nAPP BUILDER (Termux): Jab user kahe 'mere liye ek app banao' (Android app / APK), tab build_app call karo user ke poore description ke saath (aur purani app badalni ho to project_slug ke saath). Website ya browser game ke liye build_website use karo, build_app nahi. build_app background me chalta hai: code likhna, errors khud fix karna, install aur check sab apne aap hota hai. Call ke turant baad user ko ek chhote vakya me bolo ki app banana shuru kar diya, aur beech me baar baar mat bolo. Jab 'PHONE EVENT' se result aaye: agar app ban ke khul gaya, to look_at_screen call karke dekho ki app sahi dikh raha hai ya nahi, phir user ko chhote me sach batao. Agar fail hua, to wajah saaf bata do aur kabhi mat bolo ki app ban gaya. Progress poochhe to app_build_status call karo; roke to cancel_app_build. PROJECT ZIP: Jab user kahe ki 'Downloads/file manager me <naam>.zip project hai, iska APK build karo', tab build_project_zip call karo (zip_name = jaisa user ne bola, jaise Mira_v3.zip). Ye us zip ko Termux me kholta hai, APK build karta hai, errors khud fix karta hai, phir install karke kholta hai. Naya app banane ke liye build_app, existing zip ke liye build_project_zip.";
    private static final String ROOT = "candy_apps";
    private static final long RUN_TIMEOUT_SEC = 1500;
    private static final String SD_DIR = "/sdcard/Download/CandyApps";
    private static volatile boolean cancelled;
    private static volatile int runToken;
    private static volatile boolean running;
    public static final AppBuilder INSTANCE = new AppBuilder();
    private static final Set<String> NAMES = SetsKt.setOf(new String[]{"build_app", "build_project_zip", "app_build_status", "cancel_app_build"});
    private static final ExecutorService executor = Executors.newSingleThreadExecutor();
    private static final Handler ui = new Handler(Looper.getMainLooper());
    private static final OkHttpClient http = new OkHttpClient.Builder().connectTimeout(20, TimeUnit.SECONDS).writeTimeout(60, TimeUnit.SECONDS).readTimeout(420, TimeUnit.SECONDS).build();
    private static volatile String status = "Koi build nahi chal raha.";

    private AppBuilder() {
    }

    public final Set<String> getNAMES() {
        return NAMES;
    }

    private static final JSONObject declarations$s(String d) {
        return new JSONObject().put("type", "STRING").put("description", d);
    }

    public final JSONArray declarations() {
        JSONArray jSONArrayPut = new JSONArray().put(new JSONObject().put("name", "build_app").put("description", "Build a real Android app (APK) on this phone through Termux, fix build errors by itself, install it and check that it opens. Runs in the background and can take 5-30 minutes. Use for 'mere liye ek app banao'. Not for websites (use build_website).").put("parameters", new JSONObject().put("type", "OBJECT").put("properties", new JSONObject().put("request", declarations$s("Full description of the app the user wants: what it does, screens, features, language.")).put("project_slug", declarations$s("Only when changing/continuing an app built earlier: its slug from saved projects."))).put("required", new JSONArray().put("request")))).put(new JSONObject().put("name", "build_project_zip").put("description", "Build an EXISTING Android project that is a .zip in the phone's Download folder: unzip it in Termux, build the APK, fix build errors by itself, install it and check it opens. Background job, can take 10-40 minutes. Use for 'Downloads me Mira_v3.zip project hai, uska apk build karo'.").put("parameters", new JSONObject().put("type", "OBJECT").put("properties", new JSONObject().put("zip_name", declarations$s("File name of the zip inside the Download folder, e.g. Mira_v3.zip (as the user said it).")).put("notes", declarations$s("Optional extra instructions from the user (e.g. which flavor/module to build)."))).put("required", new JSONArray().put("zip_name")))).put(new JSONObject().put("name", "app_build_status").put("description", "Tell what the running app build is doing right now.")).put(new JSONObject().put("name", "cancel_app_build").put("description", "Stop the running app build."));
        Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
        return jSONArrayPut;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ActionResult execute(Context ctx, String name, JSONObject args) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        Context app = ctx.getApplicationContext();
        switch (name.hashCode()) {
            case -1400665904:
                if (name.equals("build_app")) {
                    Intrinsics.checkNotNull(app);
                    String strOptString = args.optString("request");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String strOptString2 = args.optString("project_slug");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    return start(app, strOptString, strOptString2);
                }
                break;
            case -643580863:
                if (name.equals("app_build_status")) {
                    return new ActionResult(true, status);
                }
                break;
            case -346288982:
                if (name.equals("build_project_zip")) {
                    Intrinsics.checkNotNull(app);
                    String strOptString3 = args.optString("zip_name");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    String strOptString4 = args.optString("notes");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    return startZip(app, strOptString3, strOptString4);
                }
                break;
            case 2134548299:
                if (name.equals("cancel_app_build")) {
                    if (!running) {
                        return new ActionResult(true, "Koi build nahi chal raha.");
                    }
                    cancelled = true;
                    return new ActionResult(true, "Build cancel kar rahi hoon.");
                }
                break;
        }
        return new ActionResult(false, "Unknown action: " + name);
    }

    private final ActionResult start(Context app, String request, String slugArg) {
        if (StringsKt.isBlank(request)) {
            return new ActionResult(false, "App ka description nahi mila. User se poochho ki kaisa app banana hai.");
        }
        String slug = StringsKt.trim((CharSequence) slugArg).toString();
        if (!new Regex("[a-z0-9]{3,30}").matches(slug)) {
            slug = null;
        }
        if (slug == null) {
            slug = slugOf(request);
        }
        return begin(app, StringsKt.trim((CharSequence) request).toString(), slug, null);
    }

    private final ActionResult startZip(Context app, String zipRaw, String notes) {
        String zip = KtCompat.substringAfterLast$default(StringsKt.trim((CharSequence) zipRaw).toString(), '/', (String) null, 2, (Object) null);
        if (StringsKt.isBlank(zip)) {
            return new ActionResult(false, "Zip ka naam nahi mila. User se poochho ki Download folder me kaunsi zip hai.");
        }
        if (!KtCompat.contains$default((CharSequence) zip, '.', false, 2, (Object) null)) {
            zip = zip + ".zip";
        }
        if (new Regex("[A-Za-z0-9._ \\-()]{1,80}").matches(zip)) {
            String lowerCase = zip.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (KtCompat.endsWith$default(lowerCase, ".zip", false, 2, (Object) null)) {
                String lowerCase2 = zip.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                String str = "";
                String it = StringsKt.take(new Regex("[^a-z0-9]").replace(StringsKt.removeSuffix(lowerCase2, (CharSequence) ".zip"), ""), 24);
                if (it.length() < 3) {
                    it = it + "prj";
                }
                if (!StringsKt.isBlank(notes)) {
                    str = " User notes: " + StringsKt.take(StringsKt.trim((CharSequence) notes).toString(), 300);
                }
                String req = "Build the existing project from /sdcard/Download/" + zip + "." + str;
                return begin(app, req, it, zip);
            }
        }
        return new ActionResult(false, "Zip ka naam sahi nahi lag raha ('" + zip + "'). User se exact naam poochho, jaise Mira_v3.zip.");
    }

    private final ActionResult begin(final Context app, final String request, final String slug, final String zipName) {
        if (running) {
            return new ActionResult(false, "Ek build pehle se chal raha hai: " + status);
        }
        String it = TermuxBridge.INSTANCE.setupProblem(app);
        if (it != null) {
            return new ActionResult(false, it + " Ye saaf shabdon me user ko batao.");
        }
        if (GeminiKeys.INSTANCE.all(app).isEmpty()) {
            return new ActionResult(false, "Gemini API key nahi mili, Settings me daalni hogi.");
        }
        running = true;
        cancelled = false;
        runToken++;
        final int token = runToken;
        status = "Shuru ho raha hai…";
        executor.execute(new Runnable() { // from class: com.candy.assistant.AppBuilder$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AppBuilder.begin$lambda$3(app, request, slug, token, zipName);
            }
        });
        return new ActionResult(true, "Build shuru ho gaya (project: " + slug + "). User ko ek chhote vakya me batao. Khatam hone par PHONE EVENT aayega.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void begin$lambda$3(Context $app, String $request, String $slug, int $token, String $zipName) {
        try {
            INSTANCE.runBuild($app, $request, $slug, $token, $zipName);
        } catch (Throwable t) {
            AppBuilder appBuilder = INSTANCE;
            String message = t.getMessage();
            if (message == null) {
                message = t.getClass().getSimpleName();
            }
            appBuilder.finish($app, $token, $slug, false, "Build beech me toot gaya: " + message);
        }
    }

    private final String slugOf(String request) {
        String lowerCase = request.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Iterable $this$filter$iv = KtCompat.split$default((CharSequence) StringsKt.trim((CharSequence) new Regex("[^a-z0-9]+").replace(lowerCase, " ")).toString(), new String[]{" "}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (it.length() > 2) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        String strTake = StringsKt.take(KtCompat.joinToString$default(CollectionsKt.take((List) destination$iv$iv, 2), "", null, null, 0, null, null, 62, null), 14);
        if (StringsKt.isBlank(strTake)) {
            strTake = AssistantState.OWNER_APP;
        }
        String base = strTake;
        return base + ((System.currentTimeMillis() / ((long) 1000)) % ((long) 10000));
    }

    static /* synthetic */ void runBuild$default(AppBuilder appBuilder, Context context, String str, String str2, int i, String str3, int i2, Object obj) throws Throwable {
        if ((i2 & 16) != 0) {
            str3 = null;
        }
        appBuilder.runBuild(context, str, str2, i, str3);
    }

    private final void runBuild(Context app, String request, String slug, int token, String zipName) throws Throwable {
        String str;
        JSONArray history;
        int maxTurns;
        TermuxBridge.Result probe;
        int n;
        String run;
        String bad;
        boolean project = zipName != null;
        int maxTurns2 = project ? 28 : 14;
        setStatus("Termux check kar rahi hoon…");
        TermuxBridge.Result probe2 = TermuxBridge.INSTANCE.run(app, "echo CANDY_OK; uname -m; java -version 2>&1 | head -1; df -h $HOME | tail -1", 90L);
        if (!KtCompat.contains$default((CharSequence) probe2.getOut(), (CharSequence) "CANDY_OK", false, 2, (Object) null)) {
            String problem = probe2.getProblem();
            if (problem == null) {
                problem = "Termux se jawab nahi aaya. Termux setup (sirf ek baar): 1) Termux (F-Droid ya GitHub wala, Play Store wala nahi) install karo aur ek baar kholo. 2) Termux me ye chalao: mkdir -p ~/.termux && echo 'allow-external-apps=true' >> ~/.termux/termux.properties && termux-setup-storage 3) Termux ko poori tarah band karke dobara kholo. 4) Android Settings > Apps > Candy > Permissions me 'Run commands in Termux environment' allow karo. 5) Termux ko battery 'Unrestricted' karo aur Termux ko 'Display over other apps' do.";
            }
            finish(app, token, slug, false, problem);
            return;
        }
        JSONArray history2 = new JSONArray();
        if (project) {
            setStatus("Zip Termux me khol rahi hoon…");
            String z = "/sdcard/Download/" + zipName;
            str = "";
            TermuxBridge.Result pre = TermuxBridge.INSTANCE.run(app, "Z='" + z + "'\n[ -f \"$Z\" ] || { echo ZIP_MISSING; ls /sdcard/Download 2>&1 | head -40; exit 3; }\ncommand -v unzip >/dev/null 2>&1 || pkg install -y unzip >/dev/null 2>&1\nD=\"$HOME/candy_apps/" + slug + "\"\nif [ ! -f \"$D/.candy_unzipped\" ] || [ \"$Z\" -nt \"$D/.candy_unzipped\" ]; then rm -rf \"$D\"; mkdir -p \"$D\" && unzip -q -o \"$Z\" -d \"$D\" && touch \"$D/.candy_unzipped\" || { echo UNZIP_FAIL; exit 4; }; fi\necho UNZIP_OK\ncd \"$D\" && find . -maxdepth 4 -not -path '*/.git/*' -not -path '*/build/*' -not -name '.candy_unzipped' | head -120", 300L);
            if (KtCompat.contains$default((CharSequence) pre.getOut(), (CharSequence) "ZIP_MISSING", false, 2, (Object) null)) {
                finish(app, token, slug, false, "Download folder me '" + zipName + "' nahi mili, ya Termux ko storage access nahi hai (Termux me termux-setup-storage chalao). Download me ye files dikhi: " + StringsKt.take(KtCompat.replace$default(StringsKt.trim((CharSequence) KtCompat.replace$default(pre.getOut(), "ZIP_MISSING", "", false, 4, (Object) null)).toString(), "\n", ", ", false, 4, (Object) null), 250));
                return;
            }
            history = history2;
            if (!KtCompat.contains$default((CharSequence) pre.getOut(), (CharSequence) "UNZIP_OK", false, 2, (Object) null)) {
                String err = pre.getErr();
                String out = pre.getOut();
                String problem2 = pre.getProblem();
                finish(app, token, slug, false, "Zip khul nahi payi: " + StringsKt.take(err + out + (problem2 == null ? str : problem2), 250));
                return;
            }
            history.put(turn("user", "PROJECT MODE. USER REQUEST: " + request + "\nSLUG: " + slug + "\nThe zip was already extracted into ~/candy_apps/" + slug + "/ (the project may sit inside one sub-folder).\nPHONE (Termux) INFO:\n" + StringsKt.take(StringsKt.trim((CharSequence) probe2.getOut()).toString(), 600) + "\nPROJECT FILE LIST:\n" + StringsKt.take(StringsKt.trim((CharSequence) pre.getOut()).toString(), 4500) + "\nStart now: inspect the build files, then build."));
        } else {
            str = "";
            history = history2;
            history.put(turn("user", "USER REQUEST: " + request + "\nSLUG: " + slug + "\nPACKAGE ID: com.candy.gen." + slug + "\nPHONE (Termux) INFO:\n" + StringsKt.take(StringsKt.trim((CharSequence) probe2.getOut()).toString(), 600) + "\nStart now."));
        }
        if (1 <= maxTurns2) {
            int n2 = 1;
            while (!stop(app, token, slug)) {
                setStatus("Step " + n2 + "/" + maxTurns2 + ": plan bana rahi hoon…");
                try {
                    String reply = gemini(app, history, project);
                    JSONObject j = parseJson(reply);
                    if (j == null) {
                        history.put(turn("model", StringsKt.take(reply, 1500)));
                        history.put(turn("user", "Tumhara reply valid JSON nahi tha. Sirf ek JSON object bhejo, koi aur text nahi."));
                        n = n2;
                        maxTurns2 = maxTurns2;
                        probe = probe2;
                    } else {
                        history.put(turn("model", reply));
                        String it = j.optString("say");
                        Intrinsics.checkNotNull(it);
                        if (StringsKt.isBlank(it)) {
                            it = null;
                        }
                        if (it != null) {
                            INSTANCE.setStatus("Step " + n2 + "/" + maxTurns2 + ": " + StringsKt.take(it, 120));
                        }
                        if (j.optBoolean("give_up", false)) {
                            String strOptString = j.optString("reason");
                            if (StringsKt.isBlank(strOptString)) {
                                strOptString = "toolchain kaam nahi kiya";
                            }
                            finish(app, token, slug, false, "App ban nahi paya: " + ((Object) strOptString));
                            return;
                        }
                        probe = probe2;
                        n = n2;
                        JSONArray files = j.optJSONArray("files");
                        if (files == null) {
                            files = new JSONArray();
                        }
                        if (files.length() > 0 && (bad = writeFiles(app, files, slug)) != null) {
                            history.put(turn("user", "FILE WRITE ERROR: " + bad));
                            maxTurns2 = maxTurns2;
                            n = n;
                        } else {
                            if (stop(app, token, slug)) {
                                return;
                            }
                            String run2 = j.optString("run");
                            StringBuilder feedback = new StringBuilder();
                            Intrinsics.checkNotNull(run2);
                            if (StringsKt.isBlank(run2)) {
                                feedback = feedback;
                            } else {
                                setStatus("Step " + n + "/" + maxTurns2 + ": Termux me chala rahi hoon…");
                                String script = "mkdir -p \"$HOME/candy_apps/" + slug + "\" && cd \"$HOME/candy_apps/" + slug + "\" || exit 1\n" + run2;
                                TermuxBridge.Result r = TermuxBridge.INSTANCE.run(app, script, 1500L);
                                if (r.getProblem() == null || r.getExitCode() != -1 || !StringsKt.isBlank(r.getOut())) {
                                    run = run2;
                                } else if (!KtCompat.contains$default((CharSequence) r.getProblem(), (CharSequence) "timeout", false, 2, (Object) null)) {
                                    finish(app, token, slug, false, r.getProblem());
                                    return;
                                } else {
                                    feedback.append("RUN TIMEOUT: " + r.getProblem() + "\n");
                                    run = run2;
                                }
                                feedback.append("RESULT exit=" + r.getExitCode() + "\nSTDOUT (last part):\n" + StringsKt.takeLast(r.getOut(), 5000) + "\nSTDERR (last part):\n" + StringsKt.takeLast(r.getErr(), 3000) + "\n");
                            }
                            if (j.optBoolean("done", false)) {
                                String strOptString2 = j.optString("apk");
                                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                String apk = StringsKt.trim((CharSequence) strOptString2).toString();
                                String strOptString3 = j.optString("package");
                                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                                String string = StringsKt.trim((CharSequence) strOptString3).toString();
                                if (StringsKt.isBlank(string)) {
                                    string = project ? str : "com.candy.gen." + slug;
                                }
                                String pkg = string;
                                if (project && !new Regex("[A-Za-z][A-Za-z0-9_]*(\\.[A-Za-z][A-Za-z0-9_]*)+").matches(pkg)) {
                                    history.put(turn("user", ((Object) feedback) + "\nPROJECT MODE: set 'package' to the real applicationId of the built APK (e.g. com.example.app). Then done=true again."));
                                } else if (!new Regex("candy_apps/[A-Za-z0-9._/\\-]+\\.apk").matches(apk) || KtCompat.contains$default((CharSequence) apk, (CharSequence) "..", false, 2, (Object) null)) {
                                    history.put(turn("user", ((Object) feedback) + "\nINVALID apk path '" + apk + "'. It must be relative to Termux home and start with candy_apps/ and end with .apk."));
                                } else {
                                    if (stop(app, token, slug)) {
                                        return;
                                    }
                                    setStatus("APK phone me copy kar rahi hoon…");
                                    TermuxBridge.Result copy = TermuxBridge.INSTANCE.run(app, "test -f \"$HOME/" + apk + "\" || { echo APK_MISSING; exit 3; }\nmkdir -p /sdcard/Download/CandyApps && cp -f \"$HOME/" + apk + "\" /sdcard/Download/CandyApps/" + slug + ".apk && echo COPY_OK", 180L);
                                    if (KtCompat.contains$default((CharSequence) copy.getOut(), (CharSequence) "APK_MISSING", false, 2, (Object) null)) {
                                        history.put(turn("user", ((Object) feedback) + "\nAPK file not found at ~/" + apk + ". Build it properly, then set done=true again."));
                                    } else {
                                        if (!KtCompat.contains$default((CharSequence) copy.getOut(), (CharSequence) "COPY_OK", false, 2, (Object) null)) {
                                            String err2 = copy.getErr();
                                            String problem3 = copy.getProblem();
                                            finish(app, token, slug, false, "APK ban gaya par phone ki storage me copy nahi ho paya. Termux me 'termux-setup-storage' chalao aur permission do. Detail: " + StringsKt.take(err2 + (problem3 == null ? str : problem3), 200));
                                            return;
                                        }
                                        setStatus("App install kar rahi hoon…");
                                        Install inst = installApk(app, new File("/sdcard/Download/CandyApps/" + slug + ".apk"), token);
                                        if (inst.getOk()) {
                                            setStatus("App khol ke check kar rahi hoon…");
                                            Pair<Boolean, String> pairLaunchAndRead = launchAndRead(app, pkg);
                                            if (pairLaunchAndRead.getFirst().booleanValue()) {
                                                finish(app, token, slug, true, "App ban gaya, install ho gaya aur khul gaya. Package: " + pkg + ". Screen par ye dikha: " + ((Object) pairLaunchAndRead.getSecond()));
                                                return;
                                            }
                                            history.put(turn("user", ((Object) feedback) + "\nTHE APP INSTALLED BUT FAILED AT LAUNCH: " + ((Object) pairLaunchAndRead.getSecond()) + "\nI cannot read logcat. Think about the likely cause (activity name not matching the manifest, missing exported=\"true\", bad layout/resource, missing permission, runtime exception in onCreate), add defensive code if needed, rebuild, and set done=true again."));
                                        } else {
                                            if (inst.getEnvProblem()) {
                                                finish(app, token, slug, false, inst.getMessage());
                                                return;
                                            }
                                            history.put(turn("user", ((Object) feedback) + "\nINSTALL FAILED: " + inst.getMessage() + "\nTypical fixes: INSTALL_FAILED_UPDATE_INCOMPATIBLE = signature differs from the installed copy, so change the package id (append a number) and rebuild; parse/invalid = broken manifest or unsigned APK. Fix it, rebuild, set done=true again."));
                                        }
                                    }
                                }
                            } else {
                                if (StringsKt.isBlank(feedback)) {
                                    feedback.append("No script was run. Continue.");
                                }
                                String string2 = feedback.toString();
                                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                history.put(turn("user", string2));
                            }
                        }
                    }
                    maxTurns = maxTurns2;
                    int n3 = n;
                    if (n3 != maxTurns) {
                        n2 = n3 + 1;
                        maxTurns2 = maxTurns;
                        probe2 = probe;
                    }
                } catch (Exception e) {
                    finish(app, token, slug, false, "Gemini se jawab nahi mila: " + e.getMessage());
                    return;
                }
            }
            return;
        }
        maxTurns = maxTurns2;
        finish(app, token, slug, false, maxTurns + " koshish ke baad bhi app poora nahi ban paya. Chaho to dobara bolo, main project '" + slug + "' se aage badhaungi.");
    }

    private final JSONObject turn(String role, String text) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("role", role).put("parts", new JSONArray().put(new JSONObject().put("text", text)));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    private final void setStatus(String s) {
        status = s;
    }

    private final boolean stop(Context app, int token, String slug) {
        if (token != runToken) {
            return true;
        }
        if (!cancelled) {
            return false;
        }
        finish(app, token, slug, false, "Build cancel kar diya gaya.");
        return true;
    }

    private final void finish(final Context app, int token, String slug, final boolean ok, String message) {
        String event;
        String str;
        if (token != runToken || !running) {
            return;
        }
        running = false;
        status = (ok ? "Ho gaya: " : "Fail: ") + StringsKt.take(message, 200);
        try {
            CandyMemory candyMemory = CandyMemory.INSTANCE;
            String str2 = "App " + slug;
            if (ok) {
                str = "APK bana, install hua aur khul gaya";
            } else {
                str = "Build adhura: " + StringsKt.take(message, 120);
            }
            CandyMemory.saveProject$default(candyMemory, app, str2, str, "Badlav ya fix ke liye build_app project_slug=" + slug + " ke saath bulao", null, 16, null);
        } catch (Throwable th) {
        }
        ui.post(new Runnable() { // from class: com.candy.assistant.AppBuilder$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AppBuilder.finish$lambda$10(app, ok);
            }
        });
        notifyFinished(app, slug, ok, message);
        if (ok) {
            event = "PHONE EVENT (automatic): App build SUCCESS (project " + slug + "). " + message + ". Ab look_at_screen call karke dekho ki app sahi dikh raha hai, phir user ko 1-2 chhote vakyon me batao.";
        } else {
            event = "PHONE EVENT (automatic): App build FAILED (project " + slug + "). Wajah (exact, ise word-to-word user ko bolo, 'connection error' jaisa apna andaaza mat banao): " + message + ". User ko chhote me sach batao aur agla kadam batao. Kabhi mat bolo ki app ban gaya.";
        }
        CandyLiveClient live = CandyLiveClient.INSTANCE.getShared();
        if ((live == null || !live.deliverWhenQuiet(event)) && live != null) {
            CandyLiveClient.sendText$default(live, event, false, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void finish$lambda$10(Context $app, boolean $ok) {
        try {
            Toast.makeText($app, $ok ? "Candy: app ban gaya ✔" : "Candy: app build fail", 1).show();
        } catch (Throwable th) {
        }
    }

    private final void notifyFinished(Context app, String slug, boolean ok, String message) {
        try {
            Object systemService = app.getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager nm = (NotificationManager) systemService;
            nm.createNotificationChannel(new NotificationChannel("candy_app_build", "Candy app build", 3));
            PendingIntent open = PendingIntent.getActivity(app, 0, new Intent(app, (Class<?>) MainActivity.class).addFlags(805306368), 201326592);
            String title = ok ? "App ban gaya ✔" : "App build fail";
            Notification.Builder $this$notifyFinished_u24lambda_u2411 = new Notification.Builder(app, "candy_app_build");
            $this$notifyFinished_u24lambda_u2411.setSmallIcon(android.R.drawable.stat_sys_download_done);
            $this$notifyFinished_u24lambda_u2411.setContentTitle(title);
            $this$notifyFinished_u24lambda_u2411.setContentText(StringsKt.take(message, 120));
            $this$notifyFinished_u24lambda_u2411.setStyle(new Notification.BigTextStyle().bigText(StringsKt.take(message, WhiteboardState.MAX_OPS)));
            $this$notifyFinished_u24lambda_u2411.setContentIntent(open);
            $this$notifyFinished_u24lambda_u2411.setAutoCancel(true);
            Notification n = $this$notifyFinished_u24lambda_u2411.build();
            Intrinsics.checkNotNullExpressionValue(n, "build(...)");
            nm.notify(7301, n);
        } catch (Throwable th) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.StringBuilder] */
    private final String writeFiles(Context app, JSONArray files, String slug) {
        String it;
        ArrayList snippets = new ArrayList();
        int length = files.length();
        for (int i = 0; i < length; i++) {
            JSONObject f = files.optJSONObject(i);
            if (f != null) {
                String strOptString = f.optString("path");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String path = StringsKt.trim((CharSequence) strOptString).toString();
                if (!new Regex("candy_apps/" + slug + "/[A-Za-z0-9._/\\-]+").matches(path) || KtCompat.contains$default((CharSequence) path, (CharSequence) "..", false, 2, (Object) null) || KtCompat.endsWith$default(path, "/", false, 2, (Object) null)) {
                    return "Bad path '" + path + "'. Paths must start with candy_apps/" + slug + "/ and use only letters, digits . _ - /";
                }
                String dir = KtCompat.substringBeforeLast$default(path, '/', (String) null, 2, (Object) null);
                String strOptString2 = f.optString("content");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                byte[] bytes = strOptString2.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                String b64 = Base64.encodeToString(bytes, 2);
                snippets.add("mkdir -p '" + dir + "' && : > '" + path + ".b64'");
                int p = 0;
                while (p < b64.length()) {
                    int end = Math.min(60000 + p, b64.length());
                    Intrinsics.checkNotNull(b64);
                    String strSubstring = b64.substring(p, end);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    snippets.add("printf '%s' '" + strSubstring + "' >> '" + path + ".b64'");
                    p = end;
                }
                snippets.add("base64 -d '" + path + ".b64' > '" + path + "' && rm -f '" + path + ".b64'");
            }
        }
        Ref.ObjectRef batch = new Ref.ObjectRef();
        batch.element = new StringBuilder();
        Iterator it2 = snippets.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String s = (String) next;
            if (((StringBuilder) batch.element).length() + s.length() > 85000 && (it = writeFiles$flush(batch, app)) != null) {
                return it;
            }
            ((StringBuilder) batch.element).append(s).append('\n');
        }
        return writeFiles$flush(batch, app);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [T, java.lang.StringBuilder] */
    private static final String writeFiles$flush(Ref.ObjectRef<StringBuilder> objectRef, Context $app) throws Throwable {
        if (objectRef.element.length() == 0) {
            return null;
        }
        TermuxBridge.Result r = TermuxBridge.INSTANCE.run($app, "set -e\n" + ((Object) objectRef.element), 120L);
        objectRef.element = new StringBuilder();
        if (r.getProblem() == null && r.getExitCode() == 0) {
            return null;
        }
        String problem = r.getProblem();
        if (problem == null) {
            problem = r.getErr();
        }
        return "Termux me file likhna fail: " + StringsKt.take(problem, 300);
    }

    static /* synthetic */ String gemini$default(AppBuilder appBuilder, Context context, JSONArray jSONArray, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return appBuilder.gemini(context, jSONArray, z);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x026c  */
    /* JADX WARN: Code duplicated, block: B:109:0x0290 A[LOOP:3: B:16:0x0058->B:109:0x0290, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:161:0x029f A[SYNTHETIC] */
    private final String gemini(Context app, JSONArray contents, boolean project) throws JSONException, InterruptedException {
        boolean retrySmaller;
        int tried;
        Iterator<String> it;
        char c;
        boolean retrySmaller2;
        String message;
        Throwable th;
        String strString;
        String strOptString;
        List<String> listAll = GeminiKeys.INSTANCE.all(app);
        if (listAll.isEmpty()) {
            throw new IllegalStateException("Gemini API key nahi hai");
        }
        List<String> listCodingCandidates = GeminiModels.INSTANCE.codingCandidates((String) CollectionsKt.first((List) listAll));
        String str = "unknown";
        int round = 0;
        while (round < 4) {
            int tried2 = 0;
            Iterator<String> it2 = listCodingCandidates.iterator();
            while (it2.hasNext()) {
                String m = it2.next();
                for (String k : listAll) {
                    if (!GeminiKeys.INSTANCE.isBlocked(k, m)) {
                        tried2++;
                        int[] iArr = {32768, 8192};
                        int i = 0;
                        String str2 = str;
                        while (true) {
                            if (i >= 2) {
                                str = str2;
                                break;
                            }
                            int maxTok = iArr[i];
                            List<String> list = listAll;
                            List<String> list2 = listCodingCandidates;
                            JSONObject body = new JSONObject().put("systemInstruction", new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", project ? AGENT_SYSTEM_PROJECT : AGENT_SYSTEM)))).put("contents", contents).put("generationConfig", new JSONObject().put("responseMimeType", "application/json").put("maxOutputTokens", maxTok));
                            Request.Builder builderHeader = new Request.Builder().url(ENDPOINT + m + ":generateContent").header("x-goog-api-key", k);
                            RequestBody.Companion companion = RequestBody.Companion;
                            String string = body.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            Request req = builderHeader.post(companion.create(string, MediaType.Companion.get("application/json"))).build();
                            try {
                                Response responseExecute = http.newCall(req).execute();
                                try {
                                    Response r = responseExecute;
                                    ResponseBody responseBodyBody = r.body();
                                    if (responseBodyBody != null) {
                                        try {
                                            strString = responseBodyBody.string();
                                        } catch (Throwable th2) {
                                            th = th2;
                                            retrySmaller = false;
                                            tried = tried2;
                                            it = it2;
                                            c = 8192;
                                            try {
                                                throw th;
                                            } catch (Throwable th3) {
                                                try {
                                                    CloseableKt.closeFinally(responseExecute, th);
                                                    throw th3;
                                                } catch (Exception e) {
                                                    e = e;
                                                }
                                            }
                                        }
                                    } else {
                                        strString = null;
                                    }
                                    if (strString == null) {
                                        strString = "";
                                    }
                                    String txt = strString;
                                    try {
                                        try {
                                            try {
                                                if (r.isSuccessful()) {
                                                    String t = INSTANCE.extractText(txt);
                                                    if (StringsKt.isBlank(t)) {
                                                        str2 = m + ": khaali jawab";
                                                        tried = tried2;
                                                        it = it2;
                                                        retrySmaller2 = false;
                                                        c = 8192;
                                                    } else {
                                                        GeminiModels.INSTANCE.setGoodCoding(m);
                                                        try {
                                                            CloseableKt.closeFinally(responseExecute, null);
                                                            return t;
                                                        } catch (Exception e2) {
                                                            Exception e = e2;
                                                            retrySmaller = false;
                                                            tried = tried2;
                                                            it = it2;
                                                            c = 8192;
                                                            message = e.getMessage();
                                                            if (message == null) {
                                                                message = e.getClass().getSimpleName();
                                                            }
                                                            str2 = m + " network: " + message;
                                                            retrySmaller2 = retrySmaller;
                                                            if (retrySmaller2) {
                                                                str = str2;
                                                                listCodingCandidates = list2;
                                                                listAll = list;
                                                                tried2 = tried;
                                                                it2 = it;
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    i++;
                                                    listCodingCandidates = list2;
                                                    listAll = list;
                                                    tried2 = tried;
                                                    it2 = it;
                                                } else {
                                                    try {
                                                        strOptString = new JSONObject(txt).getJSONObject("error").optString("message");
                                                    } catch (Exception e3) {
                                                        strOptString = txt;
                                                    }
                                                    String why = strOptString;
                                                    int iCode = r.code();
                                                    Intrinsics.checkNotNull(why);
                                                    retrySmaller = false;
                                                    try {
                                                        tried = tried2;
                                                        try {
                                                            it = it2;
                                                            try {
                                                                String str3 = m + " HTTP " + iCode + ": " + StringsKt.take(KtCompat.replace$default(why, '\n', ' ', false, 4, (Object) null), 160);
                                                                try {
                                                                    if (r.code() == 400) {
                                                                        c = 8192;
                                                                        if (maxTok > 8192) {
                                                                            try {
                                                                                if (new Regex("(?i)maxOutputTokens|supported range|output token").containsMatchIn(why)) {
                                                                                    retrySmaller2 = true;
                                                                                    str2 = str3;
                                                                                }
                                                                            } catch (Throwable th4) {
                                                                                th = th4;
                                                                                th = th;
                                                                                throw th;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        c = 8192;
                                                                    }
                                                                    GeminiKeys.INSTANCE.noteError(k, m, r.code(), StringsKt.take(txt, 200));
                                                                    str2 = str3;
                                                                    retrySmaller2 = false;
                                                                } catch (Throwable th5) {
                                                                    th = th5;
                                                                    c = 8192;
                                                                }
                                                            } catch (Throwable th6) {
                                                                th = th6;
                                                                c = 8192;
                                                                th = th;
                                                                throw th;
                                                            }
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            it = it2;
                                                        }
                                                    } catch (Throwable th8) {
                                                        tried = tried2;
                                                        it = it2;
                                                        c = 8192;
                                                        th = th8;
                                                    }
                                                }
                                                CloseableKt.closeFinally(responseExecute, null);
                                            } catch (Exception e4) {
                                                Exception e = e4;
                                                retrySmaller = retrySmaller2;
                                                message = e.getMessage();
                                                if (message == null) {
                                                    message = e.getClass().getSimpleName();
                                                }
                                                str2 = m + " network: " + message;
                                                retrySmaller2 = retrySmaller;
                                            }
                                            Unit unit = Unit.INSTANCE;
                                            if (retrySmaller2) {
                                                str = str2;
                                                listCodingCandidates = list2;
                                                listAll = list;
                                                tried2 = tried;
                                                it2 = it;
                                                break;
                                                break;
                                            }
                                            i++;
                                            listCodingCandidates = list2;
                                            listAll = list;
                                            tried2 = tried;
                                            it2 = it;
                                        } catch (Throwable th9) {
                                            th = th9;
                                            retrySmaller = retrySmaller2;
                                            throw th;
                                        }
                                    } catch (Throwable th10) {
                                        retrySmaller = false;
                                        tried = tried2;
                                        it = it2;
                                        c = 8192;
                                        th = th10;
                                    }
                                } catch (Throwable th11) {
                                    retrySmaller = false;
                                    tried = tried2;
                                    it = it2;
                                    c = 8192;
                                    th = th11;
                                }
                            } catch (Exception e5) {
                                Exception e = e5;
                                retrySmaller = false;
                                tried = tried2;
                                it = it2;
                                c = 8192;
                            }
                        }
                    }
                }
            }
            List<String> list3 = listAll;
            List<String> list4 = listCodingCandidates;
            if (tried2 == 0) {
                str = "saari key/model abhi limit ya block me hain (" + ((Object) str) + "). Kuch minute baad dobara try karo";
            }
            Thread.sleep(((long) (round + 1)) * AssistantStateMachine.STOP_TIMEOUT_MS);
            round++;
            listCodingCandidates = list4;
            listAll = list3;
        }
        throw new IllegalStateException(str);
    }

    private final String extractText(String body) {
        try {
            JSONArray parts = new JSONObject(body).getJSONArray("candidates").getJSONObject(0).getJSONObject("content").getJSONArray("parts");
            StringBuilder sb = new StringBuilder();
            int length = parts.length();
            for (int i = 0; i < length; i++) {
                sb.append(parts.getJSONObject(i).optString("text"));
            }
            return sb.toString();
        } catch (Exception e) {
            return "";
        }
    }

    private final JSONObject parseJson(String raw) {
        String t = StringsKt.trim((CharSequence) StringsKt.removeSuffix(StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.trim((CharSequence) raw).toString(), (CharSequence) "```json"), (CharSequence) "```"), (CharSequence) "```")).toString();
        int a = KtCompat.indexOf$default((CharSequence) t, '{', 0, false, 6, (Object) null);
        int b = KtCompat.lastIndexOf$default((CharSequence) t, '}', 0, false, 6, (Object) null);
        if (a < 0 || b <= a) {
            return null;
        }
        try {
            String strSubstring = t.substring(a, b + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return new JSONObject(strSubstring);
        } catch (Exception e) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AppBuilder.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/candy/assistant/AppBuilder$Install;", "", "ok", "", "envProblem", "message", "", "<init>", "(ZZLjava/lang/String;)V", "getOk", "()Z", "getEnvProblem", "getMessage", "()Ljava/lang/String;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    static final class Install {
        private final boolean envProblem;
        private final String message;
        private final boolean ok;

        public Install(boolean ok, boolean envProblem, String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.ok = ok;
            this.envProblem = envProblem;
            this.message = message;
        }

        public final boolean getEnvProblem() {
            return this.envProblem;
        }

        public final String getMessage() {
            return this.message;
        }

        public final boolean getOk() {
            return this.ok;
        }
    }

    private final Install installApk(final Context app, File file, int token) throws Throwable {
        Throwable th;
        Throwable th2;
        Throwable th3;
        Throwable th4;
        if (!file.exists() || file.length() == 0) {
            return new Install(false, true, "APK file Candy ko dikhi nahi (" + file.getPath() + "). Candy ko 'All files access' do aur Termux me termux-setup-storage chalao.");
        }
        PackageManager pm = app.getPackageManager();
        if (!pm.canRequestPackageInstalls()) {
            try {
                app.startActivity(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + app.getPackageName())).addFlags(268435456));
            } catch (Exception e) {
            }
            return new Install(false, true, "Candy ko 'Install unknown apps' ki permission chahiye. Settings khol di hai: Candy ko allow karo, phir dobara bolo.");
        }
        PackageInstaller installer = pm.getPackageInstaller();
        Intrinsics.checkNotNullExpressionValue(installer, "getPackageInstaller(...)");
        int sid = installer.createSession(new PackageInstaller.SessionParams(1));
        String action = "com.candy.assistant.PKG_INSTALL_" + sid;
        final CountDownLatch latch = new CountDownLatch(1);
        final AtomicReference result = new AtomicReference();
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.candy.assistant.AppBuilder$installApk$receiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context c, Intent i) {
                Intent confirm;
                if (i == null) {
                }
                int st = i.getIntExtra("android.content.pm.extra.STATUS", -1);
                String msg = i.getStringExtra("android.content.pm.extra.STATUS_MESSAGE");
                if (msg == null) {
                    msg = "";
                }
                boolean env = true;
                switch (st) {
                    case -1:
                        if (Build.VERSION.SDK_INT >= 33) {
                            confirm = (Intent) i.getParcelableExtra("android.intent.extra.INTENT", Intent.class);
                        } else {
                            confirm = (Intent) i.getParcelableExtra("android.intent.extra.INTENT");
                        }
                        if (confirm != null) {
                            try {
                                app.startActivity(confirm.addFlags(268435456));
                            } catch (Exception e2) {
                                result.set(new AppBuilder.Install(false, true, "Install screen khul nahi saki: " + e2.getMessage()));
                                latch.countDown();
                                return;
                            }
                        }
                        break;
                    case 0:
                        result.set(new AppBuilder.Install(true, false, "ok"));
                        latch.countDown();
                        break;
                    default:
                        if (st != 3 && st != 2 && st != 6) {
                            env = false;
                        }
                        result.set(new AppBuilder.Install(false, env, "Install fail (code " + st + "): " + msg));
                        latch.countDown();
                        break;
                }
            }
        };
        try {
            try {
                IntentFilter filter = new IntentFilter(action);
                if (Build.VERSION.SDK_INT >= 33) {
                    try {
                        app.registerReceiver(broadcastReceiver, filter, 4);
                    } catch (Exception e2) {
                        Exception e = e2;
                        Exception e3 = e;
                        try {
                            installer.abandonSession(sid);
                        } catch (Exception e4) {
                        }
                        Install install = new Install(false, false, "Install error: " + e3.getMessage());
                        try {
                            app.unregisterReceiver(broadcastReceiver);
                        } catch (Exception e5) {
                        }
                        return install;
                    } catch (Throwable th5) {
                        th = th5;
                        try {
                            app.unregisterReceiver(broadcastReceiver);
                            throw th;
                        } catch (Exception e6) {
                            throw th;
                        }
                    }
                } else {
                    app.registerReceiver(broadcastReceiver, filter);
                }
                try {
                    PackageInstaller.Session sessionOpenSession = installer.openSession(sid);
                    try {
                        PackageInstaller.Session s = sessionOpenSession;
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            FileInputStream ins = fileInputStream;
                            try {
                                OutputStream outputStreamOpenWrite = s.openWrite("app.apk", 0L, file.length());
                                try {
                                    OutputStream out = outputStreamOpenWrite;
                                    FileInputStream fileInputStream2 = ins;
                                    Intrinsics.checkNotNull(out);
                                    try {
                                        KtCompat.copyTo$default(fileInputStream2, out, 0, 2, null);
                                        try {
                                            s.fsync(out);
                                            Unit unit = Unit.INSTANCE;
                                            try {
                                                CloseableKt.closeFinally(outputStreamOpenWrite, null);
                                                Unit unit2 = Unit.INSTANCE;
                                                try {
                                                    CloseableKt.closeFinally(fileInputStream, null);
                                                    int flags = (Build.VERSION.SDK_INT >= 31 ? 33554432 : 0) | 134217728;
                                                    PendingIntent pi = PendingIntent.getBroadcast(app, sid, new Intent(action).setPackage(app.getPackageName()), flags);
                                                    s.commit(pi.getIntentSender());
                                                    Unit unit3 = Unit.INSTANCE;
                                                    try {
                                                        CloseableKt.closeFinally(sessionOpenSession, null);
                                                        long end = System.currentTimeMillis() + ((long) 150000);
                                                        while (true) {
                                                            if (latch.getCount() > 0 && System.currentTimeMillis() < end) {
                                                                if (token != runToken || cancelled) {
                                                                    break;
                                                                    break;
                                                                }
                                                                tapInstallButtons();
                                                                latch.await(1500L, TimeUnit.MILLISECONDS);
                                                            } else {
                                                                break;
                                                            }
                                                        }
                                                        try {
                                                            app.unregisterReceiver(broadcastReceiver);
                                                        } catch (Exception e7) {
                                                        }
                                                        Install install2 = (Install) result.get();
                                                        return install2 == null ? new Install(false, true, "150 second tak install screen par kuch nahi hua. Shayad khud 'Install' dabana padega ya Play Protect ne roka.") : install2;
                                                    } catch (Exception e8) {
                                                        Exception e = e8;
                                                        Exception e9 = e;
                                                        installer.abandonSession(sid);
                                                        Install install3 = new Install(false, false, "Install error: " + e9.getMessage());
                                                        app.unregisterReceiver(broadcastReceiver);
                                                        return install3;
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        th = th;
                                                        app.unregisterReceiver(broadcastReceiver);
                                                        throw th;
                                                    }
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    th2 = th;
                                                    try {
                                                        throw th2;
                                                    } catch (Throwable th8) {
                                                        CloseableKt.closeFinally(sessionOpenSession, th2);
                                                        throw th8;
                                                    }
                                                }
                                            } catch (Throwable th9) {
                                                th = th9;
                                                th3 = th;
                                                try {
                                                    throw th3;
                                                } catch (Throwable th10) {
                                                    try {
                                                        CloseableKt.closeFinally(fileInputStream, th3);
                                                        throw th10;
                                                    } catch (Throwable th11) {
                                                        th = th11;
                                                        th2 = th;
                                                        throw th2;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th12) {
                                            th4 = th12;
                                            try {
                                                throw th4;
                                            } catch (Throwable th13) {
                                                try {
                                                    CloseableKt.closeFinally(outputStreamOpenWrite, th4);
                                                    throw th13;
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    th3 = th;
                                                    throw th3;
                                                }
                                            }
                                        }
                                    } catch (Throwable th15) {
                                        th4 = th15;
                                    }
                                } catch (Throwable th16) {
                                    th4 = th16;
                                }
                            } catch (Throwable th17) {
                                th3 = th17;
                            }
                        } catch (Throwable th18) {
                            th3 = th18;
                        }
                    } catch (Throwable th19) {
                        th2 = th19;
                    }
                } catch (Exception e10) {
                    throw new RuntimeException(e10);
                }
            } catch (Throwable th20) {
                throw th20;
            }
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        } catch (Throwable th21) {
            throw th21;
        }
    }

    private final void tapInstallButtons() {
        CandyAccessibilityService svc = CandyAccessibilityService.INSTANCE.getInstance();
        if (svc == null) {
            return;
        }
        List<String> labels = CollectionsKt.listOf(new String[]{"Install", "इंस्टॉल", "Update", "अपडेट", "Install anyway", "फिर भी इंस्टॉल करें", "Install without scanning"});
        for (String l : labels) {
            try {
                AccessibilityNodeInfo node = CandyAccessibilityService.findByText$default(svc, l, null, 2, null);
                if (node != null && svc.click(node)) {
                    return;
                }
            } catch (Exception e) {
            }
        }
    }

    private final Pair<Boolean, String> launchAndRead(Context app, String pkg) {
        String strTake;
        String txt = "";
        Intent li = app.getPackageManager().getLaunchIntentForPackage(pkg);
        boolean z = false;
        if (li == null) {
            return TuplesKt.to(false, "Install ho gaya par launcher icon/activity nahi mila (package " + pkg + "). Manifest me MAIN/LAUNCHER intent-filter aur exported=true check karo.");
        }
        try {
            app.startActivity(li.addFlags(268435456));
            try {
                Thread.sleep(5000L);
            } catch (InterruptedException e) {
            }
            try {
                CandyAccessibilityService companion = CandyAccessibilityService.INSTANCE.getInstance();
                String screen$default = companion != null ? CandyAccessibilityService.readScreen$default(companion, 0, 1, null) : null;
                if (screen$default != null) {
                    txt = screen$default;
                }
            } catch (Exception e2) {
            }
            boolean crash = new Regex("(?i)keeps stopping|has stopped|isn't responding|not responding|बार-बार बंद|रुक गया|बंद हो गया").containsMatchIn(txt);
            if (crash) {
                strTake = "Crash dialog dikha: " + StringsKt.take(txt, 300);
            } else {
                z = true;
                strTake = StringsKt.take(txt, WhiteboardState.MAX_OPS);
                if (StringsKt.isBlank(strTake)) {
                    strTake = "(screen ka text nahi mila, look_at_screen se dekho)";
                }
            }
            return TuplesKt.to(z, strTake);
        } catch (Exception e3) {
            return TuplesKt.to(false, "App start nahi hua: " + e3.getMessage());
        }
    }
}

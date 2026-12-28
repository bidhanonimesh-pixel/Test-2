package com.candy.assistant;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TermuxBridge.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005J \u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/candy/assistant/TermuxBridge;", "", "<init>", "()V", "PKG", "", "PERMISSION", "PREFIX", "BASH", "HOME", "seq", "Ljava/util/concurrent/atomic/AtomicInteger;", "HELP", "isInstalled", "", "c", "Landroid/content/Context;", "hasPermission", "setupProblem", "wrap", "script", "run", "Lcom/candy/assistant/TermuxBridge$Result;", "timeoutSec", "", "Result", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class TermuxBridge {
    private static final String BASH = "/data/data/com.termux/files/usr/bin/bash";
    public static final String HELP = "Termux setup (sirf ek baar): 1) Termux (F-Droid ya GitHub wala, Play Store wala nahi) install karo aur ek baar kholo. 2) Termux me ye chalao: mkdir -p ~/.termux && echo 'allow-external-apps=true' >> ~/.termux/termux.properties && termux-setup-storage 3) Termux ko poori tarah band karke dobara kholo. 4) Android Settings > Apps > Candy > Permissions me 'Run commands in Termux environment' allow karo. 5) Termux ko battery 'Unrestricted' karo aur Termux ko 'Display over other apps' do.";
    private static final String HOME = "/data/data/com.termux/files/home";
    public static final String PERMISSION = "com.termux.permission.RUN_COMMAND";
    public static final String PKG = "com.termux";
    private static final String PREFIX = "/data/data/com.termux/files/usr";
    public static final TermuxBridge INSTANCE = new TermuxBridge();
    private static final AtomicInteger seq = new AtomicInteger(0);

    private TermuxBridge() {
    }

    /* JADX INFO: compiled from: TermuxBridge.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/candy/assistant/TermuxBridge$Result;", "", "exitCode", "", "out", "", "err", "problem", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getExitCode", "()I", "getOut", "()Ljava/lang/String;", "getErr", "getProblem", "ok", "", "getOk", "()Z", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Result {
        private final String err;
        private final int exitCode;
        private final String out;
        private final String problem;

        public Result(int exitCode, String out, String err, String problem) {
            Intrinsics.checkNotNullParameter(out, "out");
            Intrinsics.checkNotNullParameter(err, "err");
            this.exitCode = exitCode;
            this.out = out;
            this.err = err;
            this.problem = problem;
        }

        public /* synthetic */ Result(int i, String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, str, str2, (i2 & 8) != 0 ? null : str3);
        }

        public final String getErr() {
            return this.err;
        }

        public final int getExitCode() {
            return this.exitCode;
        }

        public final String getOut() {
            return this.out;
        }

        public final String getProblem() {
            return this.problem;
        }

        public final boolean getOk() {
            return this.problem == null && this.exitCode == 0;
        }
    }

    public final boolean isInstalled(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        try {
            c.getPackageManager().getPackageInfo(PKG, 0);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public final boolean hasPermission(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return c.checkSelfPermission(PERMISSION) == 0;
    }

    public final String setupProblem(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        if (!isInstalled(c)) {
            return "Termux phone me install nahi mila. Termux setup (sirf ek baar): 1) Termux (F-Droid ya GitHub wala, Play Store wala nahi) install karo aur ek baar kholo. 2) Termux me ye chalao: mkdir -p ~/.termux && echo 'allow-external-apps=true' >> ~/.termux/termux.properties && termux-setup-storage 3) Termux ko poori tarah band karke dobara kholo. 4) Android Settings > Apps > Candy > Permissions me 'Run commands in Termux environment' allow karo. 5) Termux ko battery 'Unrestricted' karo aur Termux ko 'Display over other apps' do.";
        }
        if (hasPermission(c)) {
            return null;
        }
        return "Candy ko Termux me command chalane ki permission nahi hai. Termux setup (sirf ek baar): 1) Termux (F-Droid ya GitHub wala, Play Store wala nahi) install karo aur ek baar kholo. 2) Termux me ye chalao: mkdir -p ~/.termux && echo 'allow-external-apps=true' >> ~/.termux/termux.properties && termux-setup-storage 3) Termux ko poori tarah band karke dobara kholo. 4) Android Settings > Apps > Candy > Permissions me 'Run commands in Termux environment' allow karo. 5) Termux ko battery 'Unrestricted' karo aur Termux ko 'Display over other apps' do.";
    }

    public final String wrap(String script) {
        Intrinsics.checkNotNullParameter(script, "script");
        return "export PATH=/data/data/com.termux/files/usr/bin:$PATH\nexport DEBIAN_FRONTEND=noninteractive\ncd \"$HOME\" || exit 1\n" + script;
    }

    public static /* synthetic */ Result run$default(TermuxBridge termuxBridge, Context context, String str, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = AssistantStateMachine.QUIET_SLEEP_MS;
        }
        return termuxBridge.run(context, str, j);
    }

    public final Result run(Context c, String script, long timeoutSec) throws Throwable {
        Throwable th;
        IntentFilter filter;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(script, "script");
        Context app = c.getApplicationContext();
        Intrinsics.checkNotNull(app);
        String it = setupProblem(app);
        if (it != null) {
            return new Result(-1, "", "", it);
        }
        String full = wrap(script);
        if (full.length() > 100000) {
            return new Result(-1, "", "", "Script bahut bada hai (" + full.length() + " bytes), chhote hisson me todo.");
        }
        int id = seq.incrementAndGet();
        String action = "com.candy.assistant.TERMUX_RESULT_" + id;
        final CountDownLatch latch = new CountDownLatch(1);
        final AtomicReference holder = new AtomicReference();
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.candy.assistant.TermuxBridge$run$receiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context ctx, Intent intent) {
                String problem = null;
                Bundle b = intent != null ? intent.getBundleExtra("result") : null;
                int code = -1;
                if (b == null) {
                    holder.set(new TermuxBridge.Result(-1, "", "", "Termux ne result nahi bheja."));
                } else {
                    if (b.containsKey("exitCode")) {
                        code = b.getInt("exitCode");
                    }
                    String errmsg = b.getString("errmsg");
                    if (errmsg == null) {
                        errmsg = "";
                    }
                    String out = b.getString("stdout");
                    if (out == null) {
                        out = "";
                    }
                    String string = b.getString("stderr");
                    String err = string != null ? string : "";
                    if (!StringsKt.isBlank(errmsg) && !b.containsKey("exitCode")) {
                        problem = "Termux error: " + errmsg + ". Termux setup (sirf ek baar): 1) Termux (F-Droid ya GitHub wala, Play Store wala nahi) install karo aur ek baar kholo. 2) Termux me ye chalao: mkdir -p ~/.termux && echo 'allow-external-apps=true' >> ~/.termux/termux.properties && termux-setup-storage 3) Termux ko poori tarah band karke dobara kholo. 4) Android Settings > Apps > Candy > Permissions me 'Run commands in Termux environment' allow karo. 5) Termux ko battery 'Unrestricted' karo aur Termux ko 'Display over other apps' do.";
                    }
                    holder.set(new TermuxBridge.Result(code, out, err, problem));
                }
                latch.countDown();
            }
        };
        try {
            IntentFilter filter2 = new IntentFilter(action);
            if (Build.VERSION.SDK_INT >= 33) {
                try {
                    filter = filter2;
                    app.registerReceiver(broadcastReceiver, filter, 4);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        app.unregisterReceiver(broadcastReceiver);
                        throw th;
                    } catch (Exception e) {
                        throw th;
                    }
                }
            } else {
                filter = filter2;
                app.registerReceiver(broadcastReceiver, filter);
            }
            int flags = 134217728 | (Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
            PendingIntent pi = PendingIntent.getBroadcast(app, id, new Intent(action).setPackage(app.getPackageName()), flags);
            Intent $this$run_u24lambda_u241 = new Intent("com.termux.RUN_COMMAND");
            try {
                $this$run_u24lambda_u241.setClassName(PKG, "com.termux.app.RunCommandService");
                $this$run_u24lambda_u241.putExtra("com.termux.RUN_COMMAND_PATH", BASH);
                $this$run_u24lambda_u241.putExtra("com.termux.RUN_COMMAND_ARGUMENTS", new String[]{"-c", full});
                $this$run_u24lambda_u241.putExtra("com.termux.RUN_COMMAND_WORKDIR", HOME);
                $this$run_u24lambda_u241.putExtra("com.termux.RUN_COMMAND_BACKGROUND", true);
                $this$run_u24lambda_u241.putExtra("com.termux.RUN_COMMAND_COMMAND_LABEL", "Candy");
                $this$run_u24lambda_u241.putExtra("com.termux.RUN_COMMAND_PENDING_INTENT", pi);
                try {
                    app.startForegroundService($this$run_u24lambda_u241);
                    if (!latch.await(timeoutSec, TimeUnit.SECONDS)) {
                        Result result = new Result(-1, "", "", "Termux command " + timeoutSec + "s me khatam nahi hua (timeout).");
                        try {
                            app.unregisterReceiver(broadcastReceiver);
                        } catch (Exception e2) {
                        }
                        return result;
                    }
                    Result result2 = (Result) holder.get();
                    if (result2 == null) {
                        result2 = new Result(-1, "", "", "Termux ka result nahi mila.");
                    }
                    Result result3 = result2;
                    try {
                        app.unregisterReceiver(broadcastReceiver);
                    } catch (Exception e3) {
                    }
                    return result3;
                } catch (SecurityException e4) {
                    Result result4 = new Result(-1, "", "", "Termux ne permission nahi di (" + e4.getMessage() + "). Termux setup (sirf ek baar): 1) Termux (F-Droid ya GitHub wala, Play Store wala nahi) install karo aur ek baar kholo. 2) Termux me ye chalao: mkdir -p ~/.termux && echo 'allow-external-apps=true' >> ~/.termux/termux.properties && termux-setup-storage 3) Termux ko poori tarah band karke dobara kholo. 4) Android Settings > Apps > Candy > Permissions me 'Run commands in Termux environment' allow karo. 5) Termux ko battery 'Unrestricted' karo aur Termux ko 'Display over other apps' do.");
                    try {
                        app.unregisterReceiver(broadcastReceiver);
                    } catch (Exception e5) {
                    }
                    return result4;
                } catch (Exception e6) {
                    Result result5 = new Result(-1, "", "", "Termux start nahi hua: " + e6.getMessage() + ". Termux ko ek baar khol ke dobara try karo.");
                    try {
                        app.unregisterReceiver(broadcastReceiver);
                    } catch (Exception e7) {
                    }
                    return result5;
                }
            } catch (Throwable th3) {
                th = th3;
                app.unregisterReceiver(broadcastReceiver);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}

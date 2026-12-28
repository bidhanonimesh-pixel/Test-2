package org.vosk.android;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import org.vosk.Model;

/* JADX INFO: loaded from: classes.dex */
public class StorageService {
    protected static final String TAG = StorageService.class.getSimpleName();

    public interface Callback<R> {
        void onComplete(R r);
    }

    public static void unpack(final Context context, final String sourcePath, final String targetPath, final Callback<Model> completeCallback, final Callback<IOException> errorCallback) {
        Executor executor = Executors.newSingleThreadExecutor();
        final Handler handler = new Handler(Looper.getMainLooper());
        executor.execute(new Runnable() { // from class: org.vosk.android.StorageService$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                StorageService.lambda$unpack$2(context, sourcePath, targetPath, handler, completeCallback, errorCallback);
            }
        });
    }

    static /* synthetic */ void lambda$unpack$2(Context context, String sourcePath, String targetPath, Handler handler, final Callback completeCallback, final Callback errorCallback) {
        try {
            String outputPath = sync(context, sourcePath, targetPath);
            final Model model = new Model(outputPath);
            handler.post(new Runnable() { // from class: org.vosk.android.StorageService$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    completeCallback.onComplete(model);
                }
            });
        } catch (IOException e) {
            handler.post(new Runnable() { // from class: org.vosk.android.StorageService$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    errorCallback.onComplete(e);
                }
            });
        }
    }

    public static String sync(Context context, String sourcePath, String targetPath) throws IOException {
        AssetManager assetManager = context.getAssets();
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            throw new IOException("cannot get external files dir, external storage state is " + Environment.getExternalStorageState());
        }
        File targetDir = new File(externalFilesDir, targetPath);
        String resultPath = new File(targetDir, sourcePath).getAbsolutePath();
        String sourceUUID = readLine(assetManager.open(sourcePath + "/uuid"));
        try {
            String targetUUID = readLine(new FileInputStream(new File(targetDir, sourcePath + "/uuid")));
            if (targetUUID.equals(sourceUUID)) {
                return resultPath;
            }
        } catch (FileNotFoundException e) {
        }
        deleteContents(targetDir);
        copyAssets(assetManager, sourcePath, targetDir);
        copyFile(assetManager, sourcePath + "/uuid", targetDir);
        return resultPath;
    }

    private static String readLine(InputStream is) throws IOException {
        return new BufferedReader(new InputStreamReader(is)).readLine();
    }

    private static boolean deleteContents(File dir) {
        File[] files = dir.listFiles();
        boolean success = true;
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    success &= deleteContents(file);
                }
                if (!file.delete()) {
                    success = false;
                }
            }
        }
        return success;
    }

    private static void copyAssets(AssetManager assetManager, String path, File outPath) throws IOException {
        String[] assets = assetManager.list(path);
        if (assets == null) {
            return;
        }
        if (assets.length == 0) {
            if (!path.endsWith("uuid")) {
                copyFile(assetManager, path, outPath);
                return;
            }
            return;
        }
        File dir = new File(outPath, path);
        if (!dir.exists()) {
            Log.v(TAG, "Making directory " + dir.getAbsolutePath());
            if (!dir.mkdirs()) {
                Log.v(TAG, "Failed to create directory " + dir.getAbsolutePath());
            }
        }
        for (String asset : assets) {
            copyAssets(assetManager, path + "/" + asset, outPath);
        }
    }

    private static void copyFile(AssetManager assetManager, String fileName, File outPath) throws IOException {
        Log.v(TAG, "Copy " + fileName + " to " + outPath);
        InputStream in = assetManager.open(fileName);
        OutputStream out = new FileOutputStream(outPath + "/" + fileName);
        byte[] buffer = new byte[4000];
        while (true) {
            int read = in.read(buffer);
            if (read != -1) {
                out.write(buffer, 0, read);
            } else {
                in.close();
                out.close();
                return;
            }
        }
    }
}

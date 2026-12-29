package org.vosk.android;

import android.os.Handler;
import android.os.Looper;
import java.io.IOException;
import java.io.InputStream;
import org.vosk.Recognizer;

/* JADX INFO: loaded from: classes.dex */
public class SpeechStreamService {
    private static final float BUFFER_SIZE_SECONDS = 0.2f;
    private final int bufferSize;
    private final InputStream inputStream;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final Recognizer recognizer;
    private Thread recognizerThread;
    private final int sampleRate;

    public SpeechStreamService(Recognizer recognizer, InputStream inputStream, float sampleRate) {
        this.recognizer = recognizer;
        this.sampleRate = (int) sampleRate;
        this.inputStream = inputStream;
        this.bufferSize = Math.round(this.sampleRate * BUFFER_SIZE_SECONDS * 2.0f);
    }

    public boolean start(RecognitionListener listener) {
        if (this.recognizerThread != null) {
            return false;
        }
        this.recognizerThread = new RecognizerThread(this, listener);
        this.recognizerThread.start();
        return true;
    }

    public boolean start(RecognitionListener listener, int timeout) {
        if (this.recognizerThread != null) {
            return false;
        }
        this.recognizerThread = new RecognizerThread(listener, timeout);
        this.recognizerThread.start();
        return true;
    }

    public boolean stop() {
        if (this.recognizerThread == null) {
            return false;
        }
        try {
            this.recognizerThread.interrupt();
            this.recognizerThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        this.recognizerThread = null;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class RecognizerThread extends Thread {
        private static final int NO_TIMEOUT = -1;
        RecognitionListener listener;
        private int remainingSamples;
        private final int timeoutSamples;

        public RecognizerThread(RecognitionListener listener, int timeout) {
            this.listener = listener;
            if (timeout != -1) {
                this.timeoutSamples = (SpeechStreamService.this.sampleRate * timeout) / 1000;
            } else {
                this.timeoutSamples = -1;
            }
            this.remainingSamples = this.timeoutSamples;
        }

        public RecognizerThread(SpeechStreamService speechStreamService, RecognitionListener listener) {
            this(listener, -1);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            byte[] buffer = new byte[SpeechStreamService.this.bufferSize];
            while (!interrupted() && (this.timeoutSamples == -1 || this.remainingSamples > 0)) {
                try {
                    int nread = SpeechStreamService.this.inputStream.read(buffer, 0, buffer.length);
                    if (nread < 0) {
                        break;
                    }
                    boolean isSilence = SpeechStreamService.this.recognizer.acceptWaveForm(buffer, nread);
                    if (isSilence) {
                        final String result = SpeechStreamService.this.recognizer.getResult();
                        SpeechStreamService.this.mainHandler.post(new Runnable() { // from class: org.vosk.android.SpeechStreamService$RecognizerThread$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                RecognizerThread.this.m1962x838e53c6(result);
                            }
                        });
                    } else {
                        final String partialResult = SpeechStreamService.this.recognizer.getPartialResult();
                        SpeechStreamService.this.mainHandler.post(new Runnable() { // from class: org.vosk.android.SpeechStreamService$RecognizerThread$$ExternalSyntheticLambda1
                            @Override // java.lang.Runnable
                            public final void run() {
                                RecognizerThread.this.m1963xace2a907(partialResult);
                            }
                        });
                    }
                    if (this.timeoutSamples != -1) {
                        this.remainingSamples -= nread;
                    }
                } catch (IOException e) {
                    SpeechStreamService.this.mainHandler.post(new Runnable() { // from class: org.vosk.android.SpeechStreamService$RecognizerThread$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            RecognizerThread.this.m1964xd636fe48(e);
                        }
                    });
                }
            }
            if (this.timeoutSamples == -1 || this.remainingSamples > 0) {
                final String finalResult = SpeechStreamService.this.recognizer.getFinalResult();
                SpeechStreamService.this.mainHandler.post(new Runnable() { // from class: org.vosk.android.SpeechStreamService$RecognizerThread$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        RecognizerThread.this.m1966x28dfa8ca(finalResult);
                    }
                });
            } else {
                SpeechStreamService.this.mainHandler.post(new Runnable() { // from class: org.vosk.android.SpeechStreamService$RecognizerThread$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        RecognizerThread.this.m1965xff8b5389();
                    }
                });
            }
        }

        /* JADX INFO: renamed from: lambda$run$0$org-vosk-android-SpeechStreamService$RecognizerThread, reason: not valid java name */
        /* synthetic */ void m1962x838e53c6(String result) {
            this.listener.onResult(result);
        }

        /* JADX INFO: renamed from: lambda$run$1$org-vosk-android-SpeechStreamService$RecognizerThread, reason: not valid java name */
        /* synthetic */ void m1963xace2a907(String partialResult) {
            this.listener.onPartialResult(partialResult);
        }

        /* JADX INFO: renamed from: lambda$run$2$org-vosk-android-SpeechStreamService$RecognizerThread, reason: not valid java name */
        /* synthetic */ void m1964xd636fe48(IOException e) {
            this.listener.onError(e);
        }

        /* JADX INFO: renamed from: lambda$run$3$org-vosk-android-SpeechStreamService$RecognizerThread, reason: not valid java name */
        /* synthetic */ void m1965xff8b5389() {
            this.listener.onTimeout();
        }

        /* JADX INFO: renamed from: lambda$run$4$org-vosk-android-SpeechStreamService$RecognizerThread, reason: not valid java name */
        /* synthetic */ void m1966x28dfa8ca(String finalResult) {
            this.listener.onFinalResult(finalResult);
        }
    }
}

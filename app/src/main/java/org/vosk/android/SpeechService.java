package org.vosk.android;

import android.media.AudioRecord;
import android.os.Handler;
import android.os.Looper;
import java.io.IOException;
import org.vosk.Recognizer;

/* JADX INFO: loaded from: classes.dex */
public class SpeechService {
    private static final float BUFFER_SIZE_SECONDS = 0.2f;
    private final int bufferSize;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final Recognizer recognizer;
    private RecognizerThread recognizerThread;
    private final AudioRecord recorder;
    private final int sampleRate;

    public SpeechService(Recognizer recognizer, float sampleRate) throws IOException {
        this.recognizer = recognizer;
        this.sampleRate = (int) sampleRate;
        this.bufferSize = Math.round(this.sampleRate * BUFFER_SIZE_SECONDS);
        this.recorder = new AudioRecord(6, this.sampleRate, 16, 2, this.bufferSize * 2);
        if (this.recorder.getState() == 0) {
            this.recorder.release();
            throw new IOException("Failed to initialize recorder. Microphone might be already in use.");
        }
    }

    public boolean startListening(RecognitionListener listener) {
        if (this.recognizerThread != null) {
            return false;
        }
        this.recognizerThread = new RecognizerThread(this, listener);
        this.recognizerThread.start();
        return true;
    }

    public boolean startListening(RecognitionListener listener, int timeout) {
        if (this.recognizerThread != null) {
            return false;
        }
        this.recognizerThread = new RecognizerThread(listener, timeout);
        this.recognizerThread.start();
        return true;
    }

    private boolean stopRecognizerThread() {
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

    public boolean stop() {
        return stopRecognizerThread();
    }

    public boolean cancel() {
        if (this.recognizerThread != null) {
            this.recognizerThread.setPause(true);
        }
        return stopRecognizerThread();
    }

    public void shutdown() {
        this.recorder.release();
    }

    public void setPause(boolean paused) {
        if (this.recognizerThread != null) {
            this.recognizerThread.setPause(paused);
        }
    }

    public void reset() {
        if (this.recognizerThread != null) {
            this.recognizerThread.reset();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class RecognizerThread extends Thread {
        private static final int NO_TIMEOUT = -1;
        RecognitionListener listener;
        private volatile boolean paused;
        private int remainingSamples;
        private volatile boolean reset;
        private final int timeoutSamples;

        public RecognizerThread(RecognitionListener listener, int timeout) {
            this.paused = false;
            this.reset = false;
            this.listener = listener;
            if (timeout != -1) {
                this.timeoutSamples = (SpeechService.this.sampleRate * timeout) / 1000;
            } else {
                this.timeoutSamples = -1;
            }
            this.remainingSamples = this.timeoutSamples;
        }

        public RecognizerThread(SpeechService speechService, RecognitionListener listener) {
            this(listener, -1);
        }

        public void setPause(boolean paused) {
            this.paused = paused;
        }

        public void reset() {
            this.reset = true;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            SpeechService.this.recorder.startRecording();
            if (SpeechService.this.recorder.getRecordingState() == 1) {
                SpeechService.this.recorder.stop();
                final IOException ioe = new IOException("Failed to start recording. Microphone might be already in use.");
                SpeechService.this.mainHandler.post(new Runnable() { // from class: org.vosk.android.SpeechService$RecognizerThread$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        RecognizerThread.this.m1957lambda$run$0$orgvoskandroidSpeechService$RecognizerThread(ioe);
                    }
                });
            }
            short[] buffer = new short[SpeechService.this.bufferSize];
            while (!interrupted() && (this.timeoutSamples == -1 || this.remainingSamples > 0)) {
                int nread = SpeechService.this.recorder.read(buffer, 0, buffer.length);
                if (!this.paused) {
                    if (this.reset) {
                        SpeechService.this.recognizer.reset();
                        this.reset = false;
                    }
                    if (nread >= 0) {
                        if (SpeechService.this.recognizer.acceptWaveForm(buffer, nread)) {
                            final String result = SpeechService.this.recognizer.getResult();
                            SpeechService.this.mainHandler.post(new Runnable() { // from class: org.vosk.android.SpeechService$RecognizerThread$$ExternalSyntheticLambda1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    RecognizerThread.this.m1958lambda$run$1$orgvoskandroidSpeechService$RecognizerThread(result);
                                }
                            });
                        } else {
                            final String partialResult = SpeechService.this.recognizer.getPartialResult();
                            SpeechService.this.mainHandler.post(new Runnable() { // from class: org.vosk.android.SpeechService$RecognizerThread$$ExternalSyntheticLambda2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    RecognizerThread.this.m1959lambda$run$2$orgvoskandroidSpeechService$RecognizerThread(partialResult);
                                }
                            });
                        }
                        if (this.timeoutSamples != -1) {
                            this.remainingSamples -= nread;
                        }
                    } else {
                        throw new RuntimeException("error reading audio buffer");
                    }
                }
            }
            SpeechService.this.recorder.stop();
            if (!this.paused) {
                if (this.timeoutSamples == -1 || this.remainingSamples > 0) {
                    final String finalResult = SpeechService.this.recognizer.getFinalResult();
                    SpeechService.this.mainHandler.post(new Runnable() { // from class: org.vosk.android.SpeechService$RecognizerThread$$ExternalSyntheticLambda4
                        @Override // java.lang.Runnable
                        public final void run() {
                            RecognizerThread.this.m1961lambda$run$4$orgvoskandroidSpeechService$RecognizerThread(finalResult);
                        }
                    });
                } else {
                    SpeechService.this.mainHandler.post(new Runnable() { // from class: org.vosk.android.SpeechService$RecognizerThread$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            RecognizerThread.this.m1960lambda$run$3$orgvoskandroidSpeechService$RecognizerThread();
                        }
                    });
                }
            }
        }

        /* JADX INFO: renamed from: lambda$run$0$org-vosk-android-SpeechService$RecognizerThread, reason: not valid java name */
        /* synthetic */ void m1957lambda$run$0$orgvoskandroidSpeechService$RecognizerThread(IOException ioe) {
            this.listener.onError(ioe);
        }

        /* JADX INFO: renamed from: lambda$run$1$org-vosk-android-SpeechService$RecognizerThread, reason: not valid java name */
        /* synthetic */ void m1958lambda$run$1$orgvoskandroidSpeechService$RecognizerThread(String result) {
            this.listener.onResult(result);
        }

        /* JADX INFO: renamed from: lambda$run$2$org-vosk-android-SpeechService$RecognizerThread, reason: not valid java name */
        /* synthetic */ void m1959lambda$run$2$orgvoskandroidSpeechService$RecognizerThread(String partialResult) {
            this.listener.onPartialResult(partialResult);
        }

        /* JADX INFO: renamed from: lambda$run$3$org-vosk-android-SpeechService$RecognizerThread, reason: not valid java name */
        /* synthetic */ void m1960lambda$run$3$orgvoskandroidSpeechService$RecognizerThread() {
            this.listener.onTimeout();
        }

        /* JADX INFO: renamed from: lambda$run$4$org-vosk-android-SpeechService$RecognizerThread, reason: not valid java name */
        /* synthetic */ void m1961lambda$run$4$orgvoskandroidSpeechService$RecognizerThread(String finalResult) {
            this.listener.onFinalResult(finalResult);
        }
    }
}

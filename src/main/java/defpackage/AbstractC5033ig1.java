package defpackage;

import android.media.AudioRecord;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AutomaticGainControl;
import android.media.audiofx.NoiseSuppressor;
import java.util.Arrays;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: ig1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5033ig1 {
    public static final C4636hB1 a = new C4636hB1(0, false);
    public static final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public static final Object c = new Object();
    public static volatile AudioRecord d;
    public static volatile Thread e;
    public static volatile boolean f;
    public static AcousticEchoCanceler g;
    public static NoiseSuppressor h;
    public static AutomaticGainControl i;

    public static void a() {
        try {
            AcousticEchoCanceler acousticEchoCanceler = g;
            if (acousticEchoCanceler != null) {
                acousticEchoCanceler.release();
            }
        } catch (Throwable unused) {
        }
        g = null;
        try {
            NoiseSuppressor noiseSuppressor = h;
            if (noiseSuppressor != null) {
                noiseSuppressor.release();
            }
        } catch (Throwable unused2) {
        }
        h = null;
        try {
            AutomaticGainControl automaticGainControl = i;
            if (automaticGainControl != null) {
                automaticGainControl.release();
            }
        } catch (Throwable unused3) {
        }
        i = null;
    }

    public static void b(C4766hg1 c4766hg1) {
        if (c4766hg1 == null) {
            return;
        }
        synchronized (c) {
            CopyOnWriteArrayList copyOnWriteArrayList = b;
            copyOnWriteArrayList.remove(c4766hg1);
            if (!copyOnWriteArrayList.isEmpty()) {
                copyOnWriteArrayList.size();
                return;
            }
            if (f || d != null) {
                f = false;
                Thread thread = e;
                if (thread != null) {
                    try {
                        thread.join(500L);
                    } catch (Throwable unused) {
                    }
                }
                e = null;
                a();
                AudioRecord audioRecord = d;
                if (audioRecord != null) {
                    try {
                        audioRecord.stop();
                    } catch (Throwable unused2) {
                    }
                    try {
                        audioRecord.release();
                    } catch (Throwable unused3) {
                    }
                }
                d = null;
                C4636hB1 c4636hB1 = a;
                synchronized (c4636hB1.O) {
                    Arrays.fill((short[]) c4636hB1.S, (short) 0);
                    c4636hB1.Q = c4636hB1.P;
                }
            }
        }
    }

    public static C4766hg1 c(String str, InterfaceC4498gg1 interfaceC4498gg1) {
        Object nu1;
        synchronized (c) {
            C4766hg1 c4766hg1 = new C4766hg1(str, interfaceC4498gg1);
            CopyOnWriteArrayList copyOnWriteArrayList = b;
            copyOnWriteArrayList.add(c4766hg1);
            if (f) {
                copyOnWriteArrayList.size();
                return c4766hg1;
            }
            int minBufferSize = AudioRecord.getMinBufferSize(16000, 16, 2);
            if (minBufferSize <= 0) {
                copyOnWriteArrayList.remove(c4766hg1);
                return null;
            }
            int iMax = Math.max(minBufferSize, 12800);
            try {
                AudioRecord audioRecord = new AudioRecord(7, 16000, 16, 2, iMax);
                if (audioRecord.getState() != 1) {
                    try {
                        audioRecord.release();
                    } catch (Throwable unused) {
                    }
                    b.remove(c4766hg1);
                    return null;
                }
                audioRecord.getAudioSessionId();
                int audioSessionId = audioRecord.getAudioSessionId();
                if (audioSessionId != 0) {
                    try {
                        if (AcousticEchoCanceler.isAvailable()) {
                            AcousticEchoCanceler acousticEchoCancelerCreate = AcousticEchoCanceler.create(audioSessionId);
                            if (acousticEchoCancelerCreate != null) {
                                acousticEchoCancelerCreate.setEnabled(true);
                            } else {
                                acousticEchoCancelerCreate = null;
                            }
                            g = acousticEchoCancelerCreate;
                        }
                        if (NoiseSuppressor.isAvailable()) {
                            NoiseSuppressor noiseSuppressorCreate = NoiseSuppressor.create(audioSessionId);
                            if (noiseSuppressorCreate != null) {
                                noiseSuppressorCreate.setEnabled(true);
                            } else {
                                noiseSuppressorCreate = null;
                            }
                            h = noiseSuppressorCreate;
                        }
                        if (AutomaticGainControl.isAvailable()) {
                            AutomaticGainControl automaticGainControlCreate = AutomaticGainControl.create(audioSessionId);
                            if (automaticGainControlCreate != null) {
                                automaticGainControlCreate.setEnabled(true);
                            } else {
                                automaticGainControlCreate = null;
                            }
                            i = automaticGainControlCreate;
                        }
                    } catch (Exception unused2) {
                    }
                }
                try {
                    audioRecord.startRecording();
                    nu1 = UG2.a;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (OU1.a(nu1) != null) {
                    a();
                    try {
                        audioRecord.release();
                    } catch (Throwable unused3) {
                    }
                    b.remove(c4766hg1);
                    return null;
                }
                AbstractC1028Jw1.c(audioRecord, "bus");
                d = audioRecord;
                f = true;
                Thread thread = new Thread(new RunnableC4230fg1(audioRecord, iMax, 0), "maya-micbus");
                thread.setPriority(9);
                thread.start();
                e = thread;
                return c4766hg1;
            } catch (Throwable unused4) {
                b.remove(c4766hg1);
                return null;
            }
        }
    }
}

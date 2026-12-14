package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioRecordingConfiguration;
import android.media.AudioTrack;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AudioEffect;
import android.media.audiofx.AutomaticGainControl;
import android.media.audiofx.NoiseSuppressor;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: Np0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1414Np0 {
    public final InterfaceC0139Bi0 a;
    public final InterfaceC0139Bi0 b;
    public final Context c;
    public final AudioManager d;
    public final NM1 e;
    public volatile boolean f;
    public volatile boolean g;
    public volatile boolean h;
    public volatile boolean i;
    public int j;
    public boolean k;
    public boolean l;
    public volatile boolean m;
    public final RunnableC1310Mp0 n;
    public HandlerThread o;
    public Handler p;
    public C6831pO2 q;
    public Thread r;
    public Thread s;
    public final B10 t;
    public volatile boolean u;

    public C1414Np0(Context context, C3361cR1 c3361cR1, C5891lt1 c5891lt1) {
        this.a = c3361cR1;
        this.b = c5891lt1;
        Context applicationContext = context.getApplicationContext();
        this.c = applicationContext;
        this.d = (AudioManager) applicationContext.getSystemService("audio");
        this.e = new NM1(applicationContext);
        this.n = new RunnableC1310Mp0(this, 0);
        this.t = new B10();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x003e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0040  */
    public static final void a(C1414Np0 c1414Np0, AudioDeviceInfo[] audioDeviceInfoArr, boolean z) {
        EnumC9064xj enumC9064xj;
        if (z && audioDeviceInfoArr != null) {
            for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                if (audioDeviceInfo.isSink()) {
                    int type = audioDeviceInfo.getType();
                    int i = Build.VERSION.SDK_INT;
                    EnumC9064xj enumC9064xj2 = EnumC9064xj.O;
                    if (type == 1) {
                        enumC9064xj = EnumC9064xj.R;
                    } else if (type == 2) {
                        enumC9064xj = EnumC9064xj.Q;
                    } else if (type == 3 || type == 4) {
                        enumC9064xj = EnumC9064xj.P;
                    } else if (type == 7) {
                        enumC9064xj = enumC9064xj2;
                    } else if (type != 22) {
                        enumC9064xj = null;
                        if ((type == 23 || type == 26 || type == 27) && i >= 31) {
                            enumC9064xj = enumC9064xj2;
                        }
                    } else {
                        enumC9064xj = EnumC9064xj.P;
                    }
                    if (enumC9064xj == enumC9064xj2) {
                        c1414Np0.m = false;
                        break;
                    }
                }
            }
        }
        Handler handler = c1414Np0.p;
        if (handler != null) {
            handler.post(new RunnableC1310Mp0(c1414Np0, 3));
        }
    }

    public static AudioTrack b(int i) {
        try {
            AudioTrack audioTrackBuild = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(2).setContentType(1).build()).setAudioFormat(new AudioFormat.Builder().setSampleRate(i).setEncoding(2).setChannelMask(4).build()).setBufferSizeInBytes(Math.max(AudioTrack.getMinBufferSize(i, 4, 2), i)).setTransferMode(1).build();
            audioTrackBuild.play();
            return audioTrackBuild;
        } catch (Exception unused) {
            return null;
        }
    }

    public static void d(Thread thread) {
        if (thread == null || thread == Thread.currentThread()) {
            return;
        }
        try {
            thread.join(600L);
            if (thread.isAlive()) {
                thread.interrupt();
            }
        } catch (Throwable unused) {
        }
    }

    public static final boolean e(ArrayList arrayList, AudioRecord audioRecord) {
        AutomaticGainControl automaticGainControlCreate;
        NoiseSuppressor noiseSuppressorCreate;
        AcousticEchoCanceler acousticEchoCancelerCreate;
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    ((AudioEffect) it.next()).release();
                } catch (Throwable unused) {
                }
            }
            arrayList.clear();
            int audioSessionId = audioRecord.getAudioSessionId();
            if (AcousticEchoCanceler.isAvailable() && (acousticEchoCancelerCreate = AcousticEchoCanceler.create(audioSessionId)) != null) {
                acousticEchoCancelerCreate.setEnabled(true);
                arrayList.add(acousticEchoCancelerCreate);
            }
            if (NoiseSuppressor.isAvailable() && (noiseSuppressorCreate = NoiseSuppressor.create(audioSessionId)) != null) {
                noiseSuppressorCreate.setEnabled(true);
                arrayList.add(noiseSuppressorCreate);
            }
            if (AutomaticGainControl.isAvailable() && (automaticGainControlCreate = AutomaticGainControl.create(audioSessionId)) != null) {
                automaticGainControlCreate.setEnabled(true);
                arrayList.add(automaticGainControlCreate);
            }
            audioRecord.startRecording();
            AbstractC1028Jw1.c(audioRecord, "ring");
            return audioRecord.getRecordingState() == 3;
        } catch (Exception unused2) {
            return false;
        }
    }

    public static final void f(AudioRecord audioRecord) {
        if (audioRecord != null) {
            try {
                audioRecord.stop();
            } catch (Throwable unused) {
            }
        }
        if (audioRecord != null) {
            try {
                audioRecord.release();
            } catch (Throwable unused2) {
            }
        }
    }

    public static AudioRecord g() {
        try {
            AudioRecord audioRecord = new AudioRecord(7, 16000, 16, 2, Math.max(AudioRecord.getMinBufferSize(16000, 16, 2), 5120));
            if (audioRecord.getState() == 1) {
                return audioRecord;
            }
            audioRecord.release();
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void c(String str) {
        if (!this.f || this.i) {
            return;
        }
        this.i = true;
        File file = AbstractC3806e6.a;
        PU1.f("RING audio failed: ", str);
        try {
            this.b.k(str);
        } catch (Throwable unused) {
        }
    }

    public final Boolean h(AudioRecord audioRecord) {
        Object nu1;
        Object next;
        if (Build.VERSION.SDK_INT < 29) {
            return null;
        }
        try {
            Iterator<T> it = this.d.getActiveRecordingConfigurations().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((AudioRecordingConfiguration) next).getClientAudioSessionId() != audioRecord.getAudioSessionId());
            AudioRecordingConfiguration audioRecordingConfiguration = (AudioRecordingConfiguration) next;
            nu1 = audioRecordingConfiguration != null ? Boolean.valueOf(audioRecordingConfiguration.isClientSilenced()) : null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (Boolean) (nu1 instanceof NU1 ? null : nu1);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0093  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:74:0x0100  */
    public final synchronized void i() {
        EnumC9064xj enumC9064xjC;
        boolean z;
        char c;
        char c2;
        Object obj;
        EnumC9064xj enumC9064xj;
        boolean z2 = true;
        synchronized (this) {
            try {
                if (this.f) {
                    try {
                        int i = Build.VERSION.SDK_INT;
                        if (i >= 31) {
                            List availableCommunicationDevices = this.d.getAvailableCommunicationDevices();
                            boolean z3 = this.h;
                            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(availableCommunicationDevices, 10));
                            Iterator it = availableCommunicationDevices.iterator();
                            while (it.hasNext()) {
                                arrayList.add(Integer.valueOf(((AudioDeviceInfo) it.next()).getType()));
                            }
                            enumC9064xjC = Yb3.c(z3, Yb3.b(i, arrayList, false));
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : availableCommunicationDevices) {
                                int type = ((AudioDeviceInfo) obj2).getType();
                                if (type == 1) {
                                    enumC9064xj = EnumC9064xj.R;
                                } else if (type == 2) {
                                    enumC9064xj = EnumC9064xj.Q;
                                } else if (type == 3 || type == 4) {
                                    enumC9064xj = EnumC9064xj.P;
                                } else {
                                    EnumC9064xj enumC9064xj2 = EnumC9064xj.O;
                                    if (type != 7) {
                                        if (type == 22) {
                                            enumC9064xj = EnumC9064xj.P;
                                        } else if ((type != 23 && type != 26 && type != 27) || i < 31) {
                                            enumC9064xj = null;
                                        }
                                    }
                                    enumC9064xj = enumC9064xj2;
                                }
                                if (enumC9064xj == enumC9064xjC) {
                                    arrayList2.add(obj2);
                                }
                            }
                            Iterator it2 = arrayList2.iterator();
                            if (it2.hasNext()) {
                                Object next = it2.next();
                                if (it2.hasNext()) {
                                    int type2 = ((AudioDeviceInfo) next).getType();
                                    if (type2 == 3 || type2 == 4 || type2 == 7) {
                                        c = 0;
                                    } else if (type2 == 22 || type2 == 23) {
                                        c = 1;
                                    } else if (type2 != 26) {
                                        c = type2 != 27 ? (char) 3 : (char) 2;
                                    } else {
                                        c = 0;
                                    }
                                    do {
                                        Object next2 = it2.next();
                                        int type3 = ((AudioDeviceInfo) next2).getType();
                                        if (type3 == 3 || type3 == 4 || type3 == 7) {
                                            c2 = 0;
                                        } else if (type3 == 22 || type3 == 23) {
                                            c2 = 1;
                                        } else if (type3 != 26) {
                                            c2 = type3 != 27 ? (char) 3 : (char) 2;
                                        } else {
                                            c2 = 0;
                                        }
                                        if (c > c2) {
                                            next = next2;
                                            c = c2;
                                        }
                                    } while (it2.hasNext());
                                }
                                obj = next;
                            } else {
                                obj = null;
                            }
                            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                            if (audioDeviceInfo == null || !this.d.setCommunicationDevice(audioDeviceInfo)) {
                                AudioManager audioManager = this.d;
                                if (enumC9064xjC != EnumC9064xj.Q) {
                                    z2 = false;
                                }
                                audioManager.setSpeakerphoneOn(z2);
                            }
                        } else {
                            AudioDeviceInfo[] devices = this.d.getDevices(2);
                            ArrayList arrayList3 = new ArrayList(devices.length);
                            for (AudioDeviceInfo audioDeviceInfo2 : devices) {
                                arrayList3.add(Integer.valueOf(audioDeviceInfo2.getType()));
                            }
                            enumC9064xjC = Yb3.c(this.h, Yb3.b(i, arrayList3, this.m));
                            if (enumC9064xjC == EnumC9064xj.O) {
                                this.d.setSpeakerphoneOn(false);
                                if (!this.l) {
                                    this.d.startBluetoothSco();
                                    this.d.setBluetoothScoOn(true);
                                    this.l = true;
                                    Handler handler = this.p;
                                    if (handler != null) {
                                        handler.removeCallbacks(this.n);
                                    }
                                    Handler handler2 = this.p;
                                    if (handler2 != null) {
                                        handler2.postDelayed(this.n, 4000L);
                                    }
                                }
                            } else {
                                Handler handler3 = this.p;
                                if (handler3 != null) {
                                    handler3.removeCallbacks(this.n);
                                }
                                if (this.l) {
                                    z = false;
                                    this.d.setBluetoothScoOn(false);
                                    this.d.stopBluetoothSco();
                                    this.l = false;
                                } else {
                                    z = false;
                                }
                                AudioManager audioManager2 = this.d;
                                if (enumC9064xjC != EnumC9064xj.Q) {
                                    z2 = z;
                                }
                                audioManager2.setSpeakerphoneOn(z2);
                            }
                        }
                        if (enumC9064xjC == EnumC9064xj.R) {
                            this.e.a();
                        } else {
                            this.e.b();
                        }
                        File file = AbstractC3806e6.a;
                        AbstractC3806e6.c("RING route " + enumC9064xjC.name().toLowerCase(Locale.ROOT));
                    } catch (Exception e) {
                        File file2 = AbstractC3806e6.a;
                        AbstractC3806e6.c("RING route failed " + e.getClass().getSimpleName() + ": earpiece");
                        try {
                            this.d.setSpeakerphoneOn(this.h);
                        } catch (Throwable unused) {
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j() {
        synchronized (this) {
            if (this.f) {
                this.f = false;
                C6831pO2 c6831pO2 = this.q;
                if (c6831pO2 != null) {
                    try {
                        this.d.unregisterAudioDeviceCallback(c6831pO2);
                    } catch (Throwable unused) {
                    }
                }
                this.q = null;
                d(this.r);
                d(this.s);
                this.r = null;
                this.s = null;
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("RING downlink peak_ms=" + ((int) this.t.f) + " dropped=" + this.t.e);
                this.t.b();
                HandlerThread handlerThread = this.o;
                if (handlerThread != null) {
                    handlerThread.quitSafely();
                }
                this.o = null;
                this.p = null;
                synchronized (this) {
                    AudioManager audioManager = this.d;
                    this.e.b();
                    try {
                        if (Build.VERSION.SDK_INT >= 31) {
                            audioManager.clearCommunicationDevice();
                        }
                        if (this.l) {
                            audioManager.setBluetoothScoOn(false);
                            audioManager.stopBluetoothSco();
                            this.l = false;
                        }
                        audioManager.setSpeakerphoneOn(this.k);
                    } catch (Throwable unused2) {
                    }
                    int i = this.j;
                    try {
                        audioManager.setMode(i == 3 ? i : 0);
                    } catch (Throwable unused3) {
                    }
                }
                File file2 = AbstractC3806e6.a;
                AbstractC3806e6.c("RING audio restored mode=" + this.j);
            }
        }
    }
}

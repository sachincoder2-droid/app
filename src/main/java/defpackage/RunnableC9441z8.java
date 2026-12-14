package defpackage;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import com.getmaya.android.core.MayaForegroundService;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: z8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC9441z8 implements Runnable {
    public final /* synthetic */ int O;

    public /* synthetic */ RunnableC9441z8(int i) {
        this.O = i;
    }

    private final void a() {
    }

    /* JADX INFO: Infinite loop detected, blocks: 22, insns: 0 */
    @Override // java.lang.Runnable
    public final void run() {
        AudioTrack audioTrackBuild = null;
        switch (this.O) {
            case 0:
                int i = AlarmManagerSchedulerBroadcastReceiver.a;
                return;
            case 1:
                return;
            case 2:
                MayaForegroundService mayaForegroundService = MayaForegroundService.z6;
                if (mayaForegroundService != null) {
                    QK qk = QK.a;
                    if (!QK.d() || QK.g) {
                        return;
                    }
                    mayaForegroundService.t5.post(new RunnableC6485o60(19, mayaForegroundService, "Code: ".concat(AbstractC5868ln2.p0(48, QK.d))));
                    return;
                }
                return;
            case 3:
                C4521gl1 c4521gl1 = C4521gl1.a;
                while (true) {
                    try {
                        C3985el1 c3985el1 = (C3985el1) C4521gl1.e.poll(30L, TimeUnit.SECONDS);
                        if (c3985el1 != null) {
                            try {
                                c4521gl1.b(c3985el1);
                            } catch (Throwable th) {
                                File file = AbstractC3806e6.a;
                                AbstractC1258Mc0.m("NAME ear error ", th);
                                InterfaceC7734sl1 interfaceC7734sl1 = C4521gl1.m;
                                if (interfaceC7734sl1 != null) {
                                    try {
                                        interfaceC7734sl1.close();
                                        break;
                                    } catch (Throwable unused) {
                                    }
                                }
                                C4521gl1.m = null;
                                C4521gl1.n = true;
                                C4521gl1.o = true;
                            }
                        }
                    } catch (InterruptedException unused2) {
                    }
                }
                break;
            case 4:
                try {
                    C9238yN2 c9238yN2 = C9238yN2.a;
                    try {
                        C9238yN2.P();
                        break;
                    } catch (Throwable unused3) {
                    }
                    return;
                } finally {
                    C9238yN2.S = false;
                }
            default:
                try {
                    byte[] bArr = (byte[]) ZP2.a.getValue();
                    audioTrackBuild = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(16).setContentType(4).build()).setAudioFormat(new AudioFormat.Builder().setSampleRate(24000).setEncoding(2).setChannelMask(4).build()).setBufferSizeInBytes(bArr.length).setTransferMode(0).build();
                    if (audioTrackBuild.write(bArr, 0, bArr.length) == bArr.length) {
                        audioTrackBuild.play();
                        AbstractC5733lI0.c("wake-chime", "");
                        Thread.sleep(360L);
                    }
                    try {
                        audioTrackBuild.stop();
                        break;
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    if (audioTrackBuild != null) {
                        try {
                            audioTrackBuild.stop();
                            break;
                        } catch (Throwable unused6) {
                        }
                    }
                    if (audioTrackBuild == null) {
                        return;
                    }
                }
                try {
                    audioTrackBuild.release();
                    return;
                } catch (Throwable unused7) {
                    return;
                }
        }
    }

    public /* synthetic */ RunnableC9441z8(C0675Gm0 c0675Gm0) {
        this.O = 5;
    }
}

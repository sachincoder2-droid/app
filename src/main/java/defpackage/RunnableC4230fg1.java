package defpackage;

import android.media.AudioRecord;
import java.util.Arrays;

/* JADX INFO: renamed from: fg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC4230fg1 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ AudioRecord P;
    public final /* synthetic */ int Q;

    public /* synthetic */ RunnableC4230fg1(AudioRecord audioRecord, int i, int i2) {
        this.O = i2;
        this.P = audioRecord;
        this.Q = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.O) {
            case 0:
                AudioRecord audioRecord = this.P;
                int i2 = this.Q;
                byte[] bArr = new byte[i2];
                while (AbstractC5033ig1.f) {
                    try {
                        int i3 = audioRecord.read(bArr, 0, i2);
                        if (i3 > 0) {
                            byte[] bArrCopyOf = Arrays.copyOf(bArr, i3);
                            AbstractC5033ig1.a.f(i3, bArrCopyOf);
                            for (C4766hg1 c4766hg1 : AbstractC5033ig1.b) {
                                try {
                                    c4766hg1.b.b(bArrCopyOf);
                                } catch (Throwable unused) {
                                    String str = c4766hg1.a;
                                }
                            }
                        } else if (i3 == -6 || i3 == -3) {
                            return;
                        }
                    } catch (Throwable unused2) {
                        return;
                    }
                }
                return;
            default:
                AudioRecord audioRecord2 = this.P;
                int i4 = this.Q;
                C7176qg1 c7176qg1 = C7176qg1.a;
                short[] sArr = new short[1280];
                long jCurrentTimeMillis = System.currentTimeMillis() + ((long) C7176qg1.b);
                while (C7176qg1.g && C7176qg1.i == i4 && System.currentTimeMillis() < jCurrentTimeMillis && (i = audioRecord2.read(sArr, 0, 1280)) > 0) {
                    try {
                        C6536oI.b0.X(sArr, i);
                        c7176qg1.a(sArr, i, i4);
                    } catch (Throwable unused3) {
                    }
                }
                synchronized (c7176qg1) {
                    if (C7176qg1.e == audioRecord2) {
                        C7176qg1.e = null;
                    }
                    try {
                        if (audioRecord2.getRecordingState() == 3) {
                            audioRecord2.stop();
                        }
                        break;
                    } catch (Throwable unused4) {
                    }
                    try {
                        audioRecord2.release();
                        break;
                    } catch (Throwable unused5) {
                    }
                    break;
                }
                return;
        }
    }
}

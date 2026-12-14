package defpackage;

import android.media.AudioRecord;
import java.util.Arrays;

/* JADX INFO: renamed from: qg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7176qg1 {
    public static volatile int b = 8000;
    public static int d;
    public static AudioRecord e;
    public static Thread f;
    public static volatile boolean g;
    public static long h;
    public static volatile int i;
    public static volatile int j;
    public static final C7176qg1 a = new C7176qg1();
    public static final C8791wi c = new C8791wi();

    public final synchronized void a(short[] sArr, int i2, int i3) {
        try {
            if (i != i3) {
                return;
            }
            c.h(Arrays.copyOf(sArr, i2));
            d += i2;
            int i4 = (b * 16000) / 1000;
            while (d > i4) {
                C8791wi c8791wi = c;
                if (!(!c8791wi.isEmpty())) {
                    break;
                }
                short[] sArr2 = (short[]) c8791wi.first();
                int i5 = d - i4;
                if (sArr2.length <= i5) {
                    c8791wi.o();
                    d -= sArr2.length;
                } else {
                    int length = sArr2.length;
                    AbstractC5813lb3.d(length, sArr2.length);
                    c8791wi.set(0, Arrays.copyOfRange(sArr2, i5, length));
                    d -= i5;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void b(AudioRecord audioRecord, short[] sArr, int i2) {
        int i3;
        g = false;
        Thread thread = f;
        f = null;
        if (thread != null) {
            try {
                thread.join(400L);
            } catch (Throwable unused) {
            }
        }
        synchronized (this) {
            try {
                C7176qg1 c7176qg1 = a;
                C8791wi c8791wi = c;
                c8791wi.clear();
                d = 0;
                c7176qg1.d();
                e = audioRecord;
                b = AbstractC9316yf3.i(i2, 500, 8000);
                h = System.currentTimeMillis();
                if (sArr != null) {
                    if (!(sArr.length == 0)) {
                        c8791wi.h(sArr);
                        d += sArr.length;
                    }
                }
                i++;
                i3 = i;
            } catch (Throwable th) {
                throw th;
            }
        }
        g = true;
        Thread thread2 = new Thread(new RunnableC4230fg1(audioRecord, i3, 1), "mic-handoff");
        thread2.setPriority(5);
        thread2.start();
        f = thread2;
    }

    public final void c() {
        g = false;
        Thread thread = f;
        if (thread != null) {
            try {
                thread.join(400L);
            } catch (Throwable unused) {
            }
        }
        f = null;
        d();
        synchronized (this) {
            C7176qg1 c7176qg1 = a;
            c.clear();
            d = 0;
            c7176qg1.d();
        }
    }

    public final synchronized void d() {
        AudioRecord audioRecord = e;
        if (audioRecord == null) {
            return;
        }
        e = null;
        try {
            if (audioRecord.getRecordingState() == 3) {
                audioRecord.stop();
            }
        } catch (Throwable unused) {
        }
        try {
            audioRecord.release();
        } catch (Throwable unused2) {
        }
    }
}

package defpackage;

import android.media.AudioRecord;
import android.os.SystemClock;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class DQ2 {
    public final InterfaceC0555Fi0 a;
    public final InterfaceC0139Bi0 b;
    public final InterfaceC0035Ai0 c;
    public final InterfaceC0139Bi0 d;
    public final File e;
    public final InterfaceC0035Ai0 f;
    public volatile boolean g;
    public volatile boolean h;
    public volatile boolean i;
    public Thread j;
    public AudioRecord k;

    public DQ2(C2718a21 c2718a21, C11 c11, C2986b21 c2986b21, C11 c12, File file, C2986b21 c2986b22) {
        this.a = c2718a21;
        this.b = c11;
        this.c = c2986b21;
        this.d = c12;
        this.e = file;
        this.f = c2986b22;
    }

    public static void a(float f, int i, int i2, String str, String str2) {
        if (i > 0) {
            List list = AbstractC8178uQ2.a;
            AbstractC8178uQ2.b(f, i, i2, SystemClock.elapsedRealtime(), str, str2);
        }
    }

    public final void b(String str) {
        if (this.h || this.i) {
            return;
        }
        this.i = true;
        this.b.k(str);
    }

    public final void c() {
        AudioRecord audioRecord = this.k;
        if (audioRecord == null) {
            return;
        }
        this.k = null;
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

    public final void d() {
        this.g = false;
        Thread thread = this.j;
        if (thread != null) {
            try {
                thread.join(300L);
            } catch (Throwable unused) {
            }
        }
        this.j = null;
        c();
    }
}

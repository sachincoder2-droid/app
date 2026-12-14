package defpackage;

import com.getmaya.android.voice.barge.Aec3Native;

/* JADX INFO: renamed from: i5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4873i5 implements InterfaceC7011q40 {
    public long a;

    @Override // defpackage.InterfaceC7011q40
    public boolean a() {
        return false;
    }

    @Override // defpackage.InterfaceC7011q40
    public void b(int i) {
        long j = this.a;
        if (j != 0) {
            Aec3Native.nativeSetStreamDelayMs(j, i);
        }
    }

    @Override // defpackage.InterfaceC7011q40
    public boolean c(short[] sArr, short[] sArr2) {
        long j = this.a;
        return j != 0 && Aec3Native.nativeProcessCapture(j, sArr, sArr2) == 0;
    }

    @Override // defpackage.InterfaceC7011q40
    public void close() {
        long j = this.a;
        this.a = 0L;
        if (j != 0) {
            Aec3Native.nativeDestroy(j);
        }
    }

    @Override // defpackage.InterfaceC7011q40
    public int d() {
        return 0;
    }

    @Override // defpackage.InterfaceC7011q40
    public boolean e(float[] fArr) {
        long j = this.a;
        return j != 0 && Aec3Native.nativeMetrics(j, fArr) == 0;
    }

    @Override // defpackage.InterfaceC7011q40
    public float f() {
        return Float.NaN;
    }

    @Override // defpackage.InterfaceC7011q40
    public boolean g(short[] sArr) {
        long j = this.a;
        return j != 0 && Aec3Native.nativeProcessRender(j, sArr) == 0;
    }

    public long h() {
        return Math.max(0L, this.a - System.nanoTime());
    }
}

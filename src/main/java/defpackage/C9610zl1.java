package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: zl1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9610zl1 {
    public final C5207jK2 a;
    public final short[] b;
    public int c;
    public float d;

    public C9610zl1(Context context) {
        C5207jK2 c5207jK2;
        try {
            c5207jK2 = new C5207jK2(C7374rQ2.a.b(context));
        } catch (Throwable unused) {
            c5207jK2 = null;
        }
        this.a = c5207jK2;
        this.b = new short[1280];
    }

    public final void a(int i, byte[] bArr) {
        C8714wQ2 c8714wQ2G;
        C5207jK2 c5207jK2 = this.a;
        if (c5207jK2 == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= i) {
                return;
            }
            int i4 = this.c;
            int i5 = i4 + 1;
            this.c = i5;
            short s = (short) ((bArr[i3] << 8) | (bArr[i2] & 255));
            short[] sArr = this.b;
            sArr[i4] = s;
            i2 += 2;
            if (i5 == 1280) {
                this.c = 0;
                try {
                    c8714wQ2G = c5207jK2.g(sArr);
                } catch (Throwable unused) {
                    c8714wQ2G = null;
                }
                if (c8714wQ2G != null) {
                    float fMax = Math.max(c8714wQ2G.a, c8714wQ2G.b);
                    if (fMax > this.d) {
                        this.d = fMax;
                    }
                }
            }
        }
    }
}

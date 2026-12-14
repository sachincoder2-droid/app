package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: Zk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2642Zk0 {
    public int a;
    public int b;
    public int c;
    public boolean d;
    public Serializable e;
    public final Serializable f;

    public C2642Zk0(int i, EnumC2434Xk0 enumC2434Xk0, int i2, String str, boolean z, int i3, int i4) {
        z = (i4 & 16) != 0 ? false : z;
        i3 = (i4 & 32) != 0 ? 0 : i3;
        this.a = i;
        this.e = enumC2434Xk0;
        this.b = i2;
        this.f = str;
        this.d = z;
        this.c = i3;
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [float[], java.io.Serializable] */
    public void a(byte[] bArr) {
        int length = bArr.length / 2;
        int i = this.a;
        if (i + length > 496000) {
            return;
        }
        int i2 = i + length;
        float[] fArr = (float[]) this.e;
        if (i2 > fArr.length) {
            this.e = Arrays.copyOf(fArr, Math.max(fArr.length * 2, i + length));
        }
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = i3 * 2;
            ((float[]) this.e)[this.a + i3] = ((short) ((bArr[i4 + 1] << 8) | (bArr[i4] & 255))) / 32768.0f;
        }
        this.a += length;
    }

    public float[] b(int i, int i2) {
        float[] fArr = new float[15600];
        System.arraycopy((float[]) this.e, i, fArr, 0, Math.min(i2, this.a - i));
        return fArr;
    }

    public C6120mj2 c(byte[] bArr) {
        if (!this.d) {
            return null;
        }
        if (bArr != null) {
            a(bArr);
        }
        int i = this.a;
        ArrayList arrayList = (ArrayList) this.f;
        if (i < 15600) {
            if (arrayList.isEmpty()) {
                C6388nj2 c6388nj2 = C6388nj2.a;
                Future futureB = C6388nj2.b(0L, b(0, this.a));
                if (futureB != null) {
                    arrayList.add(futureB);
                }
            }
        } else if (i - this.c > 1920) {
            C6388nj2 c6388nj3 = C6388nj2.a;
            Future futureB2 = C6388nj2.b((((long) (this.a - 15600)) * 1000) / ((long) 16000), b(i - 15600, 15600));
            if (futureB2 != null) {
                arrayList.add(futureB2);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        long j = (((long) this.a) * 1000) / ((long) 16000);
        e();
        return new C6120mj2(j, arrayList2);
    }

    public void d() {
        while (this.a >= this.b + 15600) {
            ArrayList arrayList = (ArrayList) this.f;
            if (arrayList.size() >= 140) {
                return;
            }
            C6388nj2 c6388nj2 = C6388nj2.a;
            Future futureB = C6388nj2.b((((long) this.b) * 1000) / ((long) 16000), b(this.b, 15600));
            if (futureB != null) {
                arrayList.add(futureB);
            }
            int i = this.b;
            this.c = i + 15600;
            this.b = i + 3840;
        }
    }

    public void e() {
        this.d = false;
        this.a = 0;
        this.b = 0;
        this.c = 0;
        ((ArrayList) this.f).clear();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [float[], java.io.Serializable] */
    public C2642Zk0() {
        this.e = new float[64000];
        this.f = new ArrayList();
    }
}

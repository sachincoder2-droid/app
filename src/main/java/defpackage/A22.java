package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class A22 {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public A22 f;
    public A22 g;

    public A22() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    public final A22 a() {
        A22 a22 = this.f;
        A22 a23 = a22 != this ? a22 : null;
        A22 a24 = this.g;
        a24.f = a22;
        this.f.g = a24;
        this.f = null;
        this.g = null;
        return a23;
    }

    public final void b(A22 a22) {
        a22.g = this;
        a22.f = this.f;
        this.f.g = a22;
        this.f = a22;
    }

    public final A22 c() {
        this.d = true;
        return new A22(this.a, this.b, this.c, true, false);
    }

    public final void d(A22 a22, int i) {
        if (!a22.e) {
            throw new IllegalStateException("only owner can write".toString());
        }
        int i2 = a22.c;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (a22.d) {
                throw new IllegalArgumentException();
            }
            int i4 = a22.b;
            if (i3 - i4 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = a22.a;
            AbstractC0450Ei.p(bArr, bArr, 0, i4, i2, 2);
            a22.c -= a22.b;
            a22.b = 0;
        }
        int i5 = a22.c;
        int i6 = this.b;
        System.arraycopy(this.a, i6, a22.a, i5, (i6 + i) - i6);
        a22.c += i;
        this.b += i;
    }

    public A22(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }
}

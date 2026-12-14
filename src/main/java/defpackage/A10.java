package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class A10 {
    public final byte[] a;
    public final int b;

    public A10(byte[] bArr, int i) {
        this.a = bArr;
        this.b = i;
    }

    public final double a() {
        int i = this.b;
        if (i <= 0) {
            return 0.0d;
        }
        return ((((double) this.a.length) / 2.0d) * 1000.0d) / ((double) i);
    }
}

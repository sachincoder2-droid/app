package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class I60 {
    public long c;
    public long d;
    public long f;
    public final D60 a = new D60();
    public int b = 1;
    public int e = 3;
    public volatile long g = 700;

    public final D63 a(double d, long j) {
        long jC = AbstractC9316yf3.c(this.d - this.c, 0L);
        int i = this.e;
        long j2 = this.f;
        this.b = 1;
        this.c = 0L;
        this.d = 0L;
        this.e = 3;
        this.f = 0L;
        return jC < this.a.c ? new E60(jC) : new H60(jC, j, this.g, (long) d, i, j2);
    }

    public final double b() {
        double d;
        int iC = AbstractC0094Ax.C(this.e);
        if (iC == 0) {
            d = this.a.d;
        } else if (iC == 1) {
            d = this.a.e;
        } else {
            if (iC != 2) {
                throw new C6288nN();
            }
            d = this.a.f;
        }
        return this.g * d;
    }

    public final synchronized void c(long j) {
        this.f = AbstractC9316yf3.c(j, 0L);
    }
}

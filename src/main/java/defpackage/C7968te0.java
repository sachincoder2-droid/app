package defpackage;

/* JADX INFO: renamed from: te0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7968te0 implements InterfaceC7165qe0 {
    public final int a;
    public final int b;
    public final InterfaceC5939m40 c;
    public final long d;
    public final long e;

    public C7968te0(int i, int i2, InterfaceC5939m40 interfaceC5939m40) {
        this.a = i;
        this.b = i2;
        this.c = interfaceC5939m40;
        this.d = ((long) i) * 1000000;
        this.e = ((long) i2) * 1000000;
    }

    @Override // defpackage.InterfaceC7165qe0
    public final long b(float f, float f2, float f3) {
        return ((long) (this.b + this.a)) * 1000000;
    }

    @Override // defpackage.InterfaceC7165qe0
    public final float c(float f, float f2, float f3, long j) {
        float fJ = this.a == 0 ? 1.0f : AbstractC9316yf3.j(j - this.e, 0L, this.d) / this.d;
        if (fJ < 0.0f) {
            fJ = 0.0f;
        }
        float fB = this.c.b(fJ <= 1.0f ? fJ : 1.0f);
        UF2 uf2 = VJ2.a;
        return (f2 * fB) + ((1 - fB) * f);
    }

    @Override // defpackage.InterfaceC7165qe0
    public final float d(float f, float f2, float f3, long j) {
        long j2 = AbstractC9316yf3.j(j - this.e, 0L, this.d);
        if (j2 < 0) {
            return 0.0f;
        }
        if (j2 == 0) {
            return f3;
        }
        return (c(f, f2, f3, j2) - c(f, f2, f3, j2 - 1000000)) * 1000.0f;
    }
}

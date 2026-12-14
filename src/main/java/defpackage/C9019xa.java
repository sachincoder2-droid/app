package defpackage;

/* JADX INFO: renamed from: xa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9019xa {
    public final int a;
    public final long b;
    public final int c;
    public final int d;
    public final int e;
    public final Object f;

    public C9019xa(int i, C4492gf0 c4492gf0, long j, int i2, int i3, int i4) {
        this.a = i;
        this.f = c4492gf0;
        this.b = j;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x003e  */
    public C2886af0 a(C1909Sj c1909Sj, boolean z, int i, int i2, int i3, int i4) {
        C2886af0 c2886af0;
        InterfaceC2299Wc1 interfaceC2299Wc1;
        SB0 sb0;
        AbstractC4380gE1 abstractC4380gE1;
        if (!c1909Sj.b) {
            return null;
        }
        C4492gf0 c4492gf0 = (C4492gf0) this.f;
        int iC = AbstractC0094Ax.C(c4492gf0.a);
        boolean z2 = true;
        if (iC == 0 || iC == 1) {
            c2886af0 = null;
        } else {
            if (iC != 2 && iC != 3) {
                throw new C6288nN();
            }
            if (z) {
                interfaceC2299Wc1 = c4492gf0.d;
                sb0 = c4492gf0.h;
                abstractC4380gE1 = c4492gf0.e;
            } else {
                interfaceC2299Wc1 = (i < c4492gf0.b - 1 || i2 < c4492gf0.c) ? null : c4492gf0.f;
                sb0 = c4492gf0.i;
                abstractC4380gE1 = c4492gf0.g;
            }
            if (interfaceC2299Wc1 == null) {
                c2886af0 = null;
            } else {
                c2886af0 = new C2886af0(interfaceC2299Wc1, abstractC4380gE1, sb0.a);
            }
        }
        if (c2886af0 == null) {
            return null;
        }
        if (i < 0 || (i4 != 0 && (i3 - ((int) (c2886af0.c >> 32)) < 0 || i4 >= this.a))) {
            z2 = false;
        }
        c2886af0.d = z2;
        return c2886af0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
    
        if ((((int) (r21 >> 32)) - ((int) (r16 >> 32))) < 0) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.C1909Sj b(boolean r19, int r20, long r21, defpackage.SB0 r23, int r24, int r25, int r26, boolean r27, boolean r28) {
        /*
            Method dump skipped, instruction units count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C9019xa.b(boolean, int, long, SB0, int, int, int, boolean, boolean):Sj");
    }

    public C9019xa(C6477o42 c6477o42, int i, int i2, int i3, int i4, long j) {
        this.f = c6477o42;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.b = j;
    }
}

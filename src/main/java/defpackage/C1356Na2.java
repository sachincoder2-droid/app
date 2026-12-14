package defpackage;

/* JADX INFO: renamed from: Na2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1356Na2 implements InterfaceC5400k32 {
    public final boolean a;
    public final int b;
    public final int c;
    public final R22 d;
    public final N22 e;

    public C1356Na2(boolean z, int i, int i2, R22 r22, N22 n22) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = r22;
        this.e = n22;
    }

    @Override // defpackage.InterfaceC5400k32
    public final boolean a() {
        return this.a;
    }

    @Override // defpackage.InterfaceC5400k32
    public final N22 b() {
        return this.e;
    }

    @Override // defpackage.InterfaceC5400k32
    public final R22 c() {
        return this.d;
    }

    @Override // defpackage.InterfaceC5400k32
    public final N22 d() {
        return this.e;
    }

    @Override // defpackage.InterfaceC5400k32
    public final N22 e() {
        return this.e;
    }

    @Override // defpackage.InterfaceC5400k32
    public final int f() {
        return this.b;
    }

    @Override // defpackage.InterfaceC5400k32
    public final boolean g(InterfaceC5400k32 interfaceC5400k32) {
        if (this.d != null && interfaceC5400k32 != null && (interfaceC5400k32 instanceof C1356Na2)) {
            C1356Na2 c1356Na2 = (C1356Na2) interfaceC5400k32;
            if (this.b == c1356Na2.b && this.c == c1356Na2.c && this.a == c1356Na2.a) {
                N22 n22 = this.e;
                n22.getClass();
                N22 n23 = c1356Na2.e;
                if (n22.a == n23.a && n22.c == n23.c && n22.d == n23.d) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // defpackage.InterfaceC5400k32
    public final C2015Tj1 h(R22 r22) {
        boolean z = r22.c;
        Q22 q22 = r22.b;
        Q22 q23 = r22.a;
        if ((!z && q23.b > q22.b) || (z && q23.b <= q22.b)) {
            r22 = R22.a(r22, null, null, !z, 3);
        }
        long j = this.e.a;
        C2015Tj1 c2015Tj1 = AbstractC6305nR0.a;
        C2015Tj1 c2015Tj2 = new C2015Tj1();
        int iC = c2015Tj2.c(j);
        c2015Tj2.b[iC] = j;
        c2015Tj2.c[iC] = r22;
        return c2015Tj2;
    }

    @Override // defpackage.InterfaceC5400k32
    public final int i() {
        return this.c;
    }

    @Override // defpackage.InterfaceC5400k32
    public final N22 j() {
        return this.e;
    }

    @Override // defpackage.InterfaceC5400k32
    public final int k() {
        int i = this.b;
        int i2 = this.c;
        if (i < i2) {
            return 2;
        }
        if (i > i2) {
            return 1;
        }
        return this.e.b();
    }

    @Override // defpackage.InterfaceC5400k32
    public final void l(InterfaceC0139Bi0 interfaceC0139Bi0) {
    }

    @Override // defpackage.InterfaceC5400k32
    public final int m() {
        return 1;
    }

    public final String toString() {
        return "SingleSelectionLayout(isStartHandle=" + this.a + ", crossed=" + NK.p(k()) + ", info=\n\t" + this.e + ')';
    }
}

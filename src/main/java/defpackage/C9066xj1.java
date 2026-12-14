package defpackage;

/* JADX INFO: renamed from: xj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9066xj1 {
    public final long a;
    public final InterfaceC0035Ai0 b;
    public final InterfaceC0035Ai0 c;
    public GA2 d;
    public int e = -1;

    public C9066xj1(long j, Y22 y22, Y22 y23) {
        this.a = j;
        this.b = y22;
        this.c = y23;
    }

    public final long a(R22 r22, boolean z) {
        GA2 ga2;
        Q22 q22 = r22.a;
        long j = this.a;
        if (!z || q22.c == j) {
            Q22 q23 = r22.b;
            if ((!z && q23.c != j) || c() == null || (ga2 = (GA2) this.c.a()) == null) {
                return 9205357640488583168L;
            }
            return Ra3.a(ga2, AbstractC9316yf3.i(z ? q22.b : q23.b, 0, b(ga2)), z, r22.c);
        }
        return 9205357640488583168L;
    }

    public final synchronized int b(GA2 ga2) {
        try {
            if (this.d != ga2) {
                C7994tj1 c7994tj1 = ga2.b;
                boolean z = c7994tj1.c;
                int i = 0;
                if (!(z || ((float) ((int) (ga2.c & 4294967295L))) < c7994tj1.e) || z) {
                    i = c7994tj1.f - 1;
                } else {
                    int iC = c7994tj1.c((int) (ga2.c & 4294967295L));
                    int i2 = ga2.b.f - 1;
                    if (iC > i2) {
                        iC = i2;
                    }
                    while (iC >= 0 && ga2.b.d(iC) >= ((int) (ga2.c & 4294967295L))) {
                        iC--;
                    }
                    if (iC >= 0) {
                        i = iC;
                    }
                }
                this.e = ga2.e(i, true);
                this.d = ga2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.e;
    }

    public final InterfaceC7876tI0 c() {
        InterfaceC7876tI0 interfaceC7876tI0 = (InterfaceC7876tI0) this.b.a();
        if (interfaceC7876tI0 == null || !interfaceC7876tI0.J()) {
            return null;
        }
        return interfaceC7876tI0;
    }

    public final C0950Jd d() {
        GA2 ga2 = (GA2) this.c.a();
        return ga2 == null ? new C0950Jd(6, "", null) : ga2.a.a;
    }
}

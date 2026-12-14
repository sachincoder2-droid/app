package defpackage;

/* JADX INFO: renamed from: gf0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4492gf0 {
    public final int a = 2;
    public final int b;
    public final int c;
    public InterfaceC2299Wc1 d;
    public AbstractC4380gE1 e;
    public InterfaceC2299Wc1 f;
    public AbstractC4380gE1 g;
    public SB0 h;
    public SB0 i;

    public C4492gf0(int i, int i2) {
        this.b = i;
        this.c = i2;
    }

    public final SB0 a(int i, int i2, boolean z) {
        int iC = AbstractC0094Ax.C(this.a);
        if (iC == 0 || iC == 1) {
            return null;
        }
        if (iC == 2) {
            if (z) {
                return this.h;
            }
            return null;
        }
        if (iC != 3) {
            throw new C6288nN();
        }
        if (z) {
            return this.h;
        }
        if (i + 1 < this.b || i2 < this.c) {
            return null;
        }
        return this.i;
    }

    public final void b(InterfaceC2299Wc1 interfaceC2299Wc1, InterfaceC2299Wc1 interfaceC2299Wc2, long j) {
        long jA = AbstractC3399ca3.a(1, j);
        if (interfaceC2299Wc1 != null) {
            int iH = C5772lS.h(jA);
            C8195uV c8195uV = AbstractC3956ef0.a;
            int iX = interfaceC2299Wc1.X(iH);
            this.h = new SB0(SB0.a(iX, interfaceC2299Wc1.a0(iX)));
            this.d = interfaceC2299Wc1;
            this.e = null;
        }
        if (interfaceC2299Wc2 != null) {
            int iH2 = C5772lS.h(jA);
            C8195uV c8195uV2 = AbstractC3956ef0.a;
            int iX2 = interfaceC2299Wc2.X(iH2);
            this.i = new SB0(SB0.a(iX2, interfaceC2299Wc2.a0(iX2)));
            this.f = interfaceC2299Wc2;
            this.g = null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4492gf0)) {
            return false;
        }
        C4492gf0 c4492gf0 = (C4492gf0) obj;
        return this.a == c4492gf0.a && this.b == c4492gf0.b && this.c == c4492gf0.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC0707Gu0.q(this.b, AbstractC0094Ax.C(this.a) * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("FlowLayoutOverflowState(type=");
        int i = this.a;
        if (i == 1) {
            str = "Visible";
        } else if (i == 2) {
            str = "Clip";
        } else if (i != 3) {
            str = i != 4 ? "null" : "ExpandOrCollapseIndicator";
        } else {
            str = "ExpandIndicator";
        }
        sb.append(str);
        sb.append(", minLinesToShowCollapse=");
        sb.append(this.b);
        sb.append(", minCrossAxisSizeToShowCollapse=");
        return AbstractC3708dj.k(sb, this.c, ')');
    }
}

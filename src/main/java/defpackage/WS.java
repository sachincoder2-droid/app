package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class WS extends AbstractC2902ai1 implements InterfaceC7340rI0, InterfaceC9247yQ {
    public EnumC1855Rv1 b0;
    public final C9141y12 c0;
    public boolean d0;
    public InterfaceC1425Ns e0;
    public InterfaceC7876tI0 g0;
    public C6298nP1 h0;
    public boolean i0;
    public boolean k0;
    public final C0282Cs f0 = new C0282Cs(0);
    public long j0 = 0;

    public WS(EnumC1855Rv1 enumC1855Rv1, C9141y12 c9141y12, boolean z, InterfaceC1425Ns interfaceC1425Ns) {
        this.b0 = enumC1855Rv1;
        this.c0 = c9141y12;
        this.d0 = z;
        this.e0 = interfaceC1425Ns;
    }

    public static final float Q0(WS ws, InterfaceC1425Ns interfaceC1425Ns) {
        C6298nP1 c6298nP1;
        float fA;
        int iCompare;
        if (C3568dC0.a(ws.j0, 0L)) {
            return 0.0f;
        }
        C8266uk1 c8266uk1 = ws.f0.a;
        int i = c8266uk1.Q;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = c8266uk1.O;
            c6298nP1 = null;
            do {
                C6298nP1 c6298nP2 = (C6298nP1) ((TS) objArr[i2]).a.a();
                if (c6298nP2 != null) {
                    long jE = c6298nP2.e();
                    long jD = Mf3.d(ws.j0);
                    int iOrdinal = ws.b0.ordinal();
                    if (iOrdinal == 0) {
                        iCompare = Float.compare(C2088Ub2.b(jE), C2088Ub2.b(jD));
                    } else {
                        if (iOrdinal != 1) {
                            throw new C6288nN();
                        }
                        iCompare = Float.compare(C2088Ub2.d(jE), C2088Ub2.d(jD));
                    }
                    if (iCompare > 0) {
                        if (c6298nP1 != null) {
                            break;
                        }
                        c6298nP1 = c6298nP2;
                        break;
                    }
                    c6298nP1 = c6298nP2;
                    i2--;
                } else {
                    i2--;
                }
            } while (i2 >= 0);
        } else {
            c6298nP1 = null;
        }
        if (c6298nP1 == null) {
            C6298nP1 c6298nP1R0 = ws.i0 ? ws.R0() : null;
            if (c6298nP1R0 == null) {
                return 0.0f;
            }
            c6298nP1 = c6298nP1R0;
        }
        long jD2 = Mf3.d(ws.j0);
        int iOrdinal2 = ws.b0.ordinal();
        if (iOrdinal2 == 0) {
            float f = c6298nP1.d;
            float f2 = c6298nP1.b;
            fA = interfaceC1425Ns.a(f2, f - f2, C2088Ub2.b(jD2));
        } else {
            if (iOrdinal2 != 1) {
                throw new C6288nN();
            }
            float f3 = c6298nP1.c;
            float f4 = c6298nP1.a;
            fA = interfaceC1425Ns.a(f4, f3 - f4, C2088Ub2.d(jD2));
        }
        return fA;
    }

    @Override // defpackage.AbstractC2902ai1
    public final boolean F0() {
        return false;
    }

    public final C6298nP1 R0() {
        if (!this.a0) {
            return null;
        }
        AbstractC0472En1 abstractC0472En1G = S03.g(this);
        InterfaceC7876tI0 interfaceC7876tI0 = this.g0;
        if (interfaceC7876tI0 != null) {
            if (!interfaceC7876tI0.J()) {
                interfaceC7876tI0 = null;
            }
            if (interfaceC7876tI0 != null) {
                return abstractC0472En1G.P(interfaceC7876tI0, false);
            }
        }
        return null;
    }

    public final boolean S0(C6298nP1 c6298nP1, long j) {
        long jU0 = U0(c6298nP1, j);
        return Math.abs(C1935Sp1.e(jU0)) <= 0.5f && Math.abs(C1935Sp1.f(jU0)) <= 0.5f;
    }

    public final void T0() {
        InterfaceC1425Ns interfaceC1425Ns = this.e0;
        if (interfaceC1425Ns == null) {
            interfaceC1425Ns = (InterfaceC1425Ns) AbstractC3974ei3.a(this, AbstractC1633Ps.a);
        }
        if (!(!this.k0)) {
            throw new IllegalStateException("launchAnimation called when previous animation was running".toString());
        }
        AbstractC5030if3.f(E0(), null, 4, new VS(this, new C3326cI2(interfaceC1425Ns.b()), interfaceC1425Ns, null), 1);
    }

    public final long U0(C6298nP1 c6298nP1, long j) {
        long jD = Mf3.d(j);
        int iOrdinal = this.b0.ordinal();
        if (iOrdinal == 0) {
            InterfaceC1425Ns interfaceC1425Ns = this.e0;
            if (interfaceC1425Ns == null) {
                interfaceC1425Ns = (InterfaceC1425Ns) AbstractC3974ei3.a(this, AbstractC1633Ps.a);
            }
            float f = c6298nP1.d;
            float f2 = c6298nP1.b;
            return R73.a(0.0f, interfaceC1425Ns.a(f2, f - f2, C2088Ub2.b(jD)));
        }
        if (iOrdinal != 1) {
            throw new C6288nN();
        }
        InterfaceC1425Ns interfaceC1425Ns2 = this.e0;
        if (interfaceC1425Ns2 == null) {
            interfaceC1425Ns2 = (InterfaceC1425Ns) AbstractC3974ei3.a(this, AbstractC1633Ps.a);
        }
        float f3 = c6298nP1.c;
        float f4 = c6298nP1.a;
        return R73.a(interfaceC1425Ns2.a(f4, f3 - f4, C2088Ub2.d(jD)), 0.0f);
    }

    @Override // defpackage.InterfaceC7340rI0
    public final void t(long j) {
        int iC;
        C6298nP1 c6298nP1R0;
        long j2 = this.j0;
        this.j0 = j;
        int iOrdinal = this.b0.ordinal();
        if (iOrdinal == 0) {
            iC = AbstractC2894ag3.c((int) (j & 4294967295L), (int) (4294967295L & j2));
        } else {
            if (iOrdinal != 1) {
                throw new C6288nN();
            }
            iC = AbstractC2894ag3.c((int) (j >> 32), (int) (j2 >> 32));
        }
        if (iC < 0 && (c6298nP1R0 = R0()) != null) {
            C6298nP1 c6298nP1 = this.h0;
            if (c6298nP1 == null) {
                c6298nP1 = c6298nP1R0;
            }
            if (!this.k0 && !this.i0 && S0(c6298nP1, j2) && !S0(c6298nP1R0, j)) {
                this.i0 = true;
                T0();
            }
            this.h0 = c6298nP1R0;
        }
    }
}

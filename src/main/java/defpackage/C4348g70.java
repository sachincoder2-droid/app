package defpackage;

/* JADX INFO: renamed from: g70, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4348g70 extends AbstractC2902ai1 implements BI0 {
    public OE2 b0;
    public JE2 c0;
    public JE2 d0;
    public JE2 e0;
    public C4616h70 f0;
    public B80 g0;
    public InterfaceC0035Ai0 h0;
    public C2742a70 i0;
    public long j0 = AbstractC8498vd.a;
    public X8 k0;
    public final C4080f70 l0;
    public final C4080f70 m0;

    public C4348g70(OE2 oe2, JE2 je2, JE2 je3, JE2 je4, C4616h70 c4616h70, B80 b80, InterfaceC0035Ai0 interfaceC0035Ai0, C2742a70 c2742a70) {
        this.b0 = oe2;
        this.c0 = je2;
        this.d0 = je3;
        this.e0 = je4;
        this.f0 = c4616h70;
        this.g0 = b80;
        this.h0 = interfaceC0035Ai0;
        this.i0 = c2742a70;
        AbstractC5848li3.b(0, 0, 15);
        this.l0 = new C4080f70(this, 0);
        this.m0 = new C4080f70(this, 1);
    }

    @Override // defpackage.AbstractC2902ai1
    public final void I0() {
        this.j0 = AbstractC8498vd.a;
    }

    public final X8 Q0() {
        X8 x8;
        if (this.b0.f().b(Z60.O, Z60.P)) {
            C8123uD c8123uD = this.f0.a.c;
            if (c8123uD == null || (x8 = c8123uD.a) == null) {
                C8123uD c8123uD2 = this.g0.a.c;
                if (c8123uD2 != null) {
                    return c8123uD2.a;
                }
                return null;
            }
        } else {
            C8123uD c8123uD3 = this.g0.a.c;
            if (c8123uD3 == null || (x8 = c8123uD3.a) == null) {
                C8123uD c8123uD4 = this.f0.a.c;
                if (c8123uD4 != null) {
                    return c8123uD4.a;
                }
                return null;
            }
        }
        return x8;
    }

    @Override // defpackage.BI0
    public final int b(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return interfaceC2299Wc1.Z(i);
    }

    @Override // defpackage.BI0
    public final int c(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return interfaceC2299Wc1.X(i);
    }

    @Override // defpackage.BI0
    public final int g(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return interfaceC2299Wc1.a0(i);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b9  */
    @Override // defpackage.BI0
    public final InterfaceC2877ad1 h(InterfaceC3145bd1 interfaceC3145bd1, InterfaceC2299Wc1 interfaceC2299Wc1, long j) {
        BE2 be2;
        IE2 ie2A;
        long j2;
        long jA;
        if (this.b0.c() == this.b0.d.getValue()) {
            this.k0 = null;
        } else if (this.k0 == null) {
            X8 x8Q0 = Q0();
            if (x8Q0 == null) {
                x8Q0 = C8289uq0.O;
            }
            this.k0 = x8Q0;
        }
        boolean zU = interfaceC3145bd1.u();
        R50 r50 = R50.O;
        if (zU) {
            AbstractC4380gE1 abstractC4380gE1B = interfaceC2299Wc1.b(j);
            long jA2 = Mf3.a(abstractC4380gE1B.O, abstractC4380gE1B.P);
            this.j0 = jA2;
            return interfaceC3145bd1.q((int) (jA2 >> 32), (int) (4294967295L & jA2), r50, new C3940ec(abstractC4380gE1B, 3));
        }
        if (!((Boolean) this.h0.a()).booleanValue()) {
            AbstractC4380gE1 abstractC4380gE1B2 = interfaceC2299Wc1.b(j);
            return interfaceC3145bd1.q(abstractC4380gE1B2.O, abstractC4380gE1B2.P, r50, new C3940ec(abstractC4380gE1B2, 4));
        }
        C2742a70 c2742a70 = this.i0;
        JE2 je2 = c2742a70.a;
        C4616h70 c4616h70 = c2742a70.d;
        B80 b80 = c2742a70.e;
        IE2 ie2A2 = je2 != null ? je2.a(new C3010b70(c4616h70, b80, 0), new C3010b70(c4616h70, b80, 1)) : null;
        JE2 je3 = c2742a70.b;
        IE2 ie2A3 = je3 != null ? je3.a(new C3010b70(c4616h70, b80, 2), new C3010b70(c4616h70, b80, 3)) : null;
        if (c2742a70.c.c() == Z60.O) {
            C5530kY1 c5530kY1 = c4616h70.a.d;
            if (c5530kY1 != null) {
                be2 = new BE2(c5530kY1.b);
            } else {
                C5530kY1 c5530kY2 = b80.a.d;
                if (c5530kY2 != null) {
                    be2 = new BE2(c5530kY2.b);
                } else {
                    be2 = null;
                }
            }
        } else {
            C5530kY1 c5530kY3 = b80.a.d;
            if (c5530kY3 != null) {
                be2 = new BE2(c5530kY3.b);
            } else {
                C5530kY1 c5530kY4 = c4616h70.a.d;
                if (c5530kY4 != null) {
                    be2 = new BE2(c5530kY4.b);
                } else {
                    be2 = null;
                }
            }
        }
        JE2 je4 = c2742a70.f;
        A1 a1 = new A1(ie2A2, ie2A3, je4 != null ? je4.a(C5120j10.d0, new A1(be2, c4616h70, b80, 21)) : null, 20);
        AbstractC4380gE1 abstractC4380gE1B3 = interfaceC2299Wc1.b(j);
        long jA3 = Mf3.a(abstractC4380gE1B3.O, abstractC4380gE1B3.P);
        long j3 = C3568dC0.a(this.j0, AbstractC8498vd.a) ^ true ? this.j0 : jA3;
        JE2 je5 = this.c0;
        if (je5 != null) {
            ie2A = je5.a(this.l0, new C3812e70(this, j3, 0));
        } else {
            ie2A = null;
        }
        if (ie2A != null) {
            jA3 = ((C3568dC0) ie2A.getValue()).a;
        }
        long jE = AbstractC5848li3.e(j, jA3);
        JE2 je6 = this.d0;
        long j4 = je6 != null ? ((WB0) je6.a(C5120j10.i0, new C3812e70(this, j3, 1)).getValue()).a : 0L;
        JE2 je7 = this.e0;
        if (je7 != null) {
            j2 = ((WB0) je7.a(this.m0, new C3812e70(this, j3, 2)).getValue()).a;
        } else {
            j2 = 0;
        }
        X8 x8 = this.k0;
        if (x8 != null) {
            jA = x8.a(j3, jE, EnumC8144uI0.O);
        } else {
            jA = 0;
        }
        return interfaceC3145bd1.q((int) (jE >> 32), (int) (4294967295L & jE), r50, new C5613kr(abstractC4380gE1B3, WB0.c(jA, j2), j4, a1, 1));
    }

    @Override // defpackage.BI0
    public final int i(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return interfaceC2299Wc1.e(i);
    }
}

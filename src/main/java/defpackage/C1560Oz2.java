package defpackage;

/* JADX INFO: renamed from: Oz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1560Oz2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ ZA2 P;
    public final /* synthetic */ ZA2 Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ InterfaceC2232Vl2 S;
    public final /* synthetic */ InterfaceC0555Fi0 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ InterfaceC2232Vl2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1560Oz2(ZA2 za2, ZA2 za3, float f, ME2 me2, InterfaceC0555Fi0 interfaceC0555Fi0, boolean z, ME2 me3) {
        super(2);
        this.P = za2;
        this.Q = za3;
        this.R = f;
        this.S = me2;
        this.T = interfaceC0555Fi0;
        this.U = z;
        this.V = me3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C6794pF1 c6794pF1;
        C5454kF1 c5454kF1;
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            ZA2 za2 = this.P;
            C7192qj2 c7192qj2 = za2.a;
            ZA2 za3 = this.Q;
            C7192qj2 c7192qj3 = za3.a;
            InterfaceC7578sA2 interfaceC7578sA2 = AbstractC7459rj2.d;
            InterfaceC7578sA2 interfaceC7578sA3 = c7192qj2.a;
            InterfaceC7578sA2 interfaceC7578sA4 = c7192qj3.a;
            boolean z = interfaceC7578sA3 instanceof C8568vt;
            InterfaceC7578sA2 c8568vt = C7310rA2.a;
            float f = this.R;
            if (!z && !(interfaceC7578sA4 instanceof C8568vt)) {
                long jL = Qh3.l(f, interfaceC7578sA3.a(), interfaceC7578sA4.a());
                if (jL != 16) {
                    c8568vt = new IM(jL);
                }
            } else if (z && (interfaceC7578sA4 instanceof C8568vt)) {
                AbstractC8032tt abstractC8032tt = (AbstractC8032tt) AbstractC7459rj2.b(((C8568vt) interfaceC7578sA3).a, ((C8568vt) interfaceC7578sA4).a, f);
                float fJ = ZF2.j(((C8568vt) interfaceC7578sA3).b, ((C8568vt) interfaceC7578sA4).b, f);
                if (abstractC8032tt != null) {
                    if (abstractC8032tt instanceof C0453Ei2) {
                        long jF = AbstractC3399ca3.f(fJ, ((C0453Ei2) abstractC8032tt).a);
                        if (jF != 16) {
                            c8568vt = new IM(jF);
                        }
                    } else {
                        if (!(abstractC8032tt instanceof AbstractC9449z92)) {
                            throw new C6288nN();
                        }
                        c8568vt = new C8568vt((AbstractC9449z92) abstractC8032tt, fJ);
                    }
                }
            } else {
                c8568vt = (InterfaceC7578sA2) AbstractC7459rj2.b(interfaceC7578sA3, interfaceC7578sA4, f);
            }
            InterfaceC7578sA2 interfaceC7578sA5 = c8568vt;
            AbstractC7442rg0 abstractC7442rg0 = (AbstractC7442rg0) AbstractC7459rj2.b(c7192qj2.f, c7192qj3.f, f);
            long jC = AbstractC7459rj2.c(f, c7192qj2.b, c7192qj3.b);
            C1794Rg0 c1794Rg0 = c7192qj2.c;
            if (c1794Rg0 == null) {
                c1794Rg0 = C1794Rg0.S;
            }
            C1794Rg0 c1794Rg1 = c7192qj3.c;
            if (c1794Rg1 == null) {
                c1794Rg1 = C1794Rg0.S;
            }
            C1794Rg0 c1794Rg2 = new C1794Rg0(AbstractC9316yf3.i(ZF2.k(f, c1794Rg0.O, c1794Rg1.O), 1, 1000));
            C1378Ng0 c1378Ng0 = (C1378Ng0) AbstractC7459rj2.b(c7192qj2.d, c7192qj3.d, f);
            C1482Og0 c1482Og0 = (C1482Og0) AbstractC7459rj2.b(c7192qj2.e, c7192qj3.e, f);
            String str = (String) AbstractC7459rj2.b(c7192qj2.g, c7192qj3.g, f);
            long jC2 = AbstractC7459rj2.c(f, c7192qj2.h, c7192qj3.h);
            C5873lp c5873lp = c7192qj2.i;
            float f2 = c5873lp != null ? c5873lp.a : 0.0f;
            C5873lp c5873lp2 = c7192qj3.i;
            float fJ2 = ZF2.j(f2, c5873lp2 != null ? c5873lp2.a : 0.0f, f);
            C7846tA2 c7846tA2 = C7846tA2.c;
            C7846tA2 c7846tA3 = c7192qj2.j;
            if (c7846tA3 == null) {
                c7846tA3 = c7846tA2;
            }
            C7846tA2 c7846tA4 = c7192qj3.j;
            if (c7846tA4 != null) {
                c7846tA2 = c7846tA4;
            }
            C7846tA2 c7846tA5 = new C7846tA2(ZF2.j(c7846tA3.a, c7846tA2.a, f), ZF2.j(c7846tA3.b, c7846tA2.b, f));
            C9516zQ0 c9516zQ0 = (C9516zQ0) AbstractC7459rj2.b(c7192qj2.k, c7192qj3.k, f);
            long jL2 = Qh3.l(f, c7192qj2.l, c7192qj3.l);
            C0521Ez2 c0521Ez2 = (C0521Ez2) AbstractC7459rj2.b(c7192qj2.m, c7192qj3.m, f);
            B92 b92 = c7192qj2.n;
            if (b92 == null) {
                b92 = new B92();
            }
            B92 b93 = c7192qj3.n;
            if (b93 == null) {
                b93 = new B92();
            }
            B92 b94 = new B92(ZF2.j(b92.c, b93.c, f), Qh3.l(f, b92.a, b93.a), R73.i(f, b92.b, b93.b));
            C6794pF1 c6794pF2 = c7192qj2.o;
            if (c6794pF2 == null && c7192qj3.o == null) {
                c6794pF1 = null;
            } else {
                if (c6794pF2 == null) {
                    c6794pF2 = C6794pF1.a;
                }
                c6794pF1 = c6794pF2;
            }
            C7192qj2 c7192qj4 = new C7192qj2(interfaceC7578sA5, jC, c1794Rg2, c1378Ng0, c1482Og0, abstractC7442rg0, str, jC2, new C5873lp(fJ2), c7846tA5, c9516zQ0, jL2, c0521Ez2, b94, c6794pF1, (AbstractC3525d30) AbstractC7459rj2.b(c7192qj2.p, c7192qj3.p, f));
            int i = AbstractC7786sy1.b;
            C7518ry1 c7518ry1 = za2.b;
            C9131xz2 c9131xz2 = new C9131xz2(c7518ry1.a);
            C7518ry1 c7518ry2 = za3.b;
            int i2 = ((C9131xz2) AbstractC7459rj2.b(c9131xz2, new C9131xz2(c7518ry2.a), f)).a;
            int i3 = ((C0833Hz2) AbstractC7459rj2.b(new C0833Hz2(c7518ry1.b), new C0833Hz2(c7518ry2.b), f)).a;
            long jC3 = AbstractC7459rj2.c(f, c7518ry1.c, c7518ry2.c);
            C8114uA2 c8114uA2 = c7518ry1.d;
            if (c8114uA2 == null) {
                c8114uA2 = C8114uA2.c;
            }
            C8114uA2 c8114uA3 = c7518ry2.d;
            if (c8114uA3 == null) {
                c8114uA3 = C8114uA2.c;
            }
            C8114uA2 c8114uA4 = new C8114uA2(AbstractC7459rj2.c(f, c8114uA2.a, c8114uA3.a), AbstractC7459rj2.c(f, c8114uA2.b, c8114uA3.b));
            C5454kF1 c5454kF2 = c7518ry1.e;
            C5454kF1 c5454kF3 = c7518ry2.e;
            if (c5454kF2 == null && c5454kF3 == null) {
                c5454kF1 = null;
            } else {
                C5454kF1 c5454kF4 = C5454kF1.c;
                if (c5454kF2 == null) {
                    c5454kF2 = c5454kF4;
                }
                if (c5454kF3 == null) {
                    c5454kF3 = c5454kF4;
                }
                boolean z2 = c5454kF2.a;
                boolean z3 = c5454kF3.a;
                if (z2 != z3) {
                    c5454kF2 = new C5454kF1(((E50) AbstractC7459rj2.b(new E50(c5454kF2.b), new E50(c5454kF3.b), f)).a, ((Boolean) AbstractC7459rj2.b(Boolean.valueOf(z2), Boolean.valueOf(z3), f)).booleanValue());
                }
                c5454kF1 = c5454kF2;
            }
            ZA2 za4 = new ZA2(c7192qj4, new C7518ry1(i2, i3, jC3, c8114uA4, c5454kF1, (BN0) AbstractC7459rj2.b(c7518ry1.f, c7518ry2.f, f), ((C9236yN0) AbstractC7459rj2.b(new C9236yN0(c7518ry1.g), new C9236yN0(c7518ry2.g), f)).a, ((C1958Sv0) AbstractC7459rj2.b(new C1958Sv0(c7518ry1.h), new C1958Sv0(c7518ry2.h), f)).a, (OA2) AbstractC7459rj2.b(c7518ry1.i, c7518ry2.i, f)));
            if (this.U) {
                za4 = ZA2.b(za4, ((C8427vM) this.V.getValue()).a, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
            }
            AbstractC2184Uz2.b(((C8427vM) this.S.getValue()).a, za4, this.T, c7639sQ, 0);
        }
        return UG2.a;
    }
}

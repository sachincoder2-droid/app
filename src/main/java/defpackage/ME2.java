package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ME2 implements InterfaceC2232Vl2 {
    public final UF2 O;
    public final C9126xy1 P;
    public final C9126xy1 Q;
    public final C9126xy1 R;
    public final C9126xy1 S;
    public final C8054ty1 T;
    public boolean U;
    public final C9126xy1 V;
    public AbstractC0430Ed W;
    public final C8590vy1 X;
    public boolean Y;
    public final C0149Bk2 Z;
    public final /* synthetic */ OE2 a0;

    public ME2(OE2 oe2, Object obj, AbstractC0430Ed abstractC0430Ed, UF2 uf2) {
        this.a0 = oe2;
        this.O = uf2;
        H53 h53 = H53.Y;
        C9126xy1 c9126xy1H = T03.h(obj, h53);
        this.P = c9126xy1H;
        Object objK = null;
        C9126xy1 c9126xy1H2 = T03.h(Ea3.f(0.0f, 0.0f, null, 7), h53);
        this.Q = c9126xy1H2;
        this.R = T03.h(new C1856Rv2((InterfaceC1262Md0) c9126xy1H2.getValue(), uf2, obj, c9126xy1H.getValue(), abstractC0430Ed), h53);
        this.S = T03.h(Boolean.TRUE, h53);
        this.T = Xe3.c(-1.0f);
        this.V = T03.h(obj, h53);
        this.W = abstractC0430Ed;
        this.X = S03.e(c().c());
        Float f = (Float) AbstractC8430vM2.a.get(uf2);
        if (f != null) {
            float fFloatValue = f.floatValue();
            AbstractC0430Ed abstractC0430Ed2 = (AbstractC0430Ed) uf2.a.k(obj);
            int iB = abstractC0430Ed2.b();
            for (int i = 0; i < iB; i++) {
                abstractC0430Ed2.e(fFloatValue, i);
            }
            objK = this.O.b.k(abstractC0430Ed2);
        }
        this.Z = Ea3.f(0.0f, 0.0f, objK, 3);
    }

    public final C1856Rv2 c() {
        return (C1856Rv2) this.R.getValue();
    }

    public final void d() {
        if (this.T.h() == -1.0f) {
            this.Y = true;
            boolean zB = AbstractC2894ag3.b(c().c, c().d);
            C9126xy1 c9126xy1 = this.V;
            if (zB) {
                c9126xy1.setValue(c().c);
            } else {
                c9126xy1.setValue(c().b(0L));
                this.W = c().f(0L);
            }
        }
    }

    public final void e(Object obj, boolean z) {
        C9126xy1 c9126xy1 = this.P;
        boolean zB = AbstractC2894ag3.b(null, c9126xy1.getValue());
        C8590vy1 c8590vy1 = this.X;
        C9126xy1 c9126xy2 = this.R;
        if (zB) {
            c9126xy2.setValue(new C1856Rv2(this.Z, this.O, obj, obj, this.W.c()));
            this.U = true;
            c8590vy1.i(c().c());
            return;
        }
        C9126xy1 c9126xy3 = this.Q;
        InterfaceC1262Md0 interfaceC1262Md0 = (!z || this.Y || (((InterfaceC1262Md0) c9126xy3.getValue()) instanceof C0149Bk2)) ? (InterfaceC1262Md0) c9126xy3.getValue() : this.Z;
        OE2 oe2 = this.a0;
        long jMax = 0;
        c9126xy2.setValue(new C1856Rv2(oe2.e() <= 0 ? interfaceC1262Md0 : new C1193Ll2(interfaceC1262Md0, oe2.e()), this.O, obj, c9126xy1.getValue(), this.W));
        c8590vy1.i(c().c());
        this.U = false;
        Boolean bool = Boolean.TRUE;
        C9126xy1 c9126xy4 = oe2.h;
        c9126xy4.setValue(bool);
        if (oe2.g()) {
            C2628Zg2 c2628Zg2 = oe2.i;
            int size = c2628Zg2.size();
            for (int i = 0; i < size; i++) {
                ME2 me2 = (ME2) c2628Zg2.get(i);
                jMax = Math.max(jMax, me2.X.h());
                me2.d();
            }
            c9126xy4.setValue(Boolean.FALSE);
        }
    }

    public final void f(Object obj, Object obj2, InterfaceC1262Md0 interfaceC1262Md0) {
        this.P.setValue(obj2);
        this.Q.setValue(interfaceC1262Md0);
        if (AbstractC2894ag3.b(c().d, obj) && AbstractC2894ag3.b(c().c, obj2)) {
            return;
        }
        e(obj, false);
    }

    public final void g(Object obj, InterfaceC1262Md0 interfaceC1262Md0) {
        if (this.U && AbstractC2894ag3.b(obj, null)) {
            return;
        }
        C9126xy1 c9126xy1 = this.P;
        boolean zB = AbstractC2894ag3.b(c9126xy1.getValue(), obj);
        C8054ty1 c8054ty1 = this.T;
        if (zB && c8054ty1.h() == -1.0f) {
            return;
        }
        c9126xy1.setValue(obj);
        this.Q.setValue(interfaceC1262Md0);
        float fH = c8054ty1.h();
        C9126xy1 c9126xy2 = this.V;
        Object value = fH == -3.0f ? obj : c9126xy2.getValue();
        C9126xy1 c9126xy3 = this.S;
        e(value, !((Boolean) c9126xy3.getValue()).booleanValue());
        c9126xy3.setValue(Boolean.valueOf(c8054ty1.h() == -3.0f));
        if (c8054ty1.h() >= 0.0f) {
            c9126xy2.setValue(c().b((long) (c8054ty1.h() * c().c())));
        } else if (c8054ty1.h() == -3.0f) {
            c9126xy2.setValue(obj);
        }
        this.U = false;
        c8054ty1.i(-1.0f);
    }

    @Override // defpackage.InterfaceC2232Vl2
    public final Object getValue() {
        return this.V.getValue();
    }

    public final String toString() {
        return "current value: " + this.V.getValue() + ", target: " + this.P.getValue() + ", spec: " + ((InterfaceC1262Md0) this.Q.getValue());
    }
}

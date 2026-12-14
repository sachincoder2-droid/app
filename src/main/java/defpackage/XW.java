package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class XW implements InterfaceC8230ud {
    public final C5410k52 a;
    public final UF2 b;
    public final Object c;
    public final AbstractC0430Ed d;
    public final AbstractC0430Ed e;
    public final AbstractC0430Ed f;
    public final Object g;
    public final long h;

    public XW(YW yw, UF2 uf2, Object obj, AbstractC0430Ed abstractC0430Ed) {
        C2659Zo1 c2659Zo1 = yw.a;
        C5410k52 c5410k52 = new C5410k52();
        c5410k52.O = c2659Zo1;
        c2659Zo1.getClass();
        this.a = c5410k52;
        this.b = uf2;
        this.c = obj;
        AbstractC0430Ed abstractC0430Ed2 = (AbstractC0430Ed) uf2.a.k(obj);
        this.d = abstractC0430Ed2;
        this.e = Ma3.l(abstractC0430Ed);
        if (((AbstractC0430Ed) c5410k52.R) == null) {
            c5410k52.R = abstractC0430Ed2.c();
        }
        AbstractC0430Ed abstractC0430Ed3 = (AbstractC0430Ed) c5410k52.R;
        int i = 0;
        for (int iB = (abstractC0430Ed3 == null ? null : abstractC0430Ed3).b(); i < iB; iB = iB) {
            AbstractC0430Ed abstractC0430Ed4 = (AbstractC0430Ed) c5410k52.R;
            if (abstractC0430Ed4 == null) {
                abstractC0430Ed4 = null;
            }
            float fA = abstractC0430Ed2.a(i);
            float fA2 = abstractC0430Ed.a(i);
            C6361ne0 c6361ne0 = (C6361ne0) ((C2659Zo1) c5410k52.O).P;
            double dB = c6361ne0.b(fA2);
            int i2 = i;
            double d = AbstractC6629oe0.a;
            abstractC0430Ed4.e((Math.signum(fA2) * ((float) (Math.exp((d / (d - 1.0d)) * dB) * ((double) (c6361ne0.a * c6361ne0.b))))) + fA, i2);
            i = i2 + 1;
        }
        AbstractC0430Ed abstractC0430Ed5 = (AbstractC0430Ed) c5410k52.R;
        this.g = uf2.b.k(abstractC0430Ed5 == null ? null : abstractC0430Ed5);
        C5410k52 c5410k53 = this.a;
        AbstractC0430Ed abstractC0430Ed6 = this.d;
        if (((AbstractC0430Ed) c5410k53.Q) == null) {
            c5410k53.Q = abstractC0430Ed6.c();
        }
        AbstractC0430Ed abstractC0430Ed7 = (AbstractC0430Ed) c5410k53.Q;
        int iB2 = (abstractC0430Ed7 == null ? null : abstractC0430Ed7).b();
        long jMax = 0;
        for (int i3 = 0; i3 < iB2; i3++) {
            abstractC0430Ed6.getClass();
            jMax = Math.max(jMax, ((long) (Math.exp(((C6361ne0) ((C2659Zo1) c5410k53.O).P).b(abstractC0430Ed.a(i3)) / (((double) AbstractC6629oe0.a) - 1.0d)) * 1000.0d)) * 1000000);
        }
        this.h = jMax;
        AbstractC0430Ed abstractC0430EdL = Ma3.l(this.a.k(jMax, this.d, abstractC0430Ed));
        this.f = abstractC0430EdL;
        int iB3 = abstractC0430EdL.b();
        for (int i4 = 0; i4 < iB3; i4++) {
            AbstractC0430Ed abstractC0430Ed8 = this.f;
            float fA3 = abstractC0430Ed8.a(i4);
            this.a.getClass();
            this.a.getClass();
            abstractC0430Ed8.e(AbstractC9316yf3.h(fA3, -0.0f, 0.0f), i4);
        }
    }

    @Override // defpackage.InterfaceC8230ud
    public final boolean a() {
        return false;
    }

    @Override // defpackage.InterfaceC8230ud
    public final Object b(long j) {
        if (g(j)) {
            return this.g;
        }
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.b.b;
        C5410k52 c5410k52 = this.a;
        AbstractC0430Ed abstractC0430Ed = (AbstractC0430Ed) c5410k52.P;
        AbstractC0430Ed abstractC0430Ed2 = this.d;
        if (abstractC0430Ed == null) {
            c5410k52.P = abstractC0430Ed2.c();
        }
        AbstractC0430Ed abstractC0430Ed3 = (AbstractC0430Ed) c5410k52.P;
        if (abstractC0430Ed3 == null) {
            abstractC0430Ed3 = null;
        }
        int iB = abstractC0430Ed3.b();
        int i = 0;
        while (i < iB) {
            AbstractC0430Ed abstractC0430Ed4 = (AbstractC0430Ed) c5410k52.P;
            if (abstractC0430Ed4 == null) {
                abstractC0430Ed4 = null;
            }
            float fA = abstractC0430Ed2.a(i);
            long j2 = j / 1000000;
            C6093me0 c6093me0A = ((C6361ne0) ((C2659Zo1) c5410k52.O).P).a(this.e.a(i));
            int i2 = i;
            long j3 = c6093me0A.c;
            abstractC0430Ed4.e((Math.signum(c6093me0A.a) * c6093me0A.b * AbstractC4739hb.a(j3 > 0 ? j2 / j3 : 1.0f).a) + fA, i2);
            i = i2 + 1;
        }
        AbstractC0430Ed abstractC0430Ed5 = (AbstractC0430Ed) c5410k52.P;
        return interfaceC0139Bi0.k(abstractC0430Ed5 == null ? null : abstractC0430Ed5);
    }

    @Override // defpackage.InterfaceC8230ud
    public final long c() {
        return this.h;
    }

    @Override // defpackage.InterfaceC8230ud
    public final UF2 d() {
        return this.b;
    }

    @Override // defpackage.InterfaceC8230ud
    public final Object e() {
        return this.g;
    }

    @Override // defpackage.InterfaceC8230ud
    public final AbstractC0430Ed f(long j) {
        if (g(j)) {
            return this.f;
        }
        return this.a.k(j, this.d, this.e);
    }
}

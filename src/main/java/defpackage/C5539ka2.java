package defpackage;

/* JADX INFO: renamed from: ka2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5539ka2 implements InterfaceC1611Pm1 {
    public final /* synthetic */ C6343na2 O;
    public final /* synthetic */ InterfaceC0139Bi0 P;
    public final /* synthetic */ EnumC1855Rv1 Q;

    public C5539ka2(C6343na2 c6343na2, InterfaceC0139Bi0 interfaceC0139Bi0) {
        EnumC1855Rv1 enumC1855Rv1 = EnumC1855Rv1.O;
        this.O = c6343na2;
        this.P = interfaceC0139Bi0;
        this.Q = enumC1855Rv1;
    }

    @Override // defpackage.InterfaceC1611Pm1
    public final Object R(long j, long j2, InterfaceC4174fU interfaceC4174fU) {
        this.P.k(new Float(this.Q == EnumC1855Rv1.P ? C5475kK2.b(j2) : C5475kK2.c(j2)));
        return new C5475kK2(j2);
    }

    @Override // defpackage.InterfaceC1611Pm1
    public final long S(int i, long j, long j2) {
        if (i != 1) {
            return 0L;
        }
        C9274yW2 c9274yW2 = this.O.c;
        EnumC1855Rv1 enumC1855Rv1 = EnumC1855Rv1.P;
        EnumC1855Rv1 enumC1855Rv2 = this.Q;
        float fR = c9274yW2.r(enumC1855Rv2 == enumC1855Rv1 ? C1935Sp1.e(j2) : C1935Sp1.f(j2));
        C8054ty1 c8054ty1 = (C8054ty1) c9274yW2.j;
        float fH = Float.isNaN(c8054ty1.h()) ? 0.0f : c8054ty1.h();
        c8054ty1.i(fR);
        float f = fR - fH;
        return R73.a(enumC1855Rv2 == enumC1855Rv1 ? f : 0.0f, enumC1855Rv2 == EnumC1855Rv1.O ? f : 0.0f);
    }

    @Override // defpackage.InterfaceC1611Pm1
    public final Object a0(long j, InterfaceC4174fU interfaceC4174fU) {
        float fB = this.Q == EnumC1855Rv1.P ? C5475kK2.b(j) : C5475kK2.c(j);
        C6343na2 c6343na2 = this.O;
        float fS = c6343na2.c.s();
        float fC = c6343na2.c.f().c();
        if (fB >= 0.0f || fS <= fC) {
            j = 0;
        } else {
            this.P.k(new Float(fB));
        }
        return new C5475kK2(j);
    }

    @Override // defpackage.InterfaceC1611Pm1
    public final long s0(int i, long j) {
        EnumC1855Rv1 enumC1855Rv1 = EnumC1855Rv1.P;
        EnumC1855Rv1 enumC1855Rv2 = this.Q;
        float fE = enumC1855Rv2 == enumC1855Rv1 ? C1935Sp1.e(j) : C1935Sp1.f(j);
        if (fE >= 0.0f || i != 1) {
            return 0L;
        }
        C9274yW2 c9274yW2 = this.O.c;
        float fR = c9274yW2.r(fE);
        C8054ty1 c8054ty1 = (C8054ty1) c9274yW2.j;
        float fH = Float.isNaN(c8054ty1.h()) ? 0.0f : c8054ty1.h();
        c8054ty1.i(fR);
        float f = fR - fH;
        return R73.a(enumC1855Rv2 == enumC1855Rv1 ? f : 0.0f, enumC1855Rv2 == EnumC1855Rv1.O ? f : 0.0f);
    }
}

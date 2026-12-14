package defpackage;

/* JADX INFO: renamed from: f72, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4082f72 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ FC0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4082f72(FC0 fc0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = fc0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C4082f72 c4082f72 = (C4082f72) r((InterfaceC4174fU) obj2, (C3179bk1) obj);
        UG2 ug2 = UG2.a;
        c4082f72.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4082f72 c4082f72 = new C4082f72(this.T, interfaceC4174fU);
        c4082f72.S = obj;
        return c4082f72;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3179bk1 c3179bk1 = (C3179bk1) this.S;
        C3809e62 c3809e62 = S72.g;
        Boolean bool = (Boolean) c3179bk1.c(S72.u);
        boolean z = false;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Long l = (Long) c3179bk1.c(S72.w);
        long jLongValue = l != null ? l.longValue() : 0L;
        Integer num = (Integer) c3179bk1.c(S72.t);
        int iIntValue = num != null ? num.intValue() : 0;
        c3809e62.getClass();
        boolean z2 = (zBooleanValue || iIntValue > 0) && jLongValue > 0;
        C3066bK1 c3066bK1 = S72.s;
        FC0 fc0 = this.T;
        fc0.getClass();
        c3179bk1.e(c3066bK1, Boolean.valueOf(fc0 != FC0.O));
        C3066bK1 c3066bK2 = S72.y;
        if (fc0 == FC0.Q && z2) {
            z = true;
        }
        c3179bk1.e(c3066bK2, Boolean.valueOf(z));
        return UG2.a;
    }
}

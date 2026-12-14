package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class B62 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C5230jQ1 T;
    public final /* synthetic */ long U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B62(C5230jQ1 c5230jQ1, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5230jQ1;
        this.U = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        B62 b62 = (B62) r((InterfaceC4174fU) obj2, (C3179bk1) obj);
        UG2 ug2 = UG2.a;
        b62.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        B62 b62 = new B62(this.T, this.U, interfaceC4174fU);
        b62.S = obj;
        return b62;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3179bk1 c3179bk1 = (C3179bk1) this.S;
        C3066bK1 c3066bK1 = S72.C0;
        Long l = (Long) c3179bk1.c(c3066bK1);
        long jLongValue = l != null ? l.longValue() : -1L;
        C3066bK1 c3066bK2 = S72.B0;
        Integer num = (Integer) c3179bk1.c(c3066bK2);
        int iIntValue = num != null ? num.intValue() : 0;
        long j = this.U;
        int i = 1;
        if (jLongValue == j) {
            if (iIntValue < 1) {
                iIntValue = 1;
            }
            i = iIntValue;
        } else if (jLongValue == j - 1) {
            i = 1 + iIntValue;
        }
        this.T.O = i;
        c3179bk1.e(c3066bK2, new Integer(i));
        c3179bk1.e(c3066bK1, new Long(j));
        return UG2.a;
    }
}

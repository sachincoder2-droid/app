package defpackage;

/* JADX INFO: renamed from: vR1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8449vR1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ NR1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8449vR1(NR1 nr1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = nr1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C8449vR1 c8449vR1 = (C8449vR1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c8449vR1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8449vR1(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        if (this.S.B instanceof C1233Lw) {
            this.S.d(C3759dw.h);
        }
        return UG2.a;
    }
}

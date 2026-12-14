package defpackage;

/* JADX INFO: renamed from: ms1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6155ms1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C7762ss1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6155ms1(C7762ss1 c7762ss1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c7762ss1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6155ms1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6155ms1 c6155ms1 = new C6155ms1(this.T, interfaceC4174fU);
        c6155ms1.S = obj;
        return c6155ms1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        S60 s60;
        Gg3.i(obj);
        C7762ss1 c7762ss1 = this.T;
        Object objA = c7762ss1.Q.a();
        C9658zx1 c9658zx1 = objA instanceof C9658zx1 ? (C9658zx1) objA : null;
        UG2 ug2 = UG2.a;
        if (c9658zx1 != null && (s60 = c9658zx1.a) != null) {
            try {
                ((C7345rJ1) c7762ss1.P).e(s60, c7762ss1.W);
            } catch (Throwable unused) {
            }
        }
        return ug2;
    }
}

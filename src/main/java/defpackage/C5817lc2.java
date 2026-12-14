package defpackage;

/* JADX INFO: renamed from: lc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5817lc2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C6085mc2 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5817lc2(C6085mc2 c6085mc2, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c6085mc2;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5817lc2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5817lc2(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C6085mc2 c6085mc2 = this.S;
        C5281jc2 c5281jc2 = c6085mc2.b;
        String str = this.T;
        C2608Zb2 c2608Zb2E = c5281jc2.e(str);
        if (c2608Zb2E != null) {
            return c2608Zb2E;
        }
        c6085mc2.b.getClass();
        return C5281jc2.d(str);
    }
}

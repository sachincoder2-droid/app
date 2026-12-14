package defpackage;

/* JADX INFO: renamed from: By0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0203By0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5646kz0 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ AbstractC5370jx0 U;
    public final /* synthetic */ C7246qx0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0203By0(C5646kz0 c5646kz0, String str, C5102ix0 c5102ix0, C7246qx0 c7246qx0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5646kz0;
        this.T = str;
        this.U = c5102ix0;
        this.V = c7246qx0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0203By0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0203By0(this.S, this.T, (C5102ix0) this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return C7191qj1.O(this.S.a, this.T, ((C5102ix0) this.U).a, this.V);
    }
}

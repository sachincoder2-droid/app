package defpackage;

/* JADX INFO: renamed from: Fv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0606Fv extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C8516vg2 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0606Fv(InterfaceC4174fU interfaceC4174fU, C8516vg2 c8516vg2, String str) {
        super(2, interfaceC4174fU);
        this.S = c8516vg2;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0606Fv) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0606Fv(interfaceC4174fU, this.S, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return AbstractC6652oi3.l(this.S.b, this.T);
    }
}

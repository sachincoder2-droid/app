package defpackage;

/* JADX INFO: renamed from: az0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2970az0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5646kz0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2970az0(C5646kz0 c5646kz0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5646kz0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2970az0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2970az0(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return C5646kz0.e(this.S);
    }
}

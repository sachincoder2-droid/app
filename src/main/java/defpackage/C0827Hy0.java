package defpackage;

/* JADX INFO: renamed from: Hy0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0827Hy0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C7082qK1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0827Hy0(C7082qK1 c7082qK1, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c7082qK1;
        this.T = str;
        this.U = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0827Hy0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0827Hy0(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C0432Ed1 c0432Ed1 = C8648wA0.a;
        return C8648wA0.g(this.S.a, this.T, this.U, true);
    }
}

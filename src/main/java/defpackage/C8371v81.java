package defpackage;

/* JADX INFO: renamed from: v81, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8371v81 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ boolean S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8371v81(boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8371v81) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8371v81(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C0432Ed1 c0432Ed1 = C8648wA0.a;
        return C8648wA0.p(1, this.S ? 600000L : 0L);
    }
}

package defpackage;

import java.util.List;

/* JADX INFO: renamed from: lV0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5785lV0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C8454vS2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5785lV0(C8454vS2 c8454vS2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c8454vS2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5785lV0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5785lV0(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        List list = AbstractC0491Es0.a;
        C8454vS2 c8454vS2 = this.S;
        return AbstractC0491Es0.c(c8454vS2.a, c8454vS2.b.b);
    }
}

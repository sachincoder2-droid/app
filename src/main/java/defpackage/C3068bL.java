package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: bL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3068bL extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ ML S;
    public final /* synthetic */ C3064bK T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3068bL(ML ml, C3064bK c3064bK, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = ml;
        this.T = c3064bK;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3068bL) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3068bL(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        Set set = AbstractC6888pc1.a;
        return AbstractC6888pc1.a(this.S.e.s(this.T.a));
    }
}

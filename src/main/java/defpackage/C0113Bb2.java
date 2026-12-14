package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: Bb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0113Bb2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C4410gM S;
    public final /* synthetic */ C3064bK T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0113Bb2(C4410gM c4410gM, C3064bK c3064bK, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c4410gM;
        this.T = c3064bK;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0113Bb2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0113Bb2(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        Set set = AbstractC6888pc1.a;
        return AbstractC6888pc1.a(this.S.s(this.T.a));
    }
}

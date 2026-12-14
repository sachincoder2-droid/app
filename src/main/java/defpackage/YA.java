package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class YA extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C8387vC S;
    public final /* synthetic */ C6879pa2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YA(C8387vC c8387vC, C6879pa2 c6879pa2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c8387vC;
        this.T = c6879pa2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((YA) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new YA(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        List list = C4906iC.a;
        return C4906iC.a(this.S, C4098fB.k.b, this.T, true);
    }
}

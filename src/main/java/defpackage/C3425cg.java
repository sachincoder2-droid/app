package defpackage;

import java.util.List;

/* JADX INFO: renamed from: cg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3425cg extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C6102mg S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3425cg(C6102mg c6102mg, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c6102mg;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3425cg) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3425cg(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        List list;
        Gg3.i(obj);
        C6102mg c6102mg = this.S;
        synchronized (c6102mg.c) {
            c6102mg.e();
            list = System.currentTimeMillis() - c6102mg.g >= 86400000 ? null : c6102mg.e;
        }
        return list == null ? C6102mg.a(this.S) : list;
    }
}

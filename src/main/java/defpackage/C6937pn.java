package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: pn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6937pn extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6937pn(String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6937pn) r((InterfaceC4174fU) obj2, (Set) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6937pn c6937pn = new C6937pn(this.T, interfaceC4174fU);
        c6937pn.S = obj;
        return c6937pn;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return Boolean.valueOf(!((Set) this.S).contains(this.T));
    }
}

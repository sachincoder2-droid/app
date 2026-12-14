package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Ub1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2087Ub1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C2191Vb1 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2087Ub1(C2191Vb1 c2191Vb1, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c2191Vb1;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C2087Ub1 c2087Ub1 = (C2087Ub1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c2087Ub1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2087Ub1(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C4506gi c4506gi = C4506gi.a;
        Context context = this.S.a;
        EnumC7691sc1.S.getClass();
        EnumC7691sc1 enumC7691sc1N = UF0.n(this.T);
        C4506gi.d.setValue(enumC7691sc1N);
        C4506gi.f(context, "text_scale", enumC7691sc1N.O);
        return UG2.a;
    }
}

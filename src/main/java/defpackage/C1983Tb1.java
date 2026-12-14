package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: renamed from: Tb1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1983Tb1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C2191Vb1 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1983Tb1(C2191Vb1 c2191Vb1, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c2191Vb1;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C1983Tb1 c1983Tb1 = (C1983Tb1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c1983Tb1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1983Tb1(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C4506gi c4506gi = C4506gi.a;
        Context context = this.S.a;
        List list = AbstractC8227uc1.a;
        F91 f91A = AbstractC8227uc1.a(this.T);
        C4506gi.b.setValue(f91A);
        C4506gi.f(context, "palette", f91A.a);
        return UG2.a;
    }
}

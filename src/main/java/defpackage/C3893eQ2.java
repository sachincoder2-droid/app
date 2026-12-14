package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: eQ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3893eQ2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ EnumC4161fQ2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3893eQ2(Context context, EnumC4161fQ2 enumC4161fQ2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = enumC4161fQ2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C3893eQ2 c3893eQ2 = (C3893eQ2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c3893eQ2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3893eQ2(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3626dQ2 c3626dQ2 = C3626dQ2.a;
        long jG = C3626dQ2.g();
        C4696hQ1 c4696hQ1 = new C4696hQ1();
        c3626dQ2.h(this.S, false, new C1561Pa(c4696hQ1, jG, 3));
        if (c4696hQ1.O) {
            File file = AbstractC3806e6.a;
            AbstractC0094Ax.z(new StringBuilder("WAKE health hint shown cause="), this.T.O, " via=card");
        }
        return UG2.a;
    }
}

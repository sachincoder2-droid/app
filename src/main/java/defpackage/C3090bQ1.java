package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: bQ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3090bQ1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3090bQ1(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C3090bQ1 c3090bQ1 = (C3090bQ1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c3090bQ1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3090bQ1(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C4428gQ1 c4428gQ1 = C4428gQ1.a;
        Context context = this.S;
        if (C4428gQ1.d(context) || C4428gQ1.c(context)) {
            c4428gQ1.h(context);
        }
        return UG2.a;
    }
}

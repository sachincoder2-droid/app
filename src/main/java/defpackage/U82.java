package defpackage;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class U82 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ HashMap S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U82(HashMap map, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = map;
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        U82 u82 = (U82) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        u82.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new U82(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C4506gi.a.a();
        Context context = this.T;
        String strH = AbstractC8765wc3.h(context, C4506gi.c().d, new Object[0]);
        HashMap map = this.S;
        map.put("theme.colours", strH);
        map.put("theme.text", AbstractC8765wc3.h(context, C4506gi.e().R, new Object[0]));
        return UG2.a;
    }
}

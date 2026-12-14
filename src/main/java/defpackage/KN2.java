package defpackage;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class KN2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KN2(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        KN2 kn2 = (KN2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        kn2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new KN2(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C2238Vn0 c2238Vn0 = C2238Vn0.a;
        C2544Yl2 c2544Yl2 = C2238Vn0.d;
        LinkedHashMap linkedHashMap = new LinkedHashMap((Map) c2544Yl2.getValue());
        for (C1185Lj2 c1185Lj2 : C0561Fj2.k) {
            AbstractC1718Qn0 abstractC1718Qn0 = (AbstractC1718Qn0) linkedHashMap.get(c1185Lj2.a());
            if (!(abstractC1718Qn0 instanceof C1302Mn0) && !(abstractC1718Qn0 instanceof C1406Nn0)) {
                linkedHashMap.put(c1185Lj2.a(), C2238Vn0.h(this.S, c1185Lj2.a()));
            }
        }
        c2544Yl2.j(null, linkedHashMap);
        return UG2.a;
    }
}

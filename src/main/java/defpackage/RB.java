package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class RB extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Map S;
    public final /* synthetic */ C2628Zg2 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ C3834eC V;
    public final /* synthetic */ InterfaceC2232Vl2 W;
    public final /* synthetic */ C8322uy1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RB(Map map, C2628Zg2 c2628Zg2, String str, C3834eC c3834eC, InterfaceC6123mk1 interfaceC6123mk1, C8322uy1 c8322uy1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = map;
        this.T = c2628Zg2;
        this.U = str;
        this.V = c3834eC;
        this.W = interfaceC6123mk1;
        this.X = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        RB rb = (RB) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        rb.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new RB(this.S, this.T, this.U, this.V, (InterfaceC6123mk1) this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C2628Zg2 c2628Zg2;
        Gg3.i(obj);
        InterfaceC2232Vl2 interfaceC2232Vl2 = this.W;
        int size = ((List) interfaceC2232Vl2.getValue()).size();
        C8322uy1 c8322uy1 = this.X;
        if (size < c8322uy1.h()) {
            c8322uy1.i(0);
        }
        Iterator it = AbstractC6552oM.D((List) interfaceC2232Vl2.getValue(), c8322uy1.h()).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            c2628Zg2 = this.T;
            if (!zHasNext) {
                break;
            }
            C7130qW1 c7130qW1 = (C7130qW1) it.next();
            String strT = AbstractC6086mc3.t(c7130qW1, this.S);
            if (strT != null) {
                int iH = c8322uy1.h() + c2628Zg2.size() + 1;
                Integer num = this.V.c;
                c2628Zg2.add(new C0390Dt(iH, System.currentTimeMillis(), strT, AbstractC6086mc3.s(c7130qW1, this.U, num != null ? num.toString() : null)));
            }
        }
        c8322uy1.i(((List) interfaceC2232Vl2.getValue()).size());
        while (c2628Zg2.size() > 4) {
            c2628Zg2.remove(0);
        }
        return UG2.a;
    }
}

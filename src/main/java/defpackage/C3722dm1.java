package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: dm1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3722dm1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ OE2 S;
    public final /* synthetic */ Map T;
    public final /* synthetic */ InterfaceC2232Vl2 U;
    public final /* synthetic */ ZP V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3722dm1(OE2 oe2, Map map, InterfaceC2232Vl2 interfaceC2232Vl2, ZP zp, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = oe2;
        this.T = map;
        this.U = interfaceC2232Vl2;
        this.V = zp;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C3722dm1 c3722dm1 = (C3722dm1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c3722dm1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3722dm1(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        OE2 oe2 = this.S;
        Object objC = oe2.c();
        C9126xy1 c9126xy1 = oe2.d;
        if (AbstractC2894ag3.b(objC, c9126xy1.getValue())) {
            Iterator it = ((List) this.U.getValue()).iterator();
            while (it.hasNext()) {
                this.V.b().b((C1192Ll1) it.next());
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map map = this.T;
            for (Map.Entry entry : map.entrySet()) {
                if (!AbstractC2894ag3.b(entry.getKey(), ((C1192Ll1) c9126xy1.getValue()).T)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it2 = linkedHashMap.entrySet().iterator();
            while (it2.hasNext()) {
                map.remove(((Map.Entry) it2.next()).getKey());
            }
        }
        return UG2.a;
    }
}

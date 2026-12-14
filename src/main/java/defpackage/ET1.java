package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ET1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ IT1 S;
    public final /* synthetic */ C9529zT1 T;
    public final /* synthetic */ Map U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ET1(IT1 it1, C9529zT1 c9529zT1, Map map, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = it1;
        this.T = c9529zT1;
        this.U = map;
        this.V = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ET1 et1 = (ET1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        et1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new ET1(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C9261yT1 c9261yT1 = this.S.a;
        String str = this.T.a;
        Map map = this.U;
        String str2 = this.V;
        synchronized (c9261yT1.b) {
            c9261yT1.e();
            Iterator it = c9261yT1.d.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (AbstractC2894ag3.b(((C9529zT1) it.next()).a, str)) {
                    break;
                }
                i++;
            }
            int i2 = i;
            if (i2 >= 0) {
                C9529zT1 c9529zT1 = (C9529zT1) c9261yT1.d.get(i2);
                ArrayList arrayList = c9261yT1.d;
                Map map2 = c9529zT1.f;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (!AbstractC8011tn2.o((String) entry.getValue())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(map2);
                linkedHashMap2.putAll(linkedHashMap);
                arrayList.set(i2, C9529zT1.a(c9529zT1, null, null, null, null, linkedHashMap2, System.currentTimeMillis(), str2, 31));
                c9261yT1.f();
            }
        }
        return UG2.a;
    }
}

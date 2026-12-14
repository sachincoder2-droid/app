package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class HG1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5730lH1 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HG1(C5730lH1 c5730lH1, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5730lH1;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((HG1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new HG1(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Long l;
        Gg3.i(obj);
        C5730lH1 c5730lH1 = this.S;
        Map map = ((C5998mH1) c5730lH1.d.getValue()).e;
        String str = this.T;
        F00 f00 = (F00) map.get(str);
        UG2 ug2 = UG2.a;
        if (f00 == null) {
            return ug2;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : f00.b) {
            if (!((E00) obj2).b) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            l = new Long(((E00) it.next()).e);
            while (it.hasNext()) {
                Long l2 = new Long(((E00) it.next()).e);
                if (l.compareTo(l2) < 0) {
                    l = l2;
                }
            }
        } else {
            l = null;
        }
        long jLongValue = l != null ? l.longValue() : 0L;
        c5730lH1.M(AbstractC3409cc3.d((C5998mH1) c5730lH1.d.getValue(), str), false);
        if (jLongValue > 0) {
            AbstractC5030if3.f(c5730lH1.w, null, 0, new C9477zG1(c5730lH1, new C4127fI0(jLongValue, 1, str), null), 3);
        }
        return ug2;
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class XK0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C2801aL0 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XK0(C2801aL0 c2801aL0, String str, String str2, String str3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c2801aL0;
        this.T = str;
        this.U = str2;
        this.V = str3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((XK0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new XK0(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C1168Lf1 c1168Lf1;
        Gg3.i(obj);
        C2801aL0 c2801aL0 = this.S;
        Object obj2 = c2801aL0.b;
        String str = this.T;
        String str2 = this.U;
        String str3 = this.V;
        synchronized (obj2) {
            try {
                c2801aL0.e();
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterable iterable = (Iterable) c2801aL0.g.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : iterable) {
                    if (!AbstractC2894ag3.b(((C1168Lf1) obj3).b, str)) {
                        arrayList.add(obj3);
                    }
                }
                ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new Long(((C1168Lf1) it.next()).a));
                }
                Long l = (Long) AbstractC6552oM.T(arrayList2);
                long jLongValue = l != null ? l.longValue() : 0L;
                if (jCurrentTimeMillis <= jLongValue) {
                    jCurrentTimeMillis = jLongValue + 1;
                }
                c1168Lf1 = new C1168Lf1(jCurrentTimeMillis, str, AbstractC8011tn2.o(str2) ? str : str2, str3, null, false, 48);
                c2801aL0.f((List) c2801aL0.e.getValue(), AbstractC6552oM.m0(40, AbstractC6552oM.d0(c1168Lf1, arrayList)));
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1168Lf1;
    }
}

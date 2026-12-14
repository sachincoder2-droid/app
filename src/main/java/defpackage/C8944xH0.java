package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: xH0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8944xH0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ EH0 S;
    public final /* synthetic */ C6801pH0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8944xH0(EH0 eh0, C6801pH0 c6801pH0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = eh0;
        this.T = c6801pH0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8944xH0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8944xH0(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C6801pH0 c6801pH0A;
        Gg3.i(obj);
        EH0 eh0 = this.S;
        Object obj2 = eh0.b;
        C6801pH0 c6801pH0 = this.T;
        synchronized (obj2) {
            try {
                eh0.b();
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterable iterable = (Iterable) eh0.e.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : iterable) {
                    C6801pH0 c6801pH1 = (C6801pH0) obj3;
                    if (c6801pH1.b != c6801pH0.b || c6801pH1.c != c6801pH0.c || !AbstractC8011tn2.n(c6801pH1.e, c6801pH0.e) || c6801pH1.f != c6801pH0.f || c6801pH1.g != c6801pH0.g || !AbstractC8011tn2.n(c6801pH1.h, c6801pH0.h)) {
                        arrayList.add(obj3);
                    }
                }
                ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new Long(((C6801pH0) it.next()).a));
                }
                Long l = (Long) AbstractC6552oM.T(arrayList2);
                long jLongValue = l != null ? l.longValue() : 0L;
                c6801pH0A = C6801pH0.a(c6801pH0, jCurrentTimeMillis > jLongValue ? jCurrentTimeMillis : jLongValue + 1, jCurrentTimeMillis, 254);
                eh0.c(AbstractC6552oM.m0(3000, AbstractC6552oM.d0(c6801pH0A, arrayList)), (Map) eh0.g.getValue());
            } catch (Throwable th) {
                throw th;
            }
        }
        return c6801pH0A;
    }
}

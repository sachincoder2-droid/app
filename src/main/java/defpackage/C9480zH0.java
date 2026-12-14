package defpackage;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: zH0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9480zH0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ EH0 S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9480zH0(EH0 eh0, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = eh0;
        this.T = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C9480zH0 c9480zH0 = (C9480zH0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c9480zH0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9480zH0(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        EH0 eh0 = this.S;
        Object obj2 = eh0.b;
        long j = this.T;
        synchronized (obj2) {
            try {
                eh0.b();
                Iterable iterable = (Iterable) eh0.e.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : iterable) {
                    if (((C6801pH0) obj3).b != j) {
                        arrayList.add(obj3);
                    }
                }
                eh0.c(arrayList, PU0.h(new Long(j), (Map) eh0.g.getValue()));
            } catch (Throwable th) {
                throw th;
            }
        }
        return UG2.a;
    }
}

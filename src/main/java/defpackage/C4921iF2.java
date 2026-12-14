package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: iF2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4921iF2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5991mF2 S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4921iF2(C5991mF2 c5991mF2, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5991mF2;
        this.T = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C4921iF2 c4921iF2 = (C4921iF2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c4921iF2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4921iF2(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C5991mF2 c5991mF2 = this.S;
        Object obj2 = c5991mF2.b;
        long j = this.T;
        synchronized (obj2) {
            try {
                C5991mF2.a(c5991mF2);
                Iterable iterable = (Iterable) c5991mF2.e.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : iterable) {
                    if (((C4385gF2) obj3).a != j) {
                        arrayList.add(obj3);
                    }
                }
                c5991mF2.b(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
        return UG2.a;
    }
}

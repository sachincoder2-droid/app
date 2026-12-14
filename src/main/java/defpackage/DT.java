package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class DT extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ FT S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DT(FT ft, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = ft;
        this.T = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((DT) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new DT(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object next;
        XS xs;
        Gg3.i(obj);
        FT ft = this.S;
        Object obj2 = ft.b;
        long j = this.T;
        synchronized (obj2) {
            try {
                ft.c();
                Iterator it = ((Iterable) ft.f.getValue()).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((XS) next).a != j);
                xs = (XS) next;
            } catch (Throwable th) {
                throw th;
            }
        }
        return xs;
    }
}

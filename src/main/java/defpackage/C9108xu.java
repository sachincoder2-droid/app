package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: xu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9108xu extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C9644zu S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9108xu(C9644zu c9644zu, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c9644zu;
        this.T = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9108xu) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9108xu(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean z;
        Boolean boolValueOf;
        Gg3.i(obj);
        C9644zu c9644zu = this.S;
        Object obj2 = c9644zu.b;
        long j = this.T;
        synchronized (obj2) {
            try {
                c9644zu.d();
                Iterable iterable = (Iterable) c9644zu.e.getValue();
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((C5625ku) it.next()).a == j) {
                                c9644zu.e((List) c9644zu.e.getValue(), j);
                                z = true;
                                break;
                            }
                        }
                    }
                    boolValueOf = Boolean.valueOf(z);
                }
                z = false;
                boolValueOf = Boolean.valueOf(z);
            } catch (Throwable th) {
                throw th;
            }
        }
        return boolValueOf;
    }
}

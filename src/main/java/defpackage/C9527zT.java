package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: zT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9527zT extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ FT S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9527zT(FT ft, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = ft;
        this.T = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9527zT) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9527zT(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Integer num;
        Gg3.i(obj);
        FT ft = this.S;
        Object obj2 = ft.b;
        long j = this.T;
        synchronized (obj2) {
            try {
                ft.c();
                Iterable iterable = (Iterable) ft.f.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : iterable) {
                    if (((XS) obj3).b != j) {
                        arrayList.add(obj3);
                    }
                }
                int size = ((List) ft.f.getValue()).size() - arrayList.size();
                if (size > 0) {
                    ft.d(arrayList);
                }
                num = new Integer(size);
            } catch (Throwable th) {
                throw th;
            }
        }
        return num;
    }
}

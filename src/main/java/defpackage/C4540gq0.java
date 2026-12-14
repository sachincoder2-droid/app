package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: gq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4540gq0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Object S;
    public int T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4540gq0(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4540gq0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4540gq0(this.U, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007e A[LOOP:0: B:22:0x0078->B:24:0x007e, LOOP_END] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C6102mg c6102mgH;
        Collection collection;
        ArrayList arrayList;
        Iterator it;
        XU xu = XU.O;
        int i = this.T;
        if (i != 0) {
            if (i == 1) {
                c6102mgH = (C6102mg) this.S;
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                collection = (Collection) this.S;
                Gg3.i(obj);
            }
            Iterable iterable = (Iterable) obj;
            arrayList = new ArrayList(AbstractC7088qM.r(iterable, 10));
            it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(((C2621Zf) it.next()).a);
            }
            return AbstractC6552oM.c0(arrayList, collection);
        }
        Gg3.i(obj);
        c6102mgH = C6102mg.m.H(this.U);
        this.S = c6102mgH;
        this.T = 1;
        obj = c6102mgH.b(this);
        if (obj == xu) {
            return xu;
        }
        Iterable iterable2 = (Iterable) obj;
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(iterable2, 10));
        Iterator it2 = iterable2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C0854If) it2.next()).b);
        }
        this.S = arrayList2;
        this.T = 2;
        obj = c6102mgH.h(this);
        if (obj == xu) {
            return xu;
        }
        collection = arrayList2;
        Iterable iterable3 = (Iterable) obj;
        arrayList = new ArrayList(AbstractC7088qM.r(iterable3, 10));
        it = iterable3.iterator();
        while (it.hasNext()) {
            arrayList.add(((C2621Zf) it.next()).a);
        }
        return AbstractC6552oM.c0(arrayList, collection);
    }
}

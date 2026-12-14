package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: lW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5788lW extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Iterator S;
    public Object T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ List W;
    public final /* synthetic */ List X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5788lW(List list, ArrayList arrayList, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = list;
        this.X = arrayList;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5788lW) r((InterfaceC4174fU) obj2, obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5788lW c5788lW = new C5788lW(this.W, (ArrayList) this.X, interfaceC4174fU);
        c5788lW.V = obj;
        return c5788lW;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Iterator it;
        List list;
        int i = this.U;
        if (i == 0) {
            Gg3.i(obj);
            obj = this.V;
            it = this.W.iterator();
            list = this.X;
        } else if (i == 1) {
            Object obj2 = this.T;
            Iterator it2 = this.S;
            List list2 = (List) this.V;
            Gg3.i(obj);
            if (((Boolean) obj).booleanValue()) {
                list2.add(new C6528oG(1, 5, null));
                this.V = list2;
                this.S = it2;
                this.T = null;
                this.U = 2;
                throw null;
            }
            obj = obj2;
            it = it2;
            list = list2;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.S;
            list = (List) this.V;
            Gg3.i(obj);
        }
        if (!it.hasNext()) {
            return obj;
        }
        AbstractC9355yo2.m(it.next());
        this.V = list;
        this.S = it;
        this.T = obj;
        this.U = 1;
        throw null;
    }
}

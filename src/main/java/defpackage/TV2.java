package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class TV2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C1563Pa1 T;
    public final /* synthetic */ C9006xW2 U;
    public final /* synthetic */ InterfaceC1212Lq1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TV2(C1563Pa1 c1563Pa1, C9006xW2 c9006xW2, InterfaceC1212Lq1 interfaceC1212Lq1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c1563Pa1;
        this.U = c9006xW2;
        this.V = interfaceC1212Lq1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((TV2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new TV2(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C9006xW2 c9006xW2;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C1563Pa1 c1563Pa1 = this.T;
            c1563Pa1.getClass();
            ArrayList<AbstractC3631dS> arrayList = new ArrayList();
            Iterator it = ((List) c1563Pa1.P).iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                c9006xW2 = this.U;
                if (!zHasNext) {
                    break;
                }
                Object next = it.next();
                if (((AbstractC3631dS) next).b(c9006xW2)) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
            for (AbstractC3631dS abstractC3631dS : arrayList) {
                abstractC3631dS.getClass();
                arrayList2.add(new C2961ax(new C3363cS(abstractC3631dS, null), O50.O, -2, 1));
            }
            InterfaceC9308ye0 interfaceC9308ye0C = AbstractC7301r83.c(new C0539Fe0((InterfaceC9308ye0[]) AbstractC6552oM.q0(arrayList2).toArray(new InterfaceC9308ye0[0]), 2));
            C1578Pe0 c1578Pe0 = new C1578Pe0(12, this.V, c9006xW2);
            this.S = 1;
            if (interfaceC9308ye0C.b(c1578Pe0, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}

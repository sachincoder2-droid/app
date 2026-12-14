package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: renamed from: mD1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5982mD1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C6518oD1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5982mD1(C6518oD1 c6518oD1, String str, int i, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c6518oD1;
        this.T = str;
        this.U = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5982mD1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5982mD1(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C6518oD1 c6518oD1 = this.S;
        c6518oD1.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listD0 = AbstractC5868ln2.d0(this.T, new char[]{'\n', ',', ';'}, 0, 6);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listD0, 10));
        Iterator it = listD0.iterator();
        while (it.hasNext()) {
            AbstractC0094Ax.w((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((String) obj2).length() > 0) {
                arrayList2.add(obj2);
            }
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        C9304yd1 c9304yd1 = c6518oD1.c;
        if (zIsEmpty) {
            Iterator it2 = AbstractC3934ea3.c(c6518oD1.a, AbstractC9316yf3.i(this.U, 1, 10)).iterator();
            while (it2.hasNext()) {
                C9036xd1 c9036xd1F = c9304yd1.f(((C3174bj0) it2.next()).b);
                if (c9036xd1F != null) {
                    linkedHashMap.put(c9036xd1F.b.toString(), c9036xd1F);
                }
            }
        } else {
            for (String str : AbstractC6552oM.l0(arrayList2, 10)) {
                if (!AbstractC6089md1.b(str)) {
                    boolean zC = AbstractC6089md1.c(str);
                    EnumC8768wd1 enumC8768wd1 = EnumC8768wd1.O;
                    C9036xd1 c9036xd1E = zC ? c9304yd1.e(str) : c9304yd1.c(str, enumC8768wd1);
                    if (c9036xd1E != null && c9036xd1E.c == enumC8768wd1) {
                        linkedHashMap.put(str, c9036xd1E);
                    }
                }
            }
        }
        return linkedHashMap;
    }
}

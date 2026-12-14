package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: u7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8096u7 extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8096u7(int i, int i2, InterfaceC4174fU interfaceC4174fU) {
        super(i, interfaceC4174fU);
        this.S = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC4174fU interfaceC4174fU = (InterfaceC4174fU) obj;
        switch (this.S) {
            case 0:
                new C8096u7(1, 0, interfaceC4174fU).u(UG2.a);
                return Boolean.FALSE;
            case 1:
                new C8096u7(1, 1, interfaceC4174fU).u(UG2.a);
                return Boolean.FALSE;
            case 2:
                return new C8096u7(1, 2, interfaceC4174fU).u(UG2.a);
            case 3:
                return new C8096u7(1, 3, interfaceC4174fU).u(UG2.a);
            default:
                return new C8096u7(1, 4, interfaceC4174fU).u(UG2.a);
        }
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        switch (this.S) {
            case 0:
                Gg3.i(obj);
                return Boolean.FALSE;
            case 1:
                Gg3.i(obj);
                return Boolean.FALSE;
            case 2:
                Gg3.i(obj);
                return UH0.d(UH0.a, 0L, 3);
            case 3:
                Gg3.i(obj);
                ArrayList arrayListD0 = AbstractC6552oM.d0(UH0.g(2, 90000L), AbstractC6552oM.c0(UH0.b(3, 0L), Collections.singletonList(UH0.d(UH0.a, 0L, 3))));
                boolean z = PY1.b;
                if (PY1.a(C4133fJ2.b.get())) {
                    return OY1.R;
                }
                ArrayList arrayListG = AbstractC6552oM.G(arrayListD0);
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(arrayListG, 10));
                Iterator it = arrayListG.iterator();
                while (it.hasNext()) {
                    AbstractC0094Ax.w((String) it.next(), arrayList);
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (((String) obj2).length() > 0) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.isEmpty()) {
                    return OY1.Q;
                }
                if (!arrayList2.isEmpty()) {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        String strE = AbstractC6079mb1.e(" ", AbstractC6392nk2.m(AbstractC6392nk2.i((String) it2.next())), " ");
                        for (int i = 0; i < strE.length(); i++) {
                            if (Character.isDigit(strE.charAt(i))) {
                                return OY1.O;
                            }
                        }
                        List list = PY1.f;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                if (AbstractC5868ln2.x(strE, (String) it3.next(), false)) {
                                    return OY1.O;
                                }
                            }
                        }
                    }
                }
                return OY1.P;
            default:
                Gg3.i(obj);
                return UH0.d(UH0.a, 0L, 3);
        }
    }
}

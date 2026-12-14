package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: vu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8572vu extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ C9644zu T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8572vu(C9644zu c9644zu, InterfaceC4174fU interfaceC4174fU, String str) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = c9644zu;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8572vu) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8572vu(this.T, interfaceC4174fU, this.S);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        List list;
        Object next;
        Gg3.i(obj);
        String string = AbstractC5868ln2.s0(this.S).toString();
        C9644zu c9644zu = this.T;
        synchronized (c9644zu.b) {
            c9644zu.d();
            list = (List) c9644zu.e.getValue();
        }
        if (string.length() == 0 || list.isEmpty()) {
            return null;
        }
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC8011tn2.n(((C5625ku) next).b, string));
        C5625ku c5625ku = (C5625ku) next;
        if (c5625ku != null) {
            return c5625ku;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            C5625ku c5625ku2 = (C5625ku) obj2;
            if (AbstractC5868ln2.x(c5625ku2.b, string, true) || AbstractC5868ln2.x(string, c5625ku2.b, true)) {
                arrayList.add(obj2);
            }
        }
        if (arrayList.size() == 1) {
            return arrayList.get(0);
        }
        if (arrayList.size() > 1) {
            return null;
        }
        List listJ = Z93.j(string, list, 0.7f, C9616zn.c0);
        if (listJ.isEmpty()) {
            return null;
        }
        if (listJ.size() <= 1 || ((Number) ((C5911ly1) listJ.get(0)).P).floatValue() - ((Number) ((C5911ly1) listJ.get(1)).P).floatValue() >= 0.05f) {
            return (C5625ku) ((C5911ly1) listJ.get(0)).O;
        }
        return null;
    }
}

package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Fz1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0624Fz1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0624Fz1(String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0624Fz1) r((InterfaceC4174fU) obj2, (List) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0624Fz1 c0624Fz1 = new C0624Fz1(this.T, interfaceC4174fU);
        c0624Fz1.S = obj;
        return c0624Fz1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object next;
        int i;
        Gg3.i(obj);
        Iterator it = ((List) this.S).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b(((KA1) next).a, this.T));
        KA1 ka1 = (KA1) next;
        boolean z = false;
        if (ka1 != null && (i = ka1.h) != 0 && !AbstractC7055qD2.b(i)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}

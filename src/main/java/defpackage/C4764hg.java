package defpackage;

import java.io.File;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: hg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4764hg extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C6102mg U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4764hg(String str, String str2, C6102mg c6102mg, String str3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = str2;
        this.U = c6102mg;
        this.V = str3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4764hg) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4764hg(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object obj2;
        Gg3.i(obj);
        Map map = AbstractC2213Vh.a;
        String strA = AbstractC2213Vh.a(this.S);
        if (strA.length() == 0 || AbstractC8011tn2.o(this.T)) {
            return Boolean.FALSE;
        }
        C6102mg c6102mg = this.U;
        Object obj3 = c6102mg.c;
        String str = this.T;
        String str2 = this.V;
        synchronized (obj3) {
            try {
                c6102mg.e();
                c6102mg.f.put(strA, new C2621Zf(0, System.currentTimeMillis(), strA, str, str2));
                while (c6102mg.f.size() > 200) {
                    Iterator it = c6102mg.f.values().iterator();
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (it.hasNext()) {
                            long j = ((C2621Zf) next).d;
                            do {
                                Object next2 = it.next();
                                long j2 = ((C2621Zf) next2).d;
                                if (j > j2) {
                                    next = next2;
                                    j = j2;
                                }
                            } while (it.hasNext());
                        }
                        obj2 = next;
                    } else {
                        obj2 = null;
                    }
                    C2621Zf c2621Zf = (C2621Zf) obj2;
                    if (c2621Zf == null) {
                        break;
                    }
                    c6102mg.f.remove(c2621Zf.a);
                }
                c6102mg.f();
            } catch (Throwable th) {
                throw th;
            }
        }
        File file = AbstractC3806e6.a;
        String str3 = this.V;
        AbstractC0094Ax.z(AbstractC0094Ax.n("APPS learned \"", strA, "\" -> ", str3, " ("), this.T, ")");
        return Boolean.TRUE;
    }
}

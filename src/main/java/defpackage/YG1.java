package defpackage;

import android.os.SystemClock;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class YG1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5730lH1 S;
    public final /* synthetic */ XI1 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YG1(C5730lH1 c5730lH1, XI1 xi1, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5730lH1;
        this.T = xi1;
        this.U = str;
        this.V = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((YG1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new YG1(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object next;
        Gg3.i(obj);
        C5730lH1 c5730lH1 = this.S;
        C0440Ef1 c0440Ef1 = c5730lH1.y;
        String str = this.T.a;
        Iterator it = c0440Ef1.a.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ED0 ed0 = (ED0) next;
            if (AbstractC2894ag3.b(ed0.d.a, str) && !ed0.f.P) {
                break;
            }
        }
        if (((ED0) next) != null) {
            return null;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C0440Ef1 c0440Ef2 = c5730lH1.y;
        int i = c0440Ef2.b + 1;
        c0440Ef2.b = i;
        String strJ = AbstractC6494o8.j("local-", i);
        LinkedHashMap linkedHashMap = c0440Ef2.a;
        Set setEntrySet = linkedHashMap.entrySet();
        XI1 xi1 = this.T;
        AbstractC8159uM.v(setEntrySet, new FD0(xi1, 0), true);
        linkedHashMap.put(strJ, new ED0(strJ, (String) null, true, xi1, this.U, HD0.R, this.V, jElapsedRealtime, jElapsedRealtime + 120000, 512));
        c5730lH1.C();
        return strJ;
    }
}

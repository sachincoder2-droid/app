package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class NP2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;
    public final /* synthetic */ InterfaceC6031mP2 U;
    public final /* synthetic */ ArrayList V;
    public final /* synthetic */ ByteArrayOutputStream W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NP2(String str, InterfaceC6031mP2 interfaceC6031mP2, ArrayList arrayList, ByteArrayOutputStream byteArrayOutputStream, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = str;
        this.U = interfaceC6031mP2;
        this.V = arrayList;
        this.W = byteArrayOutputStream;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((NP2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        NP2 np2 = new NP2(this.T, this.U, this.V, this.W, interfaceC4174fU);
        np2.S = obj;
        return np2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        InterfaceC6031mP2 interfaceC6031mP2 = this.U;
        Gg3.i(obj);
        WU wu = (WU) this.S;
        ArrayList arrayList = this.V;
        C2020Tk2 c2020Tk2F = AbstractC5030if3.f(wu, null, 0, new MP2(arrayList, null), 3);
        try {
            Iterator it = AbstractC5580ki3.d(interfaceC6031mP2.c(), this.T).iterator();
            C7095qN2 c7095qN2 = null;
            while (it.hasNext()) {
                try {
                    nu1 = interfaceC6031mP2.b((String) it.next(), new C4214fd0(arrayList, 3), new C2316Wg2(this.W, 14));
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                Throwable thA = OU1.a(nu1);
                if (thA != null) {
                    nu1 = new C7095qN2(7, thA.getClass().getSimpleName());
                }
                c7095qN2 = (C7095qN2) nu1;
                if (c7095qN2 != null) {
                    break;
                }
            }
            return c7095qN2;
        } finally {
            c2020Tk2F.g(null);
        }
    }
}

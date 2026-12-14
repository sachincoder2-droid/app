package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Sb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1880Sb2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C4410gM T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1880Sb2(C4410gM c4410gM, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c4410gM;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1880Sb2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1880Sb2 c1880Sb2 = new C1880Sb2(this.T, this.U, interfaceC4174fU);
        c1880Sb2.S = obj;
        return c1880Sb2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        C4410gM c4410gM = this.T;
        String str = this.U;
        try {
            List listK = c4410gM.k();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listK) {
                if (AbstractC2894ag3.b(((C3064bK) obj2).j, str)) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c4410gM.r(C3064bK.a((C3064bK) it.next(), null, null, null, 0L, null, null, "", "", null, null, 6655));
            }
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return new OU1(nu1);
    }
}

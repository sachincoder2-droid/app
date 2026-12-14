package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: Us1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2155Us1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2155Us1(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C2155Us1 c2155Us1 = (C2155Us1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c2155Us1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2155Us1(interfaceC4174fU, this.S, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C2363Ws1 c2363Ws1 = C2363Ws1.a;
        A12 a12 = C2363Ws1.b;
        File fileP = C2363Ws1.p(this.S, a12);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : a12.c) {
            C0512Ex1 c0512Ex1 = (C0512Ex1) obj2;
            File file = new File(fileP, c0512Ex1.b);
            if (file.isFile() && file.length() == c0512Ex1.c) {
                C2363Ws1 c2363Ws2 = C2363Ws1.a;
                if (!C2363Ws1.q(file).equals(c0512Ex1.d)) {
                }
            }
            arrayList.add(obj2);
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C0512Ex1) it.next()).a);
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            C0512Ex1 c0512Ex1A = C2363Ws1.b.a((String) it2.next());
            if (c0512Ex1A != null) {
                new File(fileP, c0512Ex1A.b).delete();
            }
        }
        C2363Ws1 c2363Ws3 = C2363Ws1.a;
        C2363Ws1.s("TTS-LOCAL pack damaged " + AbstractC5868ln2.p0(120, this.T) + " removed=" + arrayList2.size());
        C2544Yl2 c2544Yl2 = C2363Ws1.e;
        if (!(c2544Yl2.getValue() instanceof C1116Ks1)) {
            A12 a13 = C2363Ws1.b;
            InterfaceC1635Ps1 interfaceC1635Ps1R = C2363Ws1.r(C2363Ws1.j(fileP, a13), a13.f);
            c2544Yl2.getClass();
            c2544Yl2.j(null, interfaceC1635Ps1R);
        }
        return UG2.a;
    }
}

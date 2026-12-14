package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Gj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0664Gj1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C0976Jj1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0664Gj1(C0976Jj1 c0976Jj1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c0976Jj1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0664Gj1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0664Gj1(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        List<WI1> listM0;
        Gg3.i(obj);
        MH1 mh1I = MH1.f.i(this.S.a);
        synchronized (mh1I.c) {
            listM0 = AbstractC6552oM.m0(200, mh1I.f());
        }
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listM0, 10));
        for (WI1 wi1 : listM0) {
            arrayList.add(new C6351nc0(wi1.d, wi1.a));
        }
        return arrayList;
    }
}

package defpackage;

import java.util.UUID;

/* JADX INFO: renamed from: Vg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2211Vg1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C2627Zg1 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2211Vg1(C2627Zg1 c2627Zg1, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c2627Zg1;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2211Vg1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2211Vg1(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C1068Kg1 c1068Kg1;
        Gg3.i(obj);
        C4503gh1 c4503gh1 = this.S.d;
        String str = this.T;
        synchronized (c4503gh1) {
            c4503gh1.c();
            String string = UUID.randomUUID().toString();
            String strG = C4503gh1.g(str);
            Q50 q50 = Q50.O;
            c1068Kg1 = new C1068Kg1(string, str, strG, q50, "running", q50, "", System.currentTimeMillis(), null);
            C2544Yl2 c2544Yl2 = c4503gh1.d;
            c2544Yl2.getClass();
            c2544Yl2.j(null, c1068Kg1);
            c4503gh1.h();
        }
        return c1068Kg1;
    }
}

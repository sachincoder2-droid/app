package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class YN2 extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public final /* synthetic */ long S = 90000;
    public final /* synthetic */ C3618dO2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YN2(C3618dO2 c3618dO2, InterfaceC4174fU interfaceC4174fU) {
        super(1, interfaceC4174fU);
        this.T = c3618dO2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        return new YN2(this.T, (InterfaceC4174fU) obj).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        long jCurrentTimeMillis = System.currentTimeMillis();
        List list = AbstractC7741sn0.a;
        long j = this.S;
        String strE = C3618dO2.e(j, jCurrentTimeMillis);
        UH0 uh0 = UH0.a;
        return AbstractC7741sn0.a(strE, UH0.a(j, jCurrentTimeMillis), this.T.f.a(C4133fJ2.b.get(), jCurrentTimeMillis));
    }
}

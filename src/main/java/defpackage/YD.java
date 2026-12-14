package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class YD extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C2772aE S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YD(C2772aE c2772aE, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c2772aE;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        YD yd = (YD) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        yd.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new YD(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C2772aE c2772aE = this.S;
        Bb3.o(c2772aE.a, this.T);
        File file = c2772aE.a;
        new File(file.getParentFile(), AbstractC3708dj.j(file.getName(), ".bak")).delete();
        new File(file.getParentFile(), AbstractC3708dj.j(file.getName(), ".corrupt")).delete();
        return UG2.a;
    }
}

package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class WM2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ C5412k6 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WM2(String str, String str2, String str3, C5412k6 c5412k6, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = str2;
        this.U = str3;
        this.V = c5412k6;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((WM2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new WM2(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int i;
        Gg3.i(obj);
        Set set = AbstractC2752a90.a;
        String str = this.V.m;
        int[] iArrD = AbstractC0094Ax.D(2);
        int length = iArrD.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i = 0;
                break;
            }
            i = iArrD[i2];
            if (PU1.a(i).equals(str)) {
                break;
            }
            i2++;
        }
        if (i == 0) {
            i = 1;
        }
        String str2 = this.U;
        boolean z = AbstractC8011tn2.l(str2, ":free", false) || str2.equals("openrouter/free");
        String str3 = this.S;
        String str4 = this.T;
        String str5 = this.U;
        return AbstractC2752a90.b(str5, AbstractC7832t73.c(X7.j(new X7(str3, str4, str5, false, i, z, null, null, 0L, null, 960), AbstractC2752a90.a(), null, null, 200, false, null, Z80.R, 48)));
    }
}

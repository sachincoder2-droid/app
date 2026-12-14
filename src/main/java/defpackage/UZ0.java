package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class UZ0 extends HH0 implements InterfaceC0763Hi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UZ0(WU wu, C5398k30 c5398k30, C3454cm1 c3454cm1, String str) {
        super(4);
        this.P = 4;
        this.S = c3454cm1;
        this.Q = wu;
        this.R = str;
        this.T = c5398k30;
    }

    @Override // defpackage.InterfaceC0763Hi0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.P) {
            case 0:
                ((Number) obj4).intValue();
                Za3.c(new TZ0((WU) this.Q, (String) this.R, (C3454cm1) this.S, (C5398k30) this.T, 3), (C7639sQ) obj3, 0);
                return UG2.a;
            case 1:
                ((Number) obj4).intValue();
                WU wu = (WU) this.Q;
                String str = (String) this.R;
                C3454cm1 c3454cm1 = (C3454cm1) this.S;
                C5398k30 c5398k30 = (C5398k30) this.T;
                AbstractC5272ja3.a(new TZ0(wu, str, c3454cm1, c5398k30, 4), new TZ0(wu, str, c3454cm1, c5398k30, 5), new TZ0(wu, str, c3454cm1, c5398k30, 6), new TZ0(wu, str, c3454cm1, c5398k30, 7), new TZ0(wu, str, c3454cm1, c5398k30, 8), new TZ0(wu, str, c3454cm1, c5398k30, 9), new BZ0(wu, str, c3454cm1, c5398k30, 1), new BZ0(wu, str, c3454cm1, c5398k30, 2), new TZ0(c3454cm1, wu, str, c5398k30, 10), (C7639sQ) obj3, 0);
                return UG2.a;
            case 2:
                ((Number) obj4).intValue();
                L83.h(new XZ0((WU) this.Q, (String) this.R, (C3454cm1) this.S, (C5398k30) this.T, 3), (C7639sQ) obj3, 0);
                return UG2.a;
            case 3:
                ((Number) obj4).intValue();
                WU wu2 = (WU) this.Q;
                String str2 = (String) this.R;
                C3454cm1 c3454cm2 = (C3454cm1) this.S;
                C5398k30 c5398k31 = (C5398k30) this.T;
                L83.f(new XZ0(wu2, str2, c3454cm2, c5398k31, 4), new XZ0(wu2, str2, c3454cm2, c5398k31, 5), (C7639sQ) obj3, 0);
                return UG2.a;
            case 4:
                C7639sQ c7639sQ = (C7639sQ) obj3;
                ((Number) obj4).intValue();
                InterfaceC6123mk1 interfaceC6123mk1F = I2.f(MayaForegroundService.h7, c7639sQ);
                InterfaceC6123mk1 interfaceC6123mk1F2 = I2.f(MayaForegroundService.k6, c7639sQ);
                C3454cm1 c3454cm3 = (C3454cm1) this.S;
                WU wu3 = (WU) this.Q;
                String str3 = (String) this.R;
                C5398k30 c5398k32 = (C5398k30) this.T;
                AbstractC7693sc3.a(false, new XZ0(c3454cm3, wu3, str3, c5398k32, 9), c7639sQ, 0, 1);
                AbstractC8462vU2.d((C8730wU2) interfaceC6123mk1F.getValue(), ((EnumC5004ia1) interfaceC6123mk1F2.getValue()) == EnumC5004ia1.Q || ((EnumC5004ia1) interfaceC6123mk1F2.getValue()) == EnumC5004ia1.R, new XZ0(c3454cm3, wu3, str3, c5398k32, 10), c7639sQ, 8);
                return UG2.a;
            default:
                int iIntValue = ((Number) obj2).intValue();
                C7639sQ c7639sQ2 = (C7639sQ) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 112) == 0) {
                    iIntValue2 |= c7639sQ2.e(iIntValue) ? 32 : 16;
                }
                if ((iIntValue2 & 721) == 144 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) this.Q;
                    C5244jU c5244jU = (C5244jU) ((List) interfaceC2232Vl2.getValue()).get(iIntValue);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1N = a.n(androidx.compose.foundation.a.e(d.d(c2527Yh1, 1.0f), false, null, null, new C4595h3(c5244jU, (InterfaceC6123mk1) this.R, (InterfaceC6123mk1) this.S, 10), 7), 20, 10);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
                    int i = c7639sQ2.P;
                    AB1 ab1N = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1N);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD0);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, C4962iQ.f, mmA);
                    Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ2, i, mp);
                    }
                    Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
                    c7639sQ2.b0(-1009301380);
                    String strI = c5244jU.b;
                    if (AbstractC8011tn2.o(strI)) {
                        strI = AbstractC5952m63.i(R.string.shell_chat_untitled, c7639sQ2);
                    }
                    c7639sQ2.r(false);
                    ZA2 za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2B0, c7639sQ2, 0, 3072, 57338);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, 2));
                    List list = c5244jU.c;
                    int size = list.size();
                    ((C2772aE) this.T).getClass();
                    String strH = AbstractC5952m63.h(R.plurals.shell_chat_convo_meta, size, new Object[]{C2772aE.g(c5244jU.a), String.valueOf(list.size())}, c7639sQ2);
                    ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi.a();
                    DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ2, 0, 0, 65530);
                    c7639sQ2.r(true);
                    if (iIntValue < ((List) interfaceC2232Vl2.getValue()).size() - 1) {
                        c4506gi.a();
                        AbstractC5927m13.a(0.0f, 0, 3, C4506gi.c().j, c7639sQ2, null);
                    }
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UZ0(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        super(4);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
        this.T = obj4;
    }
}

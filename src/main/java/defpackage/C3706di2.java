package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: renamed from: di2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3706di2 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ C2528Yh2 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3706di2(int i, InterfaceC6123mk1 interfaceC6123mk1, C2528Yh2 c2528Yh2) {
        super(3);
        this.P = i;
        this.Q = interfaceC6123mk1;
        this.R = c2528Yh2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        int i = 8;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        int i2 = 1;
        UG2 ug2 = UG2.a;
        C2528Yh2 c2528Yh2 = this.R;
        InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC2904ai3.a(AbstractC5952m63.i(R.string.settings_safety_social_handle_callout, c7639sQ), null, EnumC4567gx.O, c7639sQ, 384, 2);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 10));
                    IH.i((String) interfaceC6123mk1.getValue(), new C3438ci2(0, interfaceC6123mk1, c2528Yh2), d.d(c2527Yh1, 1.0f), false, false, null, null, AbstractC8975xP.a, null, null, null, null, null, false, null, null, null, true, 0, 0, null, AbstractC2904ai3.n(c7639sQ), c7639sQ, 12583296, 12582912, 0, 1965944);
                }
                break;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    for (EnumC2778aF1 enumC2778aF1 : EnumC2778aF1.U) {
                        boolean zB = AbstractC2894ag3.b((String) interfaceC6123mk1.getValue(), enumC2778aF1.name());
                        C0761Hh2 c0761Hh2 = new C0761Hh2(enumC2778aF1, c2528Yh2, interfaceC6123mk1, i2);
                        JN jnM = ZF2.m(1182406889, c7639sQ2, new C9009xX1(enumC2778aF1, i));
                        float f = AbstractC8231ud0.a;
                        C4506gi c4506gi = C4506gi.a;
                        c4506gi.a();
                        long j = C4506gi.c().k;
                        c4506gi.a();
                        IH.d(zB, c0761Hh2, jnM, null, false, null, null, null, AbstractC8231ud0.a(0L, 0L, j, C4506gi.c().p, c7639sQ2, 3455), null, null, null, c7639sQ2, 384, 0, 3832);
                    }
                }
                break;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    AbstractC3956ef0.a(null, AbstractC8255ui.g(8), null, 0, 0, null, ZF2.m(-709526740, c7639sQ3, new C3706di2(i2, interfaceC6123mk1, c2528Yh2)), c7639sQ3, 1572912, 61);
                }
                break;
            default:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    IH.i((String) interfaceC6123mk1.getValue(), new C3438ci2(1, interfaceC6123mk1, c2528Yh2), d.d(c2527Yh1, 1.0f), false, false, null, null, AbstractC8975xP.b, null, null, null, null, null, false, null, null, null, true, 0, 0, null, AbstractC2904ai3.n(c7639sQ4), c7639sQ4, 12583296, 12582912, 0, 1965944);
                }
                break;
        }
        return ug2;
    }
}

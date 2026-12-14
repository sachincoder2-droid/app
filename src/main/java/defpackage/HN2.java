package defpackage;

import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class HN2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ CG2 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HN2(CG2 cg2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = cg2;
        this.U = interfaceC6123mk1;
        this.V = interfaceC6123mk2;
        this.W = interfaceC6123mk3;
        this.X = interfaceC6123mk4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((HN2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new HN2(this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00c1  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String strA;
        XU xu = XU.O;
        int i = this.S;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        while (((Boolean) this.U.getValue()).booleanValue()) {
            C9238yN2 c9238yN2 = C9238yN2.a;
            C8166uN2 c8166uN2L = C9238yN2.l();
            C8434vN2 c8434vN2 = c8166uN2L.g;
            if (c8434vN2 != null) {
                c8166uN2L = C8166uN2.a(c8166uN2L, c8166uN2L.a + " / " + c8434vN2.b, false, 126);
            }
            boolean z = c8166uN2L.d;
            CG2 cg2 = this.T;
            if (z) {
                String str = c8166uN2L.a;
                boolean zB = AbstractC2894ag3.b(str, "Unknown");
                InterfaceC6123mk1 interfaceC6123mk1 = this.W;
                InterfaceC6123mk1 interfaceC6123mk2 = this.V;
                float f = c8166uN2L.c;
                if (zB) {
                    float f2 = 100;
                    strA = cg2.a(new Object[]{String.valueOf((int) (f * f2)), String.valueOf((int) (Bf3.h(interfaceC6123mk2) * f2)), String.valueOf((int) (((Number) interfaceC6123mk1.getValue()).floatValue() * f2))}, R.string.settings_voice_guardian_live_unknown);
                } else {
                    String str2 = c8166uN2L.b;
                    if (AbstractC2894ag3.b(str2, "unknown")) {
                        float f3 = 100;
                        strA = cg2.a(new Object[]{String.valueOf((int) (f * f3)), String.valueOf((int) (Bf3.h(interfaceC6123mk2) * f3)), String.valueOf((int) (((Number) interfaceC6123mk1.getValue()).floatValue() * f3))}, R.string.settings_voice_guardian_live_unknown);
                    } else if (f < Bf3.h(interfaceC6123mk2)) {
                        float f4 = 100;
                        strA = cg2.a(new Object[]{str, Bf3.o(cg2, str2), String.valueOf((int) (f * f4)), String.valueOf((int) (((Number) interfaceC6123mk1.getValue()).floatValue() * f4))}, R.string.settings_voice_guardian_live_held);
                    } else {
                        strA = cg2.a(new Object[]{str, Bf3.o(cg2, str2), String.valueOf((int) (f * 100))}, R.string.settings_voice_guardian_live_match);
                    }
                }
            } else {
                strA = cg2.a(new Object[0], R.string.settings_voice_guardian_live_none);
            }
            this.X.setValue(strA);
            this.S = 1;
            if (R03.b(700L, this) == xu) {
                return xu;
            }
        }
        return UG2.a;
    }
}

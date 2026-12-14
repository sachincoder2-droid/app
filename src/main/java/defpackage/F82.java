package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class F82 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ S72 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F82(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, S72 s72) {
        super(3);
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
        this.T = s72;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        InterfaceC6123mk1 interfaceC6123mk1;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC2904ai3.b(0, 2, c7639sQ, null, AbstractC5952m63.i(R.string.settings_core_personal_music_play_with, c7639sQ));
                    C7184qi c7184qiG = AbstractC8255ui.g(8);
                    C7184qi c7184qiG2 = AbstractC8255ui.g(4);
                    C3639dU c3639dU = (C3639dU) this.Q;
                    InterfaceC6123mk1 interfaceC6123mk2 = this.R;
                    S72 s72 = this.T;
                    AbstractC3956ef0.a(null, c7184qiG, c7184qiG2, 0, 0, null, ZF2.m(2025978399, c7639sQ, new U4(8, c3639dU, interfaceC6123mk2, s72)), c7639sQ, 1573296, 57);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    AbstractC2904ai3.b(0, 2, c7639sQ, null, AbstractC7896tN0.h(c2527Yh1, 14, c7639sQ, R.string.settings_core_personal_music_song, c7639sQ));
                    InterfaceC6123mk1 interfaceC6123mk3 = this.S;
                    IH.i((String) interfaceC6123mk3.getValue(), new G3(18, c3639dU, interfaceC6123mk3, s72), d.d(c2527Yh1, 1.0f), false, false, null, null, AbstractC7635sP.d, null, null, null, null, null, false, null, null, null, true, 0, 0, null, AbstractC2904ai3.n(c7639sQ), c7639sQ, 12583296, 12582912, 0, 1965944);
                }
                break;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    S72.g.getClass();
                    for (C4714hV c4714hV : S72.R0) {
                        AbstractC0630Gb.b(ZF2.m(1455623086, c7639sQ2, new C9009xX1(c4714hV, 10)), new C2397Xb(c4714hV, (C3639dU) this.Q, this.R, this.S, this.T, 21), null, null, null, false, null, null, null, c7639sQ2, 6, 508);
                    }
                }
                break;
            default:
                I80 i80 = (I80) obj;
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 14) == 0) {
                    iIntValue |= c7639sQ3.g(i80) ? 4 : 2;
                }
                int i = iIntValue;
                if ((i & 91) == 18 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    C3809e62 c3809e62 = S72.g;
                    InterfaceC6123mk1 interfaceC6123mk4 = this.R;
                    String str = (String) interfaceC6123mk4.getValue();
                    c3809e62.getClass();
                    String strC = C3809e62.c(str);
                    C1041Jz2 c1041Jz2N = AbstractC2904ai3.n(c7639sQ3);
                    InterfaceC3170bi1 interfaceC3170bi1B = i80.b(d.d(C2527Yh1.b, 1.0f));
                    C0653Gg2 c0653Gg2 = C0653Gg2.Y;
                    InterfaceC6123mk1 interfaceC6123mk5 = this.S;
                    IH.i(strC, c0653Gg2, interfaceC3170bi1B, false, true, null, null, null, null, ZF2.m(-684692791, c7639sQ3, new C2116Ui2(interfaceC6123mk5, 0)), null, null, null, false, null, null, null, false, 0, 0, null, c1041Jz2N, c7639sQ3, 805330992, 0, 0, 2096616);
                    boolean zBooleanValue = ((Boolean) interfaceC6123mk5.getValue()).booleanValue();
                    c7639sQ3.b0(1651945849);
                    Object objQ = c7639sQ3.Q();
                    if (objQ == C6300nQ.a) {
                        interfaceC6123mk1 = interfaceC6123mk5;
                        objQ = new C9176y82(interfaceC6123mk1, 21);
                        c7639sQ3.l0(objQ);
                    } else {
                        interfaceC6123mk1 = interfaceC6123mk5;
                    }
                    c7639sQ3.r(false);
                    i80.a(zBooleanValue, (InterfaceC0035Ai0) objQ, null, null, false, null, 0L, 0.0f, 0.0f, null, ZF2.m(-20082102, c7639sQ3, new F82((C3639dU) this.Q, interfaceC6123mk4, interfaceC6123mk1, this.T)), c7639sQ3, 48, 6 | ((i << 3) & 112));
                }
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F82(InterfaceC6123mk1 interfaceC6123mk1, C3639dU c3639dU, S72 s72, InterfaceC6123mk1 interfaceC6123mk2) {
        super(3);
        this.R = interfaceC6123mk1;
        this.Q = c3639dU;
        this.T = s72;
        this.S = interfaceC6123mk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F82(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C3639dU c3639dU, S72 s72) {
        super(3);
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
        this.Q = c3639dU;
        this.T = s72;
    }
}

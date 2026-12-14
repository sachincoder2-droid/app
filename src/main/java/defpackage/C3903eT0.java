package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: eT0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3903eT0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ FT0 R;
    public final /* synthetic */ int S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ WU U;
    public final /* synthetic */ C6045mT0 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ List X;
    public final /* synthetic */ C4707hT0 Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ InterfaceC2232Vl2 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3903eT0(int i, long j, FT0 ft0, int i2, boolean z, C3639dU c3639dU, C6045mT0 c6045mT0, int i3, ArrayList arrayList, C4707hT0 c4707hT0, String str, InterfaceC6123mk1 interfaceC6123mk1) {
        super(3);
        this.P = i;
        this.Q = j;
        this.R = ft0;
        this.S = i2;
        this.T = z;
        this.U = c3639dU;
        this.V = c6045mT0;
        this.W = i3;
        this.X = arrayList;
        this.Y = c4707hT0;
        this.Z = str;
        this.a0 = interfaceC6123mk1;
    }

    /* JADX WARN: Code duplicated, block: B:86:0x02d1  */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        boolean z;
        String strJ;
        boolean z2;
        C7639sQ c7639sQ;
        C7639sQ c7639sQ2;
        boolean z3;
        boolean z4;
        String str;
        int iIntValue;
        C7639sQ c7639sQ3 = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
            c7639sQ3.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ3, 48);
            int i = c7639sQ3.P;
            AB1 ab1N = c7639sQ3.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ3, interfaceC3170bi1D);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z5 = c7639sQ3.a instanceof InterfaceC5041ii;
            Integer num = null;
            if (!z5) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ3.f0();
            if (c7639sQ3.O) {
                c7639sQ3.m(c4643hD0);
            } else {
                c7639sQ3.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ3, mp, c3118bX1B);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ3, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ3, i, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ3, mp4, interfaceC3170bi1C);
            FT0 ft0 = this.R;
            ZR0 zr0C = ft0.c(AbstractC9316yf3.i(this.S, 0, ft0.a - 1));
            int i2 = this.P;
            String strJ2 = AbstractC5952m63.j(R.string.toolsui_ludo_dice_desc, new Object[]{String.valueOf(i2)}, c7639sQ3);
            JB jb = new JB((C3639dU) this.U, 9);
            long j = this.Q;
            boolean z6 = this.T;
            XR0.b(i2, j, zr0C, z6, strJ2, 0.0f, jb, c7639sQ3, 0);
            AbstractC4857i13.a(c7639sQ3, d.p(c2527Yh1, 14));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            MM mmA = KM.a(AbstractC8255ui.g(2), C8289uq0.a0, c7639sQ3, 6);
            int i3 = c7639sQ3.P;
            AB1 ab1N2 = c7639sQ3.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ3, layoutWeightElement);
            if (!z5) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ3.f0();
            if (c7639sQ3.O) {
                c7639sQ3.m(c4643hD0);
            } else {
                c7639sQ3.o0();
            }
            Ve3.g(c7639sQ3, mp, mmA);
            Ve3.g(c7639sQ3, mp2, ab1N2);
            if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ3, i3, mp3);
            }
            Ve3.g(c7639sQ3, mp4, interfaceC3170bi1C2);
            C6045mT0 c6045mT0 = this.V;
            boolean zC = c6045mT0.c();
            List list = this.X;
            String str2 = this.Z;
            if (!zC || c6045mT0.b()) {
                z = false;
                c7639sQ3.b0(115408359);
                c7639sQ3.r(false);
                strJ = null;
            } else {
                InterfaceC2232Vl2 interfaceC2232Vl2 = this.a0;
                if (((FS0) interfaceC2232Vl2.getValue()).a) {
                    z = false;
                    strJ = AbstractC7896tN0.g(c7639sQ3, -273370525, R.string.toolsui_ludo_rolling, c7639sQ3, false);
                } else {
                    z = false;
                    if (((FS0) interfaceC2232Vl2.getValue()).b) {
                        strJ = AbstractC7896tN0.g(c7639sQ3, -273367964, R.string.toolsui_proom_sending, c7639sQ3, false);
                    } else {
                        int i4 = this.W;
                        if (z6 && i4 == 0) {
                            strJ = AbstractC7896tN0.g(c7639sQ3, -273364988, R.string.toolsui_ludo_roll_now, c7639sQ3, false);
                        } else if (z6) {
                            c7639sQ3.b0(-273362471);
                            strJ = AbstractC5952m63.j(R.string.toolsui_ludo_pick_token, new Object[]{String.valueOf(i4)}, c7639sQ3);
                            c7639sQ3.r(false);
                        } else if (!c6045mT0.j || i4 == 0) {
                            c7639sQ3.b0(-273355699);
                            int i5 = ft0.c;
                            strJ = AbstractC5952m63.j(R.string.toolsui_proom_turn_theirs, new Object[]{(i5 < 0 || i5 > AbstractC6820pM.f(list)) ? str2 : list.get(i5)}, c7639sQ3);
                            c7639sQ3.r(false);
                        } else {
                            c7639sQ3.b0(-273358791);
                            strJ = AbstractC5952m63.j(R.string.toolsui_ludo_pick_token, new Object[]{String.valueOf(i4)}, c7639sQ3);
                            c7639sQ3.r(false);
                        }
                    }
                }
            }
            c7639sQ3.b0(-273351810);
            if (strJ != null) {
                DA2.b(strJ, null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.t, c7639sQ3, 0, 1572864, 65530);
                c7639sQ = c7639sQ3;
                z2 = false;
            } else {
                z2 = z;
                c7639sQ = c7639sQ3;
            }
            c7639sQ.r(z2);
            c7639sQ.b0(-273348711);
            C4707hT0 c4707hT0 = this.Y;
            if (c4707hT0 == null || !c4707hT0.d) {
                c7639sQ2 = c7639sQ;
                z3 = z2;
                z4 = true;
            } else {
                String str3 = c4707hT0.c;
                if (AbstractC2894ag3.b(str3, c6045mT0.c)) {
                    c7639sQ2 = c7639sQ;
                    z3 = z2;
                    z4 = true;
                } else {
                    Integer numJ = AbstractC7743sn2.j(10, AbstractC5868ln2.s0(str3).toString());
                    if (numJ != null && (iIntValue = numJ.intValue()) >= 0 && iIntValue < 4) {
                        num = numJ;
                    }
                    if (num == null || (str = (String) AbstractC6552oM.L(num.intValue(), list)) == null) {
                        str = str2;
                    }
                    C7639sQ c7639sQ4 = c7639sQ;
                    DA2.b(AbstractC5952m63.j(R.string.toolsui_proom_last_by_maya, new Object[]{str}, c7639sQ), null, C0247Cj0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.M, c7639sQ4, 0, 1572864, 65530);
                    c7639sQ2 = c7639sQ4;
                    z4 = true;
                    z3 = false;
                }
            }
            AbstractC9355yo2.l(c7639sQ2, z3, z4, z4);
        }
        return UG2.a;
    }
}

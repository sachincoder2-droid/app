package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import com.getmaya.android.R;

/* JADX INFO: renamed from: Gx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0719Gx0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ InterfaceC0035Ai0 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ InterfaceC0035Ai0 S;
    public final /* synthetic */ InterfaceC0035Ai0 T;
    public final /* synthetic */ InterfaceC0035Ai0 U;
    public final /* synthetic */ C0615Fx0 V;
    public final /* synthetic */ InterfaceC0139Bi0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0719Gx0(boolean z, C1031Jx0 c1031Jx0, boolean z2, C1031Jx0 c1031Jx1, InterfaceC0035Ai0 interfaceC0035Ai0, G80 g80, C0615Fx0 c0615Fx0, C0927Ix0 c0927Ix0) {
        super(3);
        this.P = z;
        this.Q = c1031Jx0;
        this.R = z2;
        this.S = c1031Jx1;
        this.T = interfaceC0035Ai0;
        this.U = g80;
        this.V = c0615Fx0;
        this.W = c0927Ix0;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String str;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC3170bi1 interfaceC3170bi1N = a.n(C2527Yh1.b, 12, 8);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            int i = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, c3118bX1B);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ, i, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i2 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, mmA);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            String strI = AbstractC5952m63.i(R.string.settings_voice_common_unnamed, c7639sQ);
            String strI2 = AbstractC5952m63.i(R.string.settings_voice_images_no_base_url, c7639sQ);
            C0615Fx0 c0615Fx0 = this.V;
            String str2 = c0615Fx0.b;
            if (!AbstractC8011tn2.o(str2)) {
                strI = str2;
            }
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65530);
            String str3 = c0615Fx0.c;
            if (AbstractC2894ag3.b(str3, "gemini")) {
                str = "Google";
            } else if (AbstractC2894ag3.b(str3, "nvidia")) {
                str = "NVIDIA NIM";
            } else {
                String strX = AbstractC5868ln2.X("https://", c0615Fx0.d);
                if (!AbstractC8011tn2.o(strX)) {
                    strI2 = strX;
                }
                str = strI2;
            }
            String str4 = str + "  ·  " + c0615Fx0.a();
            c4506gi.a();
            DA2.b(str4, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
            AbstractC5297jf3.e("↑", this.P, this.Q, c7639sQ, 6);
            AbstractC5297jf3.e("↓", this.R, this.S, c7639sQ, 6);
            AbstractC5297jf3.e(AbstractC5952m63.i(R.string.settings_voice_images_edit, c7639sQ), true, this.T, c7639sQ, 48);
            AbstractC5297jf3.e(AbstractC5952m63.i(R.string.settings_voice_common_delete, c7639sQ), true, this.U, c7639sQ, 48);
            c4506gi.a();
            long j = C4506gi.c().k;
            c4506gi.a();
            IH.h(c0615Fx0.g, this.W, null, null, false, AbstractC4887i73.c(j, C8427vM.b(0.4f, C4506gi.c().k), 0L, 0L, 0L, 0L, c7639sQ, 65532), null, c7639sQ, 0, 92);
            c7639sQ.r(true);
        }
        return UG2.a;
    }
}

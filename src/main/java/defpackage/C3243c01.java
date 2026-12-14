package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Set;

/* JADX INFO: renamed from: c01, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3243c01 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ WU R;
    public final /* synthetic */ C3454cm1 S;
    public final /* synthetic */ C5398k30 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ InterfaceC0139Bi0 V;
    public final /* synthetic */ S72 W;
    public final /* synthetic */ EnumC4104fC1 X;
    public final /* synthetic */ InterfaceC0035Ai0 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ long c0;
    public final /* synthetic */ Context d0;
    public final /* synthetic */ InterfaceC6123mk1 e0;
    public final /* synthetic */ WM0 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3243c01(boolean z, String str, WU wu, C3454cm1 c3454cm1, C5398k30 c5398k30, boolean z2, InterfaceC0139Bi0 interfaceC0139Bi0, S72 s72, EnumC4104fC1 enumC4104fC1, C7121qU0 c7121qU0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, long j, Context context, InterfaceC6123mk1 interfaceC6123mk4, WM0 wm0) {
        super(3);
        this.P = z;
        this.Q = str;
        this.R = wu;
        this.S = c3454cm1;
        this.T = c5398k30;
        this.U = z2;
        this.V = interfaceC0139Bi0;
        this.W = s72;
        this.X = enumC4104fC1;
        this.Y = c7121qU0;
        this.Z = interfaceC6123mk1;
        this.a0 = interfaceC6123mk2;
        this.b0 = interfaceC6123mk3;
        this.c0 = j;
        this.d0 = context;
        this.e0 = interfaceC6123mk4;
        this.f0 = wm0;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x01eb  */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C3454cm1 c3454cm1;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        InterfaceC1967Sx1 interfaceC1967Sx1 = (InterfaceC1967Sx1) obj;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 14) == 0) {
            iIntValue |= c7639sQ.g(interfaceC1967Sx1) ? 4 : 2;
        }
        if ((iIntValue & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC3170bi1 interfaceC3170bi1L = a.l(C2527Yh1.b, interfaceC1967Sx1);
            HM1 hm1 = AbstractC8198uV2.a;
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC3172bi3.a(interfaceC3170bi1L, new C4129fI2(interfaceC1967Sx1, 8));
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i2 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z4 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z4) {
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
            Ve3.g(c7639sQ, mp, mmA);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            c7639sQ.b0(595237563);
            boolean z5 = this.P;
            String str = this.Q;
            WU wu = this.R;
            C3454cm1 c3454cm2 = this.S;
            C5398k30 c5398k30 = this.T;
            if (z5 || !AbstractC2894ag3.b(str, "home")) {
                c3454cm1 = c3454cm2;
            } else {
                c3454cm1 = c3454cm2;
                AbstractC8331v01.e(((Number) I2.f(MayaForegroundService.p7, c7639sQ).getValue()).longValue(), new C5533kZ0(wu, str, c3454cm1, c5398k30, 23), c7639sQ, 0);
            }
            c7639sQ.r(false);
            c7639sQ.b0(595257372);
            if (!AbstractC2894ag3.b(str, "play_room") && !AbstractC2894ag3.b(str, "games") && !AbstractC2894ag3.b(str, "play_match/{game}")) {
                Nh3.a(new C5533kZ0(wu, str, c3454cm1, c5398k30, 24), c7639sQ, 0);
            }
            c7639sQ.r(false);
            Set set = AbstractC8331v01.a;
            C5571kh c5571kh = (C5571kh) AbstractC5839lh.a.get(str);
            EnumC0523Fa0 enumC0523Fa0 = c5571kh != null ? c5571kh.b : null;
            C7204qm2 c7204qm2 = AbstractC6877pa0.a;
            c7639sQ.b0(-292651098);
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(423716130);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = C0835Ia0.b.m(context.getApplicationContext());
                c7639sQ.l0(objQ);
            }
            C0835Ia0 c0835Ia0 = (C0835Ia0) objQ;
            c7639sQ.r(false);
            C0939Ja0 c0939Ja0 = C0939Ja0.a;
            InterfaceC6123mk1 interfaceC6123mk1B = T03.b(C0939Ja0.d, c7639sQ);
            c7639sQ.b0(423720409);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = new EnumC0523Fa0[1];
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            A03.e(c7639sQ, new C6341na0((EnumC0523Fa0[]) objQ2, enumC0523Fa0, c0835Ia0, null), enumC0523Fa0);
            Integer numValueOf = Integer.valueOf(((Number) interfaceC6123mk1B.getValue()).intValue());
            c7639sQ.b0(423734425);
            boolean zG = c7639sQ.g(enumC0523Fa0);
            Object objQ3 = c7639sQ.Q();
            if (zG || objQ3 == c6536oI) {
                objQ3 = new C6609oa0(enumC0523Fa0, null);
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            A03.e(c7639sQ, (InterfaceC0555Fi0) objQ3, numValueOf);
            if (((Number) interfaceC6123mk1B.getValue()).intValue() < 0 || enumC0523Fa0 == null) {
                z = false;
            } else {
                c0835Ia0.getClass();
                StringBuilder sb = new StringBuilder("lock_");
                String str2 = enumC0523Fa0.O;
                sb.append(str2);
                if (!c0835Ia0.a.getBoolean(sb.toString(), false) || c0939Ja0.b(str2)) {
                    z = false;
                } else {
                    z = true;
                }
            }
            c7639sQ.r(false);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            int i3 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
            if (!z4) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            C7204qm2 c7204qm3 = AbstractC6877pa0.a;
            boolean z6 = this.U;
            AbstractC4242fi3.b(new JM1[]{c7204qm3.a(Boolean.valueOf(z || z6)), AbstractC4191fY0.a.a(this.V)}, ZF2.m(432968681, c7639sQ, new C2976b01(c3454cm1, z, z6, this.W, this.X, (C7121qU0) this.Y, this.Z, this.a0, wu, str, c5398k30, this.b0, z5, this.c0, this.d0, this.e0, this.f0)), c7639sQ, 56);
            c7639sQ.b0(-2034740680);
            if (!z || enumC0523Fa0 == null || z6) {
                z2 = true;
            } else {
                int iOrdinal = enumC0523Fa0.ordinal();
                if (iOrdinal != 0) {
                    z3 = true;
                    if (iOrdinal == 1) {
                        i = R.string.shell_common_chat;
                    } else if (iOrdinal == 2) {
                        i = R.string.shell_common_memories;
                    } else if (iOrdinal == 3) {
                        i = R.string.shell_app_facelock_this_app;
                    } else {
                        if (iOrdinal != 4) {
                            throw new C6288nN();
                        }
                        i = R.string.settings_safety_applock_what_maya;
                    }
                } else {
                    z3 = true;
                    i = R.string.shell_common_settings;
                }
                String strI = AbstractC5952m63.i(i, c7639sQ);
                c7639sQ.b0(-2034732434);
                boolean zG2 = c7639sQ.g(enumC0523Fa0);
                Object objQ4 = c7639sQ.Q();
                if (zG2 || objQ4 == c6536oI) {
                    objQ4 = new QA0(enumC0523Fa0, 9);
                    c7639sQ.l0(objQ4);
                }
                c7639sQ.r(false);
                z2 = z3;
                AbstractC0419Ea0.a(strI, enumC0523Fa0.O, (InterfaceC0035Ai0) objQ4, new XZ0(wu, str, c3454cm1, c5398k30, 15), null, null, null, null, c7639sQ, 0, 240);
            }
            AbstractC9355yo2.l(c7639sQ, false, z2, z2);
        }
        return UG2.a;
    }
}

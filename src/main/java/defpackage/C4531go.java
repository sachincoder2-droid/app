package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.Arrays;

/* JADX INFO: renamed from: go, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4531go extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC6123mk1 P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ WU R;
    public final /* synthetic */ S72 S;
    public final /* synthetic */ InterfaceC2232Vl2 T;
    public final /* synthetic */ InterfaceC2232Vl2 U;
    public final /* synthetic */ InterfaceC2232Vl2 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ C8322uy1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;
    public final /* synthetic */ InterfaceC6123mk1 e0;
    public final /* synthetic */ CG2 f0;
    public final /* synthetic */ Context g0;
    public final /* synthetic */ C8322uy1 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4531go(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C3639dU c3639dU, S72 s72, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC6123mk1 interfaceC6123mk9, InterfaceC6123mk1 interfaceC6123mk10, InterfaceC6123mk1 interfaceC6123mk11, InterfaceC6123mk1 interfaceC6123mk12, InterfaceC6123mk1 interfaceC6123mk13, CG2 cg2, Context context, C8322uy1 c8322uy2) {
        super(2);
        this.P = interfaceC6123mk1;
        this.Q = interfaceC6123mk2;
        this.R = c3639dU;
        this.S = s72;
        this.T = interfaceC6123mk3;
        this.U = interfaceC6123mk4;
        this.V = interfaceC6123mk5;
        this.W = interfaceC6123mk6;
        this.X = c8322uy1;
        this.Y = interfaceC6123mk7;
        this.Z = interfaceC6123mk8;
        this.a0 = interfaceC6123mk9;
        this.b0 = interfaceC6123mk10;
        this.c0 = interfaceC6123mk11;
        this.d0 = interfaceC6123mk12;
        this.e0 = interfaceC6123mk13;
        this.f0 = cg2;
        this.g0 = context;
        this.h0 = c8322uy2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v53, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v85 */
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        String strC;
        C2527Yh1 c2527Yh1;
        C7639sQ c7639sQ;
        C2527Yh1 c2527Yh2;
        ?? r1;
        C7639sQ c7639sQ2 = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
            c7639sQ2.V();
        } else if (((Boolean) this.P.getValue()).booleanValue()) {
            String strI = AbstractC5952m63.i(R.string.settings_voice_awareness_toggle, c7639sQ2);
            InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
            boolean zBooleanValue = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
            String strI2 = AbstractC5952m63.i(R.string.settings_voice_awareness_toggle_note, c7639sQ2);
            WU wu = this.R;
            C3639dU c3639dU = (C3639dU) wu;
            AbstractC2904ai3.k(strI, zBooleanValue, new G3(12, c3639dU, interfaceC6123mk1, this.S), strI2, null, false, "", c7639sQ2, 1572864, 48);
            c7639sQ2.b0(-1359980308);
            boolean zBooleanValue2 = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
            C6536oI c6536oI = C6536oI.Z;
            C2527Yh1 c2527Yh3 = C2527Yh1.b;
            if (zBooleanValue2) {
                c7639sQ2.r(false);
                AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh3, 12));
                int iOrdinal = ((EnumC6387nj1) this.T.getValue()).ordinal();
                if (iOrdinal == 0) {
                    c7639sQ2.b0(-1359963930);
                    InterfaceC2232Vl2 interfaceC2232Vl2 = this.U;
                    if (!AbstractC8011tn2.o((String) interfaceC2232Vl2.getValue())) {
                        c7639sQ2.b0(-1359963118);
                        strC = AbstractC5952m63.j(R.string.settings_voice_awareness_not_running_why, new Object[]{(String) interfaceC2232Vl2.getValue()}, c7639sQ2);
                        c7639sQ2.r(false);
                    } else {
                        strC = PU1.c(c7639sQ2, -1359959838, R.string.settings_voice_awareness_not_running, c7639sQ2, false);
                    }
                    c7639sQ2.r(false);
                } else if (iOrdinal == 1) {
                    strC = PU1.c(c7639sQ2, -1359956640, R.string.settings_voice_awareness_listening, c7639sQ2, false);
                } else if (iOrdinal == 2) {
                    strC = PU1.c(c7639sQ2, -1359953537, R.string.settings_voice_awareness_thinking, c7639sQ2, false);
                } else if (iOrdinal == 3) {
                    strC = PU1.c(c7639sQ2, -1359950399, R.string.settings_voice_awareness_forwarding, c7639sQ2, false);
                } else {
                    if (iOrdinal != 4) {
                        throw AbstractC3708dj.f(-1360156731, c7639sQ2, false);
                    }
                    strC = PU1.c(c7639sQ2, -1359947199, R.string.settings_voice_awareness_suppressed, c7639sQ2, false);
                }
                String str = strC;
                C4506gi c4506gi = C4506gi.a;
                c4506gi.a();
                DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ2, 0, 0, 65530);
                ZW zw = (ZW) this.V.getValue();
                c7639sQ2.b0(-1359940793);
                if (zw == null) {
                    c7639sQ = c7639sQ2;
                    c2527Yh1 = c2527Yh3;
                } else {
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh3, 4));
                    String strJ = AbstractC5952m63.j(R.string.settings_voice_awareness_last, new Object[]{zw.d.toString(), String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(zw.g)}, 1)), String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(zw.h)}, 1)), zw.c.toString(), zw.p}, c7639sQ2);
                    c4506gi.a();
                    c2527Yh1 = c2527Yh3;
                    DA2.b(strJ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ2, 0, 0, 65530);
                    c7639sQ = c7639sQ2;
                }
                c7639sQ.r(false);
                AbstractC2904ai3.f(null, c7639sQ, 0);
                AbstractC2904ai3.b(0, 2, c7639sQ, null, AbstractC5952m63.i(R.string.settings_voice_awareness_sensitivity, c7639sQ));
                float f = 8;
                AbstractC3956ef0.a(null, AbstractC8255ui.g(f), null, 0, 0, null, ZF2.m(-981741865, c7639sQ, new C2341Wn(this.W, (C3639dU) wu, this.S, this.X, this.Y, this.Z, this.a0, this.b0, this.c0)), c7639sQ, 1572912, 61);
                float f2 = 4;
                C2527Yh1 c2527Yh4 = c2527Yh1;
                String strD = PU1.d(c2527Yh4, f2, c7639sQ, R.string.settings_voice_awareness_sensitivity_note, c7639sQ);
                c4506gi.a();
                C7639sQ c7639sQ3 = c7639sQ;
                DA2.b(strD, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ3, 0, 0, 65530);
                AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh4, 14));
                AbstractC2904ai3.b(0, 2, c7639sQ3, null, AbstractC5952m63.j(R.string.settings_voice_awareness_followup, new Object[]{AbstractC0094Ax.e(this.X.h(), "s")}, c7639sQ3));
                AbstractC3956ef0.a(null, AbstractC8255ui.g(f), null, 0, 0, null, ZF2.m(-23501298, c7639sQ3, new C2341Wn(this.X, (C3639dU) wu, this.S, this.W, this.Y, this.Z, this.a0, this.b0, this.c0)), c7639sQ3, 1572912, 61);
                String strD2 = PU1.d(c2527Yh4, f2, c7639sQ3, R.string.settings_voice_awareness_followup_note, c7639sQ3);
                c4506gi.a();
                DA2.b(strD2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ3, 0, 0, 65530);
                AbstractC2904ai3.f(null, c7639sQ3, 0);
                int i = 0;
                AbstractC2904ai3.k(AbstractC5952m63.i(R.string.settings_voice_awareness_owner_only, c7639sQ3), ((Boolean) this.Y.getValue()).booleanValue(), new C2925ao(i, (C3639dU) wu, this.Y, this.W, this.Z, this.a0, this.b0, this.c0, this.X, this.S), AbstractC5952m63.i(R.string.settings_voice_awareness_owner_only_note, c7639sQ3), null, false, "", c7639sQ3, 1572864, 48);
                int i2 = 1;
                AbstractC2904ai3.k(AbstractC5952m63.i(R.string.settings_voice_awareness_mute_media, c7639sQ3), ((Boolean) this.Z.getValue()).booleanValue(), new C2925ao(i2, (C3639dU) wu, this.Z, this.W, this.Y, this.a0, this.b0, this.c0, this.X, this.S), AbstractC5952m63.i(R.string.settings_voice_awareness_mute_media_note, c7639sQ3), null, false, "", c7639sQ3, 1572864, 48);
                String strI3 = AbstractC5952m63.i(R.string.settings_voice_awareness_ambient, c7639sQ3);
                InterfaceC6123mk1 interfaceC6123mk2 = this.a0;
                int i3 = 2;
                AbstractC2904ai3.k(strI3, ((Boolean) interfaceC6123mk2.getValue()).booleanValue(), new C2925ao(i3, (C3639dU) wu, this.a0, this.W, this.Y, this.Z, this.b0, this.c0, this.X, this.S), AbstractC5952m63.i(R.string.settings_voice_awareness_ambient_note, c7639sQ3), null, false, "", c7639sQ3, 1572864, 48);
                c7639sQ3.b0(-1359786278);
                boolean zBooleanValue3 = ((Boolean) interfaceC6123mk2.getValue()).booleanValue();
                InterfaceC6123mk1 interfaceC6123mk3 = this.b0;
                if (zBooleanValue3) {
                    c2527Yh2 = c2527Yh4;
                    int i4 = 3;
                    AbstractC2904ai3.k(PU1.d(c2527Yh2, 10, c7639sQ3, R.string.settings_voice_awareness_cloud, c7639sQ3), ((Boolean) interfaceC6123mk3.getValue()).booleanValue(), new C2925ao(i4, (C3639dU) wu, this.b0, this.W, this.Y, this.Z, this.a0, this.c0, this.X, this.S), AbstractC5952m63.i(R.string.settings_voice_awareness_cloud_note, c7639sQ3), null, false, "", c7639sQ3, 1572864, 48);
                    if (((Boolean) interfaceC6123mk3.getValue()).booleanValue()) {
                        AbstractC2904ai3.a(PU1.d(c2527Yh2, f, c7639sQ3, R.string.settings_voice_awareness_cloud_warning, c7639sQ3), null, EnumC4567gx.P, c7639sQ3, 384, 2);
                    }
                    r1 = 0;
                } else {
                    c2527Yh2 = c2527Yh4;
                    r1 = 0;
                }
                c7639sQ3.r(r1);
                AbstractC2904ai3.f(null, c7639sQ3, r1);
                String strI4 = AbstractC5952m63.i(R.string.settings_voice_awareness_interjections, c7639sQ3);
                boolean zBooleanValue4 = ((Boolean) this.c0.getValue()).booleanValue();
                int i5 = 4;
                AbstractC2904ai3.k(strI4, zBooleanValue4, new C2925ao(i5, (C3639dU) wu, this.c0, this.W, this.Y, this.Z, this.a0, this.b0, this.X, this.S), AbstractC5952m63.i(((Boolean) interfaceC6123mk3.getValue()).booleanValue() ? R.string.settings_voice_awareness_interjections_note : R.string.settings_voice_awareness_interjections_needs, c7639sQ3), null, false, "", c7639sQ3, 1572864, 48);
                AbstractC2904ai3.f(null, c7639sQ3, 0);
                AbstractC2904ai3.b(0, 2, c7639sQ3, null, AbstractC5952m63.i(R.string.settings_voice_awareness_tuning, c7639sQ3));
                String strI5 = AbstractC5952m63.i(R.string.settings_voice_awareness_tuning_note, c7639sQ3);
                c4506gi.a();
                C2527Yh1 c2527Yh5 = c2527Yh2;
                DA2.b(strI5, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ3, 0, 0, 65530);
                AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh5, 6));
                C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ3, 48);
                int i6 = c7639sQ3.P;
                AB1 ab1N = c7639sQ3.n();
                InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ3, c2527Yh5);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD0 = C4962iQ.b;
                if (!(c7639sQ3.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ3.f0();
                if (c7639sQ3.O) {
                    c7639sQ3.m(c4643hD0);
                } else {
                    c7639sQ3.o0();
                }
                Ve3.g(c7639sQ3, C4962iQ.f, c3118bX1B);
                Ve3.g(c7639sQ3, C4962iQ.e, ab1N);
                MP mp = C4962iQ.g;
                if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i6))) {
                    AbstractC6494o8.n(i6, c7639sQ3, i6, mp);
                }
                Ve3.g(c7639sQ3, C4962iQ.d, interfaceC3170bi1C);
                InterfaceC6123mk1 interfaceC6123mk4 = this.d0;
                boolean z = !((Boolean) interfaceC6123mk4.getValue()).booleanValue();
                C3639dU c3639dU2 = (C3639dU) wu;
                InterfaceC6123mk1 interfaceC6123mk5 = this.e0;
                CG2 cg2 = this.f0;
                Context context = this.g0;
                AbstractC6905pf3.c(new C1509On(c3639dU2, interfaceC6123mk4, interfaceC6123mk5, cg2, context, this.W, this.X, this.Y, this.Z), null, z, null, null, null, null, null, null, ZF2.m(-1192013741, c7639sQ3, new C3698dh(interfaceC6123mk4, 1)), c7639sQ3, 805306368, 506);
                C8322uy1 c8322uy1 = this.h0;
                AbstractC6905pf3.c(new C2397Xb(c3639dU2, context, cg2, c8322uy1, interfaceC6123mk5, 1), null, false, null, null, null, null, null, null, ZF2.m(-447870646, c7639sQ3, new C7982th(1, c8322uy1)), c7639sQ3, 805306368, 510);
                c7639sQ3.r(true);
                CG2 cg3 = this.f0;
                Context context2 = this.g0;
                InterfaceC6123mk1 interfaceC6123mk6 = this.e0;
                AbstractC6905pf3.c(new C8637w8((Object) c3639dU, (Object) cg3, context2, interfaceC6123mk6, 3), null, false, null, null, null, null, null, null, WN.a, c7639sQ3, 805306368, 510);
                if (!AbstractC8011tn2.o((String) interfaceC6123mk6.getValue())) {
                    String str2 = (String) AbstractC6494o8.i(c2527Yh5, f2, c7639sQ3, interfaceC6123mk6);
                    c4506gi.a();
                    DA2.b(str2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ3, 0, 0, 65530);
                }
            } else {
                String strD3 = PU1.d(c2527Yh3, 8, c7639sQ2, R.string.settings_voice_awareness_needs, c7639sQ2);
                C4506gi.a.a();
                DA2.b(strD3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI.M(), c7639sQ2, 0, 0, 65530);
                c7639sQ2.r(false);
            }
        }
        return UG2.a;
    }
}

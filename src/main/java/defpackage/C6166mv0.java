package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: renamed from: mv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6166mv0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ C7773sv0 P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ WU W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ InterfaceC0035Ai0 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;
    public final /* synthetic */ CG2 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6166mv0(C7773sv0 c7773sv0, InterfaceC6123mk1 interfaceC6123mk1, Object obj, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, Context context, InterfaceC6123mk1 interfaceC6123mk4, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk5, boolean z, KF0 kf0, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC6123mk1 interfaceC6123mk9, CG2 cg2) {
        super(3);
        this.P = c7773sv0;
        this.Q = interfaceC6123mk1;
        this.R = obj;
        this.S = interfaceC6123mk2;
        this.T = interfaceC6123mk3;
        this.U = context;
        this.V = interfaceC6123mk4;
        this.W = c3639dU;
        this.X = interfaceC6123mk5;
        this.Y = z;
        this.Z = kf0;
        this.a0 = interfaceC6123mk6;
        this.b0 = interfaceC6123mk7;
        this.c0 = interfaceC6123mk8;
        this.d0 = interfaceC6123mk9;
        this.e0 = cg2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
            boolean zC = Ve3.c(interfaceC6123mk1);
            WU wu = this.W;
            C7773sv0 c7773sv0 = this.P;
            if (zC) {
                c7639sQ.b0(444766860);
                AbstractC3248c11.c(AbstractC5952m63.i(R.string.settings_voice_common_cancel, c7639sQ), new C8637w8(this.R, this.S, interfaceC6123mk1, this.T, 18), null, null, false, 0L, c7639sQ, 0, 60);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(903057518);
                int iC = AbstractC0094Ax.C(c7773sv0.c);
                Context context = this.U;
                switch (iC) {
                    case 0:
                        c7639sQ.b0(444829379);
                        c7639sQ.r(false);
                        break;
                    case 1:
                    case 3:
                    case 4:
                    case 5:
                        c7639sQ.b0(444778147);
                        AbstractC3248c11.c(c7773sv0.d, new C1833Rq(7, this.V, context), null, null, false, 0L, c7639sQ, 0, 60);
                        c7639sQ.r(false);
                        break;
                    case 2:
                        c7639sQ.b0(444782831);
                        AbstractC3248c11.c(c7773sv0.d, C0683Go0.f0, null, null, false, 0L, c7639sQ, 48, 60);
                        c7639sQ.r(false);
                        break;
                    case 6:
                    case 7:
                        c7639sQ.b0(444788992);
                        AbstractC3248c11.c(c7773sv0.d, new C3266c5((C3639dU) wu, this.Q, this.X, this.Y, (KF0) this.Z, this.U, this.R, this.T, this.a0, this.S), null, null, false, 0L, c7639sQ, 0, 60);
                        c7639sQ.r(false);
                        break;
                    case 8:
                        Object objG = AbstractC6494o8.g(444793604, 444795091, c7639sQ);
                        if (objG == C6300nQ.a) {
                            objG = new C1151Lb0(this.b0, 15);
                            c7639sQ.l0(objG);
                        }
                        c7639sQ.r(false);
                        AbstractC3248c11.c(c7773sv0.d, (InterfaceC0035Ai0) objG, null, null, false, 0L, c7639sQ, 48, 60);
                        c7639sQ.r(false);
                        break;
                    case 9:
                        c7639sQ.b0(904148842);
                        c7639sQ.b0(444809298);
                        InterfaceC6123mk1 interfaceC6123mk2 = this.c0;
                        String strI = ((Boolean) interfaceC6123mk2.getValue()).booleanValue() ? AbstractC5952m63.i(R.string.settings_voice_common_checking, c7639sQ) : c7773sv0.d;
                        c7639sQ.r(false);
                        AbstractC3248c11.c(strI, new C5180jE((C3639dU) wu, interfaceC6123mk2, context, this.a0), null, null, !((Boolean) interfaceC6123mk2.getValue()).booleanValue(), 0L, c7639sQ, 0, 44);
                        c7639sQ.r(false);
                        break;
                    case 10:
                        c7639sQ.b0(444802042);
                        AbstractC3248c11.c(c7773sv0.d, new C4828hv0((C3639dU) wu, context, 0), null, null, false, 0L, c7639sQ, 0, 60);
                        c7639sQ.r(false);
                        break;
                    default:
                        c7639sQ.b0(904830563);
                        c7639sQ.r(false);
                        break;
                }
                c7639sQ.r(false);
            }
            if (c7773sv0.a == EnumC8041tv0.O && !((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                InterfaceC6123mk1 interfaceC6123mk3 = this.d0;
                AbstractC3248c11.c(AbstractC5952m63.i(((Boolean) interfaceC6123mk3.getValue()).booleanValue() ? R.string.settings_voice_common_speaking : R.string.settings_voice_common_speak_test, c7639sQ), new FR((C3639dU) wu, this.d0, this.X, (Object) this.U, this.R, (Object) this.e0, this.a0, 3), null, null, !((Boolean) interfaceC6123mk3.getValue()).booleanValue(), 0L, c7639sQ, 0, 44);
            }
        }
        return UG2.a;
    }
}

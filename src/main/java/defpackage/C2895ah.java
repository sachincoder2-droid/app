package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: renamed from: ah, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2895ah extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ String U;
    public final /* synthetic */ InterfaceC2142Up0 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ WU X;
    public final /* synthetic */ InterfaceC0139Bi0 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ C8322uy1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;
    public final /* synthetic */ C8590vy1 e0;
    public final /* synthetic */ InterfaceC6123mk1 f0;
    public final /* synthetic */ InterfaceC6123mk1 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2895ah(Context context, String str, InterfaceC2142Up0 interfaceC2142Up0, Context context2, C3639dU c3639dU, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, C8590vy1 c8590vy1, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = str;
        this.V = interfaceC2142Up0;
        this.W = context2;
        this.X = c3639dU;
        this.Y = interfaceC0139Bi0;
        this.Z = interfaceC6123mk1;
        this.a0 = interfaceC6123mk2;
        this.b0 = c8322uy1;
        this.c0 = interfaceC6123mk3;
        this.d0 = interfaceC6123mk4;
        this.e0 = c8590vy1;
        this.f0 = interfaceC6123mk5;
        this.g0 = interfaceC6123mk6;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2895ah) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8590vy1 c8590vy1 = this.e0;
        return new C2895ah(this.T, this.U, this.V, this.W, (C3639dU) this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, c8590vy1, this.f0, this.g0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String strH;
        XU xu = XU.O;
        int i = this.S;
        Context context = this.T;
        if (i == 0) {
            Gg3.i(obj);
            C0772Hk1 c0772Hk1 = WD1.a;
            this.S = 1;
            obj = AbstractC5030if3.h(AbstractC5651l00.a, new TD1(null, context, this.U), this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        SD1 sd1 = (SD1) obj;
        boolean zB = AbstractC2894ag3.b(sd1, PD1.a);
        WU wu = this.X;
        if (zB) {
            AbstractC3137bb3.l(this.V, (C3639dU) wu, this.Y, this.Z, this.T, this.a0, "pin");
        } else {
            boolean z = sd1 instanceof RD1;
            C8590vy1 c8590vy1 = this.e0;
            InterfaceC6123mk1 interfaceC6123mk1 = this.c0;
            if (z) {
                ((C3046bF1) this.V).a(0);
                C8322uy1 c8322uy1 = this.b0;
                c8322uy1.i(c8322uy1.h() + 1);
                interfaceC6123mk1.setValue("");
                RD1 rd1 = (RD1) sd1;
                if (rd1.b > 0) {
                    strH = null;
                } else {
                    strH = AbstractC8765wc3.h(this.W, R.string.settings_safety_applock_wrong_left, String.valueOf(rd1.a));
                }
                this.d0.setValue(strH);
                c8590vy1.i(rd1.b);
                if (c8322uy1.h() >= 3) {
                    InterfaceC6123mk1 interfaceC6123mk2 = this.Z;
                    if (((Long) interfaceC6123mk2.getValue()) == null && C0835Ia0.b.m(context).a.getBoolean("intruder_photos", true) && AbstractC4986iW.d(context, "android.permission.CAMERA") == 0) {
                        AbstractC5030if3.f(wu, null, 0, new C2625Zg(null, interfaceC6123mk2, context), 3);
                    }
                }
            } else if (sd1 instanceof ND1) {
                interfaceC6123mk1.setValue("");
                c8590vy1.i(((ND1) sd1).a);
            } else {
                boolean z2 = sd1 instanceof QD1;
                InterfaceC6123mk1 interfaceC6123mk3 = this.f0;
                if (z2 || AbstractC2894ag3.b(sd1, OD1.a)) {
                    interfaceC6123mk1.setValue("");
                    interfaceC6123mk3.setValue(Boolean.TRUE);
                }
            }
        }
        this.g0.setValue(Boolean.FALSE);
        return UG2.a;
    }
}

package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: m82, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5961m82 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ S72 T;
    public final /* synthetic */ C7273r30 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;
    public final /* synthetic */ InterfaceC6123mk1 e0;
    public final /* synthetic */ InterfaceC6123mk1 f0;
    public final /* synthetic */ InterfaceC6123mk1 g0;
    public final /* synthetic */ InterfaceC6123mk1 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5961m82(S72 s72, C7273r30 c7273r30, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC6123mk1 interfaceC6123mk9, InterfaceC6123mk1 interfaceC6123mk10, InterfaceC6123mk1 interfaceC6123mk11, InterfaceC6123mk1 interfaceC6123mk12, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = s72;
        this.U = c7273r30;
        this.V = context;
        this.W = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
        this.Y = interfaceC6123mk3;
        this.Z = interfaceC6123mk4;
        this.a0 = interfaceC6123mk5;
        this.b0 = interfaceC6123mk6;
        this.c0 = interfaceC6123mk7;
        this.d0 = interfaceC6123mk8;
        this.e0 = interfaceC6123mk9;
        this.f0 = interfaceC6123mk10;
        this.g0 = interfaceC6123mk11;
        this.h0 = interfaceC6123mk12;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5961m82) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5961m82(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        boolean z = true;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            obj = AbstractC7301r83.d(this.T.f, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C4205fb1 c4205fb1 = (C4205fb1) obj;
        this.W.setValue(c4205fb1.H);
        this.X.setValue(c4205fb1.n);
        this.Y.setValue(c4205fb1.a0);
        this.Z.setValue(Boolean.valueOf(c4205fb1.k));
        this.a0.setValue(Boolean.valueOf(c4205fb1.v));
        C7273r30 c7273r30 = this.U;
        this.b0.setValue(Boolean.valueOf(c7273r30.a()));
        this.c0.setValue(c7273r30.d());
        C0402Dw c0402Dw = C0402Dw.a;
        Context context = this.V;
        this.d0.setValue(Boolean.valueOf(C0402Dw.h(context)));
        this.e0.setValue(Boolean.valueOf(C0402Dw.f(context)));
        try {
            z = context.getApplicationContext().getSharedPreferences("maya_update_prefs", 0).getBoolean("auto_download", true);
        } catch (Exception unused) {
        }
        this.f0.setValue(Boolean.valueOf(z));
        C4428gQ1 c4428gQ1 = C4428gQ1.a;
        this.g0.setValue(Boolean.valueOf(C4428gQ1.c(context)));
        this.h0.setValue(Boolean.TRUE);
        return UG2.a;
    }
}

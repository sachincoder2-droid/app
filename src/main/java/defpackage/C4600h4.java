package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: h4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4600h4 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C4205fb1 S;
    public InterfaceC6123mk1 T;
    public int U;
    public final /* synthetic */ S72 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4600h4(S72 s72, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = s72;
        this.W = context;
        this.X = interfaceC6123mk1;
        this.Y = interfaceC6123mk2;
        this.Z = interfaceC6123mk3;
        this.a0 = interfaceC6123mk4;
        this.b0 = interfaceC6123mk5;
        this.c0 = interfaceC6123mk6;
        this.d0 = interfaceC6123mk7;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4600h4) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4600h4(this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C4205fb1 c4205fb1;
        InterfaceC6123mk1 interfaceC6123mk1;
        XU xu = XU.O;
        int i = this.U;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC6123mk1 = this.T;
                c4205fb1 = this.S;
                Gg3.i(obj);
            }
            Boolean bool = (Boolean) obj;
            bool.getClass();
            interfaceC6123mk1.setValue(bool);
            this.c0.setValue(Boolean.valueOf(c4205fb1.y));
            this.d0.setValue(Boolean.TRUE);
            return UG2.a;
        }
        Gg3.i(obj);
        this.U = 1;
        obj = AbstractC7301r83.d(this.V.f, this);
        if (obj == xu) {
            return xu;
        }
        c4205fb1 = (C4205fb1) obj;
        this.X.setValue(Boolean.valueOf(c4205fb1.K));
        this.Y.setValue(Boolean.valueOf(c4205fb1.Z));
        this.Z.setValue(Boolean.valueOf(c4205fb1.z));
        this.a0.setValue(Boolean.valueOf(c4205fb1.x));
        C3639dU c3639dU = P82.a;
        GA0 ga0 = GA0.b0;
        this.S = c4205fb1;
        InterfaceC6123mk1 interfaceC6123mk2 = this.b0;
        this.T = interfaceC6123mk2;
        this.U = 2;
        obj = AbstractC5030if3.h(AbstractC5651l00.b, new L82(this.W, ga0, null), this);
        if (obj == xu) {
            return xu;
        }
        interfaceC6123mk1 = interfaceC6123mk2;
        Boolean bool2 = (Boolean) obj;
        bool2.getClass();
        interfaceC6123mk1.setValue(bool2);
        this.c0.setValue(Boolean.valueOf(c4205fb1.y));
        this.d0.setValue(Boolean.TRUE);
        return UG2.a;
    }
}

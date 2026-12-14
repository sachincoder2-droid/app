package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: z22, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9414z22 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ S72 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9414z22(S72 s72, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = s72;
        this.U = context;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
        this.Y = interfaceC6123mk4;
        this.Z = interfaceC6123mk5;
        this.a0 = interfaceC6123mk6;
        this.b0 = interfaceC6123mk7;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9414z22) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9414z22(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0064  */
    /* JADX WARN: Code duplicated, block: B:22:0x007d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0082  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean zBooleanValue;
        InterfaceC6123mk1 interfaceC6123mk1;
        FC0 fc0;
        XU xu = XU.O;
        int i = this.S;
        InterfaceC6123mk1 interfaceC6123mk2 = this.a0;
        S72 s72 = this.T;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i == 2) {
                    Gg3.i(obj);
                    Boolean bool = (Boolean) obj;
                    zBooleanValue = bool.booleanValue();
                    this.W.setValue(bool);
                    interfaceC6123mk1 = this.Z;
                    if (zBooleanValue) {
                        this.X.setValue(Boolean.FALSE);
                        Fh3.d(this.Y, true);
                        Fh3.c(interfaceC6123mk1, true);
                        fc0 = FC0.Q;
                        this.S = 3;
                        if (s72.L(fc0, this) == xu) {
                            return xu;
                        }
                    } else {
                        Fh3.c(interfaceC6123mk1, false);
                        this.b0.setValue(CC0.S);
                        interfaceC6123mk2.setValue(EnumC8344v3.S);
                    }
                    return UG2.a;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            interfaceC6123mk2.setValue(null);
            return UG2.a;
        }
        Gg3.i(obj);
        this.S = 1;
        if (Ue3.b(C3809e62.a(S72.g, s72.a), new C8903x72(null), this) == xu) {
            return xu;
        }
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C9146y22 c9146y22 = new C9146y22(null, this.V, s72, this.U);
        this.S = 2;
        obj = AbstractC5030if3.h(executorC8203uX, c9146y22, this);
        if (obj == xu) {
            return xu;
        }
        Boolean bool2 = (Boolean) obj;
        zBooleanValue = bool2.booleanValue();
        this.W.setValue(bool2);
        interfaceC6123mk1 = this.Z;
        if (zBooleanValue) {
            this.X.setValue(Boolean.FALSE);
            Fh3.d(this.Y, true);
            Fh3.c(interfaceC6123mk1, true);
            fc0 = FC0.Q;
            this.S = 3;
            if (s72.L(fc0, this) == xu) {
                return xu;
            }
            interfaceC6123mk2.setValue(null);
        } else {
            Fh3.c(interfaceC6123mk1, false);
            this.b0.setValue(CC0.S);
            interfaceC6123mk2.setValue(EnumC8344v3.S);
        }
        return UG2.a;
    }
}

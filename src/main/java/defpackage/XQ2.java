package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class XQ2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC6289nN0 U;
    public final /* synthetic */ InterfaceC0035Ai0 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ C8322uy1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XQ2(Context context, InterfaceC6289nN0 interfaceC6289nN0, C1833Rq c1833Rq, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, C8322uy1 c8322uy1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = interfaceC6289nN0;
        this.V = c1833Rq;
        this.W = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
        this.Y = interfaceC6123mk3;
        this.Z = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((XQ2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1 = this.X;
        return new XQ2(this.T, this.U, (C1833Rq) this.V, this.W, interfaceC6123mk1, this.Y, this.Z, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        QQ2 qq2;
        XU xu = XU.O;
        int i = this.S;
        InterfaceC6123mk1 interfaceC6123mk1 = this.Y;
        C8322uy1 c8322uy1 = this.Z;
        try {
            if (i == 0) {
                Gg3.i(obj);
                OQ2 oq2 = OQ2.a;
                Context context = this.T;
                this.S = 1;
                obj = oq2.d(context, this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            FQ2 fq2 = (FQ2) obj;
            boolean z = fq2.b;
            if (z && this.U.f().d.a(EnumC3344cN0.S)) {
                this.V.a();
            }
            this.W.setValue(Boolean.valueOf(z));
            InterfaceC6123mk1 interfaceC6123mk2 = this.X;
            if (fq2.a) {
                qq2 = z ? QQ2.P : QQ2.O;
            } else {
                qq2 = QQ2.Q;
            }
            interfaceC6123mk2.setValue(qq2);
            interfaceC6123mk1.setValue(Boolean.FALSE);
            AbstractC6494o8.o(1, c8322uy1);
            return UG2.a;
        } catch (Throwable th) {
            interfaceC6123mk1.setValue(Boolean.FALSE);
            AbstractC6494o8.o(1, c8322uy1);
            throw th;
        }
    }
}

package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: renamed from: Eu0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0499Eu0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ AbstractC1120Kt1 T;
    public final /* synthetic */ InterfaceC0035Ai0 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0499Eu0(AbstractC1120Kt1 abstractC1120Kt1, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context, List list, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = abstractC1120Kt1;
        this.U = interfaceC0035Ai0;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = context;
        this.Y = list;
        this.Z = interfaceC6123mk3;
        this.a0 = interfaceC6123mk4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0499Eu0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0499Eu0(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0091  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean zBooleanValue;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        InterfaceC6123mk1 interfaceC6123mk1 = this.W;
        InterfaceC6123mk1 interfaceC6123mk2 = this.V;
        if (i != 0) {
            if (i == 1 || i == 2) {
                Gg3.i(obj);
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            Boolean bool = (Boolean) obj;
            zBooleanValue = bool.booleanValue();
            this.Z.setValue(bool);
            interfaceC6123mk1.setValue(null);
            interfaceC6123mk2.setValue(Boolean.FALSE);
            this.a0.setValue(Boolean.valueOf(!zBooleanValue));
            if (zBooleanValue) {
                this.U.a();
            }
            return ug2;
        }
        Gg3.i(obj);
        if (!((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
            return ug2;
        }
        this.S = 1;
        if (R03.b(300L, this) == xu) {
            return xu;
        }
        do {
            AbstractC1120Kt1 abstractC1120Kt1 = this.T;
            if (!abstractC1120Kt1.i.get()) {
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C0395Du0 c0395Du0 = new C0395Du0(this.X, this.Y, null);
                this.S = 3;
                obj = AbstractC5030if3.h(executorC8203uX, c0395Du0, this);
                if (obj == xu) {
                    return xu;
                }
                Boolean bool2 = (Boolean) obj;
                zBooleanValue = bool2.booleanValue();
                this.Z.setValue(bool2);
                interfaceC6123mk1.setValue(null);
                interfaceC6123mk2.setValue(Boolean.FALSE);
                this.a0.setValue(Boolean.valueOf(!zBooleanValue));
                if (zBooleanValue) {
                    this.U.a();
                }
                return ug2;
            }
            interfaceC6123mk1.setValue(abstractC1120Kt1.h());
            this.S = 2;
        } while (R03.b(500L, this) != xu);
        return xu;
    }
}

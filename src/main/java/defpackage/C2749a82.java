package defpackage;

import android.content.Context;
import java.util.Map;

/* JADX INFO: renamed from: a82, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2749a82 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2749a82(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context) {
        super(2, interfaceC4174fU);
        this.V = context;
        this.W = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2749a82) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2749a82 c2749a82 = new C2749a82(interfaceC4174fU, this.W, this.X, this.V);
        c2749a82.U = obj;
        return c2749a82;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        InterfaceC6123mk1 interfaceC6123mk2;
        XU xu = XU.O;
        int i = this.T;
        Context context = this.V;
        try {
            try {
                if (i != 0) {
                    if (i == 1) {
                        interfaceC6123mk2 = this.S;
                        Gg3.i(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC6123mk1 = (InterfaceC6123mk1) this.U;
                        Gg3.i(obj);
                    }
                    float f = AbstractC5693l82.a;
                    interfaceC6123mk1.setValue((Map) obj);
                    return UG2.a;
                }
                Gg3.i(obj);
                WU wu = (WU) this.U;
                interfaceC6123mk2 = this.W;
                this.U = wu;
                this.S = interfaceC6123mk2;
                this.T = 1;
                obj = AbstractC5030if3.h(AbstractC5651l00.b, new V82(context, null), this);
                if (obj == xu) {
                    return xu;
                }
                float f2 = AbstractC5693l82.a;
                interfaceC6123mk2.setValue((Map) obj);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
        }
        InterfaceC6123mk1 interfaceC6123mk3 = this.X;
        C3639dU c3639dU = P82.a;
        this.U = interfaceC6123mk3;
        this.S = null;
        this.T = 2;
        Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new M82(context, null), this);
        if (objH == xu) {
            return xu;
        }
        interfaceC6123mk1 = interfaceC6123mk3;
        obj = objH;
        float f3 = AbstractC5693l82.a;
        interfaceC6123mk1.setValue((Map) obj);
        return UG2.a;
    }
}

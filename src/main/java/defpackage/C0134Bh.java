package defpackage;

import android.content.Context;
import com.getmaya.android.agentic.HunterSttNative;

/* JADX INFO: renamed from: Bh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0134Bh extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0134Bh(Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = context;
        this.W = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
        this.Y = interfaceC6123mk3;
        this.Z = interfaceC6123mk4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0134Bh) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0134Bh c0134Bh = new C0134Bh(this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
        c0134Bh.U = obj;
        return c0134Bh;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        Object nu1;
        Object nu2;
        XU xu = XU.O;
        int i = this.T;
        Context context = this.V;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.U;
            this.W.setValue(AbstractC3553d83.c(context));
            this.U = wu;
            InterfaceC6123mk1 interfaceC6123mk2 = this.X;
            this.S = interfaceC6123mk2;
            this.T = 1;
            Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new EM2(context, null), this);
            if (objH == xu) {
                return xu;
            }
            interfaceC6123mk1 = interfaceC6123mk2;
            obj = objH;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC6123mk1 = this.S;
            Gg3.i(obj);
        }
        interfaceC6123mk1.setValue((CM2) obj);
        try {
            nu1 = Boolean.valueOf(HunterSttNative.INSTANCE.getAvailable());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        this.Y.setValue((Boolean) nu1);
        try {
            C9561zb0 c9561zb0 = C9561zb0.a;
            C9561zb0.e(context);
            nu2 = Boolean.valueOf(C9561zb0.d());
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        Object obj3 = Boolean.FALSE;
        if (nu2 instanceof NU1) {
            nu2 = obj3;
        }
        this.Z.setValue((Boolean) nu2);
        return UG2.a;
    }
}

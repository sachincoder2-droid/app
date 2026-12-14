package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: renamed from: uA1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8113uA1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C5124j2 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ WU d0;
    public final /* synthetic */ InterfaceC6123mk1 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8113uA1(C5124j2 c5124j2, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, WU wu, InterfaceC6123mk1 interfaceC6123mk9, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5124j2;
        this.U = context;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
        this.Y = interfaceC6123mk4;
        this.Z = interfaceC6123mk5;
        this.a0 = interfaceC6123mk6;
        this.b0 = interfaceC6123mk7;
        this.c0 = interfaceC6123mk8;
        this.d0 = wu;
        this.e0 = interfaceC6123mk9;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8113uA1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8113uA1(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objR;
        XU xu = XU.O;
        int i = this.S;
        InterfaceC6123mk1 interfaceC6123mk1 = this.X;
        InterfaceC6123mk1 interfaceC6123mk2 = this.W;
        C5124j2 c5124j2 = this.T;
        if (i == 0) {
            Gg3.i(obj);
            String string = AbstractC5868ln2.s0((String) this.V.getValue()).toString();
            String str = (String) interfaceC6123mk2.getValue();
            String str2 = (String) interfaceC6123mk1.getValue();
            this.S = 1;
            objR = c5124j2.r(string, str, str2, this);
            if (objR == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            objR = ((OU1) obj).O;
        }
        Ma3.c(this.Y, false);
        boolean z = !(objR instanceof NU1);
        Context context = this.U;
        InterfaceC6123mk1 interfaceC6123mk3 = this.c0;
        if (z) {
            this.Z.setValue(Boolean.FALSE);
            interfaceC6123mk2.setValue("");
            interfaceC6123mk1.setValue("");
            this.a0.setValue("");
            this.b0.setValue(Boolean.valueOf(c5124j2.i()));
            interfaceC6123mk3.setValue(AbstractC8765wc3.h(context, R.string.toolsui_pc_pw_changed_in, new Object[0]));
            Ma3.j(this.d0, c5124j2, this.e0);
        } else {
            interfaceC6123mk3.setValue(Ma3.k(objR, AbstractC8765wc3.h(context, R.string.toolsui_pc_code_failed, new Object[0])));
        }
        return UG2.a;
    }
}

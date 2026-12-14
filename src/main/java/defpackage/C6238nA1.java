package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: renamed from: nA1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6238nA1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ NR1 T;
    public final /* synthetic */ C5124j2 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ WU X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6238nA1(NR1 nr1, C5124j2 c5124j2, Context context, InterfaceC6123mk1 interfaceC6123mk1, WU wu, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = nr1;
        this.U = c5124j2;
        this.V = context;
        this.W = interfaceC6123mk1;
        this.X = wu;
        this.Y = interfaceC6123mk2;
        this.Z = interfaceC6123mk3;
        this.a0 = interfaceC6123mk4;
        this.b0 = interfaceC6123mk5;
        this.c0 = interfaceC6123mk6;
        this.d0 = interfaceC6123mk7;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C6238nA1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6238nA1(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            if (((Boolean) this.W.getValue()).booleanValue()) {
                Ma3.j(this.X, this.U, this.Y);
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        do {
            this.Z.setValue(Boolean.valueOf(this.T.B instanceof C0922Iw));
            InterfaceC6123mk1 interfaceC6123mk1 = this.a0;
            Jf3 jf3 = this.T.B;
            C1130Kw c1130Kw = jf3 instanceof C1130Kw ? (C1130Kw) jf3 : null;
            interfaceC6123mk1.setValue(Boolean.valueOf(c1130Kw != null && c1130Kw.f));
            this.b0.setValue(Boolean.valueOf(!(this.T.B instanceof C0922Iw) && this.T.p()));
            this.c0.setValue(Boolean.valueOf(this.T.X));
            boolean zI = this.U.i();
            if (zI != ((Boolean) this.W.getValue()).booleanValue()) {
                this.W.setValue(Boolean.valueOf(zI));
                if (zI) {
                    this.d0.setValue(AbstractC8765wc3.h(this.V, R.string.toolsui_pc_linked_done, new Object[0]));
                    Ma3.j(this.X, this.U, this.Y);
                } else if (this.U.d) {
                    this.d0.setValue(AbstractC8765wc3.h(this.V, R.string.toolsui_pc_pw_changed_signin, new Object[0]));
                    this.U.d = false;
                }
            }
            this.S = 1;
        } while (R03.b(1000L, this) != xu);
        return xu;
    }
}

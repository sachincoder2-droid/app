package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: renamed from: vA1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8381vA1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ C5124j2 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ WU b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8381vA1(boolean z, C5124j2 c5124j2, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, WU wu, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = z;
        this.U = c5124j2;
        this.V = context;
        this.W = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
        this.Y = interfaceC6123mk3;
        this.Z = interfaceC6123mk4;
        this.a0 = interfaceC6123mk5;
        this.b0 = wu;
        this.c0 = interfaceC6123mk6;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8381vA1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8381vA1(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objK;
        XU xu = XU.O;
        int i = this.S;
        C5124j2 c5124j2 = this.U;
        if (i == 0) {
            Gg3.i(obj);
            boolean z = this.T;
            InterfaceC6123mk1 interfaceC6123mk1 = this.X;
            InterfaceC6123mk1 interfaceC6123mk2 = this.W;
            if (z) {
                String string = AbstractC5868ln2.s0((String) interfaceC6123mk2.getValue()).toString();
                String str = (String) interfaceC6123mk1.getValue();
                this.S = 1;
                C8289uq0 c8289uq0 = C5124j2.f;
                objK = c5124j2.p(string, str, null, this);
                if (objK == xu) {
                    return xu;
                }
            } else {
                String string2 = AbstractC5868ln2.s0((String) interfaceC6123mk2.getValue()).toString();
                String str2 = (String) interfaceC6123mk1.getValue();
                this.S = 2;
                objK = c5124j2.k(string2, str2, this);
                if (objK == xu) {
                    return xu;
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            objK = ((OU1) obj).O;
        }
        Ma3.c(this.Y, false);
        boolean z2 = !(objK instanceof NU1);
        Context context = this.V;
        InterfaceC6123mk1 interfaceC6123mk3 = this.a0;
        if (z2) {
            this.Z.setValue(Boolean.valueOf(c5124j2.i()));
            interfaceC6123mk3.setValue(AbstractC8765wc3.h(context, R.string.toolsui_pc_linked_done, new Object[0]));
            Ma3.j(this.b0, c5124j2, this.c0);
        } else {
            interfaceC6123mk3.setValue(Ma3.k(objK, AbstractC8765wc3.h(context, R.string.toolsui_pc_couldnt_link, new Object[0])));
        }
        return UG2.a;
    }
}

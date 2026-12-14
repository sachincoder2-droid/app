package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: renamed from: aN1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2810aN1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C5124j2 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ InterfaceC0035Ai0 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2810aN1(C5124j2 c5124j2, String str, String str2, Context context, KZ0 kz0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5124j2;
        this.U = str;
        this.V = str2;
        this.W = context;
        this.X = kz0;
        this.Y = interfaceC6123mk1;
        this.Z = interfaceC6123mk2;
        this.a0 = interfaceC6123mk3;
        this.b0 = interfaceC6123mk4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2810aN1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1 = this.Z;
        return new C2810aN1(this.T, this.U, this.V, this.W, (KZ0) this.X, this.Y, interfaceC6123mk1, this.a0, this.b0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objN;
        XU xu = XU.O;
        int i = this.S;
        boolean z = true;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            C8289uq0 c8289uq0 = C5124j2.f;
            objN = this.T.n(this.U, this.V, null, this);
            if (objN == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            objN = ((OU1) obj).O;
        }
        Boolean bool = Boolean.FALSE;
        this.Y.setValue(bool);
        boolean z2 = !(objN instanceof NU1);
        Context context = this.W;
        InterfaceC6123mk1 interfaceC6123mk1 = this.Z;
        if (z2) {
            interfaceC6123mk1.setValue(AbstractC8765wc3.h(context, R.string.toolsui_pc_linked, new Object[0]));
            this.X.a();
        } else {
            Throwable thA = OU1.a(objN);
            PN0 pn0 = thA instanceof PN0 ? (PN0) thA : null;
            int i2 = pn0 != null ? pn0.O : 0;
            interfaceC6123mk1.setValue(i2 != 0 ? AbstractC7896tN0.b(i2) : AbstractC8765wc3.h(context, R.string.toolsui_pc_couldnt_link_qr, new Object[0]));
            if (i2 != 13 && i2 != 12 && i2 != 11 && i2 != 10) {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            InterfaceC6123mk1 interfaceC6123mk2 = this.a0;
            interfaceC6123mk2.setValue(boolValueOf);
            if (!((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                this.b0.setValue(bool);
            }
        }
        return UG2.a;
    }
}

package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: yb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9295yb2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ String U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ C3064bK W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9295yb2(C3064bK c3064bK, InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        super(2, interfaceC4174fU);
        this.U = str;
        this.V = context;
        this.W = c3064bK;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9295yb2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9295yb2 c9295yb2 = new C9295yb2(this.W, interfaceC4174fU, this.V, this.U);
        c9295yb2.T = obj;
        return c9295yb2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        String str = this.U;
        C3064bK c3064bK = this.W;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C0217Cb2 c0217Cb2 = C0217Cb2.a;
                Context context = this.V;
                this.S = 1;
                obj = C0217Cb2.a(c3064bK, this, context, str);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            nu1 = (C8223ub2) obj;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Throwable thA = OU1.a(nu1);
        if (thA != null) {
            nu1 = new C8223ub2(c3064bK.b, str, new C3136bb2(3, "Something went wrong on the phone", AbstractC6079mb1.e("The publish did not finish (", thA.getClass().getSimpleName(), "). Try again."), false));
        }
        C8223ub2 c8223ub2 = (C8223ub2) nu1;
        File file = AbstractC3806e6.a;
        C3136bb2 c3136bb2 = c8223ub2.c;
        boolean z = c3136bb2.a;
        StringBuilder sb = new StringBuilder("SITES ui publish name=");
        sb.append(str);
        sb.append(" good=");
        sb.append(z);
        sb.append(" result=\"");
        AbstractC0094Ax.z(sb, c3136bb2.b, "\"");
        C2544Yl2 c2544Yl2 = C0217Cb2.b;
        c2544Yl2.getClass();
        c2544Yl2.j(null, c8223ub2);
        return UG2.a;
    }
}

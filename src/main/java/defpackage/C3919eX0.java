package defpackage;

import android.content.Context;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: eX0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3919eX0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ FT T;
    public final /* synthetic */ XS U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3919eX0(FT ft, XS xs, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = ft;
        this.U = xs;
        this.V = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3919eX0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3919eX0(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            return UG2.a;
        }
        Gg3.i(obj);
        List listSingletonList = Collections.singletonList(new Long(this.U.a));
        this.S = 1;
        FT ft = this.T;
        ft.getClass();
        if (AbstractC5030if3.h(AbstractC5651l00.b, new C9259yT(ft, listSingletonList, null), this) == xu) {
            return xu;
        }
        C3639dU c3639dU = MW0.a;
        this.S = 2;
        if (MW0.c(this.V, this) == xu) {
            return xu;
        }
        return UG2.a;
    }
}

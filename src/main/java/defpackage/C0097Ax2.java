package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Ax2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0097Ax2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0097Ax2(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0097Ax2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0097Ax2(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C1556Oy2 c1556Oy2 = C1556Oy2.a;
            this.S = 1;
            C7419rb2 c7419rb2 = new C7419rb2("echo maya-check", 14);
            obj = c1556Oy2.p(this.T, "/data/data/com.termux/files/home", 12, "echo maya-check", C2248Vp2.o0, c7419rb2, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}

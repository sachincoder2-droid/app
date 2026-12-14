package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class BF1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ List U;
    public final /* synthetic */ F00 V;
    public final /* synthetic */ C5730lH1 W;
    public final /* synthetic */ String X;
    public final /* synthetic */ C9224yK0 Y;
    public final /* synthetic */ C8322uy1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BF1(List list, F00 f00, C5730lH1 c5730lH1, String str, C9224yK0 c9224yK0, C8322uy1 c8322uy1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = list;
        this.V = f00;
        this.W = c5730lH1;
        this.X = str;
        this.Y = c9224yK0;
        this.Z = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((BF1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        BF1 bf1 = new BF1(this.U, this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
        bf1.T = obj;
        return bf1;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003a  */
    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX WARN: Code duplicated, block: B:30:0x0066  */
    /* JADX WARN: Code duplicated, block: B:32:0x0069  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        F00 f00;
        int i;
        C8322uy1 c8322uy1;
        E00 e00;
        XU xu = XU.O;
        int i2 = this.S;
        List list = this.U;
        try {
            if (i2 == 0) {
                Gg3.i(obj);
                if (!list.isEmpty()) {
                    C9224yK0 c9224yK0 = this.Y;
                    int size = list.size() - 1;
                    this.S = 1;
                    if (C9224yK0.f(c9224yK0, size, this) == xu) {
                        return xu;
                    }
                }
                f00 = this.V;
                if (f00 != null) {
                    i = f00.c;
                } else {
                    i = 0;
                }
                if (i > 0) {
                    this.W.z(this.X);
                }
                c8322uy1 = this.Z;
                if (c8322uy1.h() >= 0 && list.size() > c8322uy1.h()) {
                    e00 = (E00) AbstractC6552oM.S(list);
                    if (e00 == null && !e00.b) {
                        C7190qj0.b(C7190qj0.a, EnumC8377v92.m0, 0.0f, 6);
                    }
                }
                c8322uy1.i(list.size());
                return UG2.a;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        } catch (Throwable unused) {
        }
        f00 = this.V;
        if (f00 != null) {
            i = f00.c;
        } else {
            i = 0;
        }
        if (i > 0) {
            this.W.z(this.X);
        }
        c8322uy1 = this.Z;
        if (c8322uy1.h() >= 0) {
            e00 = (E00) AbstractC6552oM.S(list);
            if (e00 == null && !e00.b) {
                C7190qj0.b(C7190qj0.a, EnumC8377v92.m0, 0.0f, 6);
            }
        }
        c8322uy1.i(list.size());
        return UG2.a;
    }
}

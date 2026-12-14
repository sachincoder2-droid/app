package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: gE2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4381gE2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ EnumC5159j9 T;
    public final /* synthetic */ C5183jE2 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ boolean W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4381gE2(EnumC5159j9 enumC5159j9, C5183jE2 c5183jE2, String str, boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = enumC5159j9;
        this.U = c5183jE2;
        this.V = str;
        this.W = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4381gE2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4381gE2(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                int iOrdinal = this.T.ordinal();
                if (iOrdinal == 0) {
                    C5183jE2 c5183jE2 = this.U;
                    String str = this.V;
                    boolean z = this.W;
                    this.S = 1;
                    if (C5183jE2.b(c5183jE2, str, z, this) == xu) {
                        return xu;
                    }
                } else if (iOrdinal == 1) {
                    C5183jE2 c5183jE3 = this.U;
                    EnumC5159j9 enumC5159j9 = EnumC5159j9.R;
                    this.S = 2;
                    if (C5183jE2.a(c5183jE3, enumC5159j9, this) == xu) {
                        return xu;
                    }
                } else if (iOrdinal == 2) {
                    C5183jE2 c5183jE4 = this.U;
                    EnumC5159j9 enumC5159j10 = EnumC5159j9.S;
                    this.S = 3;
                    if (C5183jE2.a(c5183jE4, enumC5159j10, this) == xu) {
                        return xu;
                    }
                }
            } else {
                if (i != 1 && i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            String strH = AbstractC1329Mu.h("Analysis beech me ruk gayi: ", e2.getMessage());
            String str2 = this.U.k;
            if (str2 != null) {
                this.U.d.e(str2, "failed", strH);
            }
            this.U.k = null;
            this.U.i.i(Boolean.FALSE, this.V, strH);
        }
        return UG2.a;
    }
}

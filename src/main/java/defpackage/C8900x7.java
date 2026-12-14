package defpackage;

import java.util.List;

/* JADX INFO: renamed from: x7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8900x7 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C7131qW2 T;
    public final /* synthetic */ C5495kP2 U;
    public final /* synthetic */ H7 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8900x7(C7131qW2 c7131qW2, C5495kP2 c5495kP2, H7 h7, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c7131qW2;
        this.U = c5495kP2;
        this.V = h7;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C8900x7 c8900x7 = (C8900x7) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c8900x7.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8900x7 c8900x7 = new C8900x7(this.T, this.U, this.V, interfaceC4174fU);
        c8900x7.S = obj;
        return c8900x7;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        for (C5495kP2 c5495kP2 : (List) this.T.Q) {
            try {
                c5495kP2.b.close();
                InterfaceC0145Bj2 interfaceC0145Bj2 = c5495kP2.c;
                if (interfaceC0145Bj2 != null) {
                    interfaceC0145Bj2.close();
                }
            } catch (Throwable unused) {
            }
        }
        if (this.U != null && !this.V.t0) {
            try {
                this.U.b.a();
            } catch (Throwable unused2) {
            }
        }
        return UG2.a;
    }
}

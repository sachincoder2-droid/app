package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ES extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ES(C4357g9 c4357g9, List list, boolean z, boolean z2, int i) {
        super(2);
        this.T = c4357g9;
        this.U = list;
        this.Q = z;
        this.R = z2;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.S | 1);
                boolean z = this.R;
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.U;
                AbstractC6384ni3.b((FS) this.T, this.Q, z, interfaceC0035Ai0, (C7639sQ) obj, iE);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.S | 1);
                boolean z2 = this.Q;
                boolean z3 = this.R;
                AbstractC9264yU0.h((C4357g9) this.T, (List) this.U, z2, z3, (C7639sQ) obj, iE2);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ES(FS fs, boolean z, boolean z2, InterfaceC0035Ai0 interfaceC0035Ai0, int i) {
        super(2);
        this.T = fs;
        this.Q = z;
        this.R = z2;
        this.U = interfaceC0035Ai0;
        this.S = i;
    }
}

package androidx.compose.foundation.selection;

import androidx.compose.foundation.d;
import defpackage.AbstractC1329Mu;
import defpackage.C1703Qj1;
import defpackage.C2527Yh1;
import defpackage.C6058mW1;
import defpackage.C6300nQ;
import defpackage.C7639sQ;
import defpackage.EnumC2767aC2;
import defpackage.HH0;
import defpackage.InterfaceC0035Ai0;
import defpackage.InterfaceC0659Gi0;
import defpackage.InterfaceC2598Yz0;
import defpackage.InterfaceC3170bi1;

/* JADX INFO: loaded from: classes.dex */
public final class c extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ InterfaceC2598Yz0 P;
    public final /* synthetic */ EnumC2767aC2 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ C6058mW1 S;
    public final /* synthetic */ InterfaceC0035Ai0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(InterfaceC2598Yz0 interfaceC2598Yz0, EnumC2767aC2 enumC2767aC2, boolean z, C6058mW1 c6058mW1, InterfaceC0035Ai0 interfaceC0035Ai0) {
        super(3);
        this.P = interfaceC2598Yz0;
        this.Q = enumC2767aC2;
        this.R = z;
        this.S = c6058mW1;
        this.T = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        ((Number) obj3).intValue();
        c7639sQ.b0(-1525724089);
        Object objQ = c7639sQ.Q();
        if (objQ == C6300nQ.a) {
            objQ = AbstractC1329Mu.a(c7639sQ);
        }
        C1703Qj1 c1703Qj1 = (C1703Qj1) objQ;
        InterfaceC3170bi1 interfaceC3170bi1K = d.a(C2527Yh1.b, c1703Qj1, this.P).k(new TriStateToggleableElement(this.Q, c1703Qj1, null, this.R, this.S, this.T));
        c7639sQ.r(false);
        return interfaceC3170bi1K;
    }
}

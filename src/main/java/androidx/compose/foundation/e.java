package androidx.compose.foundation;

import defpackage.C6060mX;
import defpackage.C7639sQ;
import defpackage.Ch3;
import defpackage.EnumC1855Rv1;
import defpackage.HH0;
import defpackage.InterfaceC0659Gi0;
import defpackage.InterfaceC3170bi1;
import defpackage.X02;

/* JADX INFO: loaded from: classes.dex */
public final class e extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ X02 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ C6060mX R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ boolean T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(X02 x02, boolean z, C6060mX c6060mX, boolean z2, boolean z3) {
        super(3);
        this.P = x02;
        this.Q = z;
        this.R = c6060mX;
        this.S = z2;
        this.T = z3;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        ((Number) obj3).intValue();
        c7639sQ.b0(1478351300);
        X02 x02 = this.P;
        boolean z = this.Q;
        C6060mX c6060mX = this.R;
        boolean z2 = this.S;
        boolean z3 = this.T;
        InterfaceC3170bi1 interfaceC3170bi1K = Ch3.c(new ScrollSemanticsElement(x02, z, c6060mX, z2, z3), x02, z3 ? EnumC1855Rv1.O : EnumC1855Rv1.P, z2, z, c6060mX, x02.c, c7639sQ).k(new ScrollingLayoutElement(this.P, this.Q, this.T));
        c7639sQ.r(false);
        return interfaceC3170bi1K;
    }
}

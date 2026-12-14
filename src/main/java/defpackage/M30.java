package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class M30 extends AbstractC4710hU {
    public N30 R;
    public Iterator S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ N30 V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M30(N30 n30, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = n30;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return this.V.b(0, this, null);
    }
}

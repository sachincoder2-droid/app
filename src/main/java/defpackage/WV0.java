package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class WV0 extends AbstractC4710hU {
    public Object R;
    public Collection S;
    public Iterator T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C4719hW0 V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WV0(C4719hW0 c4719hW0, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = c4719hW0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return this.V.d(null, this);
    }
}

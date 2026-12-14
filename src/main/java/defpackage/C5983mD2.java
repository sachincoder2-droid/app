package defpackage;

import java.util.Iterator;

/* JADX INFO: renamed from: mD2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5983mD2 extends AbstractC4710hU {
    public C6787pD2 R;
    public Iterator S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C6787pD2 U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5983mD2(C6787pD2 c6787pD2, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.U = c6787pD2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        return this.U.i(null, this);
    }
}

package defpackage;

import java.io.Serializable;

/* JADX INFO: renamed from: nX0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6329nX0 extends AbstractC4710hU {
    public Object R;
    public Object S;
    public Serializable T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C9544zX0 V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6329nX0(C9544zX0 c9544zX0, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = c9544zX0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return this.V.f(null, this);
    }
}

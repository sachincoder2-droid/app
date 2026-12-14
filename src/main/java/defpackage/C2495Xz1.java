package defpackage;

import java.util.Iterator;

/* JADX INFO: renamed from: Xz1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2495Xz1 extends AbstractC4710hU {
    public C5434kA1 R;
    public Iterator S;
    public boolean T;
    public long U;
    public /* synthetic */ Object V;
    public final /* synthetic */ C5434kA1 W;
    public int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2495Xz1(C5434kA1 c5434kA1, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.W = c5434kA1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.V = obj;
        this.X |= Integer.MIN_VALUE;
        return C5434kA1.d(this.W, false, this);
    }
}

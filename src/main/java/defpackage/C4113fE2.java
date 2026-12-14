package defpackage;

import java.io.Serializable;

/* JADX INFO: renamed from: fE2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4113fE2 extends AbstractC4710hU {
    public C5183jE2 R;
    public String S;
    public Object T;
    public Object U;
    public Serializable V;
    public boolean W;
    public /* synthetic */ Object X;
    public final /* synthetic */ C5183jE2 Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4113fE2(C5183jE2 c5183jE2, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Y = c5183jE2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return C5183jE2.b(this.Y, null, false, this);
    }
}

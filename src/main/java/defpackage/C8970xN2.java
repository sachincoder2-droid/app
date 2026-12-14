package defpackage;

import java.util.concurrent.Future;

/* JADX INFO: renamed from: xN2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8970xN2 extends AbstractC4710hU {
    public C9238yN2 R;
    public Future S;
    public long T;
    public long U;
    public long V;
    public long W;
    public /* synthetic */ Object X;
    public final /* synthetic */ C9238yN2 Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8970xN2(C9238yN2 c9238yN2, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Y = c9238yN2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.u(0L, this);
    }
}

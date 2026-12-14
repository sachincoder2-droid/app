package defpackage;

import java.io.File;
import java.io.Serializable;

/* JADX INFO: renamed from: pI2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6807pI2 extends AbstractC4710hU {
    public C8682wI2 R;
    public Object S;
    public File T;
    public Serializable U;
    public Throwable V;
    public int W;
    public /* synthetic */ Object X;
    public final /* synthetic */ C8682wI2 Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6807pI2(C8682wI2 c8682wI2, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Y = c8682wI2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return C8682wI2.a(this.Y, null, this);
    }
}

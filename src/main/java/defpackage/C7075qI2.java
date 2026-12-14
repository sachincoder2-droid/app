package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: qI2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7075qI2 extends AbstractC4710hU {
    public C8682wI2 R;
    public File S;
    public Context T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C8682wI2 V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7075qI2(C8682wI2 c8682wI2, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = c8682wI2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return C8682wI2.b(this.V, null, null, this);
    }
}

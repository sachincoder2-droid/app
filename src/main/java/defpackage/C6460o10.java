package defpackage;

import java.io.File;

/* JADX INFO: renamed from: o10, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6460o10 extends AbstractC4710hU {
    public C6996q10 R;
    public File S;
    public String T;
    public String U;
    public /* synthetic */ Object V;
    public final /* synthetic */ C6996q10 W;
    public int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6460o10(C6996q10 c6996q10, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.W = c6996q10;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.V = obj;
        this.X |= Integer.MIN_VALUE;
        return C6996q10.e(this.W, null, null, null, this);
    }
}

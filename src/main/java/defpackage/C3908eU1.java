package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: eU1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3908eU1 extends AbstractC4710hU {
    public Object R;
    public Object S;
    public List T;
    public StringBuilder U;
    public List V;
    public Iterator W;
    public P12 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ C4176fU1 Z;
    public int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3908eU1(C4176fU1 c4176fU1, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Z = c4176fU1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.Y = obj;
        this.a0 |= Integer.MIN_VALUE;
        return C4176fU1.b(this.Z, null, this);
    }
}

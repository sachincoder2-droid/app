package defpackage;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class YR2 extends AbstractC4710hU {
    public C4705hS2 R;
    public Object S;
    public Serializable T;
    public Iterator U;
    public int V;
    public int W;
    public /* synthetic */ Object X;
    public final /* synthetic */ C4705hS2 Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YR2(C4705hS2 c4705hS2, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Y = c4705hS2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.g(null, this);
    }
}

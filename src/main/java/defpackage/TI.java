package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class TI extends AbstractC4710hU {
    public ZI R;
    public Object S;
    public Object T;
    public Object U;
    public Iterator V;
    public String W;
    public /* synthetic */ Object X;
    public final /* synthetic */ ZI Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TI(ZI zi, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Y = zi;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.m(null, this);
    }
}

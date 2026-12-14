package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class I02 extends AbstractC4710hU {
    public Object R;
    public Object S;
    public List T;
    public StringBuilder U;
    public List V;
    public Iterator W;
    public P12 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ J02 Z;
    public int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I02(J02 j02, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Z = j02;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.Y = obj;
        this.a0 |= Integer.MIN_VALUE;
        return J02.b(this.Z, null, this);
    }
}

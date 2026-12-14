package defpackage;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: renamed from: mV0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6053mV0 extends AbstractC4710hU {
    public C8732wV0 R;
    public String S;
    public Object T;
    public Object U;
    public Object V;
    public Serializable W;
    public Iterator X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ C8732wV0 Z;
    public int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6053mV0(C8732wV0 c8732wV0, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Z = c8732wV0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.Y = obj;
        this.a0 |= Integer.MIN_VALUE;
        return this.Z.c(null, null, null, this);
    }
}

package defpackage;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: renamed from: kD1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5446kD1 extends AbstractC4710hU {
    public C6518oD1 R;
    public String S;
    public Serializable T;
    public Object U;
    public Serializable V;
    public Iterator W;
    public C7321rD1 X;
    public String Y;
    public Iterator Z;
    public int a0;
    public int b0;
    public boolean c0;
    public /* synthetic */ Object d0;
    public final /* synthetic */ C6518oD1 e0;
    public int f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5446kD1(C6518oD1 c6518oD1, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.e0 = c6518oD1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.d0 = obj;
        this.f0 |= Integer.MIN_VALUE;
        return this.e0.b(null, 0, null, false, this);
    }
}

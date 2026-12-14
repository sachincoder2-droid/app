package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: gn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4528gn0 extends AbstractC4710hU {
    public C6670on0 R;
    public Object S;
    public Object T;
    public Serializable U;
    public String V;
    public C5230jQ1 W;
    public LinkedHashSet X;
    public Iterator Y;
    public C5461kH0 Z;
    public long a0;
    public int b0;
    public /* synthetic */ Object c0;
    public final /* synthetic */ C6670on0 d0;
    public int e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4528gn0(C6670on0 c6670on0, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.d0 = c6670on0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.c0 = obj;
        this.e0 |= Integer.MIN_VALUE;
        return this.d0.e(null, null, 0L, this);
    }
}

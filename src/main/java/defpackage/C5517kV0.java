package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: kV0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5517kV0 extends AbstractC4710hU {
    public C8732wV0 R;
    public Object S;
    public List T;
    public Serializable U;
    public ArrayList V;
    public Iterator W;
    public Serializable X;
    public String Y;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ C8732wV0 b0;
    public int c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5517kV0(C8732wV0 c8732wV0, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.b0 = c8732wV0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.a0 = obj;
        this.c0 |= Integer.MIN_VALUE;
        return this.b0.a(null, null, this);
    }
}

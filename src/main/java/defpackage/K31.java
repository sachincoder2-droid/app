package defpackage;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class K31 extends AbstractC4710hU {
    public C6734p21 R;
    public Bitmap S;
    public Context T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C6734p21 V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K31(C6734p21 c6734p21, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.V = c6734p21;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return this.V.a(null, this);
    }
}

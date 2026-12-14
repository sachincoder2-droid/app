package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class E31 extends AbstractC4710hU {
    public Object R;
    public Object S;
    public Object T;
    public MayaForegroundService U;
    public long V;
    public /* synthetic */ Object W;
    public final /* synthetic */ I31 X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E31(I31 i31, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.X = i31;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.n(null, this);
    }
}

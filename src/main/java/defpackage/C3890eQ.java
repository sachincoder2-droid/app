package defpackage;

/* JADX INFO: renamed from: eQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3890eQ extends AbstractC4710hU {
    public ScrollCaptureCallbackC4426gQ R;
    public Object S;
    public C2765aC0 T;
    public int U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ ScrollCaptureCallbackC4426gQ X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3890eQ(ScrollCaptureCallbackC4426gQ scrollCaptureCallbackC4426gQ, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.X = scrollCaptureCallbackC4426gQ;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        return ScrollCaptureCallbackC4426gQ.a(this.X, null, null, this);
    }
}

package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TT1 {
    public final C0466Em a;
    public final C2944as2 b;
    public final C4031ex c;
    public final C4031ex d;
    public C3229bx e;
    public C3229bx f;
    public boolean g = false;
    public InterfaceFutureC7364rO0 h;

    public TT1(C0466Em c0466Em, C2944as2 c2944as2) {
        this.a = c0466Em;
        this.b = c2944as2;
        final int i = 0;
        this.c = Kf3.i(new InterfaceC3496cx(this) { // from class: ST1
            public final /* synthetic */ TT1 P;

            {
                this.P = this;
            }

            @Override // defpackage.InterfaceC3496cx
            public final Object s(C3229bx c3229bx) {
                switch (i) {
                    case 0:
                        this.P.e = c3229bx;
                        return "CaptureCompleteFuture";
                    default:
                        this.P.f = c3229bx;
                        return "RequestCompleteFuture";
                }
            }
        });
        final int i2 = 1;
        this.d = Kf3.i(new InterfaceC3496cx(this) { // from class: ST1
            public final /* synthetic */ TT1 P;

            {
                this.P = this;
            }

            @Override // defpackage.InterfaceC3496cx
            public final Object s(C3229bx c3229bx) {
                switch (i2) {
                    case 0:
                        this.P.e = c3229bx;
                        return "CaptureCompleteFuture";
                    default:
                        this.P.f = c3229bx;
                        return "RequestCompleteFuture";
                }
            }
        });
    }

    public final void a() {
        Re3.f("The callback can only complete once.", !this.d.P.isDone());
        this.f.b(null);
    }
}

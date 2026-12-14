package defpackage;

/* JADX INFO: renamed from: jx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5369jx implements InterfaceC3496cx {
    public final /* synthetic */ int O;
    public final /* synthetic */ C6173mx P;

    public /* synthetic */ C5369jx(C6173mx c6173mx, int i) {
        this.O = i;
        this.P = c6173mx;
    }

    @Override // defpackage.InterfaceC3496cx
    public final Object s(final C3229bx c3229bx) {
        switch (this.O) {
            case 0:
                final C6173mx c6173mx = this.P;
                c6173mx.getClass();
                final int i = 0;
                c6173mx.d.execute(new Runnable() { // from class: lx
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case 0:
                                c6173mx.b(c3229bx);
                                break;
                            default:
                                c6173mx.b(c3229bx);
                                break;
                        }
                    }
                });
                return "addCaptureRequestOptions";
            default:
                final C6173mx c6173mx2 = this.P;
                c6173mx2.getClass();
                final int i2 = 1;
                c6173mx2.d.execute(new Runnable() { // from class: lx
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i2) {
                            case 0:
                                c6173mx2.b(c3229bx);
                                break;
                            default:
                                c6173mx2.b(c3229bx);
                                break;
                        }
                    }
                });
                return "clearCaptureRequestOptions";
        }
    }
}

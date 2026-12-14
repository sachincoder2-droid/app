package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class QX implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ SX P;

    public /* synthetic */ QX(SX sx, int i) {
        this.O = i;
        this.P = sx;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                SX sx = this.P;
                sx.getClass();
                try {
                    sx.e.get();
                    SX.m.decrementAndGet();
                    SX.l.get();
                    sx.toString();
                    return;
                } catch (Exception e) {
                    sx.toString();
                    synchronized (sx.a) {
                        throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", sx, Boolean.valueOf(sx.c), Integer.valueOf(sx.b)), e);
                    }
                }
            case 1:
                this.P.a();
                return;
            default:
                this.P.b();
                return;
        }
    }

    public /* synthetic */ QX(SX sx, String str) {
        this.O = 0;
        this.P = sx;
    }
}

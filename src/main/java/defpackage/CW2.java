package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class CW2 implements Runnable {
    public final DW2 O;
    public final C3382cW2 P;

    public CW2(DW2 dw2, C3382cW2 c3382cW2) {
        this.O = dw2;
        this.P = c3382cW2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.O.d) {
            try {
                if (((CW2) this.O.b.remove(this.P)) != null) {
                    BW2 bw2 = (BW2) this.O.c.remove(this.P);
                    if (bw2 != null) {
                        C3382cW2 c3382cW2 = this.P;
                        C3655dY c3655dY = (C3655dY) bw2;
                        Ki3 ki3W = Ki3.w();
                        Objects.toString(c3382cW2);
                        ki3W.getClass();
                        c3655dY.V.execute(new RunnableC3387cY(c3655dY, 0));
                    }
                } else {
                    Ki3 ki3W2 = Ki3.w();
                    Objects.toString(this.P);
                    ki3W2.getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

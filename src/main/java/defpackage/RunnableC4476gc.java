package defpackage;

import android.view.Choreographer;
import android.view.Display;
import android.view.View;

/* JADX INFO: renamed from: gc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC4476gc implements InterfaceC6546oK1, InterfaceC7917tS1, Runnable, Choreographer.FrameCallback {
    public static long U;
    public final View O;
    public boolean Q;
    public boolean S;
    public long T;
    public final C8266uk1 P = new C8266uk1(new C6010mK1[16]);
    public final Choreographer R = Choreographer.getInstance();

    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    public RunnableC4476gc(View view) {
        float refreshRate;
        this.O = view;
        if (U == 0) {
            Display display = view.getDisplay();
            if (!view.isInEditMode() && display != null) {
                refreshRate = display.getRefreshRate();
                refreshRate = refreshRate < 30.0f ? 60.0f : refreshRate;
            }
            U = (long) (1000000000 / refreshRate);
        }
    }

    @Override // defpackage.InterfaceC6546oK1
    public final void a(C6010mK1 c6010mK1) {
        this.P.c(c6010mK1);
        if (this.Q) {
            return;
        }
        this.Q = true;
        this.O.post(this);
    }

    @Override // defpackage.InterfaceC7917tS1
    public final void b() {
        this.S = true;
    }

    @Override // defpackage.InterfaceC7917tS1
    public final void c() {
    }

    @Override // defpackage.InterfaceC7917tS1
    public final void d() {
        this.S = false;
        this.O.removeCallbacks(this);
        this.R.removeFrameCallback(this);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (this.S) {
            this.T = j;
            this.O.post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8266uk1 c8266uk1 = this.P;
        if (c8266uk1.l() || !this.Q || !this.S || this.O.getWindowVisibility() != 0) {
            this.Q = false;
            return;
        }
        long j = this.T + U;
        C4873i5 c4873i5 = new C4873i5();
        c4873i5.a = j;
        boolean z = false;
        while (c8266uk1.m() && !z) {
            if (c4873i5.h() <= 0 || ((C6010mK1) c8266uk1.O[0]).b(c4873i5)) {
                z = true;
            } else {
                c8266uk1.o(0);
            }
        }
        if (z) {
            this.R.postFrameCallback(this);
        } else {
            this.Q = false;
        }
    }
}

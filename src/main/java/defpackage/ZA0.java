package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public final class ZA0 implements Runnable, InterfaceC7486rq1, View.OnAttachStateChangeListener {
    public WindowInsets O;
    public final int P;
    public final C7930tV2 Q;
    public boolean R;
    public boolean S;
    public C7127qV2 T;

    public ZA0(C7930tV2 c7930tV2) {
        this.P = !c7930tV2.s ? 1 : 0;
        this.Q = c7930tV2;
    }

    public final C7127qV2 a(View view, C7127qV2 c7127qV2) {
        this.T = c7127qV2;
        C7930tV2 c7930tV2 = this.Q;
        c7930tV2.getClass();
        C6591oV2 c6591oV2 = c7127qV2.a;
        c7930tV2.q.f(Fg3.f(c6591oV2.f(8)));
        if (this.R) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.S) {
            c7930tV2.r.f(Fg3.f(c6591oV2.f(8)));
            C7930tV2.a(c7930tV2, c7127qV2);
        }
        return c7930tV2.s ? C7127qV2.b : c7127qV2;
    }

    public final void b(C3378cV2 c3378cV2) {
        this.R = false;
        this.S = false;
        C7127qV2 c7127qV2 = this.T;
        if (c3378cV2.a.a() != 0 && c7127qV2 != null) {
            C7930tV2 c7930tV2 = this.Q;
            c7930tV2.getClass();
            C6591oV2 c6591oV2 = c7127qV2.a;
            c7930tV2.r.f(Fg3.f(c6591oV2.f(8)));
            c7930tV2.q.f(Fg3.f(c6591oV2.f(8)));
            C7930tV2.a(c7930tV2, c7127qV2);
        }
        this.T = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.R) {
            this.R = false;
            this.S = false;
            C7127qV2 c7127qV2 = this.T;
            if (c7127qV2 != null) {
                C7930tV2 c7930tV2 = this.Q;
                c7930tV2.getClass();
                c7930tV2.r.f(Fg3.f(c7127qV2.a.f(8)));
                C7930tV2.a(c7930tV2, c7127qV2);
                this.T = null;
            }
        }
    }
}

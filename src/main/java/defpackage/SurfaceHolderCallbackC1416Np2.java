package defpackage;

import android.util.Size;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.util.Objects;

/* JADX INFO: renamed from: Np2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class SurfaceHolderCallbackC1416Np2 implements SurfaceHolder.Callback {
    public Size O;
    public C1105Kp2 P;
    public C1105Kp2 Q;
    public C8379vA R;
    public Size S;
    public boolean T = false;
    public boolean U = false;
    public final /* synthetic */ C1520Op2 V;

    public SurfaceHolderCallbackC1416Np2(C1520Op2 c1520Op2) {
        this.V = c1520Op2;
    }

    public final boolean a() {
        C1520Op2 c1520Op2 = this.V;
        Surface surface = c1520Op2.e.getHolder().getSurface();
        if (this.T || this.P == null || !Objects.equals(this.O, this.S)) {
            return false;
        }
        C8379vA c8379vA = this.R;
        C1105Kp2 c1105Kp2 = this.P;
        Objects.requireNonNull(c1105Kp2);
        c1105Kp2.b(surface, AbstractC4986iW.i(c1520Op2.e.getContext()), new C2281Vy(c8379vA, 4));
        this.T = true;
        c1520Op2.d = true;
        c1520Op2.f();
        return true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.S = new Size(i2, i3);
        a();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        C1105Kp2 c1105Kp2;
        if (!this.U || (c1105Kp2 = this.Q) == null) {
            return;
        }
        c1105Kp2.d();
        c1105Kp2.i.b(null);
        this.Q = null;
        this.U = false;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        if (this.T) {
            C1105Kp2 c1105Kp2 = this.P;
            if (c1105Kp2 != null) {
                Objects.toString(c1105Kp2);
                this.P.k.a();
            }
        } else {
            C1105Kp2 c1105Kp3 = this.P;
            if (c1105Kp3 != null) {
                Objects.toString(c1105Kp3);
                this.P.d();
            }
        }
        this.U = true;
        C1105Kp2 c1105Kp4 = this.P;
        if (c1105Kp4 != null) {
            this.Q = c1105Kp4;
        }
        this.T = false;
        this.P = null;
        this.R = null;
        this.S = null;
        this.O = null;
    }
}

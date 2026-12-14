package defpackage;

/* JADX INFO: renamed from: ai1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2902ai1 implements InterfaceC4458gY {
    public C3639dU P;
    public int Q;
    public AbstractC2902ai1 S;
    public AbstractC2902ai1 T;
    public C0480Ep1 U;
    public AbstractC0472En1 V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public boolean a0;
    public AbstractC2902ai1 O = this;
    public int R = -1;

    public final WU E0() {
        C3639dU c3639dU = this.P;
        if (c3639dU != null) {
            return c3639dU;
        }
        C3639dU c3639dUD = AbstractC8746wY2.d(((C6608oa) S03.i(this)).getCoroutineContext().H(new XD0((SD0) ((C6608oa) S03.i(this)).getCoroutineContext().N(Rg3.X))));
        this.P = c3639dUD;
        return c3639dUD;
    }

    public boolean F0() {
        return !(this instanceof C1063Kf0);
    }

    public void G0() {
        if (!(!this.a0)) {
            Cf3.d("node attached multiple times");
            throw null;
        }
        if (!(this.V != null)) {
            Cf3.d("attach invoked on a node without a coordinator");
            throw null;
        }
        this.a0 = true;
        this.Y = true;
    }

    public void H0() {
        if (!this.a0) {
            Cf3.d("Cannot detach a node that is not attached");
            throw null;
        }
        if (!(!this.Y)) {
            Cf3.d("Must run runAttachLifecycle() before markAsDetached()");
            throw null;
        }
        if (!(!this.Z)) {
            Cf3.d("Must run runDetachLifecycle() before markAsDetached()");
            throw null;
        }
        this.a0 = false;
        C3639dU c3639dU = this.P;
        if (c3639dU != null) {
            AbstractC8746wY2.f(c3639dU, new XL0("The Modifier.Node was detached", 1));
            this.P = null;
        }
    }

    public void I0() {
    }

    public void J0() {
    }

    public void K0() {
    }

    public void L0() {
        if (this.a0) {
            K0();
        } else {
            Cf3.d("reset() called on an unattached node");
            throw null;
        }
    }

    public void M0() {
        if (!this.a0) {
            Cf3.d("Must run markAsAttached() prior to runAttachLifecycle");
            throw null;
        }
        if (!this.Y) {
            Cf3.d("Must run runAttachLifecycle() only once after markAsAttached()");
            throw null;
        }
        this.Y = false;
        I0();
        this.Z = true;
    }

    public void N0() {
        if (!this.a0) {
            Cf3.d("node detached multiple times");
            throw null;
        }
        if (!(this.V != null)) {
            Cf3.d("detach invoked on a node without a coordinator");
            throw null;
        }
        if (!this.Z) {
            Cf3.d("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
            throw null;
        }
        this.Z = false;
        J0();
    }

    public void O0(AbstractC2902ai1 abstractC2902ai1) {
        this.O = abstractC2902ai1;
    }

    public void P0(AbstractC0472En1 abstractC0472En1) {
        this.V = abstractC0472En1;
    }
}

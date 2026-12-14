package defpackage;

/* JADX INFO: renamed from: jY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5260jY extends AbstractC2902ai1 {
    public final int b0 = AbstractC0576Fn1.f(this);
    public AbstractC2902ai1 c0;

    @Override // defpackage.AbstractC2902ai1
    public final void G0() {
        super.G0();
        for (AbstractC2902ai1 abstractC2902ai1 = this.c0; abstractC2902ai1 != null; abstractC2902ai1 = abstractC2902ai1.T) {
            abstractC2902ai1.P0(this.V);
            if (!abstractC2902ai1.a0) {
                abstractC2902ai1.G0();
            }
        }
    }

    @Override // defpackage.AbstractC2902ai1
    public final void H0() {
        for (AbstractC2902ai1 abstractC2902ai1 = this.c0; abstractC2902ai1 != null; abstractC2902ai1 = abstractC2902ai1.T) {
            abstractC2902ai1.H0();
        }
        super.H0();
    }

    @Override // defpackage.AbstractC2902ai1
    public final void L0() {
        super.L0();
        for (AbstractC2902ai1 abstractC2902ai1 = this.c0; abstractC2902ai1 != null; abstractC2902ai1 = abstractC2902ai1.T) {
            abstractC2902ai1.L0();
        }
    }

    @Override // defpackage.AbstractC2902ai1
    public final void M0() {
        for (AbstractC2902ai1 abstractC2902ai1 = this.c0; abstractC2902ai1 != null; abstractC2902ai1 = abstractC2902ai1.T) {
            abstractC2902ai1.M0();
        }
        super.M0();
    }

    @Override // defpackage.AbstractC2902ai1
    public final void N0() {
        super.N0();
        for (AbstractC2902ai1 abstractC2902ai1 = this.c0; abstractC2902ai1 != null; abstractC2902ai1 = abstractC2902ai1.T) {
            abstractC2902ai1.N0();
        }
    }

    @Override // defpackage.AbstractC2902ai1
    public final void O0(AbstractC2902ai1 abstractC2902ai1) {
        this.O = abstractC2902ai1;
        for (AbstractC2902ai1 abstractC2902ai2 = this.c0; abstractC2902ai2 != null; abstractC2902ai2 = abstractC2902ai2.T) {
            abstractC2902ai2.O0(abstractC2902ai1);
        }
    }

    @Override // defpackage.AbstractC2902ai1
    public final void P0(AbstractC0472En1 abstractC0472En1) {
        this.V = abstractC0472En1;
        for (AbstractC2902ai1 abstractC2902ai1 = this.c0; abstractC2902ai1 != null; abstractC2902ai1 = abstractC2902ai1.T) {
            abstractC2902ai1.P0(abstractC0472En1);
        }
    }

    public final void Q0(InterfaceC4458gY interfaceC4458gY) {
        AbstractC2902ai1 abstractC2902ai1 = ((AbstractC2902ai1) interfaceC4458gY).O;
        if (abstractC2902ai1 != interfaceC4458gY) {
            AbstractC2902ai1 abstractC2902ai2 = interfaceC4458gY instanceof AbstractC2902ai1 ? (AbstractC2902ai1) interfaceC4458gY : null;
            AbstractC2902ai1 abstractC2902ai3 = abstractC2902ai2 != null ? abstractC2902ai2.S : null;
            if (abstractC2902ai1 != this.O || !AbstractC2894ag3.b(abstractC2902ai3, this)) {
                throw new IllegalStateException("Cannot delegate to an already delegated node".toString());
            }
            return;
        }
        if (!(!abstractC2902ai1.a0)) {
            Cf3.d("Cannot delegate to an already attached node");
            throw null;
        }
        abstractC2902ai1.O0(this.O);
        int i = this.Q;
        int iG = AbstractC0576Fn1.g(abstractC2902ai1);
        abstractC2902ai1.Q = iG;
        int i2 = this.Q;
        int i3 = iG & 2;
        if (i3 != 0 && (i2 & 2) != 0 && !(this instanceof BI0)) {
            Cf3.d("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + abstractC2902ai1);
            throw null;
        }
        abstractC2902ai1.T = this.c0;
        this.c0 = abstractC2902ai1;
        abstractC2902ai1.S = this;
        S0(iG | i2, false);
        if (this.a0) {
            if (i3 == 0 || (i & 2) != 0) {
                P0(this.V);
            } else {
                C8711wQ c8711wQ = S03.h(this).k0;
                this.O.P0(null);
                c8711wQ.o();
            }
            abstractC2902ai1.G0();
            abstractC2902ai1.M0();
            AbstractC0576Fn1.a(abstractC2902ai1);
        }
    }

    public final void R0(InterfaceC4458gY interfaceC4458gY) {
        AbstractC2902ai1 abstractC2902ai1 = null;
        for (AbstractC2902ai1 abstractC2902ai2 = this.c0; abstractC2902ai2 != null; abstractC2902ai2 = abstractC2902ai2.T) {
            if (abstractC2902ai2 == interfaceC4458gY) {
                boolean z = abstractC2902ai2.a0;
                if (z) {
                    C2431Xj1 c2431Xj1 = AbstractC0576Fn1.a;
                    if (!z) {
                        Cf3.d("autoInvalidateRemovedNode called on unattached node");
                        throw null;
                    }
                    AbstractC0576Fn1.b(abstractC2902ai2, -1, 2);
                    abstractC2902ai2.N0();
                    abstractC2902ai2.H0();
                }
                abstractC2902ai2.O0(abstractC2902ai2);
                abstractC2902ai2.R = 0;
                if (abstractC2902ai1 == null) {
                    this.c0 = abstractC2902ai2.T;
                } else {
                    abstractC2902ai1.T = abstractC2902ai2.T;
                }
                abstractC2902ai2.T = null;
                abstractC2902ai2.S = null;
                int i = this.Q;
                int iG = AbstractC0576Fn1.g(this);
                S0(iG, true);
                if (this.a0 && (i & 2) != 0 && (iG & 2) == 0) {
                    C8711wQ c8711wQ = S03.h(this).k0;
                    this.O.P0(null);
                    c8711wQ.o();
                    return;
                }
                return;
            }
            abstractC2902ai1 = abstractC2902ai2;
        }
        throw new IllegalStateException(("Could not find delegate: " + interfaceC4458gY).toString());
    }

    public final void S0(int i, boolean z) {
        AbstractC2902ai1 abstractC2902ai1;
        int i2 = this.Q;
        this.Q = i;
        if (i2 != i) {
            AbstractC2902ai1 abstractC2902ai2 = this.O;
            if (abstractC2902ai2 == this) {
                this.R = i;
            }
            if (this.a0) {
                AbstractC2902ai1 abstractC2902ai3 = this;
                while (abstractC2902ai3 != null) {
                    i |= abstractC2902ai3.Q;
                    abstractC2902ai3.Q = i;
                    if (abstractC2902ai3 == abstractC2902ai2) {
                        break;
                    } else {
                        abstractC2902ai3 = abstractC2902ai3.S;
                    }
                }
                if (z && abstractC2902ai3 == abstractC2902ai2) {
                    i = AbstractC0576Fn1.g(abstractC2902ai2);
                    abstractC2902ai2.Q = i;
                }
                int i3 = i | ((abstractC2902ai3 == null || (abstractC2902ai1 = abstractC2902ai3.T) == null) ? 0 : abstractC2902ai1.R);
                while (abstractC2902ai3 != null) {
                    i3 |= abstractC2902ai3.Q;
                    abstractC2902ai3.R = i3;
                    abstractC2902ai3 = abstractC2902ai3.S;
                }
            }
        }
    }
}

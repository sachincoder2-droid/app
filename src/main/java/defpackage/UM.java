package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class UM implements PU, Serializable {
    public final PU O;
    public final NU P;

    public UM(PU pu, NU nu) {
        this.O = pu;
        this.P = nu;
    }

    @Override // defpackage.PU
    public final Object C(Object obj, InterfaceC0555Fi0 interfaceC0555Fi0) {
        return interfaceC0555Fi0.j(this.O.C(obj, interfaceC0555Fi0), this.P);
    }

    @Override // defpackage.PU
    public final PU H(PU pu) {
        return AbstractC1743Qt1.b(this, pu);
    }

    @Override // defpackage.PU
    public final NU N(OU ou) {
        UM um = this;
        while (true) {
            NU nuN = um.P.N(ou);
            if (nuN != null) {
                return nuN;
            }
            PU pu = um.O;
            if (!(pu instanceof UM)) {
                return pu.N(ou);
            }
            um = (UM) pu;
        }
    }

    public final boolean equals(Object obj) {
        boolean zB;
        if (this != obj) {
            if (!(obj instanceof UM)) {
                return false;
            }
            UM um = (UM) obj;
            um.getClass();
            int i = 2;
            UM um2 = um;
            int i2 = 2;
            while (true) {
                PU pu = um2.O;
                um2 = pu instanceof UM ? (UM) pu : null;
                if (um2 == null) {
                    break;
                }
                i2++;
            }
            UM um3 = this;
            while (true) {
                PU pu2 = um3.O;
                um3 = pu2 instanceof UM ? (UM) pu2 : null;
                if (um3 == null) {
                    break;
                }
                i++;
            }
            if (i2 != i) {
                return false;
            }
            UM um4 = this;
            while (true) {
                NU nu = um4.P;
                if (!AbstractC2894ag3.b(um.N(nu.getKey()), nu)) {
                    zB = false;
                    break;
                }
                PU pu3 = um4.O;
                if (!(pu3 instanceof UM)) {
                    NU nu2 = (NU) pu3;
                    zB = AbstractC2894ag3.b(um.N(nu2.getKey()), nu2);
                    break;
                }
                um4 = (UM) pu3;
            }
            if (!zB) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.PU
    public final PU f0(OU ou) {
        NU nu = this.P;
        NU nuN = nu.N(ou);
        PU pu = this.O;
        if (nuN != null) {
            return pu;
        }
        PU puF0 = pu.f0(ou);
        if (puF0 == pu) {
            return this;
        }
        return puF0 == O50.O ? nu : new UM(puF0, nu);
    }

    public final int hashCode() {
        return this.P.hashCode() + this.O.hashCode();
    }

    public final String toString() {
        return AbstractC6079mb1.g(new StringBuilder("["), (String) C("", C1777Rc.a0), ']');
    }
}

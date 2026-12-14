package defpackage;

/* JADX INFO: renamed from: Es2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0493Es2 {
    public final String a;

    public AbstractC0493Es2(String str) {
        this.a = str;
    }

    public final EnumC3746ds2 a() {
        if (equals(C8031ts2.b)) {
            return EnumC3746ds2.Q;
        }
        if (equals(C0389Ds2.b)) {
            return EnumC3746ds2.R;
        }
        if (equals(C7495rs2.b)) {
            return EnumC3746ds2.S;
        }
        if (this instanceof C9371ys2) {
            return EnumC3746ds2.T;
        }
        if (equals(C0181Bs2.b)) {
            return EnumC3746ds2.U;
        }
        boolean zEquals = equals(C8299us2.b) ? true : equals(C9103xs2.b) ? true : equals(C5352js2.b) ? true : equals(C8835ws2.b);
        EnumC3746ds2 enumC3746ds2 = EnumC3746ds2.V;
        if (!zEquals) {
            boolean z = this instanceof C8567vs2;
            EnumC3746ds2 enumC3746ds3 = EnumC3746ds2.P;
            if (z) {
                int iC = AbstractC0094Ax.C(((C8567vs2) this).b);
                if (iC != 0 && iC != 1 && iC != 2 && iC != 3) {
                    if (iC != 4 && iC != 5) {
                        throw new C6288nN();
                    }
                }
            } else {
                if (equals(C6692os2.b)) {
                    return EnumC3746ds2.W;
                }
                if (equals(C9639zs2.b) ? true : equals(C6156ms2.b)) {
                    return EnumC3746ds2.O;
                }
                if (!(equals(C5888ls2.b) ? true : equals(C5085is2.b) ? true : equals(C6960ps2.b) ? true : equals(C7228qs2.b) ? true : equals(C6424ns2.b) ? true : equals(C5620ks2.b) ? true : equals(C0285Cs2.b) ? true : equals(C7763ss2.b) ? true : equals(C0077As2.b))) {
                    throw new C6288nN();
                }
            }
            return enumC3746ds3;
        }
        return enumC3746ds2;
    }

    public final boolean b() {
        if (equals(C8299us2.b) ? true : equals(C9103xs2.b) ? true : equals(C5352js2.b) ? true : equals(C8835ws2.b) ? true : this instanceof C8567vs2 ? true : equals(C5085is2.b) ? true : equals(C6960ps2.b) ? true : equals(C7228qs2.b) ? true : equals(C6424ns2.b)) {
            return true;
        }
        return equals(C8031ts2.b);
    }
}

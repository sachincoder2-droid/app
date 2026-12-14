package defpackage;

/* JADX INFO: renamed from: sM1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7625sM1 extends AbstractC2481Xw implements InterfaceC2777aF0 {
    public final boolean U;

    public AbstractC7625sM1(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.U = (i & 2) == 2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC7625sM1) {
            AbstractC7625sM1 abstractC7625sM1 = (AbstractC7625sM1) obj;
            return e().equals(abstractC7625sM1.e()) && this.R.equals(abstractC7625sM1.R) && this.S.equals(abstractC7625sM1.S) && AbstractC2894ag3.b(this.P, abstractC7625sM1.P);
        }
        if (obj instanceof InterfaceC2777aF0) {
            return obj.equals(f());
        }
        return false;
    }

    public final RE0 f() {
        if (this.U) {
            return this;
        }
        RE0 re0 = this.O;
        if (re0 != null) {
            return re0;
        }
        RE0 re0C = c();
        this.O = re0C;
        return re0C;
    }

    public final int hashCode() {
        return this.S.hashCode() + AbstractC9355yo2.d(e().hashCode() * 31, this.R, 31);
    }

    public final String toString() {
        RE0 re0F = f();
        return re0F != this ? re0F.toString() : NK.h(new StringBuilder("property "), this.R, " (Kotlin reflection is not available)");
    }
}

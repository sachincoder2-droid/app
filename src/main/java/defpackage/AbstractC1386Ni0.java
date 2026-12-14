package defpackage;

/* JADX INFO: renamed from: Ni0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1386Ni0 extends AbstractC2481Xw implements InterfaceC1282Mi0, RE0, InterfaceC0347Di0 {
    public final int U;
    public final int V;

    public AbstractC1386Ni0(int i, Class cls, String str, String str2, int i2) {
        this(i, i2, cls, C2377Ww.O, str, str2);
    }

    @Override // defpackage.InterfaceC1282Mi0
    public final int b() {
        return this.U;
    }

    @Override // defpackage.AbstractC2481Xw
    public final RE0 c() {
        DQ1.a.getClass();
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1386Ni0) {
            AbstractC1386Ni0 abstractC1386Ni0 = (AbstractC1386Ni0) obj;
            return this.R.equals(abstractC1386Ni0.R) && this.S.equals(abstractC1386Ni0.S) && this.V == abstractC1386Ni0.V && this.U == abstractC1386Ni0.U && AbstractC2894ag3.b(this.P, abstractC1386Ni0.P) && AbstractC2894ag3.b(e(), abstractC1386Ni0.e());
        }
        if (!(obj instanceof AbstractC1386Ni0)) {
            return false;
        }
        RE0 re0 = this.O;
        if (re0 == null) {
            c();
            this.O = this;
            re0 = this;
        }
        return obj.equals(re0);
    }

    public final int hashCode() {
        return this.S.hashCode() + AbstractC9355yo2.d(e() == null ? 0 : e().hashCode() * 31, this.R, 31);
    }

    public final String toString() {
        RE0 re0 = this.O;
        if (re0 == null) {
            c();
            this.O = this;
            re0 = this;
        }
        if (re0 != this) {
            return re0.toString();
        }
        String str = this.R;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : AbstractC6079mb1.e("function ", str, " (Kotlin reflection is not available)");
    }

    public AbstractC1386Ni0(int i, int i2, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.U = i;
        this.V = 0;
    }
}

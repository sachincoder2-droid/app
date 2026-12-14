package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class FP0 extends AbstractC7442rg0 {
    public final LS1 T;

    public FP0(LS1 ls1) {
        this.T = ls1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FP0) {
            return AbstractC2894ag3.b(this.T, ((FP0) obj).T);
        }
        return false;
    }

    public final int hashCode() {
        return this.T.hashCode();
    }

    public final String toString() {
        return "LoadedFontFamily(typeface=" + this.T + ')';
    }
}

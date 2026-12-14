package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class IB0 extends OB0 {
    public final String a;

    public IB0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof IB0) && AbstractC2894ag3.b(this.a, ((IB0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Installed(label="), this.a, ")");
    }
}

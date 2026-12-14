package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class UF1 extends XF1 {
    public final String a;

    public UF1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UF1) && AbstractC2894ag3.b(this.a, ((UF1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Refused(error="), this.a, ")");
    }
}

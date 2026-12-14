package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class PO2 extends VO2 {
    public final String a;

    public PO2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PO2) && AbstractC2894ag3.b(this.a, ((PO2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("AlreadySent(line="), this.a, ")");
    }
}

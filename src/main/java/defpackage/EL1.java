package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class EL1 extends AbstractC2889af3 {
    public final String a;

    public EL1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EL1) && AbstractC2894ag3.b(this.a, ((EL1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Refused(reason="), this.a, ")");
    }
}

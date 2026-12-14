package defpackage;

/* JADX INFO: renamed from: cr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3472cr extends AbstractC4811hr {
    public final String a;

    public C3472cr(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3472cr) && AbstractC2894ag3.b(this.a, ((C3472cr) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Equation(text="), this.a, ")");
    }
}

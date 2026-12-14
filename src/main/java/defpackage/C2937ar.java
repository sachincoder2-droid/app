package defpackage;

/* JADX INFO: renamed from: ar, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2937ar extends AbstractC4811hr {
    public final String a;

    public C2937ar(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2937ar) && AbstractC2894ag3.b(this.a, ((C2937ar) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Bullet(text="), this.a, ")");
    }
}

package defpackage;

/* JADX INFO: renamed from: fr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4275fr extends AbstractC4811hr {
    public final String a;
    public final String b;

    public C4275fr(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4275fr)) {
            return false;
        }
        C4275fr c4275fr = (C4275fr) obj;
        return AbstractC2894ag3.b(this.a, c4275fr.a) && AbstractC2894ag3.b(this.b, c4275fr.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shape(kind=");
        sb.append(this.a);
        sb.append(", label=");
        return NK.h(sb, this.b, ")");
    }
}

package defpackage;

/* JADX INFO: renamed from: qA0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7041qA0 extends AbstractC8780wf3 {
    public final String a;
    public final String b;

    public C7041qA0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7041qA0)) {
            return false;
        }
        C7041qA0 c7041qA0 = (C7041qA0) obj;
        return AbstractC2894ag3.b(this.a, c7041qA0.a) && AbstractC2894ag3.b(this.b, c7041qA0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refused(error=");
        sb.append(this.a);
        sb.append(", reason=");
        return NK.h(sb, this.b, ")");
    }
}

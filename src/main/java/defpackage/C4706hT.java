package defpackage;

/* JADX INFO: renamed from: hT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4706hT {
    public final String a;
    public final String b;

    public C4706hT(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4706hT)) {
            return false;
        }
        C4706hT c4706hT = (C4706hT) obj;
        return AbstractC2894ag3.b(this.a, c4706hT.a) && AbstractC2894ag3.b(this.b, c4706hT.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Prompt(system=");
        sb.append(this.a);
        sb.append(", user=");
        return NK.h(sb, this.b, ")");
    }
}

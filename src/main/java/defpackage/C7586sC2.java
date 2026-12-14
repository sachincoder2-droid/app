package defpackage;

/* JADX INFO: renamed from: sC2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7586sC2 {
    public final String a;
    public final String b;

    public /* synthetic */ C7586sC2(String str) {
        this(str, "error");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7586sC2)) {
            return false;
        }
        C7586sC2 c7586sC2 = (C7586sC2) obj;
        return AbstractC2894ag3.b(this.a, c7586sC2.a) && AbstractC2894ag3.b(this.b, c7586sC2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refusal(message=");
        sb.append(this.a);
        sb.append(", reason=");
        return NK.h(sb, this.b, ")");
    }

    public C7586sC2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}

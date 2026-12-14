package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class FG0 {
    public final boolean a;
    public final String b;

    public FG0(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FG0)) {
            return false;
        }
        FG0 fg0 = (FG0) obj;
        return this.a == fg0.a && AbstractC2894ag3.b(this.b, fg0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TestResult(ok=");
        sb.append(this.a);
        sb.append(", message=");
        return NK.h(sb, this.b, ")");
    }
}

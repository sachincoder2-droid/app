package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class T7 {
    public final boolean a;
    public final String b;

    public T7(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T7)) {
            return false;
        }
        T7 t7 = (T7) obj;
        return this.a == t7.a && AbstractC2894ag3.b(this.b, t7.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TestResult(ok=");
        sb.append(this.a);
        sb.append(", detail=");
        return NK.h(sb, this.b, ")");
    }
}

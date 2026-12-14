package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class JY {
    public final C3345cN1 a;
    public final int b;
    public final int c;

    public JY(int i, int i2, Class cls) {
        this(C3345cN1.a(cls), i, i2);
    }

    public static JY a(Class cls) {
        return new JY(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof JY)) {
            return false;
        }
        JY jy = (JY) obj;
        return this.a.equals(jy.a) && this.b == jy.b && this.c == jy.c;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c;
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.a);
        sb.append(", type=");
        int i = this.b;
        if (i == 1) {
            str = "required";
        } else {
            str = i == 0 ? "optional" : "set";
        }
        sb.append(str);
        sb.append(", injection=");
        int i2 = this.c;
        if (i2 == 0) {
            str2 = "direct";
        } else if (i2 == 1) {
            str2 = "provider";
        } else {
            if (i2 != 2) {
                throw new AssertionError(AbstractC6494o8.j("Unsupported injection: ", i2));
            }
            str2 = "deferred";
        }
        return NK.h(sb, str2, "}");
    }

    public JY(C3345cN1 c3345cN1, int i, int i2) {
        this.a = c3345cN1;
        this.b = i;
        this.c = i2;
    }
}

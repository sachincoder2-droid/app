package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class JX2 extends MX2 {
    public final String a;

    public JX2(String str) {
        this.a = str;
    }

    @Override // defpackage.MX2
    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof JX2) && AbstractC2894ag3.b(this.a, ((JX2) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("AdShowing(title="), this.a, ")");
    }
}

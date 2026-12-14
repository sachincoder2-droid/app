package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class J01 extends L01 {
    public final String a;

    public J01(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof J01) && AbstractC2894ag3.b(this.a, ((J01) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("NotShown(why="), this.a, ")");
    }
}

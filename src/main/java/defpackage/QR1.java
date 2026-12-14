package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class QR1 extends AbstractC5570kg3 {
    public final String a;

    public QR1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof QR1) && AbstractC2894ag3.b(this.a, ((QR1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("NotConfigured(why="), this.a, ")");
    }
}

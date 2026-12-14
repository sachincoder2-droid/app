package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class E01 extends G01 {
    public final String a;

    public E01(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof E01) && AbstractC2894ag3.b(this.a, ((E01) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Confirm(button="), this.a, ")");
    }
}

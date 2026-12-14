package defpackage;

/* JADX INFO: renamed from: oP1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6566oP1 extends Xf3 {
    public final String a;

    public C6566oP1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6566oP1) && AbstractC2894ag3.b(this.a, ((C6566oP1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Content(uri="), this.a, ")");
    }
}

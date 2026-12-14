package defpackage;

/* JADX INFO: renamed from: qP1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7102qP1 extends Xf3 {
    public final String a;

    public C7102qP1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7102qP1) && AbstractC2894ag3.b(this.a, ((C7102qP1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Name(query="), this.a, ")");
    }
}

package defpackage;

/* JADX INFO: renamed from: tP1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7905tP1 extends Xf3 {
    public final String a;

    public C7905tP1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7905tP1) && AbstractC2894ag3.b(this.a, ((C7905tP1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("TermuxPrivate(raw="), this.a, ")");
    }
}

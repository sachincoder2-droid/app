package defpackage;

/* JADX INFO: renamed from: pK2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6815pK2 {
    public final String a;

    public C6815pK2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C6815pK2) {
            return AbstractC2894ag3.b(this.a, ((C6815pK2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6079mb1.g(new StringBuilder("VerbatimTtsAnnotation(verbatim="), this.a, ')');
    }
}

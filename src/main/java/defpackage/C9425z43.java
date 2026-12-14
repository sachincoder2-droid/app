package defpackage;

/* JADX INFO: renamed from: z43, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9425z43 implements M43 {
    public final int a;

    public C9425z43(int i) {
        this.a = i;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return M43.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M43)) {
            return false;
        }
        C9425z43 c9425z43 = (C9425z43) ((M43) obj);
        if (this.a == c9425z43.a) {
            Object obj2 = K43.O;
            c9425z43.getClass();
            if (obj2.equals(obj2)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.a ^ 14552422) + (K43.O.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.a + "intEncoding=" + K43.O + ')';
    }
}

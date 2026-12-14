package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class BZ2 implements QZ2 {
    public final int a;

    public BZ2(int i) {
        this.a = i;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return QZ2.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QZ2)) {
            return false;
        }
        BZ2 bz2 = (BZ2) ((QZ2) obj);
        if (this.a == bz2.a) {
            Object obj2 = OZ2.O;
            bz2.getClass();
            if (obj2.equals(obj2)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.a ^ 14552422) + (OZ2.O.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.a + "intEncoding=" + OZ2.O + ')';
    }
}

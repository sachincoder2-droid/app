package defpackage;

/* JADX INFO: renamed from: aj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2905aj implements InterfaceC9501zM1 {
    public final int a;

    public C2905aj(int i) {
        this.a = i;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return InterfaceC9501zM1.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfaceC9501zM1)) {
            return false;
        }
        C2905aj c2905aj = (C2905aj) ((InterfaceC9501zM1) obj);
        if (this.a == c2905aj.a) {
            Object obj2 = EnumC9233yM1.O;
            c2905aj.getClass();
            if (obj2.equals(obj2)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (14552422 ^ this.a) + (EnumC9233yM1.O.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.a + "intEncoding=" + EnumC9233yM1.O + ')';
    }
}

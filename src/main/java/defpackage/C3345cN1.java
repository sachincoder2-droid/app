package defpackage;

/* JADX INFO: renamed from: cN1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3345cN1 {
    public final Class a;
    public final Class b;

    public C3345cN1(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static C3345cN1 a(Class cls) {
        return new C3345cN1(InterfaceC3078bN1.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3345cN1.class != obj.getClass()) {
            return false;
        }
        C3345cN1 c3345cN1 = (C3345cN1) obj;
        if (this.b.equals(c3345cN1.b)) {
            return this.a.equals(c3345cN1.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.b;
        Class cls2 = this.a;
        if (cls2 == InterfaceC3078bN1.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}

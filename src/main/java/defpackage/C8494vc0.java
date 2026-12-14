package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: vc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C8494vc0 {
    public final String a;
    public final Map b;

    public C8494vc0(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public static NY a(String str) {
        return new NY(str);
    }

    public static C8494vc0 c(String str) {
        return new C8494vc0(str, Collections.emptyMap());
    }

    public final Annotation b(Class cls) {
        return (Annotation) this.b.get(cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8494vc0)) {
            return false;
        }
        C8494vc0 c8494vc0 = (C8494vc0) obj;
        return this.a.equals(c8494vc0.a) && this.b.equals(c8494vc0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FieldDescriptor{name=" + this.a + ", properties=" + this.b.values() + "}";
    }
}

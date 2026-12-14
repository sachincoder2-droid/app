package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: qN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C7092qN {
    public final String a;
    public final Set b;
    public final Set c;
    public final int d;
    public final int e;
    public final EN f;
    public final Set g;

    public C7092qN(String str, Set set, Set set2, int i, int i2, EN en, Set set3) {
        this.a = str;
        this.b = Collections.unmodifiableSet(set);
        this.c = Collections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = en;
        this.g = Collections.unmodifiableSet(set3);
    }

    public static C6824pN a(C3345cN1 c3345cN1) {
        return new C6824pN(c3345cN1, new C3345cN1[0]);
    }

    public static C6824pN b(Class cls) {
        return new C6824pN(cls, new Class[0]);
    }

    public static C7092qN c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(C3345cN1.a(cls));
        for (Class cls2 : clsArr) {
            Ke3.a(cls2, "Null interface");
            hashSet.add(C3345cN1.a(cls2));
        }
        return new C7092qN(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new O2(obj, 10), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + this.d + ", type=" + this.e + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}

package defpackage;

import java.util.Collections;
import java.util.HashSet;

/* JADX INFO: renamed from: pN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C6824pN {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public int d;
    public int e;
    public EN f;
    public final HashSet g;

    public C6824pN(Class cls, Class[] clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = 0;
        this.e = 0;
        this.g = new HashSet();
        hashSet.add(C3345cN1.a(cls));
        for (Class cls2 : clsArr) {
            Ke3.a(cls2, "Null interface");
            this.b.add(C3345cN1.a(cls2));
        }
    }

    public final void a(JY jy) {
        if (!(!this.b.contains(jy.a))) {
            throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
        }
        this.c.add(jy);
    }

    public final C7092qN b() {
        if (this.f != null) {
            return new C7092qN(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e, this.f, this.g);
        }
        throw new IllegalStateException("Missing required property: factory.");
    }

    public C6824pN(C3345cN1 c3345cN1, C3345cN1[] c3345cN1Arr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = 0;
        this.e = 0;
        this.g = new HashSet();
        hashSet.add(c3345cN1);
        for (C3345cN1 c3345cN2 : c3345cN1Arr) {
            Ke3.a(c3345cN2, "Null interface");
        }
        Collections.addAll(this.b, c3345cN1Arr);
    }
}

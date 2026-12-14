package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: rb1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7418rb1 extends AbstractC7686sb1 {
    public final List a;

    public C7418rb1(ArrayList arrayList) {
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7418rb1) && AbstractC2894ag3.b(this.a, ((C7418rb1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC3708dj.m(new StringBuilder("Several(options="), this.a, ")");
    }
}

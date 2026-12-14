package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: cr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3473cr0 {
    public final String a;
    public final List b;

    public C3473cr0(String str, ArrayList arrayList) {
        this.a = str;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3473cr0)) {
            return false;
        }
        C3473cr0 c3473cr0 = (C3473cr0) obj;
        return AbstractC2894ag3.b(this.a, c3473cr0.a) && AbstractC2894ag3.b(this.b, c3473cr0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ambiguous(phrase=" + this.a + ", labels=" + this.b + ")";
    }
}

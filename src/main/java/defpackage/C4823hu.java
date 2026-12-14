package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: hu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4823hu extends AbstractC6101mf3 {
    public final String a;
    public final List b;

    public C4823hu(String str, ArrayList arrayList) {
        this.a = str;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4823hu)) {
            return false;
        }
        C4823hu c4823hu = (C4823hu) obj;
        return AbstractC2894ag3.b(this.a, c4823hu.a) && AbstractC2894ag3.b(this.b, c4823hu.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "UnknownField(raw=" + this.a + ", known=" + this.b + ")";
    }
}

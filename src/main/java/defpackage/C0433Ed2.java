package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Ed2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0433Ed2 implements InterfaceC0745Hd2 {
    public final List a;

    public C0433Ed2(ArrayList arrayList) {
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0433Ed2) && AbstractC2894ag3.b(this.a, ((C0433Ed2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC3708dj.m(new StringBuilder("Many(matches="), this.a, ")");
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: Hl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0774Hl implements InterfaceC9164y60 {
    public final int a;
    public final int b;
    public final List c;
    public final List d;

    public C0774Hl(int i, int i2, List list, List list2) {
        this.a = i;
        this.b = i2;
        if (list == null) {
            throw new NullPointerException("Null audioProfiles");
        }
        this.c = list;
        if (list2 == null) {
            throw new NullPointerException("Null videoProfiles");
        }
        this.d = list2;
    }

    public static C0774Hl e(int i, int i2, ArrayList arrayList, List list) {
        return new C0774Hl(i, i2, Collections.unmodifiableList(new ArrayList(list)), Collections.unmodifiableList(new ArrayList(arrayList)));
    }

    @Override // defpackage.InterfaceC9164y60
    public final int a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC9164y60
    public final List b() {
        return this.c;
    }

    @Override // defpackage.InterfaceC9164y60
    public final List c() {
        return this.d;
    }

    @Override // defpackage.InterfaceC9164y60
    public final int d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0774Hl)) {
            return false;
        }
        C0774Hl c0774Hl = (C0774Hl) obj;
        return this.a == c0774Hl.a && this.b == c0774Hl.b && this.c.equals(c0774Hl.c) && this.d.equals(c0774Hl.d);
    }

    public final int hashCode() {
        return ((((((this.a ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImmutableEncoderProfilesProxy{defaultDurationSeconds=");
        sb.append(this.a);
        sb.append(", recommendedFileFormat=");
        sb.append(this.b);
        sb.append(", audioProfiles=");
        sb.append(this.c);
        sb.append(", videoProfiles=");
        return AbstractC3708dj.m(sb, this.d, "}");
    }
}

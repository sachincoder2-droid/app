package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: renamed from: xe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9039xe extends AbstractC8329v0 {
    public static final Parcelable.Creator<C9039xe> CREATOR = new F2(15);
    public final List O;
    public final boolean P;
    public final String Q;
    public final String R;

    public C9039xe(ArrayList arrayList, boolean z, String str, String str2) {
        Je3.h(arrayList);
        this.O = arrayList;
        this.P = z;
        this.Q = str;
        this.R = str2;
    }

    public static C9039xe a(List list, boolean z) {
        TreeSet treeSet = new TreeSet(C8751wa.g);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((InterfaceC6167mv1) it.next()).c());
        }
        return new C9039xe(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C9039xe)) {
            return false;
        }
        C9039xe c9039xe = (C9039xe) obj;
        return this.P == c9039xe.P && I73.c(this.O, c9039xe.O) && I73.c(this.Q, c9039xe.Q) && I73.c(this.R, c9039xe.R);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.P), this.O, this.Q, this.R});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.h(parcel, 1, this.O);
        AbstractC3167bh3.m(parcel, 2, 4);
        parcel.writeInt(this.P ? 1 : 0);
        AbstractC3167bh3.e(parcel, 3, this.Q);
        AbstractC3167bh3.e(parcel, 4, this.R);
        AbstractC3167bh3.k(parcel, i2);
    }
}

package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.AbstractC3167bh3;
import defpackage.AbstractC8329v0;
import defpackage.F2;
import defpackage.Je3;

/* JADX INFO: loaded from: classes.dex */
public final class Scope extends AbstractC8329v0 implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new F2(23);
    public final int O;
    public final String P;

    public Scope(int i, String str) {
        Je3.f(str, "scopeUri must not be null or empty");
        this.O = i;
        this.P = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.P.equals(((Scope) obj).P);
    }

    public final int hashCode() {
        return this.P.hashCode();
    }

    public final String toString() {
        return this.P;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 1, 4);
        parcel.writeInt(this.O);
        AbstractC3167bh3.e(parcel, 2, this.P);
        AbstractC3167bh3.k(parcel, i2);
    }
}

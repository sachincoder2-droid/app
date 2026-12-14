package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class Ha3 extends AbstractC8329v0 {
    public static final Parcelable.Creator<Ha3> CREATOR = new Jb3(0);
    public Bundle O;
    public C7958tc0[] P;
    public int Q;
    public C2824aR R;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.b(parcel, 1, this.O);
        AbstractC3167bh3.g(parcel, 2, this.P, i);
        AbstractC3167bh3.m(parcel, 3, 4);
        parcel.writeInt(this.Q);
        AbstractC3167bh3.d(parcel, 4, this.R, i);
        AbstractC3167bh3.k(parcel, i2);
    }
}

package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: qg3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7178qg3 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C7178qg3> CREATOR = new GZ2(0);
    public String O;
    public String P;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.e(parcel, 2, this.O);
        AbstractC3167bh3.e(parcel, 3, this.P);
        AbstractC3167bh3.k(parcel, i2);
    }
}

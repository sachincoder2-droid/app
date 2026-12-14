package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: j83, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5158j83 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C5158j83> CREATOR = new GZ2(29);
    public int O;
    public String[] P;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 2, 4);
        parcel.writeInt(this.O);
        AbstractC3167bh3.f(parcel, 3, this.P);
        AbstractC3167bh3.k(parcel, i2);
    }
}

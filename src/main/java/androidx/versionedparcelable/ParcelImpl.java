package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.F2;
import defpackage.IK2;
import defpackage.JK2;

/* JADX INFO: loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new F2(5);
    public final JK2 O;

    public ParcelImpl(Parcel parcel) {
        this.O = new IK2(parcel).g();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        new IK2(parcel).i(this.O);
    }
}

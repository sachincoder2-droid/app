package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: Nl1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1399Nl1 implements Parcelable {
    public static final Parcelable.Creator<C1399Nl1> CREATOR = new F2(3);
    public final String O;
    public final int P;
    public final Bundle Q;
    public final Bundle R;

    public C1399Nl1(C1192Ll1 c1192Ll1) {
        this.O = c1192Ll1.T;
        this.P = c1192Ll1.P.U;
        this.Q = c1192Ll1.g();
        Bundle bundle = new Bundle();
        this.R = bundle;
        c1192Ll1.W.x(bundle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.O);
        parcel.writeInt(this.P);
        parcel.writeBundle(this.Q);
        parcel.writeBundle(this.R);
    }

    public C1399Nl1(Parcel parcel) {
        this.O = parcel.readString();
        this.P = parcel.readInt();
        this.Q = parcel.readBundle(C1399Nl1.class.getClassLoader());
        this.R = parcel.readBundle(C1399Nl1.class.getClassLoader());
    }
}

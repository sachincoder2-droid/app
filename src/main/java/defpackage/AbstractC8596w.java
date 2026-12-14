package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8596w implements Parcelable {
    public final Parcelable O;
    public static final C8328v P = new C8328v();
    public static final Parcelable.Creator<AbstractC8596w> CREATOR = new C8858wy1(1);

    public AbstractC8596w() {
        this.O = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.O, i);
    }

    public AbstractC8596w(Parcelable parcelable) {
        if (parcelable != null) {
            this.O = parcelable == P ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public AbstractC8596w(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.O = parcelable == null ? P : parcelable;
    }
}

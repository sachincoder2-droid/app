package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: wX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8739wX implements Parcelable {
    public static final Parcelable.Creator<C8739wX> CREATOR = new F2(1);
    public final int O;

    public C8739wX(int i) {
        this.O = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8739wX) && this.O == ((C8739wX) obj).O;
    }

    public final int hashCode() {
        return Integer.hashCode(this.O);
    }

    public final String toString() {
        return AbstractC3708dj.k(new StringBuilder("DefaultLazyKey(index="), this.O, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.O);
    }
}

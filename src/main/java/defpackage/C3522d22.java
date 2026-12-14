package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: d22, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3522d22 extends AbstractC8596w {
    public static final Parcelable.Creator<C3522d22> CREATOR = new C8858wy1(2);
    public boolean Q;

    public C3522d22(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.Q = ((Boolean) parcel.readValue(null)).booleanValue();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchView.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" isIconified=");
        return PU1.e(sb, this.Q, "}");
    }

    @Override // defpackage.AbstractC8596w, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeValue(Boolean.valueOf(this.Q));
    }
}
